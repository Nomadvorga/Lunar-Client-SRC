/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class PositionProto {
    static final Descriptors.Descriptor internal_static_lunarclient_common_v1_GlobalPos_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_GlobalPos_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_common_v1_Vector3i_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_Vector3i_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_common_v1_Vector2i_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_Vector2i_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_common_v1_Vector3f_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_Vector3f_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private PositionProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        PositionProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n$lunarclient/common/v1/position.proto\u0012\u0015lunarclient.common.v1\"S\n\tGlobalPos\u0012\u001c\n\tdimension\u0018\u0001 \u0001(\tR\tdimension\u0012\f\n\u0001x\u0018\u0002 \u0001(\u0005R\u0001x\u0012\f\n\u0001y\u0018\u0003 \u0001(\u0005R\u0001y\u0012\f\n\u0001z\u0018\u0004 \u0001(\u0005R\u0001z\"4\n\bVector3i\u0012\f\n\u0001x\u0018\u0001 \u0001(\u0005R\u0001x\u0012\f\n\u0001y\u0018\u0002 \u0001(\u0005R\u0001y\u0012\f\n\u0001z\u0018\u0003 \u0001(\u0005R\u0001z\"&\n\bVector2i\u0012\f\n\u0001x\u0018\u0001 \u0001(\u0005R\u0001x\u0012\f\n\u0001z\u0018\u0003 \u0001(\u0005R\u0001z\"4\n\bVector3f\u0012\f\n\u0001x\u0018\u0001 \u0001(\u0002R\u0001x\u0012\f\n\u0001y\u0018\u0002 \u0001(\u0002R\u0001y\u0012\f\n\u0001z\u0018\u0003 \u0001(\u0002R\u0001z*\u009e\u0001\n\tDirection\u0012\u0019\n\u0015DIRECTION_UNSPECIFIED\u0010\u0000\u0012\u0012\n\u000eDIRECTION_DOWN\u0010\u0001\u0012\u0010\n\fDIRECTION_UP\u0010\u0002\u0012\u0013\n\u000fDIRECTION_NORTH\u0010\u0003\u0012\u0013\n\u000fDIRECTION_SOUTH\u0010\u0004\u0012\u0012\n\u000eDIRECTION_WEST\u0010\u0005\u0012\u0012\n\u000eDIRECTION_EAST\u0010\u0006B\u00a0\u0001\n\u0019com.lunarclient.common.v1B\rPositionProtoP\u0001\u00a2\u0002\u0003LCX\u00aa\u0002\u0015Lunarclient.Common.V1\u00ca\u0002\u0015Lunarclient\\Common\\V1\u00e2\u0002!Lunarclient\\Common\\V1\\GPBMetadata\u00ea\u0002\u0017Lunarclient::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_common_v1_GlobalPos_descriptor = PositionProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_common_v1_GlobalPos_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_GlobalPos_descriptor, new String[]{"Dimension", "X", "Y", "Z"});
        internal_static_lunarclient_common_v1_Vector3i_descriptor = PositionProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_common_v1_Vector3i_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_Vector3i_descriptor, new String[]{"X", "Y", "Z"});
        internal_static_lunarclient_common_v1_Vector2i_descriptor = PositionProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_common_v1_Vector2i_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_Vector2i_descriptor, new String[]{"X", "Z"});
        internal_static_lunarclient_common_v1_Vector3f_descriptor = PositionProto.getDescriptor().getMessageTypes().get(3);
        internal_static_lunarclient_common_v1_Vector3f_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_Vector3f_descriptor, new String[]{"X", "Y", "Z"});
    }
}

