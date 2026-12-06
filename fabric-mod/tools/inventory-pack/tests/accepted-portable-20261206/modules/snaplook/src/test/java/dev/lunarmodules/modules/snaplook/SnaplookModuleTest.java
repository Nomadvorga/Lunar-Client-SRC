package dev.lunarmodules.modules.snaplook;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import dev.lunarmodules.modules.snaplook.CameraInput.Key;
import dev.lunarmodules.modules.snaplook.SnaplookModule.Mode;

public final class SnaplookModuleTest {
    private static int checks;
    private static final SnaplookModule.Context LIVE = new SnaplookModule.Context(false, Key.KEY_LMENU, false, false);
    private static final class Fixture implements SnaplookModule.CameraBackend, SnaplookModule.Transition {
        long millis = 1000, nanos = 1_000_000_000L;
        int perspective = 0;
        final List<String> calls = new ArrayList<>();
        final EnumSet<Key> physical = EnumSet.noneOf(Key.class);
        final SnaplookModule.Settings settings = new SnaplookModule.Settings();
        final CameraTransition easing = new CameraTransition(() -> millis);
        final SnaplookModule module = new SnaplookModule(settings, this, this, () -> millis, () -> nanos);
        @Override public int perspective() { calls.add("get"); return perspective; }
        @Override public void setPerspective(int value) { perspective = value; calls.add("view:" + value); }
        @Override public void requestFullChunkRenderUpdate() { calls.add("chunks"); }
        @Override public void start() { easing.start(); calls.add("start"); }
        @Override public void stop() { easing.stop(); calls.add("stop"); }
        CameraInput.Snapshot input(boolean gui, long recent) { return new CameraInput.Snapshot(gui, recent, physical::contains); }
        int key(Key key, boolean press, SnaplookModule.Context context) {
            if (press) physical.add(key); else physical.remove(key);
            return module.onKey(key, press, input(false, 0), context);
        }
        void enable() { module.setEnabled(true); settings.forwardPersonKey = Key.KEY_F; }
    }
    public static void main(String[] args) throws Exception {
        defaultsAndMigration(); holds(); toggles(); gatesAndReplay(); nativeBinding(); easing(); evidence();
        System.out.println("SnaplookModuleTest PASS (" + checks + " checks; source/bytecode fixtures, no original execution)");
    }
    private static void defaultsAndMigration() {
        Fixture f = new Fixture();
        check(!f.module.isEnabled() && !f.module.state().active(), "disabled by default");
        check(f.settings.thirdPersonKey == Key.KEY_LMENU && f.settings.forwardPersonKey == Key.KEY_NONE && f.settings.smoothCamera && !f.settings.snaplookToggleMode, "option defaults");
        equal(List.of("thirdPersonKey", "forwardPersonKey", "smoothCamera", "snaplookToggleMode"), SnaplookModule.OPTION_ORDER, "option order");
        equal(Map.of(), f.module.save(), "default sparse save"); equal(1, Mode.THIRD.perspective(), "third perspective"); equal(2, Mode.FORWARD.perspective(), "forward perspective");
        for (Object mode : List.of("Forward", "forward", "ThirdPerson", "unrecognized")) {
            Map<String, Object> old = Map.of("mode", mode, "snaplookKey", "KEY_G", "thirdPersonKey", "KEY_H", "forwardPersonKey", "KEY_J");
            Map<String, Object> migrated = SnaplookModule.migrateLegacyOptions(11, old);
            equal(mode.equals("Forward") ? "KEY_G" : "KEY_NONE", migrated.get("forwardPersonKey"), "case-sensitive legacy forward");
            equal(mode.equals("Forward") ? "KEY_NONE" : "KEY_G", migrated.get("thirdPersonKey"), "legacy opposite key cleared");
            equal(mode, migrated.get("mode"), "legacy mode not speculatively deleted"); equal("KEY_G", migrated.get("snaplookKey"), "legacy key retained in migration");
            equal(old, SnaplookModule.migrateLegacyOptions(12, old), "migration excluded from version 12");
        }
        equal("KEY_G", SnaplookModule.migrateLegacyOptions(0, Map.of("snaplookKey", "KEY_G")).get("thirdPersonKey"), "absent mode defaults ThirdPerson");
        f.module.load(Map.of("enabled", true, "version", 11, "options", Map.of("snaplookKey", "key_g", "mode", "Forward", "smoothCamera", false, "snaplookToggleMode", true)));
        check(f.module.isEnabled() && f.settings.forwardPersonKey == Key.KEY_G && f.settings.thirdPersonKey == Key.KEY_NONE, "legacy full load");
        Map<String, Object> saved = f.module.save(); Fixture copy = new Fixture(); equal(List.of(), copy.module.load(saved), "modern roundtrip errors"); equal(saved, copy.module.save(), "modern sparse roundtrip");
        equal(List.of("thirdPersonKey", "smoothCamera"), copy.module.load(Map.of("options", Map.of("thirdPersonKey", "bad", "smoothCamera", 1))), "invalid typed values");
        check(copy.settings.thirdPersonKey == Key.KEY_NONE && !copy.settings.smoothCamera, "invalid values retained");
        copy.module.resetSettings(); equal(Map.of(), copy.module.save(), "reset defaults");
    }
    private static void holds() {
        Fixture f = new Fixture(); f.enable(); equal(1, f.key(Key.KEY_LMENU, true, LIVE), "third key dispatch");
        equal(List.of("get", "view:1", "chunks", "start"), f.calls, "hold first activation order");
        f.calls.clear(); f.millis += 100; f.key(Key.KEY_F, true, LIVE);
        equal(List.of("view:2", "chunks", "start"), f.calls, "hold another press restarts shared transition");
        equal(0, f.module.state().savedPerspective(), "only first press saves perspective"); equal(1100L, f.easing.startTime(), "repeat transition restart time");
        f.calls.clear(); f.key(Key.KEY_LMENU, false, LIVE);
        check(f.calls.isEmpty() && f.module.state().active() && f.perspective == 2, "other physical key suppresses restoration");
        f.key(Key.KEY_F, false, LIVE); equal(List.of("view:0", "chunks", "stop"), f.calls, "last release restores original view");
        check(!f.module.state().active() && !f.easing.isStarted(), "last release clears state");
        Fixture repeat = new Fixture(); repeat.enable(); repeat.key(Key.KEY_LMENU, true, LIVE); repeat.calls.clear(); repeat.key(Key.KEY_LMENU, true, LIVE);
        equal(List.of("view:1", "chunks", "start"), repeat.calls, "repeat DOWN callback is not ignored");
        Fixture same = new Fixture(); same.enable(); same.settings.forwardPersonKey = Key.KEY_LMENU;
        equal(2, same.key(Key.KEY_LMENU, true, LIVE), "equal bindings both dispatch in registration order");
        equal(List.of("get", "view:1", "chunks", "start", "view:2", "chunks", "start"), same.calls, "same-key third then forward");
        same.calls.clear(); equal(2, same.key(Key.KEY_LMENU, false, LIVE), "same-key releases both dispatch");
        equal(List.of("view:0", "chunks", "stop", "view:0", "chunks", "stop"), same.calls, "same-key both physical queries are false");
        Fixture smooth = new Fixture(); smooth.enable(); smooth.settings.smoothCamera = false; smooth.key(Key.KEY_LMENU, true, LIVE);
        equal(List.of("get", "view:1", "chunks"), smooth.calls, "smooth off leaves shared transition untouched on start");
        smooth.calls.clear(); smooth.key(Key.KEY_LMENU, false, LIVE); equal(List.of("view:0", "chunks", "stop"), smooth.calls, "release stops shared transition even when smooth off");
    }
    private static void toggles() {
        Fixture f = new Fixture(); f.enable(); f.settings.snaplookToggleMode = true;
        f.key(Key.KEY_LMENU, true, LIVE); f.key(Key.KEY_LMENU, false, LIVE); check(f.module.state().active(), "toggle ignores quick release");
        f.calls.clear(); f.millis = 2000; f.key(Key.KEY_F, true, LIVE);
        equal(List.of("get", "view:2", "chunks"), f.calls, "active toggle switches mode without restart"); equal(1000L, f.easing.startTime(), "shared transition not restarted");
        f.millis += 1000; f.key(Key.KEY_F, false, LIVE); check(f.module.state().active(), "toggle ignores long release too");
        f.calls.clear(); f.key(Key.KEY_F, true, LIVE); equal(List.of("get", "view:0", "chunks", "stop"), f.calls, "same mode toggles off");
        check(!f.module.state().active(), "toggle off state");
        List<CameraInput.Callback> callbacks = f.module.drainKeyCallbacks(); check(callbacks.size() == 5 && !callbacks.get(3).quickRelease(), "record original long-release payload even though ignored");
    }
    private static void gatesAndReplay() {
        Fixture disabled = new Fixture(); equal(0, disabled.key(Key.KEY_LMENU, true, LIVE), "disabled press gate");
        for (Key conflict : new Key[]{Key.KEY_LMENU, Key.KEY_F}) {
            Fixture f = new Fixture(); f.enable();
            equal(1, f.key(Key.KEY_F, true, new SnaplookModule.Context(true, conflict, false, false)), "dispatcher still invokes conflicting callback");
            check(f.calls.isEmpty() && !f.module.state().active(), "either Freelook key conflict blocks activation");
            f.calls.clear(); f.key(Key.KEY_F, false, LIVE);
            equal(List.of("view:0", "chunks", "stop"), f.calls, "release still restores default after rejected activation");
        }
        Fixture replay = new Fixture(); replay.enable();
        replay.key(Key.KEY_F, true, new SnaplookModule.Context(false, Key.KEY_C, true, false)); check(replay.calls.isEmpty(), "detached replay blocks");
        replay.key(Key.KEY_F, true, new SnaplookModule.Context(false, Key.KEY_C, true, true)); check(replay.module.state().active(), "fixed replay permits");
        replay.calls.clear(); replay.module.setEnabled(false); check(replay.module.state().active() && replay.calls.isEmpty(), "disable has no restore hook");
        replay.module.resetSettings(); check(replay.module.state().active() && !replay.module.isEnabled(), "settings reset retains active camera");
        replay.module.replayKeyCallback(Mode.FORWARD, false, false, LIVE, false); check(!replay.module.state().active(), "recorded callback bypasses enablement");
        Fixture gate = new Fixture(); gate.enable(); gate.physical.add(Key.KEY_LMENU);
        equal(0, gate.module.onKey(Key.KEY_LMENU, true, gate.input(true, 0), LIVE), "GUI press gate");
        long timestamp = 100L; gate.nanos = timestamp + 500_000_000L;
        equal(0, gate.module.onKey(Key.KEY_LMENU, true, gate.input(false, timestamp), LIVE), "500ms inclusive");
        gate.nanos++; equal(1, gate.module.onKey(Key.KEY_LMENU, true, gate.input(false, timestamp), LIVE), "500ms + 1ns accepted");
        gate.physical.clear(); equal(0, gate.module.onKey(Key.KEY_LMENU, false, gate.input(true, 0), LIVE), "GUI release suppressed");
        check(gate.module.thirdKeyState().isDown(), "release latch preserved");
        for (int duration : new int[]{200, 201}) {
            Fixture f = new Fixture(); f.enable(); f.key(Key.KEY_LMENU, true, LIVE); f.millis += duration; f.key(Key.KEY_LMENU, false, LIVE);
            check(!f.module.state().active(), "hold release independent of duration");
            equal(duration <= 200, f.module.drainKeyCallbacks().get(1).quickRelease(), "callback retains source threshold");
        }
        boolean threw = false; try { new SnaplookModule(new SnaplookModule.Settings(), gate, null, () -> 1L, () -> 1L); } catch (NullPointerException expected) { threw = true; }
        check(threw, "missing shared transition rejected");
    }
    private static void nativeBinding() {
        List<String> trace = new ArrayList<>();
        KeyBindingBridge.Registry registry = new KeyBindingBridge.Registry() {
            public KeyBindingBridge.Handle create(String name, Key original, String category, boolean controls) { trace.add("create:" + original + ":" + category + ":" + controls); return key -> trace.add("set:" + key); }
            public void link(java.util.Optional<KeyBindingBridge.Handle> handle) { trace.add("link:" + handle.isPresent()); }
            public void refreshKeyTable() { trace.add("keys"); }
            public void refreshConflicts() { trace.add("conflicts"); }
        };
        KeyBindingBridge bridge = new KeyBindingBridge(registry, "forward", Key.KEY_NONE); bridge.setCategory("translated category");
        check(bridge.update("KEY_F", key -> trace.add("store:" + key)), "native forward binding update");
        equal(List.of("create:KEY_NONE:translated category:true", "link:true", "keys", "set:KEY_F", "keys", "store:KEY_F", "conflicts"), trace, "native default NONE creation sequence");
        trace.clear(); bridge.update("KEY_F", key -> trace.add("store:" + key));
        equal(List.of("set:KEY_F", "keys", "store:KEY_F", "conflicts"), trace, "same key still synchronizes native table and conflicts");
        trace.clear(); check(bridge.validateAndApply("unknown").isEmpty() && trace.isEmpty(), "invalid candidate skipped");
    }
    private static void easing() {
        long[] now = {1000L}; CameraTransition a = new CameraTransition(() -> now[0]);
        bits(0, a.value(), "initial helper sentinel"); a.start(); now[0] += 65; bits(0.5F, a.value(), "65 of 650ms easing");
        now[0] = 1325; bits(0.96875F, a.value(), "half-duration easing"); a.pause(); now[0] = 5000; bits(0.96875F, a.value(), "paused value");
        equal(325L, a.remainingMillis(), "paused remaining"); a.resume(); equal(4675L, a.startTime(), "resume time");
        now[0] += 325; bits(1, a.value(), "terminal easing"); a.stop(); check(!a.isActive() && !a.isStarted(), "stop state");
        a.setReversed(true); a.start(); bits(1, a.value(), "reverse start >= 1 branch"); now[0] += 65; bits(0.998046875F, a.value(), "reverse before exponential easing"); now[0] += 585; bits(0, a.value(), "reverse terminal");
        a.setReversed(false); a.setRepeatLimit(2); a.startElapsed(650); bits(1, a.value(), "repeat terminal"); bits(0, a.value(), "repeat restart");
        a.stop(); equal(1, a.repeatCount(), "repeat reset");
    }
    private static void evidence() throws Exception {
        Path root = Path.of("evidence"); String manifest = Files.readString(root.resolve("manifest.json")); int count = 0;
        for (String type : List.of("source", "javap")) {
            var m = Pattern.compile("\\\"" + type + "\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"\\s*,\\s*\\\"" + type + "Sha256\\\"\\s*:\\s*\\\"([0-9a-f]{64})\\\"").matcher(manifest);
            while (m.find()) { equal(m.group(2), HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(root.resolve(m.group(1))))), "evidence hash " + m.group(1)); count++; }
        }
        check(count >= 58, "29 captured source/javap pairs");
        check(Files.readString(root.resolve("source/C_02768.java")).contains("Objects.equals(var6, \"Forward\")") && Files.readString(root.resolve("javap/Snaplook.txt")).contains("bridge$setThirdPersonView"), "migration and camera bytecode evidence");
    }
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void equal(Object expected, Object actual, String message) { check(java.util.Objects.equals(expected, actual), message + ": expected " + expected + ", got " + actual); }
    private static void bits(float expected, float actual, String message) { check(Float.floatToRawIntBits(expected) == Float.floatToRawIntBits(actual), message + ": expected " + expected + ", got " + actual); }
}
