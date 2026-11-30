/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.packetenrichment.v1.PacketProto;
import com.lunarclient.apollo.packetenrichment.v1.PlayerProto;

public final class ChatProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatOpenMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatOpenMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private ChatProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        ChatProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n1lunarclient/apollo/packetenrichment/v1/chat.proto\u0012&lunarclient.apollo.packetenrichment.v1\u001a3lunarclient/apollo/packetenrichment/v1/packet.proto\u001a3lunarclient/apollo/packetenrichment/v1/player.proto\"\u00c1\u0001\n\u0015PlayerChatOpenMessage\u0012S\n\u000bplayer_info\u0018\u0001 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PlayerInfoR\nplayerInfo\u0012S\n\u000bpacket_info\u0018\u0002 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PacketInfoR\npacketInfo\"\u00c2\u0001\n\u0016PlayerChatCloseMessage\u0012S\n\u000bplayer_info\u0018\u0001 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PlayerInfoR\nplayerInfo\u0012S\n\u000bpacket_info\u0018\u0002 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PacketInfoR\npacketInfoB\u00f2\u0001\n*com.lunarclient.apollo.packetenrichment.v1B\tChatProtoP\u0001\u00a2\u0002\u0003LAP\u00aa\u0002&Lunarclient.Apollo.Packetenrichment.V1\u00ca\u0002&Lunarclient\\Apollo\\Packetenrichment\\V1\u00e2\u00022Lunarclient\\Apollo\\Packetenrichment\\V1\\GPBMetadata\u00ea\u0002)Lunarclient::Apollo::Packetenrichment::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{PacketProto.getDescriptor(), PlayerProto.getDescriptor()});
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatOpenMessage_descriptor = ChatProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatOpenMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatOpenMessage_descriptor, new String[]{"PlayerInfo", "PacketInfo"});
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_descriptor = ChatProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_descriptor, new String[]{"PlayerInfo", "PacketInfo"});
        PacketProto.getDescriptor();
        PlayerProto.getDescriptor();
    }
}

