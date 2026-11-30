/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.beam.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;

public interface DisplayBeaconBeamMessageOrBuilder
extends MessageOrBuilder {
    public String getId();

    public ByteString getIdBytes();

    public boolean hasColor();

    public Color getColor();

    public ColorOrBuilder getColorOrBuilder();

    public boolean hasLocation();

    public BlockLocation getLocation();

    public BlockLocationOrBuilder getLocationOrBuilder();
}

