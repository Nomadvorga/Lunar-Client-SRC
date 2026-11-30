/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.BiomeTemperatureCondition;

public interface BiomeTemperatureConditionOrBuilder
extends MessageOrBuilder {
    public int getTemperatureValue();

    public BiomeTemperatureCondition.Temperature getTemperature();
}

