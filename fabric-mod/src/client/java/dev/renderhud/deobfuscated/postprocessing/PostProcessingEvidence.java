package dev.renderhud.deobfuscated.postprocessing;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.motionblur.MotionBlur;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.util.ScreenshotRecorder;
import org.lwjgl.opengl.GL11;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Opt-in observations of the installed GPU path. This contributor never supplies rendered pixels. */
final class PostProcessingEvidence {
    private static final String COLOR = "color-saturation", MOTION = "motion-blur", MENU = "menu-blur";
    private static final List<String> MODULES = List.of(COLOR, MOTION, MENU);
    private static Request request;

    private PostProcessingEvidence() {}

    static void install() {
        if (ModuleEvidence.enabled()) ModuleEvidence.register(plan -> new Scenes(plan).contribute());
    }

    /** Only an armed evidence scene reads pixels; ordinary gameplay performs no readbacks. */
    static void beforePipeline(String id) {
        Request r = request;
        if (r == null || !r.id.equals(id) || r.done || r.failure != null) return;
        try {
            r.input = sample(MinecraftClient.getInstance().getFramebuffer());
            if (id.equals(MOTION)) r.previous = sample(PostProcessingModules.evidenceHistory());
        } catch (RuntimeException failure) { r.failure = failure; }
    }

    static void afterPipeline(String id) {
        Request r = request;
        if (r == null || !r.id.equals(id) || r.done || r.failure != null) return;
        try {
            Pixels output = sample(MinecraftClient.getInstance().getFramebuffer());
            Pixels swap = sample(PostProcessingModules.evidenceOutput());
            Pixels history = id.equals(MOTION) ? sample(PostProcessingModules.evidenceHistory()) : null;
            float[] phosphor = id.equals(MOTION) ? PostProcessingModules.evidencePhosphor() : null;
            r.probe = new Probe(r.input, output, swap, r.previous, history, phosphor);
            // A turn can interpolate from the old camera on its first frame. Observe up to six
            // genuine consecutive frames; retain an unchanged result as an explicit failed assertion.
            r.done = --r.remaining <= 0 || difference(r.input, output) > .15;
        } catch (RuntimeException failure) { r.failure = failure; }
    }

    private static Pixels sample(Framebuffer framebuffer) {
        return PostProcessingModules.withEvidenceState(() -> {
            int alignment = GL11.glGetInteger(GL11.GL_PACK_ALIGNMENT);
            try (var image = ScreenshotRecorder.takeScreenshot(framebuffer)) {
                int width = image.getWidth(), height = image.getHeight();
                if (width < 64 || height < 64) throw new IllegalStateException("Native evidence target is too small: " + width + "x" + height);
                int[] rgb = new int[96 * 64];
                double spread = 0, edges = 0;
                for (int gy = 0; gy < 64; gy++) for (int gx = 0; gx < 96; gx++) {
                    int x = width / 16 + gx * (width * 7 / 8 - 2) / 96;
                    int y = height / 16 + gy * (height * 7 / 8 - 2) / 64;
                    int pixel = image.getColorArgb(x, y);
                    rgb[gy * 96 + gx] = pixel & 0xffffff;
                    int red = pixel >> 16 & 255, green = pixel >> 8 & 255, blue = pixel & 255;
                    spread += Math.max(red, Math.max(green, blue)) - Math.min(red, Math.min(green, blue));
                    edges += distance(pixel, image.getColorArgb(x + 1, y));
                    edges += distance(pixel, image.getColorArgb(x, y + 1));
                }
                return new Pixels(width, height, rgb, spread / rgb.length, edges / (rgb.length * 2));
            } finally { GL11.glPixelStorei(GL11.GL_PACK_ALIGNMENT, alignment); }
        });
    }

    private static double distance(int a, int b) {
        return (Math.abs((a >> 16 & 255) - (b >> 16 & 255))
                + Math.abs((a >> 8 & 255) - (b >> 8 & 255)) + Math.abs((a & 255) - (b & 255))) / 3.0;
    }

