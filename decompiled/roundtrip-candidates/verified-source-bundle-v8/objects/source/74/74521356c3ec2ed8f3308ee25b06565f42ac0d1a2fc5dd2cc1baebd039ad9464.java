/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cooldown.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;

public interface CooldownStyleOrBuilder
extends MessageOrBuilder {
    public boolean hasCircleStartColor();

    public Color getCircleStartColor();

    public ColorOrBuilder getCircleStartColorOrBuilder();

    public boolean hasCircleEndColor();

    public Color getCircleEndColor();

    public ColorOrBuilder getCircleEndColorOrBuilder();

    public boolean hasCircleEdgeColor();

    public Color getCircleEdgeColor();

    public ColorOrBuilder getCircleEdgeColorOrBuilder();

    public boolean hasTextColor();

    public Color getTextColor();

    public ColorOrBuilder getTextColorOrBuilder();
}

