/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.common.v1.SocialProto;

public enum UserSocialPlatform implements ProtocolMessageEnum
{
    USER_SOCIAL_PLATFORM_UNSPECIFIED(0),
    USER_SOCIAL_PLATFORM_TWITTER(1),
    USER_SOCIAL_PLATFORM_DISCORD(2),
    USER_SOCIAL_PLATFORM_TWITCH(3),
    USER_SOCIAL_PLATFORM_YOUTUBE(4),
    USER_SOCIAL_PLATFORM_TIKTOK(5),
    UNRECOGNIZED(-1);

    public static final int USER_SOCIAL_PLATFORM_UNSPECIFIED_VALUE = 0;
    public static final int USER_SOCIAL_PLATFORM_TWITTER_VALUE = 1;
    public static final int USER_SOCIAL_PLATFORM_DISCORD_VALUE = 2;
    public static final int USER_SOCIAL_PLATFORM_TWITCH_VALUE = 3;
    public static final int USER_SOCIAL_PLATFORM_YOUTUBE_VALUE = 4;
    public static final int USER_SOCIAL_PLATFORM_TIKTOK_VALUE = 5;
    private static final Internal.EnumLiteMap<UserSocialPlatform> internalValueMap;
    private static final UserSocialPlatform[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static UserSocialPlatform valueOf(int n) {
        return UserSocialPlatform.forNumber(n);
    }

    public static UserSocialPlatform forNumber(int n) {
        switch (n) {
            case 0: {
                return USER_SOCIAL_PLATFORM_UNSPECIFIED;
            }
            case 1: {
                return USER_SOCIAL_PLATFORM_TWITTER;
            }
            case 2: {
                return USER_SOCIAL_PLATFORM_DISCORD;
            }
            case 3: {
                return USER_SOCIAL_PLATFORM_TWITCH;
            }
            case 4: {
                return USER_SOCIAL_PLATFORM_YOUTUBE;
            }
            case 5: {
                return USER_SOCIAL_PLATFORM_TIKTOK;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<UserSocialPlatform> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return UserSocialPlatform.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return UserSocialPlatform.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SocialProto.getDescriptor().getEnumTypes().get(0);
    }

    public static UserSocialPlatform valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != UserSocialPlatform.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private UserSocialPlatform(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<UserSocialPlatform>(){

            @Override
            public UserSocialPlatform findValueByNumber(int n) {
                return UserSocialPlatform.forNumber(n);
            }
        };
        VALUES = UserSocialPlatform.values();
    }
}

