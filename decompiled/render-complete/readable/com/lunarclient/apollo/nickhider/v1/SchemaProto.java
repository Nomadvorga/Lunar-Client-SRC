/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.nickhider.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_nickhider_v1_OverrideNickHiderMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_nickhider_v1_OverrideNickHiderMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_nickhider_v1_ResetNickHiderMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_nickhider_v1_ResetNickHiderMessage_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private SchemaProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        SchemaProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n,lunarclient/apollo/nickhider/v1/schema.proto\u0012\u001flunarclient.apollo.nickhider.v1\".\n\u0018OverrideNickHiderMessage\u0012\u0012\n\u0004nick\u0018\u0001 \u0001(\tR\u0004nick\"\u0017\n\u0015ResetNickHiderMessageB\u00d1\u0001\n#com.lunarclient.apollo.nickhider.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAN\u00aa\u0002\u001fLunarclient.Apollo.Nickhider.V1\u00ca\u0002\u001fLunarclient\\Apollo\\Nickhider\\V1\u00e2\u0002+Lunarclient\\Apollo\\Nickhider\\V1\\GPBMetadata\u00ea\u0002\"Lunarclient::Apollo::Nickhider::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_nickhider_v1_OverrideNickHiderMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_nickhider_v1_OverrideNickHiderMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_nickhider_v1_OverrideNickHiderMessage_descriptor, new String[]{"Nick"});
        internal_static_lunarclient_apollo_nickhider_v1_ResetNickHiderMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_nickhider_v1_ResetNickHiderMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_nickhider_v1_ResetNickHiderMessage_descriptor, new String[0]);
    }
}

