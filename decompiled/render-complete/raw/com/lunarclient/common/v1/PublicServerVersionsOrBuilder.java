/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.MinecraftVersion;
import com.lunarclient.common.v1.MinecraftVersionOrBuilder;
import java.util.List;

public interface PublicServerVersionsOrBuilder
extends MessageOrBuilder {
    public List<MinecraftVersion> getSupportedList();

    public MinecraftVersion getSupported(int var1);

    public int getSupportedCount();

    public List<? extends MinecraftVersionOrBuilder> getSupportedOrBuilderList();

    public MinecraftVersionOrBuilder getSupportedOrBuilder(int var1);

    public boolean hasRecommended();

    public MinecraftVersion getRecommended();

    public MinecraftVersionOrBuilder getRecommendedOrBuilder();
}

