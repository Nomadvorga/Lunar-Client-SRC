/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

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
    private byte memoizedIsInitialized = -1;
    private static final PingResponse DEFAULT_INSTANCE = new PingResponse();
    private static final Parser<PingResponse> PARSER = new AbstractParser<PingResponse>(){

        @Override
        public PingResponse com_lunarclient_apollo_transfer_v1_PingResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PingResponse.newBuilder();
            try {
                builder.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial());
            }
            return builder.com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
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
    public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_newBuilderForType() {
        return PingResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(PingResponse pingResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_toBuilder().mergeFrom(pingResponse);
    }

    @Override
    public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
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
    public PingResponse com_lunarclient_apollo_transfer_v1_PingResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingResponse_getDefaultInstanceForType();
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
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clear() {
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
        public PingResponse com_lunarclient_apollo_transfer_v1_PingResponse_getDefaultInstanceForType() {
            return PingResponse.getDefaultInstance();
        }

        @Override
        public PingResponse com_lunarclient_apollo_transfer_v1_PingResponse_build() {
            PingResponse pingResponse = this.com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial();
            if (!pingResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(pingResponse);
            }
            return pingResponse;
        }

        @Override
        public PingResponse com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial() {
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
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(Message message) {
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
            this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeUnknownFields(pingResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                this.pingData_.set(n, builder.com_lunarclient_apollo_transfer_v1_PingData_build());
                this.onChanged();
            } else {
                this.pingDataBuilder_.setMessage(n, builder.com_lunarclient_apollo_transfer_v1_PingData_build());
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
                this.pingData_.add(builder.com_lunarclient_apollo_transfer_v1_PingData_build());
                this.onChanged();
            } else {
                this.pingDataBuilder_.addMessage(builder.com_lunarclient_apollo_transfer_v1_PingData_build());
            }
            return this;
        }

        public Builder addPingData(int n, PingData.Builder builder) {
            if (this.pingDataBuilder_ == null) {
                this.ensurePingDataIsMutable();
                this.pingData_.add(n, builder.com_lunarclient_apollo_transfer_v1_PingData_build());
                this.onChanged();
            } else {
                this.pingDataBuilder_.addMessage(n, builder.com_lunarclient_apollo_transfer_v1_PingData_build());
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
        public final Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingResponse$Builder_clone();
        }
    }
}

