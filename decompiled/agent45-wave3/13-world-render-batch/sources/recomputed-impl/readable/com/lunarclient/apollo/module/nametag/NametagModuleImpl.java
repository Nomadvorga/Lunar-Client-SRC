/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.nametag;

import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.module.nametag.Nametag;
import com.lunarclient.apollo.module.nametag.NametagModule;
import com.lunarclient.apollo.nametag.v1.OverrideNametagMessage;
import com.lunarclient.apollo.nametag.v1.ResetNametagMessage;
import com.lunarclient.apollo.nametag.v1.ResetNametagsMessage;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class NametagModuleImpl
extends NametagModule {
    public NametagModuleImpl() {
        super();
    }

    @Override
    public void overrideNametag(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull Nametag nametag) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("playerUuid is marked non-null but is null");
        }
        if (nametag == null) {
            throw new NullPointerException("nametag is marked non-null but is null");
        }
        List<String> list = nametag.getLines().stream().map(ApolloComponent::toJson).collect(Collectors.toList());
        OverrideNametagMessage overrideNametagMessage = OverrideNametagMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).addAllAdventureJsonLines(list).com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(overrideNametagMessage));
    }

    @Override
    public void resetNametag(@NonNull Recipients recipients2, @NonNull UUID uUID) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("playerUuid is marked non-null but is null");
        }
        ResetNametagMessage resetNametagMessage = ResetNametagMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).com_lunarclient_apollo_nametag_v1_ResetNametagMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetNametagMessage));
    }

    @Override
    public void resetNametags(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetNametagsMessage resetNametagsMessage = ResetNametagsMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetNametagsMessage));
    }
}

