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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidAndUsernameOrBuilder;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.common.v1.UuidProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UuidAndUsername
extends GeneratedMessageV3
implements UuidAndUsernameOrBuilder {
    final static private long serialVersionUID = 0L;
    private int bitField0_;
    public final static int UUID_FIELD_NUMBER = 1;
    private Uuid uuid_;
    public final static int USERNAME_FIELD_NUMBER = 2;
    private volatile Object username_ = "";
    private byte memoizedIsInitialized = -1;
    final static private UuidAndUsername DEFAULT_INSTANCE = new UuidAndUsername();
    final static private Parser<UuidAndUsername> PARSER = new AbstractParser<UuidAndUsername>(){

        @Override
        public UuidAndUsername com_lunarclient_common_v1_UuidAndUsername_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UuidAndUsername.newBuilder();
            try {
                builder.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_UuidAndUsername_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_UuidAndUsername_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_UuidAndUsername_buildPartial());
            }
            return builder.com_lunarclient_common_v1_UuidAndUsername_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UuidAndUsername_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UuidAndUsername(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UuidAndUsername() {
        super();
        this.username_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UuidAndUsername();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return UuidProto.internal_static_lunarclient_common_v1_UuidAndUsername_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return UuidProto.internal_static_lunarclient_common_v1_UuidAndUsername_fieldAccessorTable.ensureFieldAccessorsInitialized(UuidAndUsername.class, Builder.class);
    }

    @Override
    public boolean hasUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getUuid() {
        return this.uuid_ == null ? Uuid.getDefaultInstance() : this.uuid_;
    }

    @Override
    public UuidOrBuilder getUuidOrBuilder() {
        return this.uuid_ == null ? Uuid.getDefaultInstance() : this.uuid_;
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
            codedOutputStream.writeMessage(1, this.getUuid());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.username_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.username_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getUuid());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.username_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.username_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UuidAndUsername)) {
            return super.equals(object);
        }
        UuidAndUsername uuidAndUsername = (UuidAndUsername)object;
        if (this.hasUuid() != uuidAndUsername.hasUuid()) {
            return false;
        }
        if (this.hasUuid() && !this.getUuid().equals(uuidAndUsername.getUuid())) {
            return false;
        }
        if (!this.getUsername().equals(uuidAndUsername.getUsername())) {
            return false;
        }
        return this.getUnknownFields().equals(uuidAndUsername.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UuidAndUsername.getDescriptor().hashCode();
        if (this.hasUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getUuid().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.getUsername().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UuidAndUsername parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UuidAndUsername parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UuidAndUsername parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UuidAndUsername parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UuidAndUsername parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UuidAndUsername parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UuidAndUsername parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UuidAndUsername parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UuidAndUsername parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UuidAndUsername parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UuidAndUsername parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UuidAndUsername parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_newBuilderForType() {
        return UuidAndUsername.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_UuidAndUsername$Builder_toBuilder();
    }

    public static Builder newBuilder(UuidAndUsername uuidAndUsername) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_UuidAndUsername$Builder_toBuilder().mergeFrom(uuidAndUsername);
    }

    @Override
    public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_UuidAndUsername$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UuidAndUsername getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UuidAndUsername> parser() {
        return PARSER;
    }

    public Parser<UuidAndUsername> getParserForType() {
        return PARSER;
    }

    @Override
    public UuidAndUsername com_lunarclient_common_v1_UuidAndUsername_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_UuidAndUsername$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_UuidAndUsername$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_UuidAndUsername$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_UuidAndUsername$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_UuidAndUsername$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_UuidAndUsername_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_UuidAndUsername_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UuidAndUsernameOrBuilder {
        private int bitField0_;
        private Uuid uuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> uuidBuilder_;
        private Object username_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return UuidProto.internal_static_lunarclient_common_v1_UuidAndUsername_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UuidProto.internal_static_lunarclient_common_v1_UuidAndUsername_fieldAccessorTable.ensureFieldAccessorsInitialized(UuidAndUsername.class, Builder.class);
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
                this.getUuidFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.uuid_ = null;
            if (this.uuidBuilder_ != null) {
                this.uuidBuilder_.dispose();
                this.uuidBuilder_ = null;
            }
            this.username_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return UuidProto.internal_static_lunarclient_common_v1_UuidAndUsername_descriptor;
        }

        @Override
        public UuidAndUsername com_lunarclient_common_v1_UuidAndUsername_getDefaultInstanceForType() {
            return UuidAndUsername.getDefaultInstance();
        }

        @Override
        public UuidAndUsername com_lunarclient_common_v1_UuidAndUsername_build() {
            UuidAndUsername uuidAndUsername = this.com_lunarclient_common_v1_UuidAndUsername_buildPartial();
            if (!uuidAndUsername.isInitialized()) {
                throw Builder.newUninitializedMessageException(uuidAndUsername);
            }
            return uuidAndUsername;
        }

        @Override
        public UuidAndUsername com_lunarclient_common_v1_UuidAndUsername_buildPartial() {
            UuidAndUsername uuidAndUsername = new UuidAndUsername(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(uuidAndUsername);
            }
            this.onBuilt();
            return uuidAndUsername;
        }

        private void buildPartial0(UuidAndUsername uuidAndUsername) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                uuidAndUsername.uuid_ = this.uuidBuilder_ == null ? this.uuid_ : this.uuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                uuidAndUsername.username_ = this.username_;
            }
            UuidAndUsername uuidAndUsername2 = uuidAndUsername;
            uuidAndUsername2.bitField0_ = uuidAndUsername2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(Message message) {
            if (message instanceof UuidAndUsername) {
                return this.mergeFrom((UuidAndUsername)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UuidAndUsername uuidAndUsername) {
            if (uuidAndUsername == UuidAndUsername.getDefaultInstance()) {
                return this;
            }
            if (uuidAndUsername.hasUuid()) {
                this.mergeUuid(uuidAndUsername.getUuid());
            }
            if (!uuidAndUsername.getUsername().isEmpty()) {
                this.username_ = uuidAndUsername.username_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeUnknownFields(uuidAndUsername.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block10: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block10;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            this.username_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block10;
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
        public boolean hasUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getUuid() {
            if (this.uuidBuilder_ == null) {
                return this.uuid_ == null ? Uuid.getDefaultInstance() : this.uuid_;
            }
            return this.uuidBuilder_.getMessage();
        }

        public Builder setUuid(Uuid uuid) {
            if (this.uuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.uuid_ = uuid;
            } else {
                this.uuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setUuid(Uuid.Builder builder) {
            if (this.uuidBuilder_ == null) {
                this.uuid_ = builder.com_lunarclient_common_v1_Uuid_build();
            } else {
                this.uuidBuilder_.setMessage(builder.com_lunarclient_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeUuid(Uuid uuid) {
            if (this.uuidBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.uuid_ != null && this.uuid_ != Uuid.getDefaultInstance()) {
                    this.getUuidBuilder().mergeFrom(uuid);
                } else {
                    this.uuid_ = uuid;
                }
            } else {
                this.uuidBuilder_.mergeFrom(uuid);
            }
            if (this.uuid_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearUuid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.uuid_ = null;
            if (this.uuidBuilder_ != null) {
                this.uuidBuilder_.dispose();
                this.uuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getUuidBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getUuidOrBuilder() {
            if (this.uuidBuilder_ != null) {
                return this.uuidBuilder_.getMessageOrBuilder();
            }
            return this.uuid_ == null ? Uuid.getDefaultInstance() : this.uuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getUuidFieldBuilder() {
            if (this.uuidBuilder_ == null) {
                this.uuidBuilder_ = new SingleFieldBuilderV3(this.getUuid(), this.getParentForChildren(), this.isClean());
                this.uuid_ = null;
            }
            return this.uuidBuilder_;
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
            this.username_ = UuidAndUsername.getDefaultInstance().getUsername();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setUsernameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UuidAndUsername.checkByteStringIsUtf8(byteString);
            this.username_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_UuidAndUsername$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_UuidAndUsername$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_UuidAndUsername_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_UuidAndUsername_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_UuidAndUsername_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_UuidAndUsername_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_UuidAndUsername_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_UuidAndUsername_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_UuidAndUsername$Builder_clone();
        }
    }
}

