/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmetic;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmeticOrBuilder;
import java.util.List;

public interface OutfitOrBuilder
extends MessageOrBuilder {
    public boolean hasId();

    public Uuid getId();

    public UuidOrBuilder getIdOrBuilder();

    public String getName();

    public ByteString getNameBytes();

    public List<EquippedCosmetic> getCosmeticsList();

    public EquippedCosmetic getCosmetics(int var1);

    public int getCosmeticsCount();

    public List<? extends EquippedCosmeticOrBuilder> getCosmeticsOrBuilderList();

    public EquippedCosmeticOrBuilder getCosmeticsOrBuilder(int var1);

    public boolean getFavorite();

    public boolean hasCreatedAt();

    public Timestamp getCreatedAt();

    public TimestampOrBuilder getCreatedAtOrBuilder();

    public boolean hasUpdatedAt();

    public Timestamp getUpdatedAt();

    public TimestampOrBuilder getUpdatedAtOrBuilder();

    public boolean hasSkinHash();

    public String getSkinHash();

    public ByteString getSkinHashBytes();

    public boolean hasBadgeId();

    public int getBadgeId();
}

