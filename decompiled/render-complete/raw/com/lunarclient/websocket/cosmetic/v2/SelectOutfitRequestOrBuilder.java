/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OutfitTree;
import com.lunarclient.websocket.cosmetic.v2.OutfitTreeOrBuilder;

public interface SelectOutfitRequestOrBuilder
extends MessageOrBuilder {
    public boolean hasOutfitTree();

    public OutfitTree getOutfitTree();

    public OutfitTreeOrBuilder getOutfitTreeOrBuilder();
}

