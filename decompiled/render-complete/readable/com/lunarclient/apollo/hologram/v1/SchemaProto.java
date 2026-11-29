/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.hologram.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.ComponentProto;
import com.lunarclient.apollo.common.v1.LocationProto;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_hologram_v1_RemoveHologramMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_hologram_v1_RemoveHologramMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_hologram_v1_ResetHologramsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_hologram_v1_ResetHologramsMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n+lunarclient/apollo/hologram/v1/schema.proto\u0012\u001elunarclient.apollo.hologram.v1\u001a,lunarclient/apollo/common/v1/component.proto\u001a+lunarclient/apollo/common/v1/location.proto\"\u00d9\u0002\n\u0016DisplayHologramMessage\u0012\u000e\n\u0002id\u0018\u0001 \u0001(\tR\u0002id\u0012B\n\blocation\u0018\u0002 \u0001(\u000b2&.lunarclient.apollo.common.v1.LocationR\blocation\u0012A\n\u0005lines\u0018\u0003 \u0003(\u000b2'.lunarclient.apollo.common.v1.ComponentB\u0002\u0018\u0001R\u0005lines\u0012,\n\u0012show_through_walls\u0018\u0004 \u0001(\bR\u0010showThroughWalls\u0012\u001f\n\u000bshow_shadow\u0018\u0005 \u0001(\bR\nshowShadow\u0012'\n\u000fshow_background\u0018\u0006 \u0001(\bR\u000eshowBackground\u00120\n\u0014adventure_json_lines\u0018\u0007 \u0003(\tR\u0012adventureJsonLines\"'\n\u0015RemoveHologramMessage\u0012\u000e\n\u0002id\u0018\u0001 \u0001(\tR\u0002id\"\u0017\n\u0015ResetHologramsMessageB\u00cc\u0001\n\"com.lunarclient.apollo.hologram.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAH\u00aa\u0002\u001eLunarclient.Apollo.Hologram.V1\u00ca\u0002\u001eLunarclient\\Apollo\\Hologram\\V1\u00e2\u0002*Lunarclient\\Apollo\\Hologram\\V1\\GPBMetadata\u00ea\u0002!Lunarclient::Apollo::Hologram::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{ComponentProto.getDescriptor(), LocationProto.getDescriptor()});
        internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_descriptor, new String[]{"Id", "Location", "Lines", "ShowThroughWalls", "ShowShadow", "ShowBackground", "AdventureJsonLines"});
        internal_static_lunarclient_apollo_hologram_v1_RemoveHologramMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_hologram_v1_RemoveHologramMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_hologram_v1_RemoveHologramMessage_descriptor, new String[]{"Id"});
        internal_static_lunarclient_apollo_hologram_v1_ResetHologramsMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_apollo_hologram_v1_ResetHologramsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_hologram_v1_ResetHologramsMessage_descriptor, new String[0]);
        ComponentProto.getDescriptor();
        LocationProto.getDescriptor();
    }
}

