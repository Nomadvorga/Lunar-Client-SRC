/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.HostedWorld;
import com.lunarclient.common.v1.HostedWorldOrBuilder;
import com.lunarclient.common.v1.InGame;
import com.lunarclient.common.v1.InGameOrBuilder;
import com.lunarclient.common.v1.InLauncher;
import com.lunarclient.common.v1.InLauncherOrBuilder;
import com.lunarclient.common.v1.InMenus;
import com.lunarclient.common.v1.InMenusOrBuilder;
import com.lunarclient.common.v1.LocalServer;
import com.lunarclient.common.v1.LocalServerOrBuilder;
import com.lunarclient.common.v1.Location;
import com.lunarclient.common.v1.MinecraftRealms;
import com.lunarclient.common.v1.MinecraftRealmsOrBuilder;
import com.lunarclient.common.v1.PrivateServer;
import com.lunarclient.common.v1.PrivateServerOrBuilder;
import com.lunarclient.common.v1.PublicServer;
import com.lunarclient.common.v1.PublicServerOrBuilder;
import com.lunarclient.common.v1.ReplayWorld;
import com.lunarclient.common.v1.ReplayWorldOrBuilder;
import com.lunarclient.common.v1.RewindWorld;
import com.lunarclient.common.v1.RewindWorldOrBuilder;
import com.lunarclient.common.v1.SinglePlayer;
import com.lunarclient.common.v1.SinglePlayerOrBuilder;

public interface LocationOrBuilder
extends MessageOrBuilder {
    public boolean hasPublicServer();

    public PublicServer getPublicServer();

    public PublicServerOrBuilder getPublicServerOrBuilder();

    public boolean hasPrivateServer();

    public PrivateServer getPrivateServer();

    public PrivateServerOrBuilder getPrivateServerOrBuilder();

    public boolean hasLocalServer();

    public LocalServer getLocalServer();

    public LocalServerOrBuilder getLocalServerOrBuilder();

    public boolean hasSinglePlayer();

    public SinglePlayer getSinglePlayer();

    public SinglePlayerOrBuilder getSinglePlayerOrBuilder();

    public boolean hasMinecraftRealms();

    public MinecraftRealms getMinecraftRealms();

    public MinecraftRealmsOrBuilder getMinecraftRealmsOrBuilder();

    public boolean hasInMenus();

    public InMenus getInMenus();

    public InMenusOrBuilder getInMenusOrBuilder();

    public boolean hasInLauncher();

    public InLauncher getInLauncher();

    public InLauncherOrBuilder getInLauncherOrBuilder();

    public boolean hasHostedWorld();

    public HostedWorld getHostedWorld();

    public HostedWorldOrBuilder getHostedWorldOrBuilder();

    public boolean hasReplayWorld();

    public ReplayWorld getReplayWorld();

    public ReplayWorldOrBuilder getReplayWorldOrBuilder();

    public boolean hasInGame();

    public InGame getInGame();

    public InGameOrBuilder getInGameOrBuilder();

    public boolean hasRewindWorld();

    public RewindWorld getRewindWorld();

    public RewindWorldOrBuilder getRewindWorldOrBuilder();

    public Location.LocationCase getLocationCase();
}

