/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player;

import com.lunarclient.apollo.client.mod.LunarClientMod;
import com.lunarclient.apollo.client.version.LunarClientVersion;
import com.lunarclient.apollo.client.version.MinecraftVersion;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.module.paynow.PayNowEmbeddedCheckoutSupport;
import com.lunarclient.apollo.module.tebex.TebexEmbeddedCheckoutSupport;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.world.ApolloWorld;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.kyori.adventure.audience.ForwardingAudience;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface ApolloPlayer
extends Recipients,
ForwardingAudience.Single {
    public UUID getUniqueId();

    public String getName();

    public Optional<ApolloWorld> getWorld();

    public Optional<ApolloLocation> getLocation();

    default public boolean hasPermission(Options options, Option<String, ?, ?> option) {
        String string = (String)options.get(option);
        return this.hasPermission(string);
    }

    public boolean hasPermission(String var1);

    public Object getPlayer();

    @Nullable
    public MinecraftVersion getMinecraftVersion();

    @Nullable
    public LunarClientVersion getLunarClientVersion();

    @Deprecated
    @Nullable
    public List<LunarClientMod> getInstalledMods();

    @Nullable
    public TebexEmbeddedCheckoutSupport getTebexEmbeddedCheckoutSupport();

    @Nullable
    public PayNowEmbeddedCheckoutSupport getPayNowEmbeddedCheckoutSupport();
}

