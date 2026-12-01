/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.player.v1.ModMessage;

@Deprecated
public interface ModMessageOrBuilder
extends MessageOrBuilder {
    public String getId();

    public ByteString getIdBytes();

    public String getName();

    public ByteString getNameBytes();

    public String getVersion();

    public ByteString getVersionBytes();

    public int getTypeValue();

    public ModMessage.Type getType();
}