    private static double difference(Pixels a, Pixels b) {
        if (a.width != b.width || a.height != b.height) throw new IllegalStateException("Evidence targets have different extents");
        double total = 0;
        for (int i = 0; i < a.rgb.length; i++) total += distance(a.rgb[i], b.rgb[i]);
        return total / a.rgb.length;
    }

    private record Pixels(int width, int height, int[] rgb, double spread, double edgeEnergy) {
        long colors() { return Arrays.stream(rgb).distinct().count(); }
    }
    private record Probe(Pixels input, Pixels output, Pixels swap, Pixels previous, Pixels history, float[] phosphor) {}
    private static final class Request {
        final String id;
        int remaining;
        Pixels input, previous;
        Probe probe;
        RuntimeException failure;
        boolean done;
        Request(String id) { this.id = id; remaining = id.equals(MOTION) ? 6 : 1; }
    }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client = MinecraftClient.getInstance();
        final Map<String, JsonObject> saved = new LinkedHashMap<>();
        PostProcessingModules.EvidenceSnapshot before;
        CompletableFuture<Void> fixture;
        long entered;
        int windowWidth, windowHeight, framebufferWidth, framebufferHeight;
        double x, y, z;
        float yaw, pitch;
        boolean resized, resizeScene;

        Scenes(ModuleEvidence.Plan plan) { this.plan = plan; }

