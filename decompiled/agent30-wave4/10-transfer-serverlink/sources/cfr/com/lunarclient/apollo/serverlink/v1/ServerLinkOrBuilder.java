/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.serverlink.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface ServerLinkOrBuilder
extends MessageOrBuilder {
    public String getId();

    public ByteString getIdBytes();

    public String getDisplayNameAdventureJsonLines();

    public ByteString getDisplayNameAdventureJsonLinesBytes();

    public String getUrl();

    public ByteString getUrlBytes();
}

