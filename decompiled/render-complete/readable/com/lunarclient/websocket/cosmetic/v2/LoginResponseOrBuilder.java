/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.CosmeticOwnershipVisibility;
import com.lunarclient.websocket.cosmetic.v2.Outfit;
import com.lunarclient.websocket.cosmetic.v2.OutfitOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OutfitTree;
import com.lunarclient.websocket.cosmetic.v2.OutfitTreeOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OwnedCosmetic;
import com.lunarclient.websocket.cosmetic.v2.OwnedCosmeticOrBuilder;
import java.util.List;

public interface LoginResponseOrBuilder
extends MessageOrBuilder {
    public boolean hasLogoColor();

    public Color getLogoColor();

    public ColorOrBuilder getLogoColorOrBuilder();

    public boolean getLogoAlwaysShow();

    public boolean hasPlusColor();

    public Color getPlusColor();

    public ColorOrBuilder getPlusColorOrBuilder();

    public List<Color> getAvailableLunarPlusColorsList();

    public Color getAvailableLunarPlusColors(int var1);

    public int getAvailableLunarPlusColorsCount();

    public List<? extends ColorOrBuilder> getAvailableLunarPlusColorsOrBuilderList();

    public ColorOrBuilder getAvailableLunarPlusColorsOrBuilder(int var1);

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

    public List<Integer> getFavoriteCosmeticIdsList();

    public int getFavoriteCosmeticIdsCount();

    public int getFavoriteCosmeticIds(int var1);

    public List<Outfit> getOutfitsList();

    public Outfit getOutfits(int var1);

    public int getOutfitsCount();

    public List<? extends OutfitOrBuilder> getOutfitsOrBuilderList();

    public OutfitOrBuilder getOutfitsOrBuilder(int var1);

    public boolean hasOutfitTree();

    public OutfitTree getOutfitTree();

    public OutfitTreeOrBuilder getOutfitTreeOrBuilder();

    public boolean getArtistTools();

    public int getCosmeticOwnershipVisibilityValue();

    public CosmeticOwnershipVisibility getCosmeticOwnershipVisibility();

    public boolean getTesterTools();
}

