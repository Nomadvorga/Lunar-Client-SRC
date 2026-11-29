/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.EmptyOptions;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import org.jetbrains.annotations.Nullable;

public interface Options
extends Iterable<Option<?, ?, ?>> {
    public static Options empty() {
        return EmptyOptions.EMPTY;
    }

    @Nullable
    public <T, C extends Option<T, ?, ?>> T get(C var1);

    @Nullable
    public <T, C extends Option<T, ?, ?>> T get(ApolloPlayer var1, C var2);

    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(C var1);

    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(ApolloPlayer var1, C var2);

    public <T> void set(Option<?, ?, ?> var1, @Nullable T var2);

    public <T> void set(ApolloPlayer var1, Option<?, ?, ?> var2, @Nullable T var3);

    public <T> void add(Option<?, ?, ?> var1, T var2);

    public <T> void add(ApolloPlayer var1, Option<?, ?, ?> var2, T var3);

    public <T> void remove(Option<?, ?, ?> var1, @Nullable T var2);

    public <T> void remove(ApolloPlayer var1, Option<?, ?, ?> var2, @Nullable T var3);

    public <T> void replace(Option<?, ?, ?> var1, BiFunction<Option<?, ?, ?>, T, T> var2);

    public <T> void replace(ApolloPlayer var1, Option<?, ?, ?> var2, BiFunction<Option<?, ?, ?>, T, T> var3);

    public <T, C extends Option<T, ?, ?>> void register(C var1);

    public Map<String, Option<?, ?, ?>> getRegistry();
}

