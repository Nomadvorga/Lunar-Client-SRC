/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.ServerRichStatus;
import com.lunarclient.common.v1.ServerRichStatusOrBuilder;

public interface InboundServerOrBuilder
extends MessageOrBuilder {
    public String getServerIp();

    public ByteString getServerIpBytes();

    public boolean hasRichStatus();

    public ServerRichStatus getRichStatus();

    public ServerRichStatusOrBuilder getRichStatusOrBuilder();
}

