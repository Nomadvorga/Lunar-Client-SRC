/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.lunarclient.apollo.player;

import com.google.protobuf.Value;
import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.client.mod.LunarClientMod;
import com.lunarclient.apollo.client.version.LunarClientVersion;
import com.lunarclient.apollo.client.version.MinecraftVersion;
import com.lunarclient.apollo.event.EventBus;
import com.lunarclient.apollo.event.player.ApolloPlayerHandshakeEvent;
import com.lunarclient.apollo.event.player.ApolloRegisterPlayerEvent;
import com.lunarclient.apollo.event.player.ApolloUnregisterPlayerEvent;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.modsetting.ModSettingModule;
import com.lunarclient.apollo.module.modsettings.ModSettingModuleImpl;
import com.lunarclient.apollo.module.paynow.PayNowEmbeddedCheckoutSupport;
import com.lunarclient.apollo.module.tebex.TebexEmbeddedCheckoutSupport;
import com.lunarclient.apollo.network.NetworkOptions;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.lunarclient.apollo.player.ApolloPlayerManager;
import com.lunarclient.apollo.player.v1.PlayerHandshakeMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import lombok.Generated;
import lombok.NonNull;
import org.jetbrains.annotations.NotNull;

public final class ApolloPlayerManagerImpl
implements ApolloPlayerManager {
    private final Map<UUID, ApolloPlayer> players = new HashMap<UUID, ApolloPlayer>();

    @Override
    public Optional<ApolloPlayer> getPlayer(@NonNull UUID uUID) {
        if (uUID == null) {
            throw new NullPointerException("playerIdentifier is marked non-null but is null");
        }
        return Optional.ofNullable(this.players.get(uUID));
    }

    @Override
    public Collection<ApolloPlayer> getPlayers() {
        return Collections.unmodifiableCollection(this.players.values());
    }

    public void addPlayer(@NonNull ApolloPlayer apolloPlayer) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (this.players.putIfAbsent(apolloPlayer.getUniqueId(), apolloPlayer) == null) {
            NetworkOptions.sendOptions(Apollo.getModuleManager().getModules(), true, apolloPlayer);
            EventBus.EventResult<ApolloRegisterPlayerEvent> eventResult = EventBus.getBus().post(new ApolloRegisterPlayerEvent(apolloPlayer));
            for (Throwable throwable : eventResult.getThrowing()) {
                throwable.printStackTrace();
            }
        }
    }

    public void removePlayer(@NonNull UUID uUID) {
        if (uUID == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        ApolloPlayer apolloPlayer = this.players.remove(uUID);
        if (apolloPlayer != null) {
            EventBus.EventResult<ApolloUnregisterPlayerEvent> eventResult = EventBus.getBus().post(new ApolloUnregisterPlayerEvent(apolloPlayer));
            for (Throwable throwable : eventResult.getThrowing()) {
                throwable.printStackTrace();
            }
        }
    }

    public void handlePlayerHandshake(@NotNull ApolloPlayer apolloPlayer, @NotNull PlayerHandshakeMessage playerHandshakeMessage) {
        Object object;
        PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport;
        TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport;
        MinecraftVersion minecraftVersion;
        try {
            minecraftVersion = MinecraftVersion.valueOf(playerHandshakeMessage.getMinecraftVersion().getEnum().toUpperCase());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            minecraftVersion = MinecraftVersion.UNKNOWN;
        }
        LunarClientVersion lunarClientVersion = LunarClientVersion.builder().gitBranch(playerHandshakeMessage.getLunarClientVersion().getGitBranch()).gitCommit(playerHandshakeMessage.getLunarClientVersion().getGitCommit()).semVer(playerHandshakeMessage.getLunarClientVersion().getSemver()).build();
        int n = playerHandshakeMessage.getEmbeddedCheckoutSupportValue();
        try {
            tebexEmbeddedCheckoutSupport = TebexEmbeddedCheckoutSupport.values()[n - 1];
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            tebexEmbeddedCheckoutSupport = TebexEmbeddedCheckoutSupport.UNSUPPORTED;
        }
        try {
            payNowEmbeddedCheckoutSupport = PayNowEmbeddedCheckoutSupport.values()[n - 1];
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            payNowEmbeddedCheckoutSupport = PayNowEmbeddedCheckoutSupport.UNSUPPORTED;
        }
        AbstractApolloPlayer abstractApolloPlayer = (AbstractApolloPlayer)apolloPlayer;
        abstractApolloPlayer.setMinecraftVersion(minecraftVersion);
        abstractApolloPlayer.setLunarClientVersion(lunarClientVersion);
        abstractApolloPlayer.setTebexEmbeddedCheckoutSupport(tebexEmbeddedCheckoutSupport);
        abstractApolloPlayer.setPayNowEmbeddedCheckoutSupport(payNowEmbeddedCheckoutSupport);
        Map<String, Value> map = playerHandshakeMessage.getModStatusMap();
        if (!map.isEmpty() && ((ApolloModule)(object = (ModSettingModuleImpl)Apollo.getModuleManager().getModule(ModSettingModule.class))).isEnabled()) {
            ((ModSettingModuleImpl)object).updateOptions(abstractApolloPlayer, map, false);
        }
        object = new ApolloPlayerHandshakeEvent(apolloPlayer, minecraftVersion, lunarClientVersion, new ArrayList<LunarClientMod>(), tebexEmbeddedCheckoutSupport, payNowEmbeddedCheckoutSupport);
        EventBus.EventResult<Object> eventResult = EventBus.getBus().post(object);
        for (Throwable throwable : eventResult.getThrowing()) {
            throwable.printStackTrace();
        }
    }

    @Generated
    public ApolloPlayerManagerImpl() {
        super();
    }
}

