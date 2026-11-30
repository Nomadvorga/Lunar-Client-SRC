/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface RequestPlayerPingMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasId();

    public Uuid getId();

    public UuidOrBuilder getIdOrBuilder();

    public String getType();

    public ByteString getTypeBytes();

    public boolean hasSourceLocation();

    public Location getSourceLocation();

    public LocationOrBuilder getSourceLocationOrBuilder();

    public boolean hasTargetLocation();

    public Location getTargetLocation();

    public LocationOrBuilder getTargetLocationOrBuilder();
}

