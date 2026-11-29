/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterType;
import java.util.List;

public interface CharacterAbilityMessageOrBuilder
extends MessageOrBuilder {
    public int getCharacterTypeValue();

    public CharacterType getCharacterType();

    public List<String> getAbilitiesAdventureList();

    public int getAbilitiesAdventureCount();

    public String getAbilitiesAdventure(int var1);

    public ByteString getAbilitiesAdventureBytes(int var1);
}

