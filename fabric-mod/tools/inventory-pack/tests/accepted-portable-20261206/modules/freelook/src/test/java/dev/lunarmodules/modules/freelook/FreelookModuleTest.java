package dev.lunarmodules.modules.freelook;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import dev.lunarmodules.modules.freelook.CameraInput.Key;

/** Standalone branch fixtures from the locally captured source and original javap. */
public final class FreelookModuleTest {
    private static int checks;
    private static final FreelookModule.Player PLAYER = new FreelookModule.Player(721.12500001, -20.25, false, false);
    private static final FreelookModule.Replay LIVE = new FreelookModule.Replay(false, false);
    private static final FreelookModule.Replay DETACHED = new FreelookModule.Replay(true, false);
    private static final class Fixture implements FreelookModule.CameraBackend {
        long millis = 1000, nanos = 1_000_000_000L;
        int perspective = 2;
        final List<String> calls = new ArrayList<>();
        final EnumSet<Key> physical = EnumSet.noneOf(Key.class);
        final FreelookModule.Settings settings = new FreelookModule.Settings();
        final CameraTransition transition = new CameraTransition(() -> millis);
        final FreelookModule module = new FreelookModule(settings, this, transition, () -> millis, () -> nanos);
        @Override public int perspective() { calls.add("get"); return perspective; }
        @Override public void setPerspective(int value) { perspective = value; calls.add("view:" + value); }
        @Override public void requestFullChunkRenderUpdate() { calls.add("chunks"); }
        CameraInput.Snapshot input(boolean gui, long recent) { return new CameraInput.Snapshot(gui, recent, physical::contains); }
        boolean key(boolean press) {
            if (press) physical.add(settings.freelook); else physical.remove(settings.freelook);
            return module.onKey(settings.freelook, press, input(false, 0), PLAYER, LIVE);
        }
    }
    public static void main(String[] args) throws Exception {
        defaultsAndPersistence(); startStopAndLifecycle(); rotationBranches(); keyDispatcher(); nativeBinding(); transitions(); evidence();
        System.out.println("FreelookModuleTest PASS (" + checks + " checks; source/bytecode fixtures, no original execution)");
    }
    private static void defaultsAndPersistence() {
        Fixture f = new Fixture();
        check(f.module.isEnabled() && !f.module.isActive(), "constructor enabled/idle");
        check(f.settings.mode == FreelookModule.Mode.THIRD && f.settings.freelook == Key.KEY_LMENU, "default mode/key");
        check(!f.settings.invertPitch && !f.settings.invertYaw && !f.settings.toggleKeyFreelook && f.settings.smoothCamera, "boolean defaults");
        equal(List.of("mode", "invertPitch", "invertYaw", "toggleKeyFreelook", "smoothCamera", "freelook"), FreelookModule.OPTION_ORDER, "registration order");
        equal(Map.of(), f.module.save(FreelookModule.Mode::translationKey), "only nondefaults saved");
        f.settings.mode = FreelookModule.Mode.FORWARD; f.settings.invertPitch = true; f.settings.smoothCamera = false;
        f.settings.freelook = Key.KEY_MOUSE4; f.module.setEnabled(false);
        Map<String, Object> saved = f.module.save(mode -> "translated:" + mode.translationKey());
        Fixture copy = new Fixture();
        equal(List.of(), copy.module.load(saved, mode -> "translated:" + mode.translationKey()), "valid load");
        equal(saved, copy.module.save(mode -> "translated:" + mode.translationKey()), "round trip translated identifiers");
        check(!copy.module.isEnabled() && copy.settings.mode == FreelookModule.Mode.FORWARD, "load disabled/enum");
        equal(List.of("mode", "freelook"), copy.module.load(Map.of("options", Map.of("mode", "invented", "freelook", "bad")), FreelookModule.Mode::translationKey), "invalid option retention");
        check(copy.settings.mode == FreelookModule.Mode.FORWARD && copy.settings.freelook == Key.KEY_MOUSE4, "invalid values retained");
        copy.module.resetSettings(); equal(Map.of(), copy.module.save(FreelookModule.Mode::translationKey), "reset defaults");
        equal(0, FreelookModule.Mode.FIRST.perspective(), "first perspective");
        equal(1, FreelookModule.Mode.THIRD.perspective(), "third perspective");
        equal(2, FreelookModule.Mode.FORWARD.perspective(), "forward perspective");
        equal(Key.KEY_MOUSE1, Key.fromMouse(0), "mouse zero index");
        equal(Key.KEY_MOUSE16, Key.fromMouse(15), "last mouse identity");
    }
    private static void startStopAndLifecycle() {
        Fixture f = new Fixture(); f.key(true);
        check(f.module.isActive() && f.module.cancelSecondaryInput(), "press starts/cancels secondary");
        equal(List.of("get", "view:1"), f.calls, "start does not request chunks");
        bits(721.125F, f.module.state().yaw(), "double yaw cast"); bits(-20.25F, f.module.state().pitch(), "double pitch cast");
        equal(2, f.module.state().savedPerspective(), "saved perspective"); equal(1000L, f.transition.startTime(), "wall-clock transition start");
        f.calls.clear(); f.key(false);
        equal(List.of("view:2", "chunks"), f.calls, "stop ordering"); check(!f.module.isActive() && !f.transition.isStarted(), "stop state");
        for (boolean owns : new boolean[]{false, true}) for (boolean forced : new boolean[]{false, true}) {
            Fixture emote = new Fixture();
            emote.module.replayKeyCallback(true, false, new FreelookModule.Player(0, 0, owns, forced), LIVE);
            equal(owns && forced ? 0 : 2, emote.module.state().savedPerspective(), "emote conjunctive override");
        }
        Fixture absent = new Fixture();
        absent.module.replayKeyCallback(true, false, null, LIVE); check(!absent.module.isActive() && absent.calls.isEmpty(), "null player gate");
        absent.module.replayKeyCallback(false, false, null, LIVE);
        equal(List.of("view:0", "chunks"), absent.calls, "release restores even after failed start");
        Fixture replay = new Fixture();
        replay.module.replayKeyCallback(true, false, PLAYER, DETACHED); check(!replay.module.isActive(), "detached replay start gate");
        replay.module.replayKeyCallback(true, false, PLAYER, new FreelookModule.Replay(true, true)); check(replay.module.isActive(), "fixed replay starts");
        replay.module.setEnabled(false); check(replay.module.isActive(), "disable has no invented cleanup");
        check(!replay.module.cancelSecondaryInput(), "disabled listener is gated");
        replay.module.onScreenLifecycleEvent(); check(replay.module.isActive(), "disabled lifecycle unsubscribed");
        replay.module.resetSettings(); check(replay.module.isActive(), "reset options does not reset runtime");
        replay.module.onScreenLifecycleEvent(); check(!replay.module.isActive(), "enabled lifecycle stops");
        check(replay.module.shouldRestoreEmoteFirstPerson(), "emote restoration consumer");
        replay.module.setEnabled(false); replay.module.replayKeyCallback(true, false, PLAYER, LIVE);
        check(replay.module.isActive(), "replay callback bypasses owner enablement");
        boolean threw = false;
        try { new FreelookModule(new FreelookModule.Settings(), replay, null, () -> 1L, () -> 1L); } catch (NullPointerException expected) { threw = true; }
        check(threw, "missing transition fails explicitly");
    }
    private static void rotationBranches() {
        for (boolean version : new boolean[]{false, true}) for (boolean invertYaw : new boolean[]{false, true}) for (boolean invertPitch : new boolean[]{false, true}) {
            Fixture f = new Fixture(); f.settings.invertYaw = invertYaw; f.settings.invertPitch = invertPitch;
            f.module.replayKeyCallback(true, false, new FreelookModule.Player(100.125, 0, false, false), LIVE);
            f.calls.clear();
            check(f.module.onRotationInput(12.0F, 24.0F, new FreelookModule.Version(version), LIVE), "rotation cancellation");
            bits(invertYaw ? 98.625F : 101.625F, f.module.state().yaw(), "yaw sign / 8");
            bits(version != invertPitch ? 3.0F : -3.0F, f.module.state().pitch(), "version-specific pitch sign / 8");
            equal(List.of("chunks"), f.calls, "one chunk invalidation per rotation");
        }
        Fixture f = new Fixture(); f.key(true);
        f.module.onRotationInput(0, 10_000, new FreelookModule.Version(true), LIVE); bits(90, f.module.state().pitch(), "positive pitch clamp");
        f.module.onRotationInput(0, -20_000, new FreelookModule.Version(true), LIVE); bits(-90, f.module.state().pitch(), "negative pitch clamp");
        FreelookModule.State before = f.module.state(); f.calls.clear();
        check(!f.module.onRotationInput(80, 80, new FreelookModule.Version(true), DETACHED), "detached replay ignores rotation");
        equal(before, f.module.state(), "detached state unchanged"); check(f.calls.isEmpty() && f.module.cancelSecondaryInput(), "secondary still cancels in detached replay");
        bits(360, FreelookModule.wrapYaw(720), "360 endpoint retained");
        bits(0, FreelookModule.wrapYaw(-720), "negative multiples become zero");
        bits(359.875F, FreelookModule.wrapYaw(-0.125F), "negative wrap");
        bits(0.125F, FreelookModule.wrapYaw(360.125F), "positive wrap");
        bits(-0.0F, FreelookModule.wrapYaw(-0.0F), "signed zero unchanged");
        check(Float.isNaN(FreelookModule.wrapYaw(Float.NaN)), "NaN compares false");
        f.module.onRotationInput(Float.NaN, Float.NaN, new FreelookModule.Version(true), LIVE);
        check(Float.isNaN(f.module.state().yaw()) && Float.isNaN(f.module.state().pitch()), "rotation NaN preserved");
    }
    private static void keyDispatcher() {
        for (int held : new int[]{0, 200, 201}) {
            Fixture f = new Fixture(); f.settings.toggleKeyFreelook = true; f.key(true); f.millis += held; f.key(false);
            check(f.module.isActive() == (held <= 200), "inclusive 200ms toggle release " + held);
            List<CameraInput.Callback> events = f.module.drainKeyCallbacks();
            check(events.size() == 2 && events.get(1).quickRelease() == (held <= 200), "callback payload threshold");
        }
        Fixture f = new Fixture(); f.settings.toggleKeyFreelook = true; f.key(true); f.millis += 100; f.key(false);
        f.millis += 100; f.key(true); equal(0L, f.module.keyState().pressedAtMillis(), "active press clears timestamp"); f.key(false);
        check(!f.module.isActive(), "second toggle click releases via timestamp zero");
        Fixture repeated = new Fixture(); repeated.settings.toggleKeyFreelook = true; repeated.key(true); repeated.millis += 1; repeated.key(true); repeated.key(false);
        check(!repeated.module.isActive(), "repeat DOWN invokes callback again");
        Fixture gate = new Fixture(); gate.physical.add(Key.KEY_LMENU);
        check(!gate.module.onKey(Key.KEY_LMENU, true, gate.input(true, 0), PLAYER, LIVE), "GUI suppresses press");
        check(!gate.module.onKey(Key.KEY_C, true, gate.input(false, 0), PLAYER, LIVE), "wrong key suppressed");
        long stamp = 200L; gate.nanos = stamp + 500_000_000L;
        check(!gate.module.onKey(Key.KEY_LMENU, true, gate.input(false, stamp), PLAYER, LIVE), "500ms inclusive suppression");
        gate.nanos++; check(gate.module.onKey(Key.KEY_LMENU, true, gate.input(false, stamp), PLAYER, LIVE), "500ms + 1ns permitted");
        gate.physical.clear(); check(!gate.module.onKey(Key.KEY_LMENU, false, gate.input(true, 0), PLAYER, LIVE), "GUI suppresses release");
        check(gate.module.keyState().isDown() && gate.module.isActive(), "suppressed release preserves latch");
        gate.module.setEffectiveEnabled(false);
        check(!gate.module.onKey(Key.KEY_LMENU, false, gate.input(false, 0), PLAYER, LIVE) && gate.module.keyState().isDown(), "disabled release preserves latch");
        gate.module.setEffectiveEnabled(true); check(gate.key(false) && !gate.module.isActive(), "later eligible release completes");
        CameraInput.RecentScreenGate recent = new CameraInput.RecentScreenGate();
        recent.onScreenChanged(CameraInput.ScreenType.OTHER, () -> { throw new AssertionError("unexpected clock"); }); equal(0L, recent.timestampNanos(), "other screen does not stamp");
        recent.onScreenChanged(CameraInput.ScreenType.ORIGINAL_C_00540, () -> 33L);
        recent.onScreenChanged(CameraInput.ScreenType.NONE, () -> 100L); equal(33L, recent.timestampNanos(), "closing screen retains timestamp");
        CameraInput.Binding b = new CameraInput.Binding();
        check(!b.dispatch(Key.KEY_C, Key.KEY_C, true, new CameraInput.Snapshot(false, 0, key -> false), true, true,
                () -> { throw new AssertionError("unneeded milliseconds"); }, () -> { throw new AssertionError("unneeded nanos"); }, () -> {}, quick -> {}), "physical state and event required");
    }
    private static void nativeBinding() {
        List<String> trace = new ArrayList<>();
        KeyBindingBridge.Registry registry = new KeyBindingBridge.Registry() {
            public KeyBindingBridge.Handle create(String name, Key original, String category, boolean controls) { trace.add("create:" + name + ":" + original + ":" + category + ":" + controls); return key -> trace.add("set:" + key); }
            public void link(java.util.Optional<KeyBindingBridge.Handle> handle) { trace.add("link:" + handle.isPresent()); }
            public void refreshKeyTable() { trace.add("keys"); }
            public void refreshConflicts() { trace.add("conflicts"); }
        };
        KeyBindingBridge bridge = new KeyBindingBridge(registry, "translated freelook", Key.KEY_LMENU);
        check(bridge.update("key_f", key -> trace.add("store:" + key)), "native key update decoded");
        equal(List.of("create:translated freelook:KEY_LMENU:Lunar Client:true", "link:true", "keys", "set:KEY_F", "keys", "store:KEY_F", "conflicts"), trace, "native registration/store/conflict order");
        trace.clear(); check(!bridge.update("not_a_key", key -> trace.add("unexpected")) && trace.isEmpty(), "invalid native key has no effects");
        equal(java.util.Optional.of(Key.KEY_G), bridge.validateAndApply("key_g"), "candidate native key validation");
        equal(List.of("set:KEY_G", "keys", "conflicts"), trace, "candidate validation has native effects but no config store");
        check(bridge.createdNativeBinding(), "native binding owned after creation");
    }
    private static void transitions() {
        long[] now = {1000}; CameraTransition a = new CameraTransition(() -> now[0]);
        check(a.isActive() && !a.isStarted(), "helper active with zero start sentinel"); bits(0, a.value(), "initial value");
        a.start(); bits(0, a.value(), "start value"); now[0] = 1065; bits(0.5F, a.value(), "one tenth duration exp operand");
        now[0] = 1325; bits(0.96875F, a.value(), "half duration exp operand"); equal(325L, a.remainingMillis(), "remaining");
        a.pause(); now[0] = 5000; bits(0.96875F, a.value(), "pause freezes eased value"); equal(325L, a.remainingMillis(), "paused remaining");
        a.resume(); equal(4675L, a.startTime(), "resume elapsed wall time"); now[0] = 5325; bits(1, a.value(), "terminal value");
        a.stop(); check(!a.isActive() && !a.isStarted(), "stop helper"); bits(0, a.value(), "stop clears value");
        now[0] = 6000; a.setReversed(true); a.start(); bits(1, a.value(), "reverse start takes explicit progress >= 1 branch");
        now[0] += 65; bits(0.998046875F, a.value(), "reverse at one tenth eases reversed .9 linear input");
        now[0] += 585; bits(0, a.value(), "reverse endpoint");
        a.setReversed(false); a.setRepeatLimit(2); a.start(); now[0] += 650; bits(1, a.value(), "repeat returns terminal for current call");
        equal(2, a.repeatCount(), "repeat count increment"); bits(0, a.value(), "next call restarted");
        a.stop(); equal(1, a.repeatCount(), "stop resets repeats"); a.repeatForever(); a.startElapsed(650); bits(1, a.value(), "repeat forever terminal");
        a.stop(); now[0] = 0; a.start(); bits(0, a.value(), "epoch zero is still source sentinel");
        now[0] = 1000; a.start(); now[0] = 935; bits(-1, a.value(), "clock reversal is not clamped");
    }
    private static void evidence() throws Exception {
        Path root = Path.of("evidence"); String manifest = Files.readString(root.resolve("manifest.json"));
        int count = 0;
        for (String type : List.of("source", "javap")) {
            var matcher = Pattern.compile("\\\"" + type + "\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"\\s*,\\s*\\\"" + type + "Sha256\\\"\\s*:\\s*\\\"([0-9a-f]{64})\\\"").matcher(manifest);
            while (matcher.find()) { equal(matcher.group(2), HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(root.resolve(matcher.group(1))))), "local evidence hash " + matcher.group(1)); count++; }
        }
        check(count >= 62, "all 31 captured source/javap pairs checked");
        String source = Files.readString(root.resolve("source/Freelook.java")); String bytecode = Files.readString(root.resolve("javap/Freelook.txt"));
        check(source.contains("new C_02037(650L)") && source.contains("/ 8.0F") && bytecode.contains("float 8.0f") && bytecode.contains("long 650l"), "literal fixtures have original evidence");
    }
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void equal(Object expected, Object actual, String message) { check(java.util.Objects.equals(expected, actual), message + ": expected " + expected + ", got " + actual); }
    private static void bits(float expected, float actual, String message) { check(Float.floatToRawIntBits(expected) == Float.floatToRawIntBits(actual), message + ": expected " + expected + ", got " + actual); }
}
