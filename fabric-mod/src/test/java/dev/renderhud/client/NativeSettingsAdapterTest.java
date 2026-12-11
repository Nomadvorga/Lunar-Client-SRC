package dev.renderhud.client;

import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.modules.crosshair.CrosshairSettings;

import java.lang.reflect.Constructor;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Standalone adapter checks. Needs compiled main/client classes and Gson; never starts Minecraft. */
public final class NativeSettingsAdapterTest {
    private static int assertions;

    public static void main(String[] args) throws Exception {
        numbersAndColors();
        copiedUpdatesAndReset();
        slidersAndPublishedChoices();
        boundedAndUnboundedTypedNumbers();
        copyFailuresRemainVisible();
        crosshairSwitchesSurviveSettingsReset();
        crosshairBitmapIsCompleteAndIsolated();
        System.out.println("NativeSettingsAdapterTest: " + assertions + " assertions passed");
    }

    private static void numbersAndColors() {
        check(NativeSettingsValues.integer("123456") == 123456, "six decimal digits are not a color");
        check(NativeSettingsValues.integer("12345678") == 12345678, "eight decimal digits are not a color");
        check(NativeSettingsValues.integer("23.0") == 23, "integral slider decimals retain integer fields");
        rejects(() -> NativeSettingsValues.integer("23.5"), "fractional integers fail");
        rejects(() -> NativeSettingsValues.integer("2147483648"), "overflow fails");
        rejects(() -> NativeSettingsValues.integer("NaN"), "non-finite number fails");
        check(NativeSettingsValues.color(0, "#123456") == 0xFF123456, "RGB gains opaque alpha");
        check(NativeSettingsValues.color(0, "00123456") == 0x00123456, "ARGB retains zero alpha");
        check(NativeSettingsValues.color(0, "-2146290602") == 0x80123456, "signed packed ARGB survives");
        check(NativeSettingsValues.color(0, "2148676694") == 0x80123456, "unsigned packed ARGB preserves the high bit");
        check(NativeSettingsValues.color(0, "4294967295") == -1, "unsigned white retains every ARGB bit");
        check(NativeSettingsValues.color(0, "0x00123456") == 0x00123456, "explicit hexadecimal retains zero alpha");
        rejects(() -> NativeSettingsValues.color(0, "4294967296"), "packed colors reject unsigned overflow");
        rejects(() -> NativeSettingsValues.color(0, "-2147483649"), "packed colors reject signed underflow");
        check(NativeSettingsValues.color(0x80123456, "{\"opacity\":0}") == 0x00123456, "opacity preserves RGB");
        check(NativeSettingsValues.color(0x80123456, "{\"hex\":\"#00FF00\"}") == 0xFF00FF00, "hex patch uses RGB convention");
        check(NativeSettingsValues.color(0x80123456, "{\"brightness\":0}") == 0x80000000, "brightness preserves alpha");
        rejects(() -> NativeSettingsValues.color(0, "{}"), "empty patch fails");
        rejects(() -> NativeSettingsValues.color(0, "{\"opacity\":2}"), "invalid opacity fails");
        rejects(() -> NativeSettingsValues.color(0, "{\"hue\":\"NaN\"}"), "invalid hue fails");
        rejects(() -> NativeSettingsValues.color(0, "{\"brightness\":0.5,\"unknown\":1}"), "unknown patch fields fail");
        rejects(() -> NativeSettingsValues.color(0, "{\"hex\":\"FFFFFF\",\"opacity\":0}"), "mixed hex and components fail");
    }

    private static void copiedUpdatesAndReset() throws Exception {
        Values initial = new Values(); initial.enabled = false;
        AtomicReference<Values> state = new AtomicReference<>(initial);
        AtomicInteger saves = new AtomicInteger();
        NativeModuleSettings.Page page = adapter(Values.class, state::get, Values::new, value -> {
            state.set((Values) value); saves.incrementAndGet();
        }, List.of(NativeModuleSettings.Option.number("count", "Count"), NativeModuleSettings.Option.color("color", "Color")));
        page.update("count", "123456");
        check(state.get() != initial && initial.count == 7, "update copies the current state");
        check(state.get().count == 123456 && saves.get() == 1, "numeric update persists exact decimal");
        page.update("color", "{\"opacity\":0}");
        check(state.get().color == 0x00123456, "color patch persists alpha");
        page.reset("color");
        check(state.get().color == 0x80123456, "reset uses packed integer rather than hex guessing");
        page.resetAll();
        check(!state.get().enabled && state.get().count == 7, "settings reset keeps module enabled state");
        int saved = saves.get();
        rejects(() -> page.update("count", "9.5"), "fractional count is rejected before persistence");
        rejects(() -> page.update("enabled", "true"), "unexposed field cannot be changed");
        check(saves.get() == saved && state.get().count == 7, "invalid values never commit");
    }

