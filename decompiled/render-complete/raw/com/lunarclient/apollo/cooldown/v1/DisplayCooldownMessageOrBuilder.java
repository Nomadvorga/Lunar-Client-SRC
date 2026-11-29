/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cooldown.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.IconOrBuilder;
import com.lunarclient.apollo.cooldown.v1.CooldownStyle;
import com.lunarclient.apollo.cooldown.v1.CooldownStyleOrBuilder;

public interface DisplayCooldownMessageOrBuilder
extends MessageOrBuilder {
    public String getName();

    public ByteString getNameBytes();

    public boolean hasDuration();

    public Duration getDuration();

    public DurationOrBuilder getDurationOrBuilder();

    public boolean hasIcon();

    public Icon getIcon();

    public IconOrBuilder getIconOrBuilder();

    public boolean hasStyle();

    public CooldownStyle getStyle();

    public CooldownStyleOrBuilder getStyleOrBuilder();
}

