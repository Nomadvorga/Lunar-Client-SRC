/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.CosmeticOwnershipVisibility;

public interface SetCosmeticOwnershipVisibilityRequestOrBuilder
extends MessageOrBuilder {
    public int getVisibilityValue();

    public CosmeticOwnershipVisibility getVisibility();
}

