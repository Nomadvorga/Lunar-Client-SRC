/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class UuidProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_common_v1_Uuid_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_common_v1_Uuid_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private UuidProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        UuidProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n'lunarclient/apollo/common/v1/uuid.proto\u0012\u001clunarclient.apollo.common.v1\"4\n\u0004Uuid\u0012\u0016\n\u0006high64\u0018\u0001 \u0001(\u0006R\u0006high64\u0012\u0014\n\u0005low64\u0018\u0002 \u0001(\u0006R\u0005low64B\u00c0\u0001\n com.lunarclient.apollo.common.v1B\tUuidProtoP\u0001\u00a2\u0002\u0003LAC\u00aa\u0002\u001cLunarclient.Apollo.Common.V1\u00ca\u0002\u001cLunarclient\\Apollo\\Common\\V1\u00e2\u0002(Lunarclient\\Apollo\\Common\\V1\\GPBMetadata\u00ea\u0002\u001fLunarclient::Apollo::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_common_v1_Uuid_descriptor = UuidProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_common_v1_Uuid_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_common_v1_Uuid_descriptor, new String[]{"High64", "Low64"});
    }
}

