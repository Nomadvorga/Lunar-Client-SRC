/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmetic;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmeticOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.PlayerCosmeticsPushV2;
import java.util.List;

public interface PlayerCosmeticsPushV2OrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public boolean hasLogoColor();

    public Color getLogoColor();

    public ColorOrBuilder getLogoColorOrBuilder();

    public boolean getLogoAlwaysShow();

    public boolean hasPlusColor();

    public Color getPlusColor();

    public ColorOrBuilder getPlusColorOrBuilder();

    public List<PlayerCosmeticsPushV2.ConditionalCosmetics> getConditionalCosmeticsList();

    public PlayerCosmeticsPushV2.ConditionalCosmetics getConditionalCosmetics(int var1);

    public int getConditionalCosmeticsCount();

    public List<? extends PlayerCosmeticsPushV2.ConditionalCosmeticsOrBuilder> getConditionalCosmeticsOrBuilderList();

    public PlayerCosmeticsPushV2.ConditionalCosmeticsOrBuilder getConditionalCosmeticsOrBuilder(int var1);

    public List<EquippedCosmetic> getDefaultCosmeticsList();

    public EquippedCosmetic getDefaultCosmetics(int var1);

    public int getDefaultCosmeticsCount();

    public List<? extends EquippedCosmeticOrBuilder> getDefaultCosmeticsOrBuilderList();

    public EquippedCosmeticOrBuilder getDefaultCosmeticsOrBuilder(int var1);

    public int getBadgeId();

    public boolean hasOutfitUuid();

    public Uuid getOutfitUuid();

    public UuidOrBuilder getOutfitUuidOrBuilder();
}

