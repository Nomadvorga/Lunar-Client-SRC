/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.common.v1.UuidAndUsernameOrBuilder;

public interface GiftInfoOrBuilder
extends MessageOrBuilder {
    public boolean hasGiftedBy();

    public UuidAndUsername getGiftedBy();

    public UuidAndUsernameOrBuilder getGiftedByOrBuilder();

    public boolean hasMessage();

    public String getMessage();

    public ByteString getMessageBytes();

    public boolean getIsAnonymous();
}

