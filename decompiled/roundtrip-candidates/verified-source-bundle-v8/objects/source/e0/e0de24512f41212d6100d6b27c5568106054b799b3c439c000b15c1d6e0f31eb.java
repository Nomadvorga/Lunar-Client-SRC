/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterType;
import java.util.List;

public interface OverrideCharacterSuitResourcesMessageOrBuilder
extends MessageOrBuilder {
    public int getCharacterTypeValue();

    public CharacterType getCharacterType();

    public List<String> getSuitNamesList();

    public int getSuitNamesCount();

    public String getSuitNames(int var1);

    public ByteString getSuitNamesBytes(int var1);
}

