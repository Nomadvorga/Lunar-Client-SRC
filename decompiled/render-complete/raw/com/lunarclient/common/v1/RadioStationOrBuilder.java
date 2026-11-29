/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface RadioStationOrBuilder
extends MessageOrBuilder {
    public String getName();

    public ByteString getNameBytes();

    public String getDescription();

    public ByteString getDescriptionBytes();

    public String getStationId();

    public ByteString getStationIdBytes();

    public String getImageUrl();

    public ByteString getImageUrlBytes();
}

