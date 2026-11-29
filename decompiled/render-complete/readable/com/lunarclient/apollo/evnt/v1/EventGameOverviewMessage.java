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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.EventGameOverviewMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventProto;
import com.lunarclient.apollo.evnt.v1.EventTeamStatusMessage;
import com.lunarclient.apollo.evnt.v1.EventTeamStatusMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EventGameOverviewMessage
extends GeneratedMessageV3
implements EventGameOverviewMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int TEAM_ONE_STATUS_FIELD_NUMBER = 1;
    private EventTeamStatusMessage teamOneStatus_;
    public static final int TEAM_TWO_STATUS_FIELD_NUMBER = 2;
    private EventTeamStatusMessage teamTwoStatus_;
    public static final int TIER_THREE_HEALTH_FIELD_NUMBER = 3;
    private float tierThreeHealth_ = 0.0f;
    public static final int GAME_START_TIME_FIELD_NUMBER = 4;
    private long gameStartTime_ = 0L;
    public static final int WITHER_SHIELDS_FIELD_NUMBER = 5;
    private boolean witherShields_ = false;
    public static final int LOCK_GAME_TIME_FIELD_NUMBER = 6;
    private boolean lockGameTime_ = false;
    public static final int MID_RESPAWN_TIME_FIELD_NUMBER = 7;
    private long midRespawnTime_ = 0L;
    private byte memoizedIsInitialized = -1;
    private static final EventGameOverviewMessage DEFAULT_INSTANCE = new EventGameOverviewMessage();
    private static final Parser<EventGameOverviewMessage> PARSER = new AbstractParser<EventGameOverviewMessage>(){

        @Override
        public EventGameOverviewMessage com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EventGameOverviewMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EventGameOverviewMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EventGameOverviewMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EventGameOverviewMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventGameOverviewMessage.class, Builder.class);
    }

    @Override
    public boolean hasTeamOneStatus() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public EventTeamStatusMessage getTeamOneStatus() {
        return this.teamOneStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamOneStatus_;
    }

    @Override
    public EventTeamStatusMessageOrBuilder getTeamOneStatusOrBuilder() {
        return this.teamOneStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamOneStatus_;
    }

    @Override
    public boolean hasTeamTwoStatus() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public EventTeamStatusMessage getTeamTwoStatus() {
        return this.teamTwoStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamTwoStatus_;
    }

    @Override
    public EventTeamStatusMessageOrBuilder getTeamTwoStatusOrBuilder() {
        return this.teamTwoStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamTwoStatus_;
    }

    @Override
    public float getTierThreeHealth() {
        return this.tierThreeHealth_;
    }

    @Override
    public long getGameStartTime() {
        return this.gameStartTime_;
    }

    @Override
    public boolean getWitherShields() {
        return this.witherShields_;
    }

    @Override
    public boolean getLockGameTime() {
        return this.lockGameTime_;
    }

    @Override
    public long getMidRespawnTime() {
        return this.midRespawnTime_;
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
            codedOutputStream.writeMessage(1, this.getTeamOneStatus());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getTeamTwoStatus());
        }
        if (Float.floatToRawIntBits(this.tierThreeHealth_) != 0) {
            codedOutputStream.writeFloat(3, this.tierThreeHealth_);
        }
        if (this.gameStartTime_ != 0L) {
            codedOutputStream.writeInt64(4, this.gameStartTime_);
        }
        if (this.witherShields_) {
            codedOutputStream.writeBool(5, this.witherShields_);
        }
        if (this.lockGameTime_) {
            codedOutputStream.writeBool(6, this.lockGameTime_);
        }
        if (this.midRespawnTime_ != 0L) {
            codedOutputStream.writeInt64(7, this.midRespawnTime_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getTeamOneStatus());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getTeamTwoStatus());
        }
        if (Float.floatToRawIntBits(this.tierThreeHealth_) != 0) {
            n += CodedOutputStream.computeFloatSize(3, this.tierThreeHealth_);
        }
        if (this.gameStartTime_ != 0L) {
            n += CodedOutputStream.computeInt64Size(4, this.gameStartTime_);
        }
        if (this.witherShields_) {
            n += CodedOutputStream.computeBoolSize(5, this.witherShields_);
        }
        if (this.lockGameTime_) {
            n += CodedOutputStream.computeBoolSize(6, this.lockGameTime_);
        }
        if (this.midRespawnTime_ != 0L) {
            n += CodedOutputStream.computeInt64Size(7, this.midRespawnTime_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EventGameOverviewMessage)) {
            return super.equals(object);
        }
        EventGameOverviewMessage eventGameOverviewMessage = (EventGameOverviewMessage)object;
        if (this.hasTeamOneStatus() != eventGameOverviewMessage.hasTeamOneStatus()) {
            return false;
        }
        if (this.hasTeamOneStatus() && !this.getTeamOneStatus().equals(eventGameOverviewMessage.getTeamOneStatus())) {
            return false;
        }
        if (this.hasTeamTwoStatus() != eventGameOverviewMessage.hasTeamTwoStatus()) {
            return false;
        }
        if (this.hasTeamTwoStatus() && !this.getTeamTwoStatus().equals(eventGameOverviewMessage.getTeamTwoStatus())) {
            return false;
        }
        if (Float.floatToIntBits(this.getTierThreeHealth()) != Float.floatToIntBits(eventGameOverviewMessage.getTierThreeHealth())) {
            return false;
        }
        if (this.getGameStartTime() != eventGameOverviewMessage.getGameStartTime()) {
            return false;
        }
        if (this.getWitherShields() != eventGameOverviewMessage.getWitherShields()) {
            return false;
        }
        if (this.getLockGameTime() != eventGameOverviewMessage.getLockGameTime()) {
            return false;
        }
        if (this.getMidRespawnTime() != eventGameOverviewMessage.getMidRespawnTime()) {
            return false;
        }
        return this.getUnknownFields().equals(eventGameOverviewMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EventGameOverviewMessage.getDescriptor().hashCode();
        if (this.hasTeamOneStatus()) {
            n = 37 * n + 1;
            n = 53 * n + this.getTeamOneStatus().hashCode();
        }
        if (this.hasTeamTwoStatus()) {
            n = 37 * n + 2;
            n = 53 * n + this.getTeamTwoStatus().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + Float.floatToIntBits(this.getTierThreeHealth());
        n = 37 * n + 4;
        n = 53 * n + Internal.hashLong(this.getGameStartTime());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getWitherShields());
        n = 37 * n + 6;
        n = 53 * n + Internal.hashBoolean(this.getLockGameTime());
        n = 37 * n + 7;
        n = 53 * n + Internal.hashLong(this.getMidRespawnTime());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EventGameOverviewMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EventGameOverviewMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EventGameOverviewMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EventGameOverviewMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EventGameOverviewMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EventGameOverviewMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EventGameOverviewMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EventGameOverviewMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventGameOverviewMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EventGameOverviewMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventGameOverviewMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EventGameOverviewMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_newBuilderForType() {
        return EventGameOverviewMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(EventGameOverviewMessage eventGameOverviewMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_toBuilder().mergeFrom(eventGameOverviewMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EventGameOverviewMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EventGameOverviewMessage> parser() {
        return PARSER;
    }

    public Parser<EventGameOverviewMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public EventGameOverviewMessage com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EventGameOverviewMessageOrBuilder {
        private int bitField0_;
        private EventTeamStatusMessage teamOneStatus_;
        private SingleFieldBuilderV3<EventTeamStatusMessage, EventTeamStatusMessage.Builder, EventTeamStatusMessageOrBuilder> teamOneStatusBuilder_;
        private EventTeamStatusMessage teamTwoStatus_;
        private SingleFieldBuilderV3<EventTeamStatusMessage, EventTeamStatusMessage.Builder, EventTeamStatusMessageOrBuilder> teamTwoStatusBuilder_;
        private float tierThreeHealth_;
        private long gameStartTime_;
        private boolean witherShields_;
        private boolean lockGameTime_;
        private long midRespawnTime_;

        public static final Descriptors.Descriptor getDescriptor() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventGameOverviewMessage.class, Builder.class);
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
                this.getTeamOneStatusFieldBuilder();
                this.getTeamTwoStatusFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.teamOneStatus_ = null;
            if (this.teamOneStatusBuilder_ != null) {
                this.teamOneStatusBuilder_.dispose();
                this.teamOneStatusBuilder_ = null;
            }
            this.teamTwoStatus_ = null;
            if (this.teamTwoStatusBuilder_ != null) {
                this.teamTwoStatusBuilder_.dispose();
                this.teamTwoStatusBuilder_ = null;
            }
            this.tierThreeHealth_ = 0.0f;
            this.gameStartTime_ = 0L;
            this.witherShields_ = false;
            this.lockGameTime_ = false;
            this.midRespawnTime_ = 0L;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_descriptor;
        }

        @Override
        public EventGameOverviewMessage com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_getDefaultInstanceForType() {
            return EventGameOverviewMessage.getDefaultInstance();
        }

        @Override
        public EventGameOverviewMessage com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_build() {
            EventGameOverviewMessage eventGameOverviewMessage = this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial();
            if (!eventGameOverviewMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(eventGameOverviewMessage);
            }
            return eventGameOverviewMessage;
        }

        @Override
        public EventGameOverviewMessage com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial() {
            EventGameOverviewMessage eventGameOverviewMessage = new EventGameOverviewMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(eventGameOverviewMessage);
            }
            this.onBuilt();
            return eventGameOverviewMessage;
        }

        private void buildPartial0(EventGameOverviewMessage eventGameOverviewMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                eventGameOverviewMessage.teamOneStatus_ = this.teamOneStatusBuilder_ == null ? this.teamOneStatus_ : this.teamOneStatusBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                eventGameOverviewMessage.teamTwoStatus_ = this.teamTwoStatusBuilder_ == null ? this.teamTwoStatus_ : this.teamTwoStatusBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                eventGameOverviewMessage.tierThreeHealth_ = this.tierThreeHealth_;
            }
            if ((n & 8) != 0) {
                eventGameOverviewMessage.gameStartTime_ = this.gameStartTime_;
            }
            if ((n & 0x10) != 0) {
                eventGameOverviewMessage.witherShields_ = this.witherShields_;
            }
            if ((n & 0x20) != 0) {
                eventGameOverviewMessage.lockGameTime_ = this.lockGameTime_;
            }
            if ((n & 0x40) != 0) {
                eventGameOverviewMessage.midRespawnTime_ = this.midRespawnTime_;
            }
            EventGameOverviewMessage eventGameOverviewMessage2 = eventGameOverviewMessage;
            eventGameOverviewMessage2.bitField0_ = eventGameOverviewMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(Message message) {
            if (message instanceof EventGameOverviewMessage) {
                return this.mergeFrom((EventGameOverviewMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EventGameOverviewMessage eventGameOverviewMessage) {
            if (eventGameOverviewMessage == EventGameOverviewMessage.getDefaultInstance()) {
                return this;
            }
            if (eventGameOverviewMessage.hasTeamOneStatus()) {
                this.mergeTeamOneStatus(eventGameOverviewMessage.getTeamOneStatus());
            }
            if (eventGameOverviewMessage.hasTeamTwoStatus()) {
                this.mergeTeamTwoStatus(eventGameOverviewMessage.getTeamTwoStatus());
            }
            if (eventGameOverviewMessage.getTierThreeHealth() != 0.0f) {
                this.setTierThreeHealth(eventGameOverviewMessage.getTierThreeHealth());
            }
            if (eventGameOverviewMessage.getGameStartTime() != 0L) {
                this.setGameStartTime(eventGameOverviewMessage.getGameStartTime());
            }
            if (eventGameOverviewMessage.getWitherShields()) {
                this.setWitherShields(eventGameOverviewMessage.getWitherShields());
            }
            if (eventGameOverviewMessage.getLockGameTime()) {
                this.setLockGameTime(eventGameOverviewMessage.getLockGameTime());
            }
            if (eventGameOverviewMessage.getMidRespawnTime() != 0L) {
                this.setMidRespawnTime(eventGameOverviewMessage.getMidRespawnTime());
            }
            this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeUnknownFields(eventGameOverviewMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 10: {
                            codedInputStream.readMessage(this.getTeamOneStatusFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block15;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getTeamTwoStatusFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block15;
                        }
                        case 29: {
                            this.tierThreeHealth_ = codedInputStream.readFloat();
                            this.bitField0_ |= 4;
                            continue block15;
                        }
                        case 32: {
                            this.gameStartTime_ = codedInputStream.readInt64();
                            this.bitField0_ |= 8;
                            continue block15;
                        }
                        case 40: {
                            this.witherShields_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block15;
                        }
                        case 48: {
                            this.lockGameTime_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x20;
                            continue block15;
                        }
                        case 56: {
                            this.midRespawnTime_ = codedInputStream.readInt64();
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
        public boolean hasTeamOneStatus() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public EventTeamStatusMessage getTeamOneStatus() {
            if (this.teamOneStatusBuilder_ == null) {
                return this.teamOneStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamOneStatus_;
            }
            return this.teamOneStatusBuilder_.getMessage();
        }

        public Builder setTeamOneStatus(EventTeamStatusMessage eventTeamStatusMessage) {
            if (this.teamOneStatusBuilder_ == null) {
                if (eventTeamStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.teamOneStatus_ = eventTeamStatusMessage;
            } else {
                this.teamOneStatusBuilder_.setMessage(eventTeamStatusMessage);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setTeamOneStatus(EventTeamStatusMessage.Builder builder) {
            if (this.teamOneStatusBuilder_ == null) {
                this.teamOneStatus_ = builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_build();
            } else {
                this.teamOneStatusBuilder_.setMessage(builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeTeamOneStatus(EventTeamStatusMessage eventTeamStatusMessage) {
            if (this.teamOneStatusBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.teamOneStatus_ != null && this.teamOneStatus_ != EventTeamStatusMessage.getDefaultInstance()) {
                    this.getTeamOneStatusBuilder().mergeFrom(eventTeamStatusMessage);
                } else {
                    this.teamOneStatus_ = eventTeamStatusMessage;
                }
            } else {
                this.teamOneStatusBuilder_.mergeFrom(eventTeamStatusMessage);
            }
            if (this.teamOneStatus_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTeamOneStatus() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.teamOneStatus_ = null;
            if (this.teamOneStatusBuilder_ != null) {
                this.teamOneStatusBuilder_.dispose();
                this.teamOneStatusBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public EventTeamStatusMessage.Builder getTeamOneStatusBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getTeamOneStatusFieldBuilder().getBuilder();
        }

        @Override
        public EventTeamStatusMessageOrBuilder getTeamOneStatusOrBuilder() {
            if (this.teamOneStatusBuilder_ != null) {
                return this.teamOneStatusBuilder_.getMessageOrBuilder();
            }
            return this.teamOneStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamOneStatus_;
        }

        private SingleFieldBuilderV3<EventTeamStatusMessage, EventTeamStatusMessage.Builder, EventTeamStatusMessageOrBuilder> getTeamOneStatusFieldBuilder() {
            if (this.teamOneStatusBuilder_ == null) {
                this.teamOneStatusBuilder_ = new SingleFieldBuilderV3(this.getTeamOneStatus(), this.getParentForChildren(), this.isClean());
                this.teamOneStatus_ = null;
            }
            return this.teamOneStatusBuilder_;
        }

        @Override
        public boolean hasTeamTwoStatus() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public EventTeamStatusMessage getTeamTwoStatus() {
            if (this.teamTwoStatusBuilder_ == null) {
                return this.teamTwoStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamTwoStatus_;
            }
            return this.teamTwoStatusBuilder_.getMessage();
        }

        public Builder setTeamTwoStatus(EventTeamStatusMessage eventTeamStatusMessage) {
            if (this.teamTwoStatusBuilder_ == null) {
                if (eventTeamStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.teamTwoStatus_ = eventTeamStatusMessage;
            } else {
                this.teamTwoStatusBuilder_.setMessage(eventTeamStatusMessage);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setTeamTwoStatus(EventTeamStatusMessage.Builder builder) {
            if (this.teamTwoStatusBuilder_ == null) {
                this.teamTwoStatus_ = builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_build();
            } else {
                this.teamTwoStatusBuilder_.setMessage(builder.com_lunarclient_apollo_evnt_v1_EventTeamStatusMessage_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeTeamTwoStatus(EventTeamStatusMessage eventTeamStatusMessage) {
            if (this.teamTwoStatusBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.teamTwoStatus_ != null && this.teamTwoStatus_ != EventTeamStatusMessage.getDefaultInstance()) {
                    this.getTeamTwoStatusBuilder().mergeFrom(eventTeamStatusMessage);
                } else {
                    this.teamTwoStatus_ = eventTeamStatusMessage;
                }
            } else {
                this.teamTwoStatusBuilder_.mergeFrom(eventTeamStatusMessage);
            }
            if (this.teamTwoStatus_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTeamTwoStatus() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.teamTwoStatus_ = null;
            if (this.teamTwoStatusBuilder_ != null) {
                this.teamTwoStatusBuilder_.dispose();
                this.teamTwoStatusBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public EventTeamStatusMessage.Builder getTeamTwoStatusBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getTeamTwoStatusFieldBuilder().getBuilder();
        }

        @Override
        public EventTeamStatusMessageOrBuilder getTeamTwoStatusOrBuilder() {
            if (this.teamTwoStatusBuilder_ != null) {
                return this.teamTwoStatusBuilder_.getMessageOrBuilder();
            }
            return this.teamTwoStatus_ == null ? EventTeamStatusMessage.getDefaultInstance() : this.teamTwoStatus_;
        }

        private SingleFieldBuilderV3<EventTeamStatusMessage, EventTeamStatusMessage.Builder, EventTeamStatusMessageOrBuilder> getTeamTwoStatusFieldBuilder() {
            if (this.teamTwoStatusBuilder_ == null) {
                this.teamTwoStatusBuilder_ = new SingleFieldBuilderV3(this.getTeamTwoStatus(), this.getParentForChildren(), this.isClean());
                this.teamTwoStatus_ = null;
            }
            return this.teamTwoStatusBuilder_;
        }

        @Override
        public float getTierThreeHealth() {
            return this.tierThreeHealth_;
        }

        public Builder setTierThreeHealth(float f) {
            this.tierThreeHealth_ = f;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearTierThreeHealth() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.tierThreeHealth_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public long getGameStartTime() {
            return this.gameStartTime_;
        }

        public Builder setGameStartTime(long l) {
            this.gameStartTime_ = l;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearGameStartTime() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.gameStartTime_ = 0L;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getWitherShields() {
            return this.witherShields_;
        }

        public Builder setWitherShields(boolean bl) {
            this.witherShields_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearWitherShields() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.witherShields_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getLockGameTime() {
            return this.lockGameTime_;
        }

        public Builder setLockGameTime(boolean bl) {
            this.lockGameTime_ = bl;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearLockGameTime() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.lockGameTime_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public long getMidRespawnTime() {
            return this.midRespawnTime_;
        }

        public Builder setMidRespawnTime(long l) {
            this.midRespawnTime_ = l;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearMidRespawnTime() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.midRespawnTime_ = 0L;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventGameOverviewMessage$Builder_clone();
        }
    }
}

