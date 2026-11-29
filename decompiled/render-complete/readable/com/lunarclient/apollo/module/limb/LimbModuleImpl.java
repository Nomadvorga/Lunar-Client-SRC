/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.limb;

import com.lunarclient.apollo.limb.v1.HideArmorPiecesMessage;
import com.lunarclient.apollo.limb.v1.HideBodyPartMessage;
import com.lunarclient.apollo.limb.v1.ResetArmorPiecesMessage;
import com.lunarclient.apollo.limb.v1.ResetBodyPartMessage;
import com.lunarclient.apollo.module.limb.ArmorPiece;
import com.lunarclient.apollo.module.limb.BodyPart;
import com.lunarclient.apollo.module.limb.LimbModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.util.Collection;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class LimbModuleImpl
extends LimbModule {
    public LimbModuleImpl() {
        super();
    }

    @Override
    public void hideArmorPieces(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull Collection<ArmorPiece> collection) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("playerUuid is marked non-null but is null");
        }
        if (collection == null) {
            throw new NullPointerException("armorPieces is marked non-null but is null");
        }
        Set set = collection.stream().map(this::toProtobuf).collect(Collectors.toSet());
        HideArmorPiecesMessage hideArmorPiecesMessage = HideArmorPiecesMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).addAllArmorPieces(set).com_lunarclient_apollo_limb_v1_HideArmorPiecesMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(hideArmorPiecesMessage));
    }

    @Override
    public void resetArmorPieces(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull Collection<ArmorPiece> collection) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("playerUuid is marked non-null but is null");
        }
        if (collection == null) {
            throw new NullPointerException("armorPieces is marked non-null but is null");
        }
        Set set = collection.stream().map(this::toProtobuf).collect(Collectors.toSet());
        ResetArmorPiecesMessage resetArmorPiecesMessage = ResetArmorPiecesMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).addAllArmorPieces(set).com_lunarclient_apollo_limb_v1_ResetArmorPiecesMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetArmorPiecesMessage));
    }

    @Override
    public void hideBodyParts(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull Collection<BodyPart> collection) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("playerUuid is marked non-null but is null");
        }
        if (collection == null) {
            throw new NullPointerException("bodyParts is marked non-null but is null");
        }
        Set set = collection.stream().map(this::toProtobuf).collect(Collectors.toSet());
        HideBodyPartMessage hideBodyPartMessage = HideBodyPartMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).addAllBodyParts(set).com_lunarclient_apollo_limb_v1_HideBodyPartMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(hideBodyPartMessage));
    }

    @Override
    public void resetBodyParts(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull Collection<BodyPart> collection) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("playerUuid is marked non-null but is null");
        }
        if (collection == null) {
            throw new NullPointerException("bodyParts is marked non-null but is null");
        }
        Set set = collection.stream().map(this::toProtobuf).collect(Collectors.toSet());
        ResetBodyPartMessage resetBodyPartMessage = ResetBodyPartMessage.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(uUID)).addAllBodyParts(set).com_lunarclient_apollo_limb_v1_ResetBodyPartMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetBodyPartMessage));
    }

    private com.lunarclient.apollo.limb.v1.ArmorPiece toProtobuf(ArmorPiece armorPiece) {
        return com.lunarclient.apollo.limb.v1.ArmorPiece.forNumber(armorPiece.ordinal() + 1);
    }

    private com.lunarclient.apollo.limb.v1.BodyPart toProtobuf(BodyPart bodyPart) {
        return com.lunarclient.apollo.limb.v1.BodyPart.forNumber(bodyPart.ordinal() + 1);
    }
}

