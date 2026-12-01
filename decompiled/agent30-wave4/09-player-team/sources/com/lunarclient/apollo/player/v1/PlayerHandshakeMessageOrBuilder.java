/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player.v1;

import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Value;
import com.lunarclient.apollo.common.v1.LunarClientVersion;
import com.lunarclient.apollo.common.v1.LunarClientVersionOrBuilder;
import com.lunarclient.apollo.common.v1.MinecraftVersion;
import com.lunarclient.apollo.common.v1.MinecraftVersionOrBuilder;
import com.lunarclient.apollo.player.v1.EmbeddedCheckoutSupport;
import com.lunarclient.apollo.player.v1.ModMessage;
import com.lunarclient.apollo.player.v1.ModMessageOrBuilder;
import java.util.List;
import java.util.Map;

public interface PlayerHandshakeMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasMinecraftVersion();

    public MinecraftVersion getMinecraftVersion();

    public MinecraftVersionOrBuilder getMinecraftVersionOrBuilder();

    public boolean hasLunarClientVersion();

    public LunarClientVersion getLunarClientVersion();

    public LunarClientVersionOrBuilder getLunarClientVersionOrBuilder();

    @Deprecated
    public List<ModMessage> getInstalledModsList();

    @Deprecated
    public ModMessage getInstalledMods(int var1);

    @Deprecated
    public int getInstalledModsCount();

    @Deprecated
    public List<? extends ModMessageOrBuilder> getInstalledModsOrBuilderList();

    @Deprecated
    public ModMessageOrBuilder getInstalledModsOrBuilder(int var1);

    public int getEmbeddedCheckoutSupportValue();

    public EmbeddedCheckoutSupport getEmbeddedCheckoutSupport();

    public int getModStatusCount();

    public boolean containsModStatus(String var1);

    @Deprecated
    public Map<String, Value> getModStatus();

    public Map<String, Value> getModStatusMap();

    public Value getModStatusOrDefault(String var1, Value var2);

    public Value getModStatusOrThrow(String var1);
}

