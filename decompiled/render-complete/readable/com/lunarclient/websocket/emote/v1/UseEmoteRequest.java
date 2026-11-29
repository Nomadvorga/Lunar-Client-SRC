/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.emote.v1.ServiceProto;
import com.lunarclient.websocket.emote.v1.UseEmoteRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UseEmoteRequest
extends GeneratedMessageV3
implements UseEmoteRequestOrBuilder {
    private final static long serialVersionUID = 0L;
    public final static int EMOTE_ID_FIELD_NUMBER = 1;
    private int emoteId_ = 0;
    public final static int EMOTE_METADATA_FIELD_NUMBER = 2;
    private int emoteMetadata_ = 0;
    public final static int EMOTE_SOUNDTRACK_URL_FIELD_NUMBER = 3;
    volatile private Object emoteSoundtrackUrl_ = "";
    public final static int EMOTE_JAM_ID_FIELD_NUMBER = 4;
    private int emoteJamId_ = 0;
    private byte memoizedIsInitialized = -1;
    private final static UseEmoteRequest DEFAULT_INSTANCE = new UseEmoteRequest();
    private final static Parser<UseEmoteRequest> PARSER = new AbstractParser<UseEmoteRequest>(){

        @Override
        public UseEmoteRequest com_lunarclient_websocket_emote_v1_UseEmoteRequest_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UseEmoteRequest.newBuilder();
            try {
                builder.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial());
            }
            return builder.com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UseEmoteRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UseEmoteRequest() {
        super();
        this.emoteSoundtrackUrl_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UseEmoteRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UseEmoteRequest.class, Builder.class);
    }

    @Override
    public int getEmoteId() {
        return this.emoteId_;
    }

    @Override
    public int getEmoteMetadata() {
        return this.emoteMetadata_;
    }

    @Override
    public String getEmoteSoundtrackUrl() {
        Object object = this.emoteSoundtrackUrl_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.emoteSoundtrackUrl_ = string;
        return string;
    }

    @Override
    public ByteString getEmoteSoundtrackUrlBytes() {
        Object object = this.emoteSoundtrackUrl_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.emoteSoundtrackUrl_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getEmoteJamId() {
        return this.emoteJamId_;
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
        if (this.emoteId_ != 0) {
            codedOutputStream.writeInt32(1, this.emoteId_);
        }
        if (this.emoteMetadata_ != 0) {
            codedOutputStream.writeInt32(2, this.emoteMetadata_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.emoteSoundtrackUrl_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.emoteSoundtrackUrl_);
        }
        if (this.emoteJamId_ != 0) {
            codedOutputStream.writeInt32(4, this.emoteJamId_);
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
        if (this.emoteId_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.emoteId_);
        }
        if (this.emoteMetadata_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.emoteMetadata_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.emoteSoundtrackUrl_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.emoteSoundtrackUrl_);
        }
        if (this.emoteJamId_ != 0) {
            n += CodedOutputStream.computeInt32Size(4, this.emoteJamId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UseEmoteRequest)) {
            return super.equals(object);
        }
        UseEmoteRequest useEmoteRequest = (UseEmoteRequest)object;
        if (this.getEmoteId() != useEmoteRequest.getEmoteId()) {
            return false;
        }
        if (this.getEmoteMetadata() != useEmoteRequest.getEmoteMetadata()) {
            return false;
        }
        if (!this.getEmoteSoundtrackUrl().equals(useEmoteRequest.getEmoteSoundtrackUrl())) {
            return false;
        }
        if (this.getEmoteJamId() != useEmoteRequest.getEmoteJamId()) {
            return false;
        }
        return this.getUnknownFields().equals(useEmoteRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UseEmoteRequest.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getEmoteId();
        n = 37 * n + 2;
        n = 53 * n + this.getEmoteMetadata();
        n = 37 * n + 3;
        n = 53 * n + this.getEmoteSoundtrackUrl().hashCode();
        n = 37 * n + 4;
        n = 53 * n + this.getEmoteJamId();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UseEmoteRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UseEmoteRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UseEmoteRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UseEmoteRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UseEmoteRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UseEmoteRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UseEmoteRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UseEmoteRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UseEmoteRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UseEmoteRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UseEmoteRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UseEmoteRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_newBuilderForType() {
        return UseEmoteRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_toBuilder();
    }

    public static Builder newBuilder(UseEmoteRequest useEmoteRequest) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_toBuilder().mergeFrom(useEmoteRequest);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UseEmoteRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UseEmoteRequest> parser() {
        return PARSER;
    }

    public Parser<UseEmoteRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public UseEmoteRequest com_lunarclient_websocket_emote_v1_UseEmoteRequest_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UseEmoteRequestOrBuilder {
        private int bitField0_;
        private int emoteId_;
        private int emoteMetadata_;
        private Object emoteSoundtrackUrl_ = "";
        private int emoteJamId_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UseEmoteRequest.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.emoteId_ = 0;
            this.emoteMetadata_ = 0;
            this.emoteSoundtrackUrl_ = "";
            this.emoteJamId_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteRequest_descriptor;
        }

        @Override
        public UseEmoteRequest com_lunarclient_websocket_emote_v1_UseEmoteRequest_getDefaultInstanceForType() {
            return UseEmoteRequest.getDefaultInstance();
        }

        @Override
        public UseEmoteRequest com_lunarclient_websocket_emote_v1_UseEmoteRequest_build() {
            UseEmoteRequest useEmoteRequest = this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial();
            if (!useEmoteRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(useEmoteRequest);
            }
            return useEmoteRequest;
        }

        @Override
        public UseEmoteRequest com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial() {
            UseEmoteRequest useEmoteRequest = new UseEmoteRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(useEmoteRequest);
            }
            this.onBuilt();
            return useEmoteRequest;
        }

        private void buildPartial0(UseEmoteRequest useEmoteRequest) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                useEmoteRequest.emoteId_ = this.emoteId_;
            }
            if ((n & 2) != 0) {
                useEmoteRequest.emoteMetadata_ = this.emoteMetadata_;
            }
            if ((n & 4) != 0) {
                useEmoteRequest.emoteSoundtrackUrl_ = this.emoteSoundtrackUrl_;
            }
            if ((n & 8) != 0) {
                useEmoteRequest.emoteJamId_ = this.emoteJamId_;
            }
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(Message message) {
            if (message instanceof UseEmoteRequest) {
                return this.mergeFrom((UseEmoteRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UseEmoteRequest useEmoteRequest) {
            if (useEmoteRequest == UseEmoteRequest.getDefaultInstance()) {
                return this;
            }
            if (useEmoteRequest.getEmoteId() != 0) {
                this.setEmoteId(useEmoteRequest.getEmoteId());
            }
            if (useEmoteRequest.getEmoteMetadata() != 0) {
                this.setEmoteMetadata(useEmoteRequest.getEmoteMetadata());
            }
            if (!useEmoteRequest.getEmoteSoundtrackUrl().isEmpty()) {
                this.emoteSoundtrackUrl_ = useEmoteRequest.emoteSoundtrackUrl_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            if (useEmoteRequest.getEmoteJamId() != 0) {
                this.setEmoteJamId(useEmoteRequest.getEmoteJamId());
            }
            this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeUnknownFields(useEmoteRequest.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 8: {
                            this.emoteId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 16: {
                            this.emoteMetadata_ = codedInputStream.readInt32();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 26: {
                            this.emoteSoundtrackUrl_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 32: {
                            this.emoteJamId_ = codedInputStream.readInt32();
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
        public int getEmoteId() {
            return this.emoteId_;
        }

        public Builder setEmoteId(int n) {
            this.emoteId_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.emoteId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getEmoteMetadata() {
            return this.emoteMetadata_;
        }

        public Builder setEmoteMetadata(int n) {
            this.emoteMetadata_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteMetadata() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.emoteMetadata_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public String getEmoteSoundtrackUrl() {
            Object object = this.emoteSoundtrackUrl_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.emoteSoundtrackUrl_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getEmoteSoundtrackUrlBytes() {
            Object object = this.emoteSoundtrackUrl_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.emoteSoundtrackUrl_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setEmoteSoundtrackUrl(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.emoteSoundtrackUrl_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteSoundtrackUrl() {
            this.emoteSoundtrackUrl_ = UseEmoteRequest.getDefaultInstance().getEmoteSoundtrackUrl();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setEmoteSoundtrackUrlBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UseEmoteRequest.checkByteStringIsUtf8(byteString);
            this.emoteSoundtrackUrl_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public int getEmoteJamId() {
            return this.emoteJamId_;
        }

        public Builder setEmoteJamId(int n) {
            this.emoteJamId_ = n;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteJamId() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.emoteJamId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteRequest$Builder_clone();
        }
    }
}

