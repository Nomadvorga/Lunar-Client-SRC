package dev.renderhud.deobfuscated.visual;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/** Editable native-screen cells for source codecs whose settings use private fields or records. */
public final class CodecSettings {
    public static final class BooleanCell { public boolean value; BooleanCell(boolean value) { this.value = value; } }
    public static final class IntegerCell { public long value; IntegerCell(long value) { this.value = value; } }
    public static final class DecimalCell { public double value; DecimalCell(double value) { this.value = value; } }
    public static final class TextCell { public String value; TextCell(String value) { this.value = value; } }
    private final Map<String, Object> root = new LinkedHashMap<>();
    private final Map<String, Supplier<JsonElement>> fields = new LinkedHashMap<>();
    public CodecSettings(JsonObject values) {
        values.entrySet().forEach(e -> add(e.getKey(), e.getValue()));
    }
    public Map<String, Object> settings() { return root; }
    private void add(String sourceKey, JsonElement value) {
        // Properties can contain both "color" and "color.chroma". Dots belong to the key;
        // PortableSettings already escapes dots in map paths without losing either value.
        if (value.isJsonObject()) {
            CodecSettings child = new CodecSettings(value.getAsJsonObject());
            root.put(sourceKey, child.settings()); fields.put(sourceKey, child::values); return;
        }
        if (!value.isJsonPrimitive()) { fields.put(sourceKey, value::deepCopy); return; }
        JsonPrimitive p = value.getAsJsonPrimitive();
        String text = p.getAsString();
        boolean string = p.isString();
        if (p.isBoolean() || text.equals("true") || text.equals("false")) {
            var cell = new BooleanCell(Boolean.parseBoolean(text)); root.put(sourceKey, cell);
            fields.put(sourceKey, () -> string ? new JsonPrimitive(Boolean.toString(cell.value)) : new JsonPrimitive(cell.value));
        } else if (text.matches("-?\\d+")) {
            var cell = new IntegerCell(Long.parseLong(text)); root.put(sourceKey, cell);
            fields.put(sourceKey, () -> string ? new JsonPrimitive(Long.toString(cell.value)) : new JsonPrimitive(cell.value));
        } else if (p.isNumber() || text.matches("-?\\d+\\.\\d+(?:[Ee][+-]?\\d+)?")) {
            var cell = new DecimalCell(Double.parseDouble(text)); root.put(sourceKey, cell);
            fields.put(sourceKey, () -> string ? new JsonPrimitive(Double.toString(cell.value)) : new JsonPrimitive(cell.value));
        } else {
            var cell = new TextCell(text); root.put(sourceKey, cell); fields.put(sourceKey, () -> new JsonPrimitive(cell.value));
        }
    }
    public JsonObject values() { JsonObject out = new JsonObject(); fields.forEach((key, read) -> out.add(key, read.get())); return out; }
}
