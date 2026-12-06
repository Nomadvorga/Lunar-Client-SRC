package dev.lunarmodules.modules.togglesneak;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/** C_02712.load: absent resets; a codec error retains the old value and reports it. */
final class OptionLoad {
    private final List<String> errors = new ArrayList<>();
    List<String> errors() { return List.copyOf(errors); }
    <T> T read(Map<?, ?> values, String key, T defaults, T current, Function<Object,T> parse) {
        Object input = values.get(key);
        if (input == null) return defaults;
        try { return parse.apply(input); }
        catch (IllegalArgumentException e) { errors.add(key + ": " + e.getMessage()); return current; }
    }
    static boolean bool(Object input) {
        if (input instanceof Boolean value) return value;
        throw new IllegalArgumentException("Boolean required");
    }
    static String string(Object input) {
        if (input instanceof String value) return value;
        throw new IllegalArgumentException("String required");
    }
    static int integer(Object input, int min, int max) {
        if (!(input instanceof Number number)) throw new IllegalArgumentException("Number required");
        int value = number.intValue();
        if (value < min || value > max) throw new IllegalArgumentException("outside " + min + ".." + max);
        return value;
    }
    static float decimal(Object input, float min, float max) {
        if (!(input instanceof Number number)) throw new IllegalArgumentException("Number required");
        float value = number.floatValue();
        if (Float.compare(value,min)<0 || Float.compare(value,max)>0) throw new IllegalArgumentException("outside " + min + ".." + max);
        return value;
    }
    static int color(Object input) {
        if (input instanceof Number number) return number.intValue();
        if (input instanceof String value) return Integer.decode(value); // C_04709.f_15645
        throw new IllegalArgumentException("Integer or Integer.decode string required");
    }
}
