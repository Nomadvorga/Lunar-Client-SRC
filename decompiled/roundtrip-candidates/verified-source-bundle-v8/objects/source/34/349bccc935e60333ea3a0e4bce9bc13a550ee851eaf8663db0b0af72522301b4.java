/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.nametag.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.ComponentProto;
import com.lunarclient.apollo.common.v1.UuidProto;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_nametag_v1_ResetNametagMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_nametag_v1_ResetNametagMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_nametag_v1_ResetNametagsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_nametag_v1_ResetNametagsMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n*lunarclient/apollo/nametag/v1/schema.proto\u0012\u001dlunarclient.apollo.nametag.v1\u001a,lunarclient/apollo/common/v1/component.proto\u001a'lunarclient/apollo/common/v1/uuid.proto\"\u00d2\u0001\n\u0016OverrideNametagMessage\u0012C\n\u000bplayer_uuid\u0018\u0001 \u0001(\u000b2\".lunarclient.apollo.common.v1.UuidR\nplayerUuid\u0012A\n\u0005lines\u0018\u0002 \u0003(\u000b2'.lunarclient.apollo.common.v1.ComponentB\u0002\u0018\u0001R\u0005lines\u00120\n\u0014adventure_json_lines\u0018\u0003 \u0003(\tR\u0012adventureJsonLines\"Z\n\u0013ResetNametagMessage\u0012C\n\u000bplayer_uuid\u0018\u0001 \u0001(\u000b2\".lunarclient.apollo.common.v1.UuidR\nplayerUuid\"\u0016\n\u0014ResetNametagsMessageB\u00c7\u0001\n!com.lunarclient.apollo.nametag.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAN\u00aa\u0002\u001dLunarclient.Apollo.Nametag.V1\u00ca\u0002\u001dLunarclient\\Apollo\\Nametag\\V1\u00e2\u0002)Lunarclient\\Apollo\\Nametag\\V1\\GPBMetadata\u00ea\u0002 Lunarclient::Apollo::Nametag::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{ComponentProto.getDescriptor(), UuidProto.getDescriptor()});
        internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_descriptor, new String[]{"PlayerUuid", "Lines", "AdventureJsonLines"});
        internal_static_lunarclient_apollo_nametag_v1_ResetNametagMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_nametag_v1_ResetNametagMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_nametag_v1_ResetNametagMessage_descriptor, new String[]{"PlayerUuid"});
        internal_static_lunarclient_apollo_nametag_v1_ResetNametagsMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_apollo_nametag_v1_ResetNametagsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_nametag_v1_ResetNametagsMessage_descriptor, new String[0]);
        ComponentProto.getDescriptor();
        UuidProto.getDescriptor();
    }
}

