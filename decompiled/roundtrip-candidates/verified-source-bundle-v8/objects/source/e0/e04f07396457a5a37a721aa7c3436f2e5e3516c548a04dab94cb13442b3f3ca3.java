/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.packetenrichment.world;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.module.packetenrichment.PlayerInfo;
import com.lunarclient.apollo.module.packetenrichment.raytrace.RayTraceResult;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;

public final class ApolloPlayerUseItemBucketEvent
implements Event {
    private final ApolloPlayer player;
    private final long instantiationTimeMs;
    private final PlayerInfo playerInfo;
    private final RayTraceResult rayTraceResult;

    @Generated
    public ApolloPlayerUseItemBucketEvent(ApolloPlayer apolloPlayer, long l, PlayerInfo playerInfo, RayTraceResult rayTraceResult) {
        super();
        this.player = apolloPlayer;
        this.instantiationTimeMs = l;
        this.playerInfo = playerInfo;
        this.rayTraceResult = rayTraceResult;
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
    public RayTraceResult getRayTraceResult() {
        return this.rayTraceResult;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloPlayerUseItemBucketEvent)) {
            return false;
        }
        ApolloPlayerUseItemBucketEvent apolloPlayerUseItemBucketEvent = (ApolloPlayerUseItemBucketEvent)object;
        if (this.getInstantiationTimeMs() != apolloPlayerUseItemBucketEvent.getInstantiationTimeMs()) {
            return false;
        }
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloPlayerUseItemBucketEvent.getPlayer();
        if (apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2)) {
            return false;
        }
        PlayerInfo playerInfo = this.getPlayerInfo();
        PlayerInfo playerInfo2 = apolloPlayerUseItemBucketEvent.getPlayerInfo();
        if (playerInfo == null ? playerInfo2 != null : !playerInfo.equals(playerInfo2)) {
            return false;
        }
        RayTraceResult rayTraceResult = this.getRayTraceResult();
        RayTraceResult rayTraceResult2 = apolloPlayerUseItemBucketEvent.getRayTraceResult();
        return !(rayTraceResult == null ? rayTraceResult2 != null : !rayTraceResult.equals(rayTraceResult2));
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
        RayTraceResult rayTraceResult = this.getRayTraceResult();
        n2 = n2 * 59 + (rayTraceResult == null ? 43 : rayTraceResult.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloPlayerUseItemBucketEvent(player=" + this.getPlayer() + ", instantiationTimeMs=" + this.getInstantiationTimeMs() + ", playerInfo=" + this.getPlayerInfo() + ", rayTraceResult=" + this.getRayTraceResult() + ")";
    }
}

