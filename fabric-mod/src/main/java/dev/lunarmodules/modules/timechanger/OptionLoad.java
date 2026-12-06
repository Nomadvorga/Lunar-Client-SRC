package dev.lunarmodules.modules.timechanger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/** The source's codec failure reports an error and retains that option's prior raw value. */
final class OptionLoad {
    private final List<String> errors = new ArrayList<>();
    List<String> errors() { return List.copyOf(errors); }
    <T> T read(Map<?,?> map, String key, T defaults, T current, Function<Object,T> parse) {
        Object input = map.get(key);
        if (input == null) return defaults;
        try { return parse.apply(input); }
        catch (IllegalArgumentException e) { errors.add(key + ": " + e.getMessage()); return current; }
    }
    static boolean bool(Object input) {
        if (input instanceof Boolean value) return value;
        throw new IllegalArgumentException("Boolean required");
    }
    static int integer(Object input, int min, int max) {
        if (!(input instanceof Number number)) throw new IllegalArgumentException("Number required");
        int value = number.intValue();
        if (value < min || value > max) throw new IllegalArgumentException("outside " + min + ".." + max);
        return value;
    }
}
