/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.serverlink;

import com.lunarclient.apollo.common.icon.ResourceLocationIcon;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import com.lunarclient.apollo.module.serverlink.ServerLink;
import com.lunarclient.apollo.recipients.Recipients;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

@ModuleDefinition(id="server_link", name="Server Link")
@ApiStatus.NonExtendable
public abstract class ServerLinkModule
extends ApolloModule {
    public ServerLinkModule() {
        super();
    }

    public abstract void overrideServerLinkResource(Recipients var1, ResourceLocationIcon var2);

    public abstract void resetServerLinkResource(Recipients var1);

    public abstract void addServerLink(Recipients var1, ServerLink var2);

    public abstract void addServerLink(Recipients var1, List<ServerLink> var2);

    public abstract void removeServerLink(Recipients var1, String var2);

    public abstract void removeServerLink(Recipients var1, ServerLink var2);

    public abstract void removeServerLink(Recipients var1, List<String> var2);

    public abstract void resetServerLinks(Recipients var1);
}

