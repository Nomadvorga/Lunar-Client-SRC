/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.coloredfire.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface OverrideColoredFireMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public boolean hasColor();

    public Color getColor();

    public ColorOrBuilder getColorOrBuilder();
}

