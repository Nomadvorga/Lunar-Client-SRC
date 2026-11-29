/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.serverlink;

import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.common.icon.ResourceLocationIcon;
import com.lunarclient.apollo.module.serverlink.ServerLink;
import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.serverlink.v1.AddServerLinkMessage;
import com.lunarclient.apollo.serverlink.v1.OverrideServerLinkResourceMessage;
import com.lunarclient.apollo.serverlink.v1.RemoveServerLinkMessage;
import com.lunarclient.apollo.serverlink.v1.ResetServerLinkResourceMessage;
import com.lunarclient.apollo.serverlink.v1.ResetServerLinksMessage;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class ServerLinkModuleImpl
extends ServerLinkModule {
    public ServerLinkModuleImpl() {
        super();
    }

    @Override
    public void overrideServerLinkResource(@NonNull Recipients recipients2, @NonNull ResourceLocationIcon resourceLocationIcon) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (resourceLocationIcon == null) {
            throw new NullPointerException("icon is marked non-null but is null");
        }
        OverrideServerLinkResourceMessage overrideServerLinkResourceMessage = OverrideServerLinkResourceMessage.newBuilder().setIcon(NetworkTypes.toProtobuf(resourceLocationIcon)).com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(overrideServerLinkResourceMessage));
    }

    @Override
    public void resetServerLinkResource(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetServerLinkResourceMessage resetServerLinkResourceMessage = ResetServerLinkResourceMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetServerLinkResourceMessage));
    }

    @Override
    public void addServerLink(@NonNull Recipients recipients, @NonNull ServerLink serverLink) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (serverLink == null) {
            throw new NullPointerException("serverLink is marked non-null but is null");
        }
        this.addServerLink(recipients, Collections.singletonList(serverLink));
    }

    @Override
    public void addServerLink(@NonNull Recipients recipients2, @NonNull List<ServerLink> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("serverLinks is marked non-null but is null");
        }
        List list2 = list.stream().map(this::toProtobuf).collect(Collectors.toList());
        AddServerLinkMessage addServerLinkMessage = AddServerLinkMessage.newBuilder().addAllServerLinks(list2).com_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(addServerLinkMessage));
    }

    @Override
    public void removeServerLink(@NonNull Recipients recipients, @NonNull String string) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("serverLinkId is marked non-null but is null");
        }
        this.removeServerLink(recipients, Collections.singletonList(string));
    }

    @Override
    public void removeServerLink(@NonNull Recipients recipients, @NonNull ServerLink serverLink) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (serverLink == null) {
            throw new NullPointerException("serverLink is marked non-null but is null");
        }
        this.removeServerLink(recipients, Collections.singletonList(serverLink.getId()));
    }

    @Override
    public void removeServerLink(@NonNull Recipients recipients2, @NonNull List<String> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("serverLinkIds is marked non-null but is null");
        }
        RemoveServerLinkMessage removeServerLinkMessage = RemoveServerLinkMessage.newBuilder().addAllServerLinkIds(list).com_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeServerLinkMessage));
    }

    @Override
    public void resetServerLinks(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetServerLinksMessage resetServerLinksMessage = ResetServerLinksMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetServerLinksMessage));
    }

    private com.lunarclient.apollo.serverlink.v1.ServerLink toProtobuf(ServerLink serverLink) {
        return com.lunarclient.apollo.serverlink.v1.ServerLink.newBuilder().setId(serverLink.getId()).setDisplayNameAdventureJsonLines(ApolloComponent.toJson(serverLink.getDisplayName())).setUrl(serverLink.getUrl()).com_lunarclient_apollo_serverlink_v1_ServerLink_build();
    }
}

