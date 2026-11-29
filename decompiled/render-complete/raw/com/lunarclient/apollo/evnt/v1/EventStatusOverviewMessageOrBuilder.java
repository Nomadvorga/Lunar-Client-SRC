/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventPlayerStatusMessage;
import com.lunarclient.apollo.evnt.v1.EventPlayerStatusMessageOrBuilder;
import java.util.List;

public interface EventStatusOverviewMessageOrBuilder
extends MessageOrBuilder {
    public List<EventPlayerStatusMessage> getTeamOneStatusList();

    public EventPlayerStatusMessage getTeamOneStatus(int var1);

    public int getTeamOneStatusCount();

    public List<? extends EventPlayerStatusMessageOrBuilder> getTeamOneStatusOrBuilderList();

    public EventPlayerStatusMessageOrBuilder getTeamOneStatusOrBuilder(int var1);

    public List<EventPlayerStatusMessage> getTeamTwoStatusList();

    public EventPlayerStatusMessage getTeamTwoStatus(int var1);

    public int getTeamTwoStatusCount();

    public List<? extends EventPlayerStatusMessageOrBuilder> getTeamTwoStatusOrBuilderList();

    public EventPlayerStatusMessageOrBuilder getTeamTwoStatusOrBuilder(int var1);
}

