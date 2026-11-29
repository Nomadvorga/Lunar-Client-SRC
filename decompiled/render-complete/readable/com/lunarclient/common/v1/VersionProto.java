/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class VersionProto {
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_MinecraftVersion_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_MinecraftVersion_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_LauncherVersion_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_LauncherVersion_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_LunarClientVersion_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_LunarClientVersion_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_LunarClientUiVersion_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_LunarClientUiVersion_fieldAccessorTable;
    static private Descriptors.FileDescriptor descriptor;

    private VersionProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        VersionProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n#lunarclient/common/v1/version.proto\u0012\u0015lunarclient.common.v1\"\u00dd\u0002\n\u0010MinecraftVersion\u0012\u0012\n\u0004enum\u0018\u0001 \u0001(\tR\u0004enum\u0012P\n\u0004type\u0018\u0002 \u0001(\u000e2<.lunarclient.common.v1.MinecraftVersion.MinecraftVersionTypeR\u0004type\u0012\u000e\n\u0002id\u0018\u0003 \u0001(\tR\u0002id\"\u00d2\u0001\n\u0014MinecraftVersionType\u0012&\n\"MINECRAFT_VERSION_TYPE_UNSPECIFIED\u0010\u0000\u0012\"\n\u001eMINECRAFT_VERSION_TYPE_RELEASE\u0010\u0001\u0012#\n\u001fMINECRAFT_VERSION_TYPE_SNAPSHOT\u0010\u0002\u0012#\n\u001fMINECRAFT_VERSION_TYPE_OLD_BETA\u0010\u0003\u0012$\n MINECRAFT_VERSION_TYPE_OLD_ALPHA\u0010\u0004\")\n\u000fLauncherVersion\u0012\u0016\n\u0006semver\u0018\u0001 \u0001(\tR\u0006semver\"j\n\u0012LunarClientVersion\u0012\u001d\n\ngit_branch\u0018\u0001 \u0001(\tR\tgitBranch\u0012\u001d\n\ngit_commit\u0018\u0002 \u0001(\tR\tgitCommit\u0012\u0016\n\u0006semver\u0018\u0003 \u0001(\tR\u0006semver\"T\n\u0014LunarClientUiVersion\u0012\u001d\n\ngit_branch\u0018\u0001 \u0001(\tR\tgitBranch\u0012\u001d\n\ngit_commit\u0018\u0002 \u0001(\tR\tgitCommitB\u009f\u0001\n\u0019com.lunarclient.common.v1B\fVersionProtoP\u0001\u00a2\u0002\u0003LCX\u00aa\u0002\u0015Lunarclient.Common.V1\u00ca\u0002\u0015Lunarclient\\Common\\V1\u00e2\u0002!Lunarclient\\Common\\V1\\GPBMetadata\u00ea\u0002\u0017Lunarclient::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_common_v1_MinecraftVersion_descriptor = VersionProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_common_v1_MinecraftVersion_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_MinecraftVersion_descriptor, new String[]{"Enum", "Type", "Id"});
        internal_static_lunarclient_common_v1_LauncherVersion_descriptor = VersionProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_common_v1_LauncherVersion_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_LauncherVersion_descriptor, new String[]{"Semver"});
        internal_static_lunarclient_common_v1_LunarClientVersion_descriptor = VersionProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_common_v1_LunarClientVersion_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_LunarClientVersion_descriptor, new String[]{"GitBranch", "GitCommit", "Semver"});
        internal_static_lunarclient_common_v1_LunarClientUiVersion_descriptor = VersionProto.getDescriptor().getMessageTypes().get(3);
        internal_static_lunarclient_common_v1_LunarClientUiVersion_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_LunarClientUiVersion_descriptor, new String[]{"GitBranch", "GitCommit"});
    }
}

