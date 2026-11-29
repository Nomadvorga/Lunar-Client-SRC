/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface LauncherVersionOrBuilder
extends MessageOrBuilder {
    public String getSemver();

    public ByteString getSemverBytes();
}

