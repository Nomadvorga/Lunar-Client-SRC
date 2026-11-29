/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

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
import com.lunarclient.websocket.cosmetic.v1.ServiceProto;
import com.lunarclient.websocket.cosmetic.v1.UpdateCosmeticSettingsResponseOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UpdateCosmeticSettingsResponse
extends GeneratedMessageV3
implements UpdateCosmeticSettingsResponseOrBuilder {
    final private static long serialVersionUID = 0L;
    private byte memoizedIsInitialized = -1;
    final private static UpdateCosmeticSettingsResponse DEFAULT_INSTANCE = new UpdateCosmeticSettingsResponse();
    final private static Parser<UpdateCosmeticSettingsResponse> PARSER = new AbstractParser<UpdateCosmeticSettingsResponse>(){

        @Override
        public UpdateCosmeticSettingsResponse com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdateCosmeticSettingsResponse.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UpdateCosmeticSettingsResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdateCosmeticSettingsResponse() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdateCosmeticSettingsResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateCosmeticSettingsResponse.class, Builder.class);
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
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n = this.memoizedSize;
        if (n != -1) {
            return n;
        }
        n = 0;
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdateCosmeticSettingsResponse)) {
            return super.equals(object);
        }
        UpdateCosmeticSettingsResponse updateCosmeticSettingsResponse = (UpdateCosmeticSettingsResponse)object;
        return this.getUnknownFields().equals(updateCosmeticSettingsResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdateCosmeticSettingsResponse.getDescriptor().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdateCosmeticSettingsResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateCosmeticSettingsResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdateCosmeticSettingsResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_newBuilderForType() {
        return UpdateCosmeticSettingsResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(UpdateCosmeticSettingsResponse updateCosmeticSettingsResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_toBuilder().mergeFrom(updateCosmeticSettingsResponse);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UpdateCosmeticSettingsResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdateCosmeticSettingsResponse> parser() {
        return PARSER;
    }

    public Parser<UpdateCosmeticSettingsResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdateCosmeticSettingsResponse com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdateCosmeticSettingsResponseOrBuilder {
        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateCosmeticSettingsResponse.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clear() {
            super.clear();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_descriptor;
        }

        @Override
        public UpdateCosmeticSettingsResponse com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_getDefaultInstanceForType() {
            return UpdateCosmeticSettingsResponse.getDefaultInstance();
        }

        @Override
        public UpdateCosmeticSettingsResponse com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_build() {
            UpdateCosmeticSettingsResponse updateCosmeticSettingsResponse = this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial();
            if (!updateCosmeticSettingsResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(updateCosmeticSettingsResponse);
            }
            return updateCosmeticSettingsResponse;
        }

        @Override
        public UpdateCosmeticSettingsResponse com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial() {
            UpdateCosmeticSettingsResponse updateCosmeticSettingsResponse = new UpdateCosmeticSettingsResponse(this);
            this.onBuilt();
            return updateCosmeticSettingsResponse;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(Message message) {
            if (message instanceof UpdateCosmeticSettingsResponse) {
                return this.mergeFrom((UpdateCosmeticSettingsResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdateCosmeticSettingsResponse updateCosmeticSettingsResponse) {
            if (updateCosmeticSettingsResponse == UpdateCosmeticSettingsResponse.getDefaultInstance()) {
                return this;
            }
            this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeUnknownFields(updateCosmeticSettingsResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block8: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block8;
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
        public final Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsResponse$Builder_clone();
        }
    }
}

