/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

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
import com.lunarclient.apollo.evnt.v1.EventProto;
import com.lunarclient.apollo.evnt.v1.EventTeamStatusMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EventTeamStatusMessage
extends GeneratedMessageV3
implements EventTeamStatusMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int TOP_WITHER_HEALTH_FIELD_NUMBER = 1;
    private float topWitherHealth_ = 0.0f;
    public static final int TOP_CRYSTAL_HEALTH_FIELD_NUMBER = 2;
    private float topCrystalHealth_ = 0.0f;
    public static final int MIDDLE_WITHER_HEALTH_FIELD_NUMBER = 3;
    private float middleWitherHealth_ = 0.0f;
    public static final int MIDDLE_CRYSTAL_HEALTH_FIELD_NUMBER = 4;
    private float middleCrystalHealth_ = 0.0f;
    public static final int BOTTOM_WITHER_HEALTH_FIELD_NUMBER = 5;
    private float bottomWitherHealth_ = 0.0f;
    public static final int BOTTOM_CRYSTAL_HEALTH_FIELD_NUMBER = 6;
    private float bottomCrystalHealth_ = 0.0f;
    public static final int DRAGON_HEALTH_FIELD_NUMBER = 7;
    private float dragonHealth_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final EventTeamStatusMessage DEFAULT_INSTANCE = new EventTeamStatusMessage();
    private static final Parser<EventTeamStatusMessage> PARSER = new AbstractParser<EventTeamStatusMessage>(){

        @Override
        public EventTeamStatusMessage com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EventTeamStatusMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EventTeamStatusMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EventTeamStatusMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EventTeamStatusMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventTeamStatusMessage.class, Builder.class);
    }

    @Override
    public float getTopWitherHealth() {
        return this.topWitherHealth_;
    }

    @Override
    public float getTopCrystalHealth() {
        return this.topCrystalHealth_;
    }

    @Override
    public float getMiddleWitherHealth() {
        return this.middleWitherHealth_;
    }

    @Override
    public float getMiddleCrystalHealth() {
        return this.middleCrystalHealth_;
    }

    @Override
    public float getBottomWitherHealth() {
        return this.bottomWitherHealth_;
    }

    @Override
    public float getBottomCrystalHealth() {
        return this.bottomCrystalHealth_;
    }

    @Override
    public float getDragonHealth() {
        return this.dragonHealth_;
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
        if (Float.floatToRawIntBits(this.topWitherHealth_) != 0) {
            codedOutputStream.writeFloat(1, this.topWitherHealth_);
        }
        if (Float.floatToRawIntBits(this.topCrystalHealth_) != 0) {
            codedOutputStream.writeFloat(2, this.topCrystalHealth_);
        }
        if (Float.floatToRawIntBits(this.middleWitherHealth_) != 0) {
            codedOutputStream.writeFloat(3, this.middleWitherHealth_);
        }
        if (Float.floatToRawIntBits(this.middleCrystalHealth_) != 0) {
            codedOutputStream.writeFloat(4, this.middleCrystalHealth_);
        }
        if (Float.floatToRawIntBits(this.bottomWitherHealth_) != 0) {
            codedOutputStream.writeFloat(5, this.bottomWitherHealth_);
        }
        if (Float.floatToRawIntBits(this.bottomCrystalHealth_) != 0) {
            codedOutputStream.writeFloat(6, this.bottomCrystalHealth_);
        }
        if (Float.floatToRawIntBits(this.dragonHealth_) != 0) {
            codedOutputStream.writeFloat(7, this.dragonHealth_);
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
        if (Float.floatToRawIntBits(this.topWitherHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(1, this.topWitherHealth_);
        }
        if (Float.floatToRawIntBits(this.topCrystalHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(2, this.topCrystalHealth_);
        }
        if (Float.floatToRawIntBits(this.middleWitherHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(3, this.middleWitherHealth_);
        }
        if (Float.floatToRawIntBits(this.middleCrystalHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(4, this.middleCrystalHealth_);
        }
        if (Float.floatToRawIntBits(this.bottomWitherHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(5, this.bottomWitherHealth_);
        }
        if (Float.floatToRawIntBits(this.bottomCrystalHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(6, this.bottomCrystalHealth_);
        }
        if (Float.floatToRawIntBits(this.dragonHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(7, this.dragonHealth_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EventTeamStatusMessage)) {
            return super.equals(object);
        }
        EventTeamStatusMessage eventTeamStatusMessage = (EventTeamStatusMessage)object;
        if (Float.floatToIntBits(this.getTopWitherHealth()) != Float.floatToIntBits(eventTeamStatusMessage.getTopWitherHealth())) {
            return false;
        }
        if (Float.floatToIntBits(this.getTopCrystalHealth()) != Float.floatToIntBits(eventTeamStatusMessage.getTopCrystalHealth())) {
            return false;
        }
        if (Float.floatToIntBits(this.getMiddleWitherHealth()) != Float.floatToIntBits(eventTeamStatusMessage.getMiddleWitherHealth())) {
            return false;
        }
        if (Float.floatToIntBits(this.getMiddleCrystalHealth()) != Float.floatToIntBits(eventTeamStatusMessage.getMiddleCrystalHealth())) {
            return false;
        }
        if (Float.floatToIntBits(this.getBottomWitherHealth()) != Float.floatToIntBits(eventTeamStatusMessage.getBottomWitherHealth())) {
            return false;
        }
        if (Float.floatToIntBits(this.getBottomCrystalHealth()) != Float.floatToIntBits(eventTeamStatusMessage.getBottomCrystalHealth())) {
            return false;
        }
        if (Float.floatToIntBits(this.getDragonHealth()) != Float.floatToIntBits(eventTeamStatusMessage.getDragonHealth())) {
            return false;
        }
        return this.getUnknownFields().equals(eventTeamStatusMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EventTeamStatusMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Float.floatToIntBits(this.getTopWitherHealth());
        n = 37 * n + 2;
        n = 53 * n + Float.floatToIntBits(this.getTopCrystalHealth());
        n = 37 * n + 3;
        n = 53 * n + Float.floatToIntBits(this.getMiddleWitherHealth());
        n = 37 * n + 4;
        n = 53 * n + Float.floatToIntBits(this.getMiddleCrystalHealth());
        n = 37 * n + 5;
        n = 53 * n + Float.floatToIntBits(this.getBottomWitherHealth());
        n = 37 * n + 6;
        n = 53 * n + Float.floatToIntBits(this.getBottomCrystalHealth());
        n = 37 * n + 7;
        n = 53 * n + Float.floatToIntBits(this.getDragonHealth());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EventTeamStatusMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EventTeamStatusMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EventTeamStatusMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EventTeamStatusMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EventTeamStatusMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EventTeamStatusMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EventTeamStatusMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EventTeamStatusMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventTeamStatusMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EventTeamStatusMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventTeamStatusMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EventTeamStatusMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_newBuilderForType() {
        return EventTeamStatusMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(EventTeamStatusMessage eventTeamStatusMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_toBuilder().mergeFrom(eventTeamStatusMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EventTeamStatusMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EventTeamStatusMessage> parser() {
        return PARSER;
    }

    public Parser<EventTeamStatusMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public EventTeamStatusMessage com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EventTeamStatusMessageOrBuilder {
        private int bitField0_;
        private float topWitherHealth_;
        private float topCrystalHealth_;
        private float middleWitherHealth_;
        private float middleCrystalHealth_;
        private float bottomWitherHealth_;
        private float bottomCrystalHealth_;
        private float dragonHealth_;

        public static final Descriptors.Descriptor getDescriptor() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventTeamStatusMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.topWitherHealth_ = 0.0f;
            this.topCrystalHealth_ = 0.0f;
            this.middleWitherHealth_ = 0.0f;
            this.middleCrystalHealth_ = 0.0f;
            this.bottomWitherHealth_ = 0.0f;
            this.bottomCrystalHealth_ = 0.0f;
            this.dragonHealth_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_descriptor;
        }

        @Override
        public EventTeamStatusMessage com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_getDefaultInstanceForType() {
            return EventTeamStatusMessage.getDefaultInstance();
        }

        @Override
        public EventTeamStatusMessage com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_build() {
            EventTeamStatusMessage eventTeamStatusMessage = this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial();
            if (!eventTeamStatusMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(eventTeamStatusMessage);
            }
            return eventTeamStatusMessage;
        }

        @Override
        public EventTeamStatusMessage com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial() {
            EventTeamStatusMessage eventTeamStatusMessage = new EventTeamStatusMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(eventTeamStatusMessage);
            }
            this.onBuilt();
            return eventTeamStatusMessage;
        }

        private void buildPartial0(EventTeamStatusMessage eventTeamStatusMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                eventTeamStatusMessage.topWitherHealth_ = this.topWitherHealth_;
            }
            if ((n & 2) != 0) {
                eventTeamStatusMessage.topCrystalHealth_ = this.topCrystalHealth_;
            }
            if ((n & 4) != 0) {
                eventTeamStatusMessage.middleWitherHealth_ = this.middleWitherHealth_;
            }
            if ((n & 8) != 0) {
                eventTeamStatusMessage.middleCrystalHealth_ = this.middleCrystalHealth_;
            }
            if ((n & 0x10) != 0) {
                eventTeamStatusMessage.bottomWitherHealth_ = this.bottomWitherHealth_;
            }
            if ((n & 0x20) != 0) {
                eventTeamStatusMessage.bottomCrystalHealth_ = this.bottomCrystalHealth_;
            }
            if ((n & 0x40) != 0) {
                eventTeamStatusMessage.dragonHealth_ = this.dragonHealth_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(Message message) {
            if (message instanceof EventTeamStatusMessage) {
                return this.mergeFrom((EventTeamStatusMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EventTeamStatusMessage eventTeamStatusMessage) {
            if (eventTeamStatusMessage == EventTeamStatusMessage.getDefaultInstance()) {
                return this;
            }
            if (eventTeamStatusMessage.getTopWitherHealth() != 0.0f) {
                this.setTopWitherHealth(eventTeamStatusMessage.getTopWitherHealth());
            }
            if (eventTeamStatusMessage.getTopCrystalHealth() != 0.0f) {
                this.setTopCrystalHealth(eventTeamStatusMessage.getTopCrystalHealth());
            }
            if (eventTeamStatusMessage.getMiddleWitherHealth() != 0.0f) {
                this.setMiddleWitherHealth(eventTeamStatusMessage.getMiddleWitherHealth());
            }
            if (eventTeamStatusMessage.getMiddleCrystalHealth() != 0.0f) {
                this.setMiddleCrystalHealth(eventTeamStatusMessage.getMiddleCrystalHealth());
            }
            if (eventTeamStatusMessage.getBottomWitherHealth() != 0.0f) {
                this.setBottomWitherHealth(eventTeamStatusMessage.getBottomWitherHealth());
            }
            if (eventTeamStatusMessage.getBottomCrystalHealth() != 0.0f) {
                this.setBottomCrystalHealth(eventTeamStatusMessage.getBottomCrystalHealth());
            }
            if (eventTeamStatusMessage.getDragonHealth() != 0.0f) {
                this.setDragonHealth(eventTeamStatusMessage.getDragonHealth());
            }
            this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeUnknownFields(eventTeamStatusMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block15: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block15;
                        }
                        case 13: {
                            this.topWitherHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 1;
                            continue block15;
                        }
                        case 21: {
                            this.topCrystalHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 2;
                            continue block15;
                        }
                        case 29: {
                            this.middleWitherHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 4;
                            continue block15;
                        }
                        case 37: {
                            this.middleCrystalHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 8;
                            continue block15;
                        }
                        case 45: {
                            this.bottomWitherHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x10;
                            continue block15;
                        }
                        case 53: {
                            this.bottomCrystalHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x20;
                            continue block15;
                        }
                        case 61: {
                            this.dragonHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x40;
                            continue block15;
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
        public float getTopWitherHealth() {
            return this.topWitherHealth_;
        }

        public Builder setTopWitherHealth(float f) {
            this.topWitherHealth_ = f;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearTopWitherHealth() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.topWitherHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getTopCrystalHealth() {
            return this.topCrystalHealth_;
        }

        public Builder setTopCrystalHealth(float f) {
            this.topCrystalHealth_ = f;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearTopCrystalHealth() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.topCrystalHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getMiddleWitherHealth() {
            return this.middleWitherHealth_;
        }

        public Builder setMiddleWitherHealth(float f) {
            this.middleWitherHealth_ = f;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearMiddleWitherHealth() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.middleWitherHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getMiddleCrystalHealth() {
            return this.middleCrystalHealth_;
        }

        public Builder setMiddleCrystalHealth(float f) {
            this.middleCrystalHealth_ = f;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearMiddleCrystalHealth() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.middleCrystalHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getBottomWitherHealth() {
            return this.bottomWitherHealth_;
        }

        public Builder setBottomWitherHealth(float f) {
            this.bottomWitherHealth_ = f;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearBottomWitherHealth() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.bottomWitherHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getBottomCrystalHealth() {
            return this.bottomCrystalHealth_;
        }

        public Builder setBottomCrystalHealth(float f) {
            this.bottomCrystalHealth_ = f;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearBottomCrystalHealth() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.bottomCrystalHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getDragonHealth() {
            return this.dragonHealth_;
        }

        public Builder setDragonHealth(float f) {
            this.dragonHealth_ = f;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearDragonHealth() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.dragonHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage$Builder_clone();
        }
    }
}

