/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.hologram;

import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.hologram.v1.DisplayHologramMessage;
import com.lunarclient.apollo.hologram.v1.RemoveHologramMessage;
import com.lunarclient.apollo.hologram.v1.ResetHologramsMessage;
import com.lunarclient.apollo.module.hologram.Hologram;
import com.lunarclient.apollo.module.hologram.HologramModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class HologramModuleImpl
extends HologramModule {
    public HologramModuleImpl() {
        super();
    }

    @Override
    public void displayHologram(@NonNull Recipients recipients2, @NonNull Hologram hologram) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (hologram == null) {
            throw new NullPointerException("hologram is marked non-null but is null");
        }
        DisplayHologramMessage displayHologramMessage = DisplayHologramMessage.newBuilder().setId(hologram.getId()).setLocation(NetworkTypes.toProtobuf(hologram.getLocation())).addAllAdventureJsonLines(hologram.getLines().stream().map(ApolloComponent::toJson).collect(Collectors.toList())).setShowThroughWalls(hologram.isShowThroughWalls()).setShowShadow(hologram.isShowShadow()).setShowBackground(hologram.isShowBackground()).com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayHologramMessage));
    }

    @Override
    public void removeHologram(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("hologramId is marked non-null but is null");
        }
        RemoveHologramMessage removeHologramMessage = RemoveHologramMessage.newBuilder().setId(string).com_lunarclient_apollo_hologram_v1_RemoveHologramMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeHologramMessage));
    }

    @Override
    public void removeHologram(@NonNull Recipients recipients, @NonNull Hologram hologram) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (hologram == null) {
            throw new NullPointerException("hologram is marked non-null but is null");
        }
        this.removeHologram(recipients, hologram.getId());
    }

    @Override
    public void resetHolograms(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetHologramsMessage resetHologramsMessage = ResetHologramsMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetHologramsMessage));
    }
}

