package dev.renderhud.deobfuscated.movement;

import dev.lunarmodules.core.HudRenderGate;
import dev.lunarmodules.modules.freelook.CameraInput;
import dev.lunarmodules.modules.freelook.CameraTransition;
import dev.lunarmodules.modules.freelook.FreelookModule;
import dev.lunarmodules.modules.snaplook.SnaplookModule;
import dev.lunarmodules.modules.togglesneak.ToggleSneak;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.ControlsOptionsScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** Combined native boundary; the imported portable modules retain all gameplay policies. */
public final class MovementModules {
    /** Services absent from vanilla have an explicit provider, rather than server-name guesses. */
    public interface Observations {
        default boolean replaying() { return false; }
        default boolean replayFixedToPlayer() { return false; }
        default boolean emoteOwnsPerspective() { return false; }
        default boolean emoteForcedThirdPerson() { return false; }
        default boolean hypixel() { return false; }
        default ToggleSneak.Screen screen(Screen screen) {
            return screen == null ? ToggleSneak.Screen.NONE : ToggleSneak.Screen.OTHER;
        }
        /** Native text-entry screen suppression; source C_00540 type mapping is unavailable. */
        default boolean recentTextScreen(Screen screen) { return screen instanceof ChatScreen; }
        /** The source enum equality is unresolved; vanilla uses the immediate-binding path. */
        default boolean deferredToggleBindingApplication() { return false; }
        default long hudNanoseconds() { return System.nanoTime(); }
        default double hudTextureZ() { return 0; }
        default boolean hudTexturePipelinePredicate() { return false; }
        default boolean toggleHudVisible() { return true; }
        default HudRenderGate.Frame hudFrame(MinecraftClient client) {
            return new HudRenderGate.Frame(false, client.getDebugHud().shouldShowDebugHud(), false,
                    false, false, false, client.options.hudHidden, false, false, true);
        }
        default void freelookCallbacks(List<CameraInput.Callback> callbacks) {}
        default void snaplookCallbacks(List<dev.lunarmodules.modules.snaplook.CameraInput.Callback> callbacks) {}
    }

    private static Observations observations = new Observations() {};
    private static final Set<Integer> SCANCODES = new HashSet<>();
    private static boolean installed;
    private static boolean transitionFromFirstPerson;
    private static long recentTextScreenNanos;
    private static CameraTransition transition;
    private static FreelookModule freelook;
    private static SnaplookModule snaplook;
    private static ToggleSneakBridge toggle;
    private static FreelookBridge freelookBridge;
    private static SnaplookBridge snaplookBridge;

    private MovementModules() {}
    public static Observations observations() { return observations; }
    /** Install before startup if the provider selects the source's deferred binding branch. */
    public static void observations(Observations provider) {
        Objects.requireNonNull(provider);
        if (installed && provider.deferredToggleBindingApplication() != observations.deferredToggleBindingApplication())
            throw new IllegalStateException("ToggleSneak version branch must be selected before install");
        observations = provider;
    }

    /** Root calls once during client initialization; registry supplies tick/render/persistence. */
    public static synchronized void install() {
        if (installed) return;
        var backend = new CameraBackend();
        transition = new CameraTransition(System::currentTimeMillis);
        freelook = new FreelookModule(new FreelookModule.Settings(), backend, transition,
                System::currentTimeMillis, System::nanoTime);
        snaplook = new SnaplookModule(new SnaplookModule.Settings(), backend, new SnaplookModule.Transition() {
            public void start() { transition.start(); }
            public void stop() { transition.stop(); }
        }, System::currentTimeMillis, System::nanoTime);
        toggle = new ToggleSneakBridge(observations.deferredToggleBindingApplication());
        freelookBridge = new FreelookBridge(); snaplookBridge = new SnaplookBridge();
        var registry = PortableModuleRegistry.instance();
        registry.register(freelookBridge); registry.register(snaplookBridge); registry.register(toggle);
        freelookBridge.installBinding(); snaplookBridge.installBindings(); toggle.installBindings();
        installed = true;
        MovementEvidence.install();
    }

