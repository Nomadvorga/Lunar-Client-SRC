/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.UuidProto;
import com.lunarclient.apollo.evnt.v1.CharacterProto;

public final class CosmeticsProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterSuitResourcesMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterSuitResourcesMessage_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private CosmeticsProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        CosmeticsProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n*lunarclient/apollo/evnt/v1/cosmetics.proto\u0012\u001alunarclient.apollo.evnt.v1\u001a'lunarclient/apollo/common/v1/uuid.proto\u001a*lunarclient/apollo/evnt/v1/character.proto\"\u00a2\u0002\n OverrideCosmeticResourcesMessage\u0012C\n\u000bplayer_uuid\u0018\u0001 \u0001(\u000b2\".lunarclient.apollo.common.v1.UuidR\nplayerUuid\u0012P\n\u000echaracter_type\u0018\u0002 \u0001(\u000e2).lunarclient.apollo.evnt.v1.CharacterTypeR\rcharacterType\u0012\u001d\n\nmodel_path\u0018\u0003 \u0001(\tR\tmodelPath\u0012%\n\u000eanimation_path\u0018\u0004 \u0001(\tR\ranimationPath\u0012!\n\ftexture_path\u0018\u0005 \u0001(\tR\u000btexturePath\"r\n\u0016UpdateCosmeticsMessage\u0012'\n\u000fmodel_locations\u0018\u0001 \u0003(\tR\u000emodelLocations\u0012/\n\u0013animation_locations\u0018\u0002 \u0003(\tR\u0012animationLocations\"\u0098\u0001\n%OverrideCharacterSuitResourcesMessage\u0012P\n\u000echaracter_type\u0018\u0001 \u0001(\u000e2).lunarclient.apollo.evnt.v1.CharacterTypeR\rcharacterType\u0012\u001d\n\nsuit_names\u0018\u0002 \u0003(\tR\tsuitNamesB\u00bb\u0001\n\u001ecom.lunarclient.apollo.evnt.v1B\u000eCosmeticsProtoP\u0001\u00a2\u0002\u0003LAE\u00aa\u0002\u001aLunarclient.Apollo.Evnt.V1\u00ca\u0002\u001aLunarclient\\Apollo\\Evnt\\V1\u00e2\u0002&Lunarclient\\Apollo\\Evnt\\V1\\GPBMetadata\u00ea\u0002\u001dLunarclient::Apollo::Evnt::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{UuidProto.getDescriptor(), CharacterProto.getDescriptor()});
        internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_descriptor = CosmeticsProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_descriptor, new String[]{"PlayerUuid", "CharacterType", "ModelPath", "AnimationPath", "TexturePath"});
        internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_descriptor = CosmeticsProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_descriptor, new String[]{"ModelLocations", "AnimationLocations"});
        internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterSuitResourcesMessage_descriptor = CosmeticsProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterSuitResourcesMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterSuitResourcesMessage_descriptor, new String[]{"CharacterType", "SuitNames"});
        UuidProto.getDescriptor();
        CharacterProto.getDescriptor();
    }
}

