/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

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
import com.lunarclient.websocket.emote.v1.CommonProto;
import com.lunarclient.websocket.emote.v1.EquippedEmoteOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EquippedEmote
extends GeneratedMessageV3
implements EquippedEmoteOrBuilder {
    private final static long serialVersionUID = 0L;
    public final static int EMOTE_ID_FIELD_NUMBER = 1;
    private int emoteId_ = 0;
    public final static int SLOT_NUMBER_FIELD_NUMBER = 2;
    private int slotNumber_ = 0;
    public final static int ATTACHED_JAM_ID_FIELD_NUMBER = 3;
    private int attachedJamId_ = 0;
    private byte memoizedIsInitialized = -1;
    private final static EquippedEmote DEFAULT_INSTANCE = new EquippedEmote();
    private final static Parser<EquippedEmote> PARSER = new AbstractParser<EquippedEmote>(){

        @Override
        public EquippedEmote com_lunarclient_websocket_emote_v1_EquippedEmote_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EquippedEmote.newBuilder();
            try {
                builder.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial());
            }
            return builder.com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EquippedEmote(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EquippedEmote() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EquippedEmote();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_emote_v1_EquippedEmote_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_emote_v1_EquippedEmote_fieldAccessorTable.ensureFieldAccessorsInitialized(EquippedEmote.class, Builder.class);
    }

    @Override
    public int getEmoteId() {
        return this.emoteId_;
    }

    @Override
    public int getSlotNumber() {
        return this.slotNumber_;
    }

    @Override
    public int getAttachedJamId() {
        return this.attachedJamId_;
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
        if (this.emoteId_ != 0) {
            codedOutputStream.writeInt32(1, this.emoteId_);
        }
        if (this.slotNumber_ != 0) {
            codedOutputStream.writeInt32(2, this.slotNumber_);
        }
        if (this.attachedJamId_ != 0) {
            codedOutputStream.writeInt32(3, this.attachedJamId_);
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
        if (this.emoteId_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.emoteId_);
        }
        if (this.slotNumber_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.slotNumber_);
        }
        if (this.attachedJamId_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.attachedJamId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EquippedEmote)) {
            return super.equals(object);
        }
        EquippedEmote equippedEmote = (EquippedEmote)object;
        if (this.getEmoteId() != equippedEmote.getEmoteId()) {
            return false;
        }
        if (this.getSlotNumber() != equippedEmote.getSlotNumber()) {
            return false;
        }
        if (this.getAttachedJamId() != equippedEmote.getAttachedJamId()) {
            return false;
        }
        return this.getUnknownFields().equals(equippedEmote.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EquippedEmote.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getEmoteId();
        n = 37 * n + 2;
        n = 53 * n + this.getSlotNumber();
        n = 37 * n + 3;
        n = 53 * n + this.getAttachedJamId();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EquippedEmote parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EquippedEmote parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EquippedEmote parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EquippedEmote parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EquippedEmote parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EquippedEmote parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EquippedEmote parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EquippedEmote parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquippedEmote parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EquippedEmote parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquippedEmote parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EquippedEmote parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_newBuilderForType() {
        return EquippedEmote.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_toBuilder();
    }

    public static Builder newBuilder(EquippedEmote equippedEmote) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_toBuilder().mergeFrom(equippedEmote);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EquippedEmote getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EquippedEmote> parser() {
        return PARSER;
    }

    public Parser<EquippedEmote> getParserForType() {
        return PARSER;
    }

    @Override
    public EquippedEmote com_lunarclient_websocket_emote_v1_EquippedEmote_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_EquippedEmote_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_EquippedEmote_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EquippedEmoteOrBuilder {
        private int bitField0_;
        private int emoteId_;
        private int slotNumber_;
        private int attachedJamId_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_emote_v1_EquippedEmote_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_emote_v1_EquippedEmote_fieldAccessorTable.ensureFieldAccessorsInitialized(EquippedEmote.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.emoteId_ = 0;
            this.slotNumber_ = 0;
            this.attachedJamId_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_emote_v1_EquippedEmote_descriptor;
        }

        @Override
        public EquippedEmote com_lunarclient_websocket_emote_v1_EquippedEmote_getDefaultInstanceForType() {
            return EquippedEmote.getDefaultInstance();
        }

        @Override
        public EquippedEmote com_lunarclient_websocket_emote_v1_EquippedEmote_build() {
            EquippedEmote equippedEmote = this.com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial();
            if (!equippedEmote.isInitialized()) {
                throw Builder.newUninitializedMessageException(equippedEmote);
            }
            return equippedEmote;
        }

        @Override
        public EquippedEmote com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial() {
            EquippedEmote equippedEmote = new EquippedEmote(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(equippedEmote);
            }
            this.onBuilt();
            return equippedEmote;
        }

        private void buildPartial0(EquippedEmote equippedEmote) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                equippedEmote.emoteId_ = this.emoteId_;
            }
            if ((n & 2) != 0) {
                equippedEmote.slotNumber_ = this.slotNumber_;
            }
            if ((n & 4) != 0) {
                equippedEmote.attachedJamId_ = this.attachedJamId_;
            }
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(Message message) {
            if (message instanceof EquippedEmote) {
                return this.mergeFrom((EquippedEmote)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EquippedEmote equippedEmote) {
            if (equippedEmote == EquippedEmote.getDefaultInstance()) {
                return this;
            }
            if (equippedEmote.getEmoteId() != 0) {
                this.setEmoteId(equippedEmote.getEmoteId());
            }
            if (equippedEmote.getSlotNumber() != 0) {
                this.setSlotNumber(equippedEmote.getSlotNumber());
            }
            if (equippedEmote.getAttachedJamId() != 0) {
                this.setAttachedJamId(equippedEmote.getAttachedJamId());
            }
            this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeUnknownFields(equippedEmote.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 8: {
                            this.emoteId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            this.slotNumber_ = codedInputStream.readInt32();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.attachedJamId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block11;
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
        public int getEmoteId() {
            return this.emoteId_;
        }

        public Builder setEmoteId(int n) {
            this.emoteId_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.emoteId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getSlotNumber() {
            return this.slotNumber_;
        }

        public Builder setSlotNumber(int n) {
            this.slotNumber_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearSlotNumber() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.slotNumber_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getAttachedJamId() {
            return this.attachedJamId_;
        }

        public Builder setAttachedJamId(int n) {
            this.attachedJamId_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearAttachedJamId() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.attachedJamId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_emote_v1_EquippedEmote$Builder_clone();
        }
    }
}

