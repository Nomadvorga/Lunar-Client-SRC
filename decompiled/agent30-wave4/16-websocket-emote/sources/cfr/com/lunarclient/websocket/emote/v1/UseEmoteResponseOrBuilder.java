/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.emote.v1.UseEmoteResponse;

public interface UseEmoteResponseOrBuilder
extends MessageOrBuilder {
    public int getStatusValue();

    public UseEmoteResponse.Status getStatus();

    public int getEmoteId();

    public int getEmoteMetadata();
}

