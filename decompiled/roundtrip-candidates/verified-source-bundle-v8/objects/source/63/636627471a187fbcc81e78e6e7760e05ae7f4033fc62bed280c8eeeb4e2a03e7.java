/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.transfer.v1.PingData;
import com.lunarclient.apollo.transfer.v1.PingDataOrBuilder;
import com.lunarclient.apollo.transfer.v1.PingResponseOrBuilder;
import com.lunarclient.apollo.transfer.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PingResponse
extends GeneratedMessageV3
implements PingResponseOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private ByteString requestId_ = ByteString.EMPTY;
    public static final int PING_DATA_FIELD_NUMBER = 2;
    private List<PingData> pingData_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final PingResponse DEFAULT_INSTANCE = new PingResponse();
    private static final Parser<PingResponse> PARSER = new AbstractParser<PingResponse>(){

        @Override
        public PingResponse parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PingResponse.newBuilder();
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

    private PingResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PingResponse() {
        super();
        this.requestId_ = ByteString.EMPTY;
        this.pingData_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PingResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(PingResponse.class, Builder.class);
    }

    @Override
    public ByteString getRequestId() {
        return this.requestId_;
    }

    @Override
    public List<PingData> getPingDataList() {
        return this.pingData_;
    }

    @Override
    public List<? extends PingDataOrBuilder> getPingDataOrBuilderList() {
        return this.pingData_;
    }

    @Override
    public int getPingDataCount() {
        return this.pingData_.size();
    }

    @Override
    public PingData getPingData(int n) {
        return this.pingData_.get(n);
    }

    @Override
    public PingDataOrBuilder getPingDataOrBuilder(int n) {
        return this.pingData_.get(n);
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
        for (int i = 0; i < this.pingData_.size(); ++i) {
            codedOutputStream.writeMessage(2, this.pingData_.get(i));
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
        for (int i = 0; i < this.pingData_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(2, this.pingData_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PingResponse)) {
            return super.equals(object);
        }
        PingResponse pingResponse = (PingResponse)object;
        if (!this.getRequestId().equals(pingResponse.getRequestId())) {
            return false;
        }
        if (!this.getPingDataList().equals(pingResponse.getPingDataList())) {
            return false;
        }
        return this.getUnknownFields().equals(pingResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PingResponse.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getRequestId().hashCode();
        if (this.getPingDataCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getPingDataList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PingResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PingResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PingResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PingResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PingResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PingResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PingResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PingResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PingResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PingResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PingResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PingResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return PingResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(PingResponse pingResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(pingResponse);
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

    public static PingResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PingResponse> parser() {
        return PARSER;
    }

    public Parser<PingResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public PingResponse getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PingResponseOrBuilder {
        private int bitField0_;
        private ByteString requestId_ = ByteString.EMPTY;
        private List<PingData> pingData_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<PingData, PingData.Builder, PingDataOrBuilder> pingDataBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(PingResponse.class, Builder.class);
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
            if (this.pingDataBuilder_ == null) {
                this.pingData_ = Collections.emptyList();
            } else {
                this.pingData_ = null;
                this.pingDataBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFD;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingResponse_descriptor;
        }

        @Override
        public PingResponse getDefaultInstanceForType() {
            return PingResponse.getDefaultInstance();
        }

        @Override
        public PingResponse build() {
            PingResponse pingResponse = this.buildPartial();
            if (!pingResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(pingResponse);
            }
            return pingResponse;
        }

        @Override
        public PingResponse buildPartial() {
            PingResponse pingResponse = new PingResponse(this);
            this.buildPartialRepeatedFields(pingResponse);
            if (this.bitField0_ != 0) {
                this.buildPartial0(pingResponse);
            }
            this.onBuilt();
            return pingResponse;
        }

        private void buildPartialRepeatedFields(PingResponse pingResponse) {
            if (this.pingDataBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.pingData_ = Collections.unmodifiableList(this.pingData_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                pingResponse.pingData_ = this.pingData_;
            } else {
                pingResponse.pingData_ = this.pingDataBuilder_.build();
            }
        }

        private void buildPartial0(PingResponse pingResponse) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                pingResponse.requestId_ = this.requestId_;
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
            if (message instanceof PingResponse) {
                return this.mergeFrom((PingResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PingResponse pingResponse) {
            if (pingResponse == PingResponse.getDefaultInstance()) {
                return this;
            }
            if (pingResponse.getRequestId() != ByteString.EMPTY) {
                this.setRequestId(pingResponse.getRequestId());
            }
            if (this.pingDataBuilder_ == null) {
                if (!pingResponse.pingData_.isEmpty()) {
                    if (this.pingData_.isEmpty()) {
                        this.pingData_ = pingResponse.pingData_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensurePingDataIsMutable();
                        this.pingData_.addAll(pingResponse.pingData_);
                    }
                    this.onChanged();
                }
            } else if (!pingResponse.pingData_.isEmpty()) {
                if (this.pingDataBuilder_.isEmpty()) {
                    this.pingDataBuilder_.dispose();
                    this.pingDataBuilder_ = null;
                    this.pingData_ = pingResponse.pingData_;
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.pingDataBuilder_ = alwaysUseFieldBuilders ? this.getPingDataFieldBuilder() : null;
                } else {
                    this.pingDataBuilder_.addAllMessages(pingResponse.pingData_);
                }
            }
            this.mergeUnknownFields(pingResponse.getUnknownFields());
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
                            this.requestId_ = codedInputStream.readBytes();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            PingData pingData = codedInputStream.readMessage(PingData.parser(), extensionRegistryLite);
                            if (this.pingDataBuilder_ == null) {
                                this.ensurePingDataIsMutable();
                                this.pingData_.add(pingData);
                                continue block10;
                            }
                            this.pingDataBuilder_.addMessage(pingData);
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
            this.requestId_ = PingResponse.getDefaultInstance().getRequestId();
            this.onChanged();
            return this;
        }

        private void ensurePingDataIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.pingData_ = new ArrayList<PingData>(this.pingData_);
                this.bitField0_ |= 2;
            }
        }

        @Override
        public List<PingData> getPingDataList() {
            if (this.pingDataBuilder_ == null) {
                return Collections.unmodifiableList(this.pingData_);
            }
            return this.pingDataBuilder_.getMessageList();
        }

        @Override
        public int getPingDataCount() {
            if (this.pingDataBuilder_ == null) {
                return this.pingData_.size();
            }
            return this.pingDataBuilder_.getCount();
        }

        @Override
        public PingData getPingData(int n) {
            if (this.pingDataBuilder_ == null) {
                return this.pingData_.get(n);
            }
            return this.pingDataBuilder_.getMessage(n);
        }

        public Builder setPingData(int n, PingData pingData) {
            if (this.pingDataBuilder_ == null) {
                if (pingData == null) {
                    throw new NullPointerException();
                }
                this.ensurePingDataIsMutable();
                this.pingData_.set(n, pingData);
                this.onChanged();
            } else {
                this.pingDataBuilder_.setMessage(n, pingData);
            }
            return this;
        }

        public Builder setPingData(int n, PingData.Builder builder) {
            if (this.pingDataBuilder_ == null) {
                this.ensurePingDataIsMutable();
                this.pingData_.set(n, builder.build());
                this.onChanged();
            } else {
                this.pingDataBuilder_.setMessage(n, builder.build());
            }
            return this;
        }

        public Builder addPingData(PingData pingData) {
            if (this.pingDataBuilder_ == null) {
                if (pingData == null) {
                    throw new NullPointerException();
                }
                this.ensurePingDataIsMutable();
                this.pingData_.add(pingData);
                this.onChanged();
            } else {
                this.pingDataBuilder_.addMessage(pingData);
            }
            return this;
        }

        public Builder addPingData(int n, PingData pingData) {
            if (this.pingDataBuilder_ == null) {
                if (pingData == null) {
                    throw new NullPointerException();
                }
                this.ensurePingDataIsMutable();
                this.pingData_.add(n, pingData);
                this.onChanged();
            } else {
                this.pingDataBuilder_.addMessage(n, pingData);
            }
            return this;
        }

        public Builder addPingData(PingData.Builder builder) {
            if (this.pingDataBuilder_ == null) {
                this.ensurePingDataIsMutable();
                this.pingData_.add(builder.build());
                this.onChanged();
            } else {
                this.pingDataBuilder_.addMessage(builder.build());
            }
            return this;
        }

        public Builder addPingData(int n, PingData.Builder builder) {
            if (this.pingDataBuilder_ == null) {
                this.ensurePingDataIsMutable();
                this.pingData_.add(n, builder.build());
                this.onChanged();
            } else {
                this.pingDataBuilder_.addMessage(n, builder.build());
            }
            return this;
        }

        public Builder addAllPingData(Iterable<? extends PingData> iterable) {
            if (this.pingDataBuilder_ == null) {
                this.ensurePingDataIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.pingData_);
                this.onChanged();
            } else {
                this.pingDataBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearPingData() {
            if (this.pingDataBuilder_ == null) {
                this.pingData_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFD;
                this.onChanged();
            } else {
                this.pingDataBuilder_.clear();
            }
            return this;
        }

        public Builder removePingData(int n) {
            if (this.pingDataBuilder_ == null) {
                this.ensurePingDataIsMutable();
                this.pingData_.remove(n);
                this.onChanged();
            } else {
                this.pingDataBuilder_.remove(n);
            }
            return this;
        }

        public PingData.Builder getPingDataBuilder(int n) {
            return this.getPingDataFieldBuilder().getBuilder(n);
        }

        @Override
        public PingDataOrBuilder getPingDataOrBuilder(int n) {
            if (this.pingDataBuilder_ == null) {
                return this.pingData_.get(n);
            }
            return this.pingDataBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends PingDataOrBuilder> getPingDataOrBuilderList() {
            if (this.pingDataBuilder_ != null) {
                return this.pingDataBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.pingData_);
        }

        public PingData.Builder addPingDataBuilder() {
            return this.getPingDataFieldBuilder().addBuilder(PingData.getDefaultInstance());
        }

        public PingData.Builder addPingDataBuilder(int n) {
            return this.getPingDataFieldBuilder().addBuilder(n, PingData.getDefaultInstance());
        }

        public List<PingData.Builder> getPingDataBuilderList() {
            return this.getPingDataFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<PingData, PingData.Builder, PingDataOrBuilder> getPingDataFieldBuilder() {
            if (this.pingDataBuilder_ == null) {
                this.pingDataBuilder_ = new RepeatedFieldBuilderV3(this.pingData_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                this.pingData_ = null;
            }
            return this.pingDataBuilder_;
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

