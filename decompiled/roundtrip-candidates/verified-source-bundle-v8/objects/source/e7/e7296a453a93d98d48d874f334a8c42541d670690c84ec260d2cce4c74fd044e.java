/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.team.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface TeamMemberOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    @Deprecated
    public boolean hasPlayerDisplayName();

    @Deprecated
    public Component getPlayerDisplayName();

    @Deprecated
    public ComponentOrBuilder getPlayerDisplayNameOrBuilder();

    public boolean hasLocation();

    public Location getLocation();

    public LocationOrBuilder getLocationOrBuilder();

    public boolean hasMarkerColor();

    public Color getMarkerColor();

    public ColorOrBuilder getMarkerColorOrBuilder();

    public String getAdventureJsonPlayerName();

    public ByteString getAdventureJsonPlayerNameBytes();
}

