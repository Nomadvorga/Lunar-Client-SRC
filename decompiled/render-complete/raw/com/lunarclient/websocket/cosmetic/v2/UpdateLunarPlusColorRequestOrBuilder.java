/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;

public interface UpdateLunarPlusColorRequestOrBuilder
extends MessageOrBuilder {
    public boolean hasPlusColor();

    public Color getPlusColor();

    public ColorOrBuilder getPlusColorOrBuilder();
}

