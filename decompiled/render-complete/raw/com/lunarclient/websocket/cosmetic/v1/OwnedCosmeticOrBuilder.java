/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.lunarclient.common.v1.GiftInfo;
import com.lunarclient.common.v1.GiftInfoOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.OwnedCosmetic;

public interface OwnedCosmeticOrBuilder
extends MessageOrBuilder {
    public int getCosmeticId();

    public boolean hasGrantedAt();

    public Timestamp getGrantedAt();

    public TimestampOrBuilder getGrantedAtOrBuilder();

    public boolean hasExpiresAt();

    public Timestamp getExpiresAt();

    public TimestampOrBuilder getExpiresAtOrBuilder();

    public int getExpirationReasonValue();

    public OwnedCosmetic.ExpirationReason getExpirationReason();

    public boolean hasGiftInfo();

    public GiftInfo getGiftInfo();

    public GiftInfoOrBuilder getGiftInfoOrBuilder();
}

