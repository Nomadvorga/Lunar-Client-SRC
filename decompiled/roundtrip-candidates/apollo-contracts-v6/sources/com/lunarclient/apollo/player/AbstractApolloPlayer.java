/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.player;

import com.google.protobuf.Any;
import com.google.protobuf.Message;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.async.Future;
import com.lunarclient.apollo.async.future.UncertainFuture;
import com.lunarclient.apollo.client.mod.LunarClientMod;
import com.lunarclient.apollo.client.version.LunarClientVersion;
import com.lunarclient.apollo.client.version.MinecraftVersion;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.module.paynow.PayNowEmbeddedCheckoutSupport;
import com.lunarclient.apollo.module.tebex.TebexEmbeddedCheckoutSupport;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.lunarclient.apollo.roundtrip.ApolloRequest;
import com.lunarclient.apollo.roundtrip.ApolloResponse;
import com.lunarclient.apollo.world.ApolloWorld;
import java.util.List;
import java.util.Optional;
import lombok.Generated;

public abstract class AbstractApolloPlayer
implements ApolloPlayer {
    private MinecraftVersion minecraftVersion;
    private LunarClientVersion lunarClientVersion;
    @Deprecated
    private List<LunarClientMod> installedMods;
    private TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport;
    private PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport;

    public AbstractApolloPlayer() {
        super();
    }

    @Override
    public Optional<ApolloWorld> getWorld() {
        return Optional.empty();
    }

    @Override
    public Optional<ApolloLocation> getLocation() {
        return Optional.empty();
    }

    public <T extends ApolloResponse> Future<T> sendRoundTripPacket(ApolloRequest<T> apolloRequest, Message message) {
        this.sendPacket(message);
        UncertainFuture uncertainFuture = new UncertainFuture();
        ApolloManager.getRoundtripManager().registerListener(apolloRequest, uncertainFuture);
        return uncertainFuture;
    }

    public void sendPacket(Message message) {
        ApolloManager.getNetworkManager().sendPacket(this, Any.pack(message));
    }

    public abstract void sendPacket(byte[] var1);

    @Override
    @Generated
    public MinecraftVersion getMinecraftVersion() {
        return this.minecraftVersion;
    }

    @Override
    @Generated
    public LunarClientVersion getLunarClientVersion() {
        return this.lunarClientVersion;
    }

    @Override
    @Deprecated
    @Generated
    public List<LunarClientMod> getInstalledMods() {
        return this.installedMods;
    }

    @Override
    @Generated
    public TebexEmbeddedCheckoutSupport getTebexEmbeddedCheckoutSupport() {
        return this.tebexEmbeddedCheckoutSupport;
    }

    @Override
    @Generated
    public PayNowEmbeddedCheckoutSupport getPayNowEmbeddedCheckoutSupport() {
        return this.payNowEmbeddedCheckoutSupport;
    }

    @Generated
    public void setMinecraftVersion(MinecraftVersion minecraftVersion) {
        this.minecraftVersion = minecraftVersion;
    }

    @Generated
    public void setLunarClientVersion(LunarClientVersion lunarClientVersion) {
        this.lunarClientVersion = lunarClientVersion;
    }

    @Deprecated
    @Generated
    public void setInstalledMods(List<LunarClientMod> list) {
        this.installedMods = list;
    }

    @Generated
    public void setTebexEmbeddedCheckoutSupport(TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport) {
        this.tebexEmbeddedCheckoutSupport = tebexEmbeddedCheckoutSupport;
    }

    @Generated
    public void setPayNowEmbeddedCheckoutSupport(PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport) {
        this.payNowEmbeddedCheckoutSupport = payNowEmbeddedCheckoutSupport;
    }
}

