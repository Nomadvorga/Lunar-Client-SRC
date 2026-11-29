/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.packetenrichment.v1.BlockHit;
import com.lunarclient.apollo.packetenrichment.v1.BlockHitOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.EntityHit;
import com.lunarclient.apollo.packetenrichment.v1.EntityHitOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.Miss;
import com.lunarclient.apollo.packetenrichment.v1.MissOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.RayTraceResultOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.RaytraceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RayTraceResult
extends GeneratedMessageV3
implements RayTraceResultOrBuilder {
    private static final long serialVersionUID = 0L;
    private int hitCase_ = 0;
    private Object hit_;
    public static final int BLOCK_FIELD_NUMBER = 1;
    public static final int ENTITY_FIELD_NUMBER = 2;
    public static final int MISS_FIELD_NUMBER = 3;
    private byte memoizedIsInitialized = -1;
    private static final RayTraceResult DEFAULT_INSTANCE = new RayTraceResult();
    private static final Parser<RayTraceResult> PARSER = new AbstractParser<RayTraceResult>(){

        @Override
        public RayTraceResult com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RayTraceResult.newBuilder();
            try {
                builder.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial());
            }
            return builder.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private RayTraceResult(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RayTraceResult() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RayTraceResult();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_RayTraceResult_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_RayTraceResult_fieldAccessorTable.ensureFieldAccessorsInitialized(RayTraceResult.class, Builder.class);
    }

    @Override
    public HitCase getHitCase() {
        return HitCase.forNumber(this.hitCase_);
    }

    @Override
    public boolean hasBlock() {
        return this.hitCase_ == 1;
    }

    @Override
    public BlockHit getBlock() {
        if (this.hitCase_ == 1) {
            return (BlockHit)this.hit_;
        }
        return BlockHit.getDefaultInstance();
    }

    @Override
    public BlockHitOrBuilder getBlockOrBuilder() {
        if (this.hitCase_ == 1) {
            return (BlockHit)this.hit_;
        }
        return BlockHit.getDefaultInstance();
    }

    @Override
    public boolean hasEntity() {
        return this.hitCase_ == 2;
    }

    @Override
    public EntityHit getEntity() {
        if (this.hitCase_ == 2) {
            return (EntityHit)this.hit_;
        }
        return EntityHit.getDefaultInstance();
    }

    @Override
    public EntityHitOrBuilder getEntityOrBuilder() {
        if (this.hitCase_ == 2) {
            return (EntityHit)this.hit_;
        }
        return EntityHit.getDefaultInstance();
    }

    @Override
    public boolean hasMiss() {
        return this.hitCase_ == 3;
    }

    @Override
    public Miss getMiss() {
        if (this.hitCase_ == 3) {
            return (Miss)this.hit_;
        }
        return Miss.getDefaultInstance();
    }

    @Override
    public MissOrBuilder getMissOrBuilder() {
        if (this.hitCase_ == 3) {
            return (Miss)this.hit_;
        }
        return Miss.getDefaultInstance();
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
        if (this.hitCase_ == 1) {
            codedOutputStream.writeMessage(1, (BlockHit)this.hit_);
        }
        if (this.hitCase_ == 2) {
            codedOutputStream.writeMessage(2, (EntityHit)this.hit_);
        }
        if (this.hitCase_ == 3) {
            codedOutputStream.writeMessage(3, (Miss)this.hit_);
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
        if (this.hitCase_ == 1) {
            n += CodedOutputStream.computeMessageSize(1, (BlockHit)this.hit_);
        }
        if (this.hitCase_ == 2) {
            n += CodedOutputStream.computeMessageSize(2, (EntityHit)this.hit_);
        }
        if (this.hitCase_ == 3) {
            n += CodedOutputStream.computeMessageSize(3, (Miss)this.hit_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RayTraceResult)) {
            return super.equals(object);
        }
        RayTraceResult rayTraceResult = (RayTraceResult)object;
        if (!this.getHitCase().equals(rayTraceResult.getHitCase())) {
            return false;
        }
        switch (this.hitCase_) {
            case 1: {
                if (this.getBlock().equals(rayTraceResult.getBlock())) break;
                return false;
            }
            case 2: {
                if (this.getEntity().equals(rayTraceResult.getEntity())) break;
                return false;
            }
            case 3: {
                if (this.getMiss().equals(rayTraceResult.getMiss())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(rayTraceResult.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RayTraceResult.getDescriptor().hashCode();
        switch (this.hitCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getBlock().hashCode();
                break;
            }
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getEntity().hashCode();
                break;
            }
            case 3: {
                n = 37 * n + 3;
                n = 53 * n + this.getMiss().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RayTraceResult parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RayTraceResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RayTraceResult parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RayTraceResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RayTraceResult parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RayTraceResult parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RayTraceResult parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RayTraceResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RayTraceResult parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RayTraceResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RayTraceResult parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RayTraceResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_newBuilderForType() {
        return RayTraceResult.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_toBuilder();
    }

    public static Builder newBuilder(RayTraceResult rayTraceResult) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_toBuilder().mergeFrom(rayTraceResult);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static RayTraceResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RayTraceResult> parser() {
        return PARSER;
    }

    public Parser<RayTraceResult> getParserForType() {
        return PARSER;
    }

    @Override
    public RayTraceResult com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RayTraceResultOrBuilder {
        private int hitCase_ = 0;
        private Object hit_;
        private int bitField0_;
        private SingleFieldBuilderV3<BlockHit, BlockHit.Builder, BlockHitOrBuilder> blockBuilder_;
        private SingleFieldBuilderV3<EntityHit, EntityHit.Builder, EntityHitOrBuilder> entityBuilder_;
        private SingleFieldBuilderV3<Miss, Miss.Builder, MissOrBuilder> missBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_RayTraceResult_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_RayTraceResult_fieldAccessorTable.ensureFieldAccessorsInitialized(RayTraceResult.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.blockBuilder_ != null) {
                this.blockBuilder_.clear();
            }
            if (this.entityBuilder_ != null) {
                this.entityBuilder_.clear();
            }
            if (this.missBuilder_ != null) {
                this.missBuilder_.clear();
            }
            this.hitCase_ = 0;
            this.hit_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_RayTraceResult_descriptor;
        }

        @Override
        public RayTraceResult com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_getDefaultInstanceForType() {
            return RayTraceResult.getDefaultInstance();
        }

        @Override
        public RayTraceResult com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_build() {
            RayTraceResult rayTraceResult = this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial();
            if (!rayTraceResult.isInitialized()) {
                throw Builder.newUninitializedMessageException(rayTraceResult);
            }
            return rayTraceResult;
        }

        @Override
        public RayTraceResult com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial() {
            RayTraceResult rayTraceResult = new RayTraceResult(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(rayTraceResult);
            }
            this.buildPartialOneofs(rayTraceResult);
            this.onBuilt();
            return rayTraceResult;
        }

        private void buildPartial0(RayTraceResult rayTraceResult) {
            int n = this.bitField0_;
        }

        private void buildPartialOneofs(RayTraceResult rayTraceResult) {
            rayTraceResult.hitCase_ = this.hitCase_;
            rayTraceResult.hit_ = this.hit_;
            if (this.hitCase_ == 1 && this.blockBuilder_ != null) {
                rayTraceResult.hit_ = this.blockBuilder_.build();
            }
            if (this.hitCase_ == 2 && this.entityBuilder_ != null) {
                rayTraceResult.hit_ = this.entityBuilder_.build();
            }
            if (this.hitCase_ == 3 && this.missBuilder_ != null) {
                rayTraceResult.hit_ = this.missBuilder_.build();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(Message message) {
            if (message instanceof RayTraceResult) {
                return this.mergeFrom((RayTraceResult)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RayTraceResult rayTraceResult) {
            if (rayTraceResult == RayTraceResult.getDefaultInstance()) {
                return this;
            }
            switch (rayTraceResult.getHitCase()) {
                case BLOCK: {
                    this.mergeBlock(rayTraceResult.getBlock());
                    break;
                }
                case ENTITY: {
                    this.mergeEntity(rayTraceResult.getEntity());
                    break;
                }
                case MISS: {
                    this.mergeMiss(rayTraceResult.getMiss());
                    break;
                }
            }
            this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeUnknownFields(rayTraceResult.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getBlockFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.hitCase_ = 1;
                            continue block11;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getEntityFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.hitCase_ = 2;
                            continue block11;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getMissFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.hitCase_ = 3;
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
        public HitCase getHitCase() {
            return HitCase.forNumber(this.hitCase_);
        }

        public Builder clearHit() {
            this.hitCase_ = 0;
            this.hit_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasBlock() {
            return this.hitCase_ == 1;
        }

        @Override
        public BlockHit getBlock() {
            if (this.blockBuilder_ == null) {
                if (this.hitCase_ == 1) {
                    return (BlockHit)this.hit_;
                }
                return BlockHit.getDefaultInstance();
            }
            if (this.hitCase_ == 1) {
                return this.blockBuilder_.getMessage();
            }
            return BlockHit.getDefaultInstance();
        }

        public Builder setBlock(BlockHit blockHit) {
            if (this.blockBuilder_ == null) {
                if (blockHit == null) {
                    throw new NullPointerException();
                }
                this.hit_ = blockHit;
                this.onChanged();
            } else {
                this.blockBuilder_.setMessage(blockHit);
            }
            this.hitCase_ = 1;
            return this;
        }

        public Builder setBlock(BlockHit.Builder builder) {
            if (this.blockBuilder_ == null) {
                this.hit_ = builder.com_lunarclient_apollo_packetenrichment_v1_BlockHit_build();
                this.onChanged();
            } else {
                this.blockBuilder_.setMessage(builder.com_lunarclient_apollo_packetenrichment_v1_BlockHit_build());
            }
            this.hitCase_ = 1;
            return this;
        }

        public Builder mergeBlock(BlockHit blockHit) {
            if (this.blockBuilder_ == null) {
                this.hit_ = this.hitCase_ == 1 && this.hit_ != BlockHit.getDefaultInstance() ? BlockHit.newBuilder((BlockHit)this.hit_).mergeFrom(blockHit).com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial() : blockHit;
                this.onChanged();
            } else if (this.hitCase_ == 1) {
                this.blockBuilder_.mergeFrom(blockHit);
            } else {
                this.blockBuilder_.setMessage(blockHit);
            }
            this.hitCase_ = 1;
            return this;
        }

        public Builder clearBlock() {
            if (this.blockBuilder_ == null) {
                if (this.hitCase_ == 1) {
                    this.hitCase_ = 0;
                    this.hit_ = null;
                    this.onChanged();
                }
            } else {
                if (this.hitCase_ == 1) {
                    this.hitCase_ = 0;
                    this.hit_ = null;
                }
                this.blockBuilder_.clear();
            }
            return this;
        }

        public BlockHit.Builder getBlockBuilder() {
            return this.getBlockFieldBuilder().getBuilder();
        }

        @Override
        public BlockHitOrBuilder getBlockOrBuilder() {
            if (this.hitCase_ == 1 && this.blockBuilder_ != null) {
                return this.blockBuilder_.getMessageOrBuilder();
            }
            if (this.hitCase_ == 1) {
                return (BlockHit)this.hit_;
            }
            return BlockHit.getDefaultInstance();
        }

        private SingleFieldBuilderV3<BlockHit, BlockHit.Builder, BlockHitOrBuilder> getBlockFieldBuilder() {
            if (this.blockBuilder_ == null) {
                if (this.hitCase_ != 1) {
                    this.hit_ = BlockHit.getDefaultInstance();
                }
                this.blockBuilder_ = new SingleFieldBuilderV3((BlockHit)this.hit_, this.getParentForChildren(), this.isClean());
                this.hit_ = null;
            }
            this.hitCase_ = 1;
            this.onChanged();
            return this.blockBuilder_;
        }

        @Override
        public boolean hasEntity() {
            return this.hitCase_ == 2;
        }

        @Override
        public EntityHit getEntity() {
            if (this.entityBuilder_ == null) {
                if (this.hitCase_ == 2) {
                    return (EntityHit)this.hit_;
                }
                return EntityHit.getDefaultInstance();
            }
            if (this.hitCase_ == 2) {
                return this.entityBuilder_.getMessage();
            }
            return EntityHit.getDefaultInstance();
        }

        public Builder setEntity(EntityHit entityHit) {
            if (this.entityBuilder_ == null) {
                if (entityHit == null) {
                    throw new NullPointerException();
                }
                this.hit_ = entityHit;
                this.onChanged();
            } else {
                this.entityBuilder_.setMessage(entityHit);
            }
            this.hitCase_ = 2;
            return this;
        }

        public Builder setEntity(EntityHit.Builder builder) {
            if (this.entityBuilder_ == null) {
                this.hit_ = builder.com_lunarclient_apollo_packetenrichment_v1_EntityHit_build();
                this.onChanged();
            } else {
                this.entityBuilder_.setMessage(builder.com_lunarclient_apollo_packetenrichment_v1_EntityHit_build());
            }
            this.hitCase_ = 2;
            return this;
        }

        public Builder mergeEntity(EntityHit entityHit) {
            if (this.entityBuilder_ == null) {
                this.hit_ = this.hitCase_ == 2 && this.hit_ != EntityHit.getDefaultInstance() ? EntityHit.newBuilder((EntityHit)this.hit_).mergeFrom(entityHit).com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial() : entityHit;
                this.onChanged();
            } else if (this.hitCase_ == 2) {
                this.entityBuilder_.mergeFrom(entityHit);
            } else {
                this.entityBuilder_.setMessage(entityHit);
            }
            this.hitCase_ = 2;
            return this;
        }

        public Builder clearEntity() {
            if (this.entityBuilder_ == null) {
                if (this.hitCase_ == 2) {
                    this.hitCase_ = 0;
                    this.hit_ = null;
                    this.onChanged();
                }
            } else {
                if (this.hitCase_ == 2) {
                    this.hitCase_ = 0;
                    this.hit_ = null;
                }
                this.entityBuilder_.clear();
            }
            return this;
        }

        public EntityHit.Builder getEntityBuilder() {
            return this.getEntityFieldBuilder().getBuilder();
        }

        @Override
        public EntityHitOrBuilder getEntityOrBuilder() {
            if (this.hitCase_ == 2 && this.entityBuilder_ != null) {
                return this.entityBuilder_.getMessageOrBuilder();
            }
            if (this.hitCase_ == 2) {
                return (EntityHit)this.hit_;
            }
            return EntityHit.getDefaultInstance();
        }

        private SingleFieldBuilderV3<EntityHit, EntityHit.Builder, EntityHitOrBuilder> getEntityFieldBuilder() {
            if (this.entityBuilder_ == null) {
                if (this.hitCase_ != 2) {
                    this.hit_ = EntityHit.getDefaultInstance();
                }
                this.entityBuilder_ = new SingleFieldBuilderV3((EntityHit)this.hit_, this.getParentForChildren(), this.isClean());
                this.hit_ = null;
            }
            this.hitCase_ = 2;
            this.onChanged();
            return this.entityBuilder_;
        }

        @Override
        public boolean hasMiss() {
            return this.hitCase_ == 3;
        }

        @Override
        public Miss getMiss() {
            if (this.missBuilder_ == null) {
                if (this.hitCase_ == 3) {
                    return (Miss)this.hit_;
                }
                return Miss.getDefaultInstance();
            }
            if (this.hitCase_ == 3) {
                return this.missBuilder_.getMessage();
            }
            return Miss.getDefaultInstance();
        }

        public Builder setMiss(Miss miss) {
            if (this.missBuilder_ == null) {
                if (miss == null) {
                    throw new NullPointerException();
                }
                this.hit_ = miss;
                this.onChanged();
            } else {
                this.missBuilder_.setMessage(miss);
            }
            this.hitCase_ = 3;
            return this;
        }

        public Builder setMiss(Miss.Builder builder) {
            if (this.missBuilder_ == null) {
                this.hit_ = builder.com_lunarclient_apollo_packetenrichment_v1_Miss_build();
                this.onChanged();
            } else {
                this.missBuilder_.setMessage(builder.com_lunarclient_apollo_packetenrichment_v1_Miss_build());
            }
            this.hitCase_ = 3;
            return this;
        }

        public Builder mergeMiss(Miss miss) {
            if (this.missBuilder_ == null) {
                this.hit_ = this.hitCase_ == 3 && this.hit_ != Miss.getDefaultInstance() ? Miss.newBuilder((Miss)this.hit_).mergeFrom(miss).com_lunarclient_apollo_packetenrichment_v1_Miss_buildPartial() : miss;
                this.onChanged();
            } else if (this.hitCase_ == 3) {
                this.missBuilder_.mergeFrom(miss);
            } else {
                this.missBuilder_.setMessage(miss);
            }
            this.hitCase_ = 3;
            return this;
        }

        public Builder clearMiss() {
            if (this.missBuilder_ == null) {
                if (this.hitCase_ == 3) {
                    this.hitCase_ = 0;
                    this.hit_ = null;
                    this.onChanged();
                }
            } else {
                if (this.hitCase_ == 3) {
                    this.hitCase_ = 0;
                    this.hit_ = null;
                }
                this.missBuilder_.clear();
            }
            return this;
        }

        public Miss.Builder getMissBuilder() {
            return this.getMissFieldBuilder().getBuilder();
        }

        @Override
        public MissOrBuilder getMissOrBuilder() {
            if (this.hitCase_ == 3 && this.missBuilder_ != null) {
                return this.missBuilder_.getMessageOrBuilder();
            }
            if (this.hitCase_ == 3) {
                return (Miss)this.hit_;
            }
            return Miss.getDefaultInstance();
        }

        private SingleFieldBuilderV3<Miss, Miss.Builder, MissOrBuilder> getMissFieldBuilder() {
            if (this.missBuilder_ == null) {
                if (this.hitCase_ != 3) {
                    this.hit_ = Miss.getDefaultInstance();
                }
                this.missBuilder_ = new SingleFieldBuilderV3((Miss)this.hit_, this.getParentForChildren(), this.isClean());
                this.hit_ = null;
            }
            this.hitCase_ = 3;
            this.onChanged();
            return this.missBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult$Builder_clone();
        }
    }

    public static enum HitCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        BLOCK(1),
        ENTITY(2),
        MISS(3),
        HIT_NOT_SET(0);

        private final int value;

        private HitCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static HitCase valueOf(int n) {
            return HitCase.forNumber(n);
        }

        public static HitCase forNumber(int n) {
            switch (n) {
                case 1: {
                    return BLOCK;
                }
                case 2: {
                    return ENTITY;
                }
                case 3: {
                    return MISS;
                }
                case 0: {
                    return HIT_NOT_SET;
                }
            }
            return null;
        }

        @Override
        public int getNumber() {
            return this.value;
        }

        static {
        }
    }
}

