/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.PlayerLocation;
import com.lunarclient.apollo.common.v1.PlayerLocationOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface PlayerInfoOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public boolean hasLocation();

    public PlayerLocation getLocation();

    public PlayerLocationOrBuilder getLocationOrBuilder();

    public boolean getSneaking();

    public boolean getSprinting();

    public boolean getJumping();

    public float getForwardSpeed();

    public float getStrafeSpeed();
}

