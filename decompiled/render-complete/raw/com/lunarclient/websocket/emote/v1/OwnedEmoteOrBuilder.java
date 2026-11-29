/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.lunarclient.common.v1.GiftInfo;
import com.lunarclient.common.v1.GiftInfoOrBuilder;
import com.lunarclient.websocket.emote.v1.RecommendedJam;
import com.lunarclient.websocket.emote.v1.RecommendedJamOrBuilder;
import java.util.List;

public interface OwnedEmoteOrBuilder
extends MessageOrBuilder {
    public int getEmoteId();

    public boolean hasGrantedAt();

    public Timestamp getGrantedAt();

    public TimestampOrBuilder getGrantedAtOrBuilder();

    public boolean hasExpiresAt();

    public Timestamp getExpiresAt();

    public TimestampOrBuilder getExpiresAtOrBuilder();

    public List<RecommendedJam> getRecommendedJamsList();

    public RecommendedJam getRecommendedJams(int var1);

    public int getRecommendedJamsCount();

    public List<? extends RecommendedJamOrBuilder> getRecommendedJamsOrBuilderList();

    public RecommendedJamOrBuilder getRecommendedJamsOrBuilder(int var1);

    public boolean hasGiftInfo();

    public GiftInfo getGiftInfo();

    public GiftInfoOrBuilder getGiftInfoOrBuilder();
}

