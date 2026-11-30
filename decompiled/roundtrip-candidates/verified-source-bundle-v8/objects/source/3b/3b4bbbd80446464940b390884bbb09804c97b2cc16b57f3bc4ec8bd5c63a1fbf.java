/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.packetenrichment.world;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.module.packetenrichment.PlayerInfo;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;

public final class ApolloPlayerUseItemEvent
implements Event {
    private final ApolloPlayer player;
    private final long instantiationTimeMs;
    private final PlayerInfo playerInfo;
    private final boolean mainHand;

    @Generated
    public ApolloPlayerUseItemEvent(ApolloPlayer apolloPlayer, long l, PlayerInfo playerInfo, boolean bl) {
        super();
        this.player = apolloPlayer;
        this.instantiationTimeMs = l;
        this.playerInfo = playerInfo;
        this.mainHand = bl;
    }

    @Generated
    public ApolloPlayer getPlayer() {
        return this.player;
    }

    @Generated
    public long getInstantiationTimeMs() {
        return this.instantiationTimeMs;
    }

    @Generated
    public PlayerInfo getPlayerInfo() {
        return this.playerInfo;
    }

    @Generated
    public boolean isMainHand() {
        return this.mainHand;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloPlayerUseItemEvent)) {
            return false;
        }
        ApolloPlayerUseItemEvent apolloPlayerUseItemEvent = (ApolloPlayerUseItemEvent)object;
        if (this.getInstantiationTimeMs() != apolloPlayerUseItemEvent.getInstantiationTimeMs()) {
            return false;
        }
        if (this.isMainHand() != apolloPlayerUseItemEvent.isMainHand()) {
            return false;
        }
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloPlayerUseItemEvent.getPlayer();
        if (apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2)) {
            return false;
        }
        PlayerInfo playerInfo = this.getPlayerInfo();
        PlayerInfo playerInfo2 = apolloPlayerUseItemEvent.getPlayerInfo();
        return !(playerInfo == null ? playerInfo2 != null : !playerInfo.equals(playerInfo2));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        long l = this.getInstantiationTimeMs();
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        n2 = n2 * 59 + (this.isMainHand() ? 79 : 97);
        ApolloPlayer apolloPlayer = this.getPlayer();
        n2 = n2 * 59 + (apolloPlayer == null ? 43 : apolloPlayer.hashCode());
        PlayerInfo playerInfo = this.getPlayerInfo();
        n2 = n2 * 59 + (playerInfo == null ? 43 : playerInfo.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloPlayerUseItemEvent(player=" + this.getPlayer() + ", instantiationTimeMs=" + this.getInstantiationTimeMs() + ", playerInfo=" + this.getPlayerInfo() + ", mainHand=" + this.isMainHand() + ")";
    }
}

