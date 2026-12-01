/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.chat.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface DisplayLiveChatMessageMessageOrBuilder
extends MessageOrBuilder {
    public int getMessageId();

    public String getAdventureJsonLines();

    public ByteString getAdventureJsonLinesBytes();
}

