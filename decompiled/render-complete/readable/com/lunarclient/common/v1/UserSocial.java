/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.SocialProto;
import com.lunarclient.common.v1.UserSocialOrBuilder;
import com.lunarclient.common.v1.UserSocialPlatform;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UserSocial
extends GeneratedMessageV3
implements UserSocialOrBuilder {
    final static private long serialVersionUID = 0L;
    public final static int PLATFORM_FIELD_NUMBER = 1;
    private int platform_ = 0;
    public final static int USERNAME_FIELD_NUMBER = 2;
    private volatile Object username_ = "";
    public final static int AVATAR_FIELD_NUMBER = 3;
    private volatile Object avatar_ = "";
    private byte memoizedIsInitialized = -1;
    final static private UserSocial DEFAULT_INSTANCE = new UserSocial();
    final static private Parser<UserSocial> PARSER = new AbstractParser<UserSocial>(){

        @Override
        public UserSocial com_lunarclient_common_v1_UserSocial_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UserSocial.newBuilder();
            try {
                builder.com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_UserSocial_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_UserSocial_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_UserSocial_buildPartial());
            }
            return builder.com_lunarclient_common_v1_UserSocial_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UserSocial_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UserSocial(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UserSocial() {
        super();
        this.platform_ = 0;
        this.username_ = "";
        this.avatar_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UserSocial();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SocialProto.internal_static_lunarclient_common_v1_UserSocial_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SocialProto.internal_static_lunarclient_common_v1_UserSocial_fieldAccessorTable.ensureFieldAccessorsInitialized(UserSocial.class, Builder.class);
    }

    @Override
    public int getPlatformValue() {
        return this.platform_;
    }

    @Override
    public UserSocialPlatform getPlatform() {
        UserSocialPlatform userSocialPlatform = UserSocialPlatform.forNumber(this.platform_);
        return userSocialPlatform == null ? UserSocialPlatform.UNRECOGNIZED : userSocialPlatform;
    }

    @Override
    public String getUsername() {
        Object object = this.username_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.username_ = string;
        return string;
    }

    @Override
    public ByteString getUsernameBytes() {
        Object object = this.username_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.username_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getAvatar() {
        Object object = this.avatar_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.avatar_ = string;
        return string;
    }

    @Override
    public ByteString getAvatarBytes() {
        Object object = this.avatar_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.avatar_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public final boolean isInitialized() {
        byte by = this.memoizedIsInitialized;
        if (by == 1) {
            return true;
        }
        if (by == 0) {
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    @Override
    public void writeTo(CodedOutputStream codedOutputStream) {
        if (this.platform_ != UserSocialPlatform.USER_SOCIAL_PLATFORM_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.platform_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.username_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.username_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.avatar_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.avatar_);
        }
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n = this.memoizedSize;
        if (n != -1) {
            return n;
        }
        n = 0;
        if (this.platform_ != UserSocialPlatform.USER_SOCIAL_PLATFORM_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.platform_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.username_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.username_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.avatar_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.avatar_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UserSocial)) {
            return super.equals(object);
        }
        UserSocial userSocial = (UserSocial)object;
        if (this.platform_ != userSocial.platform_) {
            return false;
        }
        if (!this.getUsername().equals(userSocial.getUsername())) {
            return false;
        }
        if (!this.getAvatar().equals(userSocial.getAvatar())) {
            return false;
        }
        return this.getUnknownFields().equals(userSocial.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UserSocial.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.platform_;
        n = 37 * n + 2;
        n = 53 * n + this.getUsername().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getAvatar().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UserSocial parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UserSocial parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UserSocial parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UserSocial parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UserSocial parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UserSocial parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UserSocial parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UserSocial parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UserSocial parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UserSocial parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UserSocial parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UserSocial parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_UserSocial$Builder_newBuilderForType() {
        return UserSocial.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_UserSocial$Builder_toBuilder();
    }

    public static Builder newBuilder(UserSocial userSocial) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_UserSocial$Builder_toBuilder().mergeFrom(userSocial);
    }

    @Override
    public Builder com_lunarclient_common_v1_UserSocial$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_UserSocial$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UserSocial getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UserSocial> parser() {
        return PARSER;
    }

    public Parser<UserSocial> getParserForType() {
        return PARSER;
    }

    @Override
    public UserSocial com_lunarclient_common_v1_UserSocial_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_UserSocial$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_UserSocial$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_UserSocial$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_UserSocial$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_UserSocial$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_UserSocial_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_UserSocial_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UserSocialOrBuilder {
        private int bitField0_;
        private int platform_ = 0;
        private Object username_ = "";
        private Object avatar_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SocialProto.internal_static_lunarclient_common_v1_UserSocial_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SocialProto.internal_static_lunarclient_common_v1_UserSocial_fieldAccessorTable.ensureFieldAccessorsInitialized(UserSocial.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.platform_ = 0;
            this.username_ = "";
            this.avatar_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SocialProto.internal_static_lunarclient_common_v1_UserSocial_descriptor;
        }

        @Override
        public UserSocial com_lunarclient_common_v1_UserSocial_getDefaultInstanceForType() {
            return UserSocial.getDefaultInstance();
        }

        @Override
        public UserSocial com_lunarclient_common_v1_UserSocial_build() {
            UserSocial userSocial = this.com_lunarclient_common_v1_UserSocial_buildPartial();
            if (!userSocial.isInitialized()) {
                throw Builder.newUninitializedMessageException(userSocial);
            }
            return userSocial;
        }

        @Override
        public UserSocial com_lunarclient_common_v1_UserSocial_buildPartial() {
            UserSocial userSocial = new UserSocial(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(userSocial);
            }
            this.onBuilt();
            return userSocial;
        }

        private void buildPartial0(UserSocial userSocial) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                userSocial.platform_ = this.platform_;
            }
            if ((n & 2) != 0) {
                userSocial.username_ = this.username_;
            }
            if ((n & 4) != 0) {
                userSocial.avatar_ = this.avatar_;
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(Message message) {
            if (message instanceof UserSocial) {
                return this.mergeFrom((UserSocial)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UserSocial userSocial) {
            if (userSocial == UserSocial.getDefaultInstance()) {
                return this;
            }
            if (userSocial.platform_ != 0) {
                this.setPlatformValue(userSocial.getPlatformValue());
            }
            if (!userSocial.getUsername().isEmpty()) {
                this.username_ = userSocial.username_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!userSocial.getAvatar().isEmpty()) {
                this.avatar_ = userSocial.avatar_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            this.com_lunarclient_common_v1_UserSocial$Builder_mergeUnknownFields(userSocial.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 8: {
                            this.platform_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            this.username_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 26: {
                            this.avatar_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
                            continue block11;
                        }
                    }
                    if (super.parseUnknownField(codedInputStream, extensionRegistryLite, n)) continue;
                    bl = true;
                }
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.unwrapIOException();
            }
            finally {
                this.onChanged();
            }
            return this;
        }

        @Override
        public int getPlatformValue() {
            return this.platform_;
        }

        public Builder setPlatformValue(int n) {
            this.platform_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public UserSocialPlatform getPlatform() {
            UserSocialPlatform userSocialPlatform = UserSocialPlatform.forNumber(this.platform_);
            return userSocialPlatform == null ? UserSocialPlatform.UNRECOGNIZED : userSocialPlatform;
        }

        public Builder setPlatform(UserSocialPlatform userSocialPlatform) {
            if (userSocialPlatform == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.platform_ = userSocialPlatform.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearPlatform() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.platform_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public String getUsername() {
            Object object = this.username_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.username_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getUsernameBytes() {
            Object object = this.username_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.username_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setUsername(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.username_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearUsername() {
            this.username_ = UserSocial.getDefaultInstance().getUsername();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setUsernameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UserSocial.checkByteStringIsUtf8(byteString);
            this.username_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public String getAvatar() {
            Object object = this.avatar_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.avatar_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getAvatarBytes() {
            Object object = this.avatar_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.avatar_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setAvatar(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.avatar_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearAvatar() {
            this.avatar_ = UserSocial.getDefaultInstance().getAvatar();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setAvatarBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UserSocial.checkByteStringIsUtf8(byteString);
            this.avatar_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_UserSocial$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_UserSocial$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_UserSocial_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_UserSocial_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_UserSocial_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_UserSocial_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_UserSocial_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_UserSocial_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UserSocial$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_UserSocial$Builder_clone();
        }
    }
}

