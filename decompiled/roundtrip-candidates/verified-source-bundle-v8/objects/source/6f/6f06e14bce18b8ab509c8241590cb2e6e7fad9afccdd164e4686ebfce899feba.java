/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.MessageOrBuilder;

public interface EventTeamStatusMessageOrBuilder
extends MessageOrBuilder {
    public float getTopWitherHealth();

    public float getTopCrystalHealth();

    public float getMiddleWitherHealth();

    public float getMiddleCrystalHealth();

    public float getBottomWitherHealth();

    public float getBottomCrystalHealth();

    public float getDragonHealth();
}

