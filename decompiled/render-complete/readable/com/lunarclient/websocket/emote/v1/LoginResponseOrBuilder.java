/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.emote.v1.EquippedEmote;
import com.lunarclient.websocket.emote.v1.EquippedEmoteOrBuilder;
import com.lunarclient.websocket.emote.v1.OwnedEmote;
import com.lunarclient.websocket.emote.v1.OwnedEmoteOrBuilder;
import java.util.List;

public interface LoginResponseOrBuilder
extends MessageOrBuilder {
    @Deprecated
    public List<Integer> getOwnedEmoteIdsList();

    @Deprecated
    public int getOwnedEmoteIdsCount();

    @Deprecated
    public int getOwnedEmoteIds(int var1);

    @Deprecated
    public List<Integer> getEquippedEmoteIdsList();

    @Deprecated
    public int getEquippedEmoteIdsCount();

    @Deprecated
    public int getEquippedEmoteIds(int var1);

    @Deprecated
    public int getLunarPlusFreeEmoteId();

    public List<OwnedEmote> getOwnedEmotesList();

    public OwnedEmote getOwnedEmotes(int var1);

    public int getOwnedEmotesCount();

    public List<? extends OwnedEmoteOrBuilder> getOwnedEmotesOrBuilderList();

    public OwnedEmoteOrBuilder getOwnedEmotesOrBuilder(int var1);

    public boolean getHasAllEmotesFlag();

    public List<EquippedEmote> getEquippedEmotesList();

    public EquippedEmote getEquippedEmotes(int var1);

    public int getEquippedEmotesCount();

    public List<? extends EquippedEmoteOrBuilder> getEquippedEmotesOrBuilderList();

    public EquippedEmoteOrBuilder getEquippedEmotesOrBuilder(int var1);

    public List<Integer> getLunarPlusFreeEmoteIdsList();

    public int getLunarPlusFreeEmoteIdsCount();

    public int getLunarPlusFreeEmoteIds(int var1);
}

