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
import com.lunarclient.apollo.evnt.v1.EventOverviewMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventPlayerMessage;
import com.lunarclient.apollo.evnt.v1.EventPlayerMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EventOverviewMessage
extends GeneratedMessageV3
implements EventOverviewMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int PLAYERS_FIELD_NUMBER = 1;
    private List<EventPlayerMessage> players_;
    private byte memoizedIsInitialized = -1;
    private static final EventOverviewMessage DEFAULT_INSTANCE = new EventOverviewMessage();
    private static final Parser<EventOverviewMessage> PARSER = new AbstractParser<EventOverviewMessage>(){

        @Override
        public EventOverviewMessage com_lunarclient_apollo_evnt_v1_EventOverviewMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EventOverviewMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EventOverviewMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EventOverviewMessage() {
        super();
        this.players_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EventOverviewMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventOverviewMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventOverviewMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventOverviewMessage.class, Builder.class);
    }

    @Override
    public List<EventPlayerMessage> getPlayersList() {
        return this.players_;
    }

    @Override
    public List<? extends EventPlayerMessageOrBuilder> getPlayersOrBuilderList() {
        return this.players_;
    }

    @Override
    public int getPlayersCount() {
        return this.players_.size();
    }

    @Override
    public EventPlayerMessage getPlayers(int n) {
        return this.players_.get(n);
    }

    @Override
    public EventPlayerMessageOrBuilder getPlayersOrBuilder(int n) {
        return this.players_.get(n);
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
        for (int i = 0; i < this.players_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.players_.get(i));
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
        for (int i = 0; i < this.players_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.players_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EventOverviewMessage)) {
            return super.equals(object);
        }
        EventOverviewMessage eventOverviewMessage = (EventOverviewMessage)object;
        if (!this.getPlayersList().equals(eventOverviewMessage.getPlayersList())) {
            return false;
        }
        return this.getUnknownFields().equals(eventOverviewMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EventOverviewMessage.getDescriptor().hashCode();
        if (this.getPlayersCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayersList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EventOverviewMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EventOverviewMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EventOverviewMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EventOverviewMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EventOverviewMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EventOverviewMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EventOverviewMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EventOverviewMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventOverviewMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EventOverviewMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventOverviewMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EventOverviewMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_newBuilderForType() {
        return EventOverviewMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(EventOverviewMessage eventOverviewMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_toBuilder().mergeFrom(eventOverviewMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EventOverviewMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EventOverviewMessage> parser() {
        return PARSER;
    }

    public Parser<EventOverviewMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public EventOverviewMessage com_lunarclient_apollo_evnt_v1_EventOverviewMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EventOverviewMessageOrBuilder {
        private int bitField0_;
        private List<EventPlayerMessage> players_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EventPlayerMessage, EventPlayerMessage.Builder, EventPlayerMessageOrBuilder> playersBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventOverviewMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventOverviewMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventOverviewMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.playersBuilder_ == null) {
                this.players_ = Collections.emptyList();
            } else {
                this.players_ = null;
                this.playersBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventOverviewMessage_descriptor;
        }

        @Override
        public EventOverviewMessage com_lunarclient_apollo_evnt_v1_EventOverviewMessage_getDefaultInstanceForType() {
            return EventOverviewMessage.getDefaultInstance();
        }

        @Override
        public EventOverviewMessage com_lunarclient_apollo_evnt_v1_EventOverviewMessage_build() {
            EventOverviewMessage eventOverviewMessage = this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial();
            if (!eventOverviewMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(eventOverviewMessage);
            }
            return eventOverviewMessage;
        }

        @Override
        public EventOverviewMessage com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial() {
            EventOverviewMessage eventOverviewMessage = new EventOverviewMessage(this);
            this.buildPartialRepeatedFields(eventOverviewMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(eventOverviewMessage);
            }
            this.onBuilt();
            return eventOverviewMessage;
        }

        private void buildPartialRepeatedFields(EventOverviewMessage eventOverviewMessage) {
            if (this.playersBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.players_ = Collections.unmodifiableList(this.players_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                eventOverviewMessage.players_ = this.players_;
            } else {
                eventOverviewMessage.players_ = this.playersBuilder_.build();
            }
        }

        private void buildPartial0(EventOverviewMessage eventOverviewMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(Message message) {
            if (message instanceof EventOverviewMessage) {
                return this.mergeFrom((EventOverviewMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EventOverviewMessage eventOverviewMessage) {
            if (eventOverviewMessage == EventOverviewMessage.getDefaultInstance()) {
                return this;
            }
            if (this.playersBuilder_ == null) {
                if (!eventOverviewMessage.players_.isEmpty()) {
                    if (this.players_.isEmpty()) {
                        this.players_ = eventOverviewMessage.players_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensurePlayersIsMutable();
                        this.players_.addAll(eventOverviewMessage.players_);
                    }
                    this.onChanged();
                }
            } else if (!eventOverviewMessage.players_.isEmpty()) {
                if (this.playersBuilder_.isEmpty()) {
                    this.playersBuilder_.dispose();
                    this.playersBuilder_ = null;
                    this.players_ = eventOverviewMessage.players_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.playersBuilder_ = alwaysUseFieldBuilders ? this.getPlayersFieldBuilder() : null;
                } else {
                    this.playersBuilder_.addAllMessages(eventOverviewMessage.players_);
                }
            }
            this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeUnknownFields(eventOverviewMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            EventPlayerMessage eventPlayerMessage = codedInputStream.readMessage(EventPlayerMessage.parser(), extensionRegistryLite);
                            if (this.playersBuilder_ == null) {
                                this.ensurePlayersIsMutable();
                                this.players_.add(eventPlayerMessage);
                                continue block9;
                            }
                            this.playersBuilder_.addMessage(eventPlayerMessage);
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

        private void ensurePlayersIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.players_ = new ArrayList<EventPlayerMessage>(this.players_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<EventPlayerMessage> getPlayersList() {
            if (this.playersBuilder_ == null) {
                return Collections.unmodifiableList(this.players_);
            }
            return this.playersBuilder_.getMessageList();
        }

        @Override
        public int getPlayersCount() {
            if (this.playersBuilder_ == null) {
                return this.players_.size();
            }
            return this.playersBuilder_.getCount();
        }

        @Override
        public EventPlayerMessage getPlayers(int n) {
            if (this.playersBuilder_ == null) {
                return this.players_.get(n);
            }
            return this.playersBuilder_.getMessage(n);
        }

        public Builder setPlayers(int n, EventPlayerMessage eventPlayerMessage) {
            if (this.playersBuilder_ == null) {
                if (eventPlayerMessage == null) {
                    throw new NullPointerException();
                }
                this.ensurePlayersIsMutable();
                this.players_.set(n, eventPlayerMessage);
                this.onChanged();
            } else {
                this.playersBuilder_.setMessage(n, eventPlayerMessage);
            }
            return this;
        }

        public Builder setPlayers(int n, EventPlayerMessage.Builder builder) {
            if (this.playersBuilder_ == null) {
                this.ensurePlayersIsMutable();
                this.players_.set(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerMessage_build());
                this.onChanged();
            } else {
                this.playersBuilder_.setMessage(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerMessage_build());
            }
            return this;
        }

        public Builder addPlayers(EventPlayerMessage eventPlayerMessage) {
            if (this.playersBuilder_ == null) {
                if (eventPlayerMessage == null) {
                    throw new NullPointerException();
                }
                this.ensurePlayersIsMutable();
                this.players_.add(eventPlayerMessage);
                this.onChanged();
            } else {
                this.playersBuilder_.addMessage(eventPlayerMessage);
            }
            return this;
        }

        public Builder addPlayers(int n, EventPlayerMessage eventPlayerMessage) {
            if (this.playersBuilder_ == null) {
                if (eventPlayerMessage == null) {
                    throw new NullPointerException();
                }
                this.ensurePlayersIsMutable();
                this.players_.add(n, eventPlayerMessage);
                this.onChanged();
            } else {
                this.playersBuilder_.addMessage(n, eventPlayerMessage);
            }
            return this;
        }

        public Builder addPlayers(EventPlayerMessage.Builder builder) {
            if (this.playersBuilder_ == null) {
                this.ensurePlayersIsMutable();
                this.players_.add(builder.com_lunarclient_apollo_evnt_v1_EventPlayerMessage_build());
                this.onChanged();
            } else {
                this.playersBuilder_.addMessage(builder.com_lunarclient_apollo_evnt_v1_EventPlayerMessage_build());
            }
            return this;
        }

        public Builder addPlayers(int n, EventPlayerMessage.Builder builder) {
            if (this.playersBuilder_ == null) {
                this.ensurePlayersIsMutable();
                this.players_.add(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerMessage_build());
                this.onChanged();
            } else {
                this.playersBuilder_.addMessage(n, builder.com_lunarclient_apollo_evnt_v1_EventPlayerMessage_build());
            }
            return this;
        }

        public Builder addAllPlayers(Iterable<? extends EventPlayerMessage> iterable) {
            if (this.playersBuilder_ == null) {
                this.ensurePlayersIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.players_);
                this.onChanged();
            } else {
                this.playersBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearPlayers() {
            if (this.playersBuilder_ == null) {
                this.players_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.playersBuilder_.clear();
            }
            return this;
        }

        public Builder removePlayers(int n) {
            if (this.playersBuilder_ == null) {
                this.ensurePlayersIsMutable();
                this.players_.remove(n);
                this.onChanged();
            } else {
                this.playersBuilder_.remove(n);
            }
            return this;
        }

        public EventPlayerMessage.Builder getPlayersBuilder(int n) {
            return this.getPlayersFieldBuilder().getBuilder(n);
        }

        @Override
        public EventPlayerMessageOrBuilder getPlayersOrBuilder(int n) {
            if (this.playersBuilder_ == null) {
                return this.players_.get(n);
            }
            return this.playersBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EventPlayerMessageOrBuilder> getPlayersOrBuilderList() {
            if (this.playersBuilder_ != null) {
                return this.playersBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.players_);
        }

        public EventPlayerMessage.Builder addPlayersBuilder() {
            return this.getPlayersFieldBuilder().addBuilder(EventPlayerMessage.getDefaultInstance());
        }

        public EventPlayerMessage.Builder addPlayersBuilder(int n) {
            return this.getPlayersFieldBuilder().addBuilder(n, EventPlayerMessage.getDefaultInstance());
        }

        public List<EventPlayerMessage.Builder> getPlayersBuilderList() {
            return this.getPlayersFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EventPlayerMessage, EventPlayerMessage.Builder, EventPlayerMessageOrBuilder> getPlayersFieldBuilder() {
            if (this.playersBuilder_ == null) {
                this.playersBuilder_ = new RepeatedFieldBuilderV3(this.players_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.players_ = null;
            }
            return this.playersBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_EventOverviewMessage$Builder_clone();
        }
    }
}

