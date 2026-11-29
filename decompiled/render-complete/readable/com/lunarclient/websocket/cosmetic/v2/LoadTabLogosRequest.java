/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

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
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.LoadTabLogosRequestOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LoadTabLogosRequest
extends GeneratedMessageV3
implements LoadTabLogosRequestOrBuilder {
    final private static long serialVersionUID = 0L;
    final public static int PLAYER_UUIDS_FIELD_NUMBER = 1;
    private List<Uuid> playerUuids_;
    private byte memoizedIsInitialized = -1;
    final private static LoadTabLogosRequest DEFAULT_INSTANCE = new LoadTabLogosRequest();
    final private static Parser<LoadTabLogosRequest> PARSER = new AbstractParser<LoadTabLogosRequest>(){

        @Override
        public LoadTabLogosRequest com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LoadTabLogosRequest.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private LoadTabLogosRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LoadTabLogosRequest() {
        super();
        this.playerUuids_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LoadTabLogosRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(LoadTabLogosRequest.class, Builder.class);
    }

    @Override
    public List<Uuid> getPlayerUuidsList() {
        return this.playerUuids_;
    }

    @Override
    public List<? extends UuidOrBuilder> getPlayerUuidsOrBuilderList() {
        return this.playerUuids_;
    }

    @Override
    public int getPlayerUuidsCount() {
        return this.playerUuids_.size();
    }

    @Override
    public Uuid getPlayerUuids(int n) {
        return this.playerUuids_.get(n);
    }

    @Override
    public UuidOrBuilder getPlayerUuidsOrBuilder(int n) {
        return this.playerUuids_.get(n);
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
        for (int i = 0; i < this.playerUuids_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.playerUuids_.get(i));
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
        for (int i = 0; i < this.playerUuids_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.playerUuids_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoadTabLogosRequest)) {
            return super.equals(object);
        }
        LoadTabLogosRequest loadTabLogosRequest = (LoadTabLogosRequest)object;
        if (!this.getPlayerUuidsList().equals(loadTabLogosRequest.getPlayerUuidsList())) {
            return false;
        }
        return this.getUnknownFields().equals(loadTabLogosRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + LoadTabLogosRequest.getDescriptor().hashCode();
        if (this.getPlayerUuidsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuidsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static LoadTabLogosRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LoadTabLogosRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LoadTabLogosRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LoadTabLogosRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LoadTabLogosRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static LoadTabLogosRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static LoadTabLogosRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LoadTabLogosRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoadTabLogosRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LoadTabLogosRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoadTabLogosRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LoadTabLogosRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_newBuilderForType() {
        return LoadTabLogosRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_toBuilder();
    }

    public static Builder newBuilder(LoadTabLogosRequest loadTabLogosRequest) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_toBuilder().mergeFrom(loadTabLogosRequest);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static LoadTabLogosRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<LoadTabLogosRequest> parser() {
        return PARSER;
    }

    public Parser<LoadTabLogosRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public LoadTabLogosRequest com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LoadTabLogosRequestOrBuilder {
        private int bitField0_;
        private List<Uuid> playerUuids_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(LoadTabLogosRequest.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.playerUuidsBuilder_ == null) {
                this.playerUuids_ = Collections.emptyList();
            } else {
                this.playerUuids_ = null;
                this.playerUuidsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_descriptor;
        }

        @Override
        public LoadTabLogosRequest com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_getDefaultInstanceForType() {
            return LoadTabLogosRequest.getDefaultInstance();
        }

        @Override
        public LoadTabLogosRequest com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_build() {
            LoadTabLogosRequest loadTabLogosRequest = this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial();
            if (!loadTabLogosRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(loadTabLogosRequest);
            }
            return loadTabLogosRequest;
        }

        @Override
        public LoadTabLogosRequest com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial() {
            LoadTabLogosRequest loadTabLogosRequest = new LoadTabLogosRequest(this);
            this.buildPartialRepeatedFields(loadTabLogosRequest);
            if (this.bitField0_ != 0) {
                this.buildPartial0(loadTabLogosRequest);
            }
            this.onBuilt();
            return loadTabLogosRequest;
        }

        private void buildPartialRepeatedFields(LoadTabLogosRequest loadTabLogosRequest) {
            if (this.playerUuidsBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.playerUuids_ = Collections.unmodifiableList(this.playerUuids_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                loadTabLogosRequest.playerUuids_ = this.playerUuids_;
            } else {
                loadTabLogosRequest.playerUuids_ = this.playerUuidsBuilder_.build();
            }
        }

        private void buildPartial0(LoadTabLogosRequest loadTabLogosRequest) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(Message message) {
            if (message instanceof LoadTabLogosRequest) {
                return this.mergeFrom((LoadTabLogosRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(LoadTabLogosRequest loadTabLogosRequest) {
            if (loadTabLogosRequest == LoadTabLogosRequest.getDefaultInstance()) {
                return this;
            }
            if (this.playerUuidsBuilder_ == null) {
                if (!loadTabLogosRequest.playerUuids_.isEmpty()) {
                    if (this.playerUuids_.isEmpty()) {
                        this.playerUuids_ = loadTabLogosRequest.playerUuids_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensurePlayerUuidsIsMutable();
                        this.playerUuids_.addAll(loadTabLogosRequest.playerUuids_);
                    }
                    this.onChanged();
                }
            } else if (!loadTabLogosRequest.playerUuids_.isEmpty()) {
                if (this.playerUuidsBuilder_.isEmpty()) {
                    this.playerUuidsBuilder_.dispose();
                    this.playerUuidsBuilder_ = null;
                    this.playerUuids_ = loadTabLogosRequest.playerUuids_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.playerUuidsBuilder_ = alwaysUseFieldBuilders ? this.getPlayerUuidsFieldBuilder() : null;
                } else {
                    this.playerUuidsBuilder_.addAllMessages(loadTabLogosRequest.playerUuids_);
                }
            }
            this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeUnknownFields(loadTabLogosRequest.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            Uuid uuid = codedInputStream.readMessage(Uuid.parser(), extensionRegistryLite);
                            if (this.playerUuidsBuilder_ == null) {
                                this.ensurePlayerUuidsIsMutable();
                                this.playerUuids_.add(uuid);
                                continue block9;
                            }
                            this.playerUuidsBuilder_.addMessage(uuid);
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

        private void ensurePlayerUuidsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.playerUuids_ = new ArrayList<Uuid>(this.playerUuids_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<Uuid> getPlayerUuidsList() {
            if (this.playerUuidsBuilder_ == null) {
                return Collections.unmodifiableList(this.playerUuids_);
            }
            return this.playerUuidsBuilder_.getMessageList();
        }

        @Override
        public int getPlayerUuidsCount() {
            if (this.playerUuidsBuilder_ == null) {
                return this.playerUuids_.size();
            }
            return this.playerUuidsBuilder_.getCount();
        }

        @Override
        public Uuid getPlayerUuids(int n) {
            if (this.playerUuidsBuilder_ == null) {
                return this.playerUuids_.get(n);
            }
            return this.playerUuidsBuilder_.getMessage(n);
        }

        public Builder setPlayerUuids(int n, Uuid uuid) {
            if (this.playerUuidsBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.ensurePlayerUuidsIsMutable();
                this.playerUuids_.set(n, uuid);
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.setMessage(n, uuid);
            }
            return this;
        }

        public Builder setPlayerUuids(int n, Uuid.Builder builder) {
            if (this.playerUuidsBuilder_ == null) {
                this.ensurePlayerUuidsIsMutable();
                this.playerUuids_.set(n, builder.build());
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.setMessage(n, builder.build());
            }
            return this;
        }

        public Builder addPlayerUuids(Uuid uuid) {
            if (this.playerUuidsBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.ensurePlayerUuidsIsMutable();
                this.playerUuids_.add(uuid);
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.addMessage(uuid);
            }
            return this;
        }

        public Builder addPlayerUuids(int n, Uuid uuid) {
            if (this.playerUuidsBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.ensurePlayerUuidsIsMutable();
                this.playerUuids_.add(n, uuid);
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.addMessage(n, uuid);
            }
            return this;
        }

        public Builder addPlayerUuids(Uuid.Builder builder) {
            if (this.playerUuidsBuilder_ == null) {
                this.ensurePlayerUuidsIsMutable();
                this.playerUuids_.add(builder.build());
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.addMessage(builder.build());
            }
            return this;
        }

        public Builder addPlayerUuids(int n, Uuid.Builder builder) {
            if (this.playerUuidsBuilder_ == null) {
                this.ensurePlayerUuidsIsMutable();
                this.playerUuids_.add(n, builder.build());
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.addMessage(n, builder.build());
            }
            return this;
        }

        public Builder addAllPlayerUuids(Iterable<? extends Uuid> iterable) {
            if (this.playerUuidsBuilder_ == null) {
                this.ensurePlayerUuidsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.playerUuids_);
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearPlayerUuids() {
            if (this.playerUuidsBuilder_ == null) {
                this.playerUuids_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.clear();
            }
            return this;
        }

        public Builder removePlayerUuids(int n) {
            if (this.playerUuidsBuilder_ == null) {
                this.ensurePlayerUuidsIsMutable();
                this.playerUuids_.remove(n);
                this.onChanged();
            } else {
                this.playerUuidsBuilder_.remove(n);
            }
            return this;
        }

        public Uuid.Builder getPlayerUuidsBuilder(int n) {
            return this.getPlayerUuidsFieldBuilder().getBuilder(n);
        }

        @Override
        public UuidOrBuilder getPlayerUuidsOrBuilder(int n) {
            if (this.playerUuidsBuilder_ == null) {
                return this.playerUuids_.get(n);
            }
            return this.playerUuidsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends UuidOrBuilder> getPlayerUuidsOrBuilderList() {
            if (this.playerUuidsBuilder_ != null) {
                return this.playerUuidsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.playerUuids_);
        }

        public Uuid.Builder addPlayerUuidsBuilder() {
            return this.getPlayerUuidsFieldBuilder().addBuilder(Uuid.getDefaultInstance());
        }

        public Uuid.Builder addPlayerUuidsBuilder(int n) {
            return this.getPlayerUuidsFieldBuilder().addBuilder(n, Uuid.getDefaultInstance());
        }

        public List<Uuid.Builder> getPlayerUuidsBuilderList() {
            return this.getPlayerUuidsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getPlayerUuidsFieldBuilder() {
            if (this.playerUuidsBuilder_ == null) {
                this.playerUuidsBuilder_ = new RepeatedFieldBuilderV3(this.playerUuids_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.playerUuids_ = null;
            }
            return this.playerUuidsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoadTabLogosRequest$Builder_clone();
        }
    }
}

