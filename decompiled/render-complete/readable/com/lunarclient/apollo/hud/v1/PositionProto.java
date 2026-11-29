/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.hud.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class PositionProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_hud_v1_HudPosition_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n(lunarclient/apollo/hud/v1/position.proto\u0012\u0019lunarclient.apollo.hud.v1\")\n\u000bHudPosition\u0012\f\n\u0001x\u0018\u0001 \u0001(\u0002R\u0001x\u0012\f\n\u0001y\u0018\u0002 \u0001(\u0002R\u0001yB\u00b5\u0001\n\u001dcom.lunarclient.apollo.hud.v1B\rPositionProtoP\u0001\u00a2\u0002\u0003LAH\u00aa\u0002\u0019Lunarclient.Apollo.Hud.V1\u00ca\u0002\u0019Lunarclient\\Apollo\\Hud\\V1\u00e2\u0002%Lunarclient\\Apollo\\Hud\\V1\\GPBMetadata\u00ea\u0002\u001cLunarclient::Apollo::Hud::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor = PositionProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_hud_v1_HudPosition_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor, new String[]{"X", "Y"});
    }
}

