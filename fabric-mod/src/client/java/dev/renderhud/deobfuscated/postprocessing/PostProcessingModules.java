package dev.renderhud.deobfuscated.postprocessing;

import com.google.gson.JsonObject;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.colorsaturation.ColorSaturation;
import dev.lunarmodules.modules.menublur.MenuBlur;
import dev.lunarmodules.modules.motionblur.MotionBlur;
import dev.renderhud.client.LunarModsScreen;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsScreen;
import dev.renderhud.deobfuscated.settings.PortableModuleSettingsScreen;
import dev.renderhud.inventorypack.pack.FabricPackOrganizerScreen;
import dev.renderhud.inventorypack.settings.InventoryPackSettingsScreen;
import dev.renderhud.inventorypack.settings.NativeInventorySettingsScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.EnumMap;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Install once from the shared client initializer; all render entry points are mixin-owned. */
public final class PostProcessingModules {
    private static final Logger LOGGER = LoggerFactory.getLogger("renderhud-postprocessing");
    private static Runtime runtime;
    private PostProcessingModules() {}

    public static synchronized void install() {
        if (runtime != null) return;
        Runtime next = new Runtime(MinecraftClient.getInstance());
        next.register();
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
            @Override public Identifier getFabricId() { return Identifier.of("renderhud", "deobfuscated_postprocessing"); }
            @Override public void reload(ResourceManager manager) { next.commands.add(next::invalidate); }
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> onRenderThread(next::close));
        runtime = next;
        PostProcessingEvidence.install();
        dev.renderhud.deobfuscated.postprocessing.world.RecoveredWorldModules.install();
    }

    /** Additional native child screens can opt into a source menu category without changing this package. */
    public static void registerScreen(MenuBlur.Category category, Class<? extends Screen> type) {
        Objects.requireNonNull(category, "category"); Objects.requireNonNull(type, "type");
        Runtime r = runtime;
        if (r == null) throw new IllegalStateException("Install PostProcessingModules first");
        r.commands.add(() -> r.menu.settings().screen(category).registeredClasses().add(type));
    }

    /** Root/custom renderers can skip their legacy dim/blur pass when this frame's background was supplied here. */
    public static boolean isMenuBackgroundManaged(Screen screen) {
        Runtime r = runtime;
        return r != null && r.menuRendered && r.renderedMenuScreen == screen && r.client.currentScreen == screen;
    }

    public static String activeModule() { return runtime == null ? "" : runtime.selected.id; }
    public static String backendFailure(String id) {
        Runtime r = runtime;
        if (r == null) return "";
        for (Effect effect : Effect.values()) if (effect.id.equals(id)) return r.failures.getOrDefault(effect, "");
        return "";
    }

    public static void beginFrame() { if (runtime != null) runtime.beginFrame(); }
    public static void afterWorld(RenderTickCounter counter) { if (runtime != null) runtime.afterWorld(counter); }
    public static void beforeScreen(Screen screen, DrawContext context, float delta) {
        if (runtime != null) runtime.beforeScreen(screen, context, delta);
    }

    record EvidenceSnapshot(long worldFrames, long frames, long passes, long generation, long programBuilds,
                            long targetBuilds, long targetDeletes, long historySeeds, int livePrograms, int liveTargets,
                            int width, int height, int historyFbo, boolean nativeObjectsValid, float menuProgress) {}

    static EvidenceSnapshot evidenceSnapshot(String id) {
        Runtime r = Objects.requireNonNull(runtime, "Postprocessing has not installed");
        Effect effect = java.util.Arrays.stream(Effect.values()).filter(e -> e.id.equals(id)).findFirst().orElseThrow();
        return new EvidenceSnapshot(r.worldFrames, r.frames[effect.ordinal()], r.passes[effect.ordinal()], r.generation,
                r.backend.programBuilds, r.backend.targetBuilds, r.backend.targetDeletes, r.backend.historySeeds,
                r.backend.programs.size(), r.backend.targets.size(), r.width, r.height,
                r.previous == null ? -1 : r.previous.framebuffer().fbo, r.backend.nativeObjectsValid(), r.menu.progress());
    }

    static Framebuffer evidenceOutput() {
        Runtime r = Objects.requireNonNull(runtime);
        return r.backend.targets.stream().filter(t -> t != r.previous).findFirst().orElseThrow().framebuffer();
    }

    static Framebuffer evidenceHistory() { return Objects.requireNonNull(runtime.previous, "No native motion history").framebuffer(); }

    static float[] evidencePhosphor() { return runtime.backend.phosphor(); }

    static <T> T withEvidenceState(Supplier<T> read) {
        var state = runtime.backend.captureState();
        try { return read.get(); }
        finally { runtime.backend.restoreState((dev.lunarmodules.modules.colorsaturation.GpuPipeline.SavedState) state); }
    }

    /** Scoped native primitives for this adapter group's world/HUD backends. */
    public static void withRenderState(Runnable draw) {
        withEvidenceState(() -> { draw.run(); return null; });
    }

    private static void onRenderThread(Runnable action) {
        if (RenderSystem.isOnRenderThread()) action.run(); else RenderSystem.recordRenderCall(action::run);
    }

    private enum Effect {
        NONE("", ""), COLOR("color-saturation", "COLOR_SATURATION"), MOTION("motion-blur", "MOTION_BLUR"), MENU("menu-blur", "MENU_BLUR");
        final String id, sourceId;
        Effect(String id, String sourceId) { this.id = id; this.sourceId = sourceId; }
    }

    private static final class Runtime {
        final MinecraftClient client;
        final MinecraftPostBackend backend = new MinecraftPostBackend();
        final ConcurrentLinkedQueue<Runnable> commands = new ConcurrentLinkedQueue<>();
        final EnumMap<Effect, String> failures = new EnumMap<>(Effect.class);
        final ColorSaturation color;
        final MotionBlur motion;
        final MenuBlur menu;
        final PostProcessingOptions.Color colorOptions = new PostProcessingOptions.Color();
        final PostProcessingOptions.Motion motionOptions = new PostProcessingOptions.Motion();
        final PostProcessingOptions.Menu menuOptions = new PostProcessingOptions.Menu();
        Bridge<PostProcessingOptions.Menu> menuBridge;
        Effect selected = Effect.NONE, owner = Effect.NONE;
        String groupName;
        ColorSaturation.Task colorTask;
        MinecraftPostBackend.Target previous;
        Object world;
        Screen screen, renderedMenuScreen;
        Framebuffer framebuffer;
        int width, height, textureWidth, textureHeight, colorAttachment;
        long generation;
        long worldFrames;
        final long[] frames = new long[Effect.values().length], passes = new long[Effect.values().length];
        float delta;
        boolean worldRendered, menuRendered, seedPrevious, closed;

        Runtime(MinecraftClient client) {
            this.client = client;
            color = new ColorSaturation(backend, MinecraftPostBackend::bundled, new Slot(Effect.COLOR), this::colorContext,
                    task -> colorTask = task, key -> LOGGER.warn("Color saturation warning: {}", key),
                    System::currentTimeMillis, this::colorFrame);
            motion = new MotionBlur(backend, MinecraftPostBackend::bundled, new Slot(Effect.MOTION), this::motionFrame);
            menu = new MenuBlur(backend, MinecraftPostBackend::bundled, new Slot(Effect.MENU), System::currentTimeMillis, this::menuFrame);
            menu.settings().screen(MenuBlur.Category.INVENTORY).registeredClasses().add(HandledScreen.class);
            menu.settings().screen(MenuBlur.Category.PAUSE).registeredClasses().add(GameMenuScreen.class);
            var lunar = menu.settings().screen(MenuBlur.Category.LUNAR).registeredClasses();
            lunar.addAll(List.of(LunarModsScreen.class, DeobfuscatedSettingsScreen.class, PortableModuleSettingsScreen.class,
                    InventoryPackSettingsScreen.class, NativeInventorySettingsScreen.class, FabricPackOrganizerScreen.class));
        }

        void register() {
            var registry = PortableModuleRegistry.instance();
            registry.register(new Bridge<>(this, Effect.COLOR, colorOptions, PostProcessingOptions.Color::new,
                    p -> color.load(p),
                    "Source HSBC math and two-pass POST_1_21_2 graph. Shared native slot: menu > motion > color; spectator shaders remain separate."));
            registry.register(new Bridge<>(this, Effect.MOTION, motionOptions, PostProcessingOptions.Motion::new,
                    p -> {
                        try { motion.load(p, new MotionBlur.Context(false, true, false, false, false)); }
                        catch (IOException failure) { throw new java.io.UncheckedIOException(failure); }
                    },
                    "Source V1/V2/V3 phosphor and three-pass graph. External RGBA8 history starts from the current frame; shared slot: menu > motion > color."));
            menuBridge = new Bridge<>(this, Effect.MENU, menuOptions, PostProcessingOptions.Menu::new,
                    p -> menu.load(p),
                    "Source three blur passes plus blit, category colors and 125ms animation. Native categories are registered classes; title screens keep vanilla backgrounds. Custom screens must skip legacy background passes through isMenuBackgroundManaged().");
            registry.register(menuBridge);
        }

        ColorSaturation.Context colorContext() {
            return new ColorSaturation.Context(client.world != null, client.currentScreen != null, false, false, 28, false, false);
        }
        MotionBlur.Context motionContext() {
            return new MotionBlur.Context(client.world != null, client.currentScreen != null, false, false, false);
        }
        MenuBlur.ColorContext colors() {
            return new MenuBlur.ColorContext(client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(), System::nanoTime);
        }

        void beginFrame() {
            if (closed) return;
            RenderSystem.assertOnRenderThread();
            worldRendered = menuRendered = false;
            renderedMenuScreen = null;
            for (Runnable command; (command = commands.poll()) != null;) command.run();
            if (screen != client.currentScreen) {
                screen = client.currentScreen;
                if (screen == null) menu.screenChanged(null);
                else if (!menu.matchesAny(screen)) menu.stop();
            }
            Framebuffer main = client.getFramebuffer();
            boolean drawable = client.getWindow().getFramebufferWidth() > 0 && client.getWindow().getFramebufferHeight() > 0
                    && main != null && main.viewportWidth > 0 && main.viewportHeight > 0 && main.textureWidth > 0 && main.textureHeight > 0;
            if (world != client.world || framebuffer != main || drawable && (width != main.viewportWidth || height != main.viewportHeight
                    || textureWidth != main.textureWidth || textureHeight != main.textureHeight || colorAttachment != main.getColorAttachment())) {
                invalidate(); world = client.world; framebuffer = main;
                if (drawable) {
                    width = main.viewportWidth; height = main.viewportHeight;
                    textureWidth = main.textureWidth; textureHeight = main.textureHeight; colorAttachment = main.getColorAttachment();
                }
            }
            Effect desired = Effect.NONE;
            if (drawable && client.world != null && client.getOverlay() == null) {
                if (!failures.containsKey(Effect.MENU) && client.currentScreen != null && menu.matchesAny(client.currentScreen)) desired = Effect.MENU;
                else if (!failures.containsKey(Effect.MOTION) && motion.settings().enabled()) desired = Effect.MOTION;
                else if (!failures.containsKey(Effect.COLOR) && color.settings().enabled()) desired = Effect.COLOR;
            }
            select(desired);
        }

        void select(Effect effect) {
            if (selected == effect) return;
            release(); selected = effect;
        }

        void release() {
            RuntimeException failure = null;
            for (Runnable dispose : List.<Runnable>of(color::invalidate, motion::invalidate, menu::invalidate, this::deletePrevious)) {
                try { dispose.run(); }
                catch (RuntimeException cleanup) {
                    if (failure == null) failure = cleanup; else failure.addSuppressed(cleanup);
                }
            }
            selected = owner = Effect.NONE; groupName = null; seedPrevious = false;
            if (failure != null) throw failure;
        }

        void deletePrevious() {
            if (previous != null) {
                var state = backend.captureState();
                try { backend.deleteTarget((dev.lunarmodules.modules.motionblur.GpuPipeline.Target) previous); }
                finally { previous = null; backend.restoreState((dev.lunarmodules.modules.motionblur.GpuPipeline.SavedState) state); }
            }
        }

        void invalidate() {
            release(); selected = Effect.NONE; failures.clear(); generation++;
        }

        void afterWorld(RenderTickCounter counter) {
            if (closed || client.world == null || client.getOverlay() != null) return;
            worldRendered = true; worldFrames++; delta = counter.getTickDelta(false);
            try {
                long drawsBefore = backend.draws;
                if (selected == Effect.COLOR) {
                    if (colorTask != null) { var task = colorTask; colorTask = null; task.run(); }
                    color.onRenderOrScreenEvent();
                    PostProcessingEvidence.beforePipeline(Effect.COLOR.id);
                    color.render(colorFrame());
                    completed(Effect.COLOR, drawsBefore, 2);
                    PostProcessingEvidence.afterPipeline(Effect.COLOR.id);
                } else if (selected == Effect.MOTION) {
                    motion.onRenderEvent(motionContext());
                    var frame = motionFrame();
                    if (seedPrevious) { backend.seedHistory(previous, client.getFramebuffer()); seedPrevious = false; }
                    PostProcessingEvidence.beforePipeline(Effect.MOTION.id);
                    motion.render(frame);
                    completed(Effect.MOTION, drawsBefore, 3);
                    PostProcessingEvidence.afterPipeline(Effect.MOTION.id);
                }
            } catch (IOException | RuntimeException failure) { failed(selected, failure); }
        }

        void beforeScreen(Screen screen, DrawContext context, float partialTicks) {
            if (closed || !worldRendered || selected != Effect.MENU || client.currentScreen != screen
                    || menuRendered || !menu.matchesAny(screen)) return;
            delta = partialTicks;
            try {
                context.draw();
                long drawsBefore = backend.draws;
                final int[] tint = {0};
                if (menu.matches(MenuBlur.Category.LUNAR, screen)) {
                    menu.consumeLunar(new MenuBlur.LunarConsumer(true, false, false, false, null,
                            screen.width, screen.height), (x, y, w, h, argb) -> tint[0] = argb, colors());
                } else {
                    menu.update(); tint[0] = menu.background(screen, colors()).orElse(0);
                }
                PostProcessingEvidence.beforePipeline(Effect.MENU.id);
                menu.render(menuFrame());
                completed(Effect.MENU, drawsBefore, 4);
                PostProcessingEvidence.afterPipeline(Effect.MENU.id);
                if ((tint[0] >>> 24) != 0) { context.fill(0, 0, screen.width, screen.height, tint[0]); context.draw(); }
                menuRendered = true; renderedMenuScreen = screen;
                // Source alpha clamping is persistent, so expose the clamped values on the next editor rebuild/save.
                menuOptions.blurLunarBackground = menu.settings().screen(MenuBlur.Category.LUNAR).background();
                menuOptions.blurInventoryBackground = menu.settings().screen(MenuBlur.Category.INVENTORY).background();
                menuOptions.blurPauseBackground = menu.settings().screen(MenuBlur.Category.PAUSE).background();
                menuBridge.accepted = PortableSettings.save(menuOptions);
            } catch (IOException | RuntimeException failure) { failed(Effect.MENU, failure); }
        }

        void completed(Effect effect, long drawsBefore, int expectedPasses) {
            long count = backend.draws - drawsBefore;
            if (count != expectedPasses) throw new IllegalStateException("Incomplete " + effect.id + " pipeline: " + count + "/" + expectedPasses + " passes");
            frames[effect.ordinal()]++; passes[effect.ordinal()] += count;
        }

        MinecraftPostBackend.Target main() { return new MinecraftPostBackend.Target(client.getFramebuffer(), false); }
        dev.lunarmodules.modules.colorsaturation.GpuPipeline.Frame colorFrame() {
            Framebuffer main = client.getFramebuffer();
            return new dev.lunarmodules.modules.colorsaturation.GpuPipeline.Frame(
                    dev.lunarmodules.modules.colorsaturation.GpuPipeline.Profile.POST_1_21_2, generation,
                    main.viewportWidth, main.viewportHeight, main.textureWidth, main.textureHeight, main(), null, delta);
        }
        dev.lunarmodules.modules.menublur.GpuPipeline.Frame menuFrame() {
            Framebuffer main = client.getFramebuffer();
            return new dev.lunarmodules.modules.menublur.GpuPipeline.Frame(
                    dev.lunarmodules.modules.menublur.GpuPipeline.Profile.POST_1_21_2, generation,
                    main.viewportWidth, main.viewportHeight, main.textureWidth, main.textureHeight, main(), null, delta);
        }
        dev.lunarmodules.modules.motionblur.GpuPipeline.Frame motionFrame() {
            Framebuffer main = client.getFramebuffer();
            if (previous == null || previous.framebuffer().viewportWidth != main.viewportWidth
                    || previous.framebuffer().viewportHeight != main.viewportHeight) {
                var state = backend.captureState();
                try {
                    if (previous != null) {
                        backend.deleteTarget((dev.lunarmodules.modules.motionblur.GpuPipeline.Target) previous);
                        previous = null;
                    }
                    previous = backend.createTarget(main.viewportWidth, main.viewportHeight); seedPrevious = true;
                }
                finally { backend.restoreState((dev.lunarmodules.modules.motionblur.GpuPipeline.SavedState) state); }
            }
            return new dev.lunarmodules.modules.motionblur.GpuPipeline.Frame(
                    dev.lunarmodules.modules.motionblur.GpuPipeline.Profile.POST_1_21_2, generation,
                    main.viewportWidth, main.viewportHeight, main.textureWidth, main.textureHeight, main(), previous, delta);
        }

        void failed(Effect effect, Exception failure) {
            failures.put(effect, failure.getMessage() == null ? failure.getClass().getSimpleName() : failure.getMessage());
            LOGGER.error("Native {} pipeline suspended until settings change, reload, world/size change or Reload shaders", effect.id, failure);
            try { release(); }
            catch (RuntimeException cleanup) { LOGGER.error("Could not finish disposing {} GPU objects", effect.id, cleanup); }
            menuRendered = false;
        }

        void close() {
            if (closed) return;
            closed = true; commands.clear(); colorTask = null; release();
        }

        private final class Slot implements ColorSaturation.ShaderSlot, MotionBlur.ShaderSlot, MenuBlur.ShaderSlot {
            final Effect effect;
            Slot(Effect effect) { this.effect = effect; }
            public boolean shaderActive() { return owner != Effect.NONE; }
            public boolean shaderGroupPresent() { return groupName != null; }
            public String shaderGroupName() { return groupName; }
            public void claimPostEffectSlot(String legacyId, String coreId, String modernId) {
                if (selected != effect) throw new IllegalStateException("Unselected shader claimant: " + effect.id);
                owner = effect; groupName = modernId;
            }
            public void stopUseShader() {
                // A disabled inactive module must not evict another module or a vanilla spectator effect.
                if (owner == effect) { owner = Effect.NONE; groupName = null; }
            }
            public void missingShaderGroup(String module, String message) { throw new IllegalStateException(module + ": " + message); }
        }
    }

    private static final class Bridge<T extends PostProcessingOptions.Options> implements ModuleBridge {
        final Runtime runtime;
        final Effect effect;
        final T options;
        final Supplier<T> factory;
        final Consumer<Properties> apply;
        final String limitations;
        JsonObject accepted;

        Bridge(Runtime runtime, Effect effect, T options, Supplier<T> factory, Consumer<Properties> apply, String limitations) {
            this.runtime = runtime; this.effect = effect; this.options = options; this.factory = factory;
            this.apply = apply; this.limitations = limitations; accepted = PortableSettings.save(options);
        }
        public String id() { return effect.id; }
        public String sourceId() { return effect.sourceId; }
        public Object settings() { return options; }
        public boolean enabled() { return save().get("enabled").getAsBoolean(); }
        public void enabled(boolean value) { PortableSettings.change(options, "enabled", Boolean.toString(value)); changed(); }
        public JsonObject save() { return PortableSettings.save(options); }
        public void load(JsonObject values) {
            T candidate = factory.get(); PortableSettings.load(candidate, values); candidate.properties();
            PortableSettings.load(options, PortableSettings.save(candidate)); changed();
        }
        public void changed() {
            final Properties values;
            try { values = options.properties(); }
            catch (RuntimeException failure) { PortableSettings.load(options, accepted); throw failure; }
            JsonObject next = save();
            if (next.equals(accepted)) return;
            accepted = next;
            runtime.commands.add(() -> {
                runtime.failures.remove(effect);
                try { apply.accept(values); }
                catch (RuntimeException failure) { runtime.failed(effect, failure); }
            });
        }
        public List<Action> actions() {
            return List.of(new Action("Reload shaders / clear history", () -> runtime.commands.add(runtime::invalidate)));
        }
        public String limitations() {
            String failure = runtime.failures.get(effect);
            return limitations + " Replay/rewind context providers are unavailable."
                    + (failure == null ? "" : " Backend suspended: " + failure);
        }
        public void disconnected() { if (effect == Effect.COLOR) runtime.commands.add(runtime::invalidate); }
    }
}
