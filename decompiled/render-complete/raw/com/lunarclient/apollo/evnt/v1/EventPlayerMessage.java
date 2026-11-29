/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterType;
import com.lunarclient.apollo.evnt.v1.EventPlayerMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.EventProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EventPlayerMessage
extends GeneratedMessageV3
implements EventPlayerMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int PLAYER_NAME_ADVENTURE_FIELD_NUMBER = 2;
    private volatile Object playerNameAdventure_ = "";
    public static final int CHARACTER_TYPE_FIELD_NUMBER = 3;
    private int characterType_ = 0;
    public static final int TEAM_ONE_FIELD_NUMBER = 4;
    private boolean teamOne_ = false;
    private byte memoizedIsInitialized = (byte)-1;
    private static final EventPlayerMessage DEFAULT_INSTANCE = new EventPlayerMessage();
    private static final Parser<EventPlayerMessage> PARSER = new AbstractParser<EventPlayerMessage>(){

        @Override
        public EventPlayerMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EventPlayerMessage.newBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.buildPartial());
            }
            return builder.buildPartial();
        }
    };

    private EventPlayerMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EventPlayerMessage() {
        super();
        this.playerNameAdventure_ = "";
        this.characterType_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EventPlayerMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventPlayerMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventPlayerMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventPlayerMessage.class, Builder.class);
    }

    @Override
    public boolean hasPlayerUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getPlayerUuid() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    public UuidOrBuilder getPlayerUuidOrBuilder() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    public String getPlayerNameAdventure() {
        Object object = this.playerNameAdventure_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.playerNameAdventure_ = string;
        return string;
    }

    @Override
    public ByteString getPlayerNameAdventureBytes() {
        Object object = this.playerNameAdventure_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.playerNameAdventure_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getCharacterTypeValue() {
        return this.characterType_;
    }

    @Override
    public CharacterType getCharacterType() {
        CharacterType characterType = CharacterType.forNumber(this.characterType_);
        return characterType == null ? CharacterType.UNRECOGNIZED : characterType;
    }

    @Override
    public boolean getTeamOne() {
        return this.teamOne_;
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
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.playerNameAdventure_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.playerNameAdventure_);
        }
        if (this.characterType_ != CharacterType.CHARACTER_TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(3, this.characterType_);
        }
        if (this.teamOne_) {
            codedOutputStream.writeBool(4, this.teamOne_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getPlayerUuid());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.playerNameAdventure_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.playerNameAdventure_);
        }
        if (this.characterType_ != CharacterType.CHARACTER_TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(3, this.characterType_);
        }
        if (this.teamOne_) {
            n += CodedOutputStream.computeBoolSize(4, this.teamOne_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EventPlayerMessage)) {
            return super.equals(object);
        }
        EventPlayerMessage eventPlayerMessage = (EventPlayerMessage)object;
        if (this.hasPlayerUuid() != eventPlayerMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(eventPlayerMessage.getPlayerUuid())) {
            return false;
        }
        if (!this.getPlayerNameAdventure().equals(eventPlayerMessage.getPlayerNameAdventure())) {
            return false;
        }
        if (this.characterType_ != eventPlayerMessage.characterType_) {
            return false;
        }
        if (this.getTeamOne() != eventPlayerMessage.getTeamOne()) {
            return false;
        }
        return this.getUnknownFields().equals(eventPlayerMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EventPlayerMessage.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.getPlayerNameAdventure().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.characterType_;
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getTeamOne());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EventPlayerMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EventPlayerMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EventPlayerMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EventPlayerMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EventPlayerMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EventPlayerMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EventPlayerMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EventPlayerMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventPlayerMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EventPlayerMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EventPlayerMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EventPlayerMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return EventPlayerMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(EventPlayerMessage eventPlayerMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(eventPlayerMessage);
    }

    @Override
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EventPlayerMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EventPlayerMessage> parser() {
        return PARSER;
    }

    public Parser<EventPlayerMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public EventPlayerMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EventPlayerMessageOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private Object playerNameAdventure_ = "";
        private int characterType_ = 0;
        private boolean teamOne_;

        public static final Descriptors.Descriptor getDescriptor() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventPlayerMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventPlayerMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EventPlayerMessage.class, Builder.class);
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
                this.getPlayerUuidFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.playerNameAdventure_ = "";
            this.characterType_ = 0;
            this.teamOne_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return EventProto.internal_static_lunarclient_apollo_evnt_v1_EventPlayerMessage_descriptor;
        }

        @Override
        public EventPlayerMessage getDefaultInstanceForType() {
            return EventPlayerMessage.getDefaultInstance();
        }

        @Override
        public EventPlayerMessage build() {
            EventPlayerMessage eventPlayerMessage = this.buildPartial();
            if (!eventPlayerMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(eventPlayerMessage);
            }
            return eventPlayerMessage;
        }

        @Override
        public EventPlayerMessage buildPartial() {
            EventPlayerMessage eventPlayerMessage = new EventPlayerMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(eventPlayerMessage);
            }
            this.onBuilt();
            return eventPlayerMessage;
        }

        private void buildPartial0(EventPlayerMessage eventPlayerMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                eventPlayerMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                eventPlayerMessage.playerNameAdventure_ = this.playerNameAdventure_;
            }
            if ((n & 4) != 0) {
                eventPlayerMessage.characterType_ = this.characterType_;
            }
            if ((n & 8) != 0) {
                eventPlayerMessage.teamOne_ = this.teamOne_;
            }
            EventPlayerMessage eventPlayerMessage2 = eventPlayerMessage;
            eventPlayerMessage2.bitField0_ = eventPlayerMessage2.bitField0_ | n2;
        }

        @Override
        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder mergeFrom(Message message) {
            if (message instanceof EventPlayerMessage) {
                return this.mergeFrom((EventPlayerMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EventPlayerMessage eventPlayerMessage) {
            if (eventPlayerMessage == EventPlayerMessage.getDefaultInstance()) {
                return this;
            }
            if (eventPlayerMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(eventPlayerMessage.getPlayerUuid());
            }
            if (!eventPlayerMessage.getPlayerNameAdventure().isEmpty()) {
                this.playerNameAdventure_ = eventPlayerMessage.playerNameAdventure_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (eventPlayerMessage.characterType_ != 0) {
                this.setCharacterTypeValue(eventPlayerMessage.getCharacterTypeValue());
            }
            if (eventPlayerMessage.getTeamOne()) {
                this.setTeamOne(eventPlayerMessage.getTeamOne());
            }
            this.mergeUnknownFields(eventPlayerMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 18: {
                            this.playerNameAdventure_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 24: {
                            this.characterType_ = codedInputStream.readEnum();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 32: {
                            this.teamOne_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block12;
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
        public boolean hasPlayerUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getPlayerUuid() {
            if (this.playerUuidBuilder_ == null) {
                return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
            }
            return this.playerUuidBuilder_.getMessage();
        }

        public Builder setPlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.playerUuid_ = uuid;
            } else {
                this.playerUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPlayerUuid(Uuid.Builder builder) {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuid_ = builder.build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.playerUuid_ != null && this.playerUuid_ != Uuid.getDefaultInstance()) {
                    this.getPlayerUuidBuilder().mergeFrom(uuid);
                } else {
                    this.playerUuid_ = uuid;
                }
            } else {
                this.playerUuidBuilder_.mergeFrom(uuid);
            }
            if (this.playerUuid_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerUuid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getPlayerUuidBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPlayerUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getPlayerUuidOrBuilder() {
            if (this.playerUuidBuilder_ != null) {
                return this.playerUuidBuilder_.getMessageOrBuilder();
            }
            return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getPlayerUuidFieldBuilder() {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuidBuilder_ = new SingleFieldBuilderV3(this.getPlayerUuid(), this.getParentForChildren(), this.isClean());
                this.playerUuid_ = null;
            }
            return this.playerUuidBuilder_;
        }

        @Override
        public String getPlayerNameAdventure() {
            Object object = this.playerNameAdventure_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.playerNameAdventure_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getPlayerNameAdventureBytes() {
            Object object = this.playerNameAdventure_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.playerNameAdventure_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setPlayerNameAdventure(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.playerNameAdventure_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearPlayerNameAdventure() {
            this.playerNameAdventure_ = EventPlayerMessage.getDefaultInstance().getPlayerNameAdventure();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setPlayerNameAdventureBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            EventPlayerMessage.checkByteStringIsUtf8(byteString);
            this.playerNameAdventure_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public int getCharacterTypeValue() {
            return this.characterType_;
        }

        public Builder setCharacterTypeValue(int n) {
            this.characterType_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public CharacterType getCharacterType() {
            CharacterType characterType = CharacterType.forNumber(this.characterType_);
            return characterType == null ? CharacterType.UNRECOGNIZED : characterType;
        }

        public Builder setCharacterType(CharacterType characterType) {
            if (characterType == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 4;
            this.characterType_ = characterType.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearCharacterType() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.characterType_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getTeamOne() {
            return this.teamOne_;
        }

        public Builder setTeamOne(boolean bl) {
            this.teamOne_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearTeamOne() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.teamOne_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

