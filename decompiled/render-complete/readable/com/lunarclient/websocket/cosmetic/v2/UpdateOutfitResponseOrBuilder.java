/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.Outfit;
import com.lunarclient.websocket.cosmetic.v2.OutfitOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.UpdateOutfitResponse;

public interface UpdateOutfitResponseOrBuilder
extends MessageOrBuilder {
    public int getStatusValue();

    public UpdateOutfitResponse.Status getStatus();

    public boolean hasOutfit();

    public Outfit getOutfit();

    public OutfitOrBuilder getOutfitOrBuilder();
}

