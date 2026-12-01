/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.transfer.v1.PingData;
import com.lunarclient.apollo.transfer.v1.PingDataOrBuilder;
import java.util.List;

public interface PingResponseOrBuilder
extends MessageOrBuilder {
    public ByteString getRequestId();

    public List<PingData> getPingDataList();

    public PingData getPingData(int var1);

    public int getPingDataCount();

    public List<? extends PingDataOrBuilder> getPingDataOrBuilderList();

    public PingDataOrBuilder getPingDataOrBuilder(int var1);
}

