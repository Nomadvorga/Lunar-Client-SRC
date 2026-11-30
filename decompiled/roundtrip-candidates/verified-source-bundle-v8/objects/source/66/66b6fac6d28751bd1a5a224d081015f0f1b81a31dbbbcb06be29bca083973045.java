/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.transfer.v1.PingData;

public interface PingDataOrBuilder
extends MessageOrBuilder {
    public String getServerIp();

    public ByteString getServerIpBytes();

    public int getStatusValue();

    public PingData.Status getStatus();

    public int getPing();
}

