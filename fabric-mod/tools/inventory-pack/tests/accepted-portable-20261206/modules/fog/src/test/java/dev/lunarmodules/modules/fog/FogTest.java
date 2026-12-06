package dev.lunarmodules.modules.fog;

import dev.lunarmodules.core.ChromaColor;
import java.awt.Color;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static dev.lunarmodules.modules.fog.Fog.*;

public final class FogTest {
    private static int checks;
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void eq(float expected, float actual, String message) { check(Float.floatToIntBits(expected) == Float.floatToIntBits(actual), message + ": " + expected + " != " + actual); }
    private static final class Clock implements ColorClock {
        boolean replay; long millis; long nanos; long step; int nanoReads, millisReads;
        public boolean replayPlayback() { return replay; }
        public long gameSystemTimeMillis() { millisReads++; return millis; }
        public long monotonicNanoseconds() { nanoReads++; long result = nanos; nanos += step; return result; }
    }
    private static final class State implements LegacyFogState {
        final List<String> calls = new ArrayList<>();
        LegacyEvent event; boolean fail;
        private void write(String name, float value) {
            check(!event.cancelled(), "native setter runs before cancellation");
            if (fail) throw new UnsupportedOperationException("Native fog setter unavailable");
            calls.add(name + ":" + Float.toHexString(value));
        }
        public void setFogDensity(float value) { write("density", value); }
        public void setFogStart(float value) { write("start", value); }
        public void setFogEnd(float value) { write("end", value); }
    }
    private static LegacyEvent legacy(Type type, Parameter parameter, float value) { return new LegacyEvent(type, 500, true, parameter, value, false); }
    private static void defaultsAndConfig() {
        Fog fog = new Fog(new Version(30)); Settings s = fog.settings();
        check(!fog.isEnabled(), "source super(false)");
        for (DensityOption option : DensityOption.values()) {
            eq(1, s.density(option), option.key); s.setDensity(option, -1); eq(0, s.density(option), "min");
            s.setDensity(option, 5); eq(option.max, s.density(option), "max");
            s.setDensity(option, .1234567f); eq(.1234567f, s.density(option), "no rounding");
        }
        for (ColorOption option : ColorOption.values()) {
            ColorSettings c = s.color(option);
            check(c.argb() == option.defaultArgb && !c.enabled() && !c.chroma(), "packed default and gates");
            check(c.chromaSpeed() == 40 && c.chromaType() == ChromaColor.Type.WAVE, "chroma defaults");
        }
        s.reset(); check(s.saveOptions().isEmpty(), "default omission");
        ColorSettings persistent = s.color(ColorOption.DIMENSION);
        s.loadOptions(Map.of("waterFogDensity", 1.23456f, "dimensionFogColorToggle", true, "dimensionFogColor",
                Map.of("value", 0x80123456, "chroma", true, "chromaSpeed", 73, "chromaType", "shift")));
        check(persistent == s.color(ColorOption.DIMENSION), "persistent color identity");
        check(persistent.argb() == 0x80123456 && persistent.chroma() && persistent.chromaSpeed() == 73 && persistent.chromaType() == ChromaColor.Type.SHIFT, "source nested schema");
        Settings copy = new Settings(); copy.loadOptions(s.saveOptions()); check(copy.saveOptions().equals(s.saveOptions()), "round trip");
        s.loadOptions(Map.of("dimensionFogColor", Map.of("chroma", true)));
        check(persistent.argb() == 0x80123456, "present object missing value keeps base");
        check(persistent.chroma() && persistent.chromaSpeed() == 40 && persistent.chromaType() == ChromaColor.Type.WAVE, "present object loads missing child defaults");
        persistent.setChromaType(ChromaColor.Type.SHIFT); persistent.setChromaSpeed(71);
        s.loadOptions(Map.of());
        check(persistent.argb() == ColorOption.DIMENSION.defaultArgb && persistent.chroma() && persistent.chromaSpeed() == 71, "absent parent resets base only");
        s.loadOptions(Map.of("dimensionFogColor", 0xff112233));
        check(persistent.argb() == 0xff112233 && persistent.chromaType() == ChromaColor.Type.SHIFT, "legacy scalar keeps children");
        s.reset(); check(s.saveOptions().isEmpty(), "explicit whole-subtree reset");
        persistent.setChromaSpeed(0); check(persistent.chromaSpeed() == 1, "chroma speed min");
        persistent.setChromaSpeed(101); check(persistent.chromaSpeed() == 100, "chroma speed max");
        try { s.loadOptions(Map.of("waterFogDensity", 1.81f)); throw new AssertionError("range accepted"); }
        catch (IllegalArgumentException expected) { eq(1, s.density(DensityOption.WATER), "invalid typed load before mutation"); }
    }
    private static void curvesAndVisibility() {
        for (int ordinal : new int[]{7, 8, 25, 26, 29, 30}) {
            Version version = new Version(ordinal); Fog f = new Fog(version);
            check(version.legacyEvent() == (ordinal <= 25), "event boundary");
            check(version.legacyDensitySetter() == (ordinal <= 7), "density boundary");
            check(DensityOption.WATER.visible(version), "water always visible");
            for (ColorOption option : ColorOption.values()) check(option.visible(version) == (option == ColorOption.RENDER_DISTANCE ? ordinal <= 29 : ordinal >= 30), "color UI gate");
            check(DensityOption.RENDER_DISTANCE.visible(version) == (ordinal <= 29), "render-distance UI");
            check(DensityOption.ATMOSPHERIC.visible(version) == (ordinal >= 30) && DensityOption.DIMENSION.visible(version) == (ordinal >= 30), "modern density UI");
            eq(500, f.endDistance(0, 100), "zero end"); eq(0, f.endDistance(0, 0), "zero end remains zero");
            eq(150, f.endDistance(.5f, 100), "linear end below default"); eq(50, f.endDistance(1.5f, 100), "linear end above default");
            eq(100 * Math.max(2f - 1.95f, .01f), f.endDistance(1.95f, 100), "source endpoint float subtract");
            eq(1, f.endDistance(9, 100), "source helper minimum .01");
            if (ordinal <= 29) {
                eq(50, f.startDistance(0, 0), "legacy zero-zero start"); eq(500, f.startDistance(0, 100), "legacy zero density");
                eq(.15f, f.startDistance(.5f, 0), "legacy zero distance substitute is multiplied");
                eq(150, f.startDistance(.5f, 100), "legacy start linear"); eq(50, f.startDistance(1.5f, 100), "legacy above default");
            } else {
                eq(.1f, f.startDistance(0, 0), "modern zero start returns .1"); eq(.1f, f.startDistance(0, 100), "modern density zero factor .001");
                eq(.1f, f.startDistance(.5f, 0), "modern zero start not multiplied");
                eq(100 * (.001f + .999f * .0625f), f.startDistance(.25f, 100), "cubic lower half");
                eq(100 * (.001f + .999f * .5f), f.startDistance(.5f, 100), "cubic midpoint");
                eq(100 * (.001f + .999f * .9375f), f.startDistance(.75f, 100), "cubic upper half");
                eq(100, f.startDistance(1, 100), "cubic identity");
                eq(100 * (.001f + .999f * 1.5f), f.startDistance(1.5f, 100), "cubic intentionally extrapolates above one");
            }
        }
    }
    private static void eventGatesAndOrder() {
        for (int ordinal : new int[]{7, 8, 25, 26, 29, 30}) for (Type type : Type.values()) {
            Fog f = new Fog(new Version(ordinal));
            for (DensityOption option : DensityOption.values()) f.settings().setDensity(option, .5f);
            boolean mapped = type == Type.WATER || type == Type.RENDER_DISTANCE || type == Type.ATMOSPHERIC || type == Type.DIMENSION;
            for (Parameter parameter : Parameter.values()) {
                State backend = new State(); LegacyEvent event = legacy(type, parameter, 100); backend.event = event;
                f.onLegacyParameter(event, Optional.empty(), backend);
                check(backend.calls.isEmpty() && !event.cancelled(), "disabled legacy untouched");
                f.setEnabled(true); f.onLegacyParameter(event, Optional.empty(), backend);
                boolean mutate = mapped && ordinal <= 25 && (parameter != Parameter.DENSITY || ordinal <= 7);
                check(event.cancelled() == mutate && backend.calls.size() == (mutate ? 1 : 0), "event/type/version matrix " + ordinal + "/" + type + "/" + parameter);
                if (mutate) {
                    float expected = parameter == Parameter.DENSITY ? 100 : 150;
                    check(backend.calls.get(0).equals(parameter.name().toLowerCase(java.util.Locale.ROOT) + ":" + Float.toHexString(expected)), "native setter/value fixture");
                }
                eq(100, event.value, "legacy value field remains final"); check(event.sourceDistance == 500 && event.sourceFlag, "legacy extras retained");
                f.setEnabled(false);
            }
            DistanceEvent distances = new DistanceEvent(type, 500, true, 100, 200);
            f.setEnabled(true); f.onDistances(distances, Optional.empty());
            eq(mapped && ordinal >= 26 ? (ordinal <= 29 ? 150 : 50.050003f) : 100, distances.start(), "combined start event routing");
            eq(mapped && ordinal >= 26 ? 300 : 200, distances.end(), "combined end event routing");
            check(distances.sourceDistance == 500 && distances.sourceFlag, "combined extras retained");
            distances = new DistanceEvent(type, 500, false, 100, 200); f.onDistances(distances, Optional.of(true));
            eq(100, distances.start(), "external fog off skips density");
            f.setEventDeliveryAllowed(false); f.onDistances(distances, Optional.of(false)); eq(100, distances.start(), "subscription gate");
        }
        Fog f = new Fog(new Version(7)); f.setEnabled(true);
        LegacyEvent unchanged = legacy(Type.WATER, Parameter.START, 10); f.onLegacyParameter(unchanged, Optional.empty(), null);
        check(!unchanged.cancelled(), "density one needs no native service");
        f.settings().setDensity(DensityOption.WATER, 0);
        f.onLegacyParameter(unchanged, Optional.of(true), null); check(!unchanged.cancelled(), "fog off needs no native service");
        try { f.onLegacyParameter(unchanged, Optional.empty(), null); throw new AssertionError("missing native setter accepted"); }
        catch (NullPointerException expected) { check(!unchanged.cancelled(), "missing service fails before cancellation"); }
        State failing = new State(); failing.event = unchanged; failing.fail = true;
        try { f.onLegacyParameter(unchanged, Optional.empty(), failing); throw new AssertionError("native failure hidden"); }
        catch (UnsupportedOperationException expected) { check(!unchanged.cancelled(), "native failure leaves original event uncancelled"); }
        State zero = new State(); zero.event = legacy(Type.WATER, Parameter.DENSITY, 3);
        f.onLegacyParameter(zero.event, Optional.of(false), zero); check(zero.calls.equals(List.of("density:0x0.0p0")), "zero density legacy write");
    }
    /** Independent original-helper arithmetic used to predict packed color before channel extraction. */
    private static int packed(ChromaColor.Type type, int speed, int argb, int width, int height, float position, long nanos) {
        float[] hsb = Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
        float hue;
        if (type == ChromaColor.Type.WAVE) {
            double rate = (101f - speed) / 100f;
            hue = (float) ((nanos + (width + height - position) * (2e7 * rate)) / (1e10 * rate) % 1.0);
        } else hue = (float) nanos / (1e10f * ((101f - speed) / 100f)) % 1f;
        return Color.HSBtoRGB(hue, hsb[1], hsb[2]);
    }
    private static void colorsAndReplay() {
        Fog f = new Fog(new Version(30));
        for (Type type : Type.values()) {
            ColorEvent event = new ColorEvent(type, 1, .2f, .3f, .4f); f.onColor(event, null);
            eq(.2f, event.red(), "disabled color untouched");
        }
        f.setEnabled(true);
        for (ColorOption option : ColorOption.values()) {
            ColorSettings c = f.settings().color(option); c.setEnabled(true); c.setArgb(0x00123456);
            ColorEvent event = new ColorEvent(option.type, 10, 0, 0, 0); f.onColor(event, null);
            eq(18 / 255f, event.red(), "alpha-zero red still used"); eq(52 / 255f, event.green(), "green"); eq(86 / 255f, event.blue(), "blue");
        }
        ColorEvent water = new ColorEvent(Type.WATER, 1, .1f, .2f, .3f); f.onColor(water, null); eq(.1f, water.red(), "water has no color option");
        ColorSettings c = f.settings().color(ColorOption.ATMOSPHERIC); c.setArgb(0xffe07020); c.setChroma(true);
        for (ChromaColor.Type type : ChromaColor.Type.values()) for (int speed : new int[]{1, 40, 100}) {
            c.setChromaType(type); c.setChromaSpeed(speed);
            Clock clock = new Clock(); clock.nanos = 123456789012345L; clock.step = 123456789;
            long first = clock.nanos; ColorContext context = new ColorContext(641, 359, clock);
            double sourcePosition = 16777217.123; ColorEvent event = new ColorEvent(Type.ATMOSPHERIC, sourcePosition, 0, 0, 0); f.onColor(event, context);
            float cast = (float) sourcePosition;
            eq((packed(type, speed, c.argb(), 641, 359, cast, first) >> 16 & 255) / 255f, event.red(), "red separate clock sample");
            eq((packed(type, speed, c.argb(), 641, 359, cast, first + clock.step) >> 8 & 255) / 255f, event.green(), "green separate sample");
            eq((packed(type, speed, c.argb(), 641, 359, cast, first + 2 * clock.step) & 255) / 255f, event.blue(), "blue separate sample");
            check(clock.nanoReads == 3 && clock.millisReads == 0, "three native nanosecond reads");
            clock = new Clock(); clock.replay = true; clock.millis = 12345; clock.nanos = Long.MAX_VALUE;
            context = new ColorContext(641, 359, clock); event = new ColorEvent(Type.ATMOSPHERIC, 10.5, 0, 0, 0); f.onColor(event, context);
            int expected = packed(type, speed, c.argb(), 641, 359, 10.5f, 12345000000L);
            eq((expected >> 16 & 255) / 255f, event.red(), "replay nanoseconds from game millis");
            eq((expected >> 8 & 255) / 255f, event.green(), "replay green"); eq((expected & 255) / 255f, event.blue(), "replay blue");
            check(clock.nanoReads == 0 && clock.millisReads == 3, "replay does not touch wall nanos");
        }
        c.setChromaType(ChromaColor.Type.WAVE); c.setChromaSpeed(40);
        for (int width : new int[]{16777217, Integer.MAX_VALUE}) {
            Clock clock = new Clock(); clock.nanos = 1234567890;
            ColorEvent event = new ColorEvent(Type.ATMOSPHERIC, 37.25, 0, 0, 0);
            f.onColor(event, new ColorContext(width, 1, clock));
            int expected = packed(ChromaColor.Type.WAVE, 40, c.argb(), width, 1, 37.25f, 1234567890);
            eq((expected >> 16 & 255) / 255f, event.red(), "integer dimension sum before conversion");
            eq((expected >> 8 & 255) / 255f, event.green(), "integer dimension sum green");
            eq((expected & 255) / 255f, event.blue(), "integer dimension sum blue");
        }
        try { f.onColor(new ColorEvent(Type.ATMOSPHERIC, 0, 0, 0, 0), null); throw new AssertionError("missing clock silently replaced"); }
        catch (NullPointerException expected) { check(true, "animated color requires context"); }
        // UI visibility is separate from event behavior; old render-distance color still handles supplied events.
        ColorEvent hidden = new ColorEvent(Type.RENDER_DISTANCE, 0, 0, 0, 0); f.onColor(hidden, null); eq(18 / 255f, hidden.red(), "hidden option still works");
        c.setEnabled(false); ColorEvent off = new ColorEvent(Type.ATMOSPHERIC, 0, .7f, .8f, .9f); f.onColor(off, null); eq(.7f, off.red(), "color toggle off");
    }
    private static void evidence() throws Exception {
        Path root = Path.of("reference"); byte[] source = Files.readAllBytes(root.resolve("client_p_62_p_09_p_49_Fog.java.txt"));
        check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(source)).equals("8b6124baac1efa89f0493bc493c7a7bf86b55d665e45d74a10bd215c1af01128"), "authoritative source SHA-256");
        String easing = Files.readString(root.resolve("client_util_C_04787-4.javap.txt"));
        check(easing.contains("Math.pow") && easing.contains("float 4.0f"), "actual cubic class bytecode");
        check(Files.readString(root.resolve("client_util_C_04787.javap.txt")).contains("127: putstatic     #68"), "cubic initializer field binding");
        check(Files.readString(root.resolve("mapping-extract.tiny")).contains("f_15896"), "mapped cubic field");
        check(Files.readString(root.resolve("client_p_67_p_10_p_87_p_10_C_04551-C_04556.javap.txt")).contains("setCancelled"), "native setter/cancellation evidence");
    }
    public static void main(String[] args) throws Exception {
        defaultsAndConfig(); curvesAndVisibility(); eventGatesAndOrder(); colorsAndReplay(); evidence();
        System.out.println("FogTest PASS: " + checks + " checks; defaults/config, exact curves/UI, event/type/version matrix, setter order/failure, colors/replay, portable evidence");
    }
}