    private static void copyFailuresRemainVisible() throws Exception {
        AtomicInteger saves = new AtomicInteger();
        var page = adapter(BrokenCopy.class, BrokenCopy::new, BrokenCopy::new, ignored -> saves.incrementAndGet(),
                List.of(NativeModuleSettings.Option.number("count", "Count")));
        try { page.update("count", "8"); throw new AssertionError("copy failure disappeared"); }
        catch (IllegalStateException failure) { check(failure.getMessage().equals("copy failure"), "original copy exception is propagated"); }
        check(saves.get() == 0, "copy failure cannot fall back to a shallow commit");
        var mutable = adapter(MutableWithoutCopy.class, MutableWithoutCopy::new, MutableWithoutCopy::new,
                ignored -> saves.incrementAndGet(), List.of(NativeModuleSettings.Option.number("count", "Count")));
        rejects(() -> mutable.update("count", "8"), "mutable settings require explicit deep copy");
        check(saves.get() == 0, "unsupported mutable copy never commits");
    }

    private static void slidersAndPublishedChoices() throws Exception {
        AtomicReference<Values> state = new AtomicReference<>(new Values());
        AtomicInteger saves = new AtomicInteger();
        var page = adapter(Values.class, state::get, Values::new, value -> {
            state.set((Values) value); saves.incrementAndGet();
        }, List.of(NativeModuleSettings.Option.slider("width", "Width", .25, 2.25, .1),
                NativeModuleSettings.Option.choice("mode", "Mode", List.of("VISIBLE")),
                NativeModuleSettings.Option.text("label", "Label", 4)));
        page.update("width", "0.41");
        check(state.get().width == .45f, "slider steps start at the published minimum");
        page.update("width", "99");
        check(state.get().width == 2.25f, "slider bounds apply before owner persistence");
        rejects(() -> page.update("mode", "HIDDEN"), "enum constants excluded by the page are rejected");
        rejects(() -> page.update("label", "oversized"), "text bounds apply before owner persistence");
        check(state.get().mode == Mode.VISIBLE && state.get().label.equals("Text") && saves.get() == 2,
                "invalid controls leave owner values and persistence unchanged");
    }

    private static void boundedAndUnboundedTypedNumbers() throws Exception {
        AtomicReference<Values> state = new AtomicReference<>(new Values());
        AtomicInteger saves = new AtomicInteger();
        var page = adapter(Values.class, state::get, Values::new, value -> {
            state.set((Values) value); saves.incrementAndGet();
        }, List.of(new NativeModuleSettings.Option("width", "Width", NativeModuleSettings.Kind.NUMBER, .5, 3, 1, List.of()),
                NativeModuleSettings.Option.number("count", "Count")));
        page.update("width", "0");
        check(state.get().width == .5f, "bounded typed numbers clamp before committing the owner");
        page.update("width", "1.375");
        check(state.get().width == 1.375f, "typed continuous numbers preserve fractional precision");
        page.update("width", "99");
        check(state.get().width == 3, "bounded typed numbers clamp at their upper source bound");
        page.update("count", "-72");
        check(state.get().count == -72, "zero-to-zero NUMBER metadata means no published bounds");
        rejects(() -> page.update("width", "NaN"), "typed non-finite numbers cannot poison the owner");
        check(saves.get() == 4 && state.get().width == 3, "rejected typed input leaves the valid owner and storage intact");
    }

