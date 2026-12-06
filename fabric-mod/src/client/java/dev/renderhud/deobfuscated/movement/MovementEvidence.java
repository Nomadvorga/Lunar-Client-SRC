package dev.renderhud.deobfuscated.movement;

import com.google.gson.JsonObject;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import dev.lunarmodules.modules.freelook.CameraInput;
import dev.lunarmodules.modules.freelook.FreelookModule;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.movement.mixin.KeyBindingAccessor;
import dev.renderhud.inventorypack.settings.InventorySettingsLabels;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWNativeWin32;

import java.awt.MouseInfo;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/** Opt-in synthetic native input, real camera frames, movement packets and server receipts. */
final class MovementEvidence {
    private static long freelookPresses, freelookReleases, thirdPresses, thirdReleases, frontPresses, frontReleases;
    private static long keyboardCancellations;
    private static boolean lastFreelookReleaseQuick;
    private static Fixture activeFixture;

    private MovementEvidence() {}
    static void install() {
        if (!ModuleEvidence.enabled()) return;
        ModuleEvidence.register(MovementEvidence::contribute);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (activeFixture != null) activeFixture.traceWaiting();
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            if (activeFixture != null) {
                try { activeFixture.releaseAll(); }
                finally { activeFixture.restoreInputOptions(); }
            }
        });
    }
    /** Receipt at the existing Keyboard.onKey movement hook, before adapter gates or policy. */
    static void nativeKey(long window, int key, int scan, int action) {
        Fixture f = activeFixture;
        if (f == null || !f.diagnosticsActive) return;
        f.nativeKeys++;
        if (action == GLFW.GLFW_REPEAT) f.nativeRepeats++;
        f.lastNativeKey = "key=" + key + ",scan=" + scan + ",action=" + action
                + ",windowMatches=" + (window == f.client.getWindow().getHandle());
        f.traceNativeKey = action != GLFW.GLFW_REPEAT || f.nativeRepeats <= 3;
        if (f.traceNativeKey) f.trace("native-onKey-received ready=" + MovementModules.ready());
    }
    static void nativeKeyResult(boolean cancelled, InputUtil.Key key, long recentTextScreenNanos) {
        Fixture f = activeFixture;
        if (f != null && f.diagnosticsActive && f.traceNativeKey) f.trace("native-onKey-result cancelled=" + cancelled
                + " logical=" + MovementGame.logical(key) + " portable=" + MovementKeys.portable(key)
                + " textScreenAgeMillis=" + (recentTextScreenNanos == 0 ? "none" : (System.nanoTime() - recentTextScreenNanos) / 1_000_000));
    }
    static void keyboardCancellation(boolean cancelled) {
        if (ModuleEvidence.enabled() && cancelled) keyboardCancellations++;
    }
    static void callbacks(List<CameraInput.Callback> free,
                          List<dev.lunarmodules.modules.snaplook.CameraInput.Callback> snap) {
        if (!ModuleEvidence.enabled()) return;
        for (var callback : free) {
            if (callback.press()) freelookPresses++;
            else { freelookReleases++; lastFreelookReleaseQuick = callback.quickRelease(); }
        }
        for (var callback : snap) {
            if (callback.settingId().equals("thirdPersonKey")) {
                if (callback.press()) thirdPresses++; else thirdReleases++;
            } else if (callback.settingId().equals("forwardPersonKey")) {
                if (callback.press()) frontPresses++; else frontReleases++;
            }
        }
    }

    private static void contribute(ModuleEvidence.Plan plan) {
        Fixture f = new Fixture(MinecraftClient.getInstance());
        activeFixture = f;
        plan.scene("600-freelook-native-orbit", List.of("freelook"), f.inputKind("key-and-mouse-native-camera"),
                "Synthetic native key and mouse input reaches GLFW; rendered view yaw changes while player aim stays fixed",
                f::start, () -> {
                    if (!f.focused()) return false;
                    if (f.stage == 0) { f.stage(1); f.press(KeyEvent.VK_F8); return false; }
                    if (f.stage == 1 && MovementModules.freelook().isActive() && freelookPresses > f.freePressBaseline) {
                        f.stage(2);
                        f.orbitMouse();
                        return false;
                    }
                    return f.stage == 2 && Math.abs(angle(MovementModules.freelook().state().yaw(), f.yaw)) > .5f
                            && close(f.cameraYaw(), MovementModules.freelook().state().yaw());
                }, () -> {
                    var state = MovementModules.freelook().state();
                    plan.assertThat("freelook-native-player-aim-held", close(f.client.player.getYaw(), f.yaw)
                                    && Math.abs(f.client.player.getPitch() - f.pitch) < .05f,
                            "Mouse.updateMouse intercepted actual mouse motion before player aim; original yaw=" + f.yaw);
                    plan.assertThat("freelook-native-camera-yaw", close(f.cameraYaw(), state.yaw())
                                    && Math.abs(angle(f.cameraYaw(), f.yaw)) > .5f,
                            "Actual rendered Camera yaw=" + f.cameraYaw() + "; portable yaw=" + state.yaw());
                    plan.assertThat("freelook-native-camera-pitch", Math.abs(f.client.gameRenderer.getCamera().getPitch() - state.pitch()) < .05f,
                            "Actual native camera consumes the portable pitch before vanilla third-person placement");
                    plan.assertThat("freelook-native-key-callback", freelookPresses > f.freePressBaseline
                                    && f.client.options.getPerspective() == Perspective.THIRD_PERSON_BACK,
                            "Native Keyboard.onKey reached the recovered press callback and actual GameOptions perspective");
                });
        plan.scene("601-freelook-native-release", List.of("freelook"), f.inputKind("release-native-camera"),
                "Synthetic native release takes the recovered hold-mode stop path and restores the native perspective",
                () -> { f.begin("601-freelook-native-release"); f.release(KeyEvent.VK_F8); },
                () -> !MovementModules.freelook().isActive() && freelookReleases > f.freeReleaseBaseline,
                () -> {
                    plan.assertThat("freelook-release-restores-perspective", f.client.options.getPerspective() == Perspective.FIRST_PERSON
                                    && !MovementModules.transition().isStarted() && !MovementModules.freelook().keyState().isDown()
                                    && !lastFreelookReleaseQuick,
                            "UP callback restored first person, stopped the shared transition and cleared binding-down state");
                    plan.assertThat("freelook-release-native-yaw", close(f.cameraYaw(), f.client.player.getYaw()),
                            "Actual Camera returned to the unchanged player aim");
                });
        plan.scene("602-freelook-native-screen-lifecycle", List.of("freelook"), f.inputKind("native-set-screen-lifecycle"),
                "Activate through native input, then open the vanilla game menu through MinecraftClient.setScreen",
                () -> { f.begin("602-freelook-native-screen-lifecycle"); f.stage(0); f.freeReleaseBaseline = freelookReleases; f.press(KeyEvent.VK_F8); }, () -> {
                    if (f.stage == 0 && MovementModules.freelook().isActive()) {
                        f.stage(1); f.client.setScreen(new GameMenuScreen(false));
                    }
                    return f.stage == 1 && f.client.currentScreen instanceof GameMenuScreen && !MovementModules.freelook().isActive();
                }, () -> {
                    plan.assertThat("freelook-real-screen-stop", f.client.options.getPerspective() == Perspective.FIRST_PERSON
                                    && !MovementModules.transition().isStarted(),
                            "Real setScreen hook invoked the recovered lifecycle stop; no direct portable lifecycle call in the fixture");
                    plan.assertThat("freelook-screen-stop-retains-binding", MovementModules.freelook().keyState().isDown()
                                    && MovementKeys.down(f.client, CameraInput.Key.KEY_F8) && freelookReleases == f.freeReleaseBaseline,
                            "Screen stop preserves the binding latch while synthetic native input remains held in GLFW");
                });
        plan.scene("603-freelook-native-release-after-screen", List.of("freelook"), f.inputKind("release-native-screen-lifecycle"),
                "Close the real menu before releasing F8 so the native gameplay UP clears the retained binding latch",
                () -> { f.begin("603-freelook-native-release-after-screen"); f.client.setScreen(null); f.release(KeyEvent.VK_F8); },
                () -> !MovementModules.freelook().isActive() && !MovementModules.freelook().keyState().isDown()
                        && freelookReleases > f.freeReleaseBaseline && !MovementKeys.down(f.client, CameraInput.Key.KEY_F8),
                () -> plan.assertThat("freelook-native-release-after-screen", f.client.options.getPerspective() == Perspective.FIRST_PERSON
                                && !MovementModules.transition().isStarted() && close(f.cameraYaw(), f.client.player.getYaw()),
                        "Native UP after setScreen(null) clears the retained binding and leaves the rendered camera restored"));

        plan.scene("610-snaplook-native-third-person", List.of("snaplook"), f.inputKind("key-native-perspective"),
                "Freelook disabled; synthetic native F9 selects Snaplook's rear camera with the shared transition",
                () -> {
                    f.begin("610-snaplook-native-third-person");
                    f.client.setScreen(null);
                    f.release(KeyEvent.VK_F8); MovementModules.freelook().setEnabled(false);
                    MovementModules.snaplook().setEnabled(true); f.press(KeyEvent.VK_F9);
                }, () -> MovementModules.snaplook().state().active() && thirdPresses > f.thirdPressBaseline
                        && f.client.options.getPerspective() == Perspective.THIRD_PERSON_BACK, () -> {
                    plan.assertThat("snaplook-native-rear-camera", close(f.cameraYaw(), f.client.player.getYaw()) && f.cameraDistance() > .5,
                            "Actual rear Camera is separated from the player eye and tracks player yaw");
                    plan.assertThat("snaplook-native-shared-transition", MovementModules.transition() == MovementModules.freelook().transition()
                                    && MovementModules.transition().isStarted(),
                            "The real native perspective change started Freelook's exact transition instance");
                });
        plan.scene("611-snaplook-native-front-precedence", List.of("snaplook"), f.inputKind("overlapping-keys-native-camera"),
                "Hold synthetic rear and front keys in GLFW, then release rear while front stays down",
                () -> { f.begin("611-snaplook-native-front-precedence"); f.stage(0); f.press(KeyEvent.VK_F10); }, () -> {
                    if (f.stage == 0 && f.client.options.getPerspective() == Perspective.THIRD_PERSON_FRONT) {
                        f.stage(1); f.release(KeyEvent.VK_F9);
                    }
                    return f.stage == 1 && frontPresses > f.frontPressBaseline && thirdReleases > f.thirdReleaseBaseline
                            && MovementModules.snaplook().state().active();
                }, () -> plan.assertThat("snaplook-native-front-retained", f.client.options.getPerspective() == Perspective.THIRD_PERSON_FRONT
                                && close(f.cameraYaw(), f.client.player.getYaw() + 180) && f.cameraDistance() > .5,
                        "Other GLFW-observed key prevented restore; real Camera applied vanilla front-view yaw inversion"));
        plan.scene("612-snaplook-native-release", List.of("snaplook"), f.inputKind("release-native-perspective"),
                "Release the remaining front key; recovered hold policy restores the initially saved first-person perspective",
                () -> { f.begin("612-snaplook-native-release"); f.release(KeyEvent.VK_F10); },
                () -> !MovementModules.snaplook().state().active() && frontReleases > f.frontReleaseBaseline,
                () -> plan.assertThat("snaplook-release-native-restore", f.client.options.getPerspective() == Perspective.FIRST_PERSON
                                && !MovementModules.transition().isStarted() && close(f.cameraYaw(), f.client.player.getYaw()),
                        "Native release restored perspective and camera yaw, and stopped the shared transition"));

        plan.scene("620-toggle-sneak-native-input-server-hud", List.of("toggle-sneak"), f.inputKind("native-input-server-confirmed-movement-and-hud"),
                "Short synthetic native Shift latches sneak; native W moves the player and the server observes sneaking movement",
                f::prepareMovement, () -> {
                    if (!f.movementWorldReady()) return false;
                    if (f.stage == 0) {
                        f.stage(1); f.startZ = f.client.player.getZ();
                        f.sneakTimestamp = MovementModules.toggleSneak().state().sneakPressedAt(); f.press(KeyEvent.VK_SHIFT);
                    } else if (f.stage == 1 && MovementModules.toggleSneak().state().sneakPressedAt() != f.sneakTimestamp) {
                        f.stage(2); f.release(KeyEvent.VK_SHIFT); f.press(KeyEvent.VK_W);
                    }
                    return f.stage == 2 && MovementModules.toggleSneak().state().sneakToggled()
                            && f.client.player.input.playerInput.sneak() && f.client.player.getZ() - f.startZ > .2
                            && f.serverMovement(true) && f.hudContains("sneaking");
                }, () -> {
                    f.release(KeyEvent.VK_W);
                    plan.assertThat("toggle-sneak-native-latched-input", MovementModules.toggleSneak().state().sneakToggled()
                                    && f.client.player.input.playerInput.sneak() && !MovementKeys.down(f.client, CameraInput.Key.KEY_LSHIFT)
                                    && keyboardCancellations > f.cancelBaseline,
                            "Native UP cancellation retained actual KeyboardInput.sneak after the GLFW-observed Shift release");
                    plan.assertThat("toggle-sneak-authoritative-movement", f.serverReceipt != null && f.serverReceipt.sneak
                                    && f.serverReceipt.z - f.startZ > .2,
                            "Integrated-server thread read actual PlayerInput and displacement: " + f.serverReceipt);
                    plan.assertThat("toggle-sneak-real-hud", f.hudContains("sneaking"),
                            "Native HudRenderCallback and canvas painted: " + MovementModules.toggleBridge().lastRenderedText);
                });
        plan.scene("621-toggle-sprint-native-input-server-hud", List.of("toggle-sneak"), f.inputKind("native-input-server-confirmed-sprint-and-hud"),
                "Short Shift clears sneak, short Control latches sprint, and actual W input drives server-observed sprinting",
                () -> {
                    f.begin("621-toggle-sprint-native-input-server-hud");
                    f.stage(0); f.serverFuture = null; f.serverReceipt = null;
                    f.sneakTimestamp = MovementModules.toggleSneak().state().sneakPressedAt(); f.press(KeyEvent.VK_SHIFT);
                }, () -> {
                    if (f.stage == 0 && MovementModules.toggleSneak().state().sneakPressedAt() != f.sneakTimestamp) {
                        f.stage(1); f.release(KeyEvent.VK_SHIFT);
                    } else if (f.stage == 1 && !MovementModules.toggleSneak().state().sneakToggled()) {
                        f.stage(2); f.sprintTimestamp = MovementModules.toggleSneak().state().sprintPressedAt(); f.press(KeyEvent.VK_CONTROL);
                    } else if (f.stage == 2 && MovementModules.toggleSneak().state().sprintPressedAt() != f.sprintTimestamp) {
                        f.stage(3); f.release(KeyEvent.VK_CONTROL); f.startZ = f.client.player.getZ(); f.press(KeyEvent.VK_W);
                    }
                    return f.stage == 3 && MovementModules.toggleSneak().state().sprintToggled()
                            && f.client.player.input.playerInput.sprint() && f.client.player.isSprinting()
                            && f.serverMovement(false) && f.hudContains("sprinting");
                }, () -> {
                    f.release(KeyEvent.VK_W);
                    plan.assertThat("toggle-sprint-native-latched-input", f.client.player.input.playerInput.sprint()
                                    && f.client.player.isSprinting() && !MovementKeys.down(f.client, CameraInput.Key.KEY_LCONTROL),
                            "Actual client movement consumes the sprint latch after GLFW-observed Control release");
                    plan.assertThat("toggle-sprint-authoritative-movement", f.serverReceipt != null && f.serverReceipt.sprint
                                    && f.serverReceipt.sprinting && f.serverReceipt.z - f.startZ > .2,
                            "Integrated server received sprint input/command and movement: " + f.serverReceipt);
                    plan.assertThat("toggle-sprint-real-hud", f.hudContains("sprinting"),
                            "Actual HUD draw text: " + MovementModules.toggleBridge().lastRenderedText);
                });
        plan.scene("622-toggle-sprint-native-unlatch", List.of("toggle-sneak"), f.inputKind("native-release-lifecycle"),
                "Second short Control press removes the sprint latch through the same real keyboard hook",
                () -> { f.begin("622-toggle-sprint-native-unlatch"); f.stage(0); f.sprintTimestamp = MovementModules.toggleSneak().state().sprintPressedAt(); f.press(KeyEvent.VK_CONTROL); },
                () -> {
                    if (f.stage == 0 && MovementModules.toggleSneak().state().sprintPressedAt() != f.sprintTimestamp) {
                        f.stage(1); f.release(KeyEvent.VK_CONTROL);
                    }
                    return f.stage == 1 && !MovementModules.toggleSneak().state().sprintToggled()
                            && !f.client.player.input.playerInput.sprint() && !f.client.player.isSprinting();
                }, () -> plan.assertThat("toggle-sprint-native-unlatch", !MovementModules.toggleSneak().state().sprintToggled()
                                && !MovementModules.toggleSneak().state().sneakToggled(),
                        "Both runtime latches cleared through synthetic native short-release callbacks"));
        plan.scene("630-movement-fixture-cleanup", List.of(), "fixture-cleanup",
                "Release injected OS keys and restore in-memory module settings, native bindings and perspective",
                f::restore, () -> true, () -> {});
    }

    private static float angle(float a, float b) {
        float difference = (a - b) % 360; return difference > 180 ? difference - 360 : difference < -180 ? difference + 360 : difference;
    }
    private static boolean close(float a, float b) { return Math.abs(angle(a, b)) < .05f; }
    private record ServerMovement(double z, boolean sneak, boolean sprint, boolean sprinting) {}

    private static final class Fixture {
        final MinecraftClient client;
        final String requestedBackend = System.getProperty("renderhud.evidence.movement.input", "win32-postmessage");
        final Set<Integer> held = new HashSet<>();
        final Map<ModuleBridge, JsonObject> originals = new LinkedHashMap<>();
        Robot robot;
        MovementEvidenceWin32Input windowInput;
        String selectedBackend = "not-initialized";
        Boolean originalRawMouseInput;
        boolean originalRawMouseMotion;
        Perspective perspective;
        InputUtil.Key sprintKey, sneakKey, forwardKey;
        boolean vanillaToggleSprint, vanillaToggleSneak;
        float yaw, pitch;
        int stage;
        double startZ;
        long sneakTimestamp, sprintTimestamp, cancelBaseline, hudBaseline;
        long freePressBaseline, freeReleaseBaseline, thirdPressBaseline, thirdReleaseBaseline, frontPressBaseline, frontReleaseBaseline;
        CompletableFuture<Void> preparation;
        CompletableFuture<ServerMovement> serverFuture;
        ServerMovement serverReceipt;
        ServerMovement lastServerObservation;
        boolean diagnosticsActive, traceNativeKey;
        String scene = "not-started", lastNativeKey = "none";
        long sceneNanos, lastTraceNanos, nativeKeys, nativeRepeats;

        Fixture(MinecraftClient client) { this.client = client; }
        void start() throws Exception {
            begin("600-freelook-native-orbit");
            robot = new Robot(); robot.setAutoDelay(0); robot.setAutoWaitForIdle(false);
            if (requestedBackend.equals("win32-postmessage")) {
                windowInput = new MovementEvidenceWin32Input(client.getWindow().getHandle());
                originalRawMouseInput = client.options.getRawMouseInput().getValue();
                originalRawMouseMotion = GLFW.glfwGetInputMode(client.getWindow().getHandle(), GLFW.GLFW_RAW_MOUSE_MOTION) == GLFW.GLFW_TRUE;
                client.options.getRawMouseInput().setValue(false);
                InputUtil.setRawMouseMotionMode(client.getWindow().getHandle(), false);
                selectedBackend = "win32-postmessage+robot-key-state";
            } else if (requestedBackend.equals("robot")) selectedBackend = "robot";
            else throw new IllegalArgumentException("Unknown movement evidence input backend: " + requestedBackend);
            trace("input-backend-selected synthetic=true");
            for (String id : List.of("freelook", "snaplook", "toggle-sneak")) {
                ModuleBridge bridge = PortableModuleRegistry.instance().find(id); originals.put(bridge, bridge.save());
            }
            perspective = client.options.getPerspective(); yaw = client.player.getYaw(); pitch = client.player.getPitch();
            sprintKey = bound(client.options.sprintKey); sneakKey = bound(client.options.sneakKey); forwardKey = bound(client.options.forwardKey);
            vanillaToggleSprint = client.options.getSprintToggled().getValue(); vanillaToggleSneak = client.options.getSneakToggled().getValue();
            client.setScreen(null); client.options.setPerspective(Perspective.FIRST_PERSON);
            var free = MovementModules.freelook();
            free.setEnabled(true); free.settings().mode = FreelookModule.Mode.THIRD; free.settings().toggleKeyFreelook = false;
            free.settings().invertYaw = false; free.settings().invertPitch = false; free.settings().freelook = CameraInput.Key.KEY_F8;
            free.settings().smoothCamera = true; bridge("freelook").changed();
            var snap = MovementModules.snaplook(); snap.setEnabled(false); snap.settings().snaplookToggleMode = false;
            snap.settings().thirdPersonKey = dev.lunarmodules.modules.snaplook.CameraInput.Key.KEY_F9;
            snap.settings().forwardPersonKey = dev.lunarmodules.modules.snaplook.CameraInput.Key.KEY_F10;
            snap.settings().smoothCamera = true; bridge("snaplook").changed();
            freePressBaseline = freelookPresses; freeReleaseBaseline = freelookReleases;
            thirdPressBaseline = thirdPresses; thirdReleaseBaseline = thirdReleases;
            frontPressBaseline = frontPresses; frontReleaseBaseline = frontReleases;
            GLFW.glfwFocusWindow(client.getWindow().getHandle()); client.mouse.lockCursor(); stage(0);
        }
        boolean focused() { return client.currentScreen == null && client.isWindowFocused(); }
        String inputKind(String purpose) {
            return "synthetic-" + requestedBackend + (requestedBackend.equals("win32-postmessage") ? "-with-robot-key-state" : "") + "-" + purpose;
        }
        float cameraYaw() { return client.gameRenderer.getCamera().getYaw(); }
        double cameraDistance() { return client.gameRenderer.getCamera().getPos().distanceTo(client.player.getEyePos()); }
        void press(int key) {
            trace("input-press-request synthetic=true vk=" + key);
            if (!client.isWindowFocused()) throw new IllegalStateException("Movement evidence lost Minecraft window focus");
            boolean previouslyDown = held.contains(key);
            // Real OS injection supplies Windows modifier state; explicit HWND messages supply
            // targeted delivery when this desktop has no foreground window. Neither is a receipt.
            robot.keyPress(key); held.add(key);
            if (windowInput != null) trace("native-key-enqueued " + windowInput.key(key, true, previouslyDown));
            trace("input-press-returned vk=" + key);
        }
        void release(int key) {
            if (robot != null) {
                trace("robot-release-request vk=" + key);
                robot.keyRelease(key);
                if (windowInput != null) trace("native-key-enqueued " + windowInput.key(key, false, held.contains(key)));
            }
            held.remove(key);
            if (robot != null) trace("robot-release-returned vk=" + key);
        }
        void releaseAll() {
            RuntimeException failure = null;
            for (int key : Set.copyOf(held)) {
                try { release(key); }
                catch (RuntimeException | LinkageError problem) {
                    if (failure == null) failure = new IllegalStateException("Movement evidence input cleanup failed", problem);
                    else failure.addSuppressed(problem);
                }
            }
            if (failure != null) throw failure;
        }
        void orbitMouse() {
            trace("input-mouse-request synthetic=true dx=96 dy=24");
            if (windowInput != null) trace("native-mouse-enqueued " + windowInput.orbit(96, 24));
            else {
                var point = MouseInfo.getPointerInfo().getLocation();
                robot.mouseMove(point.x + 96, point.y + 24);
                trace("robot-mouse-returned");
            }
        }
        void restoreInputOptions() {
            if (originalRawMouseInput == null) return;
            client.options.getRawMouseInput().setValue(originalRawMouseInput);
            InputUtil.setRawMouseMotionMode(client.getWindow().getHandle(), originalRawMouseMotion);
            originalRawMouseInput = null;
        }

        void begin(String id) {
            scene = id; sceneNanos = System.nanoTime(); diagnosticsActive = true;
            lastServerObservation = null;
            trace("scene-enter");
        }
        void stage(int value) { stage = value; trace("stage-change"); }
        void traceWaiting() {
            if (diagnosticsActive && System.nanoTime() - lastTraceNanos >= 5_000_000_000L) trace("waiting");
        }
        /** Readers only: these observations never acknowledge input on behalf of GLFW or the modules. */
        void trace(String event) {
            if (!diagnosticsActive) return;
            lastTraceNanos = System.nanoTime();
            String prefix = "MODULE_EVIDENCE_MOVEMENT scene=" + scene + " stage=" + stage
                    + " sceneMillis=" + (lastTraceNanos - sceneNanos) / 1_000_000
                    + " wallMillis=" + System.currentTimeMillis() + " backendRequested=" + requestedBackend
                    + " backendSelected=" + selectedBackend + " synthetic=true event=" + event;
            try {
                long window = client.getWindow().getHandle();
                var free = MovementModules.freelook(); var snap = MovementModules.snaplook();
                var toggle = MovementModules.toggleSneak(); var hud = MovementModules.toggleBridge();
                var game = new MovementGame(client);
                double[] cursorX = new double[1], cursorY = new double[1];
                GLFW.glfwGetCursorPos(window, cursorX, cursorY);
                var down = new ArrayList<String>();
                for (int key : new int[]{GLFW.GLFW_KEY_F8, GLFW.GLFW_KEY_F9, GLFW.GLFW_KEY_F10,
                        GLFW.GLFW_KEY_LEFT_SHIFT, GLFW.GLFW_KEY_RIGHT_SHIFT, GLFW.GLFW_KEY_LEFT_CONTROL,
                        GLFW.GLFW_KEY_RIGHT_CONTROL, GLFW.GLFW_KEY_W}) {
                    if (InputUtil.isKeyPressed(window, key)) down.add(InputUtil.Type.KEYSYM.createFromCode(key).getTranslationKey());
                }
                System.out.println(prefix + " clientFocus=" + client.isWindowFocused()
                        + " glfwFocus=" + GLFW.glfwGetWindowAttrib(window, GLFW.GLFW_FOCUSED)
                        + " iconified=" + GLFW.glfwGetWindowAttrib(window, GLFW.GLFW_ICONIFIED)
                        + " screen=" + (client.currentScreen == null ? "in-game" : client.currentScreen.getClass().getName())
                        + " cursorLocked=" + client.mouse.isCursorLocked() + " requestedHeld=" + held + " glfwDown=" + down
                        + " cursorMode=" + GLFW.glfwGetInputMode(window, GLFW.GLFW_CURSOR)
                        + " rawMouseOption=" + client.options.getRawMouseInput().getValue()
                        + " rawMouseNative=" + (InputUtil.isRawMouseMotionSupported() ? GLFW.glfwGetInputMode(window, GLFW.GLFW_RAW_MOUSE_MOTION) : "unsupported")
                        + " glfwCursor=" + cursorX[0] + "/" + cursorY[0] + " minecraftMouse=" + client.mouse.getX() + "/" + client.mouse.getY()
                        + " desktop=" + desktopInput(window)
                        + " nativeKeys=" + nativeKeys + " nativeRepeats=" + nativeRepeats + " lastNative={" + lastNativeKey + "}"
                        + " perspective=" + client.options.getPerspective()
                        + " free={enabled=" + free.isEnabled() + ",key=" + free.settings().freelook + ",down=" + free.keyState().isDown()
                        + ",state=" + free.state() + ",callbacks=" + freelookPresses + "/" + freelookReleases + "}"
                        + " snap={enabled=" + snap.isEnabled() + ",keys=" + snap.settings().thirdPersonKey + "/" + snap.settings().forwardPersonKey
                        + ",state=" + snap.state() + ",rearCallbacks=" + thirdPresses + "/" + thirdReleases
                        + ",frontCallbacks=" + frontPresses + "/" + frontReleases + "}"
                        + " game={worldPresent=" + game.worldPresent() + ",replaying=" + game.replayModActive()
                        + ",toggleScreen=" + game.screen() + ",flying=" + (client.player == null ? "no-player" : client.player.getAbilities().flying) + "}"
                        + " toggle={enabled=" + toggle.enabled() + ",settings=" + toggle.effectiveSettings() + ",state=" + toggle.state() + "}"
                        + " nativeBindings={sneak=" + bound(client.options.sneakKey).getTranslationKey() + ":" + client.options.sneakKey.isPressed()
                        + ",sprint=" + bound(client.options.sprintKey).getTranslationKey() + ":" + client.options.sprintKey.isPressed()
                        + ",forward=" + bound(client.options.forwardKey).getTranslationKey() + ":" + client.options.forwardKey.isPressed() + "}"
                        + " cancellations=" + keyboardCancellations + " playerInput=" + (client.player == null ? "no-player" : client.player.input.playerInput)
                        + " playerZ=" + (client.player == null ? "no-player" : client.player.getZ()) + " startZ=" + startZ
                        + " cameraYaw=" + cameraYaw() + " playerYaw=" + (client.player == null ? "no-player" : client.player.getYaw())
                        + " preparation=" + (preparation == null ? "none" : preparation.isDone() ? "done" : "pending")
                        + " serverFuture=" + (serverFuture == null ? "none" : serverFuture.isDone() ? "done" : "pending")
                        + " serverObservation=" + lastServerObservation + " serverReceipt=" + serverReceipt
                        + " hudFrames=" + hud.renderedFrames + " hudText=" + hud.lastRenderedText);
            } catch (RuntimeException | LinkageError failure) {
                System.err.println(prefix + " diagnostic-error=" + failure);
            }
        }
        private String desktopInput(long window) {
            if (!Platform.isWindows()) return "non-Windows";
            try {
                long minecraftWindow = GLFWNativeWin32.glfwGetWin32Window(window);
                var foreground = User32.INSTANCE.GetForegroundWindow();
                long foregroundWindow = foreground == null ? 0 : Pointer.nativeValue(foreground.getPointer());
                var down = new ArrayList<String>();
                for (int key : new int[]{KeyEvent.VK_F8, KeyEvent.VK_F9, KeyEvent.VK_F10,
                        KeyEvent.VK_SHIFT, KeyEvent.VK_CONTROL, KeyEvent.VK_W, 0xa0, 0xa1, 0xa2, 0xa3}) {
                    if ((User32.INSTANCE.GetAsyncKeyState(key) & 0x8000) != 0) down.add("vk=0x" + Integer.toHexString(key));
                }
                return "{hwnd=0x" + Long.toHexString(minecraftWindow) + ",foreground=0x" + Long.toHexString(foregroundWindow)
                        + ",foregroundMatches=" + (minecraftWindow == foregroundWindow) + ",osDown=" + down
                        + ",queueModifiers=" + (windowInput == null ? "not-sampled" : windowInput.queueModifiers()) + "}";
            } catch (RuntimeException | LinkageError failure) {
                return "unavailable:" + failure;
            }
        }

        void prepareMovement() {
            begin("620-toggle-sneak-native-input-server-hud");
            releaseAll();
            client.setScreen(null); MovementModules.snaplook().setEnabled(false);
            client.options.getSprintToggled().setValue(false); client.options.getSneakToggled().setValue(false);
            client.options.sprintKey.setBoundKey(InputUtil.Type.KEYSYM.createFromCode(GLFW.GLFW_KEY_LEFT_CONTROL));
            client.options.sneakKey.setBoundKey(InputUtil.Type.KEYSYM.createFromCode(GLFW.GLFW_KEY_LEFT_SHIFT));
            client.options.forwardKey.setBoundKey(InputUtil.Type.KEYSYM.createFromCode(GLFW.GLFW_KEY_W)); KeyBinding.updateKeysByCode();
            ModuleBridge toggle = bridge("toggle-sneak");
            for (String option : List.of("enabled", "toggleSprint", "toggleSneak")) PortableSettings.change(toggle.settings(), "movement." + option, "true");
            for (String option : List.of("sprintKeybindOverride", "sneakKeybindOverride")) PortableSettings.change(toggle.settings(), "movement." + option, "false");
            PortableSettings.change(toggle.settings(), "hud.iconMode", "false");
            PortableSettings.change(toggle.settings(), "hud.sprintingText", ""); PortableSettings.change(toggle.settings(), "hud.sneakingText", "");
            PortableSettings.change(toggle.settings(), "display.enabled", "true");
            PortableSettings.change(toggle.settings(), "display.anchor", "TOP_LEFT");
            PortableSettings.change(toggle.settings(), "display.x", "10"); PortableSettings.change(toggle.settings(), "display.y", "110");
            PortableSettings.change(toggle.settings(), "display.scale", "1"); PortableSettings.change(toggle.settings(), "display.background", "true");
            toggle.changed();
            stage(0); cancelBaseline = keyboardCancellations; hudBaseline = MovementModules.toggleBridge().renderedFrames;
            preparation = EvidenceWorld.commands(client, List.of("tp @a 0.5 64 -6.5 0 2", "effect give @a minecraft:saturation 1 10 true"));
        }
        boolean movementWorldReady() {
            if (preparation == null || !preparation.isDone()) return false;
            preparation.join();
            return stage != 0 || Math.abs(client.player.getZ() + 6.5) < .2;
        }
        boolean serverMovement(boolean sneak) {
            if (serverReceipt != null) return true;
            if (serverFuture == null) {
                var uuid = client.player.getUuid();
                serverFuture = client.getServer().submit(() -> {
                    var player = client.getServer().getPlayerManager().getPlayer(uuid);
                    if (player == null) throw new IllegalStateException("Evidence server player disappeared");
                    var input = player.getPlayerInput();
                    return new ServerMovement(player.getZ(), input.sneak(), input.sprint(), player.isSprinting());
                });
            }
            if (!serverFuture.isDone()) return false;
            ServerMovement result = serverFuture.join(); serverFuture = null;
            lastServerObservation = result;
            if (result.z - startZ <= .2 || (sneak ? !result.sneak : !result.sprint || !result.sprinting)) return false;
            serverReceipt = result; return true;
        }
        boolean hudContains(String key) {
            var toggle = MovementModules.toggleBridge();
            return toggle.renderedFrames > hudBaseline && toggle.lastRenderedText.contains(InventorySettingsLabels.translate("settings." + key, key));
        }
        void restore() {
            begin("630-movement-fixture-cleanup");
            try { releaseAll(); }
            finally { restoreInputOptions(); }
            client.setScreen(null);
            originals.forEach(ModuleBridge::load);
            if (sprintKey != null) {
                client.options.sprintKey.setBoundKey(sprintKey); client.options.sneakKey.setBoundKey(sneakKey);
                client.options.forwardKey.setBoundKey(forwardKey); KeyBinding.updateKeysByCode();
                client.options.getSprintToggled().setValue(vanillaToggleSprint); client.options.getSneakToggled().setValue(vanillaToggleSneak);
                client.options.setPerspective(perspective); client.player.setYaw(yaw); client.player.setPitch(pitch);
            }
            trace("fixture-restored"); diagnosticsActive = false;
        }
        private static InputUtil.Key bound(KeyBinding key) { return ((KeyBindingAccessor) key).movement$boundKey(); }
        private static ModuleBridge bridge(String id) { return PortableModuleRegistry.instance().find(id); }
    }
}
