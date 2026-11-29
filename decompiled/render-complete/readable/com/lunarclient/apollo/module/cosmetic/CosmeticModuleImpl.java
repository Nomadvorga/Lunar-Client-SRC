/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.cosmetic;

import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import com.lunarclient.apollo.cosmetic.v1.Cosmetic;
import com.lunarclient.apollo.cosmetic.v1.DisplaySprayMessage;
import com.lunarclient.apollo.cosmetic.v1.EquipNpcCosmeticsMessage;
import com.lunarclient.apollo.cosmetic.v1.RemoveSprayMessage;
import com.lunarclient.apollo.cosmetic.v1.ResetNpcCosmeticsMessage;
import com.lunarclient.apollo.cosmetic.v1.ResetSpraysMessage;
import com.lunarclient.apollo.cosmetic.v1.UnequipNpcCosmeticsMessage;
import com.lunarclient.apollo.module.cosmetic.Cosmetic;
import com.lunarclient.apollo.module.cosmetic.CosmeticModule;
import com.lunarclient.apollo.module.cosmetic.Spray;
import com.lunarclient.apollo.module.cosmetic.options.BodyOptions;
import com.lunarclient.apollo.module.cosmetic.options.CloakOptions;
import com.lunarclient.apollo.module.cosmetic.options.CosmeticOptions;
import com.lunarclient.apollo.module.cosmetic.options.HatOptions;
import com.lunarclient.apollo.module.cosmetic.options.PetOptions;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.util.Ranges;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public final class CosmeticModuleImpl
extends CosmeticModule {
    public CosmeticModuleImpl() {
        super();
    }

    @Override
    public void equipNpcCosmetics(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull List<Cosmetic> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("npcUuid is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("cosmetics is marked non-null but is null");
        }
        List list2 = list.stream().map(this::toProtobuf).collect(Collectors.toList());
        EquipNpcCosmeticsMessage equipNpcCosmeticsMessage = EquipNpcCosmeticsMessage.newBuilder().setNpcUuid(NetworkTypes.toProtobuf(uUID)).addAllCosmetics(list2).com_lunarclient_apollo_cosmetic_v1_EquipNpcCosmeticsMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(equipNpcCosmeticsMessage));
    }

    @Override
    public void unequipNpcCosmetics(@NonNull Recipients recipients2, @NonNull UUID uUID, @NonNull List<Integer> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("npcUuid is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("cosmeticIds is marked non-null but is null");
        }
        List list2 = list.stream().map(n -> Ranges.checkStrictlyPositive(n, "Cosmetic#id")).collect(Collectors.toList());
        UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage = UnequipNpcCosmeticsMessage.newBuilder().setNpcUuid(NetworkTypes.toProtobuf(uUID)).addAllCosmeticIds(list2).com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(unequipNpcCosmeticsMessage));
    }

    @Override
    public void resetNpcCosmetics(@NonNull Recipients recipients2, @NonNull UUID uUID) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (uUID == null) {
            throw new NullPointerException("npcUuid is marked non-null but is null");
        }
        ResetNpcCosmeticsMessage resetNpcCosmeticsMessage = ResetNpcCosmeticsMessage.newBuilder().setNpcUuid(NetworkTypes.toProtobuf(uUID)).com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetNpcCosmeticsMessage));
    }

    @Override
    public void displaySpray(@NonNull Recipients recipients2, @NonNull Spray spray) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (spray == null) {
            throw new NullPointerException("spray is marked non-null but is null");
        }
        DisplaySprayMessage displaySprayMessage = DisplaySprayMessage.newBuilder().setSprayId(Ranges.checkStrictlyPositive(spray.getSprayId(), "Spray#sprayId")).setLocation(NetworkTypes.toProtobuf(spray.getLocation())).setFacing(NetworkTypes.toProtobuf(spray.getFacing())).setRotation(spray.getRotation()).setDuration(NetworkTypes.toProtobuf(spray.getDuration())).com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displaySprayMessage));
    }

    @Override
    public void removeSpray(@NonNull Recipients recipients2, int n) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        RemoveSprayMessage removeSprayMessage = RemoveSprayMessage.newBuilder().setSprayId(Ranges.checkStrictlyPositive(n, "Spray#sprayId")).com_lunarclient_apollo_cosmetic_v1_RemoveSprayMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeSprayMessage));
    }

    @Override
    public void removeSpray(@NonNull Recipients recipients2, int n, @Nullable ApolloBlockLocation apolloBlockLocation) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        RemoveSprayMessage.Builder builder = RemoveSprayMessage.newBuilder().setSprayId(Ranges.checkStrictlyPositive(n, "Spray#sprayId"));
        if (apolloBlockLocation != null) {
            builder.setLocation(NetworkTypes.toProtobuf(apolloBlockLocation));
        }
        RemoveSprayMessage removeSprayMessage = builder.com_lunarclient_apollo_cosmetic_v1_RemoveSprayMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeSprayMessage));
    }

    @Override
    public void resetSprays(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetSpraysMessage resetSpraysMessage = ResetSpraysMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetSpraysMessage));
    }

    private com.lunarclient.apollo.cosmetic.v1.Cosmetic toProtobuf(Cosmetic cosmetic) {
        Cosmetic.Builder builder = com.lunarclient.apollo.cosmetic.v1.Cosmetic.newBuilder().setId(Ranges.checkStrictlyPositive(cosmetic.getId(), "Cosmetic#id"));
        CosmeticOptions cosmeticOptions = cosmetic.getOptions();
        if (cosmeticOptions == null) {
            return builder.com_lunarclient_apollo_cosmetic_v1_Cosmetic_build();
        }
        if (cosmeticOptions instanceof HatOptions) {
            HatOptions hatOptions = (HatOptions)cosmeticOptions;
            builder.setHatOptions(com.lunarclient.apollo.cosmetic.v1.HatOptions.newBuilder().setShowOverHelmet(hatOptions.isShowOverHelmet()).setShowOverSkinLayer(hatOptions.isShowOverSkinLayer()).setHeightOffset(hatOptions.getHeightOffset()).com_lunarclient_apollo_cosmetic_v1_HatOptions_build());
        } else if (cosmeticOptions instanceof CloakOptions) {
            CloakOptions cloakOptions = (CloakOptions)cosmeticOptions;
            builder.setCloakOptions(com.lunarclient.apollo.cosmetic.v1.CloakOptions.newBuilder().setUseClothPhysics(cloakOptions.isUseClothPhysics()).com_lunarclient_apollo_cosmetic_v1_CloakOptions_build());
        } else if (cosmeticOptions instanceof PetOptions) {
            PetOptions petOptions = (PetOptions)cosmeticOptions;
            builder.setPetOptions(com.lunarclient.apollo.cosmetic.v1.PetOptions.newBuilder().setFlipShoulder(petOptions.isFlipShoulder()).com_lunarclient_apollo_cosmetic_v1_PetOptions_build());
        } else if (cosmeticOptions instanceof BodyOptions) {
            BodyOptions bodyOptions = (BodyOptions)cosmeticOptions;
            builder.setBodyOptions(com.lunarclient.apollo.cosmetic.v1.BodyOptions.newBuilder().setShowOverChestplate(bodyOptions.isShowOverChestplate()).setShowOverLeggings(bodyOptions.isShowOverLeggings()).setShowOverBoots(bodyOptions.isShowOverBoots()).com_lunarclient_apollo_cosmetic_v1_BodyOptions_build());
        }
        return builder.com_lunarclient_apollo_cosmetic_v1_Cosmetic_build();
    }
}

