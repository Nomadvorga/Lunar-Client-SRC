/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.common.v1.UuidProto;

public final class PushProto {
    final static Descriptors.Descriptor internal_static_lunarclient_websocket_emote_v1_UseEmotePush_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_websocket_emote_v1_UseEmotePush_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_websocket_emote_v1_StopEmotePush_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_websocket_emote_v1_StopEmotePush_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_websocket_emote_v1_RefreshEmotesPush_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_websocket_emote_v1_RefreshEmotesPush_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private PushProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        PushProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n)lunarclient/websocket/emote/v1/push.proto\u0012\u001elunarclient.websocket.emote.v1\u001a lunarclient/common/v1/uuid.proto\"\u00e2\u0001\n\fUseEmotePush\u0012<\n\u000bplayer_uuid\u0018\u0001 \u0001(\u000b2\u001b.lunarclient.common.v1.UuidR\nplayerUuid\u0012\u0019\n\bemote_id\u0018\u0002 \u0001(\u0005R\u0007emoteId\u0012%\n\u000eemote_metadata\u0018\u0003 \u0001(\u0005R\remoteMetadata\u00120\n\u0014emote_soundtrack_url\u0018\u0004 \u0001(\tR\u0012emoteSoundtrackUrl\u0012 \n\femote_jam_id\u0018\u0005 \u0001(\u0005R\nemoteJamId\"M\n\rStopEmotePush\u0012<\n\u000bplayer_uuid\u0018\u0001 \u0001(\u000b2\u001b.lunarclient.common.v1.UuidR\nplayerUuid\"\u0013\n\u0011RefreshEmotesPushB\u00ca\u0001\n\"com.lunarclient.websocket.emote.v1B\tPushProtoP\u0001\u00a2\u0002\u0003LWE\u00aa\u0002\u001eLunarclient.Websocket.Emote.V1\u00ca\u0002\u001eLunarclient\\Websocket\\Emote\\V1\u00e2\u0002*Lunarclient\\Websocket\\Emote\\V1\\GPBMetadata\u00ea\u0002!Lunarclient::Websocket::Emote::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{UuidProto.getDescriptor()});
        internal_static_lunarclient_websocket_emote_v1_UseEmotePush_descriptor = PushProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_websocket_emote_v1_UseEmotePush_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_websocket_emote_v1_UseEmotePush_descriptor, new String[]{"PlayerUuid", "EmoteId", "EmoteMetadata", "EmoteSoundtrackUrl", "EmoteJamId"});
        internal_static_lunarclient_websocket_emote_v1_StopEmotePush_descriptor = PushProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_websocket_emote_v1_StopEmotePush_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_websocket_emote_v1_StopEmotePush_descriptor, new String[]{"PlayerUuid"});
        internal_static_lunarclient_websocket_emote_v1_RefreshEmotesPush_descriptor = PushProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_websocket_emote_v1_RefreshEmotesPush_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_websocket_emote_v1_RefreshEmotesPush_descriptor, new String[0]);
        UuidProto.getDescriptor();
    }
}

