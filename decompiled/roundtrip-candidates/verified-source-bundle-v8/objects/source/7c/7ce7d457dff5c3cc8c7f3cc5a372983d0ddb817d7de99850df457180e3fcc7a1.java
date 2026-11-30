/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;

public interface PlayerLocationOrBuilder
extends MessageOrBuilder {
    public boolean hasLocation();

    public Location getLocation();

    public LocationOrBuilder getLocationOrBuilder();

    public float getYaw();

    public float getPitch();
}

