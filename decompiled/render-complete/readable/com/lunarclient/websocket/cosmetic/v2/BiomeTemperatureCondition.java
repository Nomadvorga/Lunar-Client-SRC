/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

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
import com.lunarclient.websocket.cosmetic.v2.BiomeTemperatureConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BiomeTemperatureCondition
extends GeneratedMessageV3
implements BiomeTemperatureConditionOrBuilder {
    final private static long serialVersionUID = 0L;
    final public static int TEMPERATURE_FIELD_NUMBER = 1;
    private int temperature_ = 0;
    private byte memoizedIsInitialized = -1;
    final private static BiomeTemperatureCondition DEFAULT_INSTANCE = new BiomeTemperatureCondition();
    final private static Parser<BiomeTemperatureCondition> PARSER = new AbstractParser<BiomeTemperatureCondition>(){

        @Override
        public BiomeTemperatureCondition com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = BiomeTemperatureCondition.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private BiomeTemperatureCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private BiomeTemperatureCondition() {
        super();
        this.temperature_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new BiomeTemperatureCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(BiomeTemperatureCondition.class, Builder.class);
    }

    @Override
    public int getTemperatureValue() {
        return this.temperature_;
    }

    @Override
    public Temperature getTemperature() {
        Temperature temperature = Temperature.forNumber(this.temperature_);
        return temperature == null ? Temperature.UNRECOGNIZED : temperature;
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
        if (this.temperature_ != Temperature.TEMPERATURE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.temperature_);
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
        if (this.temperature_ != Temperature.TEMPERATURE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.temperature_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BiomeTemperatureCondition)) {
            return super.equals(object);
        }
        BiomeTemperatureCondition biomeTemperatureCondition = (BiomeTemperatureCondition)object;
        if (this.temperature_ != biomeTemperatureCondition.temperature_) {
            return false;
        }
        return this.getUnknownFields().equals(biomeTemperatureCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + BiomeTemperatureCondition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.temperature_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static BiomeTemperatureCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static BiomeTemperatureCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static BiomeTemperatureCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static BiomeTemperatureCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static BiomeTemperatureCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static BiomeTemperatureCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static BiomeTemperatureCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static BiomeTemperatureCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BiomeTemperatureCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BiomeTemperatureCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BiomeTemperatureCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static BiomeTemperatureCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_newBuilderForType() {
        return BiomeTemperatureCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_toBuilder();
    }

    public static Builder newBuilder(BiomeTemperatureCondition biomeTemperatureCondition) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_toBuilder().mergeFrom(biomeTemperatureCondition);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static BiomeTemperatureCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BiomeTemperatureCondition> parser() {
        return PARSER;
    }

    public Parser<BiomeTemperatureCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public BiomeTemperatureCondition com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements BiomeTemperatureConditionOrBuilder {
        private int bitField0_;
        private int temperature_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(BiomeTemperatureCondition.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.temperature_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_descriptor;
        }

        @Override
        public BiomeTemperatureCondition com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_getDefaultInstanceForType() {
            return BiomeTemperatureCondition.getDefaultInstance();
        }

        @Override
        public BiomeTemperatureCondition com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_build() {
            BiomeTemperatureCondition biomeTemperatureCondition = this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial();
            if (!biomeTemperatureCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(biomeTemperatureCondition);
            }
            return biomeTemperatureCondition;
        }

        @Override
        public BiomeTemperatureCondition com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial() {
            BiomeTemperatureCondition biomeTemperatureCondition = new BiomeTemperatureCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(biomeTemperatureCondition);
            }
            this.onBuilt();
            return biomeTemperatureCondition;
        }

        private void buildPartial0(BiomeTemperatureCondition biomeTemperatureCondition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                biomeTemperatureCondition.temperature_ = this.temperature_;
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(Message message) {
            if (message instanceof BiomeTemperatureCondition) {
                return this.mergeFrom((BiomeTemperatureCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(BiomeTemperatureCondition biomeTemperatureCondition) {
            if (biomeTemperatureCondition == BiomeTemperatureCondition.getDefaultInstance()) {
                return this;
            }
            if (biomeTemperatureCondition.temperature_ != 0) {
                this.setTemperatureValue(biomeTemperatureCondition.getTemperatureValue());
            }
            this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeUnknownFields(biomeTemperatureCondition.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 8: {
                            this.temperature_ = codedInputStream.readEnum();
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
        public int getTemperatureValue() {
            return this.temperature_;
        }

        public Builder setTemperatureValue(int n) {
            this.temperature_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public Temperature getTemperature() {
            Temperature temperature = Temperature.forNumber(this.temperature_);
            return temperature == null ? Temperature.UNRECOGNIZED : temperature;
        }

        public Builder setTemperature(Temperature temperature) {
            if (temperature == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.temperature_ = temperature.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearTemperature() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.temperature_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Builder_clone();
        }
    }

    public static enum Temperature implements ProtocolMessageEnum
    {
        TEMPERATURE_UNSPECIFIED(0),
        TEMPERATURE_HOT(1),
        TEMPERATURE_COLD(2),
        UNRECOGNIZED(-1);

        final public static int TEMPERATURE_UNSPECIFIED_VALUE = 0;
        final public static int TEMPERATURE_HOT_VALUE = 1;
        final public static int TEMPERATURE_COLD_VALUE = 2;
        final private static Internal.EnumLiteMap<Temperature> internalValueMap;
        final private static Temperature[] VALUES;
        final private int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Temperature valueOf(int n) {
            return Temperature.forNumber(n);
        }

        public static Temperature forNumber(int n) {
            switch (n) {
                case 0: {
                    return TEMPERATURE_UNSPECIFIED;
                }
                case 1: {
                    return TEMPERATURE_HOT;
                }
                case 2: {
                    return TEMPERATURE_COLD;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Temperature> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Temperature.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Temperature.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return BiomeTemperatureCondition.getDescriptor().getEnumTypes().get(0);
        }

        public static Temperature valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Temperature.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Temperature(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Temperature>(){

                @Override
                public Temperature com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Temperature_findValueByNumber(int n) {
                    return Temperature.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition$Temperature_findValueByNumber(n);
                }
            };
            VALUES = Temperature.values();
        }
    }
}

