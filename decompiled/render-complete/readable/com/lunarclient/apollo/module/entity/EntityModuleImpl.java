/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.entity;

import com.lunarclient.apollo.common.ApolloEntity;
import com.lunarclient.apollo.entity.v1.FlipEntityMessage;
import com.lunarclient.apollo.entity.v1.OverrideRainbowSheepMessage;
import com.lunarclient.apollo.entity.v1.ResetFlipedEntityMessage;
import com.lunarclient.apollo.entity.v1.ResetRainbowSheepMessage;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class EntityModuleImpl
extends EntityModule {
    public EntityModuleImpl() {
        super();
    }

    @Override
    public void overrideRainbowSheep(@NonNull Recipients recipients2, @NonNull List<ApolloEntity> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("sheepEntities is marked non-null but is null");
        }
        Set set = list.stream().map(NetworkTypes::toProtobuf).collect(Collectors.toSet());
        OverrideRainbowSheepMessage overrideRainbowSheepMessage = OverrideRainbowSheepMessage.newBuilder().addAllEntityIds(set).com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(overrideRainbowSheepMessage));
    }

    @Override
    public void resetRainbowSheep(@NonNull Recipients recipients2, @NonNull List<ApolloEntity> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("sheepEntities is marked non-null but is null");
        }
        Set set = list.stream().map(NetworkTypes::toProtobuf).collect(Collectors.toSet());
        ResetRainbowSheepMessage resetRainbowSheepMessage = ResetRainbowSheepMessage.newBuilder().addAllEntityIds(set).com_lunarclient_apollo_entity_v1_ResetRainbowSheepMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetRainbowSheepMessage));
    }

    @Override
    public void flipEntity(@NonNull Recipients recipients2, @NonNull List<ApolloEntity> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("entities is marked non-null but is null");
        }
        Set set = list.stream().map(NetworkTypes::toProtobuf).collect(Collectors.toSet());
        FlipEntityMessage flipEntityMessage = FlipEntityMessage.newBuilder().addAllEntityIds(set).com_lunarclient_apollo_entity_v1_FlipEntityMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(flipEntityMessage));
    }

    @Override
    public void resetFlippedEntity(@NonNull Recipients recipients2, @NonNull List<ApolloEntity> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("entities is marked non-null but is null");
        }
        Set set = list.stream().map(NetworkTypes::toProtobuf).collect(Collectors.toSet());
        ResetFlipedEntityMessage resetFlipedEntityMessage = ResetFlipedEntityMessage.newBuilder().addAllEntityIds(set).com_lunarclient_apollo_entity_v1_ResetFlipedEntityMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetFlipedEntityMessage));
    }
}

