/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import lombok.Generated;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

final class EmptyOptions
implements Options {
    static final EmptyOptions EMPTY = new EmptyOptions();

    @Override
    @Nullable
    public <T, C extends Option<T, ?, ?>> T get(C c) {
        return c.getDefaultValue();
    }

    @Override
    @Nullable
    public <T, C extends Option<T, ?, ?>> T get(ApolloPlayer apolloPlayer, C c) {
        return c.getDefaultValue();
    }

    @Override
    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(C c) {
        return Optional.empty();
    }

    @Override
    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(ApolloPlayer apolloPlayer, C c) {
        return Optional.empty();
    }

    @Override
    public <T> void set(Option<?, ?, ?> option, @Nullable T t2) {
    }

    @Override
    public <T> void set(ApolloPlayer apolloPlayer, Option<?, ?, ?> option, @Nullable T t2) {
    }

    @Override
    public <T> void add(Option<?, ?, ?> option, @Nullable T t2) {
    }

    @Override
    public <T> void add(ApolloPlayer apolloPlayer, Option<?, ?, ?> option, T t2) {
    }

    @Override
    public <T> void remove(Option<?, ?, ?> option, @Nullable T t2) {
    }

    @Override
    public <T> void remove(ApolloPlayer apolloPlayer, Option<?, ?, ?> option, @Nullable T t2) {
    }

    @Override
    public <T> void replace(Option<?, ?, ?> option, BiFunction<Option<?, ?, ?>, T, T> biFunction) {
    }

    @Override
    public <T> void replace(ApolloPlayer apolloPlayer, Option<?, ?, ?> option, BiFunction<Option<?, ?, ?>, T, T> biFunction) {
    }

    @Override
    public <T, C extends Option<T, ?, ?>> void register(C c) {
    }

    @Override
    public Map<String, Option<?, ?, ?>> getRegistry() {
        return Collections.emptyMap();
    }

    @Override
    @NonNull
    public Iterator<Option<?, ?, ?>> iterator() {
        return Collections.emptyIterator();
    }

    @Generated
    EmptyOptions() {
        super();
    }

    static {
    }
}

