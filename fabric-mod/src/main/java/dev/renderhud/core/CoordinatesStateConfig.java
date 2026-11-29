package dev.renderhud.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;

import java.util.Objects;

/**
 * Persistence-compatible companion model for Coordinates placement state.
 *
 * <p>{@link CoordinatesConfigStore} deliberately remains the owner of the
 * existing eleven Coordinates options. This model serializes only placement
 * state, carries its own schema version, and can be embedded in a future
 * config store without changing that existing JSON contract.</p>
 */
public record CoordinatesStateConfig(int version, CoordinatesChildPlacementState placement) {
    public static final int CURRENT_VERSION = 1;

    private static final Gson JSON = new GsonBuilder()
            .setPrettyPrinting()
            .setStrictness(Strictness.STRICT)
            .create();

    public CoordinatesStateConfig {
        if (version != CURRENT_VERSION) {
            throw new IllegalArgumentException("Unsupported Coordinates state version: " + version);
        }
        Objects.requireNonNull(placement, "placement");
    }

    public static CoordinatesStateConfig defaults() {
        return new CoordinatesStateConfig(CURRENT_VERSION, CoordinatesChildPlacementState.defaults());
    }

    public CoordinatesStateConfig reset() {
        return defaults();
    }

    public CoordinatesStateConfig withPlacement(CoordinatesChildPlacementState nextPlacement) {
        return new CoordinatesStateConfig(CURRENT_VERSION, nextPlacement);
    }

    /** Stable JSON form: version, aggregate offset, then child offsets in Row order. */
    public String save() {
        JsonObject root = new JsonObject();
        root.addProperty("version", CURRENT_VERSION);
        root.add("aggregateOffset", offsetJson(placement.aggregateOffset()));
        if (placement.aggregateAnchor() != CoordinatesChildPlacementState.DEFAULT_AGGREGATE_ANCHOR) {
            root.addProperty("aggregateAnchor", placement.aggregateAnchor().id());
        }
        JsonObject children = new JsonObject();
        for (CoordinatesHudLayout.Row row : CoordinatesHudLayout.Row.values()) {
            HudPlacement.Offsets offset = placement.childOffsets().get(row);
            if (offset != null) children.add(row.name(), offsetJson(offset));
        }
        root.add("childOffsets", children);
        return JSON.toJson(root) + "\n";
    }

    public String toJson() {
        return save();
    }

    /**
     * Loads current JSON and migrates a missing/zero version to current
     * defaults. Missing aggregate or child entries are intentionally defaults;
     * unknown child names are ignored so unavailable future branches stay
     * unavailable rather than becoming visible.
     */
    public static CoordinatesStateConfig load(String serialized) {
        if (serialized == null || serialized.isBlank()) {
            throw new IllegalArgumentException("Coordinates state JSON must not be blank");
        }
        try {
            JsonObject root = JSON.fromJson(serialized, JsonObject.class);
            if (root == null) throw new IllegalArgumentException("Coordinates state JSON must be an object");
            int sourceVersion = version(root.get("version"));
            if (sourceVersion > CURRENT_VERSION) {
                throw new IllegalArgumentException("Unsupported Coordinates state version: " + sourceVersion);
            }

            CoordinatesChildPlacementState defaults = CoordinatesChildPlacementState.defaults();
            JsonElement aggregate = root.get("aggregateOffset");
            // Version zero was never written by this model. These aliases make
            // a hand-authored/early prototype state safe to migrate without
            // inventing values when the fields are absent.
            if (aggregate == null && sourceVersion == 0) aggregate = root.get("aggregate");
            if (aggregate == null && sourceVersion == 0
                    && (root.has("x") || root.has("y"))) aggregate = root;
            HudPlacement.Offsets aggregateOffset = readOffset(
                    aggregate, defaults.aggregateOffset());
            HudAnchor anchor = defaults.aggregateAnchor();
            JsonElement encodedAnchor = root.get("aggregateAnchor");
            if (encodedAnchor != null && encodedAnchor.isJsonPrimitive()) {
                HudAnchor stored = HudAnchor.fromId(encodedAnchor.getAsString());
                if (stored != null) anchor = stored;
            }
            CoordinatesChildPlacementState placement = defaults.withAggregate(anchor, aggregateOffset);

            JsonElement encodedChildren = root.get("childOffsets");
            if (encodedChildren == null && sourceVersion == 0) encodedChildren = root.get("children");
            if (encodedChildren != null) {
                if (!encodedChildren.isJsonObject()) {
                    throw new IllegalArgumentException("childOffsets must be an object");
                }
                JsonObject children = encodedChildren.getAsJsonObject();
                for (CoordinatesHudLayout.Row row : CoordinatesHudLayout.Row.values()) {
                    JsonElement encoded = children.get(row.name());
                    if (encoded != null) {
                        placement = placement.withChildOffset(row,
                                readOffset(encoded, CoordinatesChildPlacementState.DEFAULT_CHILD_OFFSET));
                    }
                }
            }
            return new CoordinatesStateConfig(CURRENT_VERSION, placement);
        } catch (JsonParseException | IllegalStateException | NullPointerException invalid) {
            throw new IllegalArgumentException("Invalid Coordinates state JSON", invalid);
        }
    }

    public static CoordinatesStateConfig fromJson(String serialized) {
        return load(serialized);
    }

    private static int version(JsonElement encoded) {
        if (encoded == null) return 0;
        if (!encoded.isJsonPrimitive() || !encoded.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException("version must be a number");
        }
        double value = encoded.getAsDouble();
        if (!Double.isFinite(value) || value < 0 || value != Math.rint(value)
                || value > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("version must be a non-negative integer");
        }
        return (int) value;
    }

    private static JsonObject offsetJson(HudPlacement.Offsets offset) {
        JsonObject object = new JsonObject();
        object.addProperty("x", offset.x());
        object.addProperty("y", offset.y());
        return object;
    }

    private static HudPlacement.Offsets readOffset(JsonElement encoded, HudPlacement.Offsets defaults) {
        if (encoded == null) return defaults;
        if (!encoded.isJsonObject()) throw new IllegalArgumentException("offset must be an object");
        JsonObject object = encoded.getAsJsonObject();
        float x = number(object.get("x"), defaults.x());
        float y = number(object.get("y"), defaults.y());
        return new HudPlacement.Offsets(x, y);
    }

    private static float number(JsonElement encoded, float defaultValue) {
        if (encoded == null) return defaultValue;
        if (!encoded.isJsonPrimitive() || !encoded.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException("offset component must be a number");
        }
        double value = encoded.getAsDouble();
        if (!Double.isFinite(value) || !Float.isFinite((float) value)) {
            throw new IllegalArgumentException("offset component must be finite");
        }
        return (float) value;
    }
}
