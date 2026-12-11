package dev.renderhud.deobfuscated.evidence;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.screen.world.WorldCreator;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.text.Text;
import net.minecraft.world.Difficulty;
import net.minecraft.world.gen.WorldPresets;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/** Opt-in real-client evidence. No renderer or framebuffer contents are supplied by this harness. */
public final class ModuleEvidence {
    public static final String PROPERTY = "renderhud.moduleEvidence";
    public static final String INVENTORY_PROPERTY = "renderhud.inventoryPackEvidence";
    private static final List<Consumer<Plan>> CONTRIBUTORS = new ArrayList<>();
    private static boolean installed;
    private static boolean startupFailed;
    private static ModuleEvidence running;

    private final MinecraftClient client;
    private final Path output;
    private final String artifactSha256;
    private final long started = System.nanoTime();
    private final long timeoutNanos = seconds("renderhud.evidence.timeoutSeconds", 480, 60, 1800);
    private final long sceneTimeoutNanos = seconds("renderhud.evidence.sceneTimeoutSeconds", 20, 3, 1800);
    private final long settleNanos = seconds("renderhud.evidence.settleMillis", 1200, 250, 10000) / 1000;
    private final JsonArray results = new JsonArray();
    private final JsonArray assertions = new JsonArray();
    private final Plan plan = new Plan();
    private final String worldName = "Module Evidence " + UUID.randomUUID().toString().substring(0, 8);
    private long phaseStarted = started;
    private int phase;
    private int sceneIndex;
    private long sceneStarted;
    private long readySince;
    private int readyTicks;
    private boolean entered;
    private boolean finished;
    private String fatal;
    private JsonObject catalogCoverage = new JsonObject();
    private JsonObject failureScreenshot;
    private CompletableFuture<Void> fixture;

    private ModuleEvidence(MinecraftClient client) throws Exception {
        this.client = client;
        output = Path.of(System.getProperty("renderhud.evidence.output",
                client.runDirectory.toPath().resolve("module-evidence/" + Instant.now().toString().replace(':', '-')
                        + "-" + UUID.randomUUID().toString().substring(0, 8)).toString())).toAbsolutePath().normalize();
        // Refuse stale proof: every run owns a fresh output directory.
        if (Files.exists(output.resolve("result.json"))) throw new IllegalStateException("Evidence result already exists: " + output);
        Files.createDirectories(output);
        var origins = FabricLoader.getInstance().getModContainer("renderhud").orElseThrow().getOrigin().getPaths();
        artifactSha256 = origins.size() == 1 && Files.isRegularFile(origins.getFirst())
                ? EvidenceFileHash.sha256(origins.getFirst())
                : "development-directory";
        String expectedArtifact = System.getProperty("renderhud.evidence.artifactSha256");
        if (expectedArtifact != null && !expectedArtifact.equals(artifactSha256))
            throw new IllegalStateException("Loaded mod origin hash differs from renderhud.evidence.artifactSha256");
        if (Boolean.getBoolean("renderhud.gameSmoke")) throw new IllegalStateException(
                "Disable renderhud.gameSmoke: MenuSmoke also controls screens and stops the client");
        client.options.pauseOnLostFocus = false;
        client.options.hudHidden = false;
        client.options.getViewDistance().setValue(5);
        client.options.getSimulationDistance().setValue(5);
        client.options.getGuiScale().setValue(2);
        client.getTutorialManager().setStep(net.minecraft.client.tutorial.TutorialStep.NONE);
        client.onResolutionChanged();
        writeResult(false);
        System.out.println("MODULE_EVIDENCE_START " + output);
    }

    /** Call once from a client initializer. Safe to call from more than one initializer. */
    public static synchronized void install() {
        if (installed || !enabled()) return;
        installed = true;
        ClientTickEvents.END_CLIENT_TICK.register(ModuleEvidence::tick);
    }

