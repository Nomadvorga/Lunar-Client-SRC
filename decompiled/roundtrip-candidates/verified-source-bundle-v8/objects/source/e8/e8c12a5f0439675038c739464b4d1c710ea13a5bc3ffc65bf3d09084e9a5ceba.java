/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.player;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;

public final class ApolloRegisterPlayerEvent
implements Event {
    private final ApolloPlayer player;

    @Generated
    public ApolloRegisterPlayerEvent(ApolloPlayer apolloPlayer) {
        super();
        this.player = apolloPlayer;
    }

    @Generated
    public ApolloPlayer getPlayer() {
        return this.player;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloRegisterPlayerEvent)) {
            return false;
        }
        ApolloRegisterPlayerEvent apolloRegisterPlayerEvent = (ApolloRegisterPlayerEvent)object;
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloRegisterPlayerEvent.getPlayer();
        return !(apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        ApolloPlayer apolloPlayer = this.getPlayer();
        n2 = n2 * 59 + (apolloPlayer == null ? 43 : apolloPlayer.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloRegisterPlayerEvent(player=" + this.getPlayer() + ")";
    }
}

