/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.waypoint.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.ColorProto;
import com.lunarclient.apollo.common.v1.LocationProto;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_waypoint_v1_ResetWaypointsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_waypoint_v1_ResetWaypointsMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n+lunarclient/apollo/waypoint/v1/schema.proto\u0012\u001elunarclient.apollo.waypoint.v1\u001a(lunarclient/apollo/common/v1/color.proto\u001a+lunarclient/apollo/common/v1/location.proto\"\u00f1\u0001\n\u0016DisplayWaypointMessage\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012G\n\blocation\u0018\u0002 \u0001(\u000b2+.lunarclient.apollo.common.v1.BlockLocationR\blocation\u00129\n\u0005color\u0018\u0003 \u0001(\u000b2#.lunarclient.apollo.common.v1.ColorR\u0005color\u0012'\n\u000fprevent_removal\u0018\u0004 \u0001(\bR\u000epreventRemoval\u0012\u0016\n\u0006hidden\u0018\u0005 \u0001(\bR\u0006hidden\"+\n\u0015RemoveWaypointMessage\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\"\u0017\n\u0015ResetWaypointsMessageB\u00cc\u0001\n\"com.lunarclient.apollo.waypoint.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAW\u00aa\u0002\u001eLunarclient.Apollo.Waypoint.V1\u00ca\u0002\u001eLunarclient\\Apollo\\Waypoint\\V1\u00e2\u0002*Lunarclient\\Apollo\\Waypoint\\V1\\GPBMetadata\u00ea\u0002!Lunarclient::Apollo::Waypoint::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{ColorProto.getDescriptor(), LocationProto.getDescriptor()});
        internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_descriptor, new String[]{"Name", "Location", "Color", "PreventRemoval", "Hidden"});
        internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_descriptor, new String[]{"Name"});
        internal_static_lunarclient_apollo_waypoint_v1_ResetWaypointsMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_apollo_waypoint_v1_ResetWaypointsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_waypoint_v1_ResetWaypointsMessage_descriptor, new String[0]);
        ColorProto.getDescriptor();
        LocationProto.getDescriptor();
    }
}

