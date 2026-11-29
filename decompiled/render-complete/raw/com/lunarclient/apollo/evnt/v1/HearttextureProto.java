/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class HearttextureProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_evnt_v1_ResetHeartTextureMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_evnt_v1_ResetHeartTextureMessage_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private HearttextureProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        HearttextureProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n-lunarclient/apollo/evnt/v1/hearttexture.proto\u0012\u001alunarclient.apollo.evnt.v1\"X\n\u001bOverrideHeartTextureMessage\u0012\u001d\n\nlocation_x\u0018\u0001 \u0001(\u0005R\tlocationX\u0012\u001a\n\bhardcore\u0018\u0002 \u0001(\bR\bhardcore\"\u001a\n\u0018ResetHeartTextureMessageB\u00be\u0001\n\u001ecom.lunarclient.apollo.evnt.v1B\u0011HearttextureProtoP\u0001\u00a2\u0002\u0003LAE\u00aa\u0002\u001aLunarclient.Apollo.Evnt.V1\u00ca\u0002\u001aLunarclient\\Apollo\\Evnt\\V1\u00e2\u0002&Lunarclient\\Apollo\\Evnt\\V1\\GPBMetadata\u00ea\u0002\u001dLunarclient::Apollo::Evnt::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_descriptor = HearttextureProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_descriptor, new String[]{"LocationX", "Hardcore"});
        internal_static_lunarclient_apollo_evnt_v1_ResetHeartTextureMessage_descriptor = HearttextureProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_evnt_v1_ResetHeartTextureMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_evnt_v1_ResetHeartTextureMessage_descriptor, new String[0]);
    }
}

