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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.GiftInfoOrBuilder;
import com.lunarclient.common.v1.GiftProto;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.common.v1.UuidAndUsernameOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class GiftInfo
extends GeneratedMessageV3
implements GiftInfoOrBuilder {
    final static private long serialVersionUID = 0L;
    private int bitField0_;
    public final static int GIFTED_BY_FIELD_NUMBER = 1;
    private UuidAndUsername giftedBy_;
    public final static int MESSAGE_FIELD_NUMBER = 2;
    private volatile Object message_ = "";
    public final static int IS_ANONYMOUS_FIELD_NUMBER = 3;
    private boolean isAnonymous_ = false;
    private byte memoizedIsInitialized = -1;
    final static private GiftInfo DEFAULT_INSTANCE = new GiftInfo();
    final static private Parser<GiftInfo> PARSER = new AbstractParser<GiftInfo>(){

        @Override
        public GiftInfo com_lunarclient_common_v1_GiftInfo_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = GiftInfo.newBuilder();
            try {
                builder.com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_GiftInfo_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_GiftInfo_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_GiftInfo_buildPartial());
            }
            return builder.com_lunarclient_common_v1_GiftInfo_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_GiftInfo_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private GiftInfo(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private GiftInfo() {
        super();
        this.message_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new GiftInfo();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return GiftProto.internal_static_lunarclient_common_v1_GiftInfo_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return GiftProto.internal_static_lunarclient_common_v1_GiftInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(GiftInfo.class, Builder.class);
    }

    @Override
    public boolean hasGiftedBy() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public UuidAndUsername getGiftedBy() {
        return this.giftedBy_ == null ? UuidAndUsername.getDefaultInstance() : this.giftedBy_;
    }

    @Override
    public UuidAndUsernameOrBuilder getGiftedByOrBuilder() {
        return this.giftedBy_ == null ? UuidAndUsername.getDefaultInstance() : this.giftedBy_;
    }

    @Override
    public boolean hasMessage() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public String getMessage() {
        Object object = this.message_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.message_ = string;
        return string;
    }

    @Override
    public ByteString getMessageBytes() {
        Object object = this.message_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.message_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean getIsAnonymous() {
        return this.isAnonymous_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getGiftedBy());
        }
        if ((this.bitField0_ & 2) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.message_);
        }
        if (this.isAnonymous_) {
            codedOutputStream.writeBool(3, this.isAnonymous_);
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(1, this.getGiftedBy());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += GeneratedMessageV3.computeStringSize(2, this.message_);
        }
        if (this.isAnonymous_) {
            n += CodedOutputStream.computeBoolSize(3, this.isAnonymous_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof GiftInfo)) {
            return super.equals(object);
        }
        GiftInfo giftInfo = (GiftInfo)object;
        if (this.hasGiftedBy() != giftInfo.hasGiftedBy()) {
            return false;
        }
        if (this.hasGiftedBy() && !this.getGiftedBy().equals(giftInfo.getGiftedBy())) {
            return false;
        }
        if (this.hasMessage() != giftInfo.hasMessage()) {
            return false;
        }
        if (this.hasMessage() && !this.getMessage().equals(giftInfo.getMessage())) {
            return false;
        }
        if (this.getIsAnonymous() != giftInfo.getIsAnonymous()) {
            return false;
        }
        return this.getUnknownFields().equals(giftInfo.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + GiftInfo.getDescriptor().hashCode();
        if (this.hasGiftedBy()) {
            n = 37 * n + 1;
            n = 53 * n + this.getGiftedBy().hashCode();
        }
        if (this.hasMessage()) {
            n = 37 * n + 2;
            n = 53 * n + this.getMessage().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getIsAnonymous());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static GiftInfo parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static GiftInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static GiftInfo parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static GiftInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static GiftInfo parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static GiftInfo parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static GiftInfo parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static GiftInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GiftInfo parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GiftInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GiftInfo parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static GiftInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_GiftInfo$Builder_newBuilderForType() {
        return GiftInfo.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_GiftInfo$Builder_toBuilder();
    }

    public static Builder newBuilder(GiftInfo giftInfo) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_GiftInfo$Builder_toBuilder().mergeFrom(giftInfo);
    }

    @Override
    public Builder com_lunarclient_common_v1_GiftInfo$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_GiftInfo$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static GiftInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<GiftInfo> parser() {
        return PARSER;
    }

    public Parser<GiftInfo> getParserForType() {
        return PARSER;
    }

    @Override
    public GiftInfo com_lunarclient_common_v1_GiftInfo_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_GiftInfo$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_GiftInfo$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_GiftInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_GiftInfo$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_GiftInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_GiftInfo_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_GiftInfo_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements GiftInfoOrBuilder {
        private int bitField0_;
        private UuidAndUsername giftedBy_;
        private SingleFieldBuilderV3<UuidAndUsername, UuidAndUsername.Builder, UuidAndUsernameOrBuilder> giftedByBuilder_;
        private Object message_ = "";
        private boolean isAnonymous_;

        public static final Descriptors.Descriptor getDescriptor() {
            return GiftProto.internal_static_lunarclient_common_v1_GiftInfo_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GiftProto.internal_static_lunarclient_common_v1_GiftInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(GiftInfo.class, Builder.class);
        }

        private Builder() {
            super();
            this.maybeForceBuilderInitialization();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (alwaysUseFieldBuilders) {
                this.getGiftedByFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.giftedBy_ = null;
            if (this.giftedByBuilder_ != null) {
                this.giftedByBuilder_.dispose();
                this.giftedByBuilder_ = null;
            }
            this.message_ = "";
            this.isAnonymous_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return GiftProto.internal_static_lunarclient_common_v1_GiftInfo_descriptor;
        }

        @Override
        public GiftInfo com_lunarclient_common_v1_GiftInfo_getDefaultInstanceForType() {
            return GiftInfo.getDefaultInstance();
        }

        @Override
        public GiftInfo com_lunarclient_common_v1_GiftInfo_build() {
            GiftInfo giftInfo = this.com_lunarclient_common_v1_GiftInfo_buildPartial();
            if (!giftInfo.isInitialized()) {
                throw Builder.newUninitializedMessageException(giftInfo);
            }
            return giftInfo;
        }

        @Override
        public GiftInfo com_lunarclient_common_v1_GiftInfo_buildPartial() {
            GiftInfo giftInfo = new GiftInfo(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(giftInfo);
            }
            this.onBuilt();
            return giftInfo;
        }

        private void buildPartial0(GiftInfo giftInfo) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                giftInfo.giftedBy_ = this.giftedByBuilder_ == null ? this.giftedBy_ : this.giftedByBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                giftInfo.message_ = this.message_;
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                giftInfo.isAnonymous_ = this.isAnonymous_;
            }
            GiftInfo giftInfo2 = giftInfo;
            giftInfo2.bitField0_ = giftInfo2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(Message message) {
            if (message instanceof GiftInfo) {
                return this.mergeFrom((GiftInfo)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(GiftInfo giftInfo) {
            if (giftInfo == GiftInfo.getDefaultInstance()) {
                return this;
            }
            if (giftInfo.hasGiftedBy()) {
                this.mergeGiftedBy(giftInfo.getGiftedBy());
            }
            if (giftInfo.hasMessage()) {
                this.message_ = giftInfo.message_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (giftInfo.getIsAnonymous()) {
                this.setIsAnonymous(giftInfo.getIsAnonymous());
            }
            this.com_lunarclient_common_v1_GiftInfo$Builder_mergeUnknownFields(giftInfo.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 10: {
                            codedInputStream.readMessage(this.getGiftedByFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            this.message_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.isAnonymous_ = codedInputStream.readBool();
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
        public boolean hasGiftedBy() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public UuidAndUsername getGiftedBy() {
            if (this.giftedByBuilder_ == null) {
                return this.giftedBy_ == null ? UuidAndUsername.getDefaultInstance() : this.giftedBy_;
            }
            return this.giftedByBuilder_.getMessage();
        }

        public Builder setGiftedBy(UuidAndUsername uuidAndUsername) {
            if (this.giftedByBuilder_ == null) {
                if (uuidAndUsername == null) {
                    throw new NullPointerException();
                }
                this.giftedBy_ = uuidAndUsername;
            } else {
                this.giftedByBuilder_.setMessage(uuidAndUsername);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setGiftedBy(UuidAndUsername.Builder builder) {
            if (this.giftedByBuilder_ == null) {
                this.giftedBy_ = builder.com_lunarclient_common_v1_UuidAndUsername_build();
            } else {
                this.giftedByBuilder_.setMessage(builder.com_lunarclient_common_v1_UuidAndUsername_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeGiftedBy(UuidAndUsername uuidAndUsername) {
            if (this.giftedByBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.giftedBy_ != null && this.giftedBy_ != UuidAndUsername.getDefaultInstance()) {
                    this.getGiftedByBuilder().mergeFrom(uuidAndUsername);
                } else {
                    this.giftedBy_ = uuidAndUsername;
                }
            } else {
                this.giftedByBuilder_.mergeFrom(uuidAndUsername);
            }
            if (this.giftedBy_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearGiftedBy() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.giftedBy_ = null;
            if (this.giftedByBuilder_ != null) {
                this.giftedByBuilder_.dispose();
                this.giftedByBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public UuidAndUsername.Builder getGiftedByBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getGiftedByFieldBuilder().getBuilder();
        }

        @Override
        public UuidAndUsernameOrBuilder getGiftedByOrBuilder() {
            if (this.giftedByBuilder_ != null) {
                return this.giftedByBuilder_.getMessageOrBuilder();
            }
            return this.giftedBy_ == null ? UuidAndUsername.getDefaultInstance() : this.giftedBy_;
        }

        private SingleFieldBuilderV3<UuidAndUsername, UuidAndUsername.Builder, UuidAndUsernameOrBuilder> getGiftedByFieldBuilder() {
            if (this.giftedByBuilder_ == null) {
                this.giftedByBuilder_ = new SingleFieldBuilderV3(this.getGiftedBy(), this.getParentForChildren(), this.isClean());
                this.giftedBy_ = null;
            }
            return this.giftedByBuilder_;
        }

        @Override
        public boolean hasMessage() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public String getMessage() {
            Object object = this.message_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.message_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getMessageBytes() {
            Object object = this.message_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.message_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setMessage(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.message_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearMessage() {
            this.message_ = GiftInfo.getDefaultInstance().getMessage();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setMessageBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            GiftInfo.checkByteStringIsUtf8(byteString);
            this.message_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getIsAnonymous() {
            return this.isAnonymous_;
        }

        public Builder setIsAnonymous(boolean bl) {
            this.isAnonymous_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearIsAnonymous() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.isAnonymous_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_GiftInfo$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_GiftInfo$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_GiftInfo_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_GiftInfo_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_GiftInfo_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_GiftInfo_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_GiftInfo_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_GiftInfo_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_GiftInfo$Builder_clone();
        }
    }
}

