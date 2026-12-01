/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventTeamStatusMessage;
import com.lunarclient.apollo.evnt.v1.EventTeamStatusMessageOrBuilder;

public interface EventGameOverviewMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasTeamOneStatus();

    public EventTeamStatusMessage getTeamOneStatus();

    public EventTeamStatusMessageOrBuilder getTeamOneStatusOrBuilder();

    public boolean hasTeamTwoStatus();

    public EventTeamStatusMessage getTeamTwoStatus();

    public EventTeamStatusMessageOrBuilder getTeamTwoStatusOrBuilder();

    public float getTierThreeHealth();

    public long getGameStartTime();

    public boolean getWitherShields();

    public boolean getLockGameTime();

    public long getMidRespawnTime();
}

