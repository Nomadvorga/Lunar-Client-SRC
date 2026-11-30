/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventPlayerMessage;
import com.lunarclient.apollo.evnt.v1.EventPlayerMessageOrBuilder;
import java.util.List;

public interface EventOverviewMessageOrBuilder
extends MessageOrBuilder {
    public List<EventPlayerMessage> getPlayersList();

    public EventPlayerMessage getPlayers(int var1);

    public int getPlayersCount();

    public List<? extends EventPlayerMessageOrBuilder> getPlayersOrBuilderList();

    public EventPlayerMessageOrBuilder getPlayersOrBuilder(int var1);
}

