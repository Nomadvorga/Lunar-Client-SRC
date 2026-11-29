/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;

public interface PublicServerColorsOrBuilder
extends MessageOrBuilder {
    public boolean hasPrimary();

    public Color getPrimary();

    public ColorOrBuilder getPrimaryOrBuilder();

    public boolean hasSecondary();

    public Color getSecondary();

    public ColorOrBuilder getSecondaryOrBuilder();
}

