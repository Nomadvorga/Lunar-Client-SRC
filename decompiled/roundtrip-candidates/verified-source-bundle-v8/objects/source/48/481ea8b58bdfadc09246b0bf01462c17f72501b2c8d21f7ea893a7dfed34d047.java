/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfo;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfo;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.RayTraceResult;
import com.lunarclient.apollo.packetenrichment.v1.RayTraceResultOrBuilder;

public interface PlayerUseItemBucketMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPacketInfo();

    public PacketInfo getPacketInfo();

    public PacketInfoOrBuilder getPacketInfoOrBuilder();

    public boolean hasPlayerInfo();

    public PlayerInfo getPlayerInfo();

    public PlayerInfoOrBuilder getPlayerInfoOrBuilder();

    public boolean hasRayTraceResult();

    public RayTraceResult getRayTraceResult();

    public RayTraceResultOrBuilder getRayTraceResultOrBuilder();
}

