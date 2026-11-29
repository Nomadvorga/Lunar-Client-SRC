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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.transfer.v1.PingDataOrBuilder;
import com.lunarclient.apollo.transfer.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PingData
extends GeneratedMessageV3
implements PingDataOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int SERVER_IP_FIELD_NUMBER = 1;
    volatile private Object serverIp_ = "";
    public static final int STATUS_FIELD_NUMBER = 2;
    private int status_ = 0;
    public static final int PING_FIELD_NUMBER = 3;
    private int ping_ = 0;
    private byte memoizedIsInitialized = -1;
    private static final PingData DEFAULT_INSTANCE = new PingData();
    private static final Parser<PingData> PARSER = new AbstractParser<PingData>(){

        @Override
        public PingData com_lunarclient_apollo_transfer_v1_PingData_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PingData.newBuilder();
            try {
                builder.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_PingData_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_PingData_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_PingData_buildPartial());
            }
            return builder.com_lunarclient_apollo_transfer_v1_PingData_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingData_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PingData(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PingData() {
        super();
        this.serverIp_ = "";
        this.status_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PingData();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingData_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingData_fieldAccessorTable.ensureFieldAccessorsInitialized(PingData.class, Builder.class);
    }

    @Override
    public String getServerIp() {
        Object object = this.serverIp_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.serverIp_ = string;
        return string;
    }

    @Override
    public ByteString getServerIpBytes() {
        Object object = this.serverIp_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.serverIp_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getStatusValue() {
        return this.status_;
    }

    @Override
    public Status getStatus() {
        Status status = Status.forNumber(this.status_);
        return status == null ? Status.UNRECOGNIZED : status;
    }

    @Override
    public int getPing() {
        return this.ping_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.serverIp_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.serverIp_);
        }
        if (this.status_ != Status.STATUS_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(2, this.status_);
        }
        if (this.ping_ != 0) {
            codedOutputStream.writeInt32(3, this.ping_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.serverIp_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.serverIp_);
        }
        if (this.status_ != Status.STATUS_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(2, this.status_);
        }
        if (this.ping_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.ping_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PingData)) {
            return super.equals(object);
        }
        PingData pingData = (PingData)object;
        if (!this.getServerIp().equals(pingData.getServerIp())) {
            return false;
        }
        if (this.status_ != pingData.status_) {
            return false;
        }
        if (this.getPing() != pingData.getPing()) {
            return false;
        }
        return this.getUnknownFields().equals(pingData.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PingData.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getServerIp().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.status_;
        n = 37 * n + 3;
        n = 53 * n + this.getPing();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PingData parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PingData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PingData parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PingData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PingData parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PingData parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PingData parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PingData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PingData parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PingData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PingData parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PingData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_newBuilderForType() {
        return PingData.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_transfer_v1_PingData$Builder_toBuilder();
    }

    public static Builder newBuilder(PingData pingData) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_transfer_v1_PingData$Builder_toBuilder().mergeFrom(pingData);
    }

    @Override
    public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PingData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PingData> parser() {
        return PARSER;
    }

    public Parser<PingData> getParserForType() {
        return PARSER;
    }

    @Override
    public PingData com_lunarclient_apollo_transfer_v1_PingData_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingData_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_transfer_v1_PingData_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PingDataOrBuilder {
        private int bitField0_;
        private Object serverIp_ = "";
        private int status_ = 0;
        private int ping_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingData_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingData_fieldAccessorTable.ensureFieldAccessorsInitialized(PingData.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.serverIp_ = "";
            this.status_ = 0;
            this.ping_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingData_descriptor;
        }

        @Override
        public PingData com_lunarclient_apollo_transfer_v1_PingData_getDefaultInstanceForType() {
            return PingData.getDefaultInstance();
        }

        @Override
        public PingData com_lunarclient_apollo_transfer_v1_PingData_build() {
            PingData pingData = this.com_lunarclient_apollo_transfer_v1_PingData_buildPartial();
            if (!pingData.isInitialized()) {
                throw Builder.newUninitializedMessageException(pingData);
            }
            return pingData;
        }

        @Override
        public PingData com_lunarclient_apollo_transfer_v1_PingData_buildPartial() {
            PingData pingData = new PingData(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(pingData);
            }
            this.onBuilt();
            return pingData;
        }

        private void buildPartial0(PingData pingData) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                pingData.serverIp_ = this.serverIp_;
            }
            if ((n & 2) != 0) {
                pingData.status_ = this.status_;
            }
            if ((n & 4) != 0) {
                pingData.ping_ = this.ping_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(Message message) {
            if (message instanceof PingData) {
                return this.mergeFrom((PingData)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PingData pingData) {
            if (pingData == PingData.getDefaultInstance()) {
                return this;
            }
            if (!pingData.getServerIp().isEmpty()) {
                this.serverIp_ = pingData.serverIp_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (pingData.status_ != 0) {
                this.setStatusValue(pingData.getStatusValue());
            }
            if (pingData.getPing() != 0) {
                this.setPing(pingData.getPing());
            }
            this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeUnknownFields(pingData.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.serverIp_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            this.status_ = codedInputStream.readEnum();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.ping_ = codedInputStream.readInt32();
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
        public String getServerIp() {
            Object object = this.serverIp_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.serverIp_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getServerIpBytes() {
            Object object = this.serverIp_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.serverIp_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setServerIp(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.serverIp_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearServerIp() {
            this.serverIp_ = PingData.getDefaultInstance().getServerIp();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setServerIpBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PingData.checkByteStringIsUtf8(byteString);
            this.serverIp_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public int getStatusValue() {
            return this.status_;
        }

        public Builder setStatusValue(int n) {
            this.status_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public Status getStatus() {
            Status status = Status.forNumber(this.status_);
            return status == null ? Status.UNRECOGNIZED : status;
        }

        public Builder setStatus(Status status) {
            if (status == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 2;
            this.status_ = status.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearStatus() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.status_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getPing() {
            return this.ping_;
        }

        public Builder setPing(int n) {
            this.ping_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearPing() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.ping_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_transfer_v1_PingData_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_transfer_v1_PingData_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_transfer_v1_PingData_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_transfer_v1_PingData_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_transfer_v1_PingData_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_transfer_v1_PingData_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_transfer_v1_PingData$Builder_clone();
        }
    }

    public static enum Status implements ProtocolMessageEnum
    {
        STATUS_UNSPECIFIED(0),
        STATUS_SUCCESS(1),
        STATUS_TIMED_OUT(2),
        UNRECOGNIZED(-1);

        public static final int STATUS_UNSPECIFIED_VALUE = 0;
        public static final int STATUS_SUCCESS_VALUE = 1;
        public static final int STATUS_TIMED_OUT_VALUE = 2;
        private static final Internal.EnumLiteMap<Status> internalValueMap;
        private static final Status[] VALUES;
        private final int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Status valueOf(int n) {
            return Status.forNumber(n);
        }

        public static Status forNumber(int n) {
            switch (n) {
                case 0: {
                    return STATUS_UNSPECIFIED;
                }
                case 1: {
                    return STATUS_SUCCESS;
                }
                case 2: {
                    return STATUS_TIMED_OUT;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Status> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Status.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Status.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return PingData.getDescriptor().getEnumTypes().get(0);
        }

        public static Status valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Status.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Status(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Status>(){

                @Override
                public Status com_lunarclient_apollo_transfer_v1_PingData$Status_findValueByNumber(int n) {
                    return Status.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_apollo_transfer_v1_PingData$Status_findValueByNumber(n);
                }
            };
            VALUES = Status.values();
        }
    }
}

