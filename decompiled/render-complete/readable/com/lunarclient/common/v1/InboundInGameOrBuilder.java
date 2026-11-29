/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.MinecraftVersion;
import com.lunarclient.common.v1.MinecraftVersionOrBuilder;
import com.lunarclient.common.v1.PlayerModpack;
import com.lunarclient.common.v1.PlayerModpackOrBuilder;

public interface InboundInGameOrBuilder
extends MessageOrBuilder {
    public boolean hasMinecraftVersion();

    public MinecraftVersion getMinecraftVersion();

    public MinecraftVersionOrBuilder getMinecraftVersionOrBuilder();

    public boolean getIsLaunch();

    public boolean hasModpack();

    public PlayerModpack getModpack();

    public PlayerModpackOrBuilder getModpackOrBuilder();

    public boolean getIsBadlion();
}

