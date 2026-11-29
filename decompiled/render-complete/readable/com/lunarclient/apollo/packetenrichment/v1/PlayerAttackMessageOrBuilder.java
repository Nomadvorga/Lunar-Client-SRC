/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfo;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfo;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfoOrBuilder;

public interface PlayerAttackMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPacketInfo();

    public PacketInfo getPacketInfo();

    public PacketInfoOrBuilder getPacketInfoOrBuilder();

    public boolean hasTargetInfo();

    public PlayerInfo getTargetInfo();

    public PlayerInfoOrBuilder getTargetInfoOrBuilder();

    public boolean hasAttackerInfo();

    public PlayerInfo getAttackerInfo();

    public PlayerInfoOrBuilder getAttackerInfoOrBuilder();

    public double getDistance();
}

