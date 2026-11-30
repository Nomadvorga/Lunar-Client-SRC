/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.serverlink.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

public interface RemoveServerLinkMessageOrBuilder
extends MessageOrBuilder {
    public List<String> getServerLinkIdsList();

    public int getServerLinkIdsCount();

    public String getServerLinkIds(int var1);

    public ByteString getServerLinkIdsBytes(int var1);
}

