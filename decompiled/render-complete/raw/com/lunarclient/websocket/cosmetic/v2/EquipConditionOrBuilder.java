/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.BiomeTemperatureCondition;
import com.lunarclient.websocket.cosmetic.v2.BiomeTemperatureConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.DimensionCondition;
import com.lunarclient.websocket.cosmetic.v2.DimensionConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.EquipCondition;
import com.lunarclient.websocket.cosmetic.v2.InLiquidCondition;
import com.lunarclient.websocket.cosmetic.v2.InLiquidConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.MovementStateCondition;
import com.lunarclient.websocket.cosmetic.v2.MovementStateConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OnFireCondition;
import com.lunarclient.websocket.cosmetic.v2.OnFireConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.PassengerOfEntityCondition;
import com.lunarclient.websocket.cosmetic.v2.PassengerOfEntityConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.RadioPlayingCondition;
import com.lunarclient.websocket.cosmetic.v2.RadioPlayingConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServerCondition;
import com.lunarclient.websocket.cosmetic.v2.ServerConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.TimeCondition;
import com.lunarclient.websocket.cosmetic.v2.TimeConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.WeatherCondition;
import com.lunarclient.websocket.cosmetic.v2.WeatherConditionOrBuilder;

public interface EquipConditionOrBuilder
extends MessageOrBuilder {
    public boolean hasDimension();

    public DimensionCondition getDimension();

    public DimensionConditionOrBuilder getDimensionOrBuilder();

    public boolean hasWeather();

    public WeatherCondition getWeather();

    public WeatherConditionOrBuilder getWeatherOrBuilder();

    public boolean hasBiomeTemperature();

    public BiomeTemperatureCondition getBiomeTemperature();

    public BiomeTemperatureConditionOrBuilder getBiomeTemperatureOrBuilder();

    public boolean hasPassengerOfEntity();

    public PassengerOfEntityCondition getPassengerOfEntity();

    public PassengerOfEntityConditionOrBuilder getPassengerOfEntityOrBuilder();

    public boolean hasMovementState();

    public MovementStateCondition getMovementState();

    public MovementStateConditionOrBuilder getMovementStateOrBuilder();

    public boolean hasInLiquid();

    public InLiquidCondition getInLiquid();

    public InLiquidConditionOrBuilder getInLiquidOrBuilder();

    public boolean hasRadioPlaying();

    public RadioPlayingCondition getRadioPlaying();

    public RadioPlayingConditionOrBuilder getRadioPlayingOrBuilder();

    public boolean hasOnFire();

    public OnFireCondition getOnFire();

    public OnFireConditionOrBuilder getOnFireOrBuilder();

    public boolean hasServer();

    public ServerCondition getServer();

    public ServerConditionOrBuilder getServerOrBuilder();

    public boolean hasTime();

    public TimeCondition getTime();

    public TimeConditionOrBuilder getTimeOrBuilder();

    public EquipCondition.ConditionCase getConditionCase();
}

