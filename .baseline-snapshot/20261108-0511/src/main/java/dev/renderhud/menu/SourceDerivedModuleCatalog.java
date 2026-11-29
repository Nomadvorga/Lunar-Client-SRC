package dev.renderhud.menu;

import java.util.List;
import java.util.Objects;

/**
 * Exact option declarations recovered from the Apollo module sources.
 *
 * <p>This catalog is deliberately separate from {@link LocalModuleRegistry}:
 * source declarations prove the native option contract, but they do not prove
 * a working Fabric renderer or event owner. A module must not become a browser
 * card until its local runtime gate is complete.</p>
 */
public final class SourceDerivedModuleCatalog {
    public enum Kind { TOGGLE, INTEGER, FLOAT, COLOR }

    public record Option(String id, Kind kind, double min, double max, Object defaultValue,
                         boolean deprecated) {
        public Option {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(kind, "kind");
            Objects.requireNonNull(defaultValue, "defaultValue");
            if (kind == Kind.INTEGER || kind == Kind.FLOAT) {
                if (!Double.isFinite(min) || !Double.isFinite(max) || max < min) {
                    throw new IllegalArgumentException("Invalid numeric option range");
                }
            }
        }

        public static Option toggle(String id, boolean value) {
            return new Option(id, Kind.TOGGLE, 0, 1, value, false);
        }

        public static Option toggle(String id, boolean value, boolean deprecated) {
            return new Option(id, Kind.TOGGLE, 0, 1, value, deprecated);
        }

        public static Option integer(String id, int min, int max, int value, boolean deprecated) {
            return new Option(id, Kind.INTEGER, min, max, value, deprecated);
        }

        public static Option floating(String id, float min, float max, float value) {
            return new Option(id, Kind.FLOAT, min, max, value, false);
        }

        public static Option floating(String id, float min, float max, float value, boolean deprecated) {
            return new Option(id, Kind.FLOAT, min, max, value, deprecated);
        }

        public static Option color(String id, int value, boolean deprecated) {
            return new Option(id, Kind.COLOR, 0, 0, value, deprecated);
        }
    }

    public record Module(String id, String sourceOwner, List<Option> options) {
        public Module {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(sourceOwner, "sourceOwner");
            options = List.copyOf(Objects.requireNonNull(options, "options"));
        }

        public Option option(String id) {
            return options.stream().filter(option -> option.id().equals(id)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Unknown option: " + id));
        }
    }

    private static final String OWNER_PREFIX =
            "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.";

    private SourceDerivedModuleCatalog() {
    }

    /** Five non-server modules selected for the first source-derived batch. */
    public static List<Module> firstBatch() {
        return List.of(lighting(), crosshair(), chunkBorders(), cooldowns(), hitbox());
    }

    public static Module lighting() {
        return new Module("lighting", OWNER_PREFIX + "HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", List.of(
                Option.toggle("enabled", true),
                Option.toggle("full-bright", true),
                Option.floating("brightness-boost", 1.0f, 10.0f, 1.0f)));
    }

    public static Module crosshair() {
        return new Module("crosshair", OWNER_PREFIX + "HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", List.of(
                Option.toggle("enabled", false),
                Option.integer("crosshair-thickness", 1, 5, 1, true),
                Option.integer("crosshair-size", 0, 8, 4, true),
                Option.integer("crosshair-gap", 0, 8, 0, true),
                Option.toggle("crosshair-dot", true, true),
                Option.toggle("crosshair-outline", false, true),
                Option.floating("outline-thickness", 0.0f, 1.0f, 0.5f, true),
                Option.color("outline-color", 0x88000000, true),
                Option.toggle("custom-scale", false, true),
                Option.color("color", 0xFFFFFFFF, true),
                Option.color("friendly-color", 0xFF33FF33, true),
                Option.color("enemy-color", 0xFFFF3333, true)));
    }

    public static Module chunkBorders() {
        return new Module("chunk-borders", OWNER_PREFIX + "HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", List.of(
                Option.toggle("enabled", false),
                Option.toggle("grid", true),
                Option.floating("grid-size", 1.0f, 5.0f, 1.0f),
                Option.floating("grid-line-thickness", 1.0f, 5.0f, 1.0f),
                Option.color("grid-color", 0xFFFFFF00, false),
                Option.toggle("inner-corners", true),
                Option.floating("inner-corner-thickness", 1.0f, 5.0f, 1.0f),
                Option.color("inner-chunk-corner-color", 0xFF0000FF, false),
                Option.toggle("outer-corners", true),
                Option.floating("outer-corner-thickness", 1.0f, 5.0f, 1.0f),
                Option.color("outer-chunk-corner-color", 0xFFFF0000, false)));
    }

    public static Module cooldowns() {
        return new Module("cooldowns", OWNER_PREFIX + "OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC", List.of(
                Option.toggle("enabled", true),
                Option.floating("scale", 0.25f, 5.0f, 1.0f),
                Option.color("cooldown-circle-start-color", 0x99595959, false),
                Option.color("cooldown-circle-end-color", 0xFFE5E5E5, false),
                Option.color("cooldown-edge-color", 0xFF404040, false),
                Option.color("text-color", 0xFFFFFFFF, false)));
    }

    public static Module hitbox() {
        var options = new java.util.ArrayList<Option>();
        options.add(Option.toggle("enabled", false));
        options.add(Option.toggle("max-distance-toggle", false));
        options.add(Option.integer("max-distance", 1, 128, 64, false));
        for (String type : List.of("player", "item", "exp-orb", "item-frame", "firework", "wither-skull",
                "snowball", "fireball", "arrow", "projectile", "monster", "passive", "other")) {
            options.addAll(hitbox(type));
        }
        options.add(Option.floating("hitbox-mob-line-width", 1.0f, 5.0f, 1.0f, true));
        options.add(Option.color("hitbox-mob-line-color", 0xFFFFFFFF, true));
        options.add(Option.toggle("hitbox-mob-look-vector", false, true));
        options.add(Option.toggle("hitbox-mob-show", true, true));
        return new Module("hitbox", OWNER_PREFIX + "IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", options);
    }

    private static List<Option> hitbox(String type) {
        return List.of(
                Option.toggle("hitbox-" + type + "-show", true),
                Option.floating("hitbox-" + type + "-line-width", 1.0f, 5.0f, 1.0f),
                Option.color("hitbox-" + type + "-line-color", 0xFFFFFFFF, false),
                Option.toggle("hitbox-" + type + "-look-vector", false));
    }
}
