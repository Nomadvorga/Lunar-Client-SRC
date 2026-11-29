/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OutfitTree;
import java.util.List;

public interface OutfitTreeOrBuilder
extends MessageOrBuilder {
    public List<OutfitTree.ConditionalOutfit> getConditionalOutfitsList();

    public OutfitTree.ConditionalOutfit getConditionalOutfits(int var1);

    public int getConditionalOutfitsCount();

    public List<? extends OutfitTree.ConditionalOutfitOrBuilder> getConditionalOutfitsOrBuilderList();

    public OutfitTree.ConditionalOutfitOrBuilder getConditionalOutfitsOrBuilder(int var1);

    public boolean hasDefaultOutfitId();

    public Uuid getDefaultOutfitId();

    public UuidOrBuilder getDefaultOutfitIdOrBuilder();
}

