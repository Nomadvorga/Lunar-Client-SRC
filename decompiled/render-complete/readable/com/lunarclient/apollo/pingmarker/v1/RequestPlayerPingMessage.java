/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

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
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.RequestPlayerPingMessageOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RequestPlayerPingMessage
extends GeneratedMessageV3
implements RequestPlayerPingMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    private Uuid id_;
    public static final int TYPE_FIELD_NUMBER = 2;
    volatile private Object type_ = "";
    public static final int SOURCE_LOCATION_FIELD_NUMBER = 3;
    private Location sourceLocation_;
    public static final int TARGET_LOCATION_FIELD_NUMBER = 4;
    private Location targetLocation_;
    private byte memoizedIsInitialized = -1;
    private static final RequestPlayerPingMessage DEFAULT_INSTANCE = new RequestPlayerPingMessage();
    private static final Parser<RequestPlayerPingMessage> PARSER = new AbstractParser<RequestPlayerPingMessage>(){

        @Override
        public RequestPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RequestPlayerPingMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private RequestPlayerPingMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RequestPlayerPingMessage() {
        super();
        this.type_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RequestPlayerPingMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RequestPlayerPingMessage.class, Builder.class);
    }

    @Override
    public boolean hasId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getId() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
    }

    @Override
    public UuidOrBuilder getIdOrBuilder() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
    }

    @Override
    public String getType() {
        Object object = this.type_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.type_ = string;
        return string;
    }

    @Override
    public ByteString getTypeBytes() {
        Object object = this.type_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.type_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasSourceLocation() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Location getSourceLocation() {
        return this.sourceLocation_ == null ? Location.getDefaultInstance() : this.sourceLocation_;
    }

    @Override
    public LocationOrBuilder getSourceLocationOrBuilder() {
        return this.sourceLocation_ == null ? Location.getDefaultInstance() : this.sourceLocation_;
    }

    @Override
    public boolean hasTargetLocation() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Location getTargetLocation() {
        return this.targetLocation_ == null ? Location.getDefaultInstance() : this.targetLocation_;
    }

    @Override
    public LocationOrBuilder getTargetLocationOrBuilder() {
        return this.targetLocation_ == null ? Location.getDefaultInstance() : this.targetLocation_;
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
            codedOutputStream.writeMessage(1, this.getId());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getSourceLocation());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(4, this.getTargetLocation());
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
            n += CodedOutputStream.computeMessageSize(1, this.getId());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getSourceLocation());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getTargetLocation());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RequestPlayerPingMessage)) {
            return super.equals(object);
        }
        RequestPlayerPingMessage requestPlayerPingMessage = (RequestPlayerPingMessage)object;
        if (this.hasId() != requestPlayerPingMessage.hasId()) {
            return false;
        }
        if (this.hasId() && !this.getId().equals(requestPlayerPingMessage.getId())) {
            return false;
        }
        if (!this.getType().equals(requestPlayerPingMessage.getType())) {
            return false;
        }
        if (this.hasSourceLocation() != requestPlayerPingMessage.hasSourceLocation()) {
            return false;
        }
        if (this.hasSourceLocation() && !this.getSourceLocation().equals(requestPlayerPingMessage.getSourceLocation())) {
            return false;
        }
        if (this.hasTargetLocation() != requestPlayerPingMessage.hasTargetLocation()) {
            return false;
        }
        if (this.hasTargetLocation() && !this.getTargetLocation().equals(requestPlayerPingMessage.getTargetLocation())) {
            return false;
        }
        return this.getUnknownFields().equals(requestPlayerPingMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RequestPlayerPingMessage.getDescriptor().hashCode();
        if (this.hasId()) {
            n = 37 * n + 1;
            n = 53 * n + this.getId().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.getType().hashCode();
        if (this.hasSourceLocation()) {
            n = 37 * n + 3;
            n = 53 * n + this.getSourceLocation().hashCode();
        }
        if (this.hasTargetLocation()) {
            n = 37 * n + 4;
            n = 53 * n + this.getTargetLocation().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RequestPlayerPingMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RequestPlayerPingMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RequestPlayerPingMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RequestPlayerPingMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RequestPlayerPingMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RequestPlayerPingMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RequestPlayerPingMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RequestPlayerPingMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RequestPlayerPingMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RequestPlayerPingMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RequestPlayerPingMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RequestPlayerPingMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_newBuilderForType() {
        return RequestPlayerPingMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(RequestPlayerPingMessage requestPlayerPingMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_toBuilder().mergeFrom(requestPlayerPingMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static RequestPlayerPingMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RequestPlayerPingMessage> parser() {
        return PARSER;
    }

    public Parser<RequestPlayerPingMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public RequestPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RequestPlayerPingMessageOrBuilder {
        private int bitField0_;
        private Uuid id_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> idBuilder_;
        private Object type_ = "";
        private Location sourceLocation_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> sourceLocationBuilder_;
        private Location targetLocation_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> targetLocationBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RequestPlayerPingMessage.class, Builder.class);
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
                this.getIdFieldBuilder();
                this.getSourceLocationFieldBuilder();
                this.getTargetLocationFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            this.type_ = "";
            this.sourceLocation_ = null;
            if (this.sourceLocationBuilder_ != null) {
                this.sourceLocationBuilder_.dispose();
                this.sourceLocationBuilder_ = null;
            }
            this.targetLocation_ = null;
            if (this.targetLocationBuilder_ != null) {
                this.targetLocationBuilder_.dispose();
                this.targetLocationBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_descriptor;
        }

        @Override
        public RequestPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_getDefaultInstanceForType() {
            return RequestPlayerPingMessage.getDefaultInstance();
        }

        @Override
        public RequestPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_build() {
            RequestPlayerPingMessage requestPlayerPingMessage = this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial();
            if (!requestPlayerPingMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(requestPlayerPingMessage);
            }
            return requestPlayerPingMessage;
        }

        @Override
        public RequestPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial() {
            RequestPlayerPingMessage requestPlayerPingMessage = new RequestPlayerPingMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(requestPlayerPingMessage);
            }
            this.onBuilt();
            return requestPlayerPingMessage;
        }

        private void buildPartial0(RequestPlayerPingMessage requestPlayerPingMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                requestPlayerPingMessage.id_ = this.idBuilder_ == null ? this.id_ : this.idBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                requestPlayerPingMessage.type_ = this.type_;
            }
            if ((n & 4) != 0) {
                requestPlayerPingMessage.sourceLocation_ = this.sourceLocationBuilder_ == null ? this.sourceLocation_ : this.sourceLocationBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                requestPlayerPingMessage.targetLocation_ = this.targetLocationBuilder_ == null ? this.targetLocation_ : this.targetLocationBuilder_.build();
                n2 |= 4;
            }
            RequestPlayerPingMessage requestPlayerPingMessage2 = requestPlayerPingMessage;
            requestPlayerPingMessage2.bitField0_ = requestPlayerPingMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(Message message) {
            if (message instanceof RequestPlayerPingMessage) {
                return this.mergeFrom((RequestPlayerPingMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RequestPlayerPingMessage requestPlayerPingMessage) {
            if (requestPlayerPingMessage == RequestPlayerPingMessage.getDefaultInstance()) {
                return this;
            }
            if (requestPlayerPingMessage.hasId()) {
                this.mergeId(requestPlayerPingMessage.getId());
            }
            if (!requestPlayerPingMessage.getType().isEmpty()) {
                this.type_ = requestPlayerPingMessage.type_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (requestPlayerPingMessage.hasSourceLocation()) {
                this.mergeSourceLocation(requestPlayerPingMessage.getSourceLocation());
            }
            if (requestPlayerPingMessage.hasTargetLocation()) {
                this.mergeTargetLocation(requestPlayerPingMessage.getTargetLocation());
            }
            this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeUnknownFields(requestPlayerPingMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getIdFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 18: {
                            this.type_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getSourceLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getTargetLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block12;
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
        public boolean hasId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getId() {
            if (this.idBuilder_ == null) {
                return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
            }
            return this.idBuilder_.getMessage();
        }

        public Builder setId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.id_ = uuid;
            } else {
                this.idBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setId(Uuid.Builder builder) {
            if (this.idBuilder_ == null) {
                this.id_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.idBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.id_ != null && this.id_ != Uuid.getDefaultInstance()) {
                    this.getIdBuilder().mergeFrom(uuid);
                } else {
                    this.id_ = uuid;
                }
            } else {
                this.idBuilder_.mergeFrom(uuid);
            }
            if (this.id_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getIdBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getIdFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getIdOrBuilder() {
            if (this.idBuilder_ != null) {
                return this.idBuilder_.getMessageOrBuilder();
            }
            return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getIdFieldBuilder() {
            if (this.idBuilder_ == null) {
                this.idBuilder_ = new SingleFieldBuilderV3(this.getId(), this.getParentForChildren(), this.isClean());
                this.id_ = null;
            }
            return this.idBuilder_;
        }

        @Override
        public String getType() {
            Object object = this.type_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.type_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getTypeBytes() {
            Object object = this.type_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.type_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setType(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.type_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearType() {
            this.type_ = RequestPlayerPingMessage.getDefaultInstance().getType();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setTypeBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RequestPlayerPingMessage.checkByteStringIsUtf8(byteString);
            this.type_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasSourceLocation() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Location getSourceLocation() {
            if (this.sourceLocationBuilder_ == null) {
                return this.sourceLocation_ == null ? Location.getDefaultInstance() : this.sourceLocation_;
            }
            return this.sourceLocationBuilder_.getMessage();
        }

        public Builder setSourceLocation(Location location) {
            if (this.sourceLocationBuilder_ == null) {
                if (location == null) {
                    throw new NullPointerException();
                }
                this.sourceLocation_ = location;
            } else {
                this.sourceLocationBuilder_.setMessage(location);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setSourceLocation(Location.Builder builder) {
            if (this.sourceLocationBuilder_ == null) {
                this.sourceLocation_ = builder.com_lunarclient_apollo_common_v1_Location_build();
            } else {
                this.sourceLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Location_build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeSourceLocation(Location location) {
            if (this.sourceLocationBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.sourceLocation_ != null && this.sourceLocation_ != Location.getDefaultInstance()) {
                    this.getSourceLocationBuilder().mergeFrom(location);
                } else {
                    this.sourceLocation_ = location;
                }
            } else {
                this.sourceLocationBuilder_.mergeFrom(location);
            }
            if (this.sourceLocation_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearSourceLocation() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.sourceLocation_ = null;
            if (this.sourceLocationBuilder_ != null) {
                this.sourceLocationBuilder_.dispose();
                this.sourceLocationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Location.Builder getSourceLocationBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getSourceLocationFieldBuilder().getBuilder();
        }

        @Override
        public LocationOrBuilder getSourceLocationOrBuilder() {
            if (this.sourceLocationBuilder_ != null) {
                return this.sourceLocationBuilder_.getMessageOrBuilder();
            }
            return this.sourceLocation_ == null ? Location.getDefaultInstance() : this.sourceLocation_;
        }

        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> getSourceLocationFieldBuilder() {
            if (this.sourceLocationBuilder_ == null) {
                this.sourceLocationBuilder_ = new SingleFieldBuilderV3(this.getSourceLocation(), this.getParentForChildren(), this.isClean());
                this.sourceLocation_ = null;
            }
            return this.sourceLocationBuilder_;
        }

        @Override
        public boolean hasTargetLocation() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public Location getTargetLocation() {
            if (this.targetLocationBuilder_ == null) {
                return this.targetLocation_ == null ? Location.getDefaultInstance() : this.targetLocation_;
            }
            return this.targetLocationBuilder_.getMessage();
        }

        public Builder setTargetLocation(Location location) {
            if (this.targetLocationBuilder_ == null) {
                if (location == null) {
                    throw new NullPointerException();
                }
                this.targetLocation_ = location;
            } else {
                this.targetLocationBuilder_.setMessage(location);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setTargetLocation(Location.Builder builder) {
            if (this.targetLocationBuilder_ == null) {
                this.targetLocation_ = builder.com_lunarclient_apollo_common_v1_Location_build();
            } else {
                this.targetLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Location_build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeTargetLocation(Location location) {
            if (this.targetLocationBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.targetLocation_ != null && this.targetLocation_ != Location.getDefaultInstance()) {
                    this.getTargetLocationBuilder().mergeFrom(location);
                } else {
                    this.targetLocation_ = location;
                }
            } else {
                this.targetLocationBuilder_.mergeFrom(location);
            }
            if (this.targetLocation_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTargetLocation() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.targetLocation_ = null;
            if (this.targetLocationBuilder_ != null) {
                this.targetLocationBuilder_.dispose();
                this.targetLocationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Location.Builder getTargetLocationBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getTargetLocationFieldBuilder().getBuilder();
        }

        @Override
        public LocationOrBuilder getTargetLocationOrBuilder() {
            if (this.targetLocationBuilder_ != null) {
                return this.targetLocationBuilder_.getMessageOrBuilder();
            }
            return this.targetLocation_ == null ? Location.getDefaultInstance() : this.targetLocation_;
        }

        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> getTargetLocationFieldBuilder() {
            if (this.targetLocationBuilder_ == null) {
                this.targetLocationBuilder_ = new SingleFieldBuilderV3(this.getTargetLocation(), this.getParentForChildren(), this.isClean());
                this.targetLocation_ = null;
            }
            return this.targetLocationBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_RequestPlayerPingMessage$Builder_clone();
        }
    }
}

