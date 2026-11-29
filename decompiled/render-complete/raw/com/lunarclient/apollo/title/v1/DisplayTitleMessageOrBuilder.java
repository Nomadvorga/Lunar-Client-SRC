/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.title.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.title.v1.TitleType;

public interface DisplayTitleMessageOrBuilder
extends MessageOrBuilder {
    public int getTitleTypeValue();

    public TitleType getTitleType();

    @Deprecated
    public boolean hasMessage();

    @Deprecated
    public Component getMessage();

    @Deprecated
    public ComponentOrBuilder getMessageOrBuilder();

    public float getScale();

    public boolean hasFadeInTime();

    public Duration getFadeInTime();

    public DurationOrBuilder getFadeInTimeOrBuilder();

    public boolean hasDisplayTime();

    public Duration getDisplayTime();

    public DurationOrBuilder getDisplayTimeOrBuilder();

    public boolean hasFadeOutTime();

    public Duration getFadeOutTime();

    public DurationOrBuilder getFadeOutTimeOrBuilder();

    public String getAdventureJsonMessage();

    public ByteString getAdventureJsonMessageBytes();

    public float getInterpolationScale();

    public float getInterpolationRate();
}

