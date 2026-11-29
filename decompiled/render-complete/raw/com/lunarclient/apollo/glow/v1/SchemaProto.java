/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.glow.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.ColorProto;
import com.lunarclient.apollo.common.v1.UuidProto;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectsMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n'lunarclient/apollo/glow/v1/schema.proto\u0012\u001alunarclient.apollo.glow.v1\u001a(lunarclient/apollo/common/v1/color.proto\u001a'lunarclient/apollo/common/v1/uuid.proto\"\u009b\u0001\n\u0019OverrideGlowEffectMessage\u0012C\n\u000bplayer_uuid\u0018\u0001 \u0001(\u000b2\".lunarclient.apollo.common.v1.UuidR\nplayerUuid\u00129\n\u0005color\u0018\u0002 \u0001(\u000b2#.lunarclient.apollo.common.v1.ColorR\u0005color\"]\n\u0016ResetGlowEffectMessage\u0012C\n\u000bplayer_uuid\u0018\u0001 \u0001(\u000b2\".lunarclient.apollo.common.v1.UuidR\nplayerUuid\"\u0019\n\u0017ResetGlowEffectsMessageB\u00b8\u0001\n\u001ecom.lunarclient.apollo.glow.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAG\u00aa\u0002\u001aLunarclient.Apollo.Glow.V1\u00ca\u0002\u001aLunarclient\\Apollo\\Glow\\V1\u00e2\u0002&Lunarclient\\Apollo\\Glow\\V1\\GPBMetadata\u00ea\u0002\u001dLunarclient::Apollo::Glow::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{ColorProto.getDescriptor(), UuidProto.getDescriptor()});
        internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_descriptor, new String[]{"PlayerUuid", "Color"});
        internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectMessage_descriptor, new String[]{"PlayerUuid"});
        internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectsMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_glow_v1_ResetGlowEffectsMessage_descriptor, new String[0]);
        ColorProto.getDescriptor();
        UuidProto.getDescriptor();
    }
}

