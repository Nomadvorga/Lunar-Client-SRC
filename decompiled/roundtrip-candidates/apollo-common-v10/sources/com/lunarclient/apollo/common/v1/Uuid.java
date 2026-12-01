/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.common.v1.UuidProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Uuid
extends GeneratedMessageV3
implements UuidOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int HIGH64_FIELD_NUMBER = 1;
    private long high64_ = 0L;
    public static final int LOW64_FIELD_NUMBER = 2;
    private long low64_ = 0L;
    private byte memoizedIsInitialized = (byte)-1;
    private static final Uuid DEFAULT_INSTANCE = new Uuid();
    private static final Parser<Uuid> PARSER = new AbstractParser<Uuid>(){

        @Override
        public Uuid parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Uuid.newBuilder();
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

    private Uuid(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Uuid() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Uuid();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return UuidProto.internal_static_lunarclient_apollo_common_v1_Uuid_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return UuidProto.internal_static_lunarclient_apollo_common_v1_Uuid_fieldAccessorTable.ensureFieldAccessorsInitialized(Uuid.class, Builder.class);
    }

    @Override
    public long getHigh64() {
        return this.high64_;
    }

    @Override
    public long getLow64() {
        return this.low64_;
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
        if (this.high64_ != 0L) {
            codedOutputStream.writeFixed64(1, this.high64_);
        }
        if (this.low64_ != 0L) {
            codedOutputStream.writeFixed64(2, this.low64_);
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
        if (this.high64_ != 0L) {
            n += CodedOutputStream.computeFixed64Size(1, this.high64_);
        }
        if (this.low64_ != 0L) {
            n += CodedOutputStream.computeFixed64Size(2, this.low64_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Uuid)) {
            return super.equals(object);
        }
        Uuid uuid = (Uuid)object;
        if (this.getHigh64() != uuid.getHigh64()) {
            return false;
        }
        if (this.getLow64() != uuid.getLow64()) {
            return false;
        }
        return this.getUnknownFields().equals(uuid.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Uuid.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Internal.hashLong(this.getHigh64());
        n = 37 * n + 2;
        n = 53 * n + Internal.hashLong(this.getLow64());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Uuid parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Uuid parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Uuid parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Uuid parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Uuid parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Uuid parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Uuid parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Uuid parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Uuid parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Uuid parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Uuid parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Uuid parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return Uuid.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Uuid uuid) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(uuid);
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

    public static Uuid getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Uuid> parser() {
        return PARSER;
    }

    public Parser<Uuid> getParserForType() {
        return PARSER;
    }

    @Override
    public Uuid getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UuidOrBuilder {
        private int bitField0_;
        private long high64_;
        private long low64_;

        public static final Descriptors.Descriptor getDescriptor() {
            return UuidProto.internal_static_lunarclient_apollo_common_v1_Uuid_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UuidProto.internal_static_lunarclient_apollo_common_v1_Uuid_fieldAccessorTable.ensureFieldAccessorsInitialized(Uuid.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.high64_ = 0L;
            this.low64_ = 0L;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return UuidProto.internal_static_lunarclient_apollo_common_v1_Uuid_descriptor;
        }

        @Override
        public Uuid getDefaultInstanceForType() {
            return Uuid.getDefaultInstance();
        }

        @Override
        public Uuid build() {
            Uuid uuid = this.buildPartial();
            if (!uuid.isInitialized()) {
                throw Builder.newUninitializedMessageException(uuid);
            }
            return uuid;
        }

        @Override
        public Uuid buildPartial() {
            Uuid uuid = new Uuid(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(uuid);
            }
            this.onBuilt();
            return uuid;
        }

        private void buildPartial0(Uuid uuid) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                uuid.high64_ = this.high64_;
            }
            if ((n & 2) != 0) {
                uuid.low64_ = this.low64_;
            }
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
            if (message instanceof Uuid) {
                return this.mergeFrom((Uuid)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Uuid uuid) {
            if (uuid == Uuid.getDefaultInstance()) {
                return this;
            }
            if (uuid.getHigh64() != 0L) {
                this.setHigh64(uuid.getHigh64());
            }
            if (uuid.getLow64() != 0L) {
                this.setLow64(uuid.getLow64());
            }
            this.mergeUnknownFields(uuid.getUnknownFields());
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
                        case 9: {
                            this.high64_ = codedInputStream.readFixed64();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 17: {
                            this.low64_ = codedInputStream.readFixed64();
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
        public long getHigh64() {
            return this.high64_;
        }

        public Builder setHigh64(long l) {
            this.high64_ = l;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearHigh64() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.high64_ = 0L;
            this.onChanged();
            return this;
        }

        @Override
        public long getLow64() {
            return this.low64_;
        }

        public Builder setLow64(long l) {
            this.low64_ = l;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearLow64() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.low64_ = 0L;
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

