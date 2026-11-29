/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.nametag.v1;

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
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.nametag.v1.OverrideNametagMessageOrBuilder;
import com.lunarclient.apollo.nametag.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OverrideNametagMessage
extends GeneratedMessageV3
implements OverrideNametagMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int LINES_FIELD_NUMBER = 2;
    private List<Component> lines_;
    public static final int ADVENTURE_JSON_LINES_FIELD_NUMBER = 3;
    private LazyStringArrayList adventureJsonLines_ = LazyStringArrayList.emptyList();
    private byte memoizedIsInitialized = -1;
    private static final OverrideNametagMessage DEFAULT_INSTANCE = new OverrideNametagMessage();
    private static final Parser<OverrideNametagMessage> PARSER = new AbstractParser<OverrideNametagMessage>(){

        @Override
        public OverrideNametagMessage com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideNametagMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OverrideNametagMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideNametagMessage() {
        super();
        this.lines_ = Collections.emptyList();
        this.adventureJsonLines_ = LazyStringArrayList.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideNametagMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideNametagMessage.class, Builder.class);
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
    @Deprecated
    public List<Component> getLinesList() {
        return this.lines_;
    }

    @Override
    @Deprecated
    public List<? extends ComponentOrBuilder> getLinesOrBuilderList() {
        return this.lines_;
    }

    @Override
    @Deprecated
    public int getLinesCount() {
        return this.lines_.size();
    }

    @Override
    @Deprecated
    public Component getLines(int n) {
        return this.lines_.get(n);
    }

    @Override
    @Deprecated
    public ComponentOrBuilder getLinesOrBuilder(int n) {
        return this.lines_.get(n);
    }

    public ProtocolStringList com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList() {
        return this.adventureJsonLines_;
    }

    @Override
    public int getAdventureJsonLinesCount() {
        return this.adventureJsonLines_.size();
    }

    @Override
    public String getAdventureJsonLines(int n) {
        return this.adventureJsonLines_.get(n);
    }

    @Override
    public ByteString getAdventureJsonLinesBytes(int n) {
        return this.adventureJsonLines_.getByteString(n);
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
        }
        for (n = 0; n < this.lines_.size(); ++n) {
            codedOutputStream.writeMessage(2, this.lines_.get(n));
        }
        for (n = 0; n < this.adventureJsonLines_.size(); ++n) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.adventureJsonLines_.getRaw(n));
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
        if ((this.bitField0_ & 1) != 0) {
            n2 += CodedOutputStream.computeMessageSize(1, this.getPlayerUuid());
        }
        for (n = 0; n < this.lines_.size(); ++n) {
            n2 += CodedOutputStream.computeMessageSize(2, this.lines_.get(n));
        }
        n = 0;
        for (int i = 0; i < this.adventureJsonLines_.size(); ++i) {
            n += OverrideNametagMessage.computeStringSizeNoTag(this.adventureJsonLines_.getRaw(i));
        }
        n2 += n;
        n2 += 1 * this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList().size();
        this.memoizedSize = n2 += this.getUnknownFields().getSerializedSize();
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideNametagMessage)) {
            return super.equals(object);
        }
        OverrideNametagMessage overrideNametagMessage = (OverrideNametagMessage)object;
        if (this.hasPlayerUuid() != overrideNametagMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(overrideNametagMessage.getPlayerUuid())) {
            return false;
        }
        if (!this.getLinesList().equals(overrideNametagMessage.getLinesList())) {
            return false;
        }
        if (!this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList().equals(overrideNametagMessage.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideNametagMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideNametagMessage.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.getLinesCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getLinesList().hashCode();
        }
        if (this.getAdventureJsonLinesCount() > 0) {
            n = 37 * n + 3;
            n = 53 * n + this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideNametagMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideNametagMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideNametagMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideNametagMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideNametagMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideNametagMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideNametagMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideNametagMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideNametagMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideNametagMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideNametagMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideNametagMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_newBuilderForType() {
        return OverrideNametagMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OverrideNametagMessage overrideNametagMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_toBuilder().mergeFrom(overrideNametagMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OverrideNametagMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideNametagMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideNametagMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideNametagMessage com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_getDefaultInstanceForType();
    }

    public List java_util_List_getAdventureJsonLinesList() {
        return this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideNametagMessageOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private List<Component> lines_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> linesBuilder_;
        private LazyStringArrayList adventureJsonLines_ = LazyStringArrayList.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideNametagMessage.class, Builder.class);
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
                this.getLinesFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            if (this.linesBuilder_ == null) {
                this.lines_ = Collections.emptyList();
            } else {
                this.lines_ = null;
                this.linesBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFD;
            this.adventureJsonLines_ = LazyStringArrayList.emptyList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_nametag_v1_OverrideNametagMessage_descriptor;
        }

        @Override
        public OverrideNametagMessage com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_getDefaultInstanceForType() {
            return OverrideNametagMessage.getDefaultInstance();
        }

        @Override
        public OverrideNametagMessage com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_build() {
            OverrideNametagMessage overrideNametagMessage = this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial();
            if (!overrideNametagMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideNametagMessage);
            }
            return overrideNametagMessage;
        }

        @Override
        public OverrideNametagMessage com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial() {
            OverrideNametagMessage overrideNametagMessage = new OverrideNametagMessage(this);
            this.buildPartialRepeatedFields(overrideNametagMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideNametagMessage);
            }
            this.onBuilt();
            return overrideNametagMessage;
        }

        private void buildPartialRepeatedFields(OverrideNametagMessage overrideNametagMessage) {
            if (this.linesBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.lines_ = Collections.unmodifiableList(this.lines_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                overrideNametagMessage.lines_ = this.lines_;
            } else {
                overrideNametagMessage.lines_ = this.linesBuilder_.build();
            }
        }

        private void buildPartial0(OverrideNametagMessage overrideNametagMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                overrideNametagMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                this.adventureJsonLines_.makeImmutable();
                overrideNametagMessage.adventureJsonLines_ = this.adventureJsonLines_;
            }
            OverrideNametagMessage overrideNametagMessage2 = overrideNametagMessage;
            overrideNametagMessage2.bitField0_ = overrideNametagMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OverrideNametagMessage) {
                return this.mergeFrom((OverrideNametagMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideNametagMessage overrideNametagMessage) {
            if (overrideNametagMessage == OverrideNametagMessage.getDefaultInstance()) {
                return this;
            }
            if (overrideNametagMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(overrideNametagMessage.getPlayerUuid());
            }
            if (this.linesBuilder_ == null) {
                if (!overrideNametagMessage.lines_.isEmpty()) {
                    if (this.lines_.isEmpty()) {
                        this.lines_ = overrideNametagMessage.lines_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensureLinesIsMutable();
                        this.lines_.addAll(overrideNametagMessage.lines_);
                    }
                    this.onChanged();
                }
            } else if (!overrideNametagMessage.lines_.isEmpty()) {
                if (this.linesBuilder_.isEmpty()) {
                    this.linesBuilder_.dispose();
                    this.linesBuilder_ = null;
                    this.lines_ = overrideNametagMessage.lines_;
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.linesBuilder_ = alwaysUseFieldBuilders ? this.getLinesFieldBuilder() : null;
                } else {
                    this.linesBuilder_.addAllMessages(overrideNametagMessage.lines_);
                }
            }
            if (!overrideNametagMessage.adventureJsonLines_.isEmpty()) {
                if (this.adventureJsonLines_.isEmpty()) {
                    this.adventureJsonLines_ = overrideNametagMessage.adventureJsonLines_;
                    this.bitField0_ |= 4;
                } else {
                    this.ensureAdventureJsonLinesIsMutable();
                    this.adventureJsonLines_.addAll(overrideNametagMessage.adventureJsonLines_);
                }
                this.onChanged();
            }
            this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeUnknownFields(overrideNametagMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            Object object = codedInputStream.readMessage(Component.parser(), extensionRegistryLite);
                            if (this.linesBuilder_ == null) {
                                this.ensureLinesIsMutable();
                                this.lines_.add((Component)object);
                                continue block11;
                            }
                            this.linesBuilder_.addMessage((Component)object);
                            continue block11;
                        }
                        case 26: {
                            Object object = codedInputStream.readStringRequireUtf8();
                            this.ensureAdventureJsonLinesIsMutable();
                            this.adventureJsonLines_.add(object);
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
                this.playerUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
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

        private void ensureLinesIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.lines_ = new ArrayList<Component>(this.lines_);
                this.bitField0_ |= 2;
            }
        }

        @Override
        @Deprecated
        public List<Component> getLinesList() {
            if (this.linesBuilder_ == null) {
                return Collections.unmodifiableList(this.lines_);
            }
            return this.linesBuilder_.getMessageList();
        }

        @Override
        @Deprecated
        public int getLinesCount() {
            if (this.linesBuilder_ == null) {
                return this.lines_.size();
            }
            return this.linesBuilder_.getCount();
        }

        @Override
        @Deprecated
        public Component getLines(int n) {
            if (this.linesBuilder_ == null) {
                return this.lines_.get(n);
            }
            return this.linesBuilder_.getMessage(n);
        }

        @Deprecated
        public Builder setLines(int n, Component component) {
            if (this.linesBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureLinesIsMutable();
                this.lines_.set(n, component);
                this.onChanged();
            } else {
                this.linesBuilder_.setMessage(n, component);
            }
            return this;
        }

        @Deprecated
        public Builder setLines(int n, Component.Builder builder) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.set(n, builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.linesBuilder_.setMessage(n, builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        @Deprecated
        public Builder addLines(Component component) {
            if (this.linesBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureLinesIsMutable();
                this.lines_.add(component);
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(component);
            }
            return this;
        }

        @Deprecated
        public Builder addLines(int n, Component component) {
            if (this.linesBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureLinesIsMutable();
                this.lines_.add(n, component);
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(n, component);
            }
            return this;
        }

        @Deprecated
        public Builder addLines(Component.Builder builder) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.add(builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        @Deprecated
        public Builder addLines(int n, Component.Builder builder) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.add(n, builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(n, builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        @Deprecated
        public Builder addAllLines(Iterable<? extends Component> iterable) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.lines_);
                this.onChanged();
            } else {
                this.linesBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        @Deprecated
        public Builder clearLines() {
            if (this.linesBuilder_ == null) {
                this.lines_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFD;
                this.onChanged();
            } else {
                this.linesBuilder_.clear();
            }
            return this;
        }

        @Deprecated
        public Builder removeLines(int n) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.remove(n);
                this.onChanged();
            } else {
                this.linesBuilder_.remove(n);
            }
            return this;
        }

        @Deprecated
        public Component.Builder getLinesBuilder(int n) {
            return this.getLinesFieldBuilder().getBuilder(n);
        }

        @Override
        @Deprecated
        public ComponentOrBuilder getLinesOrBuilder(int n) {
            if (this.linesBuilder_ == null) {
                return this.lines_.get(n);
            }
            return this.linesBuilder_.getMessageOrBuilder(n);
        }

        @Override
        @Deprecated
        public List<? extends ComponentOrBuilder> getLinesOrBuilderList() {
            if (this.linesBuilder_ != null) {
                return this.linesBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.lines_);
        }

        @Deprecated
        public Component.Builder addLinesBuilder() {
            return this.getLinesFieldBuilder().addBuilder(Component.getDefaultInstance());
        }

        @Deprecated
        public Component.Builder addLinesBuilder(int n) {
            return this.getLinesFieldBuilder().addBuilder(n, Component.getDefaultInstance());
        }

        @Deprecated
        public List<Component.Builder> getLinesBuilderList() {
            return this.getLinesFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> getLinesFieldBuilder() {
            if (this.linesBuilder_ == null) {
                this.linesBuilder_ = new RepeatedFieldBuilderV3(this.lines_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                this.lines_ = null;
            }
            return this.linesBuilder_;
        }

        private void ensureAdventureJsonLinesIsMutable() {
            if (!this.adventureJsonLines_.isModifiable()) {
                this.adventureJsonLines_ = new LazyStringArrayList(this.adventureJsonLines_);
            }
            this.bitField0_ |= 4;
        }

        public ProtocolStringList com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList() {
            this.adventureJsonLines_.makeImmutable();
            return this.adventureJsonLines_;
        }

        @Override
        public int getAdventureJsonLinesCount() {
            return this.adventureJsonLines_.size();
        }

        @Override
        public String getAdventureJsonLines(int n) {
            return this.adventureJsonLines_.get(n);
        }

        @Override
        public ByteString getAdventureJsonLinesBytes(int n) {
            return this.adventureJsonLines_.getByteString(n);
        }

        public Builder setAdventureJsonLines(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAdventureJsonLinesIsMutable();
            this.adventureJsonLines_.set(n, string);
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder addAdventureJsonLines(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAdventureJsonLinesIsMutable();
            this.adventureJsonLines_.add(string);
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder addAllAdventureJsonLines(Iterable<String> iterable) {
            this.ensureAdventureJsonLinesIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.adventureJsonLines_);
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearAdventureJsonLines() {
            this.adventureJsonLines_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder addAdventureJsonLinesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OverrideNametagMessage.checkByteStringIsUtf8(byteString);
            this.ensureAdventureJsonLinesIsMutable();
            this.adventureJsonLines_.add(byteString);
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_nametag_v1_OverrideNametagMessage$Builder_clone();
        }

        public List java_util_List_getAdventureJsonLinesList() {
            return this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList();
        }
    }
}

