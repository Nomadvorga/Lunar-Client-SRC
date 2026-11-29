/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class ModpackProto {
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_PlayerModpack_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_PlayerModpack_fieldAccessorTable;
    static private Descriptors.FileDescriptor descriptor;

    private ModpackProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        ModpackProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n#lunarclient/common/v1/modpack.proto\u0012\u0015lunarclient.common.v1\"\u00e2\u0001\n\rPlayerModpack\u0012\u001f\n\u000bmodrinth_id\u0018\u0001 \u0001(\tR\nmodrinthId\u0012\u0012\n\u0004name\u0018\u0002 \u0001(\tR\u0004name\u0012\u0019\n\bicon_url\u0018\u0003 \u0001(\tR\u0007iconUrl\u0012.\n\u0013modrinth_version_id\u0018\u0004 \u0001(\tR\u0011modrinthVersionId\u0012#\n\rcurseforge_id\u0018\u0005 \u0001(\tR\fcurseforgeId\u0012,\n\u0012curseforge_file_id\u0018\u0006 \u0001(\tR\u0010curseforgeFileIdB\u009f\u0001\n\u0019com.lunarclient.common.v1B\fModpackProtoP\u0001\u00a2\u0002\u0003LCX\u00aa\u0002\u0015Lunarclient.Common.V1\u00ca\u0002\u0015Lunarclient\\Common\\V1\u00e2\u0002!Lunarclient\\Common\\V1\\GPBMetadata\u00ea\u0002\u0017Lunarclient::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_common_v1_PlayerModpack_descriptor = ModpackProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_common_v1_PlayerModpack_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_PlayerModpack_descriptor, new String[]{"ModrinthId", "Name", "IconUrl", "ModrinthVersionId", "CurseforgeId", "CurseforgeFileId"});
    }
}

