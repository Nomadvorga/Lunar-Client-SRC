/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface LunarClientVersionOrBuilder
extends MessageOrBuilder {
    public String getGitBranch();

    public ByteString getGitBranchBytes();

    public String getGitCommit();

    public ByteString getGitCommitBytes();

    public String getSemver();

    public ByteString getSemverBytes();
}

