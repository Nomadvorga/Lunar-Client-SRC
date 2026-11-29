package dev.renderhud.menu;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.Strictness;
import dev.renderhud.core.CoordinatesSettings;
import dev.renderhud.core.HudSettings;

import java.util.List;
import java.util.Objects;

/**
 * Minecraft-independent settings groundwork for the existing Coordinates config.
 *
 * <p>The eleven IDs follow the declaration order in readable
 * {@code com/lunarclient/apollo/mods/impl/ModCoordinates.java:12-22}, mapped to
 * the current Java config's camelCase names. This is not a proven Coordinates
 * GUI hierarchy. The separately traced native renderer's settings construction
 * at lines 68-75 has GENERAL/COLORS, nested Background/Border and other controls;
 * see {@code docs/MODULE-DEOBFUSCATION.md} and {@code docs/NATIVE-GUI-EVIDENCE.md}.
 * Labels here are local English metadata, not recovered presentation order.</p>
 *
 * <p>{@code moveChildrenIndividually} is declared and persisted, but the local
 * runtime editor does not implement it. It is available here for config access
 * and reset only: no UI advertisement yet. This catalog does not imply that its
 * entries are ready to be shown as controls.</p>
 *
 * <p>Source lines 13 and 18 prove numeric limits, not slider increments. Numeric
 * metadata therefore has no step or slider encoding. Updates retain in-range
 * off-step values (subject to the config's double/float storage). Colors reuse
 * the public FPS adapter's static packed-ARGB/hex/HSV/opacity operations without
 * AWT. Animated chroma remains unavailable.</p>
 */
public final class NativeCoordinatesSettings {
    public enum Kind { TOGGLE, NUMBER, COLOR }

    /** Immutable declaration metadata; min/max are meaningful only for NUMBER. */
    public record Option(String id, String label, Kind kind, double min, double max) {}

    private static final List<Option> OPTIONS = List.of(
            new Option("enabled", "Coordinates HUD enabled", Kind.TOGGLE, 0, 0),
            new Option("scale", "HUD scale", Kind.NUMBER, 0.25, 5.0),
            new Option("textShadow", "Text Shadow", Kind.TOGGLE, 0, 0),
            new Option("showWhileTyping", "Show While Typing", Kind.TOGGLE, 0, 0),
            new Option("background", "Background", Kind.TOGGLE, 0, 0),
            new Option("border", "Border", Kind.TOGGLE, 0, 0),
            new Option("borderThickness", "Border Thickness", Kind.NUMBER, 0.5, 3.0),
            new Option("decimalCoordinates", "Decimal Coordinates", Kind.TOGGLE, 0, 0),
            new Option("moveChildrenIndividually", "Move Children Individually", Kind.TOGGLE, 0, 0),
            new Option("backgroundColor", "Background Color", Kind.COLOR, 0, 0),
            new Option("borderColor", "Border Color", Kind.COLOR, 0, 0));

    private static final Gson PATCH_JSON = new GsonBuilder().setStrictness(Strictness.STRICT).create();

    private NativeCoordinatesSettings() {}

    /** Immutable, declaration-ordered matches using the existing native search normalization. */
    public static List<Option> options(String query) {
        String needle = ModBrowserLayout.normalizeQuery(query);
        return OPTIONS.stream()
                .filter(option -> ModBrowserLayout.normalizeQuery(option.label()).contains(needle)
                        || ModBrowserLayout.normalizeQuery(option.id()).contains(needle))
                .toList();
    }

    public static Option option(String id) {
        for (Option option : OPTIONS) if (option.id().equals(id)) return option;
        throw BridgeJson.invalid("Unknown Coordinates setting: " + id);
    }

    /** Detached copy normalized by the current config schema; the input is never normalized in place. */
    public static CoordinatesSettings copy(CoordinatesSettings settings) {
        Objects.requireNonNull(settings, "settings");
        CoordinatesSettings copy = new CoordinatesSettings();
        copy.enabled = settings.enabled;
        copy.scale = settings.scale;
        copy.textShadow = settings.textShadow;
        copy.showWhileTyping = settings.showWhileTyping;
        copy.background = settings.background;
        copy.border = settings.border;
        copy.borderThickness = settings.borderThickness;
        copy.decimalCoordinates = settings.decimalCoordinates;
        copy.moveChildrenIndividually = settings.moveChildrenIndividually;
        copy.backgroundColor = settings.backgroundColor;
        copy.borderColor = settings.borderColor;
        copy.normalize();
        return copy;
    }

