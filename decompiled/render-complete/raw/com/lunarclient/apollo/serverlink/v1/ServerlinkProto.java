/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.serverlink.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.IconProto;

public final class ServerlinkProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinkResourceMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinkResourceMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinksMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinksMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_serverlink_v1_ServerLink_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_serverlink_v1_ServerLink_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private ServerlinkProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        ServerlinkProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n1lunarclient/apollo/serverlink/v1/serverlink.proto\u0012 lunarclient.apollo.serverlink.v1\u001a'lunarclient/apollo/common/v1/icon.proto\"k\n!OverrideServerLinkResourceMessage\u0012F\n\u0004icon\u0018\u0001 \u0001(\u000b22.lunarclient.apollo.common.v1.ResourceLocationIconR\u0004icon\" \n\u001eResetServerLinkResourceMessage\"g\n\u0014AddServerLinkMessage\u0012O\n\fserver_links\u0018\u0001 \u0003(\u000b2,.lunarclient.apollo.serverlink.v1.ServerLinkR\u000bserverLinks\"A\n\u0017RemoveServerLinkMessage\u0012&\n\u000fserver_link_ids\u0018\u0001 \u0003(\tR\rserverLinkIds\"\u0019\n\u0017ResetServerLinksMessage\"x\n\nServerLink\u0012\u000e\n\u0002id\u0018\u0001 \u0001(\tR\u0002id\u0012H\n!display_name_adventure_json_lines\u0018\u0002 \u0001(\tR\u001ddisplayNameAdventureJsonLines\u0012\u0010\n\u0003url\u0018\u0003 \u0001(\tR\u0003urlB\u00da\u0001\n$com.lunarclient.apollo.serverlink.v1B\u000fServerlinkProtoP\u0001\u00a2\u0002\u0003LAS\u00aa\u0002 Lunarclient.Apollo.Serverlink.V1\u00ca\u0002 Lunarclient\\Apollo\\Serverlink\\V1\u00e2\u0002,Lunarclient\\Apollo\\Serverlink\\V1\\GPBMetadata\u00ea\u0002#Lunarclient::Apollo::Serverlink::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{IconProto.getDescriptor()});
        internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_descriptor = ServerlinkProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_descriptor, new String[]{"Icon"});
        internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinkResourceMessage_descriptor = ServerlinkProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinkResourceMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinkResourceMessage_descriptor, new String[0]);
        internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_descriptor = ServerlinkProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_descriptor, new String[]{"ServerLinks"});
        internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_descriptor = ServerlinkProto.getDescriptor().getMessageTypes().get(3);
        internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_descriptor, new String[]{"ServerLinkIds"});
        internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinksMessage_descriptor = ServerlinkProto.getDescriptor().getMessageTypes().get(4);
        internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinksMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_serverlink_v1_ResetServerLinksMessage_descriptor, new String[0]);
        internal_static_lunarclient_apollo_serverlink_v1_ServerLink_descriptor = ServerlinkProto.getDescriptor().getMessageTypes().get(5);
        internal_static_lunarclient_apollo_serverlink_v1_ServerLink_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_serverlink_v1_ServerLink_descriptor, new String[]{"Id", "DisplayNameAdventureJsonLines", "Url"});
        IconProto.getDescriptor();
    }
}

