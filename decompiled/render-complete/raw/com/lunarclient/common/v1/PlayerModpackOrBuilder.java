/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface PlayerModpackOrBuilder
extends MessageOrBuilder {
    public String getModrinthId();

    public ByteString getModrinthIdBytes();

    public String getName();

    public ByteString getNameBytes();

    public String getIconUrl();

    public ByteString getIconUrlBytes();

    public String getModrinthVersionId();

    public ByteString getModrinthVersionIdBytes();

    public String getCurseforgeId();

    public ByteString getCurseforgeIdBytes();

    public String getCurseforgeFileId();

    public ByteString getCurseforgeFileIdBytes();
}

