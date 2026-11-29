/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class WorldProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private WorldProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        WorldProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n(lunarclient/apollo/player/v1/world.proto\u0012\u001clunarclient.apollo.player.v1\"0\n\u0018UpdatePlayerWorldMessage\u0012\u0014\n\u0005world\u0018\u0001 \u0001(\tR\u0005worldB\u00c1\u0001\n com.lunarclient.apollo.player.v1B\nWorldProtoP\u0001\u00a2\u0002\u0003LAP\u00aa\u0002\u001cLunarclient.Apollo.Player.V1\u00ca\u0002\u001cLunarclient\\Apollo\\Player\\V1\u00e2\u0002(Lunarclient\\Apollo\\Player\\V1\\GPBMetadata\u00ea\u0002\u001fLunarclient::Apollo::Player::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_descriptor = WorldProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_descriptor, new String[]{"World"});
    }
}

