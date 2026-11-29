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
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.MovementStateConditionOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MovementStateCondition
extends GeneratedMessageV3
implements MovementStateConditionOrBuilder {
    final private static long serialVersionUID = 0L;
    final public static int STATE_FIELD_NUMBER = 1;
    private int state_ = 0;
    private byte memoizedIsInitialized = -1;
    final private static MovementStateCondition DEFAULT_INSTANCE = new MovementStateCondition();
    final private static Parser<MovementStateCondition> PARSER = new AbstractParser<MovementStateCondition>(){

        @Override
        public MovementStateCondition com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = MovementStateCondition.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private MovementStateCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private MovementStateCondition() {
        super();
        this.state_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new MovementStateCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_MovementStateCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_MovementStateCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(MovementStateCondition.class, Builder.class);
    }

    @Override
    public int getStateValue() {
        return this.state_;
    }

    @Override
    public State getState() {
        State state = State.forNumber(this.state_);
        return state == null ? State.UNRECOGNIZED : state;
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
        if (this.state_ != State.STATE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.state_);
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
        if (this.state_ != State.STATE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.state_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MovementStateCondition)) {
            return super.equals(object);
        }
        MovementStateCondition movementStateCondition = (MovementStateCondition)object;
        if (this.state_ != movementStateCondition.state_) {
            return false;
        }
        return this.getUnknownFields().equals(movementStateCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + MovementStateCondition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.state_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static MovementStateCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static MovementStateCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static MovementStateCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static MovementStateCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static MovementStateCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static MovementStateCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static MovementStateCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static MovementStateCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MovementStateCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static MovementStateCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MovementStateCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static MovementStateCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_newBuilderForType() {
        return MovementStateCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_toBuilder();
    }

    public static Builder newBuilder(MovementStateCondition movementStateCondition) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_toBuilder().mergeFrom(movementStateCondition);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static MovementStateCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<MovementStateCondition> parser() {
        return PARSER;
    }

    public Parser<MovementStateCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public MovementStateCondition com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements MovementStateConditionOrBuilder {
        private int bitField0_;
        private int state_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_MovementStateCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_MovementStateCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(MovementStateCondition.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.state_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_MovementStateCondition_descriptor;
        }

        @Override
        public MovementStateCondition com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_getDefaultInstanceForType() {
            return MovementStateCondition.getDefaultInstance();
        }

        @Override
        public MovementStateCondition com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_build() {
            MovementStateCondition movementStateCondition = this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial();
            if (!movementStateCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(movementStateCondition);
            }
            return movementStateCondition;
        }

        @Override
        public MovementStateCondition com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial() {
            MovementStateCondition movementStateCondition = new MovementStateCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(movementStateCondition);
            }
            this.onBuilt();
            return movementStateCondition;
        }

        private void buildPartial0(MovementStateCondition movementStateCondition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                movementStateCondition.state_ = this.state_;
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(Message message) {
            if (message instanceof MovementStateCondition) {
                return this.mergeFrom((MovementStateCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(MovementStateCondition movementStateCondition) {
            if (movementStateCondition == MovementStateCondition.getDefaultInstance()) {
                return this;
            }
            if (movementStateCondition.state_ != 0) {
                this.setStateValue(movementStateCondition.getStateValue());
            }
            this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeUnknownFields(movementStateCondition.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.state_ = codedInputStream.readEnum();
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
        public int getStateValue() {
            return this.state_;
        }

        public Builder setStateValue(int n) {
            this.state_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public State getState() {
            State state = State.forNumber(this.state_);
            return state == null ? State.UNRECOGNIZED : state;
        }

        public Builder setState(State state) {
            if (state == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.state_ = state.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearState() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.state_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$Builder_clone();
        }
    }

    public static enum State implements ProtocolMessageEnum
    {
        STATE_UNSPECIFIED(0),
        STATE_SWIMMING(1),
        STATE_CREATIVE_FLYING(2),
        STATE_ELYTRA_FLYING(3),
        UNRECOGNIZED(-1);

        final public static int STATE_UNSPECIFIED_VALUE = 0;
        final public static int STATE_SWIMMING_VALUE = 1;
        final public static int STATE_CREATIVE_FLYING_VALUE = 2;
        final public static int STATE_ELYTRA_FLYING_VALUE = 3;
        final private static Internal.EnumLiteMap<State> internalValueMap;
        final private static State[] VALUES;
        final private int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static State valueOf(int n) {
            return State.forNumber(n);
        }

        public static State forNumber(int n) {
            switch (n) {
                case 0: {
                    return STATE_UNSPECIFIED;
                }
                case 1: {
                    return STATE_SWIMMING;
                }
                case 2: {
                    return STATE_CREATIVE_FLYING;
                }
                case 3: {
                    return STATE_ELYTRA_FLYING;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<State> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return State.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return State.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return MovementStateCondition.getDescriptor().getEnumTypes().get(0);
        }

        public static State valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != State.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private State(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<State>(){

                @Override
                public State com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$State_findValueByNumber(int n) {
                    return State.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition$State_findValueByNumber(n);
                }
            };
            VALUES = State.values();
        }
    }
}

