/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.TimeCondition;

public interface TimeConditionOrBuilder
extends MessageOrBuilder {
    public int getTimeValue();

    public TimeCondition.Time getTime();
}

