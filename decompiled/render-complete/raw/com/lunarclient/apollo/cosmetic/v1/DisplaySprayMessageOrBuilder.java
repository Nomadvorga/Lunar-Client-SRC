/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.Direction;

public interface DisplaySprayMessageOrBuilder
extends MessageOrBuilder {
    public int getSprayId();

    public boolean hasLocation();

    public BlockLocation getLocation();

    public BlockLocationOrBuilder getLocationOrBuilder();

    public int getFacingValue();

    public Direction getFacing();

    public float getRotation();

    public boolean hasDuration();

    public Duration getDuration();

    public DurationOrBuilder getDurationOrBuilder();
}

