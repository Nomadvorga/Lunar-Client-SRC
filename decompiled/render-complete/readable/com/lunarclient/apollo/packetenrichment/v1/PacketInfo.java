/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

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
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PacketProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PacketInfo
extends GeneratedMessageV3
implements PacketInfoOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int INSTANTIATION_TIME_FIELD_NUMBER = 1;
    private Timestamp instantiationTime_;
    private byte memoizedIsInitialized = -1;
    private static final PacketInfo DEFAULT_INSTANCE = new PacketInfo();
    private static final Parser<PacketInfo> PARSER = new AbstractParser<PacketInfo>(){

        @Override
        public PacketInfo com_lunarclient_apollo_packetenrichment_v1_PacketInfo_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PacketInfo.newBuilder();
            try {
                builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial());
            }
            return builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PacketInfo(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PacketInfo() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PacketInfo();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PacketProto.internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PacketProto.internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(PacketInfo.class, Builder.class);
    }

    @Override
    public boolean hasInstantiationTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Timestamp getInstantiationTime() {
        return this.instantiationTime_ == null ? Timestamp.getDefaultInstance() : this.instantiationTime_;
    }

    @Override
    public TimestampOrBuilder getInstantiationTimeOrBuilder() {
        return this.instantiationTime_ == null ? Timestamp.getDefaultInstance() : this.instantiationTime_;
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
            codedOutputStream.writeMessage(1, this.getInstantiationTime());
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
            n += CodedOutputStream.computeMessageSize(1, this.getInstantiationTime());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PacketInfo)) {
            return super.equals(object);
        }
        PacketInfo packetInfo = (PacketInfo)object;
        if (this.hasInstantiationTime() != packetInfo.hasInstantiationTime()) {
            return false;
        }
        if (this.hasInstantiationTime() && !this.getInstantiationTime().equals(packetInfo.getInstantiationTime())) {
            return false;
        }
        return this.getUnknownFields().equals(packetInfo.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PacketInfo.getDescriptor().hashCode();
        if (this.hasInstantiationTime()) {
            n = 37 * n + 1;
            n = 53 * n + this.getInstantiationTime().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PacketInfo parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PacketInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PacketInfo parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PacketInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PacketInfo parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PacketInfo parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PacketInfo parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PacketInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PacketInfo parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PacketInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PacketInfo parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PacketInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_newBuilderForType() {
        return PacketInfo.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_toBuilder();
    }

    public static Builder newBuilder(PacketInfo packetInfo) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_toBuilder().mergeFrom(packetInfo);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PacketInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PacketInfo> parser() {
        return PARSER;
    }

    public Parser<PacketInfo> getParserForType() {
        return PARSER;
    }

    @Override
    public PacketInfo com_lunarclient_apollo_packetenrichment_v1_PacketInfo_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PacketInfoOrBuilder {
        private int bitField0_;
        private Timestamp instantiationTime_;
        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> instantiationTimeBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PacketProto.internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PacketProto.internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(PacketInfo.class, Builder.class);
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
                this.getInstantiationTimeFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.instantiationTime_ = null;
            if (this.instantiationTimeBuilder_ != null) {
                this.instantiationTimeBuilder_.dispose();
                this.instantiationTimeBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PacketProto.internal_static_lunarclient_apollo_packetenrichment_v1_PacketInfo_descriptor;
        }

        @Override
        public PacketInfo com_lunarclient_apollo_packetenrichment_v1_PacketInfo_getDefaultInstanceForType() {
            return PacketInfo.getDefaultInstance();
        }

        @Override
        public PacketInfo com_lunarclient_apollo_packetenrichment_v1_PacketInfo_build() {
            PacketInfo packetInfo = this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial();
            if (!packetInfo.isInitialized()) {
                throw Builder.newUninitializedMessageException(packetInfo);
            }
            return packetInfo;
        }

        @Override
        public PacketInfo com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial() {
            PacketInfo packetInfo = new PacketInfo(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(packetInfo);
            }
            this.onBuilt();
            return packetInfo;
        }

        private void buildPartial0(PacketInfo packetInfo) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                packetInfo.instantiationTime_ = this.instantiationTimeBuilder_ == null ? this.instantiationTime_ : this.instantiationTimeBuilder_.build();
                n2 |= 1;
            }
            PacketInfo packetInfo2 = packetInfo;
            packetInfo2.bitField0_ = packetInfo2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(Message message) {
            if (message instanceof PacketInfo) {
                return this.mergeFrom((PacketInfo)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PacketInfo packetInfo) {
            if (packetInfo == PacketInfo.getDefaultInstance()) {
                return this;
            }
            if (packetInfo.hasInstantiationTime()) {
                this.mergeInstantiationTime(packetInfo.getInstantiationTime());
            }
            this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeUnknownFields(packetInfo.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getInstantiationTimeFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasInstantiationTime() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Timestamp getInstantiationTime() {
            if (this.instantiationTimeBuilder_ == null) {
                return this.instantiationTime_ == null ? Timestamp.getDefaultInstance() : this.instantiationTime_;
            }
            return this.instantiationTimeBuilder_.getMessage();
        }

        public Builder setInstantiationTime(Timestamp timestamp) {
            if (this.instantiationTimeBuilder_ == null) {
                if (timestamp == null) {
                    throw new NullPointerException();
                }
                this.instantiationTime_ = timestamp;
            } else {
                this.instantiationTimeBuilder_.setMessage(timestamp);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setInstantiationTime(Timestamp.Builder builder) {
            if (this.instantiationTimeBuilder_ == null) {
                this.instantiationTime_ = builder.build();
            } else {
                this.instantiationTimeBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeInstantiationTime(Timestamp timestamp) {
            if (this.instantiationTimeBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.instantiationTime_ != null && this.instantiationTime_ != Timestamp.getDefaultInstance()) {
                    this.getInstantiationTimeBuilder().mergeFrom(timestamp);
                } else {
                    this.instantiationTime_ = timestamp;
                }
            } else {
                this.instantiationTimeBuilder_.mergeFrom(timestamp);
            }
            if (this.instantiationTime_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearInstantiationTime() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.instantiationTime_ = null;
            if (this.instantiationTimeBuilder_ != null) {
                this.instantiationTimeBuilder_.dispose();
                this.instantiationTimeBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Timestamp.Builder getInstantiationTimeBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getInstantiationTimeFieldBuilder().getBuilder();
        }

        @Override
        public TimestampOrBuilder getInstantiationTimeOrBuilder() {
            if (this.instantiationTimeBuilder_ != null) {
                return this.instantiationTimeBuilder_.getMessageOrBuilder();
            }
            return this.instantiationTime_ == null ? Timestamp.getDefaultInstance() : this.instantiationTime_;
        }

        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getInstantiationTimeFieldBuilder() {
            if (this.instantiationTimeBuilder_ == null) {
                this.instantiationTimeBuilder_ = new SingleFieldBuilderV3(this.getInstantiationTime(), this.getParentForChildren(), this.isClean());
                this.instantiationTime_ = null;
            }
            return this.instantiationTimeBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PacketInfo$Builder_clone();
        }
    }
}

