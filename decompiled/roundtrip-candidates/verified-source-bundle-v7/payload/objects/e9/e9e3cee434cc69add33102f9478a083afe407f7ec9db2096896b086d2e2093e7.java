/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.network;

import com.google.protobuf.Any;
import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.event.ApolloReceivePacketEvent;
import com.lunarclient.apollo.event.ApolloSendPacketEvent;
import com.lunarclient.apollo.event.EventBus;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.UUID;
import lombok.Generated;

public final class ApolloNetworkManager {
    public void sendPacket(ApolloPlayer apolloPlayer, Any any) {
        EventBus.EventResult<ApolloSendPacketEvent> eventResult = EventBus.getBus().post(new ApolloSendPacketEvent(apolloPlayer, any));
        if (!eventResult.getEvent().isCancelled()) {
            ((AbstractApolloPlayer)apolloPlayer).sendPacket(any.toByteArray());
        }
        for (Throwable throwable : eventResult.getThrowing()) {
            throwable.printStackTrace();
        }
    }

    public void receivePacket(ApolloPlayer apolloPlayer, Any any) {
        EventBus.EventResult<ApolloReceivePacketEvent> eventResult = EventBus.getBus().post(new ApolloReceivePacketEvent(apolloPlayer, any));
        for (Throwable throwable : eventResult.getThrowing()) {
            throwable.printStackTrace();
        }
    }

    public void receivePacket(UUID uUID, byte[] byArray) {
        Apollo.getPlayerManager().getPlayer(uUID).ifPresent(apolloPlayer -> {
            try {
                ApolloManager.getNetworkManager().receivePacket((ApolloPlayer)apolloPlayer, Any.parseFrom(byArray));
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        });
    }

    @Generated
    public ApolloNetworkManager() {
        super();
    }
}

