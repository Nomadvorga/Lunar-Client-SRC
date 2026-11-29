/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.CosmeticOwnershipVisibility;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettings;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettingsOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.OwnedCosmetic;
import com.lunarclient.websocket.cosmetic.v1.OwnedCosmeticOrBuilder;
import java.util.List;

public interface LoginResponseOrBuilder
extends MessageOrBuilder {
    public boolean hasSettings();

    public CustomizableCosmeticSettings getSettings();

    public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder();

    @Deprecated
    public List<Integer> getOwnedCosmeticIdsList();

    @Deprecated
    public int getOwnedCosmeticIdsCount();

    @Deprecated
    public int getOwnedCosmeticIds(int var1);

    public List<Color> getAvailableLunarPlusColorsList();

    public Color getAvailableLunarPlusColors(int var1);

    public int getAvailableLunarPlusColorsCount();

    public List<? extends ColorOrBuilder> getAvailableLunarPlusColorsOrBuilderList();

    public ColorOrBuilder getAvailableLunarPlusColorsOrBuilder(int var1);

    public boolean hasLogoColor();

    public Color getLogoColor();

    public ColorOrBuilder getLogoColorOrBuilder();

    public boolean getLogoAlwaysShow();

    public List<Integer> getLunarPlusFreeCosmeticIdsList();

    public int getLunarPlusFreeCosmeticIdsCount();

    public int getLunarPlusFreeCosmeticIds(int var1);

    public List<OwnedCosmetic> getOwnedCosmeticsList();

    public OwnedCosmetic getOwnedCosmetics(int var1);

    public int getOwnedCosmeticsCount();

    public List<? extends OwnedCosmeticOrBuilder> getOwnedCosmeticsOrBuilderList();

    public OwnedCosmeticOrBuilder getOwnedCosmeticsOrBuilder(int var1);

    public boolean getHasAllCosmeticsFlag();

    public String getRankName();

    public ByteString getRankNameBytes();

    public boolean getArtistTools();

    public int getCosmeticOwnershipVisibilityValue();

    public CosmeticOwnershipVisibility getCosmeticOwnershipVisibility();

    public boolean getTesterTools();
}

