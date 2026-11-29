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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.GiftInfo;
import com.lunarclient.common.v1.GiftInfoOrBuilder;
import com.lunarclient.websocket.emote.v1.CommonProto;
import com.lunarclient.websocket.emote.v1.OwnedEmoteOrBuilder;
import com.lunarclient.websocket.emote.v1.RecommendedJam;
import com.lunarclient.websocket.emote.v1.RecommendedJamOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OwnedEmote
extends GeneratedMessageV3
implements OwnedEmoteOrBuilder {
    private final static long serialVersionUID = 0L;
    private int bitField0_;
    public final static int EMOTE_ID_FIELD_NUMBER = 1;
    private int emoteId_ = 0;
    public final static int GRANTED_AT_FIELD_NUMBER = 2;
    private Timestamp grantedAt_;
    public final static int EXPIRES_AT_FIELD_NUMBER = 3;
    private Timestamp expiresAt_;
    public final static int RECOMMENDED_JAMS_FIELD_NUMBER = 4;
    private List<RecommendedJam> recommendedJams_;
    public final static int GIFT_INFO_FIELD_NUMBER = 5;
    private GiftInfo giftInfo_;
    private byte memoizedIsInitialized = -1;
    private final static OwnedEmote DEFAULT_INSTANCE = new OwnedEmote();
    private final static Parser<OwnedEmote> PARSER = new AbstractParser<OwnedEmote>(){

        @Override
        public OwnedEmote com_lunarclient_websocket_emote_v1_OwnedEmote_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OwnedEmote.newBuilder();
            try {
                builder.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial());
            }
            return builder.com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OwnedEmote(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OwnedEmote() {
        super();
        this.recommendedJams_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OwnedEmote();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_emote_v1_OwnedEmote_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_emote_v1_OwnedEmote_fieldAccessorTable.ensureFieldAccessorsInitialized(OwnedEmote.class, Builder.class);
    }

    @Override
    public int getEmoteId() {
        return this.emoteId_;
    }

    @Override
    public boolean hasGrantedAt() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Timestamp getGrantedAt() {
        return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
    }

    @Override
    public TimestampOrBuilder getGrantedAtOrBuilder() {
        return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
    }

    @Override
    public boolean hasExpiresAt() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Timestamp getExpiresAt() {
        return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
    }

    @Override
    public TimestampOrBuilder getExpiresAtOrBuilder() {
        return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
    }

    @Override
    public List<RecommendedJam> getRecommendedJamsList() {
        return this.recommendedJams_;
    }

    @Override
    public List<? extends RecommendedJamOrBuilder> getRecommendedJamsOrBuilderList() {
        return this.recommendedJams_;
    }

    @Override
    public int getRecommendedJamsCount() {
        return this.recommendedJams_.size();
    }

    @Override
    public RecommendedJam getRecommendedJams(int n) {
        return this.recommendedJams_.get(n);
    }

    @Override
    public RecommendedJamOrBuilder getRecommendedJamsOrBuilder(int n) {
        return this.recommendedJams_.get(n);
    }

    @Override
    public boolean hasGiftInfo() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public GiftInfo getGiftInfo() {
        return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
    }

    @Override
    public GiftInfoOrBuilder getGiftInfoOrBuilder() {
        return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getGrantedAt());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getExpiresAt());
        }
        for (int i = 0; i < this.recommendedJams_.size(); ++i) {
            codedOutputStream.writeMessage(4, this.recommendedJams_.get(i));
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(5, this.getGiftInfo());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getGrantedAt());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getExpiresAt());
        }
        for (int i = 0; i < this.recommendedJams_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(4, this.recommendedJams_.get(i));
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(5, this.getGiftInfo());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OwnedEmote)) {
            return super.equals(object);
        }
        OwnedEmote ownedEmote = (OwnedEmote)object;
        if (this.getEmoteId() != ownedEmote.getEmoteId()) {
            return false;
        }
        if (this.hasGrantedAt() != ownedEmote.hasGrantedAt()) {
            return false;
        }
        if (this.hasGrantedAt() && !this.getGrantedAt().equals(ownedEmote.getGrantedAt())) {
            return false;
        }
        if (this.hasExpiresAt() != ownedEmote.hasExpiresAt()) {
            return false;
        }
        if (this.hasExpiresAt() && !this.getExpiresAt().equals(ownedEmote.getExpiresAt())) {
            return false;
        }
        if (!this.getRecommendedJamsList().equals(ownedEmote.getRecommendedJamsList())) {
            return false;
        }
        if (this.hasGiftInfo() != ownedEmote.hasGiftInfo()) {
            return false;
        }
        if (this.hasGiftInfo() && !this.getGiftInfo().equals(ownedEmote.getGiftInfo())) {
            return false;
        }
        return this.getUnknownFields().equals(ownedEmote.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OwnedEmote.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getEmoteId();
        if (this.hasGrantedAt()) {
            n = 37 * n + 2;
            n = 53 * n + this.getGrantedAt().hashCode();
        }
        if (this.hasExpiresAt()) {
            n = 37 * n + 3;
            n = 53 * n + this.getExpiresAt().hashCode();
        }
        if (this.getRecommendedJamsCount() > 0) {
            n = 37 * n + 4;
            n = 53 * n + this.getRecommendedJamsList().hashCode();
        }
        if (this.hasGiftInfo()) {
            n = 37 * n + 5;
            n = 53 * n + this.getGiftInfo().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OwnedEmote parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OwnedEmote parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OwnedEmote parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OwnedEmote parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OwnedEmote parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OwnedEmote parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OwnedEmote parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OwnedEmote parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OwnedEmote parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OwnedEmote parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OwnedEmote parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OwnedEmote parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_newBuilderForType() {
        return OwnedEmote.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_toBuilder();
    }

    public static Builder newBuilder(OwnedEmote ownedEmote) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_toBuilder().mergeFrom(ownedEmote);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OwnedEmote getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OwnedEmote> parser() {
        return PARSER;
    }

    public Parser<OwnedEmote> getParserForType() {
        return PARSER;
    }

    @Override
    public OwnedEmote com_lunarclient_websocket_emote_v1_OwnedEmote_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_OwnedEmote_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_OwnedEmote_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OwnedEmoteOrBuilder {
        private int bitField0_;
        private int emoteId_;
        private Timestamp grantedAt_;
        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> grantedAtBuilder_;
        private Timestamp expiresAt_;
        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> expiresAtBuilder_;
        private List<RecommendedJam> recommendedJams_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<RecommendedJam, RecommendedJam.Builder, RecommendedJamOrBuilder> recommendedJamsBuilder_;
        private GiftInfo giftInfo_;
        private SingleFieldBuilderV3<GiftInfo, GiftInfo.Builder, GiftInfoOrBuilder> giftInfoBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_emote_v1_OwnedEmote_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_emote_v1_OwnedEmote_fieldAccessorTable.ensureFieldAccessorsInitialized(OwnedEmote.class, Builder.class);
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
                this.getGrantedAtFieldBuilder();
                this.getExpiresAtFieldBuilder();
                this.getRecommendedJamsFieldBuilder();
                this.getGiftInfoFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.emoteId_ = 0;
            this.grantedAt_ = null;
            if (this.grantedAtBuilder_ != null) {
                this.grantedAtBuilder_.dispose();
                this.grantedAtBuilder_ = null;
            }
            this.expiresAt_ = null;
            if (this.expiresAtBuilder_ != null) {
                this.expiresAtBuilder_.dispose();
                this.expiresAtBuilder_ = null;
            }
            if (this.recommendedJamsBuilder_ == null) {
                this.recommendedJams_ = Collections.emptyList();
            } else {
                this.recommendedJams_ = null;
                this.recommendedJamsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFF7;
            this.giftInfo_ = null;
            if (this.giftInfoBuilder_ != null) {
                this.giftInfoBuilder_.dispose();
                this.giftInfoBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_emote_v1_OwnedEmote_descriptor;
        }

        @Override
        public OwnedEmote com_lunarclient_websocket_emote_v1_OwnedEmote_getDefaultInstanceForType() {
            return OwnedEmote.getDefaultInstance();
        }

        @Override
        public OwnedEmote com_lunarclient_websocket_emote_v1_OwnedEmote_build() {
            OwnedEmote ownedEmote = this.com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial();
            if (!ownedEmote.isInitialized()) {
                throw Builder.newUninitializedMessageException(ownedEmote);
            }
            return ownedEmote;
        }

        @Override
        public OwnedEmote com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial() {
            OwnedEmote ownedEmote = new OwnedEmote(this);
            this.buildPartialRepeatedFields(ownedEmote);
            if (this.bitField0_ != 0) {
                this.buildPartial0(ownedEmote);
            }
            this.onBuilt();
            return ownedEmote;
        }

        private void buildPartialRepeatedFields(OwnedEmote ownedEmote) {
            if (this.recommendedJamsBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0) {
                    this.recommendedJams_ = Collections.unmodifiableList(this.recommendedJams_);
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                ownedEmote.recommendedJams_ = this.recommendedJams_;
            } else {
                ownedEmote.recommendedJams_ = this.recommendedJamsBuilder_.build();
            }
        }

        private void buildPartial0(OwnedEmote ownedEmote) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                ownedEmote.emoteId_ = this.emoteId_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                ownedEmote.grantedAt_ = this.grantedAtBuilder_ == null ? this.grantedAt_ : this.grantedAtBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                ownedEmote.expiresAt_ = this.expiresAtBuilder_ == null ? this.expiresAt_ : this.expiresAtBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x10) != 0) {
                ownedEmote.giftInfo_ = this.giftInfoBuilder_ == null ? this.giftInfo_ : this.giftInfoBuilder_.build();
                n2 |= 4;
            }
            OwnedEmote ownedEmote2 = ownedEmote;
            ownedEmote2.bitField0_ = ownedEmote2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(Message message) {
            if (message instanceof OwnedEmote) {
                return this.mergeFrom((OwnedEmote)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OwnedEmote ownedEmote) {
            if (ownedEmote == OwnedEmote.getDefaultInstance()) {
                return this;
            }
            if (ownedEmote.getEmoteId() != 0) {
                this.setEmoteId(ownedEmote.getEmoteId());
            }
            if (ownedEmote.hasGrantedAt()) {
                this.mergeGrantedAt(ownedEmote.getGrantedAt());
            }
            if (ownedEmote.hasExpiresAt()) {
                this.mergeExpiresAt(ownedEmote.getExpiresAt());
            }
            if (this.recommendedJamsBuilder_ == null) {
                if (!ownedEmote.recommendedJams_.isEmpty()) {
                    if (this.recommendedJams_.isEmpty()) {
                        this.recommendedJams_ = ownedEmote.recommendedJams_;
                        this.bitField0_ &= 0xFFFFFFF7;
                    } else {
                        this.ensureRecommendedJamsIsMutable();
                        this.recommendedJams_.addAll(ownedEmote.recommendedJams_);
                    }
                    this.onChanged();
                }
            } else if (!ownedEmote.recommendedJams_.isEmpty()) {
                if (this.recommendedJamsBuilder_.isEmpty()) {
                    this.recommendedJamsBuilder_.dispose();
                    this.recommendedJamsBuilder_ = null;
                    this.recommendedJams_ = ownedEmote.recommendedJams_;
                    this.bitField0_ &= 0xFFFFFFF7;
                    this.recommendedJamsBuilder_ = alwaysUseFieldBuilders ? this.getRecommendedJamsFieldBuilder() : null;
                } else {
                    this.recommendedJamsBuilder_.addAllMessages(ownedEmote.recommendedJams_);
                }
            }
            if (ownedEmote.hasGiftInfo()) {
                this.mergeGiftInfo(ownedEmote.getGiftInfo());
            }
            this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeUnknownFields(ownedEmote.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block13: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block13;
                        }
                        case 8: {
                            this.emoteId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getGrantedAtFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getExpiresAtFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 34: {
                            RecommendedJam recommendedJam = codedInputStream.readMessage(RecommendedJam.parser(), extensionRegistryLite);
                            if (this.recommendedJamsBuilder_ == null) {
                                this.ensureRecommendedJamsIsMutable();
                                this.recommendedJams_.add(recommendedJam);
                                continue block13;
                            }
                            this.recommendedJamsBuilder_.addMessage(recommendedJam);
                            continue block13;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getGiftInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x10;
                            continue block13;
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
        public boolean hasGrantedAt() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Timestamp getGrantedAt() {
            if (this.grantedAtBuilder_ == null) {
                return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
            }
            return this.grantedAtBuilder_.getMessage();
        }

        public Builder setGrantedAt(Timestamp timestamp) {
            if (this.grantedAtBuilder_ == null) {
                if (timestamp == null) {
                    throw new NullPointerException();
                }
                this.grantedAt_ = timestamp;
            } else {
                this.grantedAtBuilder_.setMessage(timestamp);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setGrantedAt(Timestamp.Builder builder) {
            if (this.grantedAtBuilder_ == null) {
                this.grantedAt_ = builder.build();
            } else {
                this.grantedAtBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeGrantedAt(Timestamp timestamp) {
            if (this.grantedAtBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.grantedAt_ != null && this.grantedAt_ != Timestamp.getDefaultInstance()) {
                    this.getGrantedAtBuilder().mergeFrom(timestamp);
                } else {
                    this.grantedAt_ = timestamp;
                }
            } else {
                this.grantedAtBuilder_.mergeFrom(timestamp);
            }
            if (this.grantedAt_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearGrantedAt() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.grantedAt_ = null;
            if (this.grantedAtBuilder_ != null) {
                this.grantedAtBuilder_.dispose();
                this.grantedAtBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Timestamp.Builder getGrantedAtBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getGrantedAtFieldBuilder().getBuilder();
        }

        @Override
        public TimestampOrBuilder getGrantedAtOrBuilder() {
            if (this.grantedAtBuilder_ != null) {
                return this.grantedAtBuilder_.getMessageOrBuilder();
            }
            return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
        }

        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getGrantedAtFieldBuilder() {
            if (this.grantedAtBuilder_ == null) {
                this.grantedAtBuilder_ = new SingleFieldBuilderV3(this.getGrantedAt(), this.getParentForChildren(), this.isClean());
                this.grantedAt_ = null;
            }
            return this.grantedAtBuilder_;
        }

        @Override
        public boolean hasExpiresAt() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Timestamp getExpiresAt() {
            if (this.expiresAtBuilder_ == null) {
                return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
            }
            return this.expiresAtBuilder_.getMessage();
        }

        public Builder setExpiresAt(Timestamp timestamp) {
            if (this.expiresAtBuilder_ == null) {
                if (timestamp == null) {
                    throw new NullPointerException();
                }
                this.expiresAt_ = timestamp;
            } else {
                this.expiresAtBuilder_.setMessage(timestamp);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setExpiresAt(Timestamp.Builder builder) {
            if (this.expiresAtBuilder_ == null) {
                this.expiresAt_ = builder.build();
            } else {
                this.expiresAtBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeExpiresAt(Timestamp timestamp) {
            if (this.expiresAtBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.expiresAt_ != null && this.expiresAt_ != Timestamp.getDefaultInstance()) {
                    this.getExpiresAtBuilder().mergeFrom(timestamp);
                } else {
                    this.expiresAt_ = timestamp;
                }
            } else {
                this.expiresAtBuilder_.mergeFrom(timestamp);
            }
            if (this.expiresAt_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearExpiresAt() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.expiresAt_ = null;
            if (this.expiresAtBuilder_ != null) {
                this.expiresAtBuilder_.dispose();
                this.expiresAtBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Timestamp.Builder getExpiresAtBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getExpiresAtFieldBuilder().getBuilder();
        }

        @Override
        public TimestampOrBuilder getExpiresAtOrBuilder() {
            if (this.expiresAtBuilder_ != null) {
                return this.expiresAtBuilder_.getMessageOrBuilder();
            }
            return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
        }

        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getExpiresAtFieldBuilder() {
            if (this.expiresAtBuilder_ == null) {
                this.expiresAtBuilder_ = new SingleFieldBuilderV3(this.getExpiresAt(), this.getParentForChildren(), this.isClean());
                this.expiresAt_ = null;
            }
            return this.expiresAtBuilder_;
        }

        private void ensureRecommendedJamsIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.recommendedJams_ = new ArrayList<RecommendedJam>(this.recommendedJams_);
                this.bitField0_ |= 8;
            }
        }

        @Override
        public List<RecommendedJam> getRecommendedJamsList() {
            if (this.recommendedJamsBuilder_ == null) {
                return Collections.unmodifiableList(this.recommendedJams_);
            }
            return this.recommendedJamsBuilder_.getMessageList();
        }

        @Override
        public int getRecommendedJamsCount() {
            if (this.recommendedJamsBuilder_ == null) {
                return this.recommendedJams_.size();
            }
            return this.recommendedJamsBuilder_.getCount();
        }

        @Override
        public RecommendedJam getRecommendedJams(int n) {
            if (this.recommendedJamsBuilder_ == null) {
                return this.recommendedJams_.get(n);
            }
            return this.recommendedJamsBuilder_.getMessage(n);
        }

        public Builder setRecommendedJams(int n, RecommendedJam recommendedJam) {
            if (this.recommendedJamsBuilder_ == null) {
                if (recommendedJam == null) {
                    throw new NullPointerException();
                }
                this.ensureRecommendedJamsIsMutable();
                this.recommendedJams_.set(n, recommendedJam);
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.setMessage(n, recommendedJam);
            }
            return this;
        }

        public Builder setRecommendedJams(int n, RecommendedJam.Builder builder) {
            if (this.recommendedJamsBuilder_ == null) {
                this.ensureRecommendedJamsIsMutable();
                this.recommendedJams_.set(n, builder.com_lunarclient_websocket_emote_v1_RecommendedJam_build());
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.setMessage(n, builder.com_lunarclient_websocket_emote_v1_RecommendedJam_build());
            }
            return this;
        }

        public Builder addRecommendedJams(RecommendedJam recommendedJam) {
            if (this.recommendedJamsBuilder_ == null) {
                if (recommendedJam == null) {
                    throw new NullPointerException();
                }
                this.ensureRecommendedJamsIsMutable();
                this.recommendedJams_.add(recommendedJam);
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.addMessage(recommendedJam);
            }
            return this;
        }

        public Builder addRecommendedJams(int n, RecommendedJam recommendedJam) {
            if (this.recommendedJamsBuilder_ == null) {
                if (recommendedJam == null) {
                    throw new NullPointerException();
                }
                this.ensureRecommendedJamsIsMutable();
                this.recommendedJams_.add(n, recommendedJam);
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.addMessage(n, recommendedJam);
            }
            return this;
        }

        public Builder addRecommendedJams(RecommendedJam.Builder builder) {
            if (this.recommendedJamsBuilder_ == null) {
                this.ensureRecommendedJamsIsMutable();
                this.recommendedJams_.add(builder.com_lunarclient_websocket_emote_v1_RecommendedJam_build());
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.addMessage(builder.com_lunarclient_websocket_emote_v1_RecommendedJam_build());
            }
            return this;
        }

        public Builder addRecommendedJams(int n, RecommendedJam.Builder builder) {
            if (this.recommendedJamsBuilder_ == null) {
                this.ensureRecommendedJamsIsMutable();
                this.recommendedJams_.add(n, builder.com_lunarclient_websocket_emote_v1_RecommendedJam_build());
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.addMessage(n, builder.com_lunarclient_websocket_emote_v1_RecommendedJam_build());
            }
            return this;
        }

        public Builder addAllRecommendedJams(Iterable<? extends RecommendedJam> iterable) {
            if (this.recommendedJamsBuilder_ == null) {
                this.ensureRecommendedJamsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.recommendedJams_);
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearRecommendedJams() {
            if (this.recommendedJamsBuilder_ == null) {
                this.recommendedJams_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFF7;
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.clear();
            }
            return this;
        }

        public Builder removeRecommendedJams(int n) {
            if (this.recommendedJamsBuilder_ == null) {
                this.ensureRecommendedJamsIsMutable();
                this.recommendedJams_.remove(n);
                this.onChanged();
            } else {
                this.recommendedJamsBuilder_.remove(n);
            }
            return this;
        }

        public RecommendedJam.Builder getRecommendedJamsBuilder(int n) {
            return this.getRecommendedJamsFieldBuilder().getBuilder(n);
        }

        @Override
        public RecommendedJamOrBuilder getRecommendedJamsOrBuilder(int n) {
            if (this.recommendedJamsBuilder_ == null) {
                return this.recommendedJams_.get(n);
            }
            return this.recommendedJamsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends RecommendedJamOrBuilder> getRecommendedJamsOrBuilderList() {
            if (this.recommendedJamsBuilder_ != null) {
                return this.recommendedJamsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.recommendedJams_);
        }

        public RecommendedJam.Builder addRecommendedJamsBuilder() {
            return this.getRecommendedJamsFieldBuilder().addBuilder(RecommendedJam.getDefaultInstance());
        }

        public RecommendedJam.Builder addRecommendedJamsBuilder(int n) {
            return this.getRecommendedJamsFieldBuilder().addBuilder(n, RecommendedJam.getDefaultInstance());
        }

        public List<RecommendedJam.Builder> getRecommendedJamsBuilderList() {
            return this.getRecommendedJamsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<RecommendedJam, RecommendedJam.Builder, RecommendedJamOrBuilder> getRecommendedJamsFieldBuilder() {
            if (this.recommendedJamsBuilder_ == null) {
                this.recommendedJamsBuilder_ = new RepeatedFieldBuilderV3(this.recommendedJams_, (this.bitField0_ & 8) != 0, this.getParentForChildren(), this.isClean());
                this.recommendedJams_ = null;
            }
            return this.recommendedJamsBuilder_;
        }

        @Override
        public boolean hasGiftInfo() {
            return (this.bitField0_ & 0x10) != 0;
        }

        @Override
        public GiftInfo getGiftInfo() {
            if (this.giftInfoBuilder_ == null) {
                return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
            }
            return this.giftInfoBuilder_.getMessage();
        }

        public Builder setGiftInfo(GiftInfo giftInfo) {
            if (this.giftInfoBuilder_ == null) {
                if (giftInfo == null) {
                    throw new NullPointerException();
                }
                this.giftInfo_ = giftInfo;
            } else {
                this.giftInfoBuilder_.setMessage(giftInfo);
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder setGiftInfo(GiftInfo.Builder builder) {
            if (this.giftInfoBuilder_ == null) {
                this.giftInfo_ = builder.build();
            } else {
                this.giftInfoBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder mergeGiftInfo(GiftInfo giftInfo) {
            if (this.giftInfoBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0 && this.giftInfo_ != null && this.giftInfo_ != GiftInfo.getDefaultInstance()) {
                    this.getGiftInfoBuilder().mergeFrom(giftInfo);
                } else {
                    this.giftInfo_ = giftInfo;
                }
            } else {
                this.giftInfoBuilder_.mergeFrom(giftInfo);
            }
            if (this.giftInfo_ != null) {
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            return this;
        }

        public Builder clearGiftInfo() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.giftInfo_ = null;
            if (this.giftInfoBuilder_ != null) {
                this.giftInfoBuilder_.dispose();
                this.giftInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public GiftInfo.Builder getGiftInfoBuilder() {
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this.getGiftInfoFieldBuilder().getBuilder();
        }

        @Override
        public GiftInfoOrBuilder getGiftInfoOrBuilder() {
            if (this.giftInfoBuilder_ != null) {
                return this.giftInfoBuilder_.getMessageOrBuilder();
            }
            return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
        }

        private SingleFieldBuilderV3<GiftInfo, GiftInfo.Builder, GiftInfoOrBuilder> getGiftInfoFieldBuilder() {
            if (this.giftInfoBuilder_ == null) {
                this.giftInfoBuilder_ = new SingleFieldBuilderV3(this.getGiftInfo(), this.getParentForChildren(), this.isClean());
                this.giftInfo_ = null;
            }
            return this.giftInfoBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_emote_v1_OwnedEmote$Builder_clone();
        }
    }
}

