/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.MinecraftSkinModel;

public interface MinecraftSkinOrBuilder
extends MessageOrBuilder {
    public String getTextureId();

    public ByteString getTextureIdBytes();

    public int getModelValue();

    public MinecraftSkinModel getModel();
}