    private static void crosshairSwitchesSurviveSettingsReset() throws Exception {
        CrosshairSettings initial = new CrosshairSettings();
        initial.enabled = true; initial.normalEnabled = false; initial.friendly.enabled = true; initial.enemy.enabled = true;
        initial.friendly.width = 15;
        AtomicReference<CrosshairSettings> state = new AtomicReference<>(initial);
        var page = adapter(CrosshairSettings.class, state::get, CrosshairSettings::new,
                value -> state.set((CrosshairSettings) value), List.of(NativeModuleSettings.Option.slider("FRIENDLY.width", "Width", 0, 16, 1)));
        page.update("FRIENDLY.width", "12.0");
        check(state.get().friendly.width == 12 && initial.friendly.width == 15, "child updates keep independent copied owners");
        page.resetAll();
        CrosshairSettings reset = state.get();
        check(reset.enabled && !reset.normalEnabled && reset.friendly.enabled && reset.enemy.enabled, "all crosshair child switches survive reset");
        check(reset.friendly.width == 4, "crosshair child options reset to actual defaults");
    }

    private static void crosshairBitmapIsCompleteAndIsolated() throws Exception {
        CrosshairSettings initial = new CrosshairSettings();
        initial.enabled = true; initial.friendly.enabled = true; initial.enemy.customBitmap[0] = true;
        AtomicReference<CrosshairSettings> state = new AtomicReference<>(initial);
        Class<?> bitmap = Class.forName("dev.renderhud.client.NativeModuleSettingsPages$CrosshairBitmapPage");
        Constructor<?> constructor = bitmap.getDeclaredConstructor(CrosshairSettings.Type.class, Supplier.class, Consumer.class);
        constructor.setAccessible(true);
        var page = (NativeModuleSettings.Page) constructor.newInstance(CrosshairSettings.Type.FRIENDLY,
                (Supplier<CrosshairSettings>) state::get, (Consumer<CrosshairSettings>) state::set);
        check(page.options().size() == 37 * 37 && page.nodes().size() == 37, "all 1369 pixels have source row hierarchy");
        page.update("pixel:36:36", "true");
        check(Boolean.TRUE.equals(page.value("pixel:36:36")) && state.get().friendly.customBitmap[1368], "last pixel maps row-major");
        check(!initial.friendly.customBitmap[1368] && state.get().enemy.customBitmap[0], "bitmap change copies and isolates children");
        int before = System.identityHashCode(state.get());
        rejects(() -> page.update("pixel:37:0", "true"), "outside pixel fails");
        rejects(() -> page.update("pixel:1:1", "yes"), "non-boolean pixel fails");
        check(before == System.identityHashCode(state.get()), "invalid bitmap changes never save");
        check(Boolean.FALSE.equals(page.defaultValue("pixel:36:36")), "source bitmap default is empty");
        page.resetAll();
        check(!state.get().friendly.customBitmap[1368] && state.get().enemy.customBitmap[0], "bitmap reset only clears chosen child");
        check(state.get().enabled && state.get().friendly.enabled, "bitmap reset keeps feature switches");
    }

    private static NativeModuleSettings.Page adapter(Class<?> type, Supplier<?> current, Supplier<?> defaults,
                                                       Consumer<Object> save, List<NativeModuleSettings.Option> options) throws Exception {
        Class<?> adapter = Class.forName("dev.renderhud.client.NativeModuleSettingsPages$PageAdapter");
        Constructor<?> constructor = adapter.getDeclaredConstructor(String.class, String.class, String.class, Class.class,
                Supplier.class, Supplier.class, Consumer.class, Consumer.class, List.class, List.class, Consumer.class);
        constructor.setAccessible(true);
        return (NativeModuleSettings.Page) constructor.newInstance("test", "Test", "", type, current, defaults,
                (Consumer<Object>) ignored -> { }, save, options, null, null);
    }

    public static final class Values {
        public boolean enabled = true;
        public int count = 7;
        public int color = 0x80123456;
        public float width = 1;
        public Mode mode = Mode.VISIBLE;
        public String label = "Text";
    }
    public enum Mode { VISIBLE, HIDDEN }
    public static final class BrokenCopy {
        public int count;
        public BrokenCopy copy() { throw new IllegalStateException("copy failure"); }
    }
    public static final class MutableWithoutCopy {
        public int count;
        public int[] mutable = new int[]{1};
    }
    private static void rejects(Runnable action, String message) {
        try { action.run(); } catch (RuntimeException expected) { assertions++; return; }
        throw new AssertionError(message);
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        assertions++;
    }
}
