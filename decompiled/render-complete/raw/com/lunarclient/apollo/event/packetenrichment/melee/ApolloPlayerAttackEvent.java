/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.packetenrichment.melee;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.module.packetenrichment.PlayerInfo;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;

public final class ApolloPlayerAttackEvent
implements Event {
    private final ApolloPlayer player;
    private final long instantiationTimeMs;
    private final PlayerInfo targetInfo;
    private final PlayerInfo attackerInfo;
    private final double distance;

    @Generated
    public ApolloPlayerAttackEvent(ApolloPlayer apolloPlayer, long l, PlayerInfo playerInfo, PlayerInfo playerInfo2, double d) {
        super();
        this.player = apolloPlayer;
        this.instantiationTimeMs = l;
        this.targetInfo = playerInfo;
        this.attackerInfo = playerInfo2;
        this.distance = d;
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
    public PlayerInfo getTargetInfo() {
        return this.targetInfo;
    }

    @Generated
    public PlayerInfo getAttackerInfo() {
        return this.attackerInfo;
    }

    @Generated
    public double getDistance() {
        return this.distance;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloPlayerAttackEvent)) {
            return false;
        }
        ApolloPlayerAttackEvent apolloPlayerAttackEvent = (ApolloPlayerAttackEvent)object;
        if (this.getInstantiationTimeMs() != apolloPlayerAttackEvent.getInstantiationTimeMs()) {
            return false;
        }
        if (Double.compare(this.getDistance(), apolloPlayerAttackEvent.getDistance()) != 0) {
            return false;
        }
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloPlayerAttackEvent.getPlayer();
        if (apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2)) {
            return false;
        }
        PlayerInfo playerInfo = this.getTargetInfo();
        PlayerInfo playerInfo2 = apolloPlayerAttackEvent.getTargetInfo();
        if (playerInfo == null ? playerInfo2 != null : !playerInfo.equals(playerInfo2)) {
            return false;
        }
        PlayerInfo playerInfo3 = this.getAttackerInfo();
        PlayerInfo playerInfo4 = apolloPlayerAttackEvent.getAttackerInfo();
        return !(playerInfo3 == null ? playerInfo4 != null : !playerInfo3.equals(playerInfo4));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        long l = this.getInstantiationTimeMs();
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        long l2 = Double.doubleToLongBits(this.getDistance());
        n2 = n2 * 59 + (int)(l2 >>> 32 ^ l2);
        ApolloPlayer apolloPlayer = this.getPlayer();
        n2 = n2 * 59 + (apolloPlayer == null ? 43 : apolloPlayer.hashCode());
        PlayerInfo playerInfo = this.getTargetInfo();
        n2 = n2 * 59 + (playerInfo == null ? 43 : playerInfo.hashCode());
        PlayerInfo playerInfo2 = this.getAttackerInfo();
        n2 = n2 * 59 + (playerInfo2 == null ? 43 : playerInfo2.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloPlayerAttackEvent(player=" + this.getPlayer() + ", instantiationTimeMs=" + this.getInstantiationTimeMs() + ", targetInfo=" + this.getTargetInfo() + ", attackerInfo=" + this.getAttackerInfo() + ", distance=" + this.getDistance() + ")";
    }
}

