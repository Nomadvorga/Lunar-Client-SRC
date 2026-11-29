/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.TimestampProto;

public final class PacketProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private PacketProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        PacketProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n3lunarclient/apollo/packetenrichment/v1/packet.proto\u0012&lunarclient.apollo.packetenrichment.v1\u001a\u001fgoogle/protobuf/timestamp.proto\"W\n\nPacketInfo\u0012I\n\u0012instantiation_time\u0018\u0001 \u0001(\u000b2\u001a.google.protobuf.TimestampR\u0011instantiationTimeB\u00f4\u0001\n*com.lunarclient.apollo.packetenrichment.v1B\u000bPacketProtoP\u0001\u00a2\u0002\u0003LAP\u00aa\u0002&Lunarclient.Apollo.Packetenrichment.V1\u00ca\u0002&Lunarclient\\Apollo\\Packetenrichment\\V1\u00e2\u00022Lunarclient\\Apollo\\Packetenrichment\\V1\\GPBMetadata\u00ea\u0002)Lunarclient::Apollo::Packetenrichment::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{TimestampProto.getDescriptor()});
        internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_descriptor = PacketProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_descriptor, new String[]{"InstantiationTime"});
        TimestampProto.getDescriptor();
    }
}