    /** Alternative integration: call each END_CLIENT_TICK; do not also call install(). */
    public static void tick(MinecraftClient client) {
        if (!enabled() || startupFailed) return;
        try {
            if (running == null) running = new ModuleEvidence(client);
            running.advance();
        } catch (Throwable failure) {
            failure.printStackTrace();
            if (running != null) running.finish(failure.toString());
            else {
                startupFailed = true;
                // Initialization failures must leave a receipt even before the normal report exists.
                try {
                    Path emergency = client.runDirectory.toPath().resolve("module-evidence-startup-failure.json");
                    JsonObject receipt = new JsonObject();
                    receipt.addProperty("passed", false);
                    receipt.addProperty("failure", failure.toString());
                    Files.writeString(emergency, receipt + "\n");
                } catch (Exception writeFailure) { failure.addSuppressed(writeFailure); }
                client.scheduleStop();
            }
        }
    }

    public static boolean enabled() {
        return Boolean.getBoolean(PROPERTY) || Boolean.getBoolean(INVENTORY_PROPERTY);
    }

    /** Additional transferred runtimes register real scenes before the world fixture finishes. */
    public static synchronized void register(Consumer<Plan> contributor) {
        if (running != null && running.phase >= 4) throw new IllegalStateException("Evidence plan already started");
        CONTRIBUTORS.add(contributor);
    }

    private void advance() throws Exception {
        if (finished) return;
        long now = System.nanoTime();
        if (now - started > timeoutNanos) { finish("Overall deadline exceeded at " + location()); return; }
        if (phase < 4 && now - phaseStarted > 120_000_000_000L) {
            finish("World bootstrap deadline exceeded: " + location() + "; screen=" + screenName()); return;
        }
        switch (phase) {
            case 0 -> {
                if (client.getOverlay() != null) return;
                if (client.world != null) throw new IllegalStateException("Use a dedicated launch from the title screen; refusing to seed an existing world");
                CreateWorldScreen.show(client, new TitleScreen());
                phase = 1; phaseStarted = now;
            }
            case 1 -> {
                if (!(client.currentScreen instanceof CreateWorldScreen screen)) return;
                WorldCreator creator = screen.getWorldCreator();
                creator.setWorldName(worldName);
                creator.setSeed("12142026");
                creator.setGameMode(WorldCreator.Mode.SURVIVAL);
                creator.setCheatsEnabled(true);
                creator.setDifficulty(Difficulty.NORMAL);
                creator.setGenerateStructures(false);
                creator.setBonusChestEnabled(false);
                var flat = creator.getNormalWorldTypes().stream().filter(type ->
                        type.preset().matchesKey(WorldPresets.FLAT)).findFirst().orElseThrow(
                        () -> new IllegalStateException("Vanilla flat world preset unavailable"));
                creator.setWorldType(flat);
                // The actual vanilla create button starts the integrated server and normal join lifecycle.
                String caption = Text.translatable("selectWorld.create").getString();
                ButtonWidget create = screen.children().stream().filter(ButtonWidget.class::isInstance)
                        .map(ButtonWidget.class::cast).filter(button -> caption.equals(button.getMessage().getString()))
                        .findFirst().orElseThrow(() -> new IllegalStateException("Vanilla create-world button unavailable"));
                create.onPress();
                phase = 2; phaseStarted = now;
            }
            case 2 -> {
                if (client.player == null || client.world == null || client.getServer() == null || client.currentScreen != null) return;
                fixture = EvidenceWorld.seed(client);
                phase = 3; phaseStarted = now;
            }
            case 3 -> {
                if (!fixture.isDone()) return;
                fixture.join();
                if (client.player == null || client.player.getY() < 63 || client.player.getInventory().getStack(9).isEmpty()) return;
                // Seeding unlocks recipes/advancements; clear that fixture-only queue before UI captures.
                client.getToastManager().clear();
                assertion("real-integrated-server", client.isInSingleplayer() && client.getServer() != null,
                        "Seed 12142026, survival, flat world, actual server inventory/block state");
                plan.scene("001-world-fixture", List.of(), "server-seeded-fixture",
                        "Real local flat world; platform, chest, armor, items and cow deliberately seeded by harness",
                        () -> client.setScreen(null), () -> client.player != null && client.currentScreen == null,
                        () -> plan.assertThat("world-player-inventory-synchronized", !client.player.getInventory().getStack(9).isEmpty(),
                                "Seeded stacks arrived through integrated-server synchronization"));
                ExistingModuleScenes.contribute(plan, client);
                dev.renderhud.inventorypack.evidence.InventoryPackScenes.contribute(plan, client);
                for (Consumer<Plan> contributor : List.copyOf(CONTRIBUTORS)) contributor.accept(plan);
                catalogCoverage = CatalogCoverage.inspect(plan);
                plan.checkBehaviorCoverage();
                String selected = System.getProperty("renderhud.evidence.scenePrefixes", "");
                if (!selected.isBlank()) {
                    List<String> prefixes = java.util.Arrays.stream(selected.split(",")).map(String::strip)
                            .filter(value -> !value.isEmpty()).toList();
                    for (String prefix : prefixes) if (plan.scenes.stream().noneMatch(scene -> scene.id.startsWith(prefix)))
                        throw new IllegalArgumentException("No evidence scene matches " + prefix);
                    plan.scenes.removeIf(scene -> !scene.id.equals("001-world-fixture")
                            && prefixes.stream().noneMatch(scene.id::startsWith));
                    plan.blocked("all-modules", "selected scene run", "This run executes only scene prefixes: " + selected);
                }
                plan.sealed = true;
                writeResult(false);
                phase = 4;
            }
            case 4 -> runScene(now);
            default -> throw new IllegalStateException("Unknown phase " + phase);
        }
    }

