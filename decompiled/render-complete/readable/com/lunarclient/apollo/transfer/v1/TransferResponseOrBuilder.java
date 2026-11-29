/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.transfer.v1.TransferResponse;

public interface TransferResponseOrBuilder
extends MessageOrBuilder {
    public ByteString getRequestId();

    public int getStatusValue();

    public TransferResponse.Status getStatus();
}