    public static boolean ready() { return installed; }
    public static FreelookModule freelook() { return freelook; }
    public static SnaplookModule snaplook() { return snaplook; }
    public static ToggleSneak toggleSneak() { return toggle == null ? null : toggle.module(); }
    public static CameraTransition transition() { return transition; }
    static ToggleSneakBridge toggleBridge() { return toggle; }
    public static boolean scancodeDown(int scan) { return SCANCODES.contains(scan); }

    public static void bindingChanged(KeyBinding binding, InputUtil.Key key) {
        if (!ready()) return;
        if (freelookBridge.binding.changed(binding, key)) return;
        if (snaplookBridge.third.changed(binding, key) || snaplookBridge.forward.changed(binding, key)) return;
        toggle.bindingChanged(binding, key);
    }

    public static void openControls() {
        MinecraftClient client = MinecraftClient.getInstance();
        client.setScreen(new ControlsOptionsScreen(client.currentScreen, client.options));
    }

    /** HEAD listeners run after priority-1000 observational mixins; only portable policy cancels. */
    public static boolean key(long window, int key, int scan, int action) {
        MovementEvidence.nativeKey(window, key, scan, action);
        if (!ready()) return false;
        MinecraftClient client = MinecraftClient.getInstance();
        if (window != client.getWindow().getHandle()) return false;
        if (action == GLFW.GLFW_RELEASE) SCANCODES.remove(scan);
        else if (action == GLFW.GLFW_PRESS || action == GLFW.GLFW_REPEAT) SCANCODES.add(scan);
        if (action != GLFW.GLFW_PRESS && action != GLFW.GLFW_REPEAT && action != GLFW.GLFW_RELEASE) return false;
        boolean pressed = action != GLFW.GLFW_RELEASE;
        InputUtil.Key nativeKey = InputUtil.fromKeyCode(key, scan);
        boolean cancelled = toggle.module().onKeyboard(new MovementGame(client),
                pressed ? ToggleSneak.Action.DOWN : ToggleSneak.Action.UP, MovementGame.logical(nativeKey));
        MovementEvidence.keyboardCancellation(cancelled);
        dispatchCamera(MovementKeys.portable(nativeKey), pressed, client);
        MovementEvidence.nativeKeyResult(cancelled, nativeKey, recentTextScreenNanos);
        return cancelled;
    }

    public static boolean mouse(long window, int button, int action) {
        if (!ready() || button < 0 || button >= 16 || action != GLFW.GLFW_PRESS && action != GLFW.GLFW_RELEASE) return false;
        MinecraftClient client = MinecraftClient.getInstance();
        if (window != client.getWindow().getHandle()) return false;
        boolean cancelled = toggle.module().onMouse(new MovementGame(client),
                action == GLFW.GLFW_PRESS ? ToggleSneak.Action.DOWN : ToggleSneak.Action.UP, button);
        dispatchCamera(CameraInput.Key.fromMouse(button), action == GLFW.GLFW_PRESS, client);
        return cancelled;
    }

