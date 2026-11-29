/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.tebex.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface OpenTebexEmbeddedCheckoutMessageOrBuilder
extends MessageOrBuilder {
    public String getBasketIdent();

    public ByteString getBasketIdentBytes();

    public String getLocale();

    public ByteString getLocaleBytes();
}

