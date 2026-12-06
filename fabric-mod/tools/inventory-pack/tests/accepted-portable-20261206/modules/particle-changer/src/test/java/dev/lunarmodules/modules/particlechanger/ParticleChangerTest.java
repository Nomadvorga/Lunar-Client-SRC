package dev.lunarmodules.modules.particlechanger;

import dev.lunarmodules.core.ChromaColor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.Pattern;
import dev.lunarmodules.modules.particlechanger.ParticleChanger.Child;
import static dev.lunarmodules.modules.particlechanger.ParticleChanger.*;
import static dev.lunarmodules.modules.particlechanger.ParticleType.*;

public final class ParticleChangerTest {
    private static int assertions;
    private static void check(boolean ok, String why) { assertions++; if (!ok) throw new AssertionError(why); }
    private static void eq(double actual, double expected, String why) { check(Double.doubleToLongBits(actual) == Double.doubleToLongBits(expected), why + ": " + actual + " != " + expected); }
    private static void fails(Runnable r, String why) { try { r.run(); throw new AssertionError(why); } catch (IllegalArgumentException | NullPointerException expected) { assertions++; } }
    private static final class Fixed extends Random {
        private final float value; int calls;
        Fixed(float value) { this.value = value; }
        @Override public float nextFloat() { calls++; return value; }
    }
    private record E(World world, boolean living, boolean player, boolean invisible, boolean alive,
                     boolean wasJustHurt, double x, double y, double z, float height) implements Entity {}
    private static final World WORLD = new World() {};
    private static E entity(boolean player) { return new E(WORLD, true, player, false, true, true, 2, 4, 6, 1.5f); }
    private static final class Capture implements Effects {
        final List<Object> events = new ArrayList<>();
        @Override public void emitParticleAtEntity(Entity target, ParticleType type) { events.add(List.of(target, type)); }
        @Override public void spawnBloodParticles(World world, double x, double y, double z) { events.add(List.of(world, x, y, z)); }
    }
    private static ParticleChanger all() { return new ParticleChanger(Map.of(), true, Locale.ROOT); }
    private static void evidence() throws Exception {
        for (String line : Files.readAllLines(Path.of("evidence/reference-sha256.tsv"))) {
            String[] pair = line.replace("\ufeff", "").split("\t");
            String actual = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of(pair[1]))));
            check(actual.equals(pair[0]), "local reference SHA-256 " + pair[1]);
        }
        String source = Files.readString(Path.of("reference/com/moonsworth/lunar/p_23/p_70/p_66/C_00727.java.txt"));
        var matcher = Pattern.compile("(?m)^   ([A-Z_]+)\\(([^;]+?)\\)[,;]$").matcher(source);
        int index = 0;
        while (matcher.find()) {
            ParticleType type = ParticleType.values()[index++];
            check(type.name().equals(matcher.group(1)), "source enum ordinal");
            String[] resources = matcher.group(2).replace("\"", "").split(", ");
            check(Arrays.equals(type.resourceLocations(), resources), "source resource/alias " + type.name());
        }
        check(index == ParticleType.values().length && index > 100, "all original particle constants");
        String child = Files.readString(Path.of("reference/com/moonsworth/lunar/client/p_62/p_09/p_01/C_03021.java.txt"));
        check(child.contains("nextFloat() <= var4") && child.contains("nextFloat(-0.2F, 0.2F)") && child.contains("nextFloat(0.6F, 1.3F)"), "source boundary/random operands");
        check(Files.readString(Path.of("evidence/inventory-row.csv")).contains("\"VERIFIED\""), "source status retained");
        check(Files.readString(Path.of("evidence/C_03021.named.javap.txt")).contains("java/util/Random.nextFloat"), "static bytecode evidence");
    }
    private static void registryAndDefaults() {
        ParticleChanger small = new ParticleChanger(Map.of(CRIT, new NativeParticle(7, "native:crit"), BLOOD, new NativeParticle(-1, "ignored")), false, Locale.ROOT);
        check(small.children().size() == 2, "only available children plus custom blood");
        check(small.children().get(0).type() == BLOOD, "blood first");
        check(small.child(CRIT).id().equals("PARTICLE_CHANGER_CRITICAL_CHILD"), "last resource alias ID");
        ParticleChanger turkish = new ParticleChanger(Map.of(CRIT, new NativeParticle(7, "crit")), false, Locale.forLanguageTag("tr"));
        check(turkish.child(CRIT).id().equals("PARTICLE_CHANGER_CR\u0130T\u0130CAL_CHILD"), "source default-locale uppercase captured at child construction");
        check(small.fromNativeId(7) == CRIT && small.fromNativeName("native:crit") == CRIT, "native registry exact identities");
        check(small.fromNativeName("critical") == null && small.fromNativeId(-1) == null, "no fabricated aliases / blood availability");
        check(small.child(null) == null && small.child(FLAME) == null, "nullable missing lookup");
        ParticleChanger p = all();
        check(!p.enabled() && p.children().size() == ParticleType.values().length, "parent disabled and source f16008 branch");
        check(!p.settings().hideAllParticles && !p.settings().alwaysEnchantStrikes, "general defaults");
        for (Child c : p.children()) {
            ChildSettings s = c.settings();
            check(!s.enabled && !s.overlayColor && !s.hideParticle && s.colorMode == ColorMode.OVERLAY, "child defaults");
            eq(s.scale, 1, "default scale"); eq(s.particleMultiplier, 1, "default multiplier"); check(s.color.argb() == -1, "white");
        }
        check(p.bloodSettings().playerBloodParticles && p.bloodSettings().entityBloodParticles && p.bloodSettings().selfBloodParticles && !p.bloodSettings().playBloodSound, "blood defaults");
        p.setAllChildrenEnabled(true); check(p.children().stream().allMatch(c -> c.settings().enabled), "enable all");
        p.setAllChildrenEnabled(false); check(p.children().stream().noneMatch(c -> c.settings().enabled), "disable all");
    }
    private static void math() {
        ParticleChanger p = all(); Child c = p.child(CRIT); Fixed zero = new Fixed(0);
        check(c.amount(null, false) == 1, "inactive amount does not consume random");
        c.settings().enabled = true;
        check(c.amount(zero, false) == 2 && zero.calls == 1, "integer multiplier includes random exactly zero");
        c.settings().particleMultiplier = 2.25f;
        check(c.amount(new Fixed(.25f), false) == 3, "fraction inclusive equality");
        check(c.amount(new Fixed(Math.nextUp(.25f)), false) == 2, "fraction above boundary");
        c.settings().particleMultiplier = .25f;
        check(c.amount(new Fixed(.5f), false) == 0 && c.amount(new Fixed(.25f), false) == 1, "fractional count zero or one");
        c.settings().particleMultiplier = 10;
        check(c.amount(new Fixed(0), false) == 11, "source upper endpoint inclusive random behavior");
        for (ParticleType type : List.of(BLOCK, BUBBLE, BUBBLE_POP)) {
            Child restricted = p.child(type); restricted.settings().enabled = true;
            check(restricted.disallowed(true) && !restricted.disallowed(false), "server-data restriction");
            check(restricted.amount(null, true) == 1, "disallowed amount no RNG");
            restricted.settings().hideParticle = true; check(restricted.hidden(), "hide independent of disallowed modifiers");
        }
        ChildSettings s = c.settings(); s.scale = .25f; eq(c.scale(2.5f), .625f, "scale product");
        s.scale = 2; eq(c.scale(2.5f), 5, "scale upper bound"); s.scale = 2.01f; fails(() -> c.scale(1), "invalid range"); s.scale = 1;
        s.color = new ColorOption(0x804080FF); s.overlayColor = true;
        eq(c.red(.5f, 1, 1, null), .5f * (64 / 255.0f), "overlay channel");
        eq(c.green(.5f, 1, 1, null), .5f * (128 / 255.0f), "green");
        eq(c.blue(.5f, 1, 1, null), .5f, "blue"); eq(c.alpha(.1f, 1, 1, null), 128 / 255.0f, "alpha replaces, not multiplies");
        s.colorMode = ColorMode.RECOLOR; eq(c.red(.5f, 1, 1, null), 64 / 255.0f, "recolor");
        s.overlayColor = false; eq(c.red(.5f, 1, 1, null), .5f, "no overlay"); eq(c.alpha(.1f, 1, 1, null), .1f, "alpha retained");
        eq(c.offset(new Fixed(0), 3.0), 3.0 + -.2f, "offset origin");
        eq(c.velocity(new Fixed(0), 3.0), 3.0 * .6f, "velocity origin");
        ColorOption wave = new ColorOption(0x80FF0000, true, 40, ChromaColor.Type.WAVE);
        check(wave.at(0, 300, 200, () -> 0) == 0x80FF0000, "wave source spatial period at sum=500");
        ColorOption shift = new ColorOption(0x80FF0000, true, 1, ChromaColor.Type.SHIFT);
        check(shift.at(50, 300, 200, () -> 5_000_000_000L) == 0x8000FFFF, "shift source float half-cycle");
        s.color = shift; s.overlayColor = true; check(c.green(1, 0, 0, () -> 5_000_000_000L) == 1, "animated hook color");
    }
    private static void eventsAndBlood() {
        ParticleChanger p = all(); Capture out = new Capture(); E local = entity(true), other = entity(false);
        SpawnEvent spawn = new SpawnEvent(CRIT, false); p.settings().hideAllParticles = true; p.onSpawn(spawn); check(!spawn.cancelled, "disabled subscription");
        p.setEnabled(true); p.onSpawn(spawn); check(spawn.cancelled, "hide all"); p.settings().hideAllParticles = false;
        spawn = new SpawnEvent(null, false); p.onSpawn(spawn); check(!spawn.cancelled, "null type");
        p.child(BLOCK).settings().enabled = true; p.child(BLOCK).settings().hideParticle = true;
        spawn = new SpawnEvent(BLOCK, false); p.onSpawn(spawn); check(spawn.cancelled, "hide blocked type remains active");
        p.settings().alwaysEnchantStrikes = true;
        check(p.onEnchantPreAttack(new PreAttack(null, null, false), null, false, null) == 0, "source instanceof safely rejects null target");
        check(p.onEnchantPreAttack(new PreAttack(other, null, false), null, false, out) == 1, "disabled sharpness child still emits original one");
        check(out.events.get(0).equals(List.of(other, ENCHANTED_HIT)), "native emit payload");
        check(p.onEnchantPreAttack(new PreAttack(other, null, true), null, false, null) == 0, "event marker test retained");
        E invisible = new E(WORLD, true, false, true, true, true, 0, 0, 0, 2);
        E dead = new E(WORLD, true, false, false, false, true, 0, 0, 0, 2);
        E nonliving = new E(WORLD, false, false, false, true, true, 0, 0, 0, 2);
        for (E e : List.of(invisible, dead, nonliving)) check(p.onEnchantPreAttack(new PreAttack(e, null, false), null, false, null) == 0, "attack target exclusions");
        Child blood = p.child(BLOOD); blood.settings().enabled = true;
        p.onBloodPreAttack(new PreAttack(other, new Vec3(11, 12, 13), false)); check(p.hasPendingHit(), "remember hit identity");
        out.events.clear(); check(p.onBloodTick(true, List.of(local, other, invisible, dead, nonliving), local, out) == 2, "blood filters");
        check(out.events.get(0).equals(List.of(WORLD, 2.0, 4.75, 6.0)), "fallback midpoint float height promoted before division");
        check(out.events.get(1).equals(List.of(WORLD, 11.0, 12.0, 13.0)) && !p.hasPendingHit(), "hit payload and end tick reset");
        p.bloodSettings().playerBloodParticles = false; check(p.onBloodTick(true, List.of(local, other), local, out) == 1, "player option");
        p.bloodSettings().playerBloodParticles = true; p.bloodSettings().entityBloodParticles = false;
        check(p.onBloodTick(true, List.of(local, other), local, null) == 0, "living option also blocks living players");
        p.bloodSettings().entityBloodParticles = true; p.settings().hideFirstPersonParticles = true;
        check(p.onBloodTick(true, List.of(local, other), local, out) == 1, "hide first person excludes self");
        p.settings().hideFirstPersonParticles = false; p.bloodSettings().selfBloodParticles = false;
        check(p.onBloodTick(true, List.of(local), local, null) == 0, "self option");
        p.settings().hideAllParticles = true; check(p.onBloodTick(true, List.of(other), local, out) == 1, "blood tick does not add hideAll gate");
        p.onBloodPreAttack(new PreAttack(other, new Vec3(1, 2, 3), false)); p.setEnabled(false);
        p.onBloodTick(false, null, null, null); check(p.hasPendingHit(), "no subscribed tick while disabled");
        p.setEnabled(true); p.onBloodTick(false, null, null, null); check(!p.hasPendingHit(), "world absent still clears hit");
        blood.settings().hideParticle = true; check(p.onBloodTick(true, List.of(other), null, null) == 0, "blood hidden");
        blood.settings().hideParticle = false; fails(() -> p.onBloodTick(true, List.of(other), null, null), "missing native emitter fails when required");
        p.bloodSettings().playBloodSound = true; check(p.playBloodSound(), "sound hook child-local enablement");
        p.close(); check(!p.enabled() && !p.hasPendingHit(), "owner disposal");
    }
    private static void config() {
        ParticleChanger p = all(); p.setEnabled(true); p.settings().alwaysEnchantStrikes = true;
        p.child(CRIT).settings().enabled = true; p.child(CRIT).settings().color = new ColorOption(0xFF123456, true, 77, ChromaColor.Type.SHIFT);
        p.bloodSettings().playBloodSound = true;
        Properties saved = p.save(); ParticleChanger copy = all(); copy.load(saved); check(saved.equals(copy.save()), "all option/config round trip");
        copy.load(new Properties()); check(saved.equals(copy.save()), "absent keys retain state");
        ChildSettings source = new ChildSettings(); source.scale = 2; source.color = new ColorOption(0xFFABCDEF, false, 40, ChromaColor.Type.WAVE);
        copy.applyToAll(source, EnumSet.of(CopyOption.COLOR, CopyOption.SCALE));
        check(copy.child(CRIT).settings().color.argb() == 0xFFABCDEF && copy.child(CRIT).settings().color.chroma() && copy.child(CRIT).settings().color.chromaSpeed() == 77, "applyToAll stored value only");
        eq(copy.child(BLOOD).settings().scale, 2, "apply includes blood");
        copy.resetOptions(); check(!copy.enabled() && !copy.child(CRIT).settings().enabled && !copy.bloodSettings().playBloodSound, "reset defaults");
    }
    public static void main(String[] args) throws Exception {
        evidence(); registryAndDefaults(); math(); eventsAndBlood(); config();
        System.out.println("ParticleChangerTest PASS: " + assertions + " source-derived assertions; no native/client execution");
    }
}
