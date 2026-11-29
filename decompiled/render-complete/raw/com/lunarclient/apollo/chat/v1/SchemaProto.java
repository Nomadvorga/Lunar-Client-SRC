/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.chat.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n'lunarclient/apollo/chat/v1/schema.proto\u0012\u001alunarclient.apollo.chat.v1\"p\n\u001dDisplayLiveChatMessageMessage\u0012\u001d\n\nmessage_id\u0018\u0001 \u0001(\u0005R\tmessageId\u00120\n\u0014adventure_json_lines\u0018\u0002 \u0001(\tR\u0012adventureJsonLines\"=\n\u001cRemoveLiveChatMessageMessage\u0012\u001d\n\nmessage_id\u0018\u0001 \u0001(\u0005R\tmessageIdB\u00b8\u0001\n\u001ecom.lunarclient.apollo.chat.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAC\u00aa\u0002\u001aLunarclient.Apollo.Chat.V1\u00ca\u0002\u001aLunarclient\\Apollo\\Chat\\V1\u00e2\u0002&Lunarclient\\Apollo\\Chat\\V1\\GPBMetadata\u00ea\u0002\u001dLunarclient::Apollo::Chat::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_descriptor, new String[]{"MessageId", "AdventureJsonLines"});
        internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_descriptor, new String[]{"MessageId"});
    }
}

