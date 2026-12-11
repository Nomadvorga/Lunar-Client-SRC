package dev.renderhud.client;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;

import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.EnumMap;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Opt-in observations of the ordinary third-person player feature in the dedicated evidence world. */
public final class CosmeticWorldEvidence {
    private CosmeticWorldEvidence() { }

    public static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) {
        if (!Boolean.getBoolean("renderhud.cosmeticWorldEvidence")) return;
        var scenes = new Scenes(plan, client);
        scenes.contribute();
        ClientLifecycleEvents.CLIENT_STOPPING.register(ignored -> {
            if (scenes.initialized && !scenes.restored) {
                try { scenes.restore(); }
                catch (Exception failure) { failure.printStackTrace(); }
                finally {
                    // Stopping can bypass the final scene. Complete server restoration
                    // while it still runs, even when client packets cannot settle.
                    if (scenes.server != null) try { scenes.server.join(); }
                    catch (Exception failure) { failure.printStackTrace(); }
                }
            }
        });
    }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client;
        final JsonArray observations = new JsonArray();
        final Map<String, BufferedImage> baselines = new LinkedHashMap<>();
        final Map<EquipmentSlot, ItemStack> equipment = new EnumMap<>(EquipmentSlot.class);
        final Path output;
        MenuController menus;
        Path wardrobeFile, globalsFile;
        byte[] wardrobeBytes, globalsBytes;
        JsonObject wardrobeBefore;
        final Map<String, Object> globalsBefore = new LinkedHashMap<>();
        Perspective perspective;
        boolean hudHidden, initialized, restoring, restored;
        int fov;
        float yaw, pitch;
        CompletableFuture<Void> server;
        Exception restorationFailure;
        ItemStack expectedChest = ItemStack.EMPTY;
        String artifactHash;

        Scenes(ModuleEvidence.Plan plan, MinecraftClient client) {
            this.plan = plan; this.client = client;
            output = Path.of(System.getProperty("renderhud.evidence.output")).resolve("cosmetic-world");
        }

        void contribute() {
            for (int id : List.of(9433, 7249, 5650, 5596, 5594)) {
                String prefix = "cosmetics-world-" + id;
                scene(prefix + "-baseline", () -> enter(id, false), () -> capture(id, "baseline", false));
                scene(prefix + "-equipped", () -> enter(id, true), () -> capture(id, "equipped", true));
                scene(prefix + "-unequipped", () -> enter(id, false), () -> capture(id, "unequipped", false));
            }
            scene("cosmetics-world-9433-cloth", () -> {
                enter(9433, true);
                menus.wardrobe().updateMetadata(9433, "clothCloak", new com.google.gson.JsonPrimitive(true));
            }, () -> capture(9433, "cloth", true));
            scene("cosmetics-world-9433-elytra-baseline", () -> elytra(false, true),
                    () -> capture(9433, "elytra-baseline", false));
            scene("cosmetics-world-9433-elytra-disabled", () -> elytra(true, false),
                    () -> capture(9433, "elytra-disabled", true, false));
            scene("cosmetics-world-9433-elytra-enabled", () -> elytra(true, true),
                    () -> capture(9433, "elytra-enabled", true));
            scene("cosmetics-world-9433-elytra-unequipped", () -> elytra(false, true),
                    () -> capture(9433, "elytra-unequipped", false));
            scene("cosmetics-world-restore", this::restore, () -> {
                finishRestore();
                plan.assertThat("cosmetics-world-restoration", restored, "Wardrobe bytes, live globals, camera, options and server equipment restored");
                write();
            });
        }

        void scene(String id, ModuleEvidence.CheckedAction enter, ModuleEvidence.CheckedAction verify) {
            plan.scene(id, List.of(), "normal-native-player-feature-and-real-framebuffer",
                    "Original local cosmetic in the ordinary third-person player render; evidence runner supplies equipment/camera state only",
                    enter, this::ready, verify);
        }

        void initialize() throws Exception {
            if (initialized) return;
            if (client.player == null || client.world == null || client.getServer() == null)
                throw new IllegalStateException("Dedicated integrated fixture world required");
            if (Files.exists(output.resolve("result.json"))) throw new IllegalStateException("Fresh cosmetic-world output required");
            Files.createDirectories(output);
            menus = RenderHudClient.instance().menuController();
            wardrobeBefore = menus.wardrobe().state();
            wardrobeFile = FabricLoader.getInstance().getConfigDir().resolve("renderhud-wardrobe.json");
            globalsFile = FabricLoader.getInstance().getConfigDir().resolve("renderhud-global-settings.json");
            wardrobeBytes = read(wardrobeFile); globalsBytes = read(globalsFile);
            var globals = LunarGlobalSettingsPage.create();
            for (String id : List.of("renderClothCloaks", "showCloakOnElytra", "renderCosmeticParticles", "cosmeticRenderMode"))
                globalsBefore.put(id, globals.value(id));
            perspective = client.options.getPerspective(); hudHidden = client.options.hudHidden;
            fov = client.options.getFov().getValue(); yaw = client.player.getYaw(); pitch = client.player.getPitch();
            var origins = FabricLoader.getInstance().getModContainer("renderhud").orElseThrow().getOrigin().getPaths();
            if (origins.size() != 1 || !Files.isRegularFile(origins.getFirst())) throw new IllegalStateException("Production JAR required");
            artifactHash = hash(origins.getFirst());
            if (!artifactHash.equals(System.getProperty("renderhud.evidence.artifactSha256"))) throw new IllegalStateException("Loaded artifact differs");
            initialized = true;
            var uuid = client.player.getUuid();
            server = client.getServer().submit(() -> {
                var player = client.getServer().getPlayerManager().getPlayer(uuid);
                if (player == null) throw new IllegalStateException("Fixture server player missing");
                for (EquipmentSlot slot : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS,
                        EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND)) {
                    equipment.put(slot, player.getEquippedStack(slot).copy());
                    player.equipStack(slot, ItemStack.EMPTY);
                }
            });
            client.getToastManager().clear();
            client.options.hudHidden = true;
            client.options.getFov().setValue(45);
            globals.update("renderClothCloaks", "true");
            globals.update("renderCosmeticParticles", "true");
            globals.update("cosmeticRenderMode", "EVERYONE");
            write();
        }

        void enter(int id, boolean equipped) throws Exception {
            initialize();
            if (restored) throw new IllegalStateException("Cosmetic suite already restored");
            client.setScreen(null);
            EvidenceWorld.releaseInputs(client);
            menus.wardrobe().unequipAll();
            if (equipped) {
                menus.wardrobe().toggle(id);
                if (id == 9433) menus.wardrobe().updateMetadata(id, "clothCloak", new com.google.gson.JsonPrimitive(false));
            }
            client.player.setYaw(0); client.player.setPitch(0);
            client.options.setPerspective(id == 9433 ? Perspective.THIRD_PERSON_BACK : Perspective.THIRD_PERSON_FRONT);
            client.gameRenderer.onCameraEntitySet(client.player);
        }

        boolean ready() {
            if (server == null || !server.isDone()) return false;
            server.join();
            if (client.player == null || client.currentScreen != null || client.getOverlay() != null) return false;
            if (restoring) {
                for (var value : equipment.entrySet())
                    if (!ItemStack.areEqual(value.getValue(), client.player.getEquippedStack(value.getKey()))) return false;
                return true;
            }
            return restored || ItemStack.areEqual(expectedChest, client.player.getEquippedStack(EquipmentSlot.CHEST));
        }

        void elytra(boolean equipped, boolean enabled) throws Exception {
            enter(9433, equipped);
            LunarGlobalSettingsPage.create().update("showCloakOnElytra", Boolean.toString(enabled));
            expectedChest = new ItemStack(Items.ELYTRA);
            var uuid = client.player.getUuid();
            server = client.getServer().submit(() -> {
                var player = client.getServer().getPlayerManager().getPlayer(uuid);
                if (player == null) throw new IllegalStateException("Fixture server player missing for elytra");
                player.equipStack(EquipmentSlot.CHEST, expectedChest.copy());
            });
        }

        void capture(int id, String state, boolean expectedVisible) throws Exception {
            capture(id, state, expectedVisible, expectedVisible);
        }

        void capture(int id, String state, boolean expectedEquipped, boolean expectedVisible) throws Exception {
            BufferedImage pixels;
            Path file = output.resolve(id + "-" + state + ".png");
            try (var screenshot = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                screenshot.writeTo(file);
                pixels = new BufferedImage(screenshot.getWidth(), screenshot.getHeight(), BufferedImage.TYPE_INT_ARGB);
                for (int y = 0; y < pixels.getHeight(); y++) for (int x = 0; x < pixels.getWidth(); x++)
                    pixels.setRGB(x, y, screenshot.getColorArgb(x, y));
            }
            JsonObject row = new JsonObject();
            row.addProperty("id", id); row.addProperty("state", state); row.addProperty("file", file.getFileName().toString());
            row.addProperty("width", pixels.getWidth()); row.addProperty("height", pixels.getHeight()); row.addProperty("sha256", hash(file));
            row.addProperty("perspective", client.options.getPerspective().name()); row.add("runtime", menus.cosmeticSnapshot());
            row.addProperty("chestItem", Registries.ITEM.getId(client.player.getEquippedStack(EquipmentSlot.CHEST).getItem()).toString());
            row.addProperty("showCloakOnElytra", (Boolean) LunarGlobalSettingsPage.create().value("showCloakOnElytra"));
            int purple = 0, changes = 0, addedPurple = 0;
            String baselineKey = id + (state.startsWith("elytra-") ? ":elytra" : ":ordinary");
            var baseline = baselines.get(baselineKey);
            // This broad central rectangle includes the whole ordinary player and attached particles.
            int x0 = pixels.getWidth() / 4, x1 = pixels.getWidth() * 3 / 4;
            int y0 = pixels.getHeight() / 10, y1 = pixels.getHeight() * 9 / 10;
            row.addProperty("x0", x0); row.addProperty("x1", x1); row.addProperty("y0", y0); row.addProperty("y1", y1);
            for (int y = y0; y < y1; y++) for (int x = x0; x < x1; x++) {
                int pixel = pixels.getRGB(x, y);
                boolean isPurple = purple(pixel);
                if (isPurple) purple++;
                if (baseline != null) {
                    int previous = baseline.getRGB(x, y);
                    if (distance(previous, pixel) >= 35) {
                        changes++;
                        if (isPurple && !purple(previous)) addedPurple++;
                    }
                }
            }
            row.addProperty("purplePixels", purple); row.addProperty("changedPixels", changes); row.addProperty("addedPurplePixels", addedPurple);
            if (state.endsWith("baseline")) baselines.put(baselineKey, pixels);
            boolean persisted = menus.wardrobe().equipped().asList().stream()
                    .anyMatch(value -> value.getAsJsonObject().get("id").getAsInt() == id);
            row.addProperty("equipped", persisted);
            boolean visible = (!expectedVisible || changes >= 16 && addedPurple >= 4) && persisted == expectedEquipped;
            if (state.equals("elytra-disabled")) visible &= addedPurple < 4;
            row.addProperty("passed", visible); observations.add(row); write();
            plan.assertThat("cosmetics-world-" + id + "-" + state + "-native-pixels", visible,
                    file + "; main framebuffer changes=" + changes + ", added purple texels=" + addedPurple);
        }

        void restore() throws Exception {
            if (!initialized || restored || restoring) return;
            restoring = true;
            // The initial server task owns the equipment snapshot. Do not iterate its map
            // while that task is still capturing or clearing stacks after an interrupted scene.
            restoreStep(() -> { if (server != null) server.join(); });
            restoreStep(() -> client.setScreen(null));
            restoreStep(() -> {
                client.options.setPerspective(perspective); client.options.hudHidden = hudHidden;
                client.options.getFov().setValue(fov); client.player.setYaw(yaw); client.player.setPitch(pitch);
                client.gameRenderer.onCameraEntitySet(client.player);
            });
            var globals = LunarGlobalSettingsPage.create();
            for (var setting : globalsBefore.entrySet()) restoreStep(() -> globals.update(setting.getKey(),
                    dev.renderhud.menu.LunarGlobalSettingsCatalog.setting(setting.getKey()).encode(setting.getValue())));
            restoreStep(() -> restoreFile(wardrobeFile, wardrobeBytes));
            restoreStep(() -> restoreFile(globalsFile, globalsBytes));
            restoreStep(() -> {
                menus.wardrobe().reload();
                if (!wardrobeBefore.equals(menus.wardrobe().state())) throw new IllegalStateException("Wardrobe restoration differs");
            });
            restoreStep(() -> {
                var uuid = client.player.getUuid();
                server = client.getServer().submit(() -> {
                    var player = client.getServer().getPlayerManager().getPlayer(uuid);
                    if (player == null) throw new IllegalStateException("Server player unavailable during restore");
                    for (var value : equipment.entrySet()) player.equipStack(value.getKey(), value.getValue().copy());
                });
            });
            restoreStep(this::write);
            if (restorationFailure != null) throw restorationFailure;
        }

        void restoreStep(ModuleEvidence.CheckedAction action) {
            try { action.run(); }
            catch (Exception failure) {
                if (restorationFailure == null) restorationFailure = failure;
                else if (restorationFailure != failure) restorationFailure.addSuppressed(failure);
            }
        }

        void finishRestore() throws Exception {
            server.join();
            if (restorationFailure != null) throw restorationFailure;
            if (!Arrays.equals(wardrobeBytes, read(wardrobeFile)) || !Arrays.equals(globalsBytes, read(globalsFile)))
                throw new IllegalStateException("Exact wardrobe/global bytes were not restored");
            var globals = LunarGlobalSettingsPage.create();
            for (var setting : globalsBefore.entrySet()) if (!java.util.Objects.equals(setting.getValue(), globals.value(setting.getKey())))
                throw new IllegalStateException("Live global setting restoration differs: " + setting.getKey());
            for (var value : equipment.entrySet()) if (!ItemStack.areEqual(value.getValue(), client.player.getEquippedStack(value.getKey())))
                throw new IllegalStateException("Client equipment restoration differs: " + value.getKey());
            if (client.options.getPerspective() != perspective || client.options.hudHidden != hudHidden
                    || client.options.getFov().getValue() != fov || client.player.getYaw() != yaw || client.player.getPitch() != pitch)
                throw new IllegalStateException("Camera/options restoration differs");
            restored = true; write();
        }

        void write() throws Exception {
            JsonObject report = new JsonObject();
            report.addProperty("artifactSha256", artifactHash); report.addProperty("restored", restored);
            if (restorationFailure != null) report.addProperty("restorationFailure", restorationFailure.toString());
            report.addProperty("scope", "Native player feature in dedicated integrated world; real framebuffer differences, purple pixels, no original-client visual equivalence claim");
            report.add("observations", observations);
            Files.writeString(output.resolve("result.json"), new GsonBuilder().setPrettyPrinting().create().toJson(report) + "\n");
        }
    }

    private static boolean purple(int pixel) {
        int r = pixel >> 16 & 255, g = pixel >> 8 & 255, b = pixel & 255;
        return r > 35 && b > 45 && r > g * 1.15 && b > g * 1.25;
    }
    private static int distance(int a, int b) {
        return Math.abs((a >> 16 & 255) - (b >> 16 & 255)) + Math.abs((a >> 8 & 255) - (b >> 8 & 255)) + Math.abs((a & 255) - (b & 255));
    }
    private static byte[] read(Path file) throws Exception { return Files.exists(file) ? Files.readAllBytes(file) : null; }
    private static void restoreFile(Path file, byte[] bytes) throws Exception {
        if (bytes == null) Files.deleteIfExists(file);
        else { Files.createDirectories(file.getParent()); Files.write(file, bytes); }
    }
    private static String hash(Path file) throws Exception {
        var digest = MessageDigest.getInstance("SHA-256");
        try (var input = Files.newInputStream(file)) { var bytes = new byte[65536]; for (int n; (n = input.read(bytes)) >= 0;) digest.update(bytes, 0, n); }
        return HexFormat.of().formatHex(digest.digest());
    }
}
