/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.WeatherCondition;

public interface WeatherConditionOrBuilder
extends MessageOrBuilder {
    public int getWeatherValue();

    public WeatherCondition.Weather getWeather();
}

