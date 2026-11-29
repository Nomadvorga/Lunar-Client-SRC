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
import com.lunarclient.common.v1.InboundLocationProto;
import com.lunarclient.common.v1.InboundServerOrBuilder;
import com.lunarclient.common.v1.ServerRichStatus;
import com.lunarclient.common.v1.ServerRichStatusOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class InboundServer
extends GeneratedMessageV3
implements InboundServerOrBuilder {
    final static private long serialVersionUID = 0L;
    private int bitField0_;
    public final static int SERVER_IP_FIELD_NUMBER = 1;
    private volatile Object serverIp_ = "";
    public final static int RICH_STATUS_FIELD_NUMBER = 2;
    private ServerRichStatus richStatus_;
    private byte memoizedIsInitialized = -1;
    final static private InboundServer DEFAULT_INSTANCE = new InboundServer();
    final static private Parser<InboundServer> PARSER = new AbstractParser<InboundServer>(){

        @Override
        public InboundServer com_lunarclient_common_v1_InboundServer_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = InboundServer.newBuilder();
            try {
                builder.com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundServer_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundServer_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundServer_buildPartial());
            }
            return builder.com_lunarclient_common_v1_InboundServer_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundServer_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private InboundServer(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private InboundServer() {
        super();
        this.serverIp_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new InboundServer();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundServer_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundServer_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundServer.class, Builder.class);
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
    public boolean hasRichStatus() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public ServerRichStatus getRichStatus() {
        return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
    }

    @Override
    public ServerRichStatusOrBuilder getRichStatusOrBuilder() {
        return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getRichStatus());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getRichStatus());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof InboundServer)) {
            return super.equals(object);
        }
        InboundServer inboundServer = (InboundServer)object;
        if (!this.getServerIp().equals(inboundServer.getServerIp())) {
            return false;
        }
        if (this.hasRichStatus() != inboundServer.hasRichStatus()) {
            return false;
        }
        if (this.hasRichStatus() && !this.getRichStatus().equals(inboundServer.getRichStatus())) {
            return false;
        }
        return this.getUnknownFields().equals(inboundServer.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + InboundServer.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getServerIp().hashCode();
        if (this.hasRichStatus()) {
            n = 37 * n + 2;
            n = 53 * n + this.getRichStatus().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static InboundServer parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InboundServer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InboundServer parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static InboundServer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static InboundServer parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static InboundServer parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static InboundServer parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InboundServer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundServer parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InboundServer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundServer parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InboundServer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_InboundServer$Builder_newBuilderForType() {
        return InboundServer.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_InboundServer$Builder_toBuilder();
    }

    public static Builder newBuilder(InboundServer inboundServer) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_InboundServer$Builder_toBuilder().mergeFrom(inboundServer);
    }

    @Override
    public Builder com_lunarclient_common_v1_InboundServer$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_InboundServer$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static InboundServer getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InboundServer> parser() {
        return PARSER;
    }

    public Parser<InboundServer> getParserForType() {
        return PARSER;
    }

    @Override
    public InboundServer com_lunarclient_common_v1_InboundServer_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_InboundServer$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_InboundServer$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_InboundServer$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_InboundServer$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_InboundServer$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_InboundServer_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_InboundServer_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements InboundServerOrBuilder {
        private int bitField0_;
        private Object serverIp_ = "";
        private ServerRichStatus richStatus_;
        private SingleFieldBuilderV3<ServerRichStatus, ServerRichStatus.Builder, ServerRichStatusOrBuilder> richStatusBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundServer_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundServer_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundServer.class, Builder.class);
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
                this.getRichStatusFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.serverIp_ = "";
            this.richStatus_ = null;
            if (this.richStatusBuilder_ != null) {
                this.richStatusBuilder_.dispose();
                this.richStatusBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundServer_descriptor;
        }

        @Override
        public InboundServer com_lunarclient_common_v1_InboundServer_getDefaultInstanceForType() {
            return InboundServer.getDefaultInstance();
        }

        @Override
        public InboundServer com_lunarclient_common_v1_InboundServer_build() {
            InboundServer inboundServer = this.com_lunarclient_common_v1_InboundServer_buildPartial();
            if (!inboundServer.isInitialized()) {
                throw Builder.newUninitializedMessageException(inboundServer);
            }
            return inboundServer;
        }

        @Override
        public InboundServer com_lunarclient_common_v1_InboundServer_buildPartial() {
            InboundServer inboundServer = new InboundServer(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(inboundServer);
            }
            this.onBuilt();
            return inboundServer;
        }

        private void buildPartial0(InboundServer inboundServer) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                inboundServer.serverIp_ = this.serverIp_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                inboundServer.richStatus_ = this.richStatusBuilder_ == null ? this.richStatus_ : this.richStatusBuilder_.build();
                n2 |= 1;
            }
            InboundServer inboundServer2 = inboundServer;
            inboundServer2.bitField0_ = inboundServer2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(Message message) {
            if (message instanceof InboundServer) {
                return this.mergeFrom((InboundServer)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InboundServer inboundServer) {
            if (inboundServer == InboundServer.getDefaultInstance()) {
                return this;
            }
            if (!inboundServer.getServerIp().isEmpty()) {
                this.serverIp_ = inboundServer.serverIp_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (inboundServer.hasRichStatus()) {
                this.mergeRichStatus(inboundServer.getRichStatus());
            }
            this.com_lunarclient_common_v1_InboundServer$Builder_mergeUnknownFields(inboundServer.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.serverIp_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getRichStatusFieldBuilder().getBuilder(), extensionRegistryLite);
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
            this.serverIp_ = InboundServer.getDefaultInstance().getServerIp();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setServerIpBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            InboundServer.checkByteStringIsUtf8(byteString);
            this.serverIp_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasRichStatus() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public ServerRichStatus getRichStatus() {
            if (this.richStatusBuilder_ == null) {
                return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
            }
            return this.richStatusBuilder_.getMessage();
        }

        public Builder setRichStatus(ServerRichStatus serverRichStatus) {
            if (this.richStatusBuilder_ == null) {
                if (serverRichStatus == null) {
                    throw new NullPointerException();
                }
                this.richStatus_ = serverRichStatus;
            } else {
                this.richStatusBuilder_.setMessage(serverRichStatus);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setRichStatus(ServerRichStatus.Builder builder) {
            if (this.richStatusBuilder_ == null) {
                this.richStatus_ = builder.com_lunarclient_common_v1_ServerRichStatus_build();
            } else {
                this.richStatusBuilder_.setMessage(builder.com_lunarclient_common_v1_ServerRichStatus_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeRichStatus(ServerRichStatus serverRichStatus) {
            if (this.richStatusBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.richStatus_ != null && this.richStatus_ != ServerRichStatus.getDefaultInstance()) {
                    this.getRichStatusBuilder().mergeFrom(serverRichStatus);
                } else {
                    this.richStatus_ = serverRichStatus;
                }
            } else {
                this.richStatusBuilder_.mergeFrom(serverRichStatus);
            }
            if (this.richStatus_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearRichStatus() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.richStatus_ = null;
            if (this.richStatusBuilder_ != null) {
                this.richStatusBuilder_.dispose();
                this.richStatusBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public ServerRichStatus.Builder getRichStatusBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getRichStatusFieldBuilder().getBuilder();
        }

        @Override
        public ServerRichStatusOrBuilder getRichStatusOrBuilder() {
            if (this.richStatusBuilder_ != null) {
                return this.richStatusBuilder_.getMessageOrBuilder();
            }
            return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
        }

        private SingleFieldBuilderV3<ServerRichStatus, ServerRichStatus.Builder, ServerRichStatusOrBuilder> getRichStatusFieldBuilder() {
            if (this.richStatusBuilder_ == null) {
                this.richStatusBuilder_ = new SingleFieldBuilderV3(this.getRichStatus(), this.getParentForChildren(), this.isClean());
                this.richStatus_ = null;
            }
            return this.richStatusBuilder_;
        }

        @Override
        public final Builder com_lunarclient_common_v1_InboundServer$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_InboundServer$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_InboundServer_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_InboundServer_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_InboundServer_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_InboundServer_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_InboundServer_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_InboundServer_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_InboundServer$Builder_clone();
        }
    }
}

