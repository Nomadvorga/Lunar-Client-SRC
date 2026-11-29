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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.EventPlayerStatusMessage;
import com.lunarclient.apollo.evnt.v1.EventPlayerStatusMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventProto;
import com.lunarclient.apollo.evnt.v1.EventStatusOverviewMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EventStatusOverviewMessage
extends GeneratedMessageV3
implements EventStatusOverviewMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int TEAM_ONE_STATUS_FIELD_NUMBER = 1;
    private List<EventPlayerStatusMessage> teamOneStatus_;
    public static final int TEAM_TWO_STATUS_FIELD_NUMBER = 2;
    private List<EventPlayerStatusMessage> teamTwoStatus_;
    private byte memoizedIsInitialized = -1;
    private static final EventStatusOverviewMessage DEFAULT_INSTANCE = new EventStatusOverviewMessage();
    private static final Parser<EventStatusOverviewMessage> PARSER = new AbstractParser<EventStatusOverviewMessage>(){

        @Override
        public EventStatusOverviewMessage com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EventStatusOverviewMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EventStatusOverviewMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EventStatusOverviewMessage() {
        super();
        this.teamOneStatus_ = Collections.emptyList();
        this.teamTwoStatus_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EventStatusOverviewMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventStatusOverviewMessage.class, Builder.class);
    }

    @Override
    public List<EventPlayerStatusMessage> getTeamOneStatusList() {
        return this.teamOneStatus_;
    }

    @Override
    public List<? extends EventPlayerStatusMessageOrBuilder> getTeamOneStatusOrBuilderList() {
        return this.teamOneStatus_;
    }

    @Override
    public int getTeamOneStatusCount() {
        return this.teamOneStatus_.size();
    }

    @Override
    public EventPlayerStatusMessage getTeamOneStatus(int n) {
        return this.teamOneStatus_.get(n);
    }

    @Override
    public EventPlayerStatusMessageOrBuilder getTeamOneStatusOrBuilder(int n) {
        return this.teamOneStatus_.get(n);
    }

    @Override
    public List<EventPlayerStatusMessage> getTeamTwoStatusList() {
        return this.teamTwoStatus_;
    }

    @Override
    public List<? extends EventPlayerStatusMessageOrBuilder> getTeamTwoStatusOrBuilderList() {
        return this.teamTwoStatus_;
    }

    @Override
    public int getTeamTwoStatusCount() {
        return this.teamTwoStatus_.size();
    }

    @Override
    public EventPlayerStatusMessage getTeamTwoStatus(int n) {
        return this.teamTwoStatus_.get(n);
    }

    @Override
    public EventPlayerStatusMessageOrBuilder getTeamTwoStatusOrBuilder(int n) {
        return this.teamTwoStatus_.get(n);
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
        int n;
        for (n = 0; n < this.teamOneStatus_.size(); ++n) {
            codedOutputStream.writeMessage(1, this.teamOneStatus_.get(n));
        }
        for (n = 0; n < this.teamTwoStatus_.size(); ++n) {
            codedOutputStream.writeMessage(2, this.teamTwoStatus_.get(n));
        }
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n;
        int n2 = this.memoizedSize;
        if (n2 != -1) {
            return n2;
        }
        n2 = 0;
        for (n = 0; n < this.teamOneStatus_.size(); ++n) {
            n2 += CodedOutputStream.computeMessageSize(1, this.teamOneStatus_.get(n));
        }
        for (n = 0; n < this.teamTwoStatus_.size(); ++n) {
            n2 += CodedOutputStream.computeMessageSize(2, this.teamTwoStatus_.get(n));
        }
        this.memoizedSize = n2 += this.getUnknownFields().getSerializedSize();
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EventStatusOverviewMessage)) {
            return super.equals(object);
        }
        EventStatusOverviewMessage eventStatusOverviewMessage = (EventStatusOverviewMessage)object;
        if (!this.getTeamOneStatusList().equals(eventStatusOverviewMessage.getTeamOneStatusList())) {
            return false;
        }
        if (!this.getTeamTwoStatusList().equals(eventStatusOverviewMessage.getTeamTwoStatusList())) {
            return false;
        }
        return this.getUnknownFields().equals(eventStatusOverviewMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EventStatusOverviewMessage.getDescriptor().hashCode();
        if (this.getTeamOneStatusCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getTeamOneStatusList().hashCode();
        }
        if (this.getTeamTwoStatusCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getTeamTwoStatusList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EventStatusOverviewMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EventStatusOverviewMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EventStatusOverviewMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EventStatusOverviewMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EventStatusOverviewMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EventStatusOverviewMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EventStatusOverviewMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EventStatusOverviewMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventStatusOverviewMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EventStatusOverviewMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventStatusOverviewMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EventStatusOverviewMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_newBuilderForType() {
        return EventStatusOverviewMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(EventStatusOverviewMessage eventStatusOverviewMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_toBuilder().mergeFrom(eventStatusOverviewMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EventStatusOverviewMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EventStatusOverviewMessage> parser() {
        return PARSER;
    }

    public Parser<EventStatusOverviewMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public EventStatusOverviewMessage com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EventStatusOverviewMessageOrBuilder {
        private int bitField0_;
        private List<EventPlayerStatusMessage> teamOneStatus_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EventPlayerStatusMessage, EventPlayerStatusMessage.Builder, EventPlayerStatusMessageOrBuilder> teamOneStatusBuilder_;
        private List<EventPlayerStatusMessage> teamTwoStatus_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EventPlayerStatusMessage, EventPlayerStatusMessage.Builder, EventPlayerStatusMessageOrBuilder> teamTwoStatusBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventStatusOverviewMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.teamOneStatusBuilder_ == null) {
                this.teamOneStatus_ = Collections.emptyList();
            } else {
                this.teamOneStatus_ = null;
                this.teamOneStatusBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            if (this.teamTwoStatusBuilder_ == null) {
                this.teamTwoStatus_ = Collections.emptyList();
            } else {
                this.teamTwoStatus_ = null;
                this.teamTwoStatusBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFD;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_descriptor;
        }

        @Override
        public EventStatusOverviewMessage com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_getDefaultInstanceForType() {
            return EventStatusOverviewMessage.getDefaultInstance();
        }

        @Override
        public EventStatusOverviewMessage com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_build() {
            EventStatusOverviewMessage eventStatusOverviewMessage = this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial();
            if (!eventStatusOverviewMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(eventStatusOverviewMessage);
            }
            return eventStatusOverviewMessage;
        }

        @Override
        public EventStatusOverviewMessage com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial() {
            EventStatusOverviewMessage eventStatusOverviewMessage = new EventStatusOverviewMessage(this);
            this.buildPartialRepeatedFields(eventStatusOverviewMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(eventStatusOverviewMessage);
            }
            this.onBuilt();
            return eventStatusOverviewMessage;
        }

        private void buildPartialRepeatedFields(EventStatusOverviewMessage eventStatusOverviewMessage) {
            if (this.teamOneStatusBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.teamOneStatus_ = Collections.unmodifiableList(this.teamOneStatus_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                eventStatusOverviewMessage.teamOneStatus_ = this.teamOneStatus_;
            } else {
                eventStatusOverviewMessage.teamOneStatus_ = this.teamOneStatusBuilder_.build();
            }
            if (this.teamTwoStatusBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.teamTwoStatus_ = Collections.unmodifiableList(this.teamTwoStatus_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                eventStatusOverviewMessage.teamTwoStatus_ = this.teamTwoStatus_;
            } else {
                eventStatusOverviewMessage.teamTwoStatus_ = this.teamTwoStatusBuilder_.build();
            }
        }

        private void buildPartial0(EventStatusOverviewMessage eventStatusOverviewMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(Message message) {
            if (message instanceof EventStatusOverviewMessage) {
                return this.mergeFrom((EventStatusOverviewMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EventStatusOverviewMessage eventStatusOverviewMessage) {
            if (eventStatusOverviewMessage == EventStatusOverviewMessage.getDefaultInstance()) {
                return this;
            }
            if (this.teamOneStatusBuilder_ == null) {
                if (!eventStatusOverviewMessage.teamOneStatus_.isEmpty()) {
                    if (this.teamOneStatus_.isEmpty()) {
                        this.teamOneStatus_ = eventStatusOverviewMessage.teamOneStatus_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureTeamOneStatusIsMutable();
                        this.teamOneStatus_.addAll(eventStatusOverviewMessage.teamOneStatus_);
                    }
                    this.onChanged();
                }
            } else if (!eventStatusOverviewMessage.teamOneStatus_.isEmpty()) {
                if (this.teamOneStatusBuilder_.isEmpty()) {
                    this.teamOneStatusBuilder_.dispose();
                    this.teamOneStatusBuilder_ = null;
                    this.teamOneStatus_ = eventStatusOverviewMessage.teamOneStatus_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.teamOneStatusBuilder_ = alwaysUseFieldBuilders ? this.getTeamOneStatusFieldBuilder() : null;
                } else {
                    this.teamOneStatusBuilder_.addAllMessages(eventStatusOverviewMessage.teamOneStatus_);
                }
            }
            if (this.teamTwoStatusBuilder_ == null) {
                if (!eventStatusOverviewMessage.teamTwoStatus_.isEmpty()) {
                    if (this.teamTwoStatus_.isEmpty()) {
                        this.teamTwoStatus_ = eventStatusOverviewMessage.teamTwoStatus_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensureTeamTwoStatusIsMutable();
                        this.teamTwoStatus_.addAll(eventStatusOverviewMessage.teamTwoStatus_);
                    }
                    this.onChanged();
                }
            } else if (!eventStatusOverviewMessage.teamTwoStatus_.isEmpty()) {
                if (this.teamTwoStatusBuilder_.isEmpty()) {
                    this.teamTwoStatusBuilder_.dispose();
                    this.teamTwoStatusBuilder_ = null;
                    this.teamTwoStatus_ = eventStatusOverviewMessage.teamTwoStatus_;
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.teamTwoStatusBuilder_ = alwaysUseFieldBuilders ? this.getTeamTwoStatusFieldBuilder() : null;
                } else {
                    this.teamTwoStatusBuilder_.addAllMessages(eventStatusOverviewMessage.teamTwoStatus_);
                }
            }
            this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeUnknownFields(eventStatusOverviewMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            EventPlayerStatusMessage eventPlayerStatusMessage = codedInputStream.readMessage(EventPlayerStatusMessage.parser(), extensionRegistryLite);
                            if (this.teamOneStatusBuilder_ == null) {
                                this.ensureTeamOneStatusIsMutable();
                                this.teamOneStatus_.add(eventPlayerStatusMessage);
                                continue block10;
                            }
                            this.teamOneStatusBuilder_.addMessage(eventPlayerStatusMessage);
                            continue block10;
                        }
                        case 18: {
                            EventPlayerStatusMessage eventPlayerStatusMessage = codedInputStream.readMessage(EventPlayerStatusMessage.parser(), extensionRegistryLite);
                            if (this.teamTwoStatusBuilder_ == null) {
                                this.ensureTeamTwoStatusIsMutable();
                                this.teamTwoStatus_.add(eventPlayerStatusMessage);
                                continue block10;
                            }
                            this.teamTwoStatusBuilder_.addMessage(eventPlayerStatusMessage);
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

        private void ensureTeamOneStatusIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.teamOneStatus_ = new ArrayList<EventPlayerStatusMessage>(this.teamOneStatus_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<EventPlayerStatusMessage> getTeamOneStatusList() {
            if (this.teamOneStatusBuilder_ == null) {
                return Collections.unmodifiableList(this.teamOneStatus_);
            }
            return this.teamOneStatusBuilder_.getMessageList();
        }

        @Override
        public int getTeamOneStatusCount() {
            if (this.teamOneStatusBuilder_ == null) {
                return this.teamOneStatus_.size();
            }
            return this.teamOneStatusBuilder_.getCount();
        }

        @Override
        public EventPlayerStatusMessage getTeamOneStatus(int n) {
            if (this.teamOneStatusBuilder_ == null) {
                return this.teamOneStatus_.get(n);
            }
            return this.teamOneStatusBuilder_.getMessage(n);
        }

        public Builder setTeamOneStatus(int n, EventPlayerStatusMessage eventPlayerStatusMessage) {
            if (this.teamOneStatusBuilder_ == null) {
                if (eventPlayerStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTeamOneStatusIsMutable();
                this.teamOneStatus_.set(n, eventPlayerStatusMessage);
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.setMessage(n, eventPlayerStatusMessage);
            }
            return this;
        }

        public Builder setTeamOneStatus(int n, EventPlayerStatusMessage.Builder builder) {
            if (this.teamOneStatusBuilder_ == null) {
                this.ensureTeamOneStatusIsMutable();
                this.teamOneStatus_.set(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.setMessage(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
            }
            return this;
        }

        public Builder addTeamOneStatus(EventPlayerStatusMessage eventPlayerStatusMessage) {
            if (this.teamOneStatusBuilder_ == null) {
                if (eventPlayerStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTeamOneStatusIsMutable();
                this.teamOneStatus_.add(eventPlayerStatusMessage);
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.addMessage(eventPlayerStatusMessage);
            }
            return this;
        }

        public Builder addTeamOneStatus(int n, EventPlayerStatusMessage eventPlayerStatusMessage) {
            if (this.teamOneStatusBuilder_ == null) {
                if (eventPlayerStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTeamOneStatusIsMutable();
                this.teamOneStatus_.add(n, eventPlayerStatusMessage);
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.addMessage(n, eventPlayerStatusMessage);
            }
            return this;
        }

        public Builder addTeamOneStatus(EventPlayerStatusMessage.Builder builder) {
            if (this.teamOneStatusBuilder_ == null) {
                this.ensureTeamOneStatusIsMutable();
                this.teamOneStatus_.add(builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.addMessage(builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
            }
            return this;
        }

        public Builder addTeamOneStatus(int n, EventPlayerStatusMessage.Builder builder) {
            if (this.teamOneStatusBuilder_ == null) {
                this.ensureTeamOneStatusIsMutable();
                this.teamOneStatus_.add(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.addMessage(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
            }
            return this;
        }

        public Builder addAllTeamOneStatus(Iterable<? extends EventPlayerStatusMessage> iterable) {
            if (this.teamOneStatusBuilder_ == null) {
                this.ensureTeamOneStatusIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.teamOneStatus_);
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearTeamOneStatus() {
            if (this.teamOneStatusBuilder_ == null) {
                this.teamOneStatus_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.clear();
            }
            return this;
        }

        public Builder removeTeamOneStatus(int n) {
            if (this.teamOneStatusBuilder_ == null) {
                this.ensureTeamOneStatusIsMutable();
                this.teamOneStatus_.remove(n);
                this.onChanged();
            } else {
                this.teamOneStatusBuilder_.remove(n);
            }
            return this;
        }

        public EventPlayerStatusMessage.Builder getTeamOneStatusBuilder(int n) {
            return this.getTeamOneStatusFieldBuilder().getBuilder(n);
        }

        @Override
        public EventPlayerStatusMessageOrBuilder getTeamOneStatusOrBuilder(int n) {
            if (this.teamOneStatusBuilder_ == null) {
                return this.teamOneStatus_.get(n);
            }
            return this.teamOneStatusBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EventPlayerStatusMessageOrBuilder> getTeamOneStatusOrBuilderList() {
            if (this.teamOneStatusBuilder_ != null) {
                return this.teamOneStatusBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.teamOneStatus_);
        }

        public EventPlayerStatusMessage.Builder addTeamOneStatusBuilder() {
            return this.getTeamOneStatusFieldBuilder().addBuilder(EventPlayerStatusMessage.getDefaultInstance());
        }

        public EventPlayerStatusMessage.Builder addTeamOneStatusBuilder(int n) {
            return this.getTeamOneStatusFieldBuilder().addBuilder(n, EventPlayerStatusMessage.getDefaultInstance());
        }

        public List<EventPlayerStatusMessage.Builder> getTeamOneStatusBuilderList() {
            return this.getTeamOneStatusFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EventPlayerStatusMessage, EventPlayerStatusMessage.Builder, EventPlayerStatusMessageOrBuilder> getTeamOneStatusFieldBuilder() {
            if (this.teamOneStatusBuilder_ == null) {
                this.teamOneStatusBuilder_ = new RepeatedFieldBuilderV3(this.teamOneStatus_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.teamOneStatus_ = null;
            }
            return this.teamOneStatusBuilder_;
        }

        private void ensureTeamTwoStatusIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.teamTwoStatus_ = new ArrayList<EventPlayerStatusMessage>(this.teamTwoStatus_);
                this.bitField0_ |= 2;
            }
        }

        @Override
        public List<EventPlayerStatusMessage> getTeamTwoStatusList() {
            if (this.teamTwoStatusBuilder_ == null) {
                return Collections.unmodifiableList(this.teamTwoStatus_);
            }
            return this.teamTwoStatusBuilder_.getMessageList();
        }

        @Override
        public int getTeamTwoStatusCount() {
            if (this.teamTwoStatusBuilder_ == null) {
                return this.teamTwoStatus_.size();
            }
            return this.teamTwoStatusBuilder_.getCount();
        }

        @Override
        public EventPlayerStatusMessage getTeamTwoStatus(int n) {
            if (this.teamTwoStatusBuilder_ == null) {
                return this.teamTwoStatus_.get(n);
            }
            return this.teamTwoStatusBuilder_.getMessage(n);
        }

        public Builder setTeamTwoStatus(int n, EventPlayerStatusMessage eventPlayerStatusMessage) {
            if (this.teamTwoStatusBuilder_ == null) {
                if (eventPlayerStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTeamTwoStatusIsMutable();
                this.teamTwoStatus_.set(n, eventPlayerStatusMessage);
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.setMessage(n, eventPlayerStatusMessage);
            }
            return this;
        }

        public Builder setTeamTwoStatus(int n, EventPlayerStatusMessage.Builder builder) {
            if (this.teamTwoStatusBuilder_ == null) {
                this.ensureTeamTwoStatusIsMutable();
                this.teamTwoStatus_.set(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.setMessage(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
            }
            return this;
        }

        public Builder addTeamTwoStatus(EventPlayerStatusMessage eventPlayerStatusMessage) {
            if (this.teamTwoStatusBuilder_ == null) {
                if (eventPlayerStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTeamTwoStatusIsMutable();
                this.teamTwoStatus_.add(eventPlayerStatusMessage);
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.addMessage(eventPlayerStatusMessage);
            }
            return this;
        }

        public Builder addTeamTwoStatus(int n, EventPlayerStatusMessage eventPlayerStatusMessage) {
            if (this.teamTwoStatusBuilder_ == null) {
                if (eventPlayerStatusMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTeamTwoStatusIsMutable();
                this.teamTwoStatus_.add(n, eventPlayerStatusMessage);
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.addMessage(n, eventPlayerStatusMessage);
            }
            return this;
        }

        public Builder addTeamTwoStatus(EventPlayerStatusMessage.Builder builder) {
            if (this.teamTwoStatusBuilder_ == null) {
                this.ensureTeamTwoStatusIsMutable();
                this.teamTwoStatus_.add(builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.addMessage(builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
            }
            return this;
        }

        public Builder addTeamTwoStatus(int n, EventPlayerStatusMessage.Builder builder) {
            if (this.teamTwoStatusBuilder_ == null) {
                this.ensureTeamTwoStatusIsMutable();
                this.teamTwoStatus_.add(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.addMessage(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerStatusMessage_build());
            }
            return this;
        }

        public Builder addAllTeamTwoStatus(Iterable<? extends EventPlayerStatusMessage> iterable) {
            if (this.teamTwoStatusBuilder_ == null) {
                this.ensureTeamTwoStatusIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.teamTwoStatus_);
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearTeamTwoStatus() {
            if (this.teamTwoStatusBuilder_ == null) {
                this.teamTwoStatus_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFD;
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.clear();
            }
            return this;
        }

        public Builder removeTeamTwoStatus(int n) {
            if (this.teamTwoStatusBuilder_ == null) {
                this.ensureTeamTwoStatusIsMutable();
                this.teamTwoStatus_.remove(n);
                this.onChanged();
            } else {
                this.teamTwoStatusBuilder_.remove(n);
            }
            return this;
        }

        public EventPlayerStatusMessage.Builder getTeamTwoStatusBuilder(int n) {
            return this.getTeamTwoStatusFieldBuilder().getBuilder(n);
        }

        @Override
        public EventPlayerStatusMessageOrBuilder getTeamTwoStatusOrBuilder(int n) {
            if (this.teamTwoStatusBuilder_ == null) {
                return this.teamTwoStatus_.get(n);
            }
            return this.teamTwoStatusBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EventPlayerStatusMessageOrBuilder> getTeamTwoStatusOrBuilderList() {
            if (this.teamTwoStatusBuilder_ != null) {
                return this.teamTwoStatusBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.teamTwoStatus_);
        }

        public EventPlayerStatusMessage.Builder addTeamTwoStatusBuilder() {
            return this.getTeamTwoStatusFieldBuilder().addBuilder(EventPlayerStatusMessage.getDefaultInstance());
        }

        public EventPlayerStatusMessage.Builder addTeamTwoStatusBuilder(int n) {
            return this.getTeamTwoStatusFieldBuilder().addBuilder(n, EventPlayerStatusMessage.getDefaultInstance());
        }

        public List<EventPlayerStatusMessage.Builder> getTeamTwoStatusBuilderList() {
            return this.getTeamTwoStatusFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EventPlayerStatusMessage, EventPlayerStatusMessage.Builder, EventPlayerStatusMessageOrBuilder> getTeamTwoStatusFieldBuilder() {
            if (this.teamTwoStatusBuilder_ == null) {
                this.teamTwoStatusBuilder_ = new RepeatedFieldBuilderV3(this.teamTwoStatus_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                this.teamTwoStatus_ = null;
            }
            return this.teamTwoStatusBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventStatusOverviewMessage$Builder_clone();
        }
    }
}

