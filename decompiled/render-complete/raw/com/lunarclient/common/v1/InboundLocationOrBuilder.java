/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.InboundHostedWorld;
import com.lunarclient.common.v1.InboundHostedWorldOrBuilder;
import com.lunarclient.common.v1.InboundInGame;
import com.lunarclient.common.v1.InboundInGameOrBuilder;
import com.lunarclient.common.v1.InboundInLauncher;
import com.lunarclient.common.v1.InboundInLauncherOrBuilder;
import com.lunarclient.common.v1.InboundInMenus;
import com.lunarclient.common.v1.InboundInMenusOrBuilder;
import com.lunarclient.common.v1.InboundLocation;
import com.lunarclient.common.v1.InboundMinecraftRealms;
import com.lunarclient.common.v1.InboundMinecraftRealmsOrBuilder;
import com.lunarclient.common.v1.InboundReplayWorld;
import com.lunarclient.common.v1.InboundReplayWorldOrBuilder;
import com.lunarclient.common.v1.InboundRewindWorld;
import com.lunarclient.common.v1.InboundRewindWorldOrBuilder;
import com.lunarclient.common.v1.InboundServer;
import com.lunarclient.common.v1.InboundServerOrBuilder;
import com.lunarclient.common.v1.InboundSinglePlayer;
import com.lunarclient.common.v1.InboundSinglePlayerOrBuilder;

public interface InboundLocationOrBuilder
extends MessageOrBuilder {
    public boolean hasServer();

    public InboundServer getServer();

    public InboundServerOrBuilder getServerOrBuilder();

    public boolean hasSinglePlayer();

    public InboundSinglePlayer getSinglePlayer();

    public InboundSinglePlayerOrBuilder getSinglePlayerOrBuilder();

    public boolean hasMinecraftRealms();

    public InboundMinecraftRealms getMinecraftRealms();

    public InboundMinecraftRealmsOrBuilder getMinecraftRealmsOrBuilder();

    public boolean hasInMenus();

    public InboundInMenus getInMenus();

    public InboundInMenusOrBuilder getInMenusOrBuilder();

    public boolean hasInLauncher();

    public InboundInLauncher getInLauncher();

    public InboundInLauncherOrBuilder getInLauncherOrBuilder();

    public boolean hasHostedWorld();

    public InboundHostedWorld getHostedWorld();

    public InboundHostedWorldOrBuilder getHostedWorldOrBuilder();

    public boolean hasReplayWorld();

    public InboundReplayWorld getReplayWorld();

    public InboundReplayWorldOrBuilder getReplayWorldOrBuilder();

    public boolean hasInGame();

    public InboundInGame getInGame();

    public InboundInGameOrBuilder getInGameOrBuilder();

    public boolean hasRewindWorld();

    public InboundRewindWorld getRewindWorld();

    public InboundRewindWorldOrBuilder getRewindWorldOrBuilder();

    public InboundLocation.LocationCase getLocationCase();
}