    private static void dispatchCamera(CameraInput.Key key, boolean pressed, MinecraftClient client) {
        if (key == null || key == CameraInput.Key.KEY_NONE) return;
        var input = new CameraInput.Snapshot(client.currentScreen != null, recentTextScreenNanos,
                configured -> MovementKeys.down(client, configured));
        var player = client.player == null ? null : new FreelookModule.Player(client.player.getYaw(), client.player.getPitch(),
                observations.emoteOwnsPerspective(), observations.emoteForcedThirdPerson());
        freelook.onKey(MovementKeys.configuredEvent(freelook.settings().freelook, key), pressed, input, player, replay());
        var snapInput = new dev.lunarmodules.modules.snaplook.CameraInput.Snapshot(input.screenOpen(), input.lastC00540ScreenNanos(),
                configured -> MovementKeys.down(client, CameraInput.Key.valueOf(configured.name())));
        // Canonicalize Super key aliases without conflating the modules' separate symbolic enums.
        CameraInput.Key snapEvent = key;
        if (MovementKeys.nativeKey(CameraInput.Key.valueOf(snaplook.settings().thirdPersonKey.name())).equals(MovementKeys.nativeKey(key)))
            snapEvent = CameraInput.Key.valueOf(snaplook.settings().thirdPersonKey.name());
        else if (MovementKeys.nativeKey(CameraInput.Key.valueOf(snaplook.settings().forwardPersonKey.name())).equals(MovementKeys.nativeKey(key)))
            snapEvent = CameraInput.Key.valueOf(snaplook.settings().forwardPersonKey.name());
        snaplook.onKey(dev.lunarmodules.modules.snaplook.CameraInput.Key.valueOf(snapEvent.name()), pressed, snapInput,
                new SnaplookModule.Context(freelook.isEnabled(),
                        dev.lunarmodules.modules.snaplook.CameraInput.Key.valueOf(freelook.settings().freelook.name()),
                        observations.replaying(), observations.replayFixedToPlayer()));
        var freelookCallbacks = freelook.drainKeyCallbacks();
        var snaplookCallbacks = snaplook.drainKeyCallbacks();
        MovementEvidence.callbacks(freelookCallbacks, snaplookCallbacks);
        observations.freelookCallbacks(freelookCallbacks);
        observations.snaplookCallbacks(snaplookCallbacks);
    }

    private static FreelookModule.Replay replay() { return new FreelookModule.Replay(observations.replaying(), observations.replayFixedToPlayer()); }

