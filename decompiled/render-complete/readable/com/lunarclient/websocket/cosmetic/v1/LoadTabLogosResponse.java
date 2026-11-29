/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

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
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.LoadTabLogosResponseOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.ServiceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LoadTabLogosResponse
extends GeneratedMessageV3
implements LoadTabLogosResponseOrBuilder {
    final private static long serialVersionUID = 0L;
    final public static int TAB_LOGOS_FIELD_NUMBER = 1;
    private List<TabLogo> tabLogos_;
    private byte memoizedIsInitialized = -1;
    final private static LoadTabLogosResponse DEFAULT_INSTANCE = new LoadTabLogosResponse();
    final private static Parser<LoadTabLogosResponse> PARSER = new AbstractParser<LoadTabLogosResponse>(){

        @Override
        public LoadTabLogosResponse com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LoadTabLogosResponse.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private LoadTabLogosResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LoadTabLogosResponse() {
        super();
        this.tabLogos_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LoadTabLogosResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoadTabLogosResponse.class, Builder.class);
    }

    @Override
    public List<TabLogo> getTabLogosList() {
        return this.tabLogos_;
    }

    @Override
    public List<? extends TabLogoOrBuilder> getTabLogosOrBuilderList() {
        return this.tabLogos_;
    }

    @Override
    public int getTabLogosCount() {
        return this.tabLogos_.size();
    }

    @Override
    public TabLogo getTabLogos(int n) {
        return this.tabLogos_.get(n);
    }

    @Override
    public TabLogoOrBuilder getTabLogosOrBuilder(int n) {
        return this.tabLogos_.get(n);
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
        for (int i = 0; i < this.tabLogos_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.tabLogos_.get(i));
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
        for (int i = 0; i < this.tabLogos_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.tabLogos_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoadTabLogosResponse)) {
            return super.equals(object);
        }
        LoadTabLogosResponse loadTabLogosResponse = (LoadTabLogosResponse)object;
        if (!this.getTabLogosList().equals(loadTabLogosResponse.getTabLogosList())) {
            return false;
        }
        return this.getUnknownFields().equals(loadTabLogosResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + LoadTabLogosResponse.getDescriptor().hashCode();
        if (this.getTabLogosCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getTabLogosList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static LoadTabLogosResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LoadTabLogosResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LoadTabLogosResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LoadTabLogosResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LoadTabLogosResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static LoadTabLogosResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static LoadTabLogosResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LoadTabLogosResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoadTabLogosResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LoadTabLogosResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoadTabLogosResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LoadTabLogosResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_newBuilderForType() {
        return LoadTabLogosResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(LoadTabLogosResponse loadTabLogosResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_toBuilder().mergeFrom(loadTabLogosResponse);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static LoadTabLogosResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<LoadTabLogosResponse> parser() {
        return PARSER;
    }

    public Parser<LoadTabLogosResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public LoadTabLogosResponse com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LoadTabLogosResponseOrBuilder {
        private int bitField0_;
        private List<TabLogo> tabLogos_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<TabLogo, TabLogo.Builder, TabLogoOrBuilder> tabLogosBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoadTabLogosResponse.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.tabLogosBuilder_ == null) {
                this.tabLogos_ = Collections.emptyList();
            } else {
                this.tabLogos_ = null;
                this.tabLogosBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_descriptor;
        }

        @Override
        public LoadTabLogosResponse com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_getDefaultInstanceForType() {
            return LoadTabLogosResponse.getDefaultInstance();
        }

        @Override
        public LoadTabLogosResponse com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_build() {
            LoadTabLogosResponse loadTabLogosResponse = this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial();
            if (!loadTabLogosResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(loadTabLogosResponse);
            }
            return loadTabLogosResponse;
        }

        @Override
        public LoadTabLogosResponse com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial() {
            LoadTabLogosResponse loadTabLogosResponse = new LoadTabLogosResponse(this);
            this.buildPartialRepeatedFields(loadTabLogosResponse);
            if (this.bitField0_ != 0) {
                this.buildPartial0(loadTabLogosResponse);
            }
            this.onBuilt();
            return loadTabLogosResponse;
        }

        private void buildPartialRepeatedFields(LoadTabLogosResponse loadTabLogosResponse) {
            if (this.tabLogosBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.tabLogos_ = Collections.unmodifiableList(this.tabLogos_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                loadTabLogosResponse.tabLogos_ = this.tabLogos_;
            } else {
                loadTabLogosResponse.tabLogos_ = this.tabLogosBuilder_.build();
            }
        }

        private void buildPartial0(LoadTabLogosResponse loadTabLogosResponse) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(Message message) {
            if (message instanceof LoadTabLogosResponse) {
                return this.mergeFrom((LoadTabLogosResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(LoadTabLogosResponse loadTabLogosResponse) {
            if (loadTabLogosResponse == LoadTabLogosResponse.getDefaultInstance()) {
                return this;
            }
            if (this.tabLogosBuilder_ == null) {
                if (!loadTabLogosResponse.tabLogos_.isEmpty()) {
                    if (this.tabLogos_.isEmpty()) {
                        this.tabLogos_ = loadTabLogosResponse.tabLogos_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureTabLogosIsMutable();
                        this.tabLogos_.addAll(loadTabLogosResponse.tabLogos_);
                    }
                    this.onChanged();
                }
            } else if (!loadTabLogosResponse.tabLogos_.isEmpty()) {
                if (this.tabLogosBuilder_.isEmpty()) {
                    this.tabLogosBuilder_.dispose();
                    this.tabLogosBuilder_ = null;
                    this.tabLogos_ = loadTabLogosResponse.tabLogos_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.tabLogosBuilder_ = alwaysUseFieldBuilders ? this.getTabLogosFieldBuilder() : null;
                } else {
                    this.tabLogosBuilder_.addAllMessages(loadTabLogosResponse.tabLogos_);
                }
            }
            this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeUnknownFields(loadTabLogosResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            TabLogo tabLogo = codedInputStream.readMessage(TabLogo.parser(), extensionRegistryLite);
                            if (this.tabLogosBuilder_ == null) {
                                this.ensureTabLogosIsMutable();
                                this.tabLogos_.add(tabLogo);
                                continue block9;
                            }
                            this.tabLogosBuilder_.addMessage(tabLogo);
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

        private void ensureTabLogosIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.tabLogos_ = new ArrayList<TabLogo>(this.tabLogos_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<TabLogo> getTabLogosList() {
            if (this.tabLogosBuilder_ == null) {
                return Collections.unmodifiableList(this.tabLogos_);
            }
            return this.tabLogosBuilder_.getMessageList();
        }

        @Override
        public int getTabLogosCount() {
            if (this.tabLogosBuilder_ == null) {
                return this.tabLogos_.size();
            }
            return this.tabLogosBuilder_.getCount();
        }

        @Override
        public TabLogo getTabLogos(int n) {
            if (this.tabLogosBuilder_ == null) {
                return this.tabLogos_.get(n);
            }
            return this.tabLogosBuilder_.getMessage(n);
        }

        public Builder setTabLogos(int n, TabLogo tabLogo) {
            if (this.tabLogosBuilder_ == null) {
                if (tabLogo == null) {
                    throw new NullPointerException();
                }
                this.ensureTabLogosIsMutable();
                this.tabLogos_.set(n, tabLogo);
                this.onChanged();
            } else {
                this.tabLogosBuilder_.setMessage(n, tabLogo);
            }
            return this;
        }

        public Builder setTabLogos(int n, TabLogo.Builder builder) {
            if (this.tabLogosBuilder_ == null) {
                this.ensureTabLogosIsMutable();
                this.tabLogos_.set(n, builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build());
                this.onChanged();
            } else {
                this.tabLogosBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build());
            }
            return this;
        }

        public Builder addTabLogos(TabLogo tabLogo) {
            if (this.tabLogosBuilder_ == null) {
                if (tabLogo == null) {
                    throw new NullPointerException();
                }
                this.ensureTabLogosIsMutable();
                this.tabLogos_.add(tabLogo);
                this.onChanged();
            } else {
                this.tabLogosBuilder_.addMessage(tabLogo);
            }
            return this;
        }

        public Builder addTabLogos(int n, TabLogo tabLogo) {
            if (this.tabLogosBuilder_ == null) {
                if (tabLogo == null) {
                    throw new NullPointerException();
                }
                this.ensureTabLogosIsMutable();
                this.tabLogos_.add(n, tabLogo);
                this.onChanged();
            } else {
                this.tabLogosBuilder_.addMessage(n, tabLogo);
            }
            return this;
        }

        public Builder addTabLogos(TabLogo.Builder builder) {
            if (this.tabLogosBuilder_ == null) {
                this.ensureTabLogosIsMutable();
                this.tabLogos_.add(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build());
                this.onChanged();
            } else {
                this.tabLogosBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build());
            }
            return this;
        }

        public Builder addTabLogos(int n, TabLogo.Builder builder) {
            if (this.tabLogosBuilder_ == null) {
                this.ensureTabLogosIsMutable();
                this.tabLogos_.add(n, builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build());
                this.onChanged();
            } else {
                this.tabLogosBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build());
            }
            return this;
        }

        public Builder addAllTabLogos(Iterable<? extends TabLogo> iterable) {
            if (this.tabLogosBuilder_ == null) {
                this.ensureTabLogosIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.tabLogos_);
                this.onChanged();
            } else {
                this.tabLogosBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearTabLogos() {
            if (this.tabLogosBuilder_ == null) {
                this.tabLogos_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.tabLogosBuilder_.clear();
            }
            return this;
        }

        public Builder removeTabLogos(int n) {
            if (this.tabLogosBuilder_ == null) {
                this.ensureTabLogosIsMutable();
                this.tabLogos_.remove(n);
                this.onChanged();
            } else {
                this.tabLogosBuilder_.remove(n);
            }
            return this;
        }

        public TabLogo.Builder getTabLogosBuilder(int n) {
            return this.getTabLogosFieldBuilder().getBuilder(n);
        }

        @Override
        public TabLogoOrBuilder getTabLogosOrBuilder(int n) {
            if (this.tabLogosBuilder_ == null) {
                return this.tabLogos_.get(n);
            }
            return this.tabLogosBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends TabLogoOrBuilder> getTabLogosOrBuilderList() {
            if (this.tabLogosBuilder_ != null) {
                return this.tabLogosBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.tabLogos_);
        }

        public TabLogo.Builder addTabLogosBuilder() {
            return this.getTabLogosFieldBuilder().addBuilder(TabLogo.getDefaultInstance());
        }

        public TabLogo.Builder addTabLogosBuilder(int n) {
            return this.getTabLogosFieldBuilder().addBuilder(n, TabLogo.getDefaultInstance());
        }

        public List<TabLogo.Builder> getTabLogosBuilderList() {
            return this.getTabLogosFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<TabLogo, TabLogo.Builder, TabLogoOrBuilder> getTabLogosFieldBuilder() {
            if (this.tabLogosBuilder_ == null) {
                this.tabLogosBuilder_ = new RepeatedFieldBuilderV3(this.tabLogos_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.tabLogos_ = null;
            }
            return this.tabLogosBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$Builder_clone();
        }
    }

    public static final class TabLogo
    extends GeneratedMessageV3
    implements TabLogoOrBuilder {
        final private static long serialVersionUID = 0L;
        private int bitField0_;
        final public static int PLAYER_UUID_FIELD_NUMBER = 1;
        private Uuid playerUuid_;
        final public static int LOGO_COLOR_FIELD_NUMBER = 2;
        private Color logoColor_;
        final public static int PLUS_COLOR_FIELD_NUMBER = 3;
        private Color plusColor_;
        final public static int BADGE_ID_FIELD_NUMBER = 4;
        private int badgeId_ = 0;
        private byte memoizedIsInitialized = -1;
        final private static TabLogo DEFAULT_INSTANCE = new TabLogo();
        final private static Parser<TabLogo> PARSER = new AbstractParser<TabLogo>(){

            @Override
            public TabLogo com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Builder builder = TabLogo.newBuilder();
                try {
                    builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
                }
                catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                    throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial());
                }
                catch (UninitializedMessageException uninitializedMessageException) {
                    throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial());
                }
                catch (IOException iOException) {
                    throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial());
                }
                return builder.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial();
            }

            @Override
            public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_parsePartialFrom(codedInputStream, extensionRegistryLite);
            }
        };

        private TabLogo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private TabLogo() {
            super();
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new TabLogo();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_TabLogo_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_TabLogo_fieldAccessorTable.ensureFieldAccessorsInitialized(TabLogo.class, Builder.class);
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
        public boolean hasLogoColor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Color getLogoColor() {
            return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
        }

        @Override
        public ColorOrBuilder getLogoColorOrBuilder() {
            return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
        }

        @Override
        public boolean hasPlusColor() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Color getPlusColor() {
            return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
        }

        @Override
        public ColorOrBuilder getPlusColorOrBuilder() {
            return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
        }

        @Override
        public int getBadgeId() {
            return this.badgeId_;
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
            if ((this.bitField0_ & 2) != 0) {
                codedOutputStream.writeMessage(2, this.getLogoColor());
            }
            if ((this.bitField0_ & 4) != 0) {
                codedOutputStream.writeMessage(3, this.getPlusColor());
            }
            if (this.badgeId_ != 0) {
                codedOutputStream.writeInt32(4, this.badgeId_);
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
            if ((this.bitField0_ & 2) != 0) {
                n += CodedOutputStream.computeMessageSize(2, this.getLogoColor());
            }
            if ((this.bitField0_ & 4) != 0) {
                n += CodedOutputStream.computeMessageSize(3, this.getPlusColor());
            }
            if (this.badgeId_ != 0) {
                n += CodedOutputStream.computeInt32Size(4, this.badgeId_);
            }
            this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
            return n;
        }

        @Override
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof TabLogo)) {
                return super.equals(object);
            }
            TabLogo tabLogo = (TabLogo)object;
            if (this.hasPlayerUuid() != tabLogo.hasPlayerUuid()) {
                return false;
            }
            if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(tabLogo.getPlayerUuid())) {
                return false;
            }
            if (this.hasLogoColor() != tabLogo.hasLogoColor()) {
                return false;
            }
            if (this.hasLogoColor() && !this.getLogoColor().equals(tabLogo.getLogoColor())) {
                return false;
            }
            if (this.hasPlusColor() != tabLogo.hasPlusColor()) {
                return false;
            }
            if (this.hasPlusColor() && !this.getPlusColor().equals(tabLogo.getPlusColor())) {
                return false;
            }
            if (this.getBadgeId() != tabLogo.getBadgeId()) {
                return false;
            }
            return this.getUnknownFields().equals(tabLogo.getUnknownFields());
        }

        @Override
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int n = 41;
            n = 19 * n + TabLogo.getDescriptor().hashCode();
            if (this.hasPlayerUuid()) {
                n = 37 * n + 1;
                n = 53 * n + this.getPlayerUuid().hashCode();
            }
            if (this.hasLogoColor()) {
                n = 37 * n + 2;
                n = 53 * n + this.getLogoColor().hashCode();
            }
            if (this.hasPlusColor()) {
                n = 37 * n + 3;
                n = 53 * n + this.getPlusColor().hashCode();
            }
            n = 37 * n + 4;
            n = 53 * n + this.getBadgeId();
            this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
            return n;
        }

        public static TabLogo parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static TabLogo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static TabLogo parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static TabLogo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static TabLogo parseFrom(byte[] byArray) {
            return PARSER.parseFrom(byArray);
        }

        public static TabLogo parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byArray, extensionRegistryLite);
        }

        public static TabLogo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static TabLogo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TabLogo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static TabLogo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TabLogo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static TabLogo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_newBuilderForType() {
            return TabLogo.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_toBuilder();
        }

        public static Builder newBuilder(TabLogo tabLogo) {
            return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_toBuilder().mergeFrom(tabLogo);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            Builder builder = new Builder(builderParent);
            return builder;
        }

        public static TabLogo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<TabLogo> parser() {
            return PARSER;
        }

        public Parser<TabLogo> getParserForType() {
            return PARSER;
        }

        @Override
        public TabLogo com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override
        protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_newBuilderForType(builderParent);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_toBuilder();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_newBuilderForType();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_toBuilder();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_newBuilderForType();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_getDefaultInstanceForType();
        }

        static {
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements TabLogoOrBuilder {
            private int bitField0_;
            private Uuid playerUuid_;
            private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
            private Color logoColor_;
            private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> logoColorBuilder_;
            private Color plusColor_;
            private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> plusColorBuilder_;
            private int badgeId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_TabLogo_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_TabLogo_fieldAccessorTable.ensureFieldAccessorsInitialized(TabLogo.class, Builder.class);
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
                    this.getLogoColorFieldBuilder();
                    this.getPlusColorFieldBuilder();
                }
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clear() {
                super.clear();
                this.bitField0_ = 0;
                this.playerUuid_ = null;
                if (this.playerUuidBuilder_ != null) {
                    this.playerUuidBuilder_.dispose();
                    this.playerUuidBuilder_ = null;
                }
                this.logoColor_ = null;
                if (this.logoColorBuilder_ != null) {
                    this.logoColorBuilder_.dispose();
                    this.logoColorBuilder_ = null;
                }
                this.plusColor_ = null;
                if (this.plusColorBuilder_ != null) {
                    this.plusColorBuilder_.dispose();
                    this.plusColorBuilder_ = null;
                }
                this.badgeId_ = 0;
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse_TabLogo_descriptor;
            }

            @Override
            public TabLogo com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_getDefaultInstanceForType() {
                return TabLogo.getDefaultInstance();
            }

            @Override
            public TabLogo com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build() {
                TabLogo tabLogo = this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial();
                if (!tabLogo.isInitialized()) {
                    throw Builder.newUninitializedMessageException(tabLogo);
                }
                return tabLogo;
            }

            @Override
            public TabLogo com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial() {
                TabLogo tabLogo = new TabLogo(this);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(tabLogo);
                }
                this.onBuilt();
                return tabLogo;
            }

            private void buildPartial0(TabLogo tabLogo) {
                int n = this.bitField0_;
                int n2 = 0;
                if ((n & 1) != 0) {
                    tabLogo.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                    n2 |= 1;
                }
                if ((n & 2) != 0) {
                    tabLogo.logoColor_ = this.logoColorBuilder_ == null ? this.logoColor_ : this.logoColorBuilder_.build();
                    n2 |= 2;
                }
                if ((n & 4) != 0) {
                    tabLogo.plusColor_ = this.plusColorBuilder_ == null ? this.plusColor_ : this.plusColorBuilder_.build();
                    n2 |= 4;
                }
                if ((n & 8) != 0) {
                    tabLogo.badgeId_ = this.badgeId_;
                }
                TabLogo tabLogo2 = tabLogo;
                tabLogo2.bitField0_ = tabLogo2.bitField0_ | n2;
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clone() {
                return (Builder)super.clone();
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return (Builder)super.setField(fieldDescriptor, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder)super.clearField(fieldDescriptor);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder)super.clearOneof(oneofDescriptor);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return (Builder)super.addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(Message message) {
                if (message instanceof TabLogo) {
                    return this.mergeFrom((TabLogo)message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(TabLogo tabLogo) {
                if (tabLogo == TabLogo.getDefaultInstance()) {
                    return this;
                }
                if (tabLogo.hasPlayerUuid()) {
                    this.mergePlayerUuid(tabLogo.getPlayerUuid());
                }
                if (tabLogo.hasLogoColor()) {
                    this.mergeLogoColor(tabLogo.getLogoColor());
                }
                if (tabLogo.hasPlusColor()) {
                    this.mergePlusColor(tabLogo.getPlusColor());
                }
                if (tabLogo.getBadgeId() != 0) {
                    this.setBadgeId(tabLogo.getBadgeId());
                }
                this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeUnknownFields(tabLogo.getUnknownFields());
                this.onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                codedInputStream.readMessage(this.getLogoColorFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 2;
                                continue block12;
                            }
                            case 26: {
                                codedInputStream.readMessage(this.getPlusColorFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 4;
                                continue block12;
                            }
                            case 32: {
                                this.badgeId_ = codedInputStream.readInt32();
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
            public boolean hasLogoColor() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override
            public Color getLogoColor() {
                if (this.logoColorBuilder_ == null) {
                    return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
                }
                return this.logoColorBuilder_.getMessage();
            }

            public Builder setLogoColor(Color color) {
                if (this.logoColorBuilder_ == null) {
                    if (color == null) {
                        throw new NullPointerException();
                    }
                    this.logoColor_ = color;
                } else {
                    this.logoColorBuilder_.setMessage(color);
                }
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder setLogoColor(Color.Builder builder) {
                if (this.logoColorBuilder_ == null) {
                    this.logoColor_ = builder.build();
                } else {
                    this.logoColorBuilder_.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder mergeLogoColor(Color color) {
                if (this.logoColorBuilder_ == null) {
                    if ((this.bitField0_ & 2) != 0 && this.logoColor_ != null && this.logoColor_ != Color.getDefaultInstance()) {
                        this.getLogoColorBuilder().mergeFrom(color);
                    } else {
                        this.logoColor_ = color;
                    }
                } else {
                    this.logoColorBuilder_.mergeFrom(color);
                }
                if (this.logoColor_ != null) {
                    this.bitField0_ |= 2;
                    this.onChanged();
                }
                return this;
            }

            public Builder clearLogoColor() {
                this.bitField0_ &= 0xFFFFFFFD;
                this.logoColor_ = null;
                if (this.logoColorBuilder_ != null) {
                    this.logoColorBuilder_.dispose();
                    this.logoColorBuilder_ = null;
                }
                this.onChanged();
                return this;
            }

            public Color.Builder getLogoColorBuilder() {
                this.bitField0_ |= 2;
                this.onChanged();
                return this.getLogoColorFieldBuilder().getBuilder();
            }

            @Override
            public ColorOrBuilder getLogoColorOrBuilder() {
                if (this.logoColorBuilder_ != null) {
                    return this.logoColorBuilder_.getMessageOrBuilder();
                }
                return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
            }

            private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getLogoColorFieldBuilder() {
                if (this.logoColorBuilder_ == null) {
                    this.logoColorBuilder_ = new SingleFieldBuilderV3(this.getLogoColor(), this.getParentForChildren(), this.isClean());
                    this.logoColor_ = null;
                }
                return this.logoColorBuilder_;
            }

            @Override
            public boolean hasPlusColor() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override
            public Color getPlusColor() {
                if (this.plusColorBuilder_ == null) {
                    return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
                }
                return this.plusColorBuilder_.getMessage();
            }

            public Builder setPlusColor(Color color) {
                if (this.plusColorBuilder_ == null) {
                    if (color == null) {
                        throw new NullPointerException();
                    }
                    this.plusColor_ = color;
                } else {
                    this.plusColorBuilder_.setMessage(color);
                }
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            public Builder setPlusColor(Color.Builder builder) {
                if (this.plusColorBuilder_ == null) {
                    this.plusColor_ = builder.build();
                } else {
                    this.plusColorBuilder_.setMessage(builder.build());
                }
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            public Builder mergePlusColor(Color color) {
                if (this.plusColorBuilder_ == null) {
                    if ((this.bitField0_ & 4) != 0 && this.plusColor_ != null && this.plusColor_ != Color.getDefaultInstance()) {
                        this.getPlusColorBuilder().mergeFrom(color);
                    } else {
                        this.plusColor_ = color;
                    }
                } else {
                    this.plusColorBuilder_.mergeFrom(color);
                }
                if (this.plusColor_ != null) {
                    this.bitField0_ |= 4;
                    this.onChanged();
                }
                return this;
            }

            public Builder clearPlusColor() {
                this.bitField0_ &= 0xFFFFFFFB;
                this.plusColor_ = null;
                if (this.plusColorBuilder_ != null) {
                    this.plusColorBuilder_.dispose();
                    this.plusColorBuilder_ = null;
                }
                this.onChanged();
                return this;
            }

            public Color.Builder getPlusColorBuilder() {
                this.bitField0_ |= 4;
                this.onChanged();
                return this.getPlusColorFieldBuilder().getBuilder();
            }

            @Override
            public ColorOrBuilder getPlusColorOrBuilder() {
                if (this.plusColorBuilder_ != null) {
                    return this.plusColorBuilder_.getMessageOrBuilder();
                }
                return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
            }

            private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getPlusColorFieldBuilder() {
                if (this.plusColorBuilder_ == null) {
                    this.plusColorBuilder_ = new SingleFieldBuilderV3(this.getPlusColor(), this.getParentForChildren(), this.isClean());
                    this.plusColor_ = null;
                }
                return this.plusColorBuilder_;
            }

            @Override
            public int getBadgeId() {
                return this.badgeId_;
            }

            public Builder setBadgeId(int n) {
                this.badgeId_ = n;
                this.bitField0_ |= 8;
                this.onChanged();
                return this;
            }

            public Builder clearBadgeId() {
                this.bitField0_ &= 0xFFFFFFF7;
                this.badgeId_ = 0;
                this.onChanged();
                return this;
            }

            @Override
            public final Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder)super.setUnknownFields(unknownFieldSet);
            }

            @Override
            public final Builder com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder)super.mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clearField(fieldDescriptor);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setField(fieldDescriptor, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clear();
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clone();
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(message);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clear();
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clone();
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setUnknownFields(unknownFieldSet);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clearField(fieldDescriptor);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_setField(fieldDescriptor, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clone();
            }

            @Override
            public Message com_google_protobuf_Message_buildPartial() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial();
            }

            @Override
            public Message com_google_protobuf_Message_build() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build();
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(message);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clear();
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clone();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_buildPartial() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_buildPartial();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_build() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_build();
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clear();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_getDefaultInstanceForType();
            }

            @Override
            public Message com_google_protobuf_Message_getDefaultInstanceForType() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo_getDefaultInstanceForType();
            }

            @Override
            public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clone();
            }

            @Override
            public Object java_lang_Object_clone() {
                return this.com_lunarclient_websocket_cosmetic_v1_LoadTabLogosResponse$TabLogo$Builder_clone();
            }
        }
    }

    public static interface TabLogoOrBuilder
    extends MessageOrBuilder {
        public boolean hasPlayerUuid();

        public Uuid getPlayerUuid();

        public UuidOrBuilder getPlayerUuidOrBuilder();

        public boolean hasLogoColor();

        public Color getLogoColor();

        public ColorOrBuilder getLogoColorOrBuilder();

        public boolean hasPlusColor();

        public Color getPlusColor();

        public ColorOrBuilder getPlusColorOrBuilder();

        public int getBadgeId();
    }
}

