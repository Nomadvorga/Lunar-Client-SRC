/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.emote.v1.EquippedEmote;
import com.lunarclient.websocket.emote.v1.EquippedEmoteOrBuilder;
import java.util.List;

public interface UpdateEquippedEmotesRequestOrBuilder
extends MessageOrBuilder {
    @Deprecated
    public List<Integer> getEquippedEmoteIdsList();

    @Deprecated
    public int getEquippedEmoteIdsCount();

    @Deprecated
    public int getEquippedEmoteIds(int var1);

    public List<EquippedEmote> getEquippedEmotesList();

    public EquippedEmote getEquippedEmotes(int var1);

    public int getEquippedEmotesCount();

    public List<? extends EquippedEmoteOrBuilder> getEquippedEmotesOrBuilderList();

    public EquippedEmoteOrBuilder getEquippedEmotesOrBuilder(int var1);
}