    /** Existing vanilla mouse sensitivity, smoothing, spyglass and global invert-Y have already run. */
    public static boolean rotate(ClientPlayerEntity player, double yaw, double pitch) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!ready() || player != client.player) return false;
        // Native changeLookDirection uses .15 degrees/unit. The portable event uses /8;
        // normalize units into its positive-down branch instead of guessing the missing version predicate.
        return freelook.onRotationInput((float) (yaw * 1.2D), (float) (pitch * 1.2D),
                new FreelookModule.Version(true), replay());
    }
    public static boolean ownsCamera(Entity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        return ready() && freelook.isEnabled() && freelook.isActive() && !replay().detached()
                && entity == client.player && client.getCameraEntity() == entity;
    }
    /** Native easing consumer: interpolate first-person distance into vanilla's clipped third-person distance. */
    public static float cameraDistance(Entity entity, float vanillaDistance) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!ready() || entity != client.player || client.getCameraEntity() != entity || !transitionFromFirstPerson
                || !transition.isAnimating() || !(freelook.isEnabled() && freelook.isActive()
                || snaplook.isEnabled() && snaplook.state().active())) return vanillaDistance;
        return vanillaDistance * transition.value();
    }
    public static boolean cancelPerspectiveCycle() { return ready() && freelook.cancelSecondaryInput(); }

    public static void beforeScreen(Screen next) {
        if (!ready()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (observations.recentTextScreen(client.currentScreen)) recentTextScreenNanos = System.nanoTime();
        if (next != null) freelook.onScreenLifecycleEvent();
    }
    public static void afterScreen() {
        if (!ready()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        toggle.module().onC04420(new MovementGame(client), observations.screen(client.currentScreen));
    }
    public static void beforeMovementInput(ClientPlayerEntity player) {
        if (!ready() || player != MinecraftClient.getInstance().player) return;
        MinecraftClient client = MinecraftClient.getInstance();
        var game = new MovementGame(client);
        toggle.module().onC04508(game);
        // Screen policy is reasserted while a container is ticking; gameplay physical holds
        // continue to use vanilla's own key state rather than a synthetic per-frame release.
        if (client.currentScreen != null) toggle.module().onC04420(game, observations.screen(client.currentScreen));
    }
    public static void afterMovementInput(ClientPlayerEntity player) {
        if (ready() && player == MinecraftClient.getInstance().player) toggle.module().onC04564(new MovementGame(MinecraftClient.getInstance()));
    }

    private static final class CameraBackend implements FreelookModule.CameraBackend, SnaplookModule.CameraBackend {
        public int perspective() { return MinecraftClient.getInstance().options.getPerspective().ordinal(); }
        public void setPerspective(int value) {
            MinecraftClient client = MinecraftClient.getInstance();
            Perspective previous = client.options.getPerspective();
            Perspective next = switch (value) {
                case 0 -> Perspective.FIRST_PERSON;
                case 1 -> Perspective.THIRD_PERSON_BACK;
                case 2 -> Perspective.THIRD_PERSON_FRONT;
                default -> throw new IllegalArgumentException("Unknown source perspective " + value);
            };
            transitionFromFirstPerson = previous.isFirstPerson();
            client.options.setPerspective(next);
            if (previous.isFirstPerson() != next.isFirstPerson())
                client.gameRenderer.onCameraEntitySet(next.isFirstPerson() ? client.getCameraEntity() : null);
        }
        public void requestFullChunkRenderUpdate() { MinecraftClient.getInstance().worldRenderer.scheduleTerrainUpdate(); }
    }

    private static final class FreelookBridge implements ModuleBridge {
        private MovementBinding binding;
        void installBinding() {
            binding = new MovementBinding(this, "Freelook (portable)", CameraInput.Key.KEY_LMENU,
                    () -> freelook.settings().freelook, key -> freelook.settings().freelook = key);
        }
        public String id() { return "freelook"; }
        public String sourceId() { return FreelookModule.ID; }
        public Object settings() { return freelook.settings(); }
        public boolean enabled() { return freelook.isEnabled(); }
        public void enabled(boolean value) { freelook.setEnabled(value); }
        public void changed() {
            MovementKeys.nativeKey(freelook.settings().freelook);
            Objects.requireNonNull(freelook.settings().mode);
            freelook.setEffectiveEnabled(freelook.settings().enabled);
            if (binding != null) binding.apply();
        }
        public List<Action> actions() { return List.of(new Action("Open Minecraft Controls", MovementModules::openControls)); }
        public String limitations() {
            return "Portable camera/input policy with native view rotation and perspective. Rotation units and distance easing are explicit native adaptations; emote/replay providers remain external. See movement/README.md.";
        }
    }
    private static final class SnaplookBridge implements ModuleBridge {
        private MovementBinding third, forward;
        void installBindings() {
            third = new MovementBinding(this, "Snaplook third person (portable)", CameraInput.Key.KEY_LMENU,
                    () -> CameraInput.Key.valueOf(snaplook.settings().thirdPersonKey.name()),
                    key -> snaplook.settings().thirdPersonKey = dev.lunarmodules.modules.snaplook.CameraInput.Key.valueOf(key.name()));
            forward = new MovementBinding(this, "Snaplook front view (portable)", CameraInput.Key.KEY_NONE,
                    () -> CameraInput.Key.valueOf(snaplook.settings().forwardPersonKey.name()),
                    key -> snaplook.settings().forwardPersonKey = dev.lunarmodules.modules.snaplook.CameraInput.Key.valueOf(key.name()));
        }
        public String id() { return "snaplook"; }
        public String sourceId() { return SnaplookModule.ID; }
        public Object settings() { return snaplook.settings(); }
        public boolean enabled() { return snaplook.isEnabled(); }
        public void enabled(boolean value) { snaplook.setEnabled(value); }
        public void changed() {
            MovementKeys.nativeKey(CameraInput.Key.valueOf(snaplook.settings().thirdPersonKey.name()));
            MovementKeys.nativeKey(CameraInput.Key.valueOf(snaplook.settings().forwardPersonKey.name()));
            snaplook.setEffectiveEnabled(snaplook.settings().enabled);
            if (third != null) third.apply();
            if (forward != null) forward.apply();
        }
        public List<Action> actions() { return List.of(new Action("Open Minecraft Controls", MovementModules::openControls)); }
        public String limitations() {
            return "Portable hold/toggle and key-conflict policy; actual native perspectives share Freelook's transition. Original easing consumer, replay and emote runtime are unavailable. See movement/README.md.";
        }
    }
}
