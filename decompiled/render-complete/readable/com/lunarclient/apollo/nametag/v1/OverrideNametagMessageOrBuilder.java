/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.nametag.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import java.util.List;

public interface OverrideNametagMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    @Deprecated
    public List<Component> getLinesList();

    @Deprecated
    public Component getLines(int var1);

    @Deprecated
    public int getLinesCount();

    @Deprecated
    public List<? extends ComponentOrBuilder> getLinesOrBuilderList();

    @Deprecated
    public ComponentOrBuilder getLinesOrBuilder(int var1);

    public List<String> getAdventureJsonLinesList();

    public int getAdventureJsonLinesCount();

    public String getAdventureJsonLines(int var1);

    public ByteString getAdventureJsonLinesBytes(int var1);
}

