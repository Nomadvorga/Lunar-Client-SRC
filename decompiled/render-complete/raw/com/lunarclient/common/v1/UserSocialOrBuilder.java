/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.UserSocialPlatform;

public interface UserSocialOrBuilder
extends MessageOrBuilder {
    public int getPlatformValue();

    public UserSocialPlatform getPlatform();

    public String getUsername();

    public ByteString getUsernameBytes();

    public String getAvatar();

    public ByteString getAvatarBytes();
}

