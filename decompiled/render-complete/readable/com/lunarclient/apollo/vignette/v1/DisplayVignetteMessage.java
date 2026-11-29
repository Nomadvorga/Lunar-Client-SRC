/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.vignette.v1;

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
import com.lunarclient.apollo.vignette.v1.DisplayVignetteMessageOrBuilder;
import com.lunarclient.apollo.vignette.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayVignetteMessage
extends GeneratedMessageV3
implements DisplayVignetteMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int RESOURCE_LOCATION_FIELD_NUMBER = 1;
    volatile private Object resourceLocation_ = "";
    public static final int OPACITY_FIELD_NUMBER = 2;
    private float opacity_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final DisplayVignetteMessage DEFAULT_INSTANCE = new DisplayVignetteMessage();
    private static final Parser<DisplayVignetteMessage> PARSER = new AbstractParser<DisplayVignetteMessage>(){

        @Override
        public DisplayVignetteMessage com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayVignetteMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayVignetteMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayVignetteMessage() {
        super();
        this.resourceLocation_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayVignetteMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayVignetteMessage.class, Builder.class);
    }

    @Override
    public String getResourceLocation() {
        Object object = this.resourceLocation_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.resourceLocation_ = string;
        return string;
    }

    @Override
    public ByteString getResourceLocationBytes() {
        Object object = this.resourceLocation_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.resourceLocation_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public float getOpacity() {
        return this.opacity_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.resourceLocation_);
        }
        if (Float.floatToRawIntBits(this.opacity_) != 0) {
            codedOutputStream.writeFloat(2, this.opacity_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.resourceLocation_);
        }
        if (Float.floatToRawIntBits(this.opacity_) != 0) {
            n += CodedOutputStream.computeFloatSize(2, this.opacity_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayVignetteMessage)) {
            return super.equals(object);
        }
        DisplayVignetteMessage displayVignetteMessage = (DisplayVignetteMessage)object;
        if (!this.getResourceLocation().equals(displayVignetteMessage.getResourceLocation())) {
            return false;
        }
        if (Float.floatToIntBits(this.getOpacity()) != Float.floatToIntBits(displayVignetteMessage.getOpacity())) {
            return false;
        }
        return this.getUnknownFields().equals(displayVignetteMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayVignetteMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getResourceLocation().hashCode();
        n = 37 * n + 2;
        n = 53 * n + Float.floatToIntBits(this.getOpacity());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayVignetteMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayVignetteMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayVignetteMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayVignetteMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayVignetteMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayVignetteMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayVignetteMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayVignetteMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayVignetteMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayVignetteMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayVignetteMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayVignetteMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_newBuilderForType() {
        return DisplayVignetteMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayVignetteMessage displayVignetteMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_toBuilder().mergeFrom(displayVignetteMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayVignetteMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayVignetteMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayVignetteMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayVignetteMessage com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayVignetteMessageOrBuilder {
        private int bitField0_;
        private Object resourceLocation_ = "";
        private float opacity_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayVignetteMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.resourceLocation_ = "";
            this.opacity_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_descriptor;
        }

        @Override
        public DisplayVignetteMessage com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_getDefaultInstanceForType() {
            return DisplayVignetteMessage.getDefaultInstance();
        }

        @Override
        public DisplayVignetteMessage com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_build() {
            DisplayVignetteMessage displayVignetteMessage = this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial();
            if (!displayVignetteMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayVignetteMessage);
            }
            return displayVignetteMessage;
        }

        @Override
        public DisplayVignetteMessage com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial() {
            DisplayVignetteMessage displayVignetteMessage = new DisplayVignetteMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayVignetteMessage);
            }
            this.onBuilt();
            return displayVignetteMessage;
        }

        private void buildPartial0(DisplayVignetteMessage displayVignetteMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayVignetteMessage.resourceLocation_ = this.resourceLocation_;
            }
            if ((n & 2) != 0) {
                displayVignetteMessage.opacity_ = this.opacity_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayVignetteMessage) {
                return this.mergeFrom((DisplayVignetteMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayVignetteMessage displayVignetteMessage) {
            if (displayVignetteMessage == DisplayVignetteMessage.getDefaultInstance()) {
                return this;
            }
            if (!displayVignetteMessage.getResourceLocation().isEmpty()) {
                this.resourceLocation_ = displayVignetteMessage.resourceLocation_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (displayVignetteMessage.getOpacity() != 0.0f) {
                this.setOpacity(displayVignetteMessage.getOpacity());
            }
            this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeUnknownFields(displayVignetteMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.resourceLocation_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 21: {
                            this.opacity_ = codedInputStream.readFloat();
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
        public String getResourceLocation() {
            Object object = this.resourceLocation_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.resourceLocation_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getResourceLocationBytes() {
            Object object = this.resourceLocation_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.resourceLocation_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setResourceLocation(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.resourceLocation_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearResourceLocation() {
            this.resourceLocation_ = DisplayVignetteMessage.getDefaultInstance().getResourceLocation();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setResourceLocationBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayVignetteMessage.checkByteStringIsUtf8(byteString);
            this.resourceLocation_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public float getOpacity() {
            return this.opacity_;
        }

        public Builder setOpacity(float f) {
            this.opacity_ = f;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearOpacity() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.opacity_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage$Builder_clone();
        }
    }
}

