/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.SetPingMarkerTypeMessage;
import com.lunarclient.apollo.pingmarker.v1.SetPingMarkerTypeMessageOrBuilder;
import java.util.List;

public interface SetPingMarkerTypesMessageOrBuilder
extends MessageOrBuilder {
    public List<SetPingMarkerTypeMessage> getTypesList();

    public SetPingMarkerTypeMessage getTypes(int var1);

    public int getTypesCount();

    public List<? extends SetPingMarkerTypeMessageOrBuilder> getTypesOrBuilderList();

    public SetPingMarkerTypeMessageOrBuilder getTypesOrBuilder(int var1);
}