    private void runScene(long now) throws Exception {
        if (sceneIndex >= plan.scenes.size()) { finish(null); return; }
        Scene scene = plan.scenes.get(sceneIndex);
        if (!entered) {
            entered = true; sceneStarted = now; readySince = 0; readyTicks = 0;
            System.out.println("MODULE_EVIDENCE_SCENE " + scene.id);
            try { scene.enter.run(); }
            catch (Throwable failure) { recordScene(scene, "failed", failure.toString(), captureFailure(scene.id)); nextScene(); return; }
        }
        if (now - sceneStarted > sceneTimeoutNanos) {
            recordScene(scene, "failed", "Scene deadline exceeded; screen=" + screenName(), captureFailure(scene.id));
            nextScene(); return;
        }
        try {
            if (client.getOverlay() != null || !scene.ready.getAsBoolean()) { readySince = 0; readyTicks = 0; return; }
            if (readySince == 0) readySince = now;
            // Read the completed framebuffer from a later tick, never the frame before setScreen().
            if (++readyTicks < 4 || now - readySince < settleNanos) return;
            scene.verify.run();
            JsonObject image = capture(scene.id + ".png");
            recordScene(scene, "passed", null, image);
        } catch (Throwable failure) {
            recordScene(scene, "failed", failure.toString(), captureFailure(scene.id));
        }
        nextScene();
    }

    private void nextScene() throws Exception {
        sceneIndex++; entered = false;
        EvidenceWorld.releaseInputs(client);
        writeResult(false);
    }

    private JsonObject captureFailure(String id) {
        try { return capture(id + "-failure.png"); }
        catch (Exception ignored) { return null; }
    }

