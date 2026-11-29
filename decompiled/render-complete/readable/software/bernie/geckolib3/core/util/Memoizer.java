/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer<T, U> {
    private final Map<T, U> cache = new ConcurrentHashMap<T, U>();

    private Memoizer() {
        super();
    }

    private Function<T, U> doMemoize(Function<T, U> function) {
        return object -> this.cache.computeIfAbsent(object, function::apply);
    }

    public static <T, U> Function<T, U> memoize(Function<T, U> function) {
        return new Memoizer<T, U>().doMemoize(function);
    }
}

