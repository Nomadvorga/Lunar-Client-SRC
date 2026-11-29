/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.packetenrichment.chat;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.module.packetenrichment.PlayerInfo;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;

public final class ApolloPlayerChatCloseEvent
implements Event {
    private final ApolloPlayer player;
    private final long instantiationTimeMs;
    private final PlayerInfo playerInfo;

    @Generated
    public ApolloPlayerChatCloseEvent(ApolloPlayer apolloPlayer, long l, PlayerInfo playerInfo) {
        super();
        this.player = apolloPlayer;
        this.instantiationTimeMs = l;
        this.playerInfo = playerInfo;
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
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloPlayerChatCloseEvent)) {
            return false;
        }
        ApolloPlayerChatCloseEvent apolloPlayerChatCloseEvent = (ApolloPlayerChatCloseEvent)object;
        if (this.getInstantiationTimeMs() != apolloPlayerChatCloseEvent.getInstantiationTimeMs()) {
            return false;
        }
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloPlayerChatCloseEvent.getPlayer();
        if (apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2)) {
            return false;
        }
        PlayerInfo playerInfo = this.getPlayerInfo();
        PlayerInfo playerInfo2 = apolloPlayerChatCloseEvent.getPlayerInfo();
        return !(playerInfo == null ? playerInfo2 != null : !playerInfo.equals(playerInfo2));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        long l = this.getInstantiationTimeMs();
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        ApolloPlayer apolloPlayer = this.getPlayer();
        n2 = n2 * 59 + (apolloPlayer == null ? 43 : apolloPlayer.hashCode());
        PlayerInfo playerInfo = this.getPlayerInfo();
        n2 = n2 * 59 + (playerInfo == null ? 43 : playerInfo.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloPlayerChatCloseEvent(player=" + this.getPlayer() + ", instantiationTimeMs=" + this.getInstantiationTimeMs() + ", playerInfo=" + this.getPlayerInfo() + ")";
    }
}

