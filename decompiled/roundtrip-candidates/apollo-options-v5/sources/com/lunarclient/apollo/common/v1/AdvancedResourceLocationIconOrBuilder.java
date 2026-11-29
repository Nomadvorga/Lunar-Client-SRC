/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface AdvancedResourceLocationIconOrBuilder
extends MessageOrBuilder {
    public String getResourceLocation();

    public ByteString getResourceLocationBytes();

    public float getWidth();

    public float getHeight();

    public float getMinU();

    public float getMaxU();

    public float getMinV();

    public float getMaxV();
}

