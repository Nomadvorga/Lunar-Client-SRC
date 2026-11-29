/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.hud.v1;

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
import com.lunarclient.apollo.hud.v1.HudPositionOrBuilder;
import com.lunarclient.apollo.hud.v1.PositionProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class HudPosition
extends GeneratedMessageV3
implements HudPositionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int X_FIELD_NUMBER = 1;
    private float x_ = 0.0f;
    public static final int Y_FIELD_NUMBER = 2;
    private float y_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final HudPosition DEFAULT_INSTANCE = new HudPosition();
    private static final Parser<HudPosition> PARSER = new AbstractParser<HudPosition>(){

        @Override
        public HudPosition com_lunarclient_apollo_hud_v1_HudPosition_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = HudPosition.newBuilder();
            try {
                builder.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_hud_v1_HudPosition_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_hud_v1_HudPosition_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_hud_v1_HudPosition_buildPartial());
            }
            return builder.com_lunarclient_apollo_hud_v1_HudPosition_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private HudPosition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private HudPosition() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new HudPosition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_fieldAccessorTable.ensureFieldAccessorsInitialized(HudPosition.class, Builder.class);
    }

    @Override
    public float getX() {
        return this.x_;
    }

    @Override
    public float getY() {
        return this.y_;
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
        if (Float.floatToRawIntBits(this.x_) != 0) {
            codedOutputStream.writeFloat(1, this.x_);
        }
        if (Float.floatToRawIntBits(this.y_) != 0) {
            codedOutputStream.writeFloat(2, this.y_);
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
        if (Float.floatToRawIntBits(this.x_) != 0) {
            n += CodedOutputStream.computeFloatSize(1, this.x_);
        }
        if (Float.floatToRawIntBits(this.y_) != 0) {
            n += CodedOutputStream.computeFloatSize(2, this.y_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof HudPosition)) {
            return super.equals(object);
        }
        HudPosition hudPosition = (HudPosition)object;
        if (Float.floatToIntBits(this.getX()) != Float.floatToIntBits(hudPosition.getX())) {
            return false;
        }
        if (Float.floatToIntBits(this.getY()) != Float.floatToIntBits(hudPosition.getY())) {
            return false;
        }
        return this.getUnknownFields().equals(hudPosition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + HudPosition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Float.floatToIntBits(this.getX());
        n = 37 * n + 2;
        n = 53 * n + Float.floatToIntBits(this.getY());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static HudPosition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static HudPosition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static HudPosition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static HudPosition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static HudPosition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static HudPosition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static HudPosition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static HudPosition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static HudPosition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static HudPosition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static HudPosition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static HudPosition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_newBuilderForType() {
        return HudPosition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_hud_v1_HudPosition$Builder_toBuilder();
    }

    public static Builder newBuilder(HudPosition hudPosition) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_hud_v1_HudPosition$Builder_toBuilder().mergeFrom(hudPosition);
    }

    @Override
    public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static HudPosition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<HudPosition> parser() {
        return PARSER;
    }

    public Parser<HudPosition> getParserForType() {
        return PARSER;
    }

    @Override
    public HudPosition com_lunarclient_apollo_hud_v1_HudPosition_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_hud_v1_HudPosition_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_hud_v1_HudPosition_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements HudPositionOrBuilder {
        private int bitField0_;
        private float x_;
        private float y_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_fieldAccessorTable.ensureFieldAccessorsInitialized(HudPosition.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.x_ = 0.0f;
            this.y_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor;
        }

        @Override
        public HudPosition com_lunarclient_apollo_hud_v1_HudPosition_getDefaultInstanceForType() {
            return HudPosition.getDefaultInstance();
        }

        @Override
        public HudPosition com_lunarclient_apollo_hud_v1_HudPosition_build() {
            HudPosition hudPosition = this.com_lunarclient_apollo_hud_v1_HudPosition_buildPartial();
            if (!hudPosition.isInitialized()) {
                throw Builder.newUninitializedMessageException(hudPosition);
            }
            return hudPosition;
        }

        @Override
        public HudPosition com_lunarclient_apollo_hud_v1_HudPosition_buildPartial() {
            HudPosition hudPosition = new HudPosition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(hudPosition);
            }
            this.onBuilt();
            return hudPosition;
        }

        private void buildPartial0(HudPosition hudPosition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                hudPosition.x_ = this.x_;
            }
            if ((n & 2) != 0) {
                hudPosition.y_ = this.y_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(Message message) {
            if (message instanceof HudPosition) {
                return this.mergeFrom((HudPosition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(HudPosition hudPosition) {
            if (hudPosition == HudPosition.getDefaultInstance()) {
                return this;
            }
            if (hudPosition.getX() != 0.0f) {
                this.setX(hudPosition.getX());
            }
            if (hudPosition.getY() != 0.0f) {
                this.setY(hudPosition.getY());
            }
            this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeUnknownFields(hudPosition.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 13: {
                            this.x_ = codedInputStream.readFloat();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 21: {
                            this.y_ = codedInputStream.readFloat();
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
        public float getX() {
            return this.x_;
        }

        public Builder setX(float f) {
            this.x_ = f;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearX() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.x_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getY() {
            return this.y_;
        }

        public Builder setY(float f) {
            this.y_ = f;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearY() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.y_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_hud_v1_HudPosition$Builder_clone();
        }
    }
}

