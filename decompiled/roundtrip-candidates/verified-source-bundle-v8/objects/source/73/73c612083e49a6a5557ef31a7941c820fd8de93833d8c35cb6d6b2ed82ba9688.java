/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.Cosmetic;
import com.lunarclient.apollo.cosmetic.v1.CosmeticOrBuilder;
import java.util.List;

public interface EquipNpcCosmeticsMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasNpcUuid();

    public Uuid getNpcUuid();

    public UuidOrBuilder getNpcUuidOrBuilder();

    public List<Cosmetic> getCosmeticsList();

    public Cosmetic getCosmetics(int var1);

    public int getCosmeticsCount();

    public List<? extends CosmeticOrBuilder> getCosmeticsOrBuilderList();

    public CosmeticOrBuilder getCosmeticsOrBuilder(int var1);
}