        void contribute() {
            plan.scene("post-010-native-fixture", MODULES, "server-seeded-world-native-gpu",
                    "Isolate the three installed adapters in the real integrated-server fixture; no disk settings writes",
                    () -> {
                        if (client.player == null || client.getServer() == null) throw new IllegalStateException("Postprocessing evidence requires the integrated-server fixture");
                        MODULES.forEach(id -> saved.put(id, bridge(id).save().deepCopy()));
                        windowWidth = client.getWindow().getWidth(); windowHeight = client.getWindow().getHeight();
                        framebufferWidth = client.getFramebuffer().viewportWidth; framebufferHeight = client.getFramebuffer().viewportHeight;
                        x = client.player.getX(); y = client.player.getY(); z = client.player.getZ();
                        yaw = client.player.getYaw(); pitch = client.player.getPitch();
                        client.setScreen(null); isolate(""); reload(COLOR); start(COLOR);
                        fixture = EvidenceWorld.commands(client, List.of("tp @a 0.5 64 0.5 0 5"));
                    }, () -> {
                        healthy();
                        if (!fixture.isDone()) return false;
                        fixture.join();
                        return PostProcessingModules.evidenceSnapshot(COLOR).worldFrames() >= before.worldFrames() + 4;
                    }, () -> {
                        var state = PostProcessingModules.evidenceSnapshot(COLOR);
                        plan.assertThat("post-fixture-no-active-pipeline", PostProcessingModules.activeModule().isEmpty()
                                && state.livePrograms() == 0 && state.liveTargets() == 0, state.toString());
                        Pixels pixels = sample(client.getFramebuffer());
                        plan.assertThat("post-fixture-visible-color", pixels.colors() >= 8 && pixels.spread > 3,
                                "Actual world framebuffer colors=" + pixels.colors() + ", mean channel spread=" + pixels.spread);
                    });

            scene("post-020-color-neutral", COLOR, "Two native passes with neutral source HSBC uniforms",
                    () -> { isolate(COLOR); color(false); }, () -> {
                        checkPipeline(COLOR, 2, 1);
                        plan.assertThat("post-color-neutral-pixels", difference(probe().input, probe().output) <= 1.1,
                                "Same-frame native input/output mean RGB distance=" + difference(probe().input, probe().output));
                    });
            scene("post-021-color-grayscale", COLOR, "Grayscale source fragment changes real world pixels before HUD",
                    () -> color(true), this::checkGrayscale);
            scene("post-022-color-reload", COLOR, "Real Reload shaders action deletes and rebuilds color programs/target",
                    () -> reload(COLOR), () -> { checkGrayscale(); checkRebuilt(COLOR, 2, 1); });

            for (MotionBlur.Type type : MotionBlur.Type.values()) {
                scene("post-03" + type.ordinal() + "-motion-" + type.configId(), MOTION,
                        "Synthetic camera turn through actual " + type + " phosphor/history passes and linked native uniform",
                        () -> { isolate(MOTION); motion(type); }, () -> {
                            checkMotion(type);
                            if (type != MotionBlur.Type.V1) {
                                var state = PostProcessingModules.evidenceSnapshot(MOTION);
                                plan.assertThat("post-motion-" + type.configId() + "-history-preserved", state.historySeeds() == before.historySeeds()
                                                && state.targetBuilds() == before.targetBuilds() && state.programBuilds() == before.programBuilds(),
                                        "Type changes update native uniforms without replacing history: " + state);
                            }
                        });
            }
            scene("post-033-motion-reload", MOTION, "Reload motion shaders and seed fresh native external history",
                    () -> reload(MOTION), () -> {
                        checkMotion(MotionBlur.Type.V3); checkRebuilt(MOTION, 3, 2);
                        plan.assertThat("post-motion-reload-seeded", PostProcessingModules.evidenceSnapshot(MOTION).historySeeds() > before.historySeeds(),
                                "Native current-frame history seed executed after invalidation");
                    });
            scene("post-034-motion-window-resize", MOTION, "Resize actual GLFW window; rebuild sized native targets and reseed motion history",
                    () -> {
                        if (client.getWindow().isFullscreen()) throw new IllegalStateException("Native window resize evidence requires a windowed evidence launch");
                        resized = resizeScene = true;
                        client.getWindow().setWindowedSize(windowWidth > 800 ? windowWidth - 160 : windowWidth + 160,
                                windowHeight > 600 ? windowHeight - 96 : windowHeight + 96);
                    }, () -> {
                        checkMotion(MotionBlur.Type.V3); checkRebuilt(MOTION, 3, 2);
                        var state = PostProcessingModules.evidenceSnapshot(MOTION);
                        Framebuffer history = PostProcessingModules.evidenceHistory();
                        plan.assertThat("post-motion-resize-extents", (state.width() != before.width() || state.height() != before.height())
                                        && state.width() == client.getWindow().getFramebufferWidth() && state.height() == client.getWindow().getFramebufferHeight()
                                        && history.viewportWidth == state.width() && history.viewportHeight == state.height(), state.toString());
                        plan.assertThat("post-motion-resize-seeded", state.historySeeds() > before.historySeeds(), state.toString());
                    });

            scene("post-040-menu-zero-radius", MENU, "Real pause screen; three zero-radius blur passes and blit before widgets/tint",
                    () -> {
                        isolate(MENU); menu(0); client.player.setYaw(0); client.player.setPitch(5);
                        client.setScreen(new GameMenuScreen(true));
                    }, () -> {
                        checkMenu();
                        plan.assertThat("post-menu-zero-radius-pixels", difference(probe().input, probe().output) <= 1.1,
                                "Same-frame zero-radius native input/output distance=" + difference(probe().input, probe().output));
                    });
            scene("post-041-menu-blur", MENU, "Change Radius on existing native programs; observe real pre-tint blur and reduced pixel edges",
                    () -> menu(18), () -> {
                        checkBlur();
                        var state = PostProcessingModules.evidenceSnapshot(MENU);
                        plan.assertThat("post-menu-radius-no-recompile", state.programBuilds() == before.programBuilds()
                                        && state.targetBuilds() == before.targetBuilds(), state.toString());
                    });
            scene("post-042-menu-reload", MENU, "Reload real menu shader graph and resume its source animation on pause screen",
                    () -> reload(MENU), () -> { checkBlur(); checkRebuilt(MENU, 4, 1); });

            plan.scene("post-090-restore", MODULES, "native-gpu-lifecycle-restoration",
                    "Restore runtime preferences, camera/position and original window dimensions without saving synthetic settings",
                    () -> {
                        request = null; client.setScreen(null);
                        if (resized) client.getWindow().setWindowedSize(windowWidth, windowHeight);
                        saved.forEach((id, settings) -> bridge(id).load(settings));
                        fixture = EvidenceWorld.commands(client, List.of("tp @a " + x + " " + y + " " + z + " " + yaw + " " + pitch));
                        start(COLOR);
                    }, () -> {
                        if (!fixture.isDone()) return false;
                        fixture.join();
                        return PostProcessingModules.evidenceSnapshot(COLOR).worldFrames() >= before.worldFrames() + 4
                                && (!resized || client.getFramebuffer().viewportWidth == framebufferWidth
                                && client.getFramebuffer().viewportHeight == framebufferHeight);
                    }, () -> {
                        saved.forEach((id, settings) -> plan.assertThat("post-restore-" + id, bridge(id).save().equals(settings),
                                "Restored original runtime settings; contributor never called registry.save"));
                        request = null;
                    });
        }

