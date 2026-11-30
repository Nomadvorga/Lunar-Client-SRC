/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterType;

public interface OverrideCosmeticResourcesMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public int getCharacterTypeValue();

    public CharacterType getCharacterType();

    public String getModelPath();

    public ByteString getModelPathBytes();

    public String getAnimationPath();

    public ByteString getAnimationPathBytes();

    public String getTexturePath();

    public ByteString getTexturePathBytes();
}

