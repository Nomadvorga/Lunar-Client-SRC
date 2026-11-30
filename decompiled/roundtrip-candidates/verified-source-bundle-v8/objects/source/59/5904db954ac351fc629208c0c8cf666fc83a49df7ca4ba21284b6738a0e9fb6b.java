/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface TransferRequestOrBuilder
extends MessageOrBuilder {
    public ByteString getRequestId();

    public String getServerIp();

    public ByteString getServerIpBytes();
}

