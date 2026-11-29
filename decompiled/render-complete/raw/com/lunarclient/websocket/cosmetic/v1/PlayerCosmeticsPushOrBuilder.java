/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettings;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettingsOrBuilder;

public interface PlayerCosmeticsPushOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public boolean hasSettings();

    public CustomizableCosmeticSettings getSettings();

    public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder();

    public boolean hasLogoColor();

    public Color getLogoColor();

    public ColorOrBuilder getLogoColorOrBuilder();

    public boolean getLogoAlwaysShow();

    public int getBadgeId();

    public boolean hasOutfitUuid();

    public Uuid getOutfitUuid();

    public UuidOrBuilder getOutfitUuidOrBuilder();
}

