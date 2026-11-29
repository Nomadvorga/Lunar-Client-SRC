/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import java.util.List;

public interface UnequipNpcCosmeticsMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasNpcUuid();

    public Uuid getNpcUuid();

    public UuidOrBuilder getNpcUuidOrBuilder();

    public List<Integer> getCosmeticIdsList();

    public int getCosmeticIdsCount();

    public int getCosmeticIds(int var1);
}