    private JsonObject capture(String filename) throws Exception {
        Path file = output.resolve(filename);
        JsonObject imageInfo = new JsonObject();
        try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
            if (image.getWidth() < 320 || image.getHeight() < 200) throw new IllegalStateException("Framebuffer is unexpectedly small");
            Set<Integer> colors = new LinkedHashSet<>();
            for (int y = 0; y < image.getHeight(); y += Math.max(1, image.getHeight() / 40))
                for (int x = 0; x < image.getWidth(); x += Math.max(1, image.getWidth() / 60)) colors.add(image.getColorArgb(x, y));
            if (colors.size() < 8) {
                // Small HUDs on a controlled backdrop can fall between the coarse sample points.
                // Check every actual pixel before rejecting a legitimately sparse rendered frame.
                for (int y = 0; y < image.getHeight() && colors.size() < 8; y++)
                    for (int x = 0; x < image.getWidth() && colors.size() < 8; x++) colors.add(image.getColorArgb(x, y));
            }
            boolean hudProbe = client.currentScreen != null && (
                    filename.startsWith("style-hud-")
                            && client.currentScreen.getClass().getName().equals("dev.renderhud.client.HudStyleRuntimeEvidence$ProbeScreen")
                    || filename.startsWith("pack-preview-")
                            && client.currentScreen.getClass().getName().equals("dev.renderhud.client.PackPreviewRuntimeEvidence$ProbeScreen"));
            if (colors.size() < (hudProbe ? 2 : 8))
                throw new IllegalStateException("Framebuffer is blank or nearly uniform: " + colors.size() + " sampled colors");
            image.writeTo(file);
            imageInfo.addProperty("width", image.getWidth()); imageInfo.addProperty("height", image.getHeight());
            imageInfo.addProperty("sampledColors", colors.size());
            imageInfo.addProperty("controlledHudBackdrop", hudProbe);
        }
        imageInfo.addProperty("file", filename);
        imageInfo.addProperty("sha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file))));
        imageInfo.addProperty("source", "ScreenshotRecorder.takeScreenshot(client.getFramebuffer())");
        return imageInfo;
    }

    private void recordScene(Scene scene, String status, String error, JsonObject image) {
        JsonObject result = new JsonObject();
        result.addProperty("id", scene.id); result.addProperty("status", status);
        result.add("modules", new com.google.gson.Gson().toJsonTree(scene.modules));
        result.addProperty("stateProvenance", scene.provenance); result.addProperty("description", scene.description);
        result.addProperty("screen", screenName()); result.addProperty("elapsedMillis", (System.nanoTime() - started) / 1_000_000);
        if (error != null) result.addProperty("failure", error);
        if (image != null) result.add("screenshot", image);
        results.add(result);
    }

    private void assertion(String id, boolean passed, String detail) {
        JsonObject item = new JsonObject(); item.addProperty("id", id); item.addProperty("passed", passed);
        item.addProperty("detail", detail); assertions.add(item);
        if (phase == 4 && sceneIndex < plan.scenes.size()) item.addProperty("scene", plan.scenes.get(sceneIndex).id);
        if (!passed) throw new AssertionError(id + ": " + detail);
    }

    private void writeResult(boolean done) throws Exception {
        boolean checksPassed = fatal == null && (!done || (!plan.scenes.isEmpty() && results.size() == plan.scenes.size()));
        for (var entry : assertions) checksPassed &= entry.getAsJsonObject().get("passed").getAsBoolean();
        for (var entry : results) checksPassed &= "passed".equals(entry.getAsJsonObject().get("status").getAsString());
        JsonObject result = new JsonObject();
        result.addProperty("schemaVersion", 1); result.addProperty("finished", done);
        result.addProperty("passed", done && checksPassed && plan.blockers.isEmpty());
        result.addProperty("assertionsPassed", done && checksPassed);
        result.addProperty("completeCoverage", done && checksPassed && plan.blockers.isEmpty());
        result.addProperty("minecraft", "1.21.4");
        result.addProperty("runtimeNamespace", FabricLoader.getInstance().getMappingResolver().getCurrentRuntimeNamespace());
        result.addProperty("development", FabricLoader.getInstance().isDevelopmentEnvironment());
        result.addProperty("world", worldName); result.addProperty("seed", 12142026);
        result.addProperty("syntheticState", "Server-seeded local fixture; per-scene provenance identifies additional synthetic input or editor samples");
        result.addProperty("fidelityLimit", "State assertions and real framebuffer captures; no original-runtime pixel equivalence claim");
        result.addProperty("location", location()); result.addProperty("plannedScenes", plan.scenes.size());
        result.add("assertions", assertions); result.add("scenes", results);
        result.add("catalogCoverage", catalogCoverage);
        result.addProperty("artifactSha256", artifactSha256);
        result.addProperty("scenePrefixes", System.getProperty("renderhud.evidence.scenePrefixes", ""));
        result.add("blockers", new com.google.gson.Gson().toJsonTree(plan.blockers));
        if (fatal != null) result.addProperty("failure", fatal);
        if (failureScreenshot != null) result.add("failureScreenshot", failureScreenshot);
        Path temporary = output.resolve("result.json.tmp");
        Files.writeString(temporary, new GsonBuilder().setPrettyPrinting().create().toJson(result) + "\n");
        Files.move(temporary, output.resolve("result.json"), StandardCopyOption.REPLACE_EXISTING);
    }

