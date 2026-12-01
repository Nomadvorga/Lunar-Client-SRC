/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterType;

public interface OverrideCharacterMessageOrBuilder
extends MessageOrBuilder {
    public int getCharacterTypeValue();

    public CharacterType getCharacterType();

    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public boolean hasColor();

    public Color getColor();

    public ColorOrBuilder getColorOrBuilder();

    public boolean getEquipped();

    public String getSuitName();

    public ByteString getSuitNameBytes();
}