    /**
     * Returns a detached, normalized candidate for the existing config store.
     * Boolean/number patches are strict JSON primitives; color patches are JSON
     * objects as in the FPS adapter. Finite numbers clamp to the source limits
     * before float storage, without quantization. Reset uses the current schema's
     * default for this ID and ignores encoded input. Unknown IDs and invalid or
     * nonfinite patches throw without changing current; this method performs no I/O.
     */
    public static CoordinatesSettings update(CoordinatesSettings current, String id, String encoded, boolean reset) {
        Option option = option(id);
        JsonObject target = BridgeJson.GSON.toJsonTree(copy(current)).getAsJsonObject();
        JsonElement value = reset
                ? BridgeJson.GSON.toJsonTree(new CoordinatesSettings()).getAsJsonObject().get(id)
                : parsePatch(encoded);
        switch (option.kind()) {
            case TOGGLE -> BridgeJson.bool(value);
            case NUMBER -> value = new JsonPrimitive(Math.clamp(BridgeJson.number(value), option.min(), option.max()));
            case COLOR -> {
                if (!reset) value = new JsonPrimitive(patchedColor(target.get(id).getAsInt(), value));
            }
        }
        target.add(id, value);
        CoordinatesSettings updated = BridgeJson.GSON.fromJson(target, CoordinatesSettings.class);
        updated.normalize();
        return updated;
    }

    /** Reads the live config value, without normalization or coercion from another kind. */
    public static boolean toggleValue(CoordinatesSettings settings, String id) {
        requireKind(option(id), Kind.TOGGLE);
        Objects.requireNonNull(settings, "settings");
        return switch (id) {
            case "enabled" -> settings.enabled;
            case "textShadow" -> settings.textShadow;
            case "showWhileTyping" -> settings.showWhileTyping;
            case "background" -> settings.background;
            case "border" -> settings.border;
            case "decimalCoordinates" -> settings.decimalCoordinates;
            case "moveChildrenIndividually" -> settings.moveChildrenIndividually;
            default -> throw BridgeJson.invalid("Unknown Coordinates toggle: " + id);
        };
    }

    public static double numberValue(CoordinatesSettings settings, String id) {
        requireKind(option(id), Kind.NUMBER);
        Objects.requireNonNull(settings, "settings");
        return id.equals("scale") ? settings.scale : settings.borderThickness;
    }

    /** Returns the config's packed AARRGGBB integer, including its alpha byte. */
    public static int colorValue(CoordinatesSettings settings, String id) {
        requireKind(option(id), Kind.COLOR);
        Objects.requireNonNull(settings, "settings");
        return id.equals("backgroundColor") ? settings.backgroundColor : settings.borderColor;
    }

    /** Accepts optional # plus RRGGBB (opaque) or AARRGGBB, exactly as FPS does. */
    public static String colorPatch(String hex) {
        return NativeFpsSettings.colorPatch(hex);
    }

    private static JsonElement parsePatch(String encoded) {
        if (encoded == null) throw BridgeJson.invalid("Expected JSON-encoded value");
        try {
            JsonElement value = PATCH_JSON.fromJson(encoded, JsonElement.class);
            if (value == null || value.isJsonNull()) throw BridgeJson.invalid("Expected non-null setting value");
            return value;
        } catch (JsonParseException invalidJson) {
            throw new IllegalArgumentException("Expected strict JSON-encoded value", invalidJson);
        }
    }

    private static int patchedColor(int current, JsonElement patch) {
        if (!patch.isJsonObject()) throw BridgeJson.invalid("Expected color JSON object");
        JsonObject update = patch.getAsJsonObject();
        // Guard types before calling FPS: Gson's getAsString also accepts numbers/arrays.
        for (var entry : update.entrySet()) {
            JsonElement value = entry.getValue();
            switch (entry.getKey()) {
                case "hex" -> NativeFpsSettings.colorPatch(string(value));
                case "hue", "saturation", "brightness", "opacity" -> {
                    double component = BridgeJson.number(value);
                    if (component < 0 || component > 1) {
                        throw BridgeJson.invalid("Color components must be between 0 and 1");
                    }
                }
                case "chroma" -> requireStaticChroma(value);
                default -> throw BridgeJson.invalid("Unknown color field: " + entry.getKey());
            }
        }
        // Use the public, detached FPS transaction as the shared color engine.
        // Only its packed color result is transferred; no FPS config is shared or saved.
        HudSettings scratch = new HudSettings();
        scratch.backgroundColor = current;
        HudSettings updated = NativeFpsSettings.update(scratch, "backgroundColor", patch.toString(), false);
        return NativeFpsSettings.colorValue(updated, "backgroundColor");
    }

    private static void requireStaticChroma(JsonElement patch) {
        if (!patch.isJsonObject()) throw BridgeJson.invalid("Expected chroma JSON object");
        for (var entry : patch.getAsJsonObject().entrySet()) {
            boolean supported = switch (entry.getKey()) {
                case "chroma" -> !BridgeJson.bool(entry.getValue());
                case "chromaSpeed" -> BridgeJson.number(entry.getValue()) == 40;
                case "chromaType" -> string(entry.getValue()).equals("STATIC");
                default -> throw BridgeJson.invalid("Unknown chroma field: " + entry.getKey());
            };
            if (!supported) throw new UnsupportedOperationException("Animated chroma is unavailable");
        }
    }

    private static String string(JsonElement value) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
            throw BridgeJson.invalid("Expected string");
        }
        return value.getAsString();
    }

    private static void requireKind(Option option, Kind kind) {
        if (option.kind() != kind) {
            throw BridgeJson.invalid("Expected " + kind + " Coordinates setting: " + option.id());
        }
    }
}
