package dev.lunarmodules.modules.zoom;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import dev.lunarmodules.modules.zoom.CameraInput.Key;

public final class ZoomModuleTest {
    private static int checks;
    private static final ZoomModule.Context LIVE = new ZoomModule.Context(false, false, () -> false);
    private static final class Fixture implements ZoomModule.CameraBackend, ZoomModule.NativeKey {
        long millis = 1000, nanos = 1_000_000_000L;
        boolean smooth, nativeDown, hasNativeKey = true;
        final List<String> calls = new ArrayList<>();
        final EnumSet<Key> physical = EnumSet.noneOf(Key.class);
        final ZoomModule.Settings settings = new ZoomModule.Settings();
        final ZoomModule module = new ZoomModule(settings, this, () -> millis, () -> nanos);
        @Override public boolean smoothCamera() { calls.add("getSmooth"); return smooth; }
        @Override public void setSmoothCamera(boolean value) { smooth = value; calls.add("smooth:" + value); }
        @Override public void requestFullChunkRenderUpdate() { calls.add("chunks"); }
        @Override public Optional<ZoomModule.NativeKey> nativeZoomKey() { return hasNativeKey ? Optional.of(this) : Optional.empty(); }
        @Override public boolean isDown() { return nativeDown; }
        @Override public void setPressed(boolean value) { nativeDown = value; calls.add("native:" + value); }
        CameraInput.Snapshot input(boolean gui, long recent) { return new CameraInput.Snapshot(gui, recent, physical::contains); }
        boolean key(boolean press) {
            if (press) physical.add(settings.zoomKeybind); else physical.remove(settings.zoomKeybind);
            return module.onKey(settings.zoomKeybind, press, input(false, 0));
        }
        float fov(float value, float partial, ZoomModule.Context context) {
            ZoomModule.FovEvent event = new ZoomModule.FovEvent(value, partial, 11, 12); module.onFov(event, context);
            bits(11, event.handFovPrevious(), "previous hand payload preserved"); bits(12, event.handFov(), "hand payload preserved"); return event.fov();
        }
    }
    public static void main(String[] args) throws Exception {
        defaultsAndConfig(); keyDispatch(); nativeBinding(); interpolationAndFov(); scrollAndGates(); externalZoom(); replayAndLifecycle(); renderConsumers(); evidence();
        System.out.println("ZoomModuleTest PASS (" + checks + " checks; source/bytecode fixtures, no original execution)");
    }
    private static void defaultsAndConfig() {
        Fixture f = new Fixture();
        check(f.module.isEnabled() && !f.module.isActive(), "enabled idle default");
        check(f.settings.zoomKeybind == Key.KEY_C && f.settings.smoothCamera && f.settings.smoothZoom && !f.settings.variableZoom && !f.settings.toggleKeyZoom, "key/boolean defaults");
        bits(1, f.settings.zoomScrollSpeed(), "scroll speed default"); equal(4, f.settings.zoomDivisor(), "divisor default"); bits(1, f.module.cameraSensitivity(), "raw sensitivity default");
        bits(1, f.module.state().scrollMultiplier(), "initial multiplier"); bits(0, f.module.state().smoothed(), "initial smooth is zero"); bits(0, f.module.state().previousSmoothed(), "initial previous zero");
        check(!f.module.state().applied() && !f.module.state().savedSmoothCamera() && !f.module.state().finalRenderUpdateSent(), "initial state flags");
        equal(List.of("zoomKeybind", "toggleKeyZoom", "smoothCamera", "smoothZoom", "variableZoom", "zoomScrollSpeed", "zoomDivisor", "cameraSensitivity"), ZoomModule.OPTION_ORDER, "option order");
        equal(Map.of(), f.module.save(), "default sparse save");
        f.settings.setZoomScrollSpeed(-1); bits(0.25F, f.settings.zoomScrollSpeed(), "UI speed min");
        f.settings.setZoomScrollSpeed(Float.NaN); bits(5, f.settings.zoomScrollSpeed(), "Comparable Float clamps NaN to max");
        f.settings.setCameraSensitivity(10); bits(2, f.module.cameraSensitivity(), "UI sensitivity max");
        f.settings.setCameraSensitivity(-1); bits(0.1F, f.module.cameraSensitivity(), "UI sensitivity min");
        f.settings.setZoomDivisor(4.5); equal(5, f.settings.zoomDivisor(), "UI integer rounding before clamp");
        f.settings.setZoomDivisor(0); equal(2, f.settings.zoomDivisor(), "divisor min"); f.settings.setZoomDivisor(11); equal(10, f.settings.zoomDivisor(), "divisor max");
        f.settings.variableZoom = true; f.settings.smoothCamera = false; f.settings.zoomKeybind = Key.KEY_MOUSE5; f.module.setEnabled(false);
        Map<String, Object> saved = f.module.save(); Fixture copy = new Fixture(); equal(List.of(), copy.module.load(saved), "valid load"); equal(saved, copy.module.save(), "roundtrip");
        equal(List.of("zoomKeybind", "zoomScrollSpeed", "zoomDivisor", "cameraSensitivity"), copy.module.load(Map.of("options", Map.of("zoomKeybind", "bad", "zoomScrollSpeed", 6, "zoomDivisor", 11, "cameraSensitivity", Float.NaN))), "load rejects ranges unlike UI setters");
        equal(10, copy.settings.zoomDivisor(), "invalid divisor retained"); bits(5, copy.settings.zoomScrollSpeed(), "invalid speed retained");
        copy.module.resetSettings(); equal(Map.of(), copy.module.save(), "settings reset");
        equal(List.of(), copy.module.load(Map.of("options", Map.of("zoomScrollSpeed", 0.25, "zoomDivisor", 2, "cameraSensitivity", 0.1))), "inclusive lower config bounds");
        equal(List.of(), copy.module.load(Map.of("options", Map.of("zoomScrollSpeed", 5, "zoomDivisor", 10, "cameraSensitivity", 2))), "inclusive upper config bounds");
    }
    private static void keyDispatch() {
        for (int hold : new int[]{0, 200, 201}) {
            Fixture f = new Fixture(); f.settings.toggleKeyZoom = true; f.key(true); f.millis += hold; f.key(false);
            check(f.module.isActive() == (hold <= 200), "toggle inclusive 200ms boundary"); equal(hold <= 200, f.module.drainKeyCallbacks().get(1).quickRelease(), "record quick-release bool");
        }
        Fixture f = new Fixture(); f.settings.toggleKeyZoom = true; f.key(true); f.key(false); f.millis += 20; f.key(true);
        equal(0L, f.module.keyState().pressedAtMillis(), "second press clears timestamp"); f.key(false); check(!f.module.isActive(), "second click toggles off");
        f.settings.toggleKeyZoom = false; f.physical.add(Key.KEY_C);
        check(f.module.onKey(Key.KEY_C, true, f.input(false, f.nanos)), "Zoom does not enable recent-screen suppression");
        f.physical.clear(); check(!f.module.onKey(Key.KEY_C, false, f.input(true, 0)), "GUI suppresses release");
        check(f.module.keyState().isDown() && f.module.isActive(), "GUI release retains key latch");
        f.module.setEnabled(false); check(!f.module.onKey(Key.KEY_C, false, f.input(false, 0)) && f.module.keyState().isDown(), "disabled release retains latch");
        f.module.setEnabled(true); check(f.key(false) && !f.module.isActive(), "later eligible release");
        Fixture repeat = new Fixture(); repeat.settings.toggleKeyZoom = true; repeat.key(true); repeat.millis++; repeat.key(true); repeat.key(false);
        check(!repeat.module.isActive(), "repeat DOWN invokes active callback clearing timestamp");
        Fixture absent = new Fixture(); check(!absent.module.onKey(Key.KEY_C, true, absent.input(false, 0)), "physical key state required");
        absent.physical.add(Key.KEY_C); check(!absent.module.onKey(Key.KEY_F, true, absent.input(false, 0)), "event key identity required");
    }
    private static void nativeBinding() {
        List<String> trace = new ArrayList<>();
        KeyBindingBridge.Registry registry = new KeyBindingBridge.Registry() {
            public KeyBindingBridge.Handle create(String name, Key original, String category, boolean controls) { trace.add("create:" + original); return key -> trace.add("created:" + key); }
            public void link(Optional<KeyBindingBridge.Handle> handle) { trace.add("link:" + handle.isPresent()); }
            public void refreshKeyTable() { trace.add("keys"); }
            public void refreshConflicts() { trace.add("conflicts"); }
        };
        KeyBindingBridge existing = new KeyBindingBridge(registry, "zoom", Key.KEY_C);
        existing.useExisting(Optional.of(key -> trace.add("existing:" + key)));
        existing.update("KEY_G", key -> trace.add("store:" + key));
        equal(List.of("link:true", "keys", "existing:KEY_G", "keys", "store:KEY_G", "conflicts"), trace, "existing optional native zoom binding is reused");
        check(!existing.createdNativeBinding(), "existing key lifetime remains native-owned");
        trace.clear(); KeyBindingBridge missing = new KeyBindingBridge(registry, "zoom", Key.KEY_C); missing.useExisting(Optional.empty());
        equal(List.of("link:false", "keys"), trace, "original empty optional still links and refreshes at construction");
        missing.update("KEY_C", key -> trace.add("store:" + key)); check(missing.createdNativeBinding() && trace.contains("create:KEY_C"), "missing optional key created only on assignment");
    }
    private static void interpolationAndFov() {
        Fixture initial = new Fixture(); bits(0, initial.fov(80, 0.5F, LIVE), "initial inactive tail uses zero smoothing"); equal(List.of("chunks"), initial.calls, "initial tail invalidates");
        Fixture f = new Fixture(); f.module.onTick(); bits(0.75F, f.module.state().smoothed(), "inactive first tick 0 + (1 - 0)*.75");
        f.key(true); bits(30, f.fov(80, 0.5F, LIVE), "first active frame uses lerp zero to .75");
        equal(List.of("getSmooth", "chunks", "smooth:true"), f.calls, "enter saves smooth/invalidate/forces smooth order");
        check(f.module.state().applied() && !f.module.state().finalRenderUpdateSent(), "entry flags");
        f.module.onTick(); bits(0.75F, f.module.state().previousSmoothed(), "previous tick shifted"); bits(0.375F, f.module.state().smoothed(), "applied target .25");
        bits(45, f.fov(80, 0.5F, LIVE), "smoothed frame .5625");
        f.calls.clear(); f.key(false); bits(45, f.fov(80, 0.5F, LIVE), "exit retains smooth visual tail");
        equal(List.of("smooth:false", "chunks", "chunks"), f.calls, "exit restore then entry dirty plus tail dirty"); bits(1, f.module.scaleFactor(0.5F, () -> false), "public factor ignores inactive tail");
        f.calls.clear(); int ticks = 0; while (f.module.state().smoothed() != 1.0F && ticks++ < 100) f.module.onTick();
        check(ticks < 100, "float recurrence converges to one"); bits(80, f.fov(80, 0, LIVE), "terminal no lerp even with stale previous");
        equal(List.of("chunks"), f.calls, "one terminal render update"); f.calls.clear(); f.fov(80, 1, LIVE); check(f.calls.isEmpty(), "terminal dirty only once");
        Fixture direct = new Fixture(); direct.settings.smoothZoom = false; direct.settings.smoothCamera = false; direct.module.onTick(); bits(0, direct.module.state().smoothed(), "smooth disabled tick no mutation");
        direct.key(true); bits(20, direct.fov(80, 0.5F, LIVE), "direct divisor FOV"); equal(List.of("getSmooth", "chunks"), direct.calls, "smooth camera disabled no force");
        direct.calls.clear(); direct.module.setActive(false); bits(80, direct.fov(80, 0.5F, LIVE), "direct exit"); equal(List.of("smooth:false", "chunks"), direct.calls, "direct exit restores captured native value");
        bits(2, ZoomModule.lerp(2, 4, -1), "lerp negative boundary"); bits(2, ZoomModule.lerp(2, 4, 0), "lerp zero"); bits(3, ZoomModule.lerp(2, 4, 0.5F), "lerp midpoint"); bits(4, ZoomModule.lerp(2, 4, 1), "lerp one"); bits(4, ZoomModule.lerp(2, 4, 2), "lerp above one");
        check(Float.isNaN(ZoomModule.lerp(2, 4, Float.NaN)), "NaN interpolation propagation");
        Fixture target = new Fixture(); target.module.setActive(true); target.module.onTick(); bits(0.75F, target.module.state().smoothed(), "tick target is applied, not active");
    }
    private static void scrollAndGates() {
        Fixture f = new Fixture(); f.settings.smoothZoom = false; f.settings.variableZoom = true;
        check(!f.module.onScroll(1, LIVE), "scroll gate uses applied"); f.module.setActive(true); f.fov(80, 1, LIVE);
        check(f.module.onScroll(0, LIVE), "zero delta positive branch and cancel"); bits(1.5F, f.module.state().scrollMultiplier(), "zero delta adds half");
        f.module.onScroll(Double.NaN, LIVE); bits(2, f.module.state().scrollMultiplier(), "NaN delta positive branch");
        f.module.onScroll(-1, LIVE); bits(1.5F, f.module.state().scrollMultiplier(), "negative direction");
        ZoomModule.Context gui = new ZoomModule.Context(true, false, () -> false);
        ZoomModule.State before = f.module.state(); check(!f.module.onScroll(1, gui), "GUI scroll blocked"); bits(80, f.fov(80, 1, gui), "GUI FOV not touched"); equal(before, f.module.state(), "GUI leaves applied state intact");
        check(f.module.onScroll(1, new ZoomModule.Context(true, true, () -> false)), "replay GUI scroll permitted");
        for (int i = 0; i < 50; i++) f.module.onScroll(1, LIVE); bits(10, f.module.state().scrollMultiplier(), "upper multiplier clamp");
        for (int i = 0; i < 50; i++) f.module.onScroll(-1, LIVE); bits(0.35F, f.module.state().scrollMultiplier(), "lower double clamp then float cast"); bits(1.4F, f.module.effectiveDivisor(), "lower bound divisor product");
        f.settings.variableZoom = false; bits(4, f.module.effectiveDivisor(), "stored multiplier ignored when option off");
        check(!f.module.onScroll(1, LIVE), "variable disabled gate"); f.settings.variableZoom = true; f.module.setActive(false);
        check(f.module.onScroll(1, LIVE), "scroll still permitted before FOV clears applied"); f.fov(80, 1, LIVE); bits(1, f.module.state().scrollMultiplier(), "exit resets multiplier");
        check(!f.module.onScroll(1, LIVE), "scroll after exit blocked");
        Fixture disabled = new Fixture(); disabled.module.setActive(true); disabled.module.setEnabled(false); ZoomModule.State saved = disabled.module.state();
        disabled.module.onTick(); disabled.module.onScreenChanged(); disabled.module.onScreenLifecycleEvent(); disabled.module.onBeforeFov();
        bits(80, disabled.fov(80, 1, LIVE), "disabled FOV untouched"); equal(saved, disabled.module.state(), "disabled event listeners do not mutate"); check(disabled.calls.isEmpty(), "disabled native operations absent");
    }
    private static void externalZoom() {
        Fixture f = new Fixture(); f.settings.smoothZoom = false; f.module.setActive(true);
        ZoomModule.Context external = new ZoomModule.Context(false, false, () -> true);
        bits(80, f.fov(80, 1, external), "external four compensates direct divisor four"); equal(List.of("chunks"), f.calls, "external skips native smooth capture and force");
        bits(1, f.module.scaleFactor(1, () -> true), "public active external factor");
        f.module.setActive(false); f.calls.clear(); bits(80, f.fov(80, 1, external), "inactive event does not compensate external"); equal(List.of("chunks"), f.calls, "external exit skips smooth restore");
        bits(4, f.module.scaleFactor(1, () -> true), "public inactive external factor still four");
        Fixture query = new Fixture(); query.settings.smoothZoom = false; query.module.setActive(true); int[] n = {0};
        bits(80, query.fov(80, 1, new ZoomModule.Context(false, false, () -> n[0]++ != 0)), "second external query is independent"); equal(2, n[0], "two external queries while active");
        equal(List.of("getSmooth", "chunks", "smooth:true"), query.calls, "first external predicate still controls smooth settings");
        Fixture stale = new Fixture(); stale.smooth = true; stale.module.setActive(true); stale.settings.smoothZoom = false; stale.fov(80, 1, external);
        stale.calls.clear(); stale.module.setActive(false); stale.fov(80, 1, LIVE); equal(List.of("smooth:false", "chunks"), stale.calls, "external entry did not overwrite default saved smooth state");
    }
    private static void replayAndLifecycle() {
        Fixture f = new Fixture(); check(f.module.recordZoomKey(0, false).isEmpty(), "initial cached false no packet");
        equal(new ZoomModule.RecordedZoom(2, false), f.module.recordZoomKey(2, true).orElseThrow(), "forced initial packet");
        f.module.applyRecordedZoom(true, true); check(f.module.isActive(), "fixed replay active");
        equal(new ZoomModule.RecordedZoom(3, true), f.module.recordZoomKey(3, false).orElseThrow(), "changed packet"); check(f.module.recordZoomKey(4, false).isEmpty(), "unchanged packet omitted");
        f.module.applyRecordedZoom(false, true); check(!f.module.isActive(), "detached replay clears requested state");
        f.module.setEnabled(false); f.module.applyRecordedZoom(true, true); check(f.nativeDown && !f.module.isActive(), "disabled playback drives native optional key");
        equal(new ZoomModule.RecordedZoom(5, true), f.module.recordZoomKey(5, true).orElseThrow(), "disabled recorder samples native");
        f.hasNativeKey = false; equal(new ZoomModule.RecordedZoom(6, false), f.module.recordZoomKey(6, false).orElseThrow(), "absent native records false"); f.module.applyRecordedZoom(true, true);
        f.module.setEnabled(true); f.module.onBeforeFov(); f.hasNativeKey = true; f.calls.clear(); f.module.onBeforeFov(); equal(List.of("native:false"), f.calls, "before FOV clears native key");
        Fixture screen = new Fixture(); screen.module.onTick(); screen.module.setActive(true); screen.fov(80, 1, LIVE); screen.module.onTick(); screen.module.onScreenLifecycleEvent();
        check(!screen.module.isActive() && screen.module.state().applied(), "lifecycle clears only active"); float previous = screen.module.state().previousSmoothed();
        screen.module.onScreenChanged(); bits(1, screen.module.state().smoothed(), "screen reset current only when applied inactive"); bits(previous, screen.module.state().previousSmoothed(), "previous untouched by screen reset");
        screen.calls.clear(); bits(80, screen.fov(80, 0, LIVE), "screen reset avoids stale previous interpolation"); equal(List.of("smooth:false", "chunks", "chunks"), screen.calls, "exit and terminal updates");
        screen.module.setActive(true); ZoomModule.State state = screen.module.state(); screen.module.resetSettings(); equal(state, screen.module.state(), "settings reset has no runtime reset");
        screen.module.setEnabled(false); screen.module.replayKeyCallback(false, false); check(!screen.module.isActive(), "replayed key callback bypasses disabled dispatcher");
        boolean threw = false; try { new ZoomModule(new ZoomModule.Settings(), null, () -> 1L, () -> 1L); } catch (NullPointerException expected) { threw = true; } check(threw, "missing native backend rejected");
    }
    private static void renderConsumers() {
        final class Matrix implements ZoomRenderHooks.Matrix {
            final List<String> calls = new ArrayList<>();
            public void push() { calls.add("push"); }
            public void translate(double x, double y, double z) { calls.add("translate:" + x + "," + y + "," + z); }
            public void scale(float x, float y, float z) { calls.add("scale:" + x + "," + y + "," + z); }
            public void pop() { calls.add("pop"); }
        }
        Matrix matrix = new Matrix();
        ZoomRenderHooks.Marker marker = new ZoomRenderHooks.Marker(10.26, -1.26, 2, 0.25F, 0.95F, 1, 81.25F);
        ZoomRenderHooks.renderMarker(matrix, marker, () -> matrix.calls.add("flag"), () -> matrix.calls.add("text"));
        equal(List.of("push", "translate:10.5,-1.5,0.0", "scale:4.0,4.0,4.0", "scale:1.0,1.0,1.0", "flag", "text", "pop"), matrix.calls, "marker round/translate/reciprocal/marker-scale/pass/pop order");
        matrix.calls.clear(); boolean threw = false;
        try { ZoomRenderHooks.renderMarker(matrix, marker, () -> { throw new IllegalStateException("native draw failed"); }, () -> matrix.calls.add("unreachable")); } catch (IllegalStateException expected) { threw = true; }
        check(threw && matrix.calls.get(matrix.calls.size() - 1).equals("pop") && !matrix.calls.contains("unreachable"), "marker native failure restores matrix and propagates");
        matrix.calls.clear(); ZoomRenderHooks.applyWaypointTransform(matrix, 10.26, -1.26, 2, 0.25F, 0.75F);
        equal(List.of("translate:10.5,-1.5,0.0", "scale:4.0,4.0,4.0", "scale:0.75,0.75,0.75"), matrix.calls, "waypoint separate three-axis scales");
        bits(16_777_218F, ZoomRenderHooks.roundWaypoint(2, 16_777_217.25), "waypoint rounding result casts to float");
        matrix.calls.clear(); ZoomRenderHooks.applyMarkerTransform(matrix, new ZoomRenderHooks.Marker(16_777_217.25, 0, 2, 1, 0.95F, 0, 0));
        equal("translate:1.67772175E7,0.0,0.0", matrix.calls.get(0), "marker rounded translation retains double precision");
        check(ZoomRenderHooks.markerInCenter(50, 50, 100, 100, 1), "marker center");
        check(!ZoomRenderHooks.markerInCenter(55, 50, 100, 100, 1), "strict radius boundary");
        check(ZoomRenderHooks.markerInCenter(69.5, 50, 100, 100, 0.25F) && !ZoomRenderHooks.markerInCenter(70, 50, 100, 100, 0.25F), "zoom scales hover radius by reciprocal");
        matrix.calls.clear(); ZoomRenderHooks.applyWaypointTransform(matrix, 0, 0, 2, 0, 1);
        equal("scale:Infinity,Infinity,Infinity", matrix.calls.get(1), "zero initial factor is not replaced with a guessed fallback");
    }
    private static void evidence() throws Exception {
        Path root = Path.of("evidence"); String manifest = Files.readString(root.resolve("manifest.json")); int count = 0;
        for (String type : List.of("source", "javap")) {
            var m = Pattern.compile("\\\"" + type + "\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"\\s*,\\s*\\\"" + type + "Sha256\\\"\\s*:\\s*\\\"([0-9a-f]{64})\\\"").matcher(manifest);
            while (m.find()) { equal(m.group(2), HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(root.resolve(m.group(1))))), "evidence hash " + m.group(1)); count++; }
        }
        check(count >= 68, "34 captured source/javap pairs");
        String source = Files.readString(root.resolve("source/Zoom.java")); String bytecode = Files.readString(root.resolve("javap/Zoom.txt"));
        check(source.contains("var2 * 0.5") && source.contains("1.4 / this.zoomDivisor") && bytecode.contains("double 1.4d") && bytecode.contains("float 0.75f"), "mixed double/float operands anchored in original");
    }
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void equal(Object expected, Object actual, String message) { check(java.util.Objects.equals(expected, actual), message + ": expected " + expected + ", got " + actual); }
    private static void bits(float expected, float actual, String message) { check(Float.floatToRawIntBits(expected) == Float.floatToRawIntBits(actual), message + ": expected " + expected + ", got " + actual); }
}
