/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class RadioProto {
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_RadioTrack_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_RadioTrack_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_RadioStation_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_RadioStation_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_RadioInfo_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_RadioInfo_fieldAccessorTable;
    static private Descriptors.FileDescriptor descriptor;

    private RadioProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        RadioProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n!lunarclient/common/v1/radio.proto\u0012\u0015lunarclient.common.v1\"\u00b2\u0001\n\nRadioTrack\u0012\u0014\n\u0005title\u0018\u0001 \u0001(\tR\u0005title\u0012!\n\fartist_names\u0018\u0002 \u0003(\tR\u000bartistNames\u0012\u001a\n\bduration\u0018\u0003 \u0001(\u0005R\bduration\u0012\u001a\n\bprogress\u0018\u0004 \u0001(\u0005R\bprogress\u0012\u0016\n\u0006paused\u0018\u0005 \u0001(\bR\u0006paused\u0012\u001b\n\timage_url\u0018\u0006 \u0001(\tR\bimageUrl\"\u0080\u0001\n\fRadioStation\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012 \n\u000bdescription\u0018\u0002 \u0001(\tR\u000bdescription\u0012\u001d\n\nstation_id\u0018\u0003 \u0001(\tR\tstationId\u0012\u001b\n\timage_url\u0018\u0004 \u0001(\tR\bimageUrl\"\u0083\u0001\n\tRadioInfo\u00127\n\u0005track\u0018\u0001 \u0001(\u000b2!.lunarclient.common.v1.RadioTrackR\u0005track\u0012=\n\u0007station\u0018\u0002 \u0001(\u000b2#.lunarclient.common.v1.RadioStationR\u0007stationB\u009d\u0001\n\u0019com.lunarclient.common.v1B\nRadioProtoP\u0001\u00a2\u0002\u0003LCX\u00aa\u0002\u0015Lunarclient.Common.V1\u00ca\u0002\u0015Lunarclient\\Common\\V1\u00e2\u0002!Lunarclient\\Common\\V1\\GPBMetadata\u00ea\u0002\u0017Lunarclient::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_common_v1_RadioTrack_descriptor = RadioProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_common_v1_RadioTrack_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_RadioTrack_descriptor, new String[]{"Title", "ArtistNames", "Duration", "Progress", "Paused", "ImageUrl"});
        internal_static_lunarclient_common_v1_RadioStation_descriptor = RadioProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_common_v1_RadioStation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_RadioStation_descriptor, new String[]{"Name", "Description", "StationId", "ImageUrl"});
        internal_static_lunarclient_common_v1_RadioInfo_descriptor = RadioProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_common_v1_RadioInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_RadioInfo_descriptor, new String[]{"Track", "Station"});
    }
}

