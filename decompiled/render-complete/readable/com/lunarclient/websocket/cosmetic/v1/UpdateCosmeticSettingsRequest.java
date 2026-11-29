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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettings;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettingsOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.ServiceProto;
import com.lunarclient.websocket.cosmetic.v1.UpdateCosmeticSettingsRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UpdateCosmeticSettingsRequest
extends GeneratedMessageV3
implements UpdateCosmeticSettingsRequestOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int SETTINGS_FIELD_NUMBER = 1;
    private CustomizableCosmeticSettings settings_;
    private byte memoizedIsInitialized = -1;
    final private static UpdateCosmeticSettingsRequest DEFAULT_INSTANCE = new UpdateCosmeticSettingsRequest();
    final private static Parser<UpdateCosmeticSettingsRequest> PARSER = new AbstractParser<UpdateCosmeticSettingsRequest>(){

        @Override
        public UpdateCosmeticSettingsRequest com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdateCosmeticSettingsRequest.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UpdateCosmeticSettingsRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdateCosmeticSettingsRequest() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdateCosmeticSettingsRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateCosmeticSettingsRequest.class, Builder.class);
    }

    @Override
    public boolean hasSettings() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public CustomizableCosmeticSettings getSettings() {
        return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
    }

    @Override
    public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder() {
        return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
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
            codedOutputStream.writeMessage(1, this.getSettings());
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
            n += CodedOutputStream.computeMessageSize(1, this.getSettings());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdateCosmeticSettingsRequest)) {
            return super.equals(object);
        }
        UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest = (UpdateCosmeticSettingsRequest)object;
        if (this.hasSettings() != updateCosmeticSettingsRequest.hasSettings()) {
            return false;
        }
        if (this.hasSettings() && !this.getSettings().equals(updateCosmeticSettingsRequest.getSettings())) {
            return false;
        }
        return this.getUnknownFields().equals(updateCosmeticSettingsRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdateCosmeticSettingsRequest.getDescriptor().hashCode();
        if (this.hasSettings()) {
            n = 37 * n + 1;
            n = 53 * n + this.getSettings().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdateCosmeticSettingsRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateCosmeticSettingsRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdateCosmeticSettingsRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_newBuilderForType() {
        return UpdateCosmeticSettingsRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_toBuilder();
    }

    public static Builder newBuilder(UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_toBuilder().mergeFrom(updateCosmeticSettingsRequest);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UpdateCosmeticSettingsRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdateCosmeticSettingsRequest> parser() {
        return PARSER;
    }

    public Parser<UpdateCosmeticSettingsRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdateCosmeticSettingsRequest com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdateCosmeticSettingsRequestOrBuilder {
        private int bitField0_;
        private CustomizableCosmeticSettings settings_;
        private SingleFieldBuilderV3<CustomizableCosmeticSettings, CustomizableCosmeticSettings.Builder, CustomizableCosmeticSettingsOrBuilder> settingsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateCosmeticSettingsRequest.class, Builder.class);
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
                this.getSettingsFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.settings_ = null;
            if (this.settingsBuilder_ != null) {
                this.settingsBuilder_.dispose();
                this.settingsBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_descriptor;
        }

        @Override
        public UpdateCosmeticSettingsRequest com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_getDefaultInstanceForType() {
            return UpdateCosmeticSettingsRequest.getDefaultInstance();
        }

        @Override
        public UpdateCosmeticSettingsRequest com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_build() {
            UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest = this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial();
            if (!updateCosmeticSettingsRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(updateCosmeticSettingsRequest);
            }
            return updateCosmeticSettingsRequest;
        }

        @Override
        public UpdateCosmeticSettingsRequest com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial() {
            UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest = new UpdateCosmeticSettingsRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(updateCosmeticSettingsRequest);
            }
            this.onBuilt();
            return updateCosmeticSettingsRequest;
        }

        private void buildPartial0(UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                updateCosmeticSettingsRequest.settings_ = this.settingsBuilder_ == null ? this.settings_ : this.settingsBuilder_.build();
                n2 |= 1;
            }
            UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest2 = updateCosmeticSettingsRequest;
            updateCosmeticSettingsRequest2.bitField0_ = updateCosmeticSettingsRequest2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(Message message) {
            if (message instanceof UpdateCosmeticSettingsRequest) {
                return this.mergeFrom((UpdateCosmeticSettingsRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest) {
            if (updateCosmeticSettingsRequest == UpdateCosmeticSettingsRequest.getDefaultInstance()) {
                return this;
            }
            if (updateCosmeticSettingsRequest.hasSettings()) {
                this.mergeSettings(updateCosmeticSettingsRequest.getSettings());
            }
            this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeUnknownFields(updateCosmeticSettingsRequest.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getSettingsFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasSettings() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public CustomizableCosmeticSettings getSettings() {
            if (this.settingsBuilder_ == null) {
                return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
            }
            return this.settingsBuilder_.getMessage();
        }

        public Builder setSettings(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (this.settingsBuilder_ == null) {
                if (customizableCosmeticSettings == null) {
                    throw new NullPointerException();
                }
                this.settings_ = customizableCosmeticSettings;
            } else {
                this.settingsBuilder_.setMessage(customizableCosmeticSettings);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setSettings(CustomizableCosmeticSettings.Builder builder) {
            if (this.settingsBuilder_ == null) {
                this.settings_ = builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build();
            } else {
                this.settingsBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeSettings(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (this.settingsBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.settings_ != null && this.settings_ != CustomizableCosmeticSettings.getDefaultInstance()) {
                    this.getSettingsBuilder().mergeFrom(customizableCosmeticSettings);
                } else {
                    this.settings_ = customizableCosmeticSettings;
                }
            } else {
                this.settingsBuilder_.mergeFrom(customizableCosmeticSettings);
            }
            if (this.settings_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearSettings() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.settings_ = null;
            if (this.settingsBuilder_ != null) {
                this.settingsBuilder_.dispose();
                this.settingsBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public CustomizableCosmeticSettings.Builder getSettingsBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getSettingsFieldBuilder().getBuilder();
        }

        @Override
        public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder() {
            if (this.settingsBuilder_ != null) {
                return this.settingsBuilder_.getMessageOrBuilder();
            }
            return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
        }

        private SingleFieldBuilderV3<CustomizableCosmeticSettings, CustomizableCosmeticSettings.Builder, CustomizableCosmeticSettingsOrBuilder> getSettingsFieldBuilder() {
            if (this.settingsBuilder_ == null) {
                this.settingsBuilder_ = new SingleFieldBuilderV3(this.getSettings(), this.getParentForChildren(), this.isClean());
                this.settings_ = null;
            }
            return this.settingsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_UpdateCosmeticSettingsRequest$Builder_clone();
        }
    }
}

