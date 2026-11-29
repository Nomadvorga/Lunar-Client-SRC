/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.coloredfire;

import com.lunarclient.apollo.coloredfire.v1.OverrideColoredFireMessage;
import com.lunarclient.apollo.coloredfire.v1.ResetColoredFireMessage;
import com.lunarclient.apollo.coloredfire.v1.ResetColoredFiresMessage;
import com.lunarclient.apollo.module.coloredfire.ColoredFireModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.awt.Color;
import java.util.UUID;
import lombok.NonNull;

public final class ColoredFireModuleImpl
extends ColoredFireModule {
    public ColoredFireModuleImpl() {
        super();
    }

    @Override
    public void overrideColoredFire(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull Color color) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("burningPlayer is marked non-null but is null");
        }
        if (color == null) {
            throw new NullPointerException("color is marked non-null but is null");
        }
        OverrideColoredFireMessage overrideColoredFireMessage = OverrideColoredFireMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).setColor(NetworkTypes.toProtobuf(color)).com_lunarclient_apollo_coloredfire_v1_OverrideColoredFireMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(overrideColoredFireMessage));
    }

    @Override
    public void resetColoredFire(@NonNull Recipients recipients2, @NonNull UUID uUID) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("burningPlayer is marked non-null but is null");
        }
        ResetColoredFireMessage resetColoredFireMessage = ResetColoredFireMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetColoredFireMessage));
    }

    @Override
    public void resetColoredFires(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetColoredFiresMessage resetColoredFiresMessage = ResetColoredFiresMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetColoredFiresMessage));
    }
}

