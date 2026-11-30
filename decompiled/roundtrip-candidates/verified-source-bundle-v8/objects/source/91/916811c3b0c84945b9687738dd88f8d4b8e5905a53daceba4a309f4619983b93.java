/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.OptionsImpl;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public class StatusOptionsImpl
extends OptionsImpl {
    public StatusOptionsImpl(Collection<Option<?, ?, ?>> collection) {
        super(null, collection);
    }

    @Override
    public <T> void set(@NonNull ApolloPlayer apolloPlayer, @NonNull Option<?, ?, ?> option, @Nullable T t2) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (option == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        option = (Option)this.registry.get(option.getKey());
        Object t3 = this.get(option);
        Object t4 = t2 == null ? t3 : t2;
        Object object = Objects.equals(t2, t3) ? this.playerOptions.computeIfAbsent(apolloPlayer.getUniqueId(), uUID -> Collections.synchronizedMap(new HashMap())).remove(option.getKey()) : this.playerOptions.computeIfAbsent(apolloPlayer.getUniqueId(), uUID -> Collections.synchronizedMap(new HashMap())).put(option.getKey(), t2);
        if (!Objects.equals(object, t2)) {
            this.postEvent(option, apolloPlayer, t4);
        }
    }

    @Override
    protected boolean postEvent(Option<?, ?, ?> option, @Nullable ApolloPlayer apolloPlayer, @Nullable Object object) {
        return false;
    }

    @Override
    protected void postPacket(Option<?, ?, ?> option, @Nullable ApolloPlayer apolloPlayer, @Nullable Object object) {
    }
}

