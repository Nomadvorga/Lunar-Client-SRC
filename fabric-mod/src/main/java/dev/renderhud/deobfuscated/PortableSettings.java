package dev.renderhud.deobfuscated;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/** Adapts declared setting fields only; no gameplay policy is implemented here. */
public final class PortableSettings {
    private PortableSettings() {}

    public record Option(String path, Class<?> type, Object value, List<String> choices) {}

    public static JsonObject save(Object settings) {
        return save(settings, new IdentityHashMap<>(), 0);
    }

    private static JsonObject save(Object bean, IdentityHashMap<Object, Boolean> seen, int depth) {
        JsonObject result = new JsonObject();
        if (bean == null || depth > 8 || seen.put(bean, Boolean.TRUE) != null) return result;
        try {
            if (bean instanceof Map<?, ?> map) {
                map.forEach((key, value) -> {
                    if (value != null && value.getClass().getPackageName().startsWith("dev.lunarmodules"))
                        result.add(String.valueOf(key), save(value, seen, depth + 1));
                });
            } else for (Field field : bean.getClass().getFields()) {
                if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) continue;
                Object value = get(field, bean);
                if (value == null) continue;
                if (value instanceof Boolean bool) result.addProperty(field.getName(), bool);
                else if (value instanceof Number number && Double.isFinite(number.doubleValue())) result.addProperty(field.getName(), number);
                else if (value instanceof String text) result.addProperty(field.getName(), text);
                else if (value instanceof Enum<?> choice) result.addProperty(field.getName(), choice.name());
                else if (value instanceof Map<?, ?> || value.getClass().getPackageName().startsWith("dev.lunarmodules")) {
                    JsonObject child = save(value, seen, depth + 1);
                    if (!child.isEmpty()) result.add(field.getName(), child);
                }
            }
        } finally { seen.remove(bean); }
        return result;
    }

    /** Preserve constructed final objects, observers and runtime identities. */
    public static void load(Object bean, JsonObject values) {
        if (bean instanceof Map<?, ?> map) {
            map.forEach((key, child) -> {
                JsonElement value = values.get(String.valueOf(key));
                if (child != null && value != null && value.isJsonObject()) load(child, value.getAsJsonObject());
            });
            return;
        }
        for (Field field : bean.getClass().getFields()) {
            if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) continue;
            JsonElement value = values.get(field.getName());
            if (value == null || value.isJsonNull()) continue;
            Object child = get(field, bean);
            if (value.isJsonObject() && child != null) load(child, value.getAsJsonObject());
            else if (!Modifier.isFinal(field.getModifiers()) && value.isJsonPrimitive())
                set(field, bean, decode(field.getType(), value.getAsJsonPrimitive()));
        }
    }

    public static List<Option> options(Object settings) {
        List<Option> result = new ArrayList<>();
        collect(settings, "", result, new IdentityHashMap<>(), 0);
        return List.copyOf(result);
    }

    private static void collect(Object bean, String prefix, List<Option> result,
                                IdentityHashMap<Object, Boolean> seen, int depth) {
        if (bean == null || depth > 8 || seen.put(bean, Boolean.TRUE) != null) return;
        try {
            if (bean instanceof Map<?, ?> map) {
                map.forEach((key, value) -> collect(value, prefix + segment(String.valueOf(key)) + ".", result, seen, depth + 1));
                return;
            }
            for (Field field : bean.getClass().getFields()) {
                if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) continue;
                Object value = get(field, bean);
                String path = prefix + field.getName();
                if (!Modifier.isFinal(field.getModifiers()) && scalar(field.getType())) {
                    List<String> choices = field.getType().isEnum()
                            ? java.util.Arrays.stream(field.getType().getEnumConstants()).map(v -> ((Enum<?>) v).name()).toList()
                            : List.of();
                    result.add(new Option(path, field.getType(), value, choices));
                } else if (value instanceof Map<?, ?> || value != null && value.getClass().getPackageName().startsWith("dev.lunarmodules"))
                    collect(value, path + ".", result, seen, depth + 1);
            }
        } finally { seen.remove(bean); }
    }

    public static void change(Object settings, String path, String encoded) {
        String[] parts = path.split("\\.");
        Object owner = settings;
        for (int i = 0; i < parts.length - 1; i++) {
            if (owner instanceof Map<?, ?> map) {
                String key = parts[i];
                owner = map.entrySet().stream().filter(e -> segment(String.valueOf(e.getKey())).equals(key))
                        .map(Map.Entry::getValue).findFirst().orElseThrow(() -> new IllegalArgumentException("Unknown option " + path));
            } else owner = get(field(owner, parts[i]), owner);
            if (owner == null) throw new IllegalArgumentException("Unavailable option " + path);
        }
        Field field = field(owner, parts[parts.length - 1]);
        if (Modifier.isFinal(field.getModifiers()) || !scalar(field.getType())) throw new IllegalArgumentException("Read-only option " + path);
        set(field, owner, decode(field.getType(), new JsonPrimitive(encoded)));
    }

    private static boolean scalar(Class<?> type) {
        return type == boolean.class || type == Boolean.class || type == int.class || type == Integer.class
                || type == long.class || type == Long.class || type == float.class || type == Float.class
                || type == double.class || type == Double.class || type == String.class || type.isEnum();
    }
    private static String segment(String key) { return key.replace("%", "%25").replace(".", "%2E"); }

    private static Object decode(Class<?> type, JsonPrimitive value) {
        String text = value.getAsString();
        if (type == boolean.class || type == Boolean.class) {
            if (!text.equals("true") && !text.equals("false")) throw new IllegalArgumentException("Boolean required");
            return Boolean.parseBoolean(text);
        }
        if (type == String.class) return text;
        if (type.isEnum()) {
            for (Object constant : type.getEnumConstants()) if (((Enum<?>) constant).name().equals(text)) return constant;
            throw new IllegalArgumentException("Unknown choice " + text);
        }
        if (type == int.class || type == Integer.class) return Integer.parseInt(text);
        if (type == long.class || type == Long.class) return Long.parseLong(text);
        if (type == float.class || type == Float.class) {
            float number = Float.parseFloat(text);
            if (!Float.isFinite(number)) throw new IllegalArgumentException("Finite value required");
            return number;
        }
        if (type == double.class || type == Double.class) {
            double number = Double.parseDouble(text);
            if (!Double.isFinite(number)) throw new IllegalArgumentException("Finite value required");
            return number;
        }
        throw new IllegalArgumentException("Unsupported field type " + type.getName());
    }

    private static Field field(Object bean, String name) {
        try { return bean.getClass().getField(name); }
        catch (ReflectiveOperationException failure) { throw new IllegalArgumentException("Unknown option " + name, failure); }
    }
    private static Object get(Field field, Object bean) {
        try { return field.get(bean); }
        catch (ReflectiveOperationException failure) { throw new IllegalStateException("Cannot read " + field, failure); }
    }
    private static void set(Field field, Object bean, Object value) {
        try { field.set(bean, value); }
        catch (ReflectiveOperationException failure) { throw new IllegalStateException("Cannot write " + field, failure); }
    }
}
