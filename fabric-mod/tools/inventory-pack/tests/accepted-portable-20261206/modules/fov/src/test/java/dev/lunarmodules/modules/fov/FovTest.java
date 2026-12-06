package dev.lunarmodules.modules.fov;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import static dev.lunarmodules.modules.fov.Fov.*;

/** Standalone source-operand fixtures; never loads or executes the reference classes. */
public final class FovTest {
    private static int checks;
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void eq(float expected, float actual, String message) {
        check(Float.floatToIntBits(expected) == Float.floatToIntBits(actual), message + ": " + expected + " != " + actual);
    }
    private static Inputs input(PlayerState player, long millis, boolean replay, boolean paused) {
        return new Inputs(Optional.ofNullable(player), Optional.empty(), millis, replay, paused);
    }
    private static PlayerState player(boolean flying, boolean sprint, double attribute, float walk,
                                      boolean slow, OptionalInt speed, boolean using, ItemInUse item, int ticks) {
        return new PlayerState(flying, sprint, attribute, walk, slow, speed, using, item, ticks);
    }
    private static PlayerState movement(boolean flying, boolean sprint, double attribute, float walk) {
        return player(flying, sprint, attribute, walk, false, OptionalInt.empty(), false, ItemInUse.ABSENT, 0);
    }
    private static BaseFovEvent event() { return new BaseFovEvent(91, 13, 2, 3); }
    private static float base(Fov fov, PlayerState player, long time) {
        BaseFovEvent event = event(); fov.onBaseFov(event, input(player, time, false, false)); return event.fov();
    }
    private static void defaultsAndOptions() {
        Fov fov = new Fov(); Settings s = fov.settings();
        check(!fov.isEnabled(), "source super(false)");
        check(fov.smoothingState().equals(new SmoothingState(-1, 70, 0)), "constructor smoothing fields");
        for (Toggle key : Toggle.values()) check(s.get(key) == key.defaultValue, key.key);
        for (Degrees key : Degrees.values()) { eq(70, s.get(key), key.key); s.set(key, -5); eq(30, s.get(key), "degrees min"); s.set(key, 500); eq(110, s.get(key), "degrees max"); }
        for (Adjustment key : Adjustment.values()) {
            eq(key.defaultValue, s.get(key), key.key);
            s.set(key, key.min - 1); eq(key.min, s.get(key), "float min");
            s.set(key, key.max + 1); eq(key.max, s.get(key), "float max");
        }
        s.set(Adjustment.FLYING_MODIFIER, 1.24f); eq(1, s.get(Adjustment.FLYING_MODIFIER), "half step below tie");
        s.set(Adjustment.FLYING_MODIFIER, 1.25f); eq(1.5f, s.get(Adjustment.FLYING_MODIFIER), "half step tie");
        s.set(Adjustment.FLYING_MIN, -1.25f); eq(-1, s.get(Adjustment.FLYING_MIN), "negative Math.round tie");
        s.reset(); check(s.saveOptions().isEmpty(), "default omission");
        s.loadOptions(Map.of("staticFOV", true, "speedTwoFOV", 93, "aimingModifier", 1.25f));
        check(s.dynamicControlsHidden(), "source static visibility"); eq(93, s.get(Degrees.SPEED_TWO), "case-sensitive key");
        eq(1.5f, s.get(Adjustment.AIMING_MODIFIER), "load applies setter rounding");
        Settings loaded = new Settings(); loaded.loadOptions(s.saveOptions()); check(loaded.saveOptions().equals(s.saveOptions()), "round trip");
        try { s.loadOptions(Map.of("defaultFov", 111)); throw new AssertionError("invalid range accepted"); }
        catch (IllegalArgumentException expected) { check(s.get(Toggle.STATIC_FOV), "typed config validation before mutation"); }
        s.loadOptions(Map.of()); check(s.saveOptions().isEmpty(), "missing keys reset");
    }
    private static void selectionAndEvents() {
        Fov f = new Fov(); Settings s = f.settings();
        BaseFovEvent untouched = event(); f.onBaseFov(untouched, input(null, 0, false, false));
        eq(91, untouched.fov(), "disabled event"); check(untouched.writes() == 0, "disabled no writes");
        f.setEnabled(true); s.set(Toggle.SMOOTH_FOV, false);
        s.set(Degrees.DEFAULT, 71); s.set(Degrees.SPRINTING, 72); s.set(Degrees.FLYING, 73);
        s.set(Degrees.SLOWNESS, 74); s.set(Degrees.SPEED, 75); s.set(Degrees.SPEED_TWO, 76);
        eq(71, base(f, null, 0), "absent player default");
        PlayerState all = player(true, true, .2, .1f, true, OptionalInt.of(0), false, ItemInUse.ABSENT, 0);
        eq(75, base(f, all, 0), "speed zero overrides slow/flying/sprint");
        eq(76, base(f, player(true, true, .2, .1f, true, OptionalInt.of(-1), false, ItemInUse.ABSENT, 0), 0), "any nonzero amplifier uses second option");
        s.set(Toggle.DYNAMIC_EFFECTS, false); eq(73, base(f, all, 0), "flying overrides sprint");
        s.set(Toggle.DYNAMIC_FLYING, false); eq(72, base(f, all, 0), "sprint remains");
        s.set(Toggle.DYNAMIC_SPRINT, false); eq(71, base(f, all, 0), "no enabled selector");
        s.set(Toggle.DYNAMIC_EFFECTS, true);
        eq(74, base(f, player(true, true, .2, .1f, true, OptionalInt.empty(), false, ItemInUse.ABSENT, 0), 0), "slowness selector");
        Inputs externalStatic = new Inputs(Optional.of(all), Optional.of(false), 0, false, false);
        BaseFovEvent stat = event(); f.onBaseFov(stat, externalStatic); eq(71, stat.fov(), "external static gate");
        check(stat.writes() == 2 && stat.sourceSecondaryValue == 13 && stat.handPrevious == 2 && stat.handCurrent == 3, "early and final writes preserve event extras");
        MultiplierEvent cancelled = new MultiplierEvent(.4f, false); f.onMultiplier(cancelled, externalStatic);
        check(cancelled.cancelled(), "static cancels multiplier"); eq(.4f, cancelled.multiplier(), "static leaves multiplier untouched");
        s.set(Toggle.STATIC_FOV, true); check(f.usesStaticFov(input(null, 0, false, false)), "option static gate");
        f.setEventDeliveryAllowed(false); BaseFovEvent gate = event(); f.onBaseFov(gate, externalStatic); check(gate.writes() == 0, "inherited event gate");
        s.set(Toggle.STATIC_FOV, false); f.setEventDeliveryAllowed(true);
        MultiplierEvent dynamic = new MultiplierEvent(9, true); f.onMultiplier(dynamic, input(null, 0, false, false));
        eq(1, dynamic.multiplier(), "absent player multiplier"); check(dynamic.cancelled(), "does not clear another listener cancellation");
    }
    private static void smoothing() {
        Fov f = new Fov(); f.setEnabled(true); f.settings().set(Degrees.DEFAULT, 90);
        eq(70.1f, base(f, null, 1000), "first step is one ms");
        eq(72.09f, base(f, null, 1020), "20ms step retains float operand order");
        SmoothingState state = f.smoothingState();
        BaseFovEvent paused = event(); f.onBaseFov(paused, input(null, 2000, true, true)); eq(state.current(), paused.fov(), "paused replay freezes");
        check(f.smoothingState().lastUpdate() == 2000, "paused frame advances timestamp");
        f.settings().set(Degrees.DEFAULT, 80);
        float expected = state.current() + (80 - state.current()) * .005f;
        eq(expected, base(f, null, 9000), "target change resets elapsed");
        state = f.smoothingState(); f.setEnabled(false); base(f, null, 10000); check(f.smoothingState().equals(state), "disable retains state");
        f.setEnabled(true); eq(80, base(f, null, 11000), "reenable uses retained timestamp and saturates");
        f.settings().set(Degrees.DEFAULT, 100); base(f, null, 12000);
        state = f.smoothingState(); eq(state.current() + (100 - state.current()) * .005f, base(f, null, 11999), "backward time clamps to one ms");
        for (int i = 0; i < 5000; i++) base(f, null, 12000 + i * 20L);
        eq(100, f.smoothingState().current(), "epsilon snap reaches exact target");
        f.settings().set(Toggle.SMOOTH_FOV, false); f.settings().set(Degrees.DEFAULT, 31); eq(31, base(f, null, 0), "smoothing off snaps");
    }
    private static void multiplier() {
        Fov f = new Fov(); Settings s = f.settings();
        eq(1, f.calculateMultiplier(Optional.empty()), "null player");
        eq(1.5f, f.calculateMultiplier(Optional.of(movement(false, false, .2, .1f))), "movement only");
        eq(1.8f, f.calculateMultiplier(Optional.of(movement(false, true, .26, .1f))), "effects and sprint split recombine with default modifiers");
        eq(1.1f * 1.5f, f.calculateMultiplier(Optional.of(movement(true, false, .2, .1f))), "flying then movement");
        eq(1, f.calculateMultiplier(Optional.of(movement(true, false, .1, 0))), "zero walk resets flying too");
        eq(1, f.calculateMultiplier(Optional.of(movement(false, false, (double) .1f, .1f))), "zero ratio denominator resets NaN");
        eq(1, f.calculateMultiplier(Optional.of(movement(false, true, Double.POSITIVE_INFINITY, .1f))), "infinite speed resets");
        eq(1, f.calculateMultiplier(Optional.of(movement(false, false, Double.NaN, .1f))), "NaN resets");
        s.set(Toggle.DYNAMIC_EFFECTS, false); s.set(Toggle.DYNAMIC_SPRINT, false);
        eq(1.1f, f.calculateMultiplier(Optional.of(movement(true, true, .2, .1f))), "movement branches disabled");
        s.set(Toggle.DYNAMIC_FLYING, false);
        eq(1, f.calculateMultiplier(Optional.of(movement(true, true, .2, .1f))), "all motion disabled");
        for (int ticks : new int[]{0, 10, 20, 40, -10, -40}) {
            float charge = ticks == 10 || ticks == -10 ? .25f : ticks == -40 ? 4 : ticks == 0 ? 0 : 1;
            PlayerState p = player(false, false, .2, 0, false, OptionalInt.empty(), true, ItemInUse.BOW, ticks);
            eq(1 - charge * .15f, f.calculateMultiplier(Optional.of(p)), "bow after invalid walk reset ticks=" + ticks);
        }
        for (ItemInUse item : new ItemInUse[]{ItemInUse.ABSENT, ItemInUse.OTHER}) {
            eq(1, f.calculateMultiplier(Optional.of(player(false, false, .2, .1f, false, OptionalInt.empty(), true, item, 20))), "not actual bow");
        }
        eq(1, f.calculateMultiplier(Optional.of(player(false, false, .2, .1f, false, OptionalInt.empty(), false, ItemInUse.BOW, 20))), "bow not in use");
        s.set(Toggle.DYNAMIC_BOW, false); eq(1, f.calculateMultiplier(Optional.of(player(false, false, .2, 0, false, OptionalInt.empty(), true, ItemInUse.BOW, 20))), "bow toggle");
        s.reset(); s.set(Adjustment.FLYING_MIN, 2); s.set(Adjustment.FLYING_MAX, -2);
        s.set(Toggle.DYNAMIC_EFFECTS, false); s.set(Toggle.DYNAMIC_SPRINT, false);
        eq(3, f.calculateMultiplier(Optional.of(movement(true, false, .2, .1f))), "inverted bounds retain max(min,min(value,max))");
        s.reset(); s.set(Adjustment.MOVEMENT_MAX, .5f);
        eq(1.5f, f.calculateMultiplier(Optional.of(movement(false, false, 1, .1f))), "movement upper clamp");
        s.set(Toggle.DYNAMIC_EFFECTS, false); s.set(Adjustment.SPRINT_MIN, 2); s.set(Adjustment.SPRINT_MAX, 3);
        eq(3, f.calculateMultiplier(Optional.of(movement(false, true, .13, .1f))), "sprint clamp applied independently");
        s.reset(); s.set(Adjustment.AIMING_MIN, .5f); s.set(Adjustment.AIMING_MAX, .5f);
        eq(.5f, f.calculateMultiplier(Optional.of(player(false, false, .2, 0, false, OptionalInt.empty(), true, ItemInUse.BOW, 20))), "bow independent clamp after invalid movement reset");
        f.setEnabled(true); s.reset();
        MultiplierEvent event = new MultiplierEvent(99, false);
        f.onMultiplier(event, input(movement(false, false, .2, .1f), 0, false, false));
        eq(1.5f, event.multiplier(), "dynamic event receives calculated multiplier"); check(!event.cancelled(), "dynamic does not cancel");
        f.setEnabled(false); event = new MultiplierEvent(99, false); f.onMultiplier(event, input(null, 0, false, false));
        eq(99, event.multiplier(), "disabled multiplier event untouched");
    }
    private static void evidence() throws Exception {
        Path root = Path.of("reference");
        byte[] source = Files.readAllBytes(root.resolve("client_p_62_p_09_p_63_Fov.java.txt"));
        check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(source)).equals("c80a7bb20cb4a72b5ac4a95c8aacba2d7ea8ff98b4c01e0d91c48cb0b0302e28"), "authoritative source SHA-256");
        check(Files.readString(root.resolve("client_p_62_p_09_p_63_Fov.javap.txt")).contains("float 0.005f"), "original smoothing operand evidence");
        check(Files.readString(root.resolve("mapping-extract.tiny")).contains("m_17214"), "method mapping");
        check(Files.readString(root.resolve("ledger-extract.tsv")).contains("VERIFIED"), "original ledger retained");
    }
    public static void main(String[] args) throws Exception {
        defaultsAndOptions(); selectionAndEvents(); smoothing(); multiplier(); evidence();
        System.out.println("FovTest PASS: " + checks + " checks; defaults/config, selection/events, smoothing/replay, multiplier/bow, portable evidence");
    }
}
