/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.MovementStateCondition;

public interface MovementStateConditionOrBuilder
extends MessageOrBuilder {
    public int getStateValue();

    public MovementStateCondition.State getState();
}

