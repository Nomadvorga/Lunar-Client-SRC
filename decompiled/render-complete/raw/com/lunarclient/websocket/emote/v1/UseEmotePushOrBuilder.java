/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;

public interface UseEmotePushOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public int getEmoteId();

    public int getEmoteMetadata();

    public String getEmoteSoundtrackUrl();

    public ByteString getEmoteSoundtrackUrlBytes();

    public int getEmoteJamId();
}