        void scene(String sceneId, String id, String description, ModuleEvidence.CheckedAction configure, ModuleEvidence.CheckedAction verify) {
            plan.scene(sceneId, List.of(id), "native-gpu-world-framebuffer", description,
                    () -> { start(id); configure.run(); }, () -> ready(id), verify);
        }

        void start(String id) {
            request = null; resizeScene = false; before = PostProcessingModules.evidenceSnapshot(id); entered = System.nanoTime();
        }

        boolean ready(String id) {
            healthy();
            var state = PostProcessingModules.evidenceSnapshot(id);
            if (request == null && state.frames() >= before.frames() + 4 && id.equals(PostProcessingModules.activeModule())
                    && (!resizeScene || state.width() != before.width() || state.height() != before.height())
                    && (!id.equals(MENU) || System.nanoTime() - entered >= 250_000_000L)) {
                if (id.equals(MOTION)) client.player.setYaw(client.player.getYaw() + 35);
                request = new Request(id);
            }
            if (request != null && request.failure != null) throw new IllegalStateException("Native " + id + " framebuffer probe failed", request.failure);
            if (System.nanoTime() - entered > 12_000_000_000L && (request == null || !request.done))
                throw new IllegalStateException("No completed native " + id + " probe; active=" + PostProcessingModules.activeModule() + "; " + state);
            return request != null && request.done;
        }

        void healthy() {
            for (String id : MODULES) {
                String failure = PostProcessingModules.backendFailure(id);
                if (!failure.isEmpty()) {
                    plan.assertThat("post-" + id + "-backend-failure", false, "Actual backend suspended: " + failure);
                }
            }
        }

        void checkPipeline(String id, int passCount, int targets) {
            healthy();
            var state = PostProcessingModules.evidenceSnapshot(id);
            plan.assertThat("post-" + id + "-backend-healthy", PostProcessingModules.backendFailure(id).isEmpty(), "No backend suspension");
            plan.assertThat("post-" + id + "-native-passes", state.frames() >= before.frames() + 4
                            && state.passes() - before.passes() == (state.frames() - before.frames()) * passCount,
                    "Completed native world/screen frames and fullscreen draws: before=" + before + ", after=" + state);
            plan.assertThat("post-" + id + "-native-objects", state.nativeObjectsValid()
                            && state.livePrograms() == passCount && state.liveTargets() == targets,
                    "Linked GL programs, complete FBOs and valid attachment textures: " + state);
            plan.assertThat("post-" + id + "-visible-native-output", probe().input.colors() >= 8 && probe().output.colors() >= 8,
                    "Sampled actual frame before/after effect: " + probe().input.colors() + "/" + probe().output.colors() + " colors");
            plan.assertThat("post-" + id + "-final-blit", difference(probe().swap, probe().output) <= 1.1,
                    "Actual swap/main mean RGB distance=" + difference(probe().swap, probe().output));
        }

        void checkGrayscale() {
            checkPipeline(COLOR, 2, 1);
            plan.assertThat("post-color-grayscale-pixels", probe().input.spread > 3 && probe().output.spread <= 1.1
                            && difference(probe().input, probe().output) > 1,
                    "Native fragment input/output channel spreads=" + probe().input.spread + "/" + probe().output.spread
                            + ", mean RGB distance=" + difference(probe().input, probe().output));
        }

