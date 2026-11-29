/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class SoundProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_common_v1_Sound_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_common_v1_Sound_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private SoundProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        SoundProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n(lunarclient/apollo/common/v1/sound.proto\u0012\u001clunarclient.apollo.common.v1\"J\n\u001bSimpleResourceLocationSound\u0012+\n\u0011resource_location\u0018\u0001 \u0001(\tR\u0010resourceLocation\"\u008a\u0001\n\u0005Sound\u0012u\n\u0018simple_resource_location\u0018\u0001 \u0001(\u000b29.lunarclient.apollo.common.v1.SimpleResourceLocationSoundH\u0000R\u0016simpleResourceLocationB\n\n\bcontentsB\u00c1\u0001\n com.lunarclient.apollo.common.v1B\nSoundProtoP\u0001\u00a2\u0002\u0003LAC\u00aa\u0002\u001cLunarclient.Apollo.Common.V1\u00ca\u0002\u001cLunarclient\\Apollo\\Common\\V1\u00e2\u0002(Lunarclient\\Apollo\\Common\\V1\\GPBMetadata\u00ea\u0002\u001fLunarclient::Apollo::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_descriptor = SoundProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_descriptor, new String[]{"ResourceLocation"});
        internal_static_lunarclient_apollo_common_v1_Sound_descriptor = SoundProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_common_v1_Sound_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_common_v1_Sound_descriptor, new String[]{"SimpleResourceLocation", "Contents"});
    }
}

