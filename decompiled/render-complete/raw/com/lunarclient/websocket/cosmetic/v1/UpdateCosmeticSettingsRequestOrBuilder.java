/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettings;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettingsOrBuilder;

public interface UpdateCosmeticSettingsRequestOrBuilder
extends MessageOrBuilder {
    public boolean hasSettings();

    public CustomizableCosmeticSettings getSettings();

    public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder();
}

