/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface ProfileOrBuilder
extends MessageOrBuilder {
    public boolean hasId();

    public Uuid getId();

    public UuidOrBuilder getIdOrBuilder();

    public String getTexture();

    public ByteString getTextureBytes();

    public String getSignature();

    public ByteString getSignatureBytes();
}

