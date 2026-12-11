package dev.renderhud.client;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.menu.NativeModuleSettings;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.text.Text;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Opt-in GPU checks: native settings edits followed by actual source HUD painters in a joined world. */
public final class HudStyleRuntimeEvidence {
    private static final List<String> IDS = List.of("fps", "clock", "memory", "day-counter", "playtime", "cps",
            "combo", "reach-display", "momentum", "ping", "server-address", "coordinates", "direction-hud",
            "armor-status", "cooldowns", "f3-display", "pack-display", "saturation", "potion-effects", "item-counter",
            "stopwatch", "totem-counter", "keystrokes", "waila", "item-tracker", "toggle-sneak", "audio-subtitles", "minimap");
    private static final int[][] COLORS = {{0xff34e98b, 0xff3259d3, 0xffe746ae}, {0xfff4ab35, 0xff7039b9, 0xff39cde8}};
    private static final int BACKDROP = 0xff11131b;

    private HudStyleRuntimeEvidence() {}

    public static void contribute(ModuleEvidence.Plan plan) {
        var scenes = new Scenes(plan);
        scenes.contribute();
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            try { scenes.restore(); }
            catch (Exception failure) { throw new IllegalStateException("HUD style restoration failed", failure); }
        });
    }

    private record Pixels(int text, int background, int border, double width, double height,
                          int paintedWidth, int paintedHeight, int sourcePixels, int sourceWidth, int sourceHeight) {
        int total() { return text + background + border; }
    }

    private record OwnerState(JsonObject codec, JsonObject fields, boolean enabled) {
        OwnerState(ModuleBridge owner) {
            this(owner.save().deepCopy(), PortableSettings.save(owner.settings()).deepCopy(), owner.enabled());
        }
        boolean matches(ModuleBridge owner) {
            return enabled == owner.enabled() && codec.equals(owner.save())
                    && fields.equals(PortableSettings.save(owner.settings()));
        }
    }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client = MinecraftClient.getInstance();
        final PortableModuleRegistry registry = PortableModuleRegistry.instance();
        final Map<ModuleBridge, OwnerState> owners = new LinkedHashMap<>();
        final Set<ModuleBridge> touched = new LinkedHashSet<>();
        final Set<ModuleBridge> edited = new LinkedHashSet<>();
        final Map<Path, byte[]> files = new LinkedHashMap<>();
        final JsonArray rows = new JsonArray();
        final Path output = Path.of(System.getProperty("renderhud.evidence.output", "module-evidence"));
        ProbeScreen screen;
        Screen previousScreen;
        ModuleBridge bridge;
        NativeModuleSettings.Page page;
        Pixels first, second, thick;
        List<String> colorControls = List.of();
        List<String> thickness = List.of();
        JsonObject row;
        boolean subtitles, captured, restored;

        Scenes(ModuleEvidence.Plan plan) { this.plan = plan; }

        void contribute() {
            for (String id : IDS) {
                if (registry.find(id) == null) continue;
                plan.scene("style-hud-" + id + "-colors-a", List.of(id), "live-world-source-editor-painter-gpu-readback",
                        "Native page edits, first palette; framebuffer readback of the actual registered HUD painter",
                        () -> open(id), this::ready, () -> {
                            first = pixels(0); row.add("firstPalette", json(first));
                            plan.assertThat("style-" + id + "-visible-source-a", first.sourcePixels >= 6,
                                    "Actual source pixels distinct from #11131b: " + first);
                            if (!colorControls.isEmpty()) plan.assertThat("style-" + id + "-visible-colors-a", first.total() >= 6,
                                    "Source HUD framebuffer pixels in the configured palette: " + first);
                            write();
                        });
                plan.scene("style-hud-" + id + "-colors-b", List.of(id), "live-world-native-page-color-change-gpu-readback",
                        "Change every published color control; require palette replacement when applicable and actual source visibility in every mode",
                        () -> { palette(1); reopen(); }, this::ready, () -> {
                            second = pixels(1); row.add("secondPalette", json(second));
                            plan.assertThat("style-" + id + "-visible-source-b", second.sourcePixels >= 6,
                                    "Actual source pixels distinct from #11131b: " + second);
                            if (!colorControls.isEmpty()) {
                                int remaining = pixels(0).total();
                                boolean verified = second.total() >= 6 && remaining < first.total() / 2;
                                plan.assertThat("style-" + id + "-visible-color-change", verified,
                                        "New palette pixels=" + second + "; old palette remaining=" + remaining);
                                row.addProperty("palettePixelsVerified", verified);
                            }
                            write();
                        });
                plan.scene("style-hud-" + id + "-thickness", List.of(id), "live-world-native-page-thickness-gpu-readback",
                        "Increase every published border thickness control; compare actual border-colored pixel area",
                        () -> { setThickness(true); reopen(); }, this::ready, () -> {
                            thick = pixels(1); row.add("thickBorder", json(thick));
                            if (!thickness.isEmpty() && second.border > 0) {
                                plan.assertThat("style-" + id + "-visible-thickness-change", thick.border > second.border * 1.3,
                                        "Border pixel area before=" + second.border + ", after=" + thick.border + "; controls=" + thickness);
                                row.addProperty("thicknessPixelsVerified", true);
                            } else {
                                row.addProperty("thicknessPixelsVerified", false);
                                row.addProperty("thicknessLimit", thickness.isEmpty() ? "Owner publishes no border thickness control"
                                        : "No border palette pixels in this owner mode; visible thickness is unproved");
                            }
                            write();
                        });
                plan.scene("style-hud-" + id + "-scale", List.of(id), "live-world-native-owner-scale-gpu-readback",
                        "Increase actual placement scale through the published page or its typed placement binding",
                        () -> {
                            boolean configured = false;
                            for (var option : options()) if (tail(option.id()).equals("scale") && numeric(option)) {
                                page.update(option.id(), "1.75"); page.tick(); configured = true;
                            }
                            screen.forceScale = configured ? 0 : 1.75f; screen.frames = 0;
                        }, this::ready, () -> {
                            var scaled = pixels(1); row.add("scaled", json(scaled));
                            plan.assertThat("style-" + id + "-visible-scale-change",
                                    scaled.sourcePixels > thick.sourcePixels * 1.3
                                            && (scaled.sourceWidth > thick.sourceWidth * 1.2
                                                || scaled.sourceHeight > thick.sourceHeight * 1.2)
                                            && (colorControls.isEmpty() || scaled.total() > thick.total() * 1.3
                                                && (scaled.paintedWidth > thick.paintedWidth * 1.2
                                                    || scaled.paintedHeight > thick.paintedHeight * 1.2))
                                            && (scaled.width > thick.width * 1.3 || scaled.height > thick.height * 1.3),
                                    "Actual source framebuffer before=" + thick + ", after=" + scaled
                                            + "; source pixels exclude only #11131b; placement bounds are a secondary check"); write();
                        });
            }
            plan.scene("style-hud-restore", IDS, "live-world-hud-style-restoration",
                    "Restore every owner and original portable configuration byte after the GPU checks",
                    this::restore, () -> restored, () -> {
                        for (var entry : owners.entrySet()) plan.assertThat("style-restored-owner-" + entry.getKey().id(),
                                entry.getValue().matches(entry.getKey()),
                                "Complete owner codec, reflected settings and enabled state preserved; touched=" + touched.contains(entry.getKey())
                                        + ", settings edited=" + edited.contains(entry.getKey()));
                        for (var entry : files.entrySet()) plan.assertThat("style-restored-file-" + entry.getKey().getFileName(),
                                entry.getValue() == null ? !Files.exists(entry.getKey())
                                        : Files.isRegularFile(entry.getKey()) && Arrays.equals(entry.getValue(), Files.readAllBytes(entry.getKey())),
                                "Original portable config bytes restored"); write();
                    });
        }

        void open(String id) throws Exception {
            if (!captured) {
                for (var owner : registry.entries()) {
                    owners.put(owner, new OwnerState(owner));
                    var path = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable/" + owner.id() + ".json");
                    for (var file : List.of(path, path.resolveSibling(path.getFileName() + ".tmp")))
                        files.put(file, Files.exists(file) ? Files.readAllBytes(file) : null);
                }
                previousScreen = client.currentScreen;
                subtitles = client.options.getShowSubtitles().getValue(); captured = true;
                client.options.getShowSubtitles().setValue(true);
            }
            for (var owner : registry.entries()) if (owner.enabled()) {
                touched.add(owner); owner.enabled(false);
            }
            bridge = registry.find(id); touched.add(bridge); edited.add(bridge);
            bridge.load(registry.defaults(id));
            if (!bridge.enabled()) bridge.enabled(true);
            if (id.equals("stopwatch")) dev.renderhud.deobfuscated.hud.AdditionalHudModules.stopwatch().addStopwatch(System.currentTimeMillis());
            if (id.equals("item-counter")) {
                var counter = dev.renderhud.deobfuscated.hud.AdditionalHudModules.itemCounter();
                counter.select("minecraft:diamond", true); counter.children().get("minecraft:diamond").setEnabled(true);
                counter.onInventoryChanged();
            }
            page = RecoveredModuleSettingsPages.create(id);
            if (page == null) throw new IllegalStateException("Missing actual settings page for " + id);
            for (var option : options()) {
                String key = tail(option.id());
                if (option.kind() == NativeModuleSettings.Kind.TOGGLE) {
                    if (key.equals("background") || key.equals("border")) page.update(option.id(), "true");
                    if (key.equals("chroma") || key.equals("textShadow") || key.equals("hideZero") || key.equals("iconMode")) page.update(option.id(), "false");
                } else if (key.equals("style") && option.choices().contains("LEGACY")) page.update(option.id(), "LEGACY");
                else if (key.equals("scale") && numeric(option)) page.update(option.id(), "1");
                page.tick();
            }
            configurePreview(id);
            thickness = options().stream().filter(option -> numeric(option)
                    && option.id().toLowerCase(Locale.ROOT).contains("borderthickness")).map(NativeModuleSettings.Option::id).toList();
            row = new JsonObject(); row.addProperty("module", id);
            colorControls = options().stream().filter(option -> option.kind() == NativeModuleSettings.Kind.COLOR)
                    .map(NativeModuleSettings.Option::id).toList();
            row.add("colorControls", new com.google.gson.Gson().toJsonTree(colorControls));
            row.addProperty("paletteCoverage", colorControls.isEmpty() ? "N/A" : "configured source color controls");
            if (colorControls.isEmpty()) {
                row.addProperty("palettePixelsVerified", false);
                row.addProperty("paletteLimit", id.equals("item-tracker")
                        ? "Source painter uses fixed §7/§a/§c/§f formatting colors; no editable source color controls. Visibility and scale require actual non-backdrop pixels."
                        : "Owner publishes no editable source color controls. Visibility and scale require actual non-backdrop pixels.");
            }
            if (id.equals("f3-display")) row.addProperty("previewFixture", "Default Game Info lines; other children disabled; alwaysShow enabled and animations disabled through NativePage");
            if (id.equals("saturation")) row.addProperty("previewFixture", "Numeric HUD child enabled through NativePage");
            row.add("thicknessControls", new com.google.gson.Gson().toJsonTree(thickness)); rows.add(row);
            palette(0); setThickness(false); reopen();
        }

        List<NativeModuleSettings.Option> options() { page.tick(); return List.copyOf(page.options()); }

        void configurePreview(String id) {
            if (id.equals("saturation")) update("numberHud.enabled", "true");
            if (id.equals("f3-display")) {
                update("owner.onlyMoversInF3", "false");
                update("owner.enterAnimationDuration", "0");
                update("owner.exitAnimationDuration", "0");
                for (var option : options()) if (option.id().startsWith("children.") && tail(option.id()).equals("enabled"))
                    update(option.id(), Boolean.toString(option.id().equals("children.default_game_info.enabled")));
                update("children.default_game_info.enabled", "true");
                update("children.default_game_info.alwaysShow", "true");
            }
        }

        void update(String id, String value) {
            if (options().stream().noneMatch(option -> option.id().equals(id)))
                throw new IllegalStateException("Missing source preview fixture control " + bridge.id() + ":" + id);
            page.update(id, value); page.tick();
        }

        void palette(int index) {
            for (var option : options()) if (option.kind() == NativeModuleSettings.Kind.COLOR) {
                String id = option.id().toLowerCase(Locale.ROOT);
                int kind = id.contains("border") ? 2 : id.contains("background") ? 1 : 0;
                page.update(option.id(), String.format("%08X", COLORS[index][kind])); page.tick();
            }
        }

        void setThickness(boolean large) {
            for (var option : options()) if (thickness.contains(option.id())) {
                double value = large ? 3 : .5;
                if (option.kind() == NativeModuleSettings.Kind.SLIDER) value = Math.clamp(value, option.min(), option.max());
                page.update(option.id(), Double.toString(value)); page.tick();
            }
        }

        void reopen() { screen = new ProbeScreen(bridge); client.setScreen(screen); }
        boolean ready() { return client.currentScreen == screen && screen.frames >= 5 && !screen.features.isEmpty(); }

        Pixels pixels(int palette) throws Exception {
            int[] counts = new int[3];
            int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE, maxX = -1, maxY = -1;
            int sourcePixels = 0, sourceMinX = Integer.MAX_VALUE, sourceMinY = Integer.MAX_VALUE, sourceMaxX = -1, sourceMaxY = -1;
            try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                for (int y = 0; y < image.getHeight(); y++) for (int x = 0; x < image.getWidth(); x++) {
                    int pixel = image.getColorArgb(x, y);
                    if ((pixel & 0xffffff) != (BACKDROP & 0xffffff)) {
                        sourcePixels++; sourceMinX = Math.min(sourceMinX, x); sourceMinY = Math.min(sourceMinY, y);
                        sourceMaxX = Math.max(sourceMaxX, x); sourceMaxY = Math.max(sourceMaxY, y);
                    }
                    for (int c = 0; c < 3; c++) if (near(pixel, COLORS[palette][c])) {
                        counts[c]++; minX = Math.min(minX, x); minY = Math.min(minY, y);
                        maxX = Math.max(maxX, x); maxY = Math.max(maxY, y);
                    }
                }
            }
            double width = screen.features.stream().mapToDouble(feature -> feature.drawn().width() * feature.drawn().scale()).sum();
            double height = screen.features.stream().mapToDouble(feature -> feature.drawn().height() * feature.drawn().scale()).sum();
            return new Pixels(counts[0], counts[1], counts[2], width, height,
                    maxX < 0 ? 0 : maxX - minX + 1, maxY < 0 ? 0 : maxY - minY + 1,
                    sourcePixels, sourceMaxX < 0 ? 0 : sourceMaxX - sourceMinX + 1,
                    sourceMaxY < 0 ? 0 : sourceMaxY - sourceMinY + 1);
        }

        void write() throws Exception {
            Files.createDirectories(output);
            var report = new JsonObject(); report.addProperty("schemaVersion", 1);
            report.addProperty("source", "Real ScreenshotRecorder framebuffer pixels after NativeModuleSettings.Page.update and registered source painter");
            report.addProperty("coverageLimit", "HUD editor painters in a joined local world. Palette tests cover the active rendered mode; hidden color branches, multiplayer providers and original-client pixel equivalence require separate scenes.");
            report.addProperty("sourcePixelRule", "All framebuffer pixels with RGB different from the uniform #11131b backdrop; required for visibility and scale even when palette coverage is N/A");
            report.addProperty("restored", restored); report.add("modules", rows);
            Files.writeString(output.resolve("hud-style-pixels.json"), new GsonBuilder().setPrettyPrinting().create().toJson(report) + "\n");
        }

        void restore() throws Exception {
            if (!captured || restored) return;
            var failures = new ArrayList<Exception>();
            attempt(failures, () -> client.setScreen(null));
            for (var owner : touched) attempt(failures, () -> {
                var original = owners.get(owner);
                // Enable-only isolation must not run a codec that normalizes untouched defaults.
                if (edited.contains(owner)) {
                    owner.load(original.codec.deepCopy());
                    PortableSettings.load(owner.settings(), original.fields.deepCopy());
                    owner.changed();
                }
                if (owner.enabled() != original.enabled) owner.enabled(original.enabled);
            });
            for (var entry : files.entrySet()) {
                attempt(failures, () -> {
                    if (entry.getValue() == null) Files.deleteIfExists(entry.getKey());
                    else if (!Files.isRegularFile(entry.getKey()) || !Arrays.equals(entry.getValue(), Files.readAllBytes(entry.getKey()))) {
                        Files.createDirectories(entry.getKey().getParent()); Files.write(entry.getKey(), entry.getValue());
                    }
                });
            }
            attempt(failures, () -> client.options.getShowSubtitles().setValue(subtitles));
            attempt(failures, () -> client.setScreen(previousScreen));
            restored = failures.isEmpty();
            attempt(failures, this::write);
            if (!failures.isEmpty()) {
                restored = false;
                var failure = failures.getFirst(); failures.stream().skip(1).forEach(failure::addSuppressed);
                throw failure;
            }
        }
    }

    /** Only the source owner paints test colors; the uniform backdrop excludes changing world lighting. */
    private static final class ProbeScreen extends Screen implements PortableHudEditor.Host {
        final ModuleBridge bridge;
        List<PortableHudEditor.Feature> features = List.of();
        int frames;
        float forceScale;
        ProbeScreen(ModuleBridge bridge) { super(Text.literal("HUD style GPU evidence: " + bridge.id())); this.bridge = bridge; }
        @Override public boolean shouldPause() { return false; }
        @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            context.fill(0, 0, width, height, BACKDROP);
            features = bridge.hudEditor().render(client, context, client.getRenderTickCounter());
            if (frames == 0) for (int i = 0; i < features.size(); i++) features.get(i).binding()
                    .place(dev.lunarmodules.core.Anchor.TOP_LEFT, 30 + i % 4 * 75, 45 + i / 4 * 45);
            if (forceScale > 0) for (var feature : features) feature.binding().scale(forceScale);
            context.draw(); frames++;
        }
    }

    private static JsonObject json(Pixels pixels) { return new com.google.gson.Gson().toJsonTree(pixels).getAsJsonObject(); }
    private static void attempt(List<Exception> failures, ModuleEvidence.CheckedAction action) {
        try { action.run(); } catch (Exception failure) { failures.add(failure); }
    }
    private static String tail(String path) { return path.substring(path.lastIndexOf('.') + 1); }
    private static boolean numeric(NativeModuleSettings.Option option) {
        return option.kind() == NativeModuleSettings.Kind.SLIDER || option.kind() == NativeModuleSettings.Kind.NUMBER;
    }
    private static boolean near(int actual, int expected) {
        return Math.abs((actual >>> 16 & 255) - (expected >>> 16 & 255)) <= 4
                && Math.abs((actual >>> 8 & 255) - (expected >>> 8 & 255)) <= 4
                && Math.abs((actual & 255) - (expected & 255)) <= 4;
    }
}
