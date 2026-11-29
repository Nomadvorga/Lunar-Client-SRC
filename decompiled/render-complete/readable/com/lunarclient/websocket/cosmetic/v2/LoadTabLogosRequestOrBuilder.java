/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import java.util.List;

public interface LoadTabLogosRequestOrBuilder
extends MessageOrBuilder {
    public List<Uuid> getPlayerUuidsList();

    public Uuid getPlayerUuids(int var1);

    public int getPlayerUuidsCount();

    public List<? extends UuidOrBuilder> getPlayerUuidsOrBuilderList();

    public UuidOrBuilder getPlayerUuidsOrBuilder(int var1);
}

