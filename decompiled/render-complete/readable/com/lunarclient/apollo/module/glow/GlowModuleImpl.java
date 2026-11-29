/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.glow;

import com.lunarclient.apollo.glow.v1.OverrideGlowEffectMessage;
import com.lunarclient.apollo.glow.v1.ResetGlowEffectMessage;
import com.lunarclient.apollo.glow.v1.ResetGlowEffectsMessage;
import com.lunarclient.apollo.module.glow.GlowModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.awt.Color;
import java.util.UUID;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public final class GlowModuleImpl
extends GlowModule {
    public GlowModuleImpl() {
        super();
    }

    @Override
    public void overrideGlow(@NonNull Recipients recipients, @NonNull UUID uUID) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("glowingPlayer is marked non-null but is null");
        }
        this.overrideGlow(recipients, uUID, null);
    }

    @Override
    public void overrideGlow(@NonNull Recipients recipients2, @NonNull UUID uUID, @Nullable Color color) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("glowingPlayer is marked non-null but is null");
        }
        OverrideGlowEffectMessage.Builder builder = OverrideGlowEffectMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID));
        if (color != null) {
            builder.setColor(NetworkTypes.toProtobuf(color));
        }
        OverrideGlowEffectMessage overrideGlowEffectMessage = builder.com_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(overrideGlowEffectMessage));
    }

    @Override
    public void resetGlow(@NonNull Recipients recipients2, @NonNull UUID uUID) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("glowingPlayer is marked non-null but is null");
        }
        ResetGlowEffectMessage resetGlowEffectMessage = ResetGlowEffectMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).com_lunarclient_apollo_glow_v1_ResetGlowEffectMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetGlowEffectMessage));
    }

    @Override
    public void resetGlow(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetGlowEffectsMessage resetGlowEffectsMessage = ResetGlowEffectsMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetGlowEffectsMessage));
    }
}

