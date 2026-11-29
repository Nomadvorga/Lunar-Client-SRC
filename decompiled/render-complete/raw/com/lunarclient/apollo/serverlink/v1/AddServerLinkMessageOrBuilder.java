/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.serverlink.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.serverlink.v1.ServerLink;
import com.lunarclient.apollo.serverlink.v1.ServerLinkOrBuilder;
import java.util.List;

public interface AddServerLinkMessageOrBuilder
extends MessageOrBuilder {
    public List<ServerLink> getServerLinksList();

    public ServerLink getServerLinks(int var1);

    public int getServerLinksCount();

    public List<? extends ServerLinkOrBuilder> getServerLinksOrBuilderList();

    public ServerLinkOrBuilder getServerLinksOrBuilder(int var1);
}

