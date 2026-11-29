/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.vignette.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface DisplayVignetteMessageOrBuilder
extends MessageOrBuilder {
    public String getResourceLocation();

    public ByteString getResourceLocationBytes();

    public float getOpacity();
}

