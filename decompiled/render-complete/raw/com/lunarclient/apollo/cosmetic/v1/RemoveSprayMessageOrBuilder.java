/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;

public interface RemoveSprayMessageOrBuilder
extends MessageOrBuilder {
    public int getSprayId();

    public boolean hasLocation();

    public BlockLocation getLocation();

    public BlockLocationOrBuilder getLocationOrBuilder();
}

