/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterAbilityMessage;
import com.lunarclient.apollo.evnt.v1.CharacterAbilityMessageOrBuilder;
import java.util.List;

public interface OverrideCharacterAbilityMessageOrBuilder
extends MessageOrBuilder {
    public List<CharacterAbilityMessage> getAbilitiesList();

    public CharacterAbilityMessage getAbilities(int var1);

    public int getAbilitiesCount();

    public List<? extends CharacterAbilityMessageOrBuilder> getAbilitiesOrBuilderList();

    public CharacterAbilityMessageOrBuilder getAbilitiesOrBuilder(int var1);
}

