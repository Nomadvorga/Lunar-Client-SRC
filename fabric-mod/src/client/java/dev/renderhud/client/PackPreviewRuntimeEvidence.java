package dev.renderhud.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.modules.packdisplay.PackDisplayModule;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.menu.NativeModuleSettings;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.resource.ResourceType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Explicit ModuleEvidence contribution, with native resource-pack selection and GPU icon readback.
 * Only the editor probe calls hudEditor().render. Live cases observe the normal HUD dispatcher;
 * neither path supplies a Pack, thumbnail, texture registration, or replacement source renderer.
 * The Java-generated checkerboards are disposable resource-pack fixtures, never product assets.
 * Root integration: contribute(plan, client). Run the whole pack-preview- prefix with a fresh
 * renderhud.evidence.output and sceneTimeoutSeconds=120; receipts/screenshots go in pack-preview/.
 */
public final class PackPreviewRuntimeEvidence {
    public static final String PREFIX = "pack-preview-";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final int BACKDROP = 0xff11131b;
    private static final int[][] PALETTES = {{0xff29cbe8, 0xffec6351}, {0xff8cde36, 0xffa43fe1}};
    private static boolean contributed;

    private PackPreviewRuntimeEvidence() { }

    /** Calling this method is the opt-in; it does not require a separate install() or property. */
    public static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) {
        if (contributed) throw new IllegalStateException("Pack preview scenes were already contributed");
        contributed = true;
        Scenes scenes = new Scenes(plan, client);
        scenes.contribute();
        HudRenderCallback.EVENT.register((context, counter) -> scenes.observeLiveFrame());
        ClientTickEvents.END_CLIENT_TICK.register(ignored -> scenes.watchdog());
        ClientLifecycleEvents.CLIENT_STOPPING.register(ignored -> scenes.stop());
    }

    public static void contribute(ModuleEvidence.Plan plan) { contribute(plan, MinecraftClient.getInstance()); }

    private enum Selection { DEFAULT, USER, PRIORITY }
    private enum View { EDITOR, LIVE }
    private record Case(String suffix, Selection selection, View view, String order, boolean icon,
                        String reference, String onCase) {
        String id() { return PREFIX + suffix; }
    }
    private static final List<Case> CASES = List.of(
            new Case("default-editor-on", Selection.DEFAULT, View.EDITOR, "FIRST", true, "default", null),
            new Case("default-editor-off", Selection.DEFAULT, View.EDITOR, "FIRST", false, "default", "default-editor-on"),
            new Case("default-live-on", Selection.DEFAULT, View.LIVE, "FIRST", true, "default", null),
            new Case("default-live-off", Selection.DEFAULT, View.LIVE, "FIRST", false, "default", "default-live-on"),
            new Case("user-editor-on", Selection.USER, View.EDITOR, "FIRST", true, "a", null),
            new Case("user-editor-off", Selection.USER, View.EDITOR, "FIRST", false, "a", "user-editor-on"),
            new Case("user-live-on", Selection.USER, View.LIVE, "FIRST", true, "a", null),
            new Case("user-live-off", Selection.USER, View.LIVE, "FIRST", false, "a", "user-live-on"),
            new Case("priority-first-editor", Selection.PRIORITY, View.EDITOR, "FIRST", true, "b", null),
            new Case("priority-last-editor", Selection.PRIORITY, View.EDITOR, "LAST", true, "a", null),
            new Case("priority-first-live", Selection.PRIORITY, View.LIVE, "FIRST", true, "b", null),
            new Case("priority-last-live", Selection.PRIORITY, View.LIVE, "LAST", true, "a", null));

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client;
        final Path output;
        final JsonArray rows = new JsonArray(), failures = new JsonArray(), restoration = new JsonArray(), edits = new JsonArray();
        final List<FileState> files = new ArrayList<>();
        final List<OwnedFile> fixtureFiles = new ArrayList<>();
        final List<Path> fixtureDirectories = new ArrayList<>();
        final Map<String, Reference> references = new LinkedHashMap<>();
        final Map<String, Measurement> measurements = new LinkedHashMap<>();
        final Map<String, Fixture> fixtures = new LinkedHashMap<>();
        ModuleBridge bridge;
        String artifactSha256;
        JsonObject originalCodec, originalFields;
        boolean originalEnabled, originalHudHidden;
        List<String> originalProfiles, originalLoadedPacks, originalOptionPacks, originalIncompatible;
        Screen originalScreen;
        Field liveFramesField;
        Selection selection;
        List<String> expectedProfiles = List.of();
        CompletableFuture<Void> reload;
        Case current;
        JsonObject row;
        ProbeScreen screen;
        HudPlacement livePlacement;
        Object lastLiveResult;
        Throwable renderFailure;
        long liveFrames, liveBaseline, sceneStarted;
        int nativeSelectionGeneration;
        boolean initialized, currentVerified = true, restoring, restoreReloadStarted, restoreReloadDone, restored, stopping;
        boolean priorReloadFailureRecorded, restoreReloadFailureRecorded;

        Scenes(ModuleEvidence.Plan plan, MinecraftClient client) {
            this.plan = plan; this.client = client;
            Path shared = Path.of(System.getProperty("renderhud.evidence.output", client.runDirectory.toPath().resolve("module-evidence").toString()));
            output = Path.of(System.getProperty("renderhud.packPreviewRuntimeEvidence.output", shared.resolve("pack-preview").toString()))
                    .toAbsolutePath().normalize();
        }

        void contribute() {
            check(!Files.exists(output.resolve("result.json")), "Refusing stale pack-preview output: " + output);
            for (Case test : CASES) plan.scene(test.id(), List.of("pack-display"),
                    test.view == View.EDITOR ? "native-pack-reload-source-editor-painter-gpu-pixels" : "native-pack-reload-normal-live-hud-gpu-pixels",
                    "Native " + test.selection + " resource packs, " + test.order + ", packIcon=" + test.icon
                            + "; " + (test.view == View.EDITOR ? "actual registered editor painter" : "normal HUD callback with no Screen"),
                    () -> guarded(() -> enter(test)), () -> readyGuarded(false), () -> guarded(this::verify));
            plan.scene(PREFIX + "restore", List.of("pack-display"), "native-pack-reload-exact-owner-file-restoration",
                    "Reload original native profiles, restore source settings/options/config bytes, delete only owned fixtures",
                    () -> guarded(this::beginRestore), () -> readyGuarded(true), () -> {
                        write();
                        plan.assertThat(PREFIX + "restored", restored && restoreReloadDone && restorationPassed(),
                                output.resolve("result.json") + "; original native profiles/resources, owner and files restored");
                    });
        }

        void initialize() throws Exception {
            check(client.isOnThread(), "Pack preview requires the client thread");
            check(client.player != null && client.world != null, "Pack preview requires a joined fixture world");
            bridge = PortableModuleRegistry.instance().find("pack-display");
            check(bridge != null && AdditionalHudModules.packDisplay() != null, "Installed Pack Display owner is unavailable");
            originalCodec = bridge.save().deepCopy(); originalFields = PortableSettings.save(bridge.settings()).deepCopy();
            originalEnabled = bridge.enabled(); originalHudHidden = client.options.hudHidden; originalScreen = client.currentScreen;
            originalProfiles = enabledIds(); originalLoadedPacks = loadedIds();
            originalOptionPacks = List.copyOf(client.options.resourcePacks);
            originalIncompatible = List.copyOf(client.options.incompatibleResourcePacks);
            Path config = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable/pack-display.json");
            for (Path path : List.of(config, config.resolveSibling("pack-display.json.tmp"),
                    client.runDirectory.toPath().resolve("options.txt"), client.runDirectory.toPath().resolve("options.txt.tmp")))
                files.add(new FileState(path));
            Class<?> telemetry = Class.forName("dev.renderhud.deobfuscated.hud.HudEvidenceScenes");
            liveFramesField = telemetry.getDeclaredField("FRAMES"); liveFramesField.setAccessible(true);
            var origins = FabricLoader.getInstance().getModContainer("renderhud").orElseThrow().getOrigin().getPaths();
            artifactSha256 = origins.size() == 1 && Files.isRegularFile(origins.getFirst())
                    ? dev.renderhud.deobfuscated.evidence.EvidenceFileHash.sha256(origins.getFirst()) : "development-directory";
            Files.createDirectories(output);
            // Publish restoration ownership before the first fixture or mutable setting is touched.
            initialized = true;
            write();
            createFixture("a", 0); createFixture("b", 1);
            client.options.hudHidden = false;
            bridge.enabled(true);
            edit("hud.anchor", "TOP_LEFT"); edit("hud.x", "30"); edit("hud.y", "60"); edit("hud.scale", "2");
            edit("hud.background", "true"); edit("hud.backgroundColor", "FF11131B");
            edit("hud.backgroundHeight", "24"); edit("hud.border", "false"); edit("hud.brackets", "false");
            edit("hud.textShadow", "false"); edit("packDescription", "false"); edit("moveTitleDown", "true");
            client.getToastManager().clear();
        }

        void createFixture(String key, int palette) throws Exception {
            Path directory = client.getResourcePackDir();
            if (!Files.exists(directory)) { Files.createDirectory(directory); fixtureDirectories.add(directory); }
            Path folder = Files.createTempDirectory(directory, "renderhud-pack-preview-" + key + "-" + UUID.randomUUID().toString().substring(0, 8) + "-");
            fixtureDirectories.add(folder);
            Path metadata = folder.resolve("pack.mcmeta");
            writeOwned(metadata, GSON.toJson(object("pack", object("pack_format",
                    SharedConstants.getGameVersion().getResourceVersion(ResourceType.CLIENT_RESOURCES),
                    "description", "Disposable GPU pack preview checkerboard " + key))).getBytes(StandardCharsets.UTF_8));
            BufferedImage image = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < 64; y++) for (int x = 0; x < 64; x++) image.setRGB(x, y, PALETTES[palette][(x / 8 + y / 8) & 1]);
            var encoded = new java.io.ByteArrayOutputStream();
            check(ImageIO.write(image, "PNG", encoded), "Java PNG encoder is unavailable");
            Path icon = folder.resolve("pack.png"); writeOwned(icon, encoded.toByteArray());
            fixtures.put(key, new Fixture(key, "file/" + folder.getFileName(), folder.toString(), palette, sha256(Files.readAllBytes(icon))));
            write();
        }

        void writeOwned(Path path, byte[] bytes) throws Exception {
            // Never replace an existing file. The ledger is published before writing for partial-I/O cleanup.
            Files.createFile(path);
            OwnedFile owned = new OwnedFile(path); fixtureFiles.add(owned);
            try { Files.write(path, bytes, StandardOpenOption.WRITE); }
            finally { owned.hash = sha256(Files.readAllBytes(path)); }
        }

        void enter(Case test) throws Exception {
            if (!initialized) initialize();
            check(!restoring && !restored, "Pack preview aborted earlier; restoration owns the remaining work");
            check(currentVerified, "Previous pack preview scene timed out or was not verified");
            current = test; currentVerified = false; sceneStarted = System.nanoTime(); renderFailure = null;
            row = object("scene", test.id(), "selection", test.selection.name(), "view", test.view.name(),
                    "order", test.order, "packIcon", test.icon, "reference", test.reference, "status", "pending", "reloadRequested", false);
            rows.add(row);
            edit("packOrder", test.order); edit("packIcon", Boolean.toString(test.icon));
            if (selection != test.selection) select(test.selection);
            row.addProperty("nativeSelectionGeneration", nativeSelectionGeneration);
            if (test.view == View.EDITOR) { screen = new ProbeScreen(this); client.setScreen(screen); }
            else { screen = null; client.setScreen(null); }
            liveBaseline = liveFrames; lastLiveResult = null; livePlacement = null;
            write();
        }

        void select(Selection next) throws Exception {
            check(reload == null || reload.isDone(), "Previous native reload is still running");
            var manager = client.getResourcePackManager(); manager.scanPacks();
            check(manager.getProfile("vanilla") != null, "Minecraft's vanilla native pack is missing");
            List<String> requested = new ArrayList<>();
            for (ResourcePackProfile profile : manager.getProfiles()) {
                check(!(profile.isRequired() && profile.getSource() == ResourcePackSource.SERVER),
                        "Required server pack prevents an isolated default-pack probe");
                if (profile.isRequired() || profile.getId().equals("vanilla")) requested.add(profile.getId());
            }
            if (next != Selection.DEFAULT) requested.add(fixtures.get("a").id);
            if (next == Selection.PRIORITY) requested.add(fixtures.get("b").id);
            for (String key : next == Selection.PRIORITY ? List.of("a", "b") : next == Selection.USER ? List.of("a") : List.<String>of()) {
                var profile = manager.getProfile(fixtures.get(key).id);
                check(profile != null && profile.getCompatibility().isCompatible(), "Native fixture pack discovery/compatibility failed: " + key);
            }
            manager.setEnabledProfiles(requested);
            expectedProfiles = enabledIds();
            selection = next;
            row.add("requestedNativeProfiles", GSON.toJsonTree(requested));
            reload = client.reloadResources();
            nativeSelectionGeneration++;
            row.addProperty("reloadRequested", true);
        }

        void edit(String id, String value) throws Exception {
            NativeModuleSettings.Page page = RecoveredModuleSettingsPages.create("pack-display");
            check(page != null && page.options().stream().anyMatch(option -> option.id().equals(id)), "Missing actual Pack Display page option " + id);
            check(page.enabled(id), "Actual Pack Display page option is unavailable: " + id);
            JsonElement before = GSON.toJsonTree(page.value(id));
            page.update(id, value); page.tick();
            Object actual = page.value(id);
            boolean matches = actual instanceof Number number && !id.toLowerCase(java.util.Locale.ROOT).contains("color")
                    ? Math.abs(number.doubleValue() - Double.parseDouble(value)) < 1e-5
                    : actual instanceof Number number ? number.intValue() == (int) Long.parseUnsignedLong(value, 16)
                    : String.valueOf(actual instanceof Enum<?> choice ? choice.name() : actual).equalsIgnoreCase(value);
            check(matches, "Actual Page.update rejected " + id + "=" + value + "; read=" + actual);
            edits.add(object("id", id, "encoded", value, "before", before, "actual", GSON.toJsonTree(actual), "boundary", "RecoveredModuleSettingsPages.create(pack-display).update"));
        }

        boolean readyGuarded(boolean cleanup) {
            try {
                if (cleanup) return restoreReady();
                check(!restoring && !restored, "Pack preview is restoring after an earlier failure");
                if (renderFailure != null) throw new IllegalStateException("Source editor painter failed", renderFailure);
                if (!reloadComplete()) return false;
                check(enabledIds().equals(expectedProfiles), "Native resource reload changed the requested selection");
                if (current.view == View.EDITOR) return client.currentScreen == screen && screen.frames >= 5 && screen.placement != null;
                return client.currentScreen == null && client.player != null && client.world != null
                        && liveFrames - liveBaseline >= 5 && livePlacement != null;
            } catch (Throwable failure) { fail(failure); throw new IllegalStateException("Pack preview readiness failed", failure); }
        }

        boolean reloadComplete() {
            if (reload != null) { if (!reload.isDone()) return false; reload.join(); }
            return client.getOverlay() == null;
        }

        void observeLiveFrame() {
            if (!initialized || restoring || restored || current == null || current.view != View.LIVE
                    || client.currentScreen != null || client.getOverlay() != null || client.options.hudHidden) return;
            try {
                // Read-only witness from the production PackBridge.render callback, which precedes
                // this observer. This observer issues no draw call and never invokes any painter.
                Object rendered = ((Map<?, ?>) liveFramesField.get(null)).get("pack-display");
                if (rendered instanceof HudPlacement placement && rendered != lastLiveResult) {
                    livePlacement = placement; lastLiveResult = rendered; liveFrames++;
                }
            } catch (Throwable failure) { renderFailure = failure; }
        }

        void verify() throws Exception {
            check(current != null && !restoring, "No active pack preview case");
            PackDisplayModule module = AdditionalHudModules.packDisplay();
            List<ResourcePackProfile> visible = client.getResourcePackManager().getEnabledProfiles().stream()
                    .filter(profile -> !profile.getId().equals("vanilla")
                            && (!profile.isRequired() || profile.getSource() == ResourcePackSource.SERVER)).toList();
            List<String> visibleIds = visible.stream().map(ResourcePackProfile::getId).toList();
            List<String> expectedVisible = current.selection == Selection.DEFAULT ? List.of()
                    : current.selection == Selection.USER ? List.of(fixtures.get("a").id) : List.of(fixtures.get("a").id, fixtures.get("b").id);
            check(visibleIds.equals(expectedVisible), "Unexpected native visible pack priority order: " + visibleIds);
            String expectedId = current.selection == Selection.DEFAULT ? "vanilla" : fixtures.get(current.reference).id;
            ResourcePackProfile profile = client.getResourcePackManager().getProfile(expectedId);
            check(module.selected() != null && module.thumbnail() != null, "Source owner has no real selected pack/thumbnail");
            check(module.selected().name().equals(expectedId.equals("vanilla") ? "vanilla" : profile.getDisplayName().getString()),
                    "Source renderer selected a different native pack: " + module.selected().name());
            check(module.settings().packIcon == current.icon && module.settings().packOrder.name().equals(current.order), "Source owner settings differ from actual page edits");
            List<String> loaded = loadedIds();
            check(loaded.contains(expectedId), "Native resource manager did not load the selected pack: " + loaded);
            row.add("enabledNativeProfiles", GSON.toJsonTree(enabledIds())); row.add("loadedResourcePacks", GSON.toJsonTree(loaded));
            row.add("visiblePriorityLowToHigh", GSON.toJsonTree(visibleIds));
            row.addProperty("selectedNativeProfile", expectedId); row.addProperty("sourceSelectedName", module.selected().name());
            row.addProperty("sourceTexture", module.thumbnail().id()); row.addProperty("nativeReloadCompleted", reloadComplete());
            Reference reference = references.get(current.reference);
            if (reference == null) { reference = reference(current.reference, profile); references.put(current.reference, reference); }
            HudPlacement placement = current.view == View.EDITOR ? screen.placement : livePlacement;
            check(placement != null, "No actual source placement was observed");
            Measurement on = current.onCase == null ? null : measurements.get(current.onCase);
            check(current.icon || on != null, "Icon-off scene requires its matching icon-on framebuffer receipt");
            HudPlacement iconBounds = current.icon ? placement : on.placement;
            Measurement measured = capture(reference, placement, iconBounds);
            measurements.put(current.suffix, measured);
            row.addProperty("sourceFramesAfterEntry", current.view == View.EDITOR ? screen.frames : liveFrames - liveBaseline);
            row.addProperty("livePainterCalledByEvidence", false);
            row.addProperty("matchRatio", measured.ratio());
            if (current.icon) {
                double required = current.reference.equals("default") ? .75 : .9;
                boolean passes = measured.ratio() >= required;
                if (!current.reference.equals("default")) passes &= measured.paletteHits[0] >= reference.points.size() / 4
                        && measured.paletteHits[1] >= reference.points.size() / 4 && measured.otherPaletteHits <= Math.max(2, reference.points.size() / 20);
                plan.assertThat(current.id() + "-icon-pixels", passes,
                        "Actual GPU icon sample matches=" + measured.matches + "/" + measured.samples + "; source texture=" + module.thumbnail().id());
            } else {
                double removedWidth = on.placement.width() - placement.width();
                row.addProperty("removedUnscaledIconWidth", removedWidth);
                row.addProperty("iconOnMatchRatio", on.ratio());
                plan.assertThat(current.id() + "-icon-removed", measured.ratio() < .25 && on.ratio() >= .75
                                && Math.abs(removedWidth - on.placement.height()) < .01,
                        "packIcon false: matches=" + measured.matches + "/" + measured.samples
                                + ", source width delta=" + removedWidth + ", source icon side=" + on.placement.height());
            }
            row.addProperty("status", "passed"); currentVerified = true; write();
        }

        Reference reference(String key, ResourcePackProfile profile) throws Exception {
            BufferedImage image = null;
            try (var pack = profile.createResourcePack()) {
                var root = pack.openRoot("pack.png");
                if (root != null) try (InputStream input = root.get()) { image = ImageIO.read(input); }
            }
            boolean nativeRootImage = image != null;
            String source = profile.getId() + ":pack.png";
            if (image == null) {
                check(key.equals("default"), "Fixture pack.png could not be decoded through the native profile");
                Identifier fallback = Identifier.ofVanilla("textures/misc/unknown_pack.png");
                var resource = client.getResourceManager().getResource(fallback).orElseThrow();
                try (InputStream input = resource.getInputStream()) { image = ImageIO.read(input); }
                source = fallback.toString();
                check(AdditionalHudModules.packDisplay().thumbnail().id().equals(fallback.toString()), "Default source did not select Minecraft's real fallback icon");
            }
            check(image != null, "Native reference icon decode failed");
            List<Point> points = new ArrayList<>();
            int grid = key.equals("default") ? 16 : 8;
            for (int y = 0; y < grid; y++) for (int x = 0; x < grid; x++) {
                int ix = Math.min(image.getWidth() - 1, (int) ((x + .5) / grid * image.getWidth()));
                int iy = Math.min(image.getHeight() - 1, (int) ((y + .5) / grid * image.getHeight()));
                int color = image.getRGB(ix, iy);
                if ((color >>> 24) != 255 || near(color, BACKDROP, 24)) continue;
                if (key.equals("default") && !flatPatch(image, ix, iy, color)) continue;
                points.add(new Point((ix + .5) / image.getWidth(), (iy + .5) / image.getHeight(), color));
            }
            check(points.size() >= 12 && points.stream().map(Point::color).distinct().count() >= 2,
                    "Native icon lacks enough distinct stable pixels for a meaningful GPU comparison");
            JsonObject receipt = object("key", key, "source", source, "nativeRootImagePresent", nativeRootImage,
                    "width", image.getWidth(), "height", image.getHeight(), "stableSamples", points.size());
            if (!key.equals("default")) receipt.addProperty("fixturePngSha256", fixtures.get(key).pngHash);
            row.add("referenceImage", receipt);
            return new Reference(key, List.copyOf(points), receipt);
        }

        Measurement capture(Reference reference, HudPlacement placement, HudPlacement bounds) throws Exception {
            row.add("referenceImage", reference.receipt.deepCopy()); row.add("sourcePlacement", GSON.toJsonTree(placement));
            JsonArray probes = new JsonArray(); int matches = 0, other = 0; int[] palette = new int[2];
            try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                double rx = (double) image.getWidth() / client.getWindow().getScaledWidth();
                double ry = (double) image.getHeight() / client.getWindow().getScaledHeight();
                double left = bounds.screenX() * rx, top = bounds.screenY() * ry;
                double sideX = bounds.height() * bounds.scale() * rx, sideY = bounds.height() * bounds.scale() * ry;
                check(left >= 0 && top >= 0 && left + sideX <= image.getWidth() && top + sideY <= image.getHeight(), "Actual source icon rectangle is outside the framebuffer");
                row.add("framebufferIconRect", object("x", left, "y", top, "width", sideX, "height", sideY));
                for (Point point : reference.points) {
                    int x = (int) Math.floor(left + point.u * sideX), y = (int) Math.floor(top + point.v * sideY);
                    int actual = image.getColorArgb(x, y); boolean matched = near(actual, point.color, 10);
                    if (matched) matches++;
                    if (!reference.key.equals("default")) {
                        int selectedPalette = reference.key.equals("a") ? 0 : 1;
                        for (int c = 0; c < 2; c++) {
                            if (near(actual, PALETTES[selectedPalette][c], 10)) palette[c]++;
                            if (near(actual, PALETTES[1 - selectedPalette][c], 10)) other++;
                        }
                    }
                    probes.add(object("x", x, "y", y, "expectedArgb", hex(point.color), "actualArgb", hex(actual), "matched", matched));
                }
                Path screenshot = output.resolve(current.id() + ".png"); image.writeTo(screenshot);
                row.add("framebuffer", object("file", screenshot.getFileName().toString(), "sha256", sha256(Files.readAllBytes(screenshot)),
                        "width", image.getWidth(), "height", image.getHeight(), "source", "ScreenshotRecorder.takeScreenshot(client.getFramebuffer())"));
            }
            row.add("pixelProbes", probes); row.add("fixturePaletteHits", GSON.toJsonTree(palette)); row.addProperty("otherFixturePaletteHits", other);
            row.addProperty("matchingPixelSamples", matches); row.addProperty("pixelSamples", reference.points.size());
            write();
            return new Measurement(placement, matches, reference.points.size(), palette, other);
        }

        List<String> enabledIds() { return List.copyOf(client.getResourcePackManager().getEnabledIds()); }
        List<String> loadedIds() { return client.getResourceManager().streamResourcePacks().map(pack -> pack.getId()).toList(); }

        void beginRestore() throws Exception {
            if (!initialized || restored || restoring) return;
            restoring = true; sceneStarted = System.nanoTime();
            // Native reloadResources() can return the already active future. Wait for that reload
            // before requesting a distinct reload of the original profiles.
            client.getResourcePackManager().setEnabledProfiles(originalProfiles);
            restoreOptions();
            advanceRestore();
            write();
        }

        boolean restoreReady() throws Exception {
            if (!initialized) return false;
            if (restored) return true;
            if (!restoring) beginRestore();
            advanceRestore();
            return restored;
        }

        void advanceRestore() throws Exception {
            if (!restoring || restored) return;
            if (!restoreReloadStarted) {
                if (reload != null && !reload.isDone()) return;
                if (reload != null) try { reload.join(); }
                catch (Throwable failure) {
                    if (!priorReloadFailureRecorded) {
                        priorReloadFailureRecorded = true;
                        failures.add(object("location", "prior-native-reload", "failure", failure.toString()));
                    }
                }
                if (client.getOverlay() != null) return;
                client.getResourcePackManager().setEnabledProfiles(originalProfiles);
                restoreOptions();
                reload = client.reloadResources(); restoreReloadStarted = true;
                write();
                return;
            }
            if (!reload.isDone()) return;
            try { reload.join(); }
            catch (Throwable failure) {
                if (!restoreReloadFailureRecorded) {
                    restoreReloadFailureRecorded = true;
                    failures.add(object("location", "restore-native-reload", "failure", failure.toString()));
                }
                // File and owner cleanup must still run when native reload fails.
                finishRestore();
                return;
            }
            if (client.getOverlay() != null) return;
            restoreReloadDone = loadedIds().equals(originalLoadedPacks);
            finishRestore();
        }

        void restoreOptions() {
            client.options.resourcePacks.clear(); client.options.resourcePacks.addAll(originalOptionPacks);
            client.options.incompatibleResourcePacks.clear(); client.options.incompatibleResourcePacks.addAll(originalIncompatible);
            client.options.hudHidden = originalHudHidden;
        }

        void finishRestore() {
            if (!initialized || restored) return;
            try {
                restoreStep("source-codec-load", () -> bridge.load(originalCodec.deepCopy()));
                restoreStep("source-public-fields", () -> PortableSettings.load(bridge.settings(), originalFields.deepCopy()));
                restoreStep("source-enabled", () -> bridge.enabled(originalEnabled));
                restoreStep("source-refresh", bridge::changed);
                restoration.add(object("kind", "source-owner", "passed", bridge.save().equals(originalCodec)
                        && PortableSettings.save(bridge.settings()).equals(originalFields) && bridge.enabled() == originalEnabled));
            } catch (Throwable failure) { restoration.add(object("kind", "source-owner", "passed", false, "failure", failure.toString())); }
            finally {
                try {
                    client.getResourcePackManager().setEnabledProfiles(originalProfiles);
                    restoreOptions(); client.setScreen(originalScreen);
                } catch (Throwable failure) { restoration.add(object("kind", "options-and-screen", "passed", false, "failure", failure.toString())); }
                for (FileState file : files) try {
                    file.restore(); restoration.add(object("kind", "exact-file-bytes", "path", file.path.toString(), "passed", file.matches(),
                            "originalExists", file.bytes != null, "originalSha256", file.bytes == null ? null : sha256(file.bytes)));
                } catch (Throwable failure) { restoration.add(object("kind", "exact-file-bytes", "path", file.path.toString(), "passed", false, "failure", failure.toString())); }
                for (OwnedFile file : fixtureFiles) try {
                    if (Files.exists(file.path)) {
                        check(file.hash != null && file.hash.equals(sha256(Files.readAllBytes(file.path))), "Fixture was changed externally; refusing to delete " + file.path);
                        Files.delete(file.path);
                    }
                    restoration.add(object("kind", "delete-owned-fixture", "path", file.path.toString(), "passed", !Files.exists(file.path)));
                } catch (Throwable failure) { restoration.add(object("kind", "delete-owned-fixture", "path", file.path.toString(), "passed", false, "failure", failure.toString())); }
                for (int i = fixtureDirectories.size() - 1; i >= 0; i--) try {
                    Path directory = fixtureDirectories.get(i); Files.deleteIfExists(directory);
                    restoration.add(object("kind", "delete-owned-empty-directory", "path", directory.toString(), "passed", !Files.exists(directory)));
                } catch (Throwable failure) { restoration.add(object("kind", "delete-owned-empty-directory", "path", fixtureDirectories.get(i).toString(), "passed", false, "failure", failure.toString())); }
            }
            try {
                client.getResourcePackManager().scanPacks();
                restoration.add(object("kind", "native-selected-profiles", "passed", enabledIds().equals(originalProfiles), "actual", enabledIds(), "expected", originalProfiles));
                restoration.add(object("kind", "native-loaded-resources", "passed", restoreReloadDone && loadedIds().equals(originalLoadedPacks),
                        "actual", loadedIds(), "expected", originalLoadedPacks));
                restoration.add(object("kind", "option-pack-lists", "passed", client.options.resourcePacks.equals(originalOptionPacks)
                        && client.options.incompatibleResourcePacks.equals(originalIncompatible) && client.options.hudHidden == originalHudHidden));
            } catch (Throwable failure) { restoration.add(object("kind", "native-selection", "passed", false, "failure", failure.toString())); }
            restored = true;
            try { write(); } catch (Exception failure) { failure.printStackTrace(); }
        }

        void restoreStep(String kind, ModuleEvidence.CheckedAction action) {
            try { action.run(); restoration.add(object("kind", kind, "passed", true)); }
            catch (Throwable failure) { restoration.add(object("kind", kind, "passed", false, "failure", failure.toString())); }
        }

        void watchdog() {
            if (!initialized || restored || stopping) return;
            try {
                if (restoring) { advanceRestore(); return; }
                long limit = Math.max(3, Integer.getInteger("renderhud.evidence.sceneTimeoutSeconds", 20)) * 1_000_000_000L;
                if (!currentVerified && sceneStarted != 0 && System.nanoTime() - sceneStarted > limit - 500_000_000L)
                    fail(new IllegalStateException("Pack preview scene deadline; restoring native selection and fixture files"));
            } catch (Throwable failure) {
                failures.add(object("location", "cleanup-watchdog", "failure", failure.toString()));
                if (restoring) finishRestore();
            }
        }

        void guarded(ModuleEvidence.CheckedAction action) throws Exception {
            try { action.run(); }
            catch (Throwable failure) { fail(failure); throw new IllegalStateException("Pack preview action failed", failure); }
        }

        void fail(Throwable failure) {
            failures.add(object("scene", current == null ? "initialize" : current.id(), "failure", failure.toString()));
            if (row != null && !currentVerified) { row.addProperty("status", "failed"); row.addProperty("failure", failure.toString()); }
            try { beginRestore(); } catch (Throwable restoreFailure) { failures.add(object("location", "begin-restore", "failure", restoreFailure.toString())); }
            try { write(); } catch (Exception writeFailure) { writeFailure.printStackTrace(); }
        }

        void stop() {
            if (!initialized || restored) return;
            stopping = true;
            failures.add(object("location", "client-stopping", "failure", "Stopped before the asynchronous native restore scene completed"));
            // Shutdown cannot wait on a resource reload that needs future render/client ticks.
            // Logical profiles, owner settings and exact files still get a synchronous finally path.
            try { client.getResourcePackManager().setEnabledProfiles(originalProfiles); }
            catch (Throwable failure) { failures.add(object("location", "stop-selection", "failure", failure.toString())); }
            finishRestore();
        }

        boolean restorationPassed() {
            if (restoration.isEmpty()) return false;
            for (JsonElement entry : restoration) if (!entry.getAsJsonObject().get("passed").getAsBoolean()) return false;
            return true;
        }

        void write() throws Exception {
            if (!initialized) return;
            boolean complete = rows.size() == CASES.size();
            for (JsonElement entry : rows) complete &= entry.getAsJsonObject().get("status").getAsString().equals("passed");
            JsonObject report = object("schemaVersion", 1, "runner", "PackPreviewRuntimeEvidence", "artifactSha256", artifactSha256,
                    "runtimeNamespace", FabricLoader.getInstance().getMappingResolver().getCurrentRuntimeNamespace(), "finished", restored,
                    "passed", restored && restoreReloadDone && restorationPassed() && failures.isEmpty() && complete,
                    "completeMatrix", complete, "restored", restored && restorationPassed(), "restoreNativeReloadStarted", restoreReloadStarted,
                    "restoreNativeReloadCompleted", restoreReloadDone, "syntheticPackFixtures", true, "physicalInputProof", false,
                    "pixelSource", "Real framebuffer readback after native Page.update and production source painter",
                    "liveProvenance", "Normal HudRenderCallback -> PackBridge.render, witnessed by read-only HudEvidenceScenes.FRAMES placement identity; observer draws nothing",
                    "editorProvenance", "Uniform-backdrop Screen implements PortableHudEditor.Host and calls registered bridge.hudEditor().render once per frame",
                    "plannedScenes", CASES.stream().map(Case::id).toList(), "originalEnabledProfiles", originalProfiles,
                    "originalLoadedResources", originalLoadedPacks);
            report.add("cases", rows.deepCopy()); report.add("pageUpdates", edits.deepCopy()); report.add("failures", failures.deepCopy());
            report.add("restoration", restoration.deepCopy()); report.add("fixtures", GSON.toJsonTree(fixtures.values()));
            report.add("limitations", GSON.toJsonTree(List.of(
                    "Reference icons are decoded from real native profile pack.png or Minecraft's built-in unknown_pack resource; source Pack/Services/texture injection is never used",
                    "Editor and live checks sample stable interior icon pixels; this is not full-image or original-client pixel equivalence",
                    "FIRST/LAST are checked against two native fixture profiles in low-to-high order [A,B]; FIRST expects B and LAST expects A",
                    "Icon-off cases require the matching icon-on case; run the entire pack-preview- prefix and include pack-preview-restore",
                    "Other owners and gameplay rendering are not disabled; occlusion or postprocessing can cause an honest pixel-check failure",
                    "CLIENT_STOPPING restores logical selection, source settings and files, but cannot complete a native GPU reload without further client frames; such shutdown evidence fails",
                    "Process termination cannot execute Java finally; fixture deletion is restricted to ledgered files with unchanged recorded hashes and empty directories created by this contribution")));
            Files.createDirectories(output);
            Path temporary = output.resolve("result.json.tmp"); Files.writeString(temporary, GSON.toJson(report) + "\n", StandardCharsets.UTF_8);
            Files.move(temporary, output.resolve("result.json"), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static final class ProbeScreen extends Screen implements PortableHudEditor.Host {
        final Scenes evidence;
        HudPlacement placement;
        int frames;
        ProbeScreen(Scenes evidence) { super(Text.literal("Pack preview GPU evidence")); this.evidence = evidence; }
        @Override public boolean shouldPause() { return false; }
        @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            context.fill(0, 0, width, height, BACKDROP);
            try {
                List<PortableHudEditor.Feature> features = evidence.bridge.hudEditor().render(client, context, client.getRenderTickCounter());
                if (features.size() == 1) placement = features.getFirst().drawn();
                context.draw(); frames++;
            } catch (Throwable failure) { evidence.renderFailure = failure; }
        }
    }

    private record Fixture(String key, String id, String directory, int palette, String pngHash) { }
    private record Point(double u, double v, int color) { }
    private record Reference(String key, List<Point> points, JsonObject receipt) { }
    private record Measurement(HudPlacement placement, int matches, int samples, int[] paletteHits, int otherPaletteHits) {
        double ratio() { return (double) matches / samples; }
    }
    private static final class OwnedFile {
        final Path path;
        String hash;
        OwnedFile(Path path) { this.path = path; }
    }
    private static final class FileState {
        final Path path;
        final byte[] bytes;
        FileState(Path path) throws IOException { this.path = path; bytes = Files.exists(path) ? Files.readAllBytes(path) : null; }
        void restore() throws IOException {
            if (bytes == null) Files.deleteIfExists(path);
            else { Files.createDirectories(path.getParent()); Files.write(path, bytes); }
        }
        boolean matches() throws IOException { return bytes == null ? !Files.exists(path) : Files.isRegularFile(path) && Arrays.equals(bytes, Files.readAllBytes(path)); }
    }
    private static boolean flatPatch(BufferedImage image, int x, int y, int color) {
        for (int dy = -1; dy <= 1; dy++) for (int dx = -1; dx <= 1; dx++) {
            int pixel = image.getRGB(Math.clamp(x + dx, 0, image.getWidth() - 1), Math.clamp(y + dy, 0, image.getHeight() - 1));
            if ((pixel >>> 24) != 255 || !near(pixel, color, 6)) return false;
        }
        return true;
    }
    private static boolean near(int actual, int expected, int tolerance) {
        return Math.abs((actual >>> 16 & 255) - (expected >>> 16 & 255)) <= tolerance
                && Math.abs((actual >>> 8 & 255) - (expected >>> 8 & 255)) <= tolerance
                && Math.abs((actual & 255) - (expected & 255)) <= tolerance;
    }
    private static String hex(int value) { return String.format(java.util.Locale.ROOT, "%08X", value); }
    private static String sha256(byte[] bytes) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
    private static void check(boolean condition, String message) { if (!condition) throw new AssertionError(message); }
    private static JsonObject object(Object... values) {
        JsonObject result = new JsonObject();
        for (int i = 0; i < values.length; i += 2) result.add((String) values[i], GSON.toJsonTree(values[i + 1]));
        return result;
    }
}
