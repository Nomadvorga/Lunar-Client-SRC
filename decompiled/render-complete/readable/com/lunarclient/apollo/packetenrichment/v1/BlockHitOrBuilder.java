/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.Direction;

public interface BlockHitOrBuilder
extends MessageOrBuilder {
    public boolean hasHitLocation();

    public Location getHitLocation();

    public LocationOrBuilder getHitLocationOrBuilder();

    public boolean hasBlockLocation();

    public BlockLocation getBlockLocation();

    public BlockLocationOrBuilder getBlockLocationOrBuilder();

    public int getDirectionValue();

    public Direction getDirection();
}