        void checkMotion(MotionBlur.Type type) {
            checkPipeline(MOTION, 3, 2);
            float[] value = probe().phosphor;
            plan.assertThat("post-motion-" + type.configId() + "-linked-uniform", Math.abs(value[0] - MotionBlur.phosphor(8, type)) < .0001
                            && Math.abs(value[1] - type.ordinal()) < .0001 && Math.abs(value[2]) < .0001,
                    "glGetUniformfv(Phosphor)=" + Arrays.toString(value));
            plan.assertThat("post-motion-" + type.configId() + "-temporal-pixels", difference(probe().input, probe().output) > .15
                            && difference(probe().previous, probe().input) > .15,
                    "Actual native camera-turn input/output/history distances=" + difference(probe().input, probe().output)
                            + "/" + difference(probe().previous, probe().input));
            plan.assertThat("post-motion-" + type.configId() + "-history-written", difference(probe().history, probe().output) <= 1.1,
                    "Actual external history/main mean RGB distance=" + difference(probe().history, probe().output));
        }

        void checkMenu() {
            checkPipeline(MENU, 4, 1);
            plan.assertThat("post-menu-native-background-managed", client.currentScreen instanceof GameMenuScreen
                            && PostProcessingModules.isMenuBackgroundManaged(client.currentScreen),
                    "Successful exact-screen GPU processing suppresses vanilla background blur/darkening");
        }

        void checkBlur() {
            checkMenu();
            float progress = PostProcessingModules.evidenceSnapshot(MENU).menuProgress();
            plan.assertThat("post-menu-animation-radius", Math.floor(18 * progress) >= 1,
                    "Source Progress=" + progress + "; source intentionally has no final animation snap");
            plan.assertThat("post-menu-real-blurred-pixels", difference(probe().input, probe().output) > .15
                            && probe().output.edgeEnergy < probe().input.edgeEnergy * .99,
                    "Same-frame RGB distance=" + difference(probe().input, probe().output) + ", 1px edge energy input/output="
                            + probe().input.edgeEnergy + "/" + probe().output.edgeEnergy + "; sampled before tint/widgets");
        }

        void checkRebuilt(String id, int programs, int targets) {
            var state = PostProcessingModules.evidenceSnapshot(id);
            plan.assertThat("post-" + id + "-rebuilt", state.generation() > before.generation()
                            && state.programBuilds() >= before.programBuilds() + programs
                            && state.targetBuilds() >= before.targetBuilds() + targets && state.targetDeletes() >= before.targetDeletes() + targets,
                    "Actual program/FBO recreation and disposal: before=" + before + ", after=" + state);
        }

        Probe probe() { return request.probe; }
        ModuleBridge bridge(String id) {
            var bridge = PortableModuleRegistry.instance().find(id);
            if (bridge == null) throw new IllegalStateException("Missing installed native postprocessing bridge: " + id);
            return bridge;
        }
        void reload(String id) {
            bridge(id).actions().stream().filter(action -> action.label().equals("Reload shaders / clear history"))
                    .findFirst().orElseThrow().run().run();
        }
        void isolate(String enabled) {
            for (String id : MODULES) if (bridge(id).enabled() != id.equals(enabled)) bridge(id).enabled(id.equals(enabled));
        }
        void color(boolean grayscale) {
            var options = new PostProcessingOptions.Color(); options.enabled = true; options.grayscale = grayscale;
            bridge(COLOR).load(PortableSettings.save(options));
        }
        void motion(MotionBlur.Type type) {
            var options = new PostProcessingOptions.Motion(); options.enabled = true; options.value = 8; options.type = type;
            bridge(MOTION).load(PortableSettings.save(options));
        }
        void menu(int strength) {
            var options = new PostProcessingOptions.Menu(); options.enabled = true; options.blurStrength = strength;
            options.blurPauseBackground = 0; bridge(MENU).load(PortableSettings.save(options));
        }
    }
}
