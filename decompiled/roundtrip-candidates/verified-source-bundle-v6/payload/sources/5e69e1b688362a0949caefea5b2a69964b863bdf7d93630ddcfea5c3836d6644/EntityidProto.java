/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.UuidProto;

public final class EntityidProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_common_v1_EntityId_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_common_v1_EntityId_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private EntityidProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        EntityidProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n+lunarclient/apollo/common/v1/entityid.proto\u0012\u001clunarclient.apollo.common.v1\u001a'lunarclient/apollo/common/v1/uuid.proto\"l\n\bEntityId\u0012\u001b\n\tentity_id\u0018\u0001 \u0001(\u0005R\bentityId\u0012C\n\u000bentity_uuid\u0018\u0002 \u0001(\u000b2\".lunarclient.apollo.common.v1.UuidR\nentityUuidB\u00c4\u0001\n com.lunarclient.apollo.common.v1B\rEntityidProtoP\u0001\u00a2\u0002\u0003LAC\u00aa\u0002\u001cLunarclient.Apollo.Common.V1\u00ca\u0002\u001cLunarclient\\Apollo\\Common\\V1\u00e2\u0002(Lunarclient\\Apollo\\Common\\V1\\GPBMetadata\u00ea\u0002\u001fLunarclient::Apollo::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{UuidProto.getDescriptor()});
        internal_static_lunarclient_apollo_common_v1_EntityId_descriptor = EntityidProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_common_v1_EntityId_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_common_v1_EntityId_descriptor, new String[]{"EntityId", "EntityUuid"});
        UuidProto.getDescriptor();
    }
}

