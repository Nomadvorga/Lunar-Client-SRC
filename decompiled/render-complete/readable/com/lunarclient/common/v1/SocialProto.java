/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class SocialProto {
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_UserSocial_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_UserSocial_fieldAccessorTable;
    static private Descriptors.FileDescriptor descriptor;

    private SocialProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        SocialProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n\"lunarclient/common/v1/social.proto\u0012\u0015lunarclient.common.v1\"\u0087\u0001\n\nUserSocial\u0012E\n\bplatform\u0018\u0001 \u0001(\u000e2).lunarclient.common.v1.UserSocialPlatformR\bplatform\u0012\u001a\n\busername\u0018\u0002 \u0001(\tR\busername\u0012\u0016\n\u0006avatar\u0018\u0003 \u0001(\tR\u0006avatar*\u00e2\u0001\n\u0012UserSocialPlatform\u0012$\n USER_SOCIAL_PLATFORM_UNSPECIFIED\u0010\u0000\u0012 \n\u001cUSER_SOCIAL_PLATFORM_TWITTER\u0010\u0001\u0012 \n\u001cUSER_SOCIAL_PLATFORM_DISCORD\u0010\u0002\u0012\u001f\n\u001bUSER_SOCIAL_PLATFORM_TWITCH\u0010\u0003\u0012 \n\u001cUSER_SOCIAL_PLATFORM_YOUTUBE\u0010\u0004\u0012\u001f\n\u001bUSER_SOCIAL_PLATFORM_TIKTOK\u0010\u0005B\u009e\u0001\n\u0019com.lunarclient.common.v1B\u000bSocialProtoP\u0001\u00a2\u0002\u0003LCX\u00aa\u0002\u0015Lunarclient.Common.V1\u00ca\u0002\u0015Lunarclient\\Common\\V1\u00e2\u0002!Lunarclient\\Common\\V1\\GPBMetadata\u00ea\u0002\u0017Lunarclient::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_common_v1_UserSocial_descriptor = SocialProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_common_v1_UserSocial_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_UserSocial_descriptor, new String[]{"Platform", "Username", "Avatar"});
    }
}

