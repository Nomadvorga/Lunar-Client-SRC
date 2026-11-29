/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Struct;
import com.google.protobuf.StructOrBuilder;

public interface EquippedCosmeticOrBuilder
extends MessageOrBuilder {
    public int getCosmeticId();

    public boolean hasMetadata();

    public Struct getMetadata();

    public StructOrBuilder getMetadataOrBuilder();
}

