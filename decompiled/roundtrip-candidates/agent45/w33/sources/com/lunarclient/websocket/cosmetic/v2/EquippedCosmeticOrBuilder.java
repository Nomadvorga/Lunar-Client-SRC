/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Struct;
import com.google.protobuf.StructOrBuilder;

public interface EquippedCosmeticOrBuilder
extends MessageOrBuilder {
    public int getCosmeticId();

    public boolean hasGeckolibMetadata();

    public Struct getGeckolibMetadata();

    public StructOrBuilder getGeckolibMetadataOrBuilder();

    public boolean getClothCloak();

    public boolean getShowOverSkinLayer();

    public boolean getShowOverHelmet();

    public boolean getShowOverChestplate();

    public boolean getShowOverLeggings();

    public boolean getShowOverBoots();

    public float getHatHeightOffset();

    public boolean getFlipArm();
}

