/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.EquippedCosmetic;
import com.lunarclient.websocket.cosmetic.v1.EquippedCosmeticOrBuilder;
import java.util.List;
import java.util.Map;

public interface CustomizableCosmeticSettingsOrBuilder
extends MessageOrBuilder {
    @Deprecated
    public List<Integer> getActiveCosmeticIdsList();

    @Deprecated
    public int getActiveCosmeticIdsCount();

    @Deprecated
    public int getActiveCosmeticIds(int var1);

    public boolean getClothCloak();

    public boolean hasPlusColor();

    public Color getPlusColor();

    public ColorOrBuilder getPlusColorOrBuilder();

    public boolean getShowHatsOverHelmet();

    public boolean getShowHatsOverSkinLayer();

    public boolean getShowOverChestplate();

    public boolean getShowOverLeggings();

    public boolean getShowOverBoots();

    public int getHatHeightOffsetCount();

    public boolean containsHatHeightOffset(int var1);

    @Deprecated
    public Map<Integer, Float> getHatHeightOffset();

    public Map<Integer, Float> getHatHeightOffsetMap();

    public float getHatHeightOffsetOrDefault(int var1, float var2);

    public float getHatHeightOffsetOrThrow(int var1);

    public boolean getFlipShoulderPet();

    public List<EquippedCosmetic> getEquippedCosmeticsList();

    public EquippedCosmetic getEquippedCosmetics(int var1);

    public int getEquippedCosmeticsCount();

    public List<? extends EquippedCosmeticOrBuilder> getEquippedCosmeticsOrBuilderList();

    public EquippedCosmeticOrBuilder getEquippedCosmeticsOrBuilder(int var1);
}

