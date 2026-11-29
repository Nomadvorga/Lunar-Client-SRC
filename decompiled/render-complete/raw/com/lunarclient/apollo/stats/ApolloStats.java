/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.stats;

import com.lunarclient.apollo.stats.ApolloPluginDescription;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Range;

@ApiStatus.NonExtendable
public interface ApolloStats {
    public boolean isOnlineMode();

    public String getIcon();

    public String getVersion();

    public List<ApolloPluginDescription> getPlugins();

    public String getPlatformSubtype();

    public String getPlatformVersion();

    public @Range(from=0L, to=0x7FFFFFFFL) int getTotalPlayers();
}

