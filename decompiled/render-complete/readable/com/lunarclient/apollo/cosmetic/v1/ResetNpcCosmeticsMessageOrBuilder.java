/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface ResetNpcCosmeticsMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasNpcUuid();

    public Uuid getNpcUuid();

    public UuidOrBuilder getNpcUuidOrBuilder();
}

