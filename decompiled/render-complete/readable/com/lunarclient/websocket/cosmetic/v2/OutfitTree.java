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
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.EquipCondition;
import com.lunarclient.websocket.cosmetic.v2.EquipConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OutfitTreeOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OutfitTree
extends GeneratedMessageV3
implements OutfitTreeOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int CONDITIONAL_OUTFITS_FIELD_NUMBER = 1;
    private List<ConditionalOutfit> conditionalOutfits_;
    final public static int DEFAULT_OUTFIT_ID_FIELD_NUMBER = 2;
    private Uuid defaultOutfitId_;
    private byte memoizedIsInitialized = -1;
    final private static OutfitTree DEFAULT_INSTANCE = new OutfitTree();
    final private static Parser<OutfitTree> PARSER = new AbstractParser<OutfitTree>(){

        @Override
        public OutfitTree com_lunarclient_websocket_cosmetic_v2_OutfitTree_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OutfitTree.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OutfitTree(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OutfitTree() {
        super();
        this.conditionalOutfits_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OutfitTree();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_fieldAccessorTable.ensureFieldAccessorsInitialized(OutfitTree.class, Builder.class);
    }

    @Override
    public List<ConditionalOutfit> getConditionalOutfitsList() {
        return this.conditionalOutfits_;
    }

    @Override
    public List<? extends ConditionalOutfitOrBuilder> getConditionalOutfitsOrBuilderList() {
        return this.conditionalOutfits_;
    }

    @Override
    public int getConditionalOutfitsCount() {
        return this.conditionalOutfits_.size();
    }

    @Override
    public ConditionalOutfit getConditionalOutfits(int n) {
        return this.conditionalOutfits_.get(n);
    }

    @Override
    public ConditionalOutfitOrBuilder getConditionalOutfitsOrBuilder(int n) {
        return this.conditionalOutfits_.get(n);
    }

    @Override
    public boolean hasDefaultOutfitId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getDefaultOutfitId() {
        return this.defaultOutfitId_ == null ? Uuid.getDefaultInstance() : this.defaultOutfitId_;
    }

    @Override
    public UuidOrBuilder getDefaultOutfitIdOrBuilder() {
        return this.defaultOutfitId_ == null ? Uuid.getDefaultInstance() : this.defaultOutfitId_;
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
        for (int i = 0; i < this.conditionalOutfits_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.conditionalOutfits_.get(i));
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getDefaultOutfitId());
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
        for (int i = 0; i < this.conditionalOutfits_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.conditionalOutfits_.get(i));
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getDefaultOutfitId());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OutfitTree)) {
            return super.equals(object);
        }
        OutfitTree outfitTree = (OutfitTree)object;
        if (!this.getConditionalOutfitsList().equals(outfitTree.getConditionalOutfitsList())) {
            return false;
        }
        if (this.hasDefaultOutfitId() != outfitTree.hasDefaultOutfitId()) {
            return false;
        }
        if (this.hasDefaultOutfitId() && !this.getDefaultOutfitId().equals(outfitTree.getDefaultOutfitId())) {
            return false;
        }
        return this.getUnknownFields().equals(outfitTree.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OutfitTree.getDescriptor().hashCode();
        if (this.getConditionalOutfitsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getConditionalOutfitsList().hashCode();
        }
        if (this.hasDefaultOutfitId()) {
            n = 37 * n + 2;
            n = 53 * n + this.getDefaultOutfitId().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OutfitTree parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OutfitTree parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OutfitTree parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OutfitTree parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OutfitTree parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OutfitTree parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OutfitTree parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OutfitTree parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OutfitTree parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OutfitTree parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OutfitTree parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OutfitTree parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_newBuilderForType() {
        return OutfitTree.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_toBuilder();
    }

    public static Builder newBuilder(OutfitTree outfitTree) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_toBuilder().mergeFrom(outfitTree);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OutfitTree getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OutfitTree> parser() {
        return PARSER;
    }

    public Parser<OutfitTree> getParserForType() {
        return PARSER;
    }

    @Override
    public OutfitTree com_lunarclient_websocket_cosmetic_v2_OutfitTree_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OutfitTreeOrBuilder {
        private int bitField0_;
        private List<ConditionalOutfit> conditionalOutfits_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<ConditionalOutfit, ConditionalOutfit.Builder, ConditionalOutfitOrBuilder> conditionalOutfitsBuilder_;
        private Uuid defaultOutfitId_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> defaultOutfitIdBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_fieldAccessorTable.ensureFieldAccessorsInitialized(OutfitTree.class, Builder.class);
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
                this.getConditionalOutfitsFieldBuilder();
                this.getDefaultOutfitIdFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.conditionalOutfitsBuilder_ == null) {
                this.conditionalOutfits_ = Collections.emptyList();
            } else {
                this.conditionalOutfits_ = null;
                this.conditionalOutfitsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            this.defaultOutfitId_ = null;
            if (this.defaultOutfitIdBuilder_ != null) {
                this.defaultOutfitIdBuilder_.dispose();
                this.defaultOutfitIdBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_descriptor;
        }

        @Override
        public OutfitTree com_lunarclient_websocket_cosmetic_v2_OutfitTree_getDefaultInstanceForType() {
            return OutfitTree.getDefaultInstance();
        }

        @Override
        public OutfitTree com_lunarclient_websocket_cosmetic_v2_OutfitTree_build() {
            OutfitTree outfitTree = this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial();
            if (!outfitTree.isInitialized()) {
                throw Builder.newUninitializedMessageException(outfitTree);
            }
            return outfitTree;
        }

        @Override
        public OutfitTree com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial() {
            OutfitTree outfitTree = new OutfitTree(this);
            this.buildPartialRepeatedFields(outfitTree);
            if (this.bitField0_ != 0) {
                this.buildPartial0(outfitTree);
            }
            this.onBuilt();
            return outfitTree;
        }

        private void buildPartialRepeatedFields(OutfitTree outfitTree) {
            if (this.conditionalOutfitsBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.conditionalOutfits_ = Collections.unmodifiableList(this.conditionalOutfits_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                outfitTree.conditionalOutfits_ = this.conditionalOutfits_;
            } else {
                outfitTree.conditionalOutfits_ = this.conditionalOutfitsBuilder_.build();
            }
        }

        private void buildPartial0(OutfitTree outfitTree) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 2) != 0) {
                outfitTree.defaultOutfitId_ = this.defaultOutfitIdBuilder_ == null ? this.defaultOutfitId_ : this.defaultOutfitIdBuilder_.build();
                n2 |= 1;
            }
            OutfitTree outfitTree2 = outfitTree;
            outfitTree2.bitField0_ = outfitTree2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(Message message) {
            if (message instanceof OutfitTree) {
                return this.mergeFrom((OutfitTree)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OutfitTree outfitTree) {
            if (outfitTree == OutfitTree.getDefaultInstance()) {
                return this;
            }
            if (this.conditionalOutfitsBuilder_ == null) {
                if (!outfitTree.conditionalOutfits_.isEmpty()) {
                    if (this.conditionalOutfits_.isEmpty()) {
                        this.conditionalOutfits_ = outfitTree.conditionalOutfits_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureConditionalOutfitsIsMutable();
                        this.conditionalOutfits_.addAll(outfitTree.conditionalOutfits_);
                    }
                    this.onChanged();
                }
            } else if (!outfitTree.conditionalOutfits_.isEmpty()) {
                if (this.conditionalOutfitsBuilder_.isEmpty()) {
                    this.conditionalOutfitsBuilder_.dispose();
                    this.conditionalOutfitsBuilder_ = null;
                    this.conditionalOutfits_ = outfitTree.conditionalOutfits_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.conditionalOutfitsBuilder_ = alwaysUseFieldBuilders ? this.getConditionalOutfitsFieldBuilder() : null;
                } else {
                    this.conditionalOutfitsBuilder_.addAllMessages(outfitTree.conditionalOutfits_);
                }
            }
            if (outfitTree.hasDefaultOutfitId()) {
                this.mergeDefaultOutfitId(outfitTree.getDefaultOutfitId());
            }
            this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeUnknownFields(outfitTree.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            ConditionalOutfit conditionalOutfit = codedInputStream.readMessage(ConditionalOutfit.parser(), extensionRegistryLite);
                            if (this.conditionalOutfitsBuilder_ == null) {
                                this.ensureConditionalOutfitsIsMutable();
                                this.conditionalOutfits_.add(conditionalOutfit);
                                continue block10;
                            }
                            this.conditionalOutfitsBuilder_.addMessage(conditionalOutfit);
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getDefaultOutfitIdFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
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

        private void ensureConditionalOutfitsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.conditionalOutfits_ = new ArrayList<ConditionalOutfit>(this.conditionalOutfits_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<ConditionalOutfit> getConditionalOutfitsList() {
            if (this.conditionalOutfitsBuilder_ == null) {
                return Collections.unmodifiableList(this.conditionalOutfits_);
            }
            return this.conditionalOutfitsBuilder_.getMessageList();
        }

        @Override
        public int getConditionalOutfitsCount() {
            if (this.conditionalOutfitsBuilder_ == null) {
                return this.conditionalOutfits_.size();
            }
            return this.conditionalOutfitsBuilder_.getCount();
        }

        @Override
        public ConditionalOutfit getConditionalOutfits(int n) {
            if (this.conditionalOutfitsBuilder_ == null) {
                return this.conditionalOutfits_.get(n);
            }
            return this.conditionalOutfitsBuilder_.getMessage(n);
        }

        public Builder setConditionalOutfits(int n, ConditionalOutfit conditionalOutfit) {
            if (this.conditionalOutfitsBuilder_ == null) {
                if (conditionalOutfit == null) {
                    throw new NullPointerException();
                }
                this.ensureConditionalOutfitsIsMutable();
                this.conditionalOutfits_.set(n, conditionalOutfit);
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.setMessage(n, conditionalOutfit);
            }
            return this;
        }

        public Builder setConditionalOutfits(int n, ConditionalOutfit.Builder builder) {
            if (this.conditionalOutfitsBuilder_ == null) {
                this.ensureConditionalOutfitsIsMutable();
                this.conditionalOutfits_.set(n, builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build());
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build());
            }
            return this;
        }

        public Builder addConditionalOutfits(ConditionalOutfit conditionalOutfit) {
            if (this.conditionalOutfitsBuilder_ == null) {
                if (conditionalOutfit == null) {
                    throw new NullPointerException();
                }
                this.ensureConditionalOutfitsIsMutable();
                this.conditionalOutfits_.add(conditionalOutfit);
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.addMessage(conditionalOutfit);
            }
            return this;
        }

        public Builder addConditionalOutfits(int n, ConditionalOutfit conditionalOutfit) {
            if (this.conditionalOutfitsBuilder_ == null) {
                if (conditionalOutfit == null) {
                    throw new NullPointerException();
                }
                this.ensureConditionalOutfitsIsMutable();
                this.conditionalOutfits_.add(n, conditionalOutfit);
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.addMessage(n, conditionalOutfit);
            }
            return this;
        }

        public Builder addConditionalOutfits(ConditionalOutfit.Builder builder) {
            if (this.conditionalOutfitsBuilder_ == null) {
                this.ensureConditionalOutfitsIsMutable();
                this.conditionalOutfits_.add(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build());
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build());
            }
            return this;
        }

        public Builder addConditionalOutfits(int n, ConditionalOutfit.Builder builder) {
            if (this.conditionalOutfitsBuilder_ == null) {
                this.ensureConditionalOutfitsIsMutable();
                this.conditionalOutfits_.add(n, builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build());
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build());
            }
            return this;
        }

        public Builder addAllConditionalOutfits(Iterable<? extends ConditionalOutfit> iterable) {
            if (this.conditionalOutfitsBuilder_ == null) {
                this.ensureConditionalOutfitsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.conditionalOutfits_);
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearConditionalOutfits() {
            if (this.conditionalOutfitsBuilder_ == null) {
                this.conditionalOutfits_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.clear();
            }
            return this;
        }

        public Builder removeConditionalOutfits(int n) {
            if (this.conditionalOutfitsBuilder_ == null) {
                this.ensureConditionalOutfitsIsMutable();
                this.conditionalOutfits_.remove(n);
                this.onChanged();
            } else {
                this.conditionalOutfitsBuilder_.remove(n);
            }
            return this;
        }

        public ConditionalOutfit.Builder getConditionalOutfitsBuilder(int n) {
            return this.getConditionalOutfitsFieldBuilder().getBuilder(n);
        }

        @Override
        public ConditionalOutfitOrBuilder getConditionalOutfitsOrBuilder(int n) {
            if (this.conditionalOutfitsBuilder_ == null) {
                return this.conditionalOutfits_.get(n);
            }
            return this.conditionalOutfitsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ConditionalOutfitOrBuilder> getConditionalOutfitsOrBuilderList() {
            if (this.conditionalOutfitsBuilder_ != null) {
                return this.conditionalOutfitsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.conditionalOutfits_);
        }

        public ConditionalOutfit.Builder addConditionalOutfitsBuilder() {
            return this.getConditionalOutfitsFieldBuilder().addBuilder(ConditionalOutfit.getDefaultInstance());
        }

        public ConditionalOutfit.Builder addConditionalOutfitsBuilder(int n) {
            return this.getConditionalOutfitsFieldBuilder().addBuilder(n, ConditionalOutfit.getDefaultInstance());
        }

        public List<ConditionalOutfit.Builder> getConditionalOutfitsBuilderList() {
            return this.getConditionalOutfitsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<ConditionalOutfit, ConditionalOutfit.Builder, ConditionalOutfitOrBuilder> getConditionalOutfitsFieldBuilder() {
            if (this.conditionalOutfitsBuilder_ == null) {
                this.conditionalOutfitsBuilder_ = new RepeatedFieldBuilderV3(this.conditionalOutfits_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.conditionalOutfits_ = null;
            }
            return this.conditionalOutfitsBuilder_;
        }

        @Override
        public boolean hasDefaultOutfitId() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Uuid getDefaultOutfitId() {
            if (this.defaultOutfitIdBuilder_ == null) {
                return this.defaultOutfitId_ == null ? Uuid.getDefaultInstance() : this.defaultOutfitId_;
            }
            return this.defaultOutfitIdBuilder_.getMessage();
        }

        public Builder setDefaultOutfitId(Uuid uuid) {
            if (this.defaultOutfitIdBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.defaultOutfitId_ = uuid;
            } else {
                this.defaultOutfitIdBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setDefaultOutfitId(Uuid.Builder builder) {
            if (this.defaultOutfitIdBuilder_ == null) {
                this.defaultOutfitId_ = builder.build();
            } else {
                this.defaultOutfitIdBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeDefaultOutfitId(Uuid uuid) {
            if (this.defaultOutfitIdBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.defaultOutfitId_ != null && this.defaultOutfitId_ != Uuid.getDefaultInstance()) {
                    this.getDefaultOutfitIdBuilder().mergeFrom(uuid);
                } else {
                    this.defaultOutfitId_ = uuid;
                }
            } else {
                this.defaultOutfitIdBuilder_.mergeFrom(uuid);
            }
            if (this.defaultOutfitId_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearDefaultOutfitId() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.defaultOutfitId_ = null;
            if (this.defaultOutfitIdBuilder_ != null) {
                this.defaultOutfitIdBuilder_.dispose();
                this.defaultOutfitIdBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getDefaultOutfitIdBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getDefaultOutfitIdFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getDefaultOutfitIdOrBuilder() {
            if (this.defaultOutfitIdBuilder_ != null) {
                return this.defaultOutfitIdBuilder_.getMessageOrBuilder();
            }
            return this.defaultOutfitId_ == null ? Uuid.getDefaultInstance() : this.defaultOutfitId_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getDefaultOutfitIdFieldBuilder() {
            if (this.defaultOutfitIdBuilder_ == null) {
                this.defaultOutfitIdBuilder_ = new SingleFieldBuilderV3(this.getDefaultOutfitId(), this.getParentForChildren(), this.isClean());
                this.defaultOutfitId_ = null;
            }
            return this.defaultOutfitIdBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$Builder_clone();
        }
    }

    public static final class ConditionalOutfit
    extends GeneratedMessageV3
    implements ConditionalOutfitOrBuilder {
        final private static long serialVersionUID = 0L;
        private int bitField0_;
        final public static int EQUIP_CONDITION_FIELD_NUMBER = 1;
        private EquipCondition equipCondition_;
        final public static int OUTFIT_ID_FIELD_NUMBER = 2;
        private Uuid outfitId_;
        private byte memoizedIsInitialized = -1;
        final private static ConditionalOutfit DEFAULT_INSTANCE = new ConditionalOutfit();
        final private static Parser<ConditionalOutfit> PARSER = new AbstractParser<ConditionalOutfit>(){

            @Override
            public ConditionalOutfit com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Builder builder = ConditionalOutfit.newBuilder();
                try {
                    builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
                }
                catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                    throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial());
                }
                catch (UninitializedMessageException uninitializedMessageException) {
                    throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial());
                }
                catch (IOException iOException) {
                    throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial());
                }
                return builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial();
            }

            @Override
            public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_parsePartialFrom(codedInputStream, extensionRegistryLite);
            }
        };

        private ConditionalOutfit(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private ConditionalOutfit() {
            super();
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ConditionalOutfit();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_ConditionalOutfit_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_ConditionalOutfit_fieldAccessorTable.ensureFieldAccessorsInitialized(ConditionalOutfit.class, Builder.class);
        }

        @Override
        public boolean hasEquipCondition() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public EquipCondition getEquipCondition() {
            return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
        }

        @Override
        public EquipConditionOrBuilder getEquipConditionOrBuilder() {
            return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
        }

        @Override
        public boolean hasOutfitId() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Uuid getOutfitId() {
            return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
        }

        @Override
        public UuidOrBuilder getOutfitIdOrBuilder() {
            return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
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
                codedOutputStream.writeMessage(1, this.getEquipCondition());
            }
            if ((this.bitField0_ & 2) != 0) {
                codedOutputStream.writeMessage(2, this.getOutfitId());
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
                n += CodedOutputStream.computeMessageSize(1, this.getEquipCondition());
            }
            if ((this.bitField0_ & 2) != 0) {
                n += CodedOutputStream.computeMessageSize(2, this.getOutfitId());
            }
            this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
            return n;
        }

        @Override
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ConditionalOutfit)) {
                return super.equals(object);
            }
            ConditionalOutfit conditionalOutfit = (ConditionalOutfit)object;
            if (this.hasEquipCondition() != conditionalOutfit.hasEquipCondition()) {
                return false;
            }
            if (this.hasEquipCondition() && !this.getEquipCondition().equals(conditionalOutfit.getEquipCondition())) {
                return false;
            }
            if (this.hasOutfitId() != conditionalOutfit.hasOutfitId()) {
                return false;
            }
            if (this.hasOutfitId() && !this.getOutfitId().equals(conditionalOutfit.getOutfitId())) {
                return false;
            }
            return this.getUnknownFields().equals(conditionalOutfit.getUnknownFields());
        }

        @Override
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int n = 41;
            n = 19 * n + ConditionalOutfit.getDescriptor().hashCode();
            if (this.hasEquipCondition()) {
                n = 37 * n + 1;
                n = 53 * n + this.getEquipCondition().hashCode();
            }
            if (this.hasOutfitId()) {
                n = 37 * n + 2;
                n = 53 * n + this.getOutfitId().hashCode();
            }
            this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
            return n;
        }

        public static ConditionalOutfit parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static ConditionalOutfit parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ConditionalOutfit parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static ConditionalOutfit parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ConditionalOutfit parseFrom(byte[] byArray) {
            return PARSER.parseFrom(byArray);
        }

        public static ConditionalOutfit parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byArray, extensionRegistryLite);
        }

        public static ConditionalOutfit parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ConditionalOutfit parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ConditionalOutfit parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ConditionalOutfit parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ConditionalOutfit parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ConditionalOutfit parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_newBuilderForType() {
            return ConditionalOutfit.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_toBuilder();
        }

        public static Builder newBuilder(ConditionalOutfit conditionalOutfit) {
            return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_toBuilder().mergeFrom(conditionalOutfit);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            Builder builder = new Builder(builderParent);
            return builder;
        }

        public static ConditionalOutfit getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ConditionalOutfit> parser() {
            return PARSER;
        }

        public Parser<ConditionalOutfit> getParserForType() {
            return PARSER;
        }

        @Override
        public ConditionalOutfit com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override
        protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_newBuilderForType(builderParent);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_toBuilder();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_newBuilderForType();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_toBuilder();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_newBuilderForType();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_getDefaultInstanceForType();
        }

        static {
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements ConditionalOutfitOrBuilder {
            private int bitField0_;
            private EquipCondition equipCondition_;
            private SingleFieldBuilderV3<EquipCondition, EquipCondition.Builder, EquipConditionOrBuilder> equipConditionBuilder_;
            private Uuid outfitId_;
            private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> outfitIdBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_ConditionalOutfit_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_ConditionalOutfit_fieldAccessorTable.ensureFieldAccessorsInitialized(ConditionalOutfit.class, Builder.class);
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
                    this.getEquipConditionFieldBuilder();
                    this.getOutfitIdFieldBuilder();
                }
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clear() {
                super.clear();
                this.bitField0_ = 0;
                this.equipCondition_ = null;
                if (this.equipConditionBuilder_ != null) {
                    this.equipConditionBuilder_.dispose();
                    this.equipConditionBuilder_ = null;
                }
                this.outfitId_ = null;
                if (this.outfitIdBuilder_ != null) {
                    this.outfitIdBuilder_.dispose();
                    this.outfitIdBuilder_ = null;
                }
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OutfitTree_ConditionalOutfit_descriptor;
            }

            @Override
            public ConditionalOutfit com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_getDefaultInstanceForType() {
                return ConditionalOutfit.getDefaultInstance();
            }

            @Override
            public ConditionalOutfit com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build() {
                ConditionalOutfit conditionalOutfit = this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial();
                if (!conditionalOutfit.isInitialized()) {
                    throw Builder.newUninitializedMessageException(conditionalOutfit);
                }
                return conditionalOutfit;
            }

            @Override
            public ConditionalOutfit com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial() {
                ConditionalOutfit conditionalOutfit = new ConditionalOutfit(this);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(conditionalOutfit);
                }
                this.onBuilt();
                return conditionalOutfit;
            }

            private void buildPartial0(ConditionalOutfit conditionalOutfit) {
                int n = this.bitField0_;
                int n2 = 0;
                if ((n & 1) != 0) {
                    conditionalOutfit.equipCondition_ = this.equipConditionBuilder_ == null ? this.equipCondition_ : this.equipConditionBuilder_.build();
                    n2 |= 1;
                }
                if ((n & 2) != 0) {
                    conditionalOutfit.outfitId_ = this.outfitIdBuilder_ == null ? this.outfitId_ : this.outfitIdBuilder_.build();
                    n2 |= 2;
                }
                ConditionalOutfit conditionalOutfit2 = conditionalOutfit;
                conditionalOutfit2.bitField0_ = conditionalOutfit2.bitField0_ | n2;
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clone() {
                return (Builder)super.clone();
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return (Builder)super.setField(fieldDescriptor, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder)super.clearField(fieldDescriptor);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder)super.clearOneof(oneofDescriptor);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return (Builder)super.addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(Message message) {
                if (message instanceof ConditionalOutfit) {
                    return this.mergeFrom((ConditionalOutfit)message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ConditionalOutfit conditionalOutfit) {
                if (conditionalOutfit == ConditionalOutfit.getDefaultInstance()) {
                    return this;
                }
                if (conditionalOutfit.hasEquipCondition()) {
                    this.mergeEquipCondition(conditionalOutfit.getEquipCondition());
                }
                if (conditionalOutfit.hasOutfitId()) {
                    this.mergeOutfitId(conditionalOutfit.getOutfitId());
                }
                this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeUnknownFields(conditionalOutfit.getUnknownFields());
                this.onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                codedInputStream.readMessage(this.getEquipConditionFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 1;
                                continue block10;
                            }
                            case 18: {
                                codedInputStream.readMessage(this.getOutfitIdFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 2;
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

            @Override
            public boolean hasEquipCondition() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override
            public EquipCondition getEquipCondition() {
                if (this.equipConditionBuilder_ == null) {
                    return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
                }
                return this.equipConditionBuilder_.getMessage();
            }

            public Builder setEquipCondition(EquipCondition equipCondition) {
                if (this.equipConditionBuilder_ == null) {
                    if (equipCondition == null) {
                        throw new NullPointerException();
                    }
                    this.equipCondition_ = equipCondition;
                } else {
                    this.equipConditionBuilder_.setMessage(equipCondition);
                }
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder setEquipCondition(EquipCondition.Builder builder) {
                if (this.equipConditionBuilder_ == null) {
                    this.equipCondition_ = builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_build();
                } else {
                    this.equipConditionBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_build());
                }
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder mergeEquipCondition(EquipCondition equipCondition) {
                if (this.equipConditionBuilder_ == null) {
                    if ((this.bitField0_ & 1) != 0 && this.equipCondition_ != null && this.equipCondition_ != EquipCondition.getDefaultInstance()) {
                        this.getEquipConditionBuilder().mergeFrom(equipCondition);
                    } else {
                        this.equipCondition_ = equipCondition;
                    }
                } else {
                    this.equipConditionBuilder_.mergeFrom(equipCondition);
                }
                if (this.equipCondition_ != null) {
                    this.bitField0_ |= 1;
                    this.onChanged();
                }
                return this;
            }

            public Builder clearEquipCondition() {
                this.bitField0_ &= 0xFFFFFFFE;
                this.equipCondition_ = null;
                if (this.equipConditionBuilder_ != null) {
                    this.equipConditionBuilder_.dispose();
                    this.equipConditionBuilder_ = null;
                }
                this.onChanged();
                return this;
            }

            public EquipCondition.Builder getEquipConditionBuilder() {
                this.bitField0_ |= 1;
                this.onChanged();
                return this.getEquipConditionFieldBuilder().getBuilder();
            }

            @Override
            public EquipConditionOrBuilder getEquipConditionOrBuilder() {
                if (this.equipConditionBuilder_ != null) {
                    return this.equipConditionBuilder_.getMessageOrBuilder();
                }
                return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
            }

            private SingleFieldBuilderV3<EquipCondition, EquipCondition.Builder, EquipConditionOrBuilder> getEquipConditionFieldBuilder() {
                if (this.equipConditionBuilder_ == null) {
                    this.equipConditionBuilder_ = new SingleFieldBuilderV3(this.getEquipCondition(), this.getParentForChildren(), this.isClean());
                    this.equipCondition_ = null;
                }
                return this.equipConditionBuilder_;
            }

            @Override
            public boolean hasOutfitId() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override
            public Uuid getOutfitId() {
                if (this.outfitIdBuilder_ == null) {
                    return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
                }
                return this.outfitIdBuilder_.getMessage();
            }

            public Builder setOutfitId(Uuid uuid) {
                if (this.outfitIdBuilder_ == null) {
                    if (uuid == null) {
                        throw new NullPointerException();
                    }
                    this.outfitId_ = uuid;
                } else {
                    this.outfitIdBuilder_.setMessage(uuid);
                }
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder setOutfitId(Uuid.Builder builder) {
                if (this.outfitIdBuilder_ == null) {
                    this.outfitId_ = builder.build();
                } else {
                    this.outfitIdBuilder_.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder mergeOutfitId(Uuid uuid) {
                if (this.outfitIdBuilder_ == null) {
                    if ((this.bitField0_ & 2) != 0 && this.outfitId_ != null && this.outfitId_ != Uuid.getDefaultInstance()) {
                        this.getOutfitIdBuilder().mergeFrom(uuid);
                    } else {
                        this.outfitId_ = uuid;
                    }
                } else {
                    this.outfitIdBuilder_.mergeFrom(uuid);
                }
                if (this.outfitId_ != null) {
                    this.bitField0_ |= 2;
                    this.onChanged();
                }
                return this;
            }

            public Builder clearOutfitId() {
                this.bitField0_ &= 0xFFFFFFFD;
                this.outfitId_ = null;
                if (this.outfitIdBuilder_ != null) {
                    this.outfitIdBuilder_.dispose();
                    this.outfitIdBuilder_ = null;
                }
                this.onChanged();
                return this;
            }

            public Uuid.Builder getOutfitIdBuilder() {
                this.bitField0_ |= 2;
                this.onChanged();
                return this.getOutfitIdFieldBuilder().getBuilder();
            }

            @Override
            public UuidOrBuilder getOutfitIdOrBuilder() {
                if (this.outfitIdBuilder_ != null) {
                    return this.outfitIdBuilder_.getMessageOrBuilder();
                }
                return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
            }

            private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getOutfitIdFieldBuilder() {
                if (this.outfitIdBuilder_ == null) {
                    this.outfitIdBuilder_ = new SingleFieldBuilderV3(this.getOutfitId(), this.getParentForChildren(), this.isClean());
                    this.outfitId_ = null;
                }
                return this.outfitIdBuilder_;
            }

            @Override
            public final Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder)super.setUnknownFields(unknownFieldSet);
            }

            @Override
            public final Builder com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder)super.mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clearField(fieldDescriptor);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setField(fieldDescriptor, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clear();
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clone();
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(message);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clear();
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clone();
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setUnknownFields(unknownFieldSet);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clearField(fieldDescriptor);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_setField(fieldDescriptor, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clone();
            }

            @Override
            public Message com_google_protobuf_Message_buildPartial() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial();
            }

            @Override
            public Message com_google_protobuf_Message_build() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build();
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(message);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clear();
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clone();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_buildPartial() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_buildPartial();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_build() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_build();
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clear();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_getDefaultInstanceForType();
            }

            @Override
            public Message com_google_protobuf_Message_getDefaultInstanceForType() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit_getDefaultInstanceForType();
            }

            @Override
            public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clone();
            }

            @Override
            public Object java_lang_Object_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_OutfitTree$ConditionalOutfit$Builder_clone();
            }
        }
    }

    public static interface ConditionalOutfitOrBuilder
    extends MessageOrBuilder {
        public boolean hasEquipCondition();

        public EquipCondition getEquipCondition();

        public EquipConditionOrBuilder getEquipConditionOrBuilder();

        public boolean hasOutfitId();

        public Uuid getOutfitId();

        public UuidOrBuilder getOutfitIdOrBuilder();
    }
}

