/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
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
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int UUID_FIELD_NUMBER = 1;
    private Uuid uuid_;
    public static final int USERNAME_FIELD_NUMBER = 2;
    private volatile Object username_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final UuidAndUsername DEFAULT_INSTANCE = new UuidAndUsername();
    private static final Parser<UuidAndUsername> PARSER = new AbstractParser<UuidAndUsername>(){

        @Override
        public UuidAndUsername parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UuidAndUsername.newBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.buildPartial());
            }
            return builder.buildPartial();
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
    public Builder newBuilderForType() {
        return UuidAndUsername.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(UuidAndUsername uuidAndUsername) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(uuidAndUsername);
    }

    @Override
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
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
    public UuidAndUsername getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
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
        public Builder clear() {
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
        public UuidAndUsername getDefaultInstanceForType() {
            return UuidAndUsername.getDefaultInstance();
        }

        @Override
        public UuidAndUsername build() {
            UuidAndUsername uuidAndUsername = this.buildPartial();
            if (!uuidAndUsername.isInitialized()) {
                throw Builder.newUninitializedMessageException(uuidAndUsername);
            }
            return uuidAndUsername;
        }

        @Override
        public UuidAndUsername buildPartial() {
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
        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder mergeFrom(Message message) {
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
            this.mergeUnknownFields(uuidAndUsername.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                this.uuid_ = builder.build();
            } else {
                this.uuidBuilder_.setMessage(builder.build());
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

