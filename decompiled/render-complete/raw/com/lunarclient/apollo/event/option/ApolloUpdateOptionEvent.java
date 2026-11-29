/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.option;

import com.lunarclient.apollo.event.EventCancellable;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class ApolloUpdateOptionEvent
implements EventCancellable {
    private final Options container;
    @Nullable
    private final ApolloPlayer player;
    private final Option<?, ?, ?> option;
    @Nullable
    private final Object value;
    private boolean cancelled;

    @Generated
    public Options getContainer() {
        return this.container;
    }

    @Nullable
    @Generated
    public ApolloPlayer getPlayer() {
        return this.player;
    }

    @Generated
    public Option<?, ?, ?> getOption() {
        return this.option;
    }

    @Nullable
    @Generated
    public Object getValue() {
        return this.value;
    }

    @Override
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Generated
    public ApolloUpdateOptionEvent(Options options, @Nullable ApolloPlayer apolloPlayer, Option<?, ?, ?> option, @Nullable Object object) {
        super();
        this.container = options;
        this.player = apolloPlayer;
        this.option = option;
        this.value = object;
    }

    @Override
    @Generated
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }
}

