/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.emote.v1.EquippedEmote;
import com.lunarclient.websocket.emote.v1.EquippedEmoteOrBuilder;
import com.lunarclient.websocket.emote.v1.ServiceProto;
import com.lunarclient.websocket.emote.v1.UpdateEquippedEmotesRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class UpdateEquippedEmotesRequest
extends GeneratedMessageV3
implements UpdateEquippedEmotesRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int EQUIPPED_EMOTE_IDS_FIELD_NUMBER = 1;
    private Internal.IntList equippedEmoteIds_ = UpdateEquippedEmotesRequest.emptyIntList();
    private int equippedEmoteIdsMemoizedSerializedSize = -1;
    public static final int EQUIPPED_EMOTES_FIELD_NUMBER = 2;
    private List<EquippedEmote> equippedEmotes_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final UpdateEquippedEmotesRequest DEFAULT_INSTANCE = new UpdateEquippedEmotesRequest();
    private static final Parser<UpdateEquippedEmotesRequest> PARSER = new AbstractParser<UpdateEquippedEmotesRequest>(){

        @Override
        public UpdateEquippedEmotesRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdateEquippedEmotesRequest.newBuilder();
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

    private UpdateEquippedEmotesRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdateEquippedEmotesRequest() {
        super();
        this.equippedEmoteIds_ = UpdateEquippedEmotesRequest.emptyIntList();
        this.equippedEmotes_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdateEquippedEmotesRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UpdateEquippedEmotesRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UpdateEquippedEmotesRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateEquippedEmotesRequest.class, Builder.class);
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
        if (this.getEquippedEmoteIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(10);
            codedOutputStream.writeUInt32NoTag(this.equippedEmoteIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.equippedEmoteIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.equippedEmoteIds_.getInt(n));
        }
        for (n = 0; n < this.equippedEmotes_.size(); ++n) {
            codedOutputStream.writeMessage(2, this.equippedEmotes_.get(n));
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
        int n2 = 0;
        for (int i = 0; i < this.equippedEmoteIds_.size(); ++i) {
            n2 += CodedOutputStream.computeInt32SizeNoTag(this.equippedEmoteIds_.getInt(i));
        }
        n += n2;
        if (!this.getEquippedEmoteIdsList().isEmpty()) {
            ++n;
            n += CodedOutputStream.computeInt32SizeNoTag(n2);
        }
        this.equippedEmoteIdsMemoizedSerializedSize = n2;
        for (n2 = 0; n2 < this.equippedEmotes_.size(); ++n2) {
            n += CodedOutputStream.computeMessageSize(2, this.equippedEmotes_.get(n2));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdateEquippedEmotesRequest)) {
            return super.equals(object);
        }
        UpdateEquippedEmotesRequest updateEquippedEmotesRequest = (UpdateEquippedEmotesRequest)object;
        if (!this.getEquippedEmoteIdsList().equals(updateEquippedEmotesRequest.getEquippedEmoteIdsList())) {
            return false;
        }
        if (!this.getEquippedEmotesList().equals(updateEquippedEmotesRequest.getEquippedEmotesList())) {
            return false;
        }
        return this.getUnknownFields().equals(updateEquippedEmotesRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdateEquippedEmotesRequest.getDescriptor().hashCode();
        if (this.getEquippedEmoteIdsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getEquippedEmoteIdsList().hashCode();
        }
        if (this.getEquippedEmotesCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getEquippedEmotesList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdateEquippedEmotesRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdateEquippedEmotesRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdateEquippedEmotesRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdateEquippedEmotesRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdateEquippedEmotesRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdateEquippedEmotesRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdateEquippedEmotesRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateEquippedEmotesRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateEquippedEmotesRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateEquippedEmotesRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateEquippedEmotesRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdateEquippedEmotesRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return UpdateEquippedEmotesRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(UpdateEquippedEmotesRequest updateEquippedEmotesRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updateEquippedEmotesRequest);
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

    public static UpdateEquippedEmotesRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdateEquippedEmotesRequest> parser() {
        return PARSER;
    }

    public Parser<UpdateEquippedEmotesRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdateEquippedEmotesRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ Internal.IntList access$700() {
        return UpdateEquippedEmotesRequest.emptyIntList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdateEquippedEmotesRequestOrBuilder {
        private int bitField0_;
        private Internal.IntList equippedEmoteIds_ = UpdateEquippedEmotesRequest.access$700();
        private List<EquippedEmote> equippedEmotes_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EquippedEmote, EquippedEmote.Builder, EquippedEmoteOrBuilder> equippedEmotesBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UpdateEquippedEmotesRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UpdateEquippedEmotesRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateEquippedEmotesRequest.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.equippedEmoteIds_ = UpdateEquippedEmotesRequest.emptyIntList();
            if (this.equippedEmotesBuilder_ == null) {
                this.equippedEmotes_ = Collections.emptyList();
            } else {
                this.equippedEmotes_ = null;
                this.equippedEmotesBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFD;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UpdateEquippedEmotesRequest_descriptor;
        }

        @Override
        public UpdateEquippedEmotesRequest getDefaultInstanceForType() {
            return UpdateEquippedEmotesRequest.getDefaultInstance();
        }

        @Override
        public UpdateEquippedEmotesRequest build() {
            UpdateEquippedEmotesRequest updateEquippedEmotesRequest = this.buildPartial();
            if (!updateEquippedEmotesRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(updateEquippedEmotesRequest);
            }
            return updateEquippedEmotesRequest;
        }

        @Override
        public UpdateEquippedEmotesRequest buildPartial() {
            UpdateEquippedEmotesRequest updateEquippedEmotesRequest = new UpdateEquippedEmotesRequest(this);
            this.buildPartialRepeatedFields(updateEquippedEmotesRequest);
            if (this.bitField0_ != 0) {
                this.buildPartial0(updateEquippedEmotesRequest);
            }
            this.onBuilt();
            return updateEquippedEmotesRequest;
        }

        private void buildPartialRepeatedFields(UpdateEquippedEmotesRequest updateEquippedEmotesRequest) {
            if (this.equippedEmotesBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.equippedEmotes_ = Collections.unmodifiableList(this.equippedEmotes_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                updateEquippedEmotesRequest.equippedEmotes_ = this.equippedEmotes_;
            } else {
                updateEquippedEmotesRequest.equippedEmotes_ = this.equippedEmotesBuilder_.build();
            }
        }

        private void buildPartial0(UpdateEquippedEmotesRequest updateEquippedEmotesRequest) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                this.equippedEmoteIds_.makeImmutable();
                updateEquippedEmotesRequest.equippedEmoteIds_ = this.equippedEmoteIds_;
            }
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
            if (message instanceof UpdateEquippedEmotesRequest) {
                return this.mergeFrom((UpdateEquippedEmotesRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdateEquippedEmotesRequest updateEquippedEmotesRequest) {
            if (updateEquippedEmotesRequest == UpdateEquippedEmotesRequest.getDefaultInstance()) {
                return this;
            }
            if (!updateEquippedEmotesRequest.equippedEmoteIds_.isEmpty()) {
                if (this.equippedEmoteIds_.isEmpty()) {
                    this.equippedEmoteIds_ = updateEquippedEmotesRequest.equippedEmoteIds_;
                    this.equippedEmoteIds_.makeImmutable();
                    this.bitField0_ |= 1;
                } else {
                    this.ensureEquippedEmoteIdsIsMutable();
                    this.equippedEmoteIds_.addAll(updateEquippedEmotesRequest.equippedEmoteIds_);
                }
                this.onChanged();
            }
            if (this.equippedEmotesBuilder_ == null) {
                if (!updateEquippedEmotesRequest.equippedEmotes_.isEmpty()) {
                    if (this.equippedEmotes_.isEmpty()) {
                        this.equippedEmotes_ = updateEquippedEmotesRequest.equippedEmotes_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensureEquippedEmotesIsMutable();
                        this.equippedEmotes_.addAll(updateEquippedEmotesRequest.equippedEmotes_);
                    }
                    this.onChanged();
                }
            } else if (!updateEquippedEmotesRequest.equippedEmotes_.isEmpty()) {
                if (this.equippedEmotesBuilder_.isEmpty()) {
                    this.equippedEmotesBuilder_.dispose();
                    this.equippedEmotesBuilder_ = null;
                    this.equippedEmotes_ = updateEquippedEmotesRequest.equippedEmotes_;
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.equippedEmotesBuilder_ = alwaysUseFieldBuilders ? this.getEquippedEmotesFieldBuilder() : null;
                } else {
                    this.equippedEmotesBuilder_.addAllMessages(updateEquippedEmotesRequest.equippedEmotes_);
                }
            }
            this.mergeUnknownFields(updateEquippedEmotesRequest.getUnknownFields());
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
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 8: {
                            int n2 = codedInputStream.readInt32();
                            this.ensureEquippedEmoteIdsIsMutable();
                            this.equippedEmoteIds_.addInt(n2);
                            continue block11;
                        }
                        case 10: {
                            int n3 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n3);
                            this.ensureEquippedEmoteIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.equippedEmoteIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block11;
                        }
                        case 18: {
                            EquippedEmote equippedEmote = codedInputStream.readMessage(EquippedEmote.parser(), extensionRegistryLite);
                            if (this.equippedEmotesBuilder_ == null) {
                                this.ensureEquippedEmotesIsMutable();
                                this.equippedEmotes_.add(equippedEmote);
                                continue block11;
                            }
                            this.equippedEmotesBuilder_.addMessage(equippedEmote);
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

        private void ensureEquippedEmoteIdsIsMutable() {
            if (!this.equippedEmoteIds_.isModifiable()) {
                this.equippedEmoteIds_ = (Internal.IntList)UpdateEquippedEmotesRequest.makeMutableCopy(this.equippedEmoteIds_);
            }
            this.bitField0_ |= 1;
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addEquippedEmoteIds(int n) {
            this.ensureEquippedEmoteIdsIsMutable();
            this.equippedEmoteIds_.addInt(n);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addAllEquippedEmoteIds(Iterable<? extends Integer> iterable) {
            this.ensureEquippedEmoteIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.equippedEmoteIds_);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearEquippedEmoteIds() {
            this.equippedEmoteIds_ = UpdateEquippedEmotesRequest.emptyIntList();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        private void ensureEquippedEmotesIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.equippedEmotes_ = new ArrayList<EquippedEmote>(this.equippedEmotes_);
                this.bitField0_ |= 2;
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
                this.equippedEmotes_.set(n, builder.build());
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.setMessage(n, builder.build());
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
                this.equippedEmotes_.add(builder.build());
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.addMessage(builder.build());
            }
            return this;
        }

        public Builder addEquippedEmotes(int n, EquippedEmote.Builder builder) {
            if (this.equippedEmotesBuilder_ == null) {
                this.ensureEquippedEmotesIsMutable();
                this.equippedEmotes_.add(n, builder.build());
                this.onChanged();
            } else {
                this.equippedEmotesBuilder_.addMessage(n, builder.build());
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
                this.bitField0_ &= 0xFFFFFFFD;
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
                this.equippedEmotesBuilder_ = new RepeatedFieldBuilderV3(this.equippedEmotes_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                this.equippedEmotes_ = null;
            }
            return this.equippedEmotesBuilder_;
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

