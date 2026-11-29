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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.emote.v1.EquippedEmote;
import com.lunarclient.websocket.emote.v1.EquippedEmoteOrBuilder;
import com.lunarclient.websocket.emote.v1.LoginResponseOrBuilder;
import com.lunarclient.websocket.emote.v1.OwnedEmote;
import com.lunarclient.websocket.emote.v1.OwnedEmoteOrBuilder;
import com.lunarclient.websocket.emote.v1.ServiceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LoginResponse
extends GeneratedMessageV3
implements LoginResponseOrBuilder {
    private final static long serialVersionUID = 0L;
    public final static int OWNED_EMOTE_IDS_FIELD_NUMBER = 1;
    private Internal.IntList ownedEmoteIds_ = LoginResponse.emptyIntList();
    private int ownedEmoteIdsMemoizedSerializedSize = -1;
    public final static int EQUIPPED_EMOTE_IDS_FIELD_NUMBER = 2;
    private Internal.IntList equippedEmoteIds_ = LoginResponse.emptyIntList();
    private int equippedEmoteIdsMemoizedSerializedSize = -1;
    public final static int LUNAR_PLUS_FREE_EMOTE_ID_FIELD_NUMBER = 3;
    private int lunarPlusFreeEmoteId_ = 0;
    public final static int OWNED_EMOTES_FIELD_NUMBER = 7;
    private List<OwnedEmote> ownedEmotes_;
    public final static int HAS_ALL_EMOTES_FLAG_FIELD_NUMBER = 5;
    private boolean hasAllEmotesFlag_ = false;
    public final static int EQUIPPED_EMOTES_FIELD_NUMBER = 8;
    private List<EquippedEmote> equippedEmotes_;
    public final static int LUNAR_PLUS_FREE_EMOTE_IDS_FIELD_NUMBER = 9;
    private Internal.IntList lunarPlusFreeEmoteIds_ = LoginResponse.emptyIntList();
    private int lunarPlusFreeEmoteIdsMemoizedSerializedSize = -1;
    private byte memoizedIsInitialized = -1;
    private final static LoginResponse DEFAULT_INSTANCE = new LoginResponse();
    private final static Parser<LoginResponse> PARSER = new AbstractParser<LoginResponse>(){

        @Override
        public LoginResponse com_lunarclient_websocket_emote_v1_LoginResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LoginResponse.newBuilder();
            try {
                builder.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial());
            }
            return builder.com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private LoginResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LoginResponse() {
        super();
        this.ownedEmoteIds_ = LoginResponse.emptyIntList();
        this.equippedEmoteIds_ = LoginResponse.emptyIntList();
        this.ownedEmotes_ = Collections.emptyList();
        this.equippedEmotes_ = Collections.emptyList();
        this.lunarPlusFreeEmoteIds_ = LoginResponse.emptyIntList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LoginResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_LoginResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_LoginResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoginResponse.class, Builder.class);
    }

    @Override
    @Deprecated
    public List<Integer> getOwnedEmoteIdsList() {
        return this.ownedEmoteIds_;
    }

    @Override
    @Deprecated
    public int getOwnedEmoteIdsCount() {
        return this.ownedEmoteIds_.size();
    }

    @Override
    @Deprecated
    public int getOwnedEmoteIds(int n) {
        return this.ownedEmoteIds_.getInt(n);
    }

    @Override
    @Deprecated
    public List<Integer> getEquippedEmoteIdsList() {
        return this.equippedEmoteIds_;
    }

    @Override
    @Deprecated
    public int getEquippedEmoteIdsCount() {
        return this.equippedEmoteIds_.size();
    }

    @Override
    @Deprecated
    public int getEquippedEmoteIds(int n) {
        return this.equippedEmoteIds_.getInt(n);
    }

    @Override
    @Deprecated
    public int getLunarPlusFreeEmoteId() {
        return this.lunarPlusFreeEmoteId_;
    }

    @Override
    public List<OwnedEmote> getOwnedEmotesList() {
        return this.ownedEmotes_;
    }

    @Override
    public List<? extends OwnedEmoteOrBuilder> getOwnedEmotesOrBuilderList() {
        return this.ownedEmotes_;
    }

    @Override
    public int getOwnedEmotesCount() {
        return this.ownedEmotes_.size();
    }

    @Override
    public OwnedEmote getOwnedEmotes(int n) {
        return this.ownedEmotes_.get(n);
    }

    @Override
    public OwnedEmoteOrBuilder getOwnedEmotesOrBuilder(int n) {
        return this.ownedEmotes_.get(n);
    }

    @Override
    public boolean getHasAllEmotesFlag() {
        return this.hasAllEmotesFlag_;
    }

    @Override
    public List<EquippedEmote> getEquippedEmotesList() {
        return this.equippedEmotes_;
    }

    @Override
    public List<? extends EquippedEmoteOrBuilder> getEquippedEmotesOrBuilderList() {
        return this.equippedEmotes_;
    }

    @Override
    public int getEquippedEmotesCount() {
        return this.equippedEmotes_.size();
    }

    @Override
    public EquippedEmote getEquippedEmotes(int n) {
        return this.equippedEmotes_.get(n);
    }

    @Override
    public EquippedEmoteOrBuilder getEquippedEmotesOrBuilder(int n) {
        return this.equippedEmotes_.get(n);
    }

    @Override
    public List<Integer> getLunarPlusFreeEmoteIdsList() {
        return this.lunarPlusFreeEmoteIds_;
    }

    @Override
    public int getLunarPlusFreeEmoteIdsCount() {
        return this.lunarPlusFreeEmoteIds_.size();
    }

    @Override
    public int getLunarPlusFreeEmoteIds(int n) {
        return this.lunarPlusFreeEmoteIds_.getInt(n);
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
        this.getSerializedSize();
        if (this.getOwnedEmoteIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(10);
            codedOutputStream.writeUInt32NoTag(this.ownedEmoteIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.ownedEmoteIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.ownedEmoteIds_.getInt(n));
        }
        if (this.getEquippedEmoteIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(18);
            codedOutputStream.writeUInt32NoTag(this.equippedEmoteIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.equippedEmoteIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.equippedEmoteIds_.getInt(n));
        }
        if (this.lunarPlusFreeEmoteId_ != 0) {
            codedOutputStream.writeInt32(3, this.lunarPlusFreeEmoteId_);
        }
        if (this.hasAllEmotesFlag_) {
            codedOutputStream.writeBool(5, this.hasAllEmotesFlag_);
        }
        for (n = 0; n < this.ownedEmotes_.size(); ++n) {
            codedOutputStream.writeMessage(7, this.ownedEmotes_.get(n));
        }
        for (n = 0; n < this.equippedEmotes_.size(); ++n) {
            codedOutputStream.writeMessage(8, this.equippedEmotes_.get(n));
        }
        if (this.getLunarPlusFreeEmoteIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(74);
            codedOutputStream.writeUInt32NoTag(this.lunarPlusFreeEmoteIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.lunarPlusFreeEmoteIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.lunarPlusFreeEmoteIds_.getInt(n));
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
        int n3 = 0;
        for (n = 0; n < this.ownedEmoteIds_.size(); ++n) {
            n3 += CodedOutputStream.computeInt32SizeNoTag(this.ownedEmoteIds_.getInt(n));
        }
        n2 += n3;
        if (!this.getOwnedEmoteIdsList().isEmpty()) {
            ++n2;
            n2 += CodedOutputStream.computeInt32SizeNoTag(n3);
        }
        this.ownedEmoteIdsMemoizedSerializedSize = n3;
        n3 = 0;
        for (n = 0; n < this.equippedEmoteIds_.size(); ++n) {
            n3 += CodedOutputStream.computeInt32SizeNoTag(this.equippedEmoteIds_.getInt(n));
        }
        n2 += n3;
        if (!this.getEquippedEmoteIdsList().isEmpty()) {
            ++n2;
            n2 += CodedOutputStream.computeInt32SizeNoTag(n3);
        }
        this.equippedEmoteIdsMemoizedSerializedSize = n3;
        if (this.lunarPlusFreeEmoteId_ != 0) {
            n2 += CodedOutputStream.computeInt32Size(3, this.lunarPlusFreeEmoteId_);
        }
        if (this.hasAllEmotesFlag_) {
            n2 += CodedOutputStream.computeBoolSize(5, this.hasAllEmotesFlag_);
        }
        for (n3 = 0; n3 < this.ownedEmotes_.size(); ++n3) {
            n2 += CodedOutputStream.computeMessageSize(7, this.ownedEmotes_.get(n3));
        }
        for (n3 = 0; n3 < this.equippedEmotes_.size(); ++n3) {
            n2 += CodedOutputStream.computeMessageSize(8, this.equippedEmotes_.get(n3));
        }
        n3 = 0;
        for (n = 0; n < this.lunarPlusFreeEmoteIds_.size(); ++n) {
            n3 += CodedOutputStream.computeInt32SizeNoTag(this.lunarPlusFreeEmoteIds_.getInt(n));
        }
        n2 += n3;
        if (!this.getLunarPlusFreeEmoteIdsList().isEmpty()) {
            ++n2;
            n2 += CodedOutputStream.computeInt32SizeNoTag(n3);
        }
        this.lunarPlusFreeEmoteIdsMemoizedSerializedSize = n3;
        this.memoizedSize = n2 += this.getUnknownFields().getSerializedSize();
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginResponse)) {
            return super.equals(object);
        }
        LoginResponse loginResponse = (LoginResponse)object;
        if (!this.getOwnedEmoteIdsList().equals(loginResponse.getOwnedEmoteIdsList())) {
            return false;
        }
        if (!this.getEquippedEmoteIdsList().equals(loginResponse.getEquippedEmoteIdsList())) {
            return false;
        }
        if (this.getLunarPlusFreeEmoteId() != loginResponse.getLunarPlusFreeEmoteId()) {
            return false;
        }
        if (!this.getOwnedEmotesList().equals(loginResponse.getOwnedEmotesList())) {
            return false;
        }
        if (this.getHasAllEmotesFlag() != loginResponse.getHasAllEmotesFlag()) {
            return false;
        }
        if (!this.getEquippedEmotesList().equals(loginResponse.getEquippedEmotesList())) {
            return false;
        }
        if (!this.getLunarPlusFreeEmoteIdsList().equals(loginResponse.getLunarPlusFreeEmoteIdsList())) {
            return false;
        }
        return this.getUnknownFields().equals(loginResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + LoginResponse.getDescriptor().hashCode();
        if (this.getOwnedEmoteIdsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getOwnedEmoteIdsList().hashCode();
        }
        if (this.getEquippedEmoteIdsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getEquippedEmoteIdsList().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + this.getLunarPlusFreeEmoteId();
        if (this.getOwnedEmotesCount() > 0) {
            n = 37 * n + 7;
            n = 53 * n + this.getOwnedEmotesList().hashCode();
        }
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getHasAllEmotesFlag());
        if (this.getEquippedEmotesCount() > 0) {
            n = 37 * n + 8;
            n = 53 * n + this.getEquippedEmotesList().hashCode();
        }
        if (this.getLunarPlusFreeEmoteIdsCount() > 0) {
            n = 37 * n + 9;
            n = 53 * n + this.getLunarPlusFreeEmoteIdsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static LoginResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LoginResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LoginResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static LoginResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LoginResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoginResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LoginResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LoginResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_newBuilderForType() {
        return LoginResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(LoginResponse loginResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_toBuilder().mergeFrom(loginResponse);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static LoginResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<LoginResponse> parser() {
        return PARSER;
    }

    public Parser<LoginResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public LoginResponse com_lunarclient_websocket_emote_v1_LoginResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_LoginResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_LoginResponse_getDefaultInstanceForType();
    }

    static Internal.IntList access$1500() {
        return LoginResponse.emptyIntList();
    }

    static Internal.IntList access$1800() {
        return LoginResponse.emptyIntList();
    }

    static Internal.IntList access$2100() {
        return LoginResponse.emptyIntList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LoginResponseOrBuilder {
        private int bitField0_;
        private Internal.IntList ownedEmoteIds_ = LoginResponse.access$1500();
        private Internal.IntList equippedEmoteIds_ = LoginResponse.access$1800();
        private int lunarPlusFreeEmoteId_;
        private List<OwnedEmote> ownedEmotes_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<OwnedEmote, OwnedEmote.Builder, OwnedEmoteOrBuilder> ownedEmotesBuilder_;
        private boolean hasAllEmotesFlag_;
        private List<EquippedEmote> equippedEmotes_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EquippedEmote, EquippedEmote.Builder, EquippedEmoteOrBuilder> equippedEmotesBuilder_;
        private Internal.IntList lunarPlusFreeEmoteIds_ = LoginResponse.access$2100();

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_LoginResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_LoginResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoginResponse.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.ownedEmoteIds_ = LoginResponse.emptyIntList();
            this.equippedEmoteIds_ = LoginResponse.emptyIntList();
            this.lunarPlusFreeEmoteId_ = 0;
            if (this.ownedEmotesBuilder_ == null) {
                this.ownedEmotes_ = Collections.emptyList();
            } else {
                this.ownedEmotes_ = null;
                this.ownedEmotesBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFF7;
            this.hasAllEmotesFlag_ = false;
            if (this.equippedEmotesBuilder_ == null) {
                this.equippedEmotes_ = Collections.emptyList();
            } else {
                this.equippedEmotes_ = null;
                this.equippedEmotesBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFDF;
            this.lunarPlusFreeEmoteIds_ = LoginResponse.emptyIntList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_LoginResponse_descriptor;
        }

        @Override
        public LoginResponse com_lunarclient_websocket_emote_v1_LoginResponse_getDefaultInstanceForType() {
            return LoginResponse.getDefaultInstance();
        }

        @Override
        public LoginResponse com_lunarclient_websocket_emote_v1_LoginResponse_build() {
            LoginResponse loginResponse = this.com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial();
            if (!loginResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(loginResponse);
            }
            return loginResponse;
        }

        @Override
        public LoginResponse com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial() {
            LoginResponse loginResponse = new LoginResponse(this);
            this.buildPartialRepeatedFields(loginResponse);
            if (this.bitField0_ != 0) {
                this.buildPartial0(loginResponse);
            }
            this.onBuilt();
            return loginResponse;
        }

        private void buildPartialRepeatedFields(LoginResponse loginResponse) {
            if (this.ownedEmotesBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0) {
                    this.ownedEmotes_ = Collections.unmodifiableList(this.ownedEmotes_);
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                loginResponse.ownedEmotes_ = this.ownedEmotes_;
            } else {
                loginResponse.ownedEmotes_ = this.ownedEmotesBuilder_.build();
            }
            if (this.equippedEmotesBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0) {
                    this.equippedEmotes_ = Collections.unmodifiableList(this.equippedEmotes_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                loginResponse.equippedEmotes_ = this.equippedEmotes_;
            } else {
                loginResponse.equippedEmotes_ = this.equippedEmotesBuilder_.build();
            }
        }

        private void buildPartial0(LoginResponse loginResponse) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                this.ownedEmoteIds_.makeImmutable();
                loginResponse.ownedEmoteIds_ = this.ownedEmoteIds_;
            }
            if ((n & 2) != 0) {
                this.equippedEmoteIds_.makeImmutable();
                loginResponse.equippedEmoteIds_ = this.equippedEmoteIds_;
            }
            if ((n & 4) != 0) {
                loginResponse.lunarPlusFreeEmoteId_ = this.lunarPlusFreeEmoteId_;
            }
            if ((n & 0x10) != 0) {
                loginResponse.hasAllEmotesFlag_ = this.hasAllEmotesFlag_;
            }
            if ((n & 0x40) != 0) {
                this.lunarPlusFreeEmoteIds_.makeImmutable();
                loginResponse.lunarPlusFreeEmoteIds_ = this.lunarPlusFreeEmoteIds_;
            }
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(Message message) {
            if (message instanceof LoginResponse) {
                return this.mergeFrom((LoginResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(LoginResponse loginResponse) {
            if (loginResponse == LoginResponse.getDefaultInstance()) {
                return this;
            }
            if (!loginResponse.ownedEmoteIds_.isEmpty()) {
                if (this.ownedEmoteIds_.isEmpty()) {
                    this.ownedEmoteIds_ = loginResponse.ownedEmoteIds_;
                    this.ownedEmoteIds_.makeImmutable();
                    this.bitField0_ |= 1;
                } else {
                    this.ensureOwnedEmoteIdsIsMutable();
                    this.ownedEmoteIds_.addAll(loginResponse.ownedEmoteIds_);
                }
                this.onChanged();
            }
            if (!loginResponse.equippedEmoteIds_.isEmpty()) {
                if (this.equippedEmoteIds_.isEmpty()) {
                    this.equippedEmoteIds_ = loginResponse.equippedEmoteIds_;
                    this.equippedEmoteIds_.makeImmutable();
                    this.bitField0_ |= 2;
                } else {
                    this.ensureEquippedEmoteIdsIsMutable();
                    this.equippedEmoteIds_.addAll(loginResponse.equippedEmoteIds_);
                }
                this.onChanged();
            }
            if (loginResponse.getLunarPlusFreeEmoteId() != 0) {
                this.setLunarPlusFreeEmoteId(loginResponse.getLunarPlusFreeEmoteId());
            }
            if (this.ownedEmotesBuilder_ == null) {
                if (!loginResponse.ownedEmotes_.isEmpty()) {
                    if (this.ownedEmotes_.isEmpty()) {
                        this.ownedEmotes_ = loginResponse.ownedEmotes_;
                        this.bitField0_ &= 0xFFFFFFF7;
                    } else {
                        this.ensureOwnedEmotesIsMutable();
                        this.ownedEmotes_.addAll(loginResponse.ownedEmotes_);
                    }
                    this.onChanged();
                }
            } else if (!loginResponse.ownedEmotes_.isEmpty()) {
                if (this.ownedEmotesBuilder_.isEmpty()) {
                    this.ownedEmotesBuilder_.dispose();
                    this.ownedEmotesBuilder_ = null;
                    this.ownedEmotes_ = loginResponse.ownedEmotes_;
                    this.bitField0_ &= 0xFFFFFFF7;
                    this.ownedEmotesBuilder_ = alwaysUseFieldBuilders ? this.getOwnedEmotesFieldBuilder() : null;
                } else {
                    this.ownedEmotesBuilder_.addAllMessages(loginResponse.ownedEmotes_);
                }
            }
            if (loginResponse.getHasAllEmotesFlag()) {
                this.setHasAllEmotesFlag(loginResponse.getHasAllEmotesFlag());
            }
            if (this.equippedEmotesBuilder_ == null) {
                if (!loginResponse.equippedEmotes_.isEmpty()) {
                    if (this.equippedEmotes_.isEmpty()) {
                        this.equippedEmotes_ = loginResponse.equippedEmotes_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    } else {
                        this.ensureEquippedEmotesIsMutable();
                        this.equippedEmotes_.addAll(loginResponse.equippedEmotes_);
                    }
                    this.onChanged();
                }
            } else if (!loginResponse.equippedEmotes_.isEmpty()) {
                if (this.equippedEmotesBuilder_.isEmpty()) {
                    this.equippedEmotesBuilder_.dispose();
                    this.equippedEmotesBuilder_ = null;
                    this.equippedEmotes_ = loginResponse.equippedEmotes_;
                    this.bitField0_ &= 0xFFFFFFDF;
                    this.equippedEmotesBuilder_ = alwaysUseFieldBuilders ? this.getEquippedEmotesFieldBuilder() : null;
                } else {
                    this.equippedEmotesBuilder_.addAllMessages(loginResponse.equippedEmotes_);
                }
            }
            if (!loginResponse.lunarPlusFreeEmoteIds_.isEmpty()) {
                if (this.lunarPlusFreeEmoteIds_.isEmpty()) {
                    this.lunarPlusFreeEmoteIds_ = loginResponse.lunarPlusFreeEmoteIds_;
                    this.lunarPlusFreeEmoteIds_.makeImmutable();
                    this.bitField0_ |= 0x40;
                } else {
                    this.ensureLunarPlusFreeEmoteIdsIsMutable();
                    this.lunarPlusFreeEmoteIds_.addAll(loginResponse.lunarPlusFreeEmoteIds_);
                }
                this.onChanged();
            }
            this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeUnknownFields(loginResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block18: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block18;
                        }
                        case 8: {
                            int n2 = codedInputStream.readInt32();
                            this.ensureOwnedEmoteIdsIsMutable();
                            this.ownedEmoteIds_.addInt(n2);
                            continue block18;
                        }
                        case 10: {
                            int n3 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n3);
                            this.ensureOwnedEmoteIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.ownedEmoteIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block18;
                        }
                        case 16: {
                            int n5 = codedInputStream.readInt32();
                            this.ensureEquippedEmoteIdsIsMutable();
                            this.equippedEmoteIds_.addInt(n5);
                            continue block18;
                        }
                        case 18: {
                            int n6 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n6);
                            this.ensureEquippedEmoteIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.equippedEmoteIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block18;
                        }
                        case 24: {
                            this.lunarPlusFreeEmoteId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block18;
                        }
                        case 40: {
                            this.hasAllEmotesFlag_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block18;
                        }
                        case 58: {
                            OwnedEmote ownedEmote = codedInputStream.readMessage(OwnedEmote.parser(), extensionRegistryLite);
                            if (this.ownedEmotesBuilder_ == null) {
                                this.ensureOwnedEmotesIsMutable();
                                this.ownedEmotes_.add(ownedEmote);
                                continue block18;
                            }
                            this.ownedEmotesBuilder_.addMessage(ownedEmote);
                            continue block18;
                        }
                        case 66: {
                            EquippedEmote equippedEmote = codedInputStream.readMessage(EquippedEmote.parser(), extensionRegistryLite);
                            if (this.equippedEmotesBuilder_ == null) {
                                this.ensureEquippedEmotesIsMutable();
                                this.equippedEmotes_.add(equippedEmote);
                                continue block18;
                            }
                            this.equippedEmotesBuilder_.addMessage(equippedEmote);
                            continue block18;
                        }
                        case 72: {
                            int n7 = codedInputStream.readInt32();
                            this.ensureLunarPlusFreeEmoteIdsIsMutable();
                            this.lunarPlusFreeEmoteIds_.addInt(n7);
                            continue block18;
                        }
                        case 74: {
                            int n8 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n8);
                            this.ensureLunarPlusFreeEmoteIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.lunarPlusFreeEmoteIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block18;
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

        private void ensureOwnedEmoteIdsIsMutable() {
            if (!this.ownedEmoteIds_.isModifiable()) {
                this.ownedEmoteIds_ = (Internal.IntList)LoginResponse.makeMutableCopy(this.ownedEmoteIds_);
            }
            this.bitField0_ |= 1;
        }

        @Override
        @Deprecated
        public List<Integer> getOwnedEmoteIdsList() {
            this.ownedEmoteIds_.makeImmutable();
            return this.ownedEmoteIds_;
        }

        @Override
        @Deprecated
        public int getOwnedEmoteIdsCount() {
            return this.ownedEmoteIds_.size();
        }

        @Override
        @Deprecated
        public int getOwnedEmoteIds(int n) {
            return this.ownedEmoteIds_.getInt(n);
        }

        @Deprecated
        public Builder setOwnedEmoteIds(int n, int n2) {
            this.ensureOwnedEmoteIdsIsMutable();
            this.ownedEmoteIds_.setInt(n, n2);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addOwnedEmoteIds(int n) {
            this.ensureOwnedEmoteIdsIsMutable();
            this.ownedEmoteIds_.addInt(n);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addAllOwnedEmoteIds(Iterable<? extends Integer> iterable) {
            this.ensureOwnedEmoteIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.ownedEmoteIds_);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearOwnedEmoteIds() {
            this.ownedEmoteIds_ = LoginResponse.emptyIntList();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        private void ensureEquippedEmoteIdsIsMutable() {
            if (!this.equippedEmoteIds_.isModifiable()) {
                this.equippedEmoteIds_ = (Internal.IntList)LoginResponse.makeMutableCopy(this.equippedEmoteIds_);
            }
            this.bitField0_ |= 2;
        }

        @Override
        @Deprecated
        public List<Integer> getEquippedEmoteIdsList() {
            this.equippedEmoteIds_.makeImmutable();
            return this.equippedEmoteIds_;
        }

        @Override
        @Deprecated
        public int getEquippedEmoteIdsCount() {
            return this.equippedEmoteIds_.size();
        }

        @Override
        @Deprecated
        public int getEquippedEmoteIds(int n) {
            return this.equippedEmoteIds_.getInt(n);
        }

        @Deprecated
        public Builder setEquippedEmoteIds(int n, int n2) {
            this.ensureEquippedEmoteIdsIsMutable();
            this.equippedEmoteIds_.setInt(n, n2);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addEquippedEmoteIds(int n) {
            this.ensureEquippedEmoteIdsIsMutable();
            this.equippedEmoteIds_.addInt(n);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addAllEquippedEmoteIds(Iterable<? extends Integer> iterable) {
            this.ensureEquippedEmoteIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.equippedEmoteIds_);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearEquippedEmoteIds() {
            this.equippedEmoteIds_ = LoginResponse.emptyIntList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        @Override
        @Deprecated
        public int getLunarPlusFreeEmoteId() {
            return this.lunarPlusFreeEmoteId_;
        }

        @Deprecated
        public Builder setLunarPlusFreeEmoteId(int n) {
            this.lunarPlusFreeEmoteId_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearLunarPlusFreeEmoteId() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.lunarPlusFreeEmoteId_ = 0;
            this.onChanged();
            return this;
        }

        private void ensureOwnedEmotesIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.ownedEmotes_ = new ArrayList<OwnedEmote>(this.ownedEmotes_);
                this.bitField0_ |= 8;
            }
        }

        @Override
        public List<OwnedEmote> getOwnedEmotesList() {
            if (this.ownedEmotesBuilder_ == null) {
                return Collections.unmodifiableList(this.ownedEmotes_);
            }
            return this.ownedEmotesBuilder_.getMessageList();
        }

        @Override
        public int getOwnedEmotesCount() {
            if (this.ownedEmotesBuilder_ == null) {
                return this.ownedEmotes_.size();
            }
            return this.ownedEmotesBuilder_.getCount();
        }

        @Override
        public OwnedEmote getOwnedEmotes(int n) {
            if (this.ownedEmotesBuilder_ == null) {
                return this.ownedEmotes_.get(n);
            }
            return this.ownedEmotesBuilder_.getMessage(n);
        }

        public Builder setOwnedEmotes(int n, OwnedEmote ownedEmote) {
            if (this.ownedEmotesBuilder_ == null) {
                if (ownedEmote == null) {
                    throw new NullPointerException();
                }
                this.ensureOwnedEmotesIsMutable();
                this.ownedEmotes_.set(n, ownedEmote);
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.setMessage(n, ownedEmote);
            }
            return this;
        }

        public Builder setOwnedEmotes(int n, OwnedEmote.Builder builder) {
            if (this.ownedEmotesBuilder_ == null) {
                this.ensureOwnedEmotesIsMutable();
                this.ownedEmotes_.set(n, builder.com_lunarclient_websocket_emote_v1_OwnedEmote_build());
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.setMessage(n, builder.com_lunarclient_websocket_emote_v1_OwnedEmote_build());
            }
            return this;
        }

        public Builder addOwnedEmotes(OwnedEmote ownedEmote) {
            if (this.ownedEmotesBuilder_ == null) {
                if (ownedEmote == null) {
                    throw new NullPointerException();
                }
                this.ensureOwnedEmotesIsMutable();
                this.ownedEmotes_.add(ownedEmote);
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.addMessage(ownedEmote);
            }
            return this;
        }

        public Builder addOwnedEmotes(int n, OwnedEmote ownedEmote) {
            if (this.ownedEmotesBuilder_ == null) {
                if (ownedEmote == null) {
                    throw new NullPointerException();
                }
                this.ensureOwnedEmotesIsMutable();
                this.ownedEmotes_.add(n, ownedEmote);
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.addMessage(n, ownedEmote);
            }
            return this;
        }

        public Builder addOwnedEmotes(OwnedEmote.Builder builder) {
            if (this.ownedEmotesBuilder_ == null) {
                this.ensureOwnedEmotesIsMutable();
                this.ownedEmotes_.add(builder.com_lunarclient_websocket_emote_v1_OwnedEmote_build());
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.addMessage(builder.com_lunarclient_websocket_emote_v1_OwnedEmote_build());
            }
            return this;
        }

        public Builder addOwnedEmotes(int n, OwnedEmote.Builder builder) {
            if (this.ownedEmotesBuilder_ == null) {
                this.ensureOwnedEmotesIsMutable();
                this.ownedEmotes_.add(n, builder.com_lunarclient_websocket_emote_v1_OwnedEmote_build());
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.addMessage(n, builder.com_lunarclient_websocket_emote_v1_OwnedEmote_build());
            }
            return this;
        }

        public Builder addAllOwnedEmotes(Iterable<? extends OwnedEmote> iterable) {
            if (this.ownedEmotesBuilder_ == null) {
                this.ensureOwnedEmotesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.ownedEmotes_);
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearOwnedEmotes() {
            if (this.ownedEmotesBuilder_ == null) {
                this.ownedEmotes_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFF7;
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.clear();
            }
            return this;
        }

        public Builder removeOwnedEmotes(int n) {
            if (this.ownedEmotesBuilder_ == null) {
                this.ensureOwnedEmotesIsMutable();
                this.ownedEmotes_.remove(n);
                this.onChanged();
            } else {
                this.ownedEmotesBuilder_.remove(n);
            }
            return this;
        }

        public OwnedEmote.Builder getOwnedEmotesBuilder(int n) {
            return this.getOwnedEmotesFieldBuilder().getBuilder(n);
        }

        @Override
        public OwnedEmoteOrBuilder getOwnedEmotesOrBuilder(int n) {
            if (this.ownedEmotesBuilder_ == null) {
                return this.ownedEmotes_.get(n);
            }
            return this.ownedEmotesBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends OwnedEmoteOrBuilder> getOwnedEmotesOrBuilderList() {
            if (this.ownedEmotesBuilder_ != null) {
                return this.ownedEmotesBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.ownedEmotes_);
        }

        public OwnedEmote.Builder addOwnedEmotesBuilder() {
            return this.getOwnedEmotesFieldBuilder().addBuilder(OwnedEmote.getDefaultInstance());
        }

        public OwnedEmote.Builder addOwnedEmotesBuilder(int n) {
            return this.getOwnedEmotesFieldBuilder().addBuilder(n, OwnedEmote.getDefaultInstance());
        }

        public List<OwnedEmote.Builder> getOwnedEmotesBuilderList() {
            return this.getOwnedEmotesFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<OwnedEmote, OwnedEmote.Builder, OwnedEmoteOrBuilder> getOwnedEmotesFieldBuilder() {
            if (this.ownedEmotesBuilder_ == null) {
                this.ownedEmotesBuilder_ = new RepeatedFieldBuilderV3(this.ownedEmotes_, (this.bitField0_ & 8) != 0, this.getParentForChildren(), this.isClean());
                this.ownedEmotes_ = null;
            }
            return this.ownedEmotesBuilder_;
        }

        @Override
        public boolean getHasAllEmotesFlag() {
            return this.hasAllEmotesFlag_;
        }

        public Builder setHasAllEmotesFlag(boolean bl) {
            this.hasAllEmotesFlag_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearHasAllEmotesFlag() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.hasAllEmotesFlag_ = false;
            this.onChanged();
            return this;
        }

        private void ensureEquippedEmotesIsMutable() {
            if ((this.bitField0_ & 0x20) == 0) {
                this.equippedEmotes_ = new ArrayList<EquippedEmote>(this.equippedEmotes_);
                this.bitField0_ |= 0x20;
            }
        }

        @Override
        public List<EquippedEmote> getEquippedEmotesList() {
            if (this.equippedEmotesBuilder_ == null) {
                return Collections.unmodifiableList(this.equippedEmotes_);
            }
            return this.equippedEmotesBuilder_.getMessageList();
        }

        @Override
        public int getEquippedEmotesCount() {
            if (this.equippedEmotesBuilder_ == null) {
                return this.equippedEmotes_.size();
            }
            return this.equippedEmotesBuilder_.getCount();
        }

        @Override
        public EquippedEmote getEquippedEmotes(int n) {
            if (this.equippedEmotesBuilder_ == null) {
                return this.equippedEmotes_.get(n);
            }
            return this.equippedEmotesBuilder_.getMessage(n);
        }

        public Builder setEquippedEmotes(int n, EquippedEmote equippedEmote) {
            if (this.equippedEmotesBuilder_ == null) {
                if (equippedEmote == null) {
                    throw new NullPointerException();
                }
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.set(n, equippedEmote);
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.setMessage(n, equippedEmote);
            }
            return this;
        }

        public Builder setEquippedEmotes(int n, EquippedEmote.Builder builder) {
            if (this.equippedEmotesBuilder_ == null) {
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.set(n, builder.com_lunarclient_websocket_emote_v1_EquippedEmote_build());
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.setMessage(n, builder.com_lunarclient_websocket_emote_v1_EquippedEmote_build());
            }
            return this;
        }

        public Builder addEquippedEmotes(EquippedEmote equippedEmote) {
            if (this.equippedEmotesBuilder_ == null) {
                if (equippedEmote == null) {
                    throw new NullPointerException();
                }
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.add(equippedEmote);
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.addMessage(equippedEmote);
            }
            return this;
        }

        public Builder addEquippedEmotes(int n, EquippedEmote equippedEmote) {
            if (this.equippedEmotesBuilder_ == null) {
                if (equippedEmote == null) {
                    throw new NullPointerException();
                }
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.add(n, equippedEmote);
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.addMessage(n, equippedEmote);
            }
            return this;
        }

        public Builder addEquippedEmotes(EquippedEmote.Builder builder) {
            if (this.equippedEmotesBuilder_ == null) {
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.add(builder.com_lunarclient_websocket_emote_v1_EquippedEmote_build());
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.addMessage(builder.com_lunarclient_websocket_emote_v1_EquippedEmote_build());
            }
            return this;
        }

        public Builder addEquippedEmotes(int n, EquippedEmote.Builder builder) {
            if (this.equippedEmotesBuilder_ == null) {
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.add(n, builder.com_lunarclient_websocket_emote_v1_EquippedEmote_build());
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.addMessage(n, builder.com_lunarclient_websocket_emote_v1_EquippedEmote_build());
            }
            return this;
        }

        public Builder addAllEquippedEmotes(Iterable<? extends EquippedEmote> iterable) {
            if (this.equippedEmotesBuilder_ == null) {
                this.ensureEquippedEmotesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.equippedEmotes_);
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearEquippedEmotes() {
            if (this.equippedEmotesBuilder_ == null) {
                this.equippedEmotes_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFDF;
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.clear();
            }
            return this;
        }

        public Builder removeEquippedEmotes(int n) {
            if (this.equippedEmotesBuilder_ == null) {
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.remove(n);
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.remove(n);
            }
            return this;
        }

        public EquippedEmote.Builder getEquippedEmotesBuilder(int n) {
            return this.getEquippedEmotesFieldBuilder().getBuilder(n);
        }

        @Override
        public EquippedEmoteOrBuilder getEquippedEmotesOrBuilder(int n) {
            if (this.equippedEmotesBuilder_ == null) {
                return this.equippedEmotes_.get(n);
            }
            return this.equippedEmotesBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EquippedEmoteOrBuilder> getEquippedEmotesOrBuilderList() {
            if (this.equippedEmotesBuilder_ != null) {
                return this.equippedEmotesBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.equippedEmotes_);
        }

        public EquippedEmote.Builder addEquippedEmotesBuilder() {
            return this.getEquippedEmotesFieldBuilder().addBuilder(EquippedEmote.getDefaultInstance());
        }

        public EquippedEmote.Builder addEquippedEmotesBuilder(int n) {
            return this.getEquippedEmotesFieldBuilder().addBuilder(n, EquippedEmote.getDefaultInstance());
        }

        public List<EquippedEmote.Builder> getEquippedEmotesBuilderList() {
            return this.getEquippedEmotesFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EquippedEmote, EquippedEmote.Builder, EquippedEmoteOrBuilder> getEquippedEmotesFieldBuilder() {
            if (this.equippedEmotesBuilder_ == null) {
                this.equippedEmotesBuilder_ = new RepeatedFieldBuilderV3(this.equippedEmotes_, (this.bitField0_ & 0x20) != 0, this.getParentForChildren(), this.isClean());
                this.equippedEmotes_ = null;
            }
            return this.equippedEmotesBuilder_;
        }

        private void ensureLunarPlusFreeEmoteIdsIsMutable() {
            if (!this.lunarPlusFreeEmoteIds_.isModifiable()) {
                this.lunarPlusFreeEmoteIds_ = (Internal.IntList)LoginResponse.makeMutableCopy(this.lunarPlusFreeEmoteIds_);
            }
            this.bitField0_ |= 0x40;
        }

        @Override
        public List<Integer> getLunarPlusFreeEmoteIdsList() {
            this.lunarPlusFreeEmoteIds_.makeImmutable();
            return this.lunarPlusFreeEmoteIds_;
        }

        @Override
        public int getLunarPlusFreeEmoteIdsCount() {
            return this.lunarPlusFreeEmoteIds_.size();
        }

        @Override
        public int getLunarPlusFreeEmoteIds(int n) {
            return this.lunarPlusFreeEmoteIds_.getInt(n);
        }

        public Builder setLunarPlusFreeEmoteIds(int n, int n2) {
            this.ensureLunarPlusFreeEmoteIdsIsMutable();
            this.lunarPlusFreeEmoteIds_.setInt(n, n2);
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder addLunarPlusFreeEmoteIds(int n) {
            this.ensureLunarPlusFreeEmoteIdsIsMutable();
            this.lunarPlusFreeEmoteIds_.addInt(n);
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder addAllLunarPlusFreeEmoteIds(Iterable<? extends Integer> iterable) {
            this.ensureLunarPlusFreeEmoteIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.lunarPlusFreeEmoteIds_);
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearLunarPlusFreeEmoteIds() {
            this.lunarPlusFreeEmoteIds_ = LoginResponse.emptyIntList();
            this.bitField0_ &= 0xFFFFFFBF;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_emote_v1_LoginResponse$Builder_clone();
        }
    }
}

