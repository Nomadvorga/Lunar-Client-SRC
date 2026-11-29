/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface UseEmoteRequestOrBuilder
extends MessageOrBuilder {
    public int getEmoteId();

    public int getEmoteMetadata();

    public String getEmoteSoundtrackUrl();

    public ByteString getEmoteSoundtrackUrlBytes();

    public int getEmoteJamId();
}