    private void finish(String reason) {
        if (finished) return;
        finished = true; fatal = reason;
        if (reason != null) failureScreenshot = captureFailure("fatal-" + phase + "-" + sceneIndex);
        EvidenceWorld.releaseInputs(client);
        try { writeResult(true); }
        catch (Exception failure) { failure.printStackTrace(); }
        System.out.println("MODULE_EVIDENCE_FINISH " + output + " failure=" + reason + " blockers=" + plan.blockers.size());
        client.scheduleStop();
    }

    private String screenName() { return client.currentScreen == null ? "in-game" : client.currentScreen.getClass().getName(); }
    private String location() { return "phase=" + phase + ", scene=" + sceneIndex + (sceneIndex < plan.scenes.size() ? ":" + plan.scenes.get(sceneIndex).id : ""); }
    private static long seconds(String key, int fallback, int minimum, int maximum) {
        int value = Integer.parseInt(System.getProperty(key, Integer.toString(fallback)));
        if (value < minimum || value > maximum) throw new IllegalArgumentException(key + " must be " + minimum + ".." + maximum);
        return value * 1_000_000_000L;
    }

    @FunctionalInterface public interface CheckedAction { void run() throws Exception; }
    private record Scene(String id, List<String> modules, String provenance, String description,
                         CheckedAction enter, BooleanSupplier ready, CheckedAction verify) { }

    /** Extension API: all actions run on the real Minecraft client thread, after the world is joined. */
    public static final class Plan {
        private final List<Scene> scenes = new ArrayList<>();
        private final List<JsonObject> blockers = new ArrayList<>();
        private final java.util.Map<String, String> requiredBehaviors = new java.util.LinkedHashMap<>();
        java.util.Set<String> coverageModules;
        private boolean sealed;

        public void scene(String id, List<String> modules, String provenance, String description,
                          CheckedAction enter, BooleanSupplier ready, CheckedAction verify) {
            if (sealed) throw new IllegalStateException("Plan already running");
            if (!id.matches("[a-z0-9][a-z0-9-]*") || scenes.stream().anyMatch(scene -> scene.id.equals(id)))
                throw new IllegalArgumentException("Unsafe or duplicate scene id: " + id);
            scenes.add(new Scene(id, List.copyOf(modules), provenance, description, enter, ready, verify));
        }

        public void blocked(String module, String behavior, String reason) {
            JsonObject blocker = new JsonObject(); blocker.addProperty("module", module);
            blocker.addProperty("behavior", behavior); blocker.addProperty("reason", reason); blockers.add(blocker);
        }

        public void assertThat(String id, boolean passed, String detail) {
            if (running == null) throw new IllegalStateException("Evidence is not running");
            running.assertion(id, passed, detail);
        }

        List<String> scenesFor(String module) {
            return scenes.stream().filter(scene -> scene.modules.contains(module)).map(Scene::id).toList();
        }

        void requireBehavior(String module, String reason) { requiredBehaviors.put(module, reason); }

        private void checkBehaviorCoverage() {
            requiredBehaviors.forEach((module, reason) -> {
                if (coverageModules != null && !coverageModules.contains(module)) return;
                boolean behavior = scenes.stream().anyMatch(scene -> scene.modules.contains(module)
                        && !scene.provenance.contains("settings") && !scene.provenance.startsWith("editor-")
                        && !scene.id.equals("010-native-module-browser"));
                if (!behavior) blocked(module, "live module behavior", reason);
            });
        }
    }
}
