/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.border.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Cuboid2D;
import com.lunarclient.apollo.common.v1.Cuboid2DOrBuilder;

public interface DisplayBorderMessageOrBuilder
extends MessageOrBuilder {
    public String getId();

    public ByteString getIdBytes();

    public String getWorld();

    public ByteString getWorldBytes();

    public boolean getCancelEntry();

    public boolean getCancelExit();

    public boolean getCanShrinkOrExpand();

    public boolean hasColor();

    public Color getColor();

    public ColorOrBuilder getColorOrBuilder();

    public boolean hasBounds();

    public Cuboid2D getBounds();

    public Cuboid2DOrBuilder getBoundsOrBuilder();

    public int getDurationTicks();
}

