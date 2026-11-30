/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.lunarclient.apollo.option;

import com.google.protobuf.Value;
import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.event.EventBus;
import com.lunarclient.apollo.event.option.ApolloUpdateOptionEvent;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.network.NetworkOptions;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiFunction;
import lombok.Generated;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public class OptionsImpl
implements Options {
    protected final Map<String, Option<?, ?, ?>> registry = new HashMap();
    protected final Map<String, Object> options = Collections.synchronizedMap(new HashMap());
    protected final Map<UUID, Map<String, Object>> playerOptions = Collections.synchronizedMap(new HashMap());
    private final ApolloModule module;

    public OptionsImpl(@Nullable ApolloModule apolloModule, Collection<Option<?, ?, ?>> collection) {
        super();
        this.module = apolloModule;
        for (Option<?, ?, ?> option : collection) {
            this.registry.put(option.getKey(), option);
        }
    }

    @Override
    public <T, C extends Option<T, ?, ?>> T get(@NonNull C object) {
        if (object == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        Object object2 = this.options.get(((Option)(object = (C)this.registry.get(((Option)object).getKey()))).getKey());
        return (T)(object2 == null ? ((Option)object).getDefaultValue() : object2);
    }

    @Override
    @Nullable
    public <T, C extends Option<T, ?, ?>> T get(@NonNull ApolloPlayer apolloPlayer, @NonNull C object) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        object = (C)this.registry.get(((Option)object).getKey());
        Object v = this.playerOptions.getOrDefault(apolloPlayer.getUniqueId(), Collections.emptyMap()).get(((Option)object).getKey());
        return (T)(v == null ? this.get(object) : v);
    }

    @Override
    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(@NonNull C object) {
        if (object == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        Object object2 = this.options.get(((Option)(object = (C)this.registry.get(((Option)object).getKey()))).getKey());
        return object2 == null ? Optional.empty() : Optional.of((T)object2);
    }

    @Override
    public <T, C extends Option<T, ?, ?>> Optional<T> getDirect(@NonNull ApolloPlayer apolloPlayer, @NonNull C object) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (object == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        object = (C)this.registry.get(((Option)object).getKey());
        Object v = this.playerOptions.getOrDefault(apolloPlayer.getUniqueId(), Collections.emptyMap()).get(((Option)object).getKey());
        return v == null ? this.getDirect(object) : Optional.of((T)v);
    }

    @Override
    public <T> void set(@NonNull Option<?, ?, ?> option, @Nullable T t2) {
        Object object;
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        option = this.registry.get(option.getKey());
        Object object2 = object = t2 == null ? option.getDefaultValue() : t2;
        if (this.postEvent(option, null, object)) {
            return;
        }
        Object object3 = Objects.equals(object, option.getDefaultValue()) ? this.options.remove(option.getKey()) : this.options.put(option.getKey(), t2);
        if (!Objects.equals(object3, t2)) {
            this.postPacket(option, null, object);
        }
    }

    @Override
    public <T> void set(@NonNull ApolloPlayer apolloPlayer, @NonNull Option<?, ?, ?> option, @Nullable T t2) {
        T t3;
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        option = this.registry.get(option.getKey());
        T t4 = (T)this.get(option);
        T t5 = t3 = t2 == null ? t4 : t2;
        if (this.postEvent(option, apolloPlayer, t3)) {
            return;
        }
        Object object = Objects.equals(t2, t4) ? this.playerOptions.computeIfAbsent(apolloPlayer.getUniqueId(), uUID -> Collections.synchronizedMap(new HashMap())).remove(option.getKey()) : this.playerOptions.computeIfAbsent(apolloPlayer.getUniqueId(), uUID -> Collections.synchronizedMap(new HashMap())).put(option.getKey(), t2);
        if (!Objects.equals(object, t2)) {
            this.postPacket(option, apolloPlayer, t3);
        }
    }

    @Override
    public <T> void add(@NonNull Option<?, ?, ?> option, @NonNull T t2) {
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        if (t2 == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        if (this.postEvent(option = this.registry.get(option.getKey()), null, t2)) {
            return;
        }
        Object object = this.options.put(option.getKey(), t2);
        if (!Objects.equals(object, t2)) {
            this.postPacket(option, null, t2);
        }
    }

    @Override
    public <T> void add(@NonNull ApolloPlayer apolloPlayer, @NonNull Option<?, ?, ?> option, @NonNull T t2) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        if (t2 == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        if (this.postEvent(option = this.registry.get(option.getKey()), apolloPlayer, t2)) {
            return;
        }
        T t3 = (T)this.playerOptions.computeIfAbsent(apolloPlayer.getUniqueId(), uUID -> Collections.synchronizedMap(new HashMap())).put(option.getKey(), t2);
        if (!Objects.equals(t3, t2)) {
            this.postPacket(option, apolloPlayer, t2);
        }
    }

    @Override
    public <T> void remove(@NonNull Option<?, ?, ?> option, @Nullable T t2) {
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        if (this.postEvent(option = this.registry.get(option.getKey()), null, option.getDefaultValue())) {
            return;
        }
        if (this.options.remove(option.getKey(), t2)) {
            this.postPacket(option, null, option.getDefaultValue());
        }
    }

    @Override
    public <T> void remove(@NonNull ApolloPlayer apolloPlayer, @NonNull Option<?, ?, ?> option, @Nullable T t2) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        if (this.postEvent(option = this.registry.get(option.getKey()), apolloPlayer, this.get(option))) {
            return;
        }
        if (this.playerOptions.computeIfAbsent(apolloPlayer.getUniqueId(), uUID -> Collections.synchronizedMap(new HashMap())).remove(option.getKey(), t2)) {
            this.postPacket(option, apolloPlayer, option.getDefaultValue());
        }
    }

    @Override
    public <T> void replace(@NonNull Option<?, ?, ?> option, @NonNull BiFunction<Option<?, ?, ?>, T, T> biFunction) {
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        if (biFunction == null) {
            throw new NullPointerException("remappingFunction is marked non-null but is null");
        }
        Option<?, ?, ?> option2 = this.registry.get(option.getKey());
        this.options.replaceAll((string, object) -> {
            Object object2 = biFunction.apply(option2, (T)object);
            if (object2 == null) {
                object2 = option2.getDefaultValue();
            }
            if (this.postEvent(option2, null, object2)) {
                return null;
            }
            if (!Objects.equals(object, object2)) {
                this.postPacket(option2, null, object2);
            }
            return object2;
        });
    }

    @Override
    public <T> void replace(@NonNull ApolloPlayer apolloPlayer, @NonNull Option<?, ?, ?> option, @NonNull BiFunction<Option<?, ?, ?>, T, T> biFunction) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        if (biFunction == null) {
            throw new NullPointerException("remappingFunction is marked non-null but is null");
        }
        Option<?, ?, ?> option2 = this.registry.get(option.getKey());
        this.playerOptions.computeIfAbsent(apolloPlayer.getUniqueId(), uUID -> Collections.synchronizedMap(new HashMap())).replaceAll((string, object) -> {
            Object object2 = biFunction.apply(option2, (T)object);
            if (object2 == null) {
                object2 = option2.getDefaultValue();
            }
            if (this.postEvent(option2, apolloPlayer, object2)) {
                return null;
            }
            if (!Objects.equals(object, object2)) {
                this.postPacket(option2, apolloPlayer, object2);
            }
            return object2;
        });
    }

    @Override
    public <T, C extends Option<T, ?, ?>> void register(C c) {
        this.registry.put(c.getKey(), c);
    }

    @Override
    @NonNull
    public Iterator<Option<?, ?, ?>> iterator() {
        return this.registry.values().iterator();
    }

    protected boolean postEvent(Option<?, ?, ?> option, @Nullable ApolloPlayer apolloPlayer, @Nullable Object object) {
        EventBus.EventResult<ApolloUpdateOptionEvent> eventResult = EventBus.getBus().post(new ApolloUpdateOptionEvent(this, apolloPlayer, option, object));
        for (Throwable throwable : eventResult.getThrowing()) {
            throwable.printStackTrace();
        }
        return eventResult.getEvent().isCancelled();
    }

    protected void postPacket(Option<?, ?, ?> option, @Nullable ApolloPlayer apolloPlayer, @Nullable Object object) {
        if (!option.isNotify()) {
            return;
        }
        Collection<ApolloPlayer> collection = apolloPlayer == null ? Apollo.getPlayerManager().getPlayers() : Collections.singleton(apolloPlayer);
        Value value = NetworkOptions.wrapValue(Value.newBuilder(), option.getTypeToken().getType(), object);
        NetworkOptions.sendOption(this.module, option, value, collection);
    }

    @Override
    @Generated
    public Map<String, Option<?, ?, ?>> getRegistry() {
        return this.registry;
    }

    @Generated
    public Map<UUID, Map<String, Object>> getPlayerOptions() {
        return this.playerOptions;
    }
}
