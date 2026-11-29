/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.player;

import com.lunarclient.apollo.client.mod.LunarClientMod;
import com.lunarclient.apollo.client.version.LunarClientVersion;
import com.lunarclient.apollo.client.version.MinecraftVersion;
import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.module.paynow.PayNowEmbeddedCheckoutSupport;
import com.lunarclient.apollo.module.tebex.TebexEmbeddedCheckoutSupport;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.List;
import lombok.Generated;

public final class ApolloPlayerHandshakeEvent
implements Event {
    private final ApolloPlayer player;
    private final MinecraftVersion minecraftVersion;
    private final LunarClientVersion lunarClientVersion;
    @Deprecated
    private final List<LunarClientMod> installedMods;
    private final TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport;
    private final PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport;

    @Generated
    public ApolloPlayerHandshakeEvent(ApolloPlayer apolloPlayer, MinecraftVersion minecraftVersion, LunarClientVersion lunarClientVersion, List<LunarClientMod> list, TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport, PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport) {
        super();
        this.player = apolloPlayer;
        this.minecraftVersion = minecraftVersion;
        this.lunarClientVersion = lunarClientVersion;
        this.installedMods = list;
        this.tebexEmbeddedCheckoutSupport = tebexEmbeddedCheckoutSupport;
        this.payNowEmbeddedCheckoutSupport = payNowEmbeddedCheckoutSupport;
    }

    @Generated
    public ApolloPlayer getPlayer() {
        return this.player;
    }

    @Generated
    public MinecraftVersion getMinecraftVersion() {
        return this.minecraftVersion;
    }

    @Generated
    public LunarClientVersion getLunarClientVersion() {
        return this.lunarClientVersion;
    }

    @Deprecated
    @Generated
    public List<LunarClientMod> getInstalledMods() {
        return this.installedMods;
    }

    @Generated
    public TebexEmbeddedCheckoutSupport getTebexEmbeddedCheckoutSupport() {
        return this.tebexEmbeddedCheckoutSupport;
    }

    @Generated
    public PayNowEmbeddedCheckoutSupport getPayNowEmbeddedCheckoutSupport() {
        return this.payNowEmbeddedCheckoutSupport;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloPlayerHandshakeEvent)) {
            return false;
        }
        ApolloPlayerHandshakeEvent apolloPlayerHandshakeEvent = (ApolloPlayerHandshakeEvent)object;
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloPlayerHandshakeEvent.getPlayer();
        if (apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2)) {
            return false;
        }
        MinecraftVersion minecraftVersion = this.getMinecraftVersion();
        MinecraftVersion minecraftVersion2 = apolloPlayerHandshakeEvent.getMinecraftVersion();
        if (minecraftVersion == null ? minecraftVersion2 != null : !((Object)((Object)minecraftVersion)).equals((Object)minecraftVersion2)) {
            return false;
        }
        LunarClientVersion lunarClientVersion = this.getLunarClientVersion();
        LunarClientVersion lunarClientVersion2 = apolloPlayerHandshakeEvent.getLunarClientVersion();
        if (lunarClientVersion == null ? lunarClientVersion2 != null : !lunarClientVersion.equals(lunarClientVersion2)) {
            return false;
        }
        List<LunarClientMod> list = this.getInstalledMods();
        List<LunarClientMod> list2 = apolloPlayerHandshakeEvent.getInstalledMods();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport = this.getTebexEmbeddedCheckoutSupport();
        TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport2 = apolloPlayerHandshakeEvent.getTebexEmbeddedCheckoutSupport();
        if (tebexEmbeddedCheckoutSupport == null ? tebexEmbeddedCheckoutSupport2 != null : !((Object)((Object)tebexEmbeddedCheckoutSupport)).equals((Object)tebexEmbeddedCheckoutSupport2)) {
            return false;
        }
        PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport = this.getPayNowEmbeddedCheckoutSupport();
        PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport2 = apolloPlayerHandshakeEvent.getPayNowEmbeddedCheckoutSupport();
        return !(payNowEmbeddedCheckoutSupport == null ? payNowEmbeddedCheckoutSupport2 != null : !((Object)((Object)payNowEmbeddedCheckoutSupport)).equals((Object)payNowEmbeddedCheckoutSupport2));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        ApolloPlayer apolloPlayer = this.getPlayer();
        n2 = n2 * 59 + (apolloPlayer == null ? 43 : apolloPlayer.hashCode());
        MinecraftVersion minecraftVersion = this.getMinecraftVersion();
        n2 = n2 * 59 + (minecraftVersion == null ? 43 : ((Object)((Object)minecraftVersion)).hashCode());
        LunarClientVersion lunarClientVersion = this.getLunarClientVersion();
        n2 = n2 * 59 + (lunarClientVersion == null ? 43 : lunarClientVersion.hashCode());
        List<LunarClientMod> list = this.getInstalledMods();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        TebexEmbeddedCheckoutSupport tebexEmbeddedCheckoutSupport = this.getTebexEmbeddedCheckoutSupport();
        n2 = n2 * 59 + (tebexEmbeddedCheckoutSupport == null ? 43 : ((Object)((Object)tebexEmbeddedCheckoutSupport)).hashCode());
        PayNowEmbeddedCheckoutSupport payNowEmbeddedCheckoutSupport = this.getPayNowEmbeddedCheckoutSupport();
        n2 = n2 * 59 + (payNowEmbeddedCheckoutSupport == null ? 43 : ((Object)((Object)payNowEmbeddedCheckoutSupport)).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloPlayerHandshakeEvent(player=" + this.getPlayer() + ", minecraftVersion=" + (Object)((Object)this.getMinecraftVersion()) + ", lunarClientVersion=" + this.getLunarClientVersion() + ", installedMods=" + this.getInstalledMods() + ", tebexEmbeddedCheckoutSupport=" + (Object)((Object)this.getTebexEmbeddedCheckoutSupport()) + ", payNowEmbeddedCheckoutSupport=" + (Object)((Object)this.getPayNowEmbeddedCheckoutSupport()) + ")";
    }
}

