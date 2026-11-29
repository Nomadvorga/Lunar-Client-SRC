/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.stopwatch.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.hud.v1.HudPosition;
import com.lunarclient.apollo.hud.v1.HudPositionOrBuilder;

public interface AddTimerMessageOrBuilder
extends MessageOrBuilder {
    public String getId();

    public ByteString getIdBytes();

    public String getName();

    public ByteString getNameBytes();

    public boolean hasDuration();

    public Duration getDuration();

    public DurationOrBuilder getDurationOrBuilder();

    public boolean getLoop();

    public boolean getPreventModification();

    public boolean getInGameNotification();

    public boolean getHideWhenStopped();

    public String getDisplayFormat();

    public ByteString getDisplayFormatBytes();

    public String getTitleTextAdventureJsonLines();

    public ByteString getTitleTextAdventureJsonLinesBytes();

    public boolean hasTextColor();

    public Color getTextColor();

    public ColorOrBuilder getTextColorOrBuilder();

    public boolean hasHudPosition();

    public HudPosition getHudPosition();

    public HudPositionOrBuilder getHudPositionOrBuilder();
}

