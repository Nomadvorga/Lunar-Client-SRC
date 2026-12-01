/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

public interface PingRequestOrBuilder
extends MessageOrBuilder {
    public ByteString getRequestId();

    public List<String> getServerIpsList();

    public int getServerIpsCount();

    public String getServerIps(int var1);

    public ByteString getServerIpsBytes(int var1);
}

