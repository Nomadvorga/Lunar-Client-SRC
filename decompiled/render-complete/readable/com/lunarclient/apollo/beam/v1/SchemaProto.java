/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.beam.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.ColorProto;
import com.lunarclient.apollo.common.v1.LocationProto;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_beam_v1_RemoveBeaconBeamMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_beam_v1_RemoveBeaconBeamMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_beam_v1_ResetBeaconBeamsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_beam_v1_ResetBeaconBeamsMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n'lunarclient/apollo/beam/v1/schema.proto\u0012\u001alunarclient.apollo.beam.v1\u001a(lunarclient/apollo/common/v1/color.proto\u001a+lunarclient/apollo/common/v1/location.proto\"\u00ae\u0001\n\u0018DisplayBeaconBeamMessage\u0012\u000e\n\u0002id\u0018\u0001 \u0001(\tR\u0002id\u00129\n\u0005color\u0018\u0002 \u0001(\u000b2#.lunarclient.apollo.common.v1.ColorR\u0005color\u0012G\n\blocation\u0018\u0003 \u0001(\u000b2+.lunarclient.apollo.common.v1.BlockLocationR\blocation\")\n\u0017RemoveBeaconBeamMessage\u0012\u000e\n\u0002id\u0018\u0001 \u0001(\tR\u0002id\"\u0019\n\u0017ResetBeaconBeamsMessageB\u00b8\u0001\n\u001ecom.lunarclient.apollo.beam.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAB\u00aa\u0002\u001aLunarclient.Apollo.Beam.V1\u00ca\u0002\u001aLunarclient\\Apollo\\Beam\\V1\u00e2\u0002&Lunarclient\\Apollo\\Beam\\V1\\GPBMetadata\u00ea\u0002\u001dLunarclient::Apollo::Beam::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{ColorProto.getDescriptor(), LocationProto.getDescriptor()});
        internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_descriptor, new String[]{"Id", "Color", "Location"});
        internal_static_lunarclient_apollo_beam_v1_RemoveBeaconBeamMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_beam_v1_RemoveBeaconBeamMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_beam_v1_RemoveBeaconBeamMessage_descriptor, new String[]{"Id"});
        internal_static_lunarclient_apollo_beam_v1_ResetBeaconBeamsMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_apollo_beam_v1_ResetBeaconBeamsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_beam_v1_ResetBeaconBeamsMessage_descriptor, new String[0]);
        ColorProto.getDescriptor();
        LocationProto.getDescriptor();
    }
}

