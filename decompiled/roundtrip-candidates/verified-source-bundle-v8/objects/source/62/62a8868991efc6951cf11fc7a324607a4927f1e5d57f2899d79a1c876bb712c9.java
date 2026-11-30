/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.IconOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.common.v1.Sound;
import com.lunarclient.apollo.common.v1.SoundOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface DisplayPlayerPingMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasId();

    public Uuid getId();

    public UuidOrBuilder getIdOrBuilder();

    public String getType();

    public ByteString getTypeBytes();

    public boolean hasLocation();

    public Location getLocation();

    public LocationOrBuilder getLocationOrBuilder();

    public boolean hasColor();

    public Color getColor();

    public ColorOrBuilder getColorOrBuilder();

    public boolean hasIcon();

    public Icon getIcon();

    public IconOrBuilder getIconOrBuilder();

    public boolean hasSound();

    public Sound getSound();

    public SoundOrBuilder getSoundOrBuilder();

    public boolean hasDuration();

    public Duration getDuration();

    public DurationOrBuilder getDurationOrBuilder();

    public boolean getFocus();
}

