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
import com.lunarclient.apollo.packetenrichment.v1.RaytraceProto;

public final class WorldProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemBucketMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemBucketMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n2lunarclient/apollo/packetenrichment/v1/world.proto\u0012&lunarclient.apollo.packetenrichment.v1\u001a3lunarclient/apollo/packetenrichment/v1/packet.proto\u001a3lunarclient/apollo/packetenrichment/v1/player.proto\u001a5lunarclient/apollo/packetenrichment/v1/raytrace.proto\"\u00dd\u0001\n\u0014PlayerUseItemMessage\u0012S\n\u000bpacket_info\u0018\u0001 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PacketInfoR\npacketInfo\u0012S\n\u000bplayer_info\u0018\u0002 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PlayerInfoR\nplayerInfo\u0012\u001b\n\tmain_hand\u0018\u0003 \u0001(\bR\bmainHand\"\u00a8\u0002\n\u001aPlayerUseItemBucketMessage\u0012S\n\u000bpacket_info\u0018\u0001 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PacketInfoR\npacketInfo\u0012S\n\u000bplayer_info\u0018\u0002 \u0001(\u000b22.lunarclient.apollo.packetenrichment.v1.PlayerInfoR\nplayerInfo\u0012`\n\u0010ray_trace_result\u0018\u0003 \u0001(\u000b26.lunarclient.apollo.packetenrichment.v1.RayTraceResultR\u000erayTraceResultB\u00f3\u0001\n*com.lunarclient.apollo.packetenrichment.v1B\nWorldProtoP\u0001\u00a2\u0002\u0003LAP\u00aa\u0002&Lunarclient.Apollo.Packetenrichment.V1\u00ca\u0002&Lunarclient\\Apollo\\Packetenrichment\\V1\u00e2\u00022Lunarclient\\Apollo\\Packetenrichment\\V1\\GPBMetadata\u00ea\u0002)Lunarclient::Apollo::Packetenrichment::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{PacketProto.getDescriptor(), PlayerProto.getDescriptor(), RaytraceProto.getDescriptor()});
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_descriptor = WorldProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_descriptor, new String[]{"PacketInfo", "PlayerInfo", "MainHand"});
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemBucketMessage_descriptor = WorldProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemBucketMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemBucketMessage_descriptor, new String[]{"PacketInfo", "PlayerInfo", "RayTraceResult"});
        PacketProto.getDescriptor();
        PlayerProto.getDescriptor();
        RaytraceProto.getDescriptor();
    }
}

