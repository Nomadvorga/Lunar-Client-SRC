/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.InLiquidCondition;

public interface InLiquidConditionOrBuilder
extends MessageOrBuilder {
    public int getLiquidValue();

    public InLiquidCondition.Liquid getLiquid();
}

