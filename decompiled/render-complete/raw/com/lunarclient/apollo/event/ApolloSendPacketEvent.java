/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event;

import com.google.protobuf.Any;
import com.lunarclient.apollo.event.EventCancellable;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;

public final class ApolloSendPacketEvent
implements EventCancellable {
    final ApolloPlayer player;
    final Any packet;
    boolean cancelled;

    @Generated
    public ApolloPlayer getPlayer() {
        return this.player;
    }

    @Generated
    public Any getPacket() {
        return this.packet;
    }

    @Override
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Generated
    public ApolloSendPacketEvent(ApolloPlayer apolloPlayer, Any any) {
        super();
        this.player = apolloPlayer;
        this.packet = any;
    }

    @Override
    @Generated
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }
}

