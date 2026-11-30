/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.modsetting.v1;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.modsetting.v1.InstalledModsRequestOrBuilder;
import com.lunarclient.apollo.modsetting.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class InstalledModsRequest
extends GeneratedMessageV3
implements InstalledModsRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private ByteString requestId_ = ByteString.EMPTY;
    private byte memoizedIsInitialized = (byte)-1;
    private static final InstalledModsRequest DEFAULT_INSTANCE = new InstalledModsRequest();
    private static final Parser<InstalledModsRequest> PARSER = new AbstractParser<InstalledModsRequest>(){

        @Override
        public InstalledModsRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = InstalledModsRequest.newBuilder();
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

    private InstalledModsRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private InstalledModsRequest() {
        super();
        this.requestId_ = ByteString.EMPTY;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new InstalledModsRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(InstalledModsRequest.class, Builder.class);
    }

    @Override
    public ByteString getRequestId() {
        return this.requestId_;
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
        if (!this.requestId_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.requestId_);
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
        if (!this.requestId_.isEmpty()) {
            n += CodedOutputStream.computeBytesSize(1, this.requestId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof InstalledModsRequest)) {
            return super.equals(object);
        }
        InstalledModsRequest installedModsRequest = (InstalledModsRequest)object;
        if (!this.getRequestId().equals(installedModsRequest.getRequestId())) {
            return false;
        }
        return this.getUnknownFields().equals(installedModsRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + InstalledModsRequest.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getRequestId().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static InstalledModsRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InstalledModsRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InstalledModsRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static InstalledModsRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static InstalledModsRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static InstalledModsRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static InstalledModsRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InstalledModsRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InstalledModsRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InstalledModsRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InstalledModsRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InstalledModsRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return InstalledModsRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(InstalledModsRequest installedModsRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(installedModsRequest);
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

    public static InstalledModsRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InstalledModsRequest> parser() {
        return PARSER;
    }

    public Parser<InstalledModsRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public InstalledModsRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements InstalledModsRequestOrBuilder {
        private int bitField0_;
        private ByteString requestId_ = ByteString.EMPTY;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(InstalledModsRequest.class, Builder.class);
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
            this.requestId_ = ByteString.EMPTY;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsRequest_descriptor;
        }

        @Override
        public InstalledModsRequest getDefaultInstanceForType() {
            return InstalledModsRequest.getDefaultInstance();
        }

        @Override
        public InstalledModsRequest build() {
            InstalledModsRequest installedModsRequest = this.buildPartial();
            if (!installedModsRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(installedModsRequest);
            }
            return installedModsRequest;
        }

        @Override
        public InstalledModsRequest buildPartial() {
            InstalledModsRequest installedModsRequest = new InstalledModsRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(installedModsRequest);
            }
            this.onBuilt();
            return installedModsRequest;
        }

        private void buildPartial0(InstalledModsRequest installedModsRequest) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                installedModsRequest.requestId_ = this.requestId_;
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
            if (message instanceof InstalledModsRequest) {
                return this.mergeFrom((InstalledModsRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InstalledModsRequest installedModsRequest) {
            if (installedModsRequest == InstalledModsRequest.getDefaultInstance()) {
                return this;
            }
            if (installedModsRequest.getRequestId() != ByteString.EMPTY) {
                this.setRequestId(installedModsRequest.getRequestId());
            }
            this.mergeUnknownFields(installedModsRequest.getUnknownFields());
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
                block9: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block9;
                        }
                        case 10: {
                            this.requestId_ = codedInputStream.readBytes();
                            this.bitField0_ |= 1;
                            continue block9;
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
        public ByteString getRequestId() {
            return this.requestId_;
        }

        public Builder setRequestId(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            this.requestId_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearRequestId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.requestId_ = InstalledModsRequest.getDefaultInstance().getRequestId();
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

