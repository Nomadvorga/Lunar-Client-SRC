/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.limb.v1;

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
import com.lunarclient.apollo.limb.v1.BodyPart;
import com.lunarclient.apollo.limb.v1.ResetBodyPartMessageOrBuilder;
import com.lunarclient.apollo.limb.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ResetBodyPartMessage
extends GeneratedMessageV3
implements ResetBodyPartMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int BODY_PARTS_FIELD_NUMBER = 2;
    private List<Integer> bodyParts_;
    private static final Internal.ListAdapter.Converter<Integer, BodyPart> bodyParts_converter_ = new Internal.ListAdapter.Converter<Integer, BodyPart>(){

        @Override
        public BodyPart convert(Integer n) {
            BodyPart bodyPart = BodyPart.forNumber(n);
            return bodyPart == null ? BodyPart.UNRECOGNIZED : bodyPart;
        }
    };
    private int bodyPartsMemoizedSerializedSize;
    private byte memoizedIsInitialized = (byte)-1;
    private static final ResetBodyPartMessage DEFAULT_INSTANCE = new ResetBodyPartMessage();
    private static final Parser<ResetBodyPartMessage> PARSER = new AbstractParser<ResetBodyPartMessage>(){

        @Override
        public ResetBodyPartMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ResetBodyPartMessage.newBuilder();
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

    private ResetBodyPartMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ResetBodyPartMessage() {
        super();
        this.bodyParts_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ResetBodyPartMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetBodyPartMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetBodyPartMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetBodyPartMessage.class, Builder.class);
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
    public List<BodyPart> getBodyPartsList() {
        return new Internal.ListAdapter<Integer, BodyPart>(this.bodyParts_, bodyParts_converter_);
    }

    @Override
    public int getBodyPartsCount() {
        return this.bodyParts_.size();
    }

    @Override
    public BodyPart getBodyParts(int n) {
        return bodyParts_converter_.convert(this.bodyParts_.get(n));
    }

    @Override
    public List<Integer> getBodyPartsValueList() {
        return this.bodyParts_;
    }

    @Override
    public int getBodyPartsValue(int n) {
        return this.bodyParts_.get(n);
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
        this.getSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
        }
        if (this.getBodyPartsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(18);
            codedOutputStream.writeUInt32NoTag(this.bodyPartsMemoizedSerializedSize);
        }
        for (int i = 0; i < this.bodyParts_.size(); ++i) {
            codedOutputStream.writeEnumNoTag(this.bodyParts_.get(i));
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
        int n2 = 0;
        for (int i = 0; i < this.bodyParts_.size(); ++i) {
            n2 += CodedOutputStream.computeEnumSizeNoTag(this.bodyParts_.get(i));
        }
        n += n2;
        if (!this.getBodyPartsList().isEmpty()) {
            ++n;
            n += CodedOutputStream.computeUInt32SizeNoTag(n2);
        }
        this.bodyPartsMemoizedSerializedSize = n2;
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ResetBodyPartMessage)) {
            return super.equals(object);
        }
        ResetBodyPartMessage resetBodyPartMessage = (ResetBodyPartMessage)object;
        if (this.hasPlayerUuid() != resetBodyPartMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(resetBodyPartMessage.getPlayerUuid())) {
            return false;
        }
        if (!this.bodyParts_.equals(resetBodyPartMessage.bodyParts_)) {
            return false;
        }
        return this.getUnknownFields().equals(resetBodyPartMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ResetBodyPartMessage.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.getBodyPartsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.bodyParts_.hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ResetBodyPartMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ResetBodyPartMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ResetBodyPartMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ResetBodyPartMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ResetBodyPartMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ResetBodyPartMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ResetBodyPartMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ResetBodyPartMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetBodyPartMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ResetBodyPartMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetBodyPartMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ResetBodyPartMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return ResetBodyPartMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(ResetBodyPartMessage resetBodyPartMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(resetBodyPartMessage);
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

    public static ResetBodyPartMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResetBodyPartMessage> parser() {
        return PARSER;
    }

    public Parser<ResetBodyPartMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public ResetBodyPartMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ResetBodyPartMessageOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private List<Integer> bodyParts_ = Collections.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetBodyPartMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetBodyPartMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetBodyPartMessage.class, Builder.class);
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
            this.bodyParts_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetBodyPartMessage_descriptor;
        }

        @Override
        public ResetBodyPartMessage getDefaultInstanceForType() {
            return ResetBodyPartMessage.getDefaultInstance();
        }

        @Override
        public ResetBodyPartMessage build() {
            ResetBodyPartMessage resetBodyPartMessage = this.buildPartial();
            if (!resetBodyPartMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(resetBodyPartMessage);
            }
            return resetBodyPartMessage;
        }

        @Override
        public ResetBodyPartMessage buildPartial() {
            ResetBodyPartMessage resetBodyPartMessage = new ResetBodyPartMessage(this);
            this.buildPartialRepeatedFields(resetBodyPartMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(resetBodyPartMessage);
            }
            this.onBuilt();
            return resetBodyPartMessage;
        }

        private void buildPartialRepeatedFields(ResetBodyPartMessage resetBodyPartMessage) {
            if ((this.bitField0_ & 2) != 0) {
                this.bodyParts_ = Collections.unmodifiableList(this.bodyParts_);
                this.bitField0_ &= 0xFFFFFFFD;
            }
            resetBodyPartMessage.bodyParts_ = this.bodyParts_;
        }

        private void buildPartial0(ResetBodyPartMessage resetBodyPartMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                resetBodyPartMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            ResetBodyPartMessage resetBodyPartMessage2 = resetBodyPartMessage;
            resetBodyPartMessage2.bitField0_ = resetBodyPartMessage2.bitField0_ | n2;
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
            if (message instanceof ResetBodyPartMessage) {
                return this.mergeFrom((ResetBodyPartMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ResetBodyPartMessage resetBodyPartMessage) {
            if (resetBodyPartMessage == ResetBodyPartMessage.getDefaultInstance()) {
                return this;
            }
            if (resetBodyPartMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(resetBodyPartMessage.getPlayerUuid());
            }
            if (!resetBodyPartMessage.bodyParts_.isEmpty()) {
                if (this.bodyParts_.isEmpty()) {
                    this.bodyParts_ = resetBodyPartMessage.bodyParts_;
                    this.bitField0_ &= 0xFFFFFFFD;
                } else {
                    this.ensureBodyPartsIsMutable();
                    this.bodyParts_.addAll(resetBodyPartMessage.bodyParts_);
                }
                this.onChanged();
            }
            this.mergeUnknownFields(resetBodyPartMessage.getUnknownFields());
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
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            int n2 = codedInputStream.readEnum();
                            this.ensureBodyPartsIsMutable();
                            this.bodyParts_.add(n2);
                            continue block11;
                        }
                        case 18: {
                            int n2 = codedInputStream.readRawVarint32();
                            int n3 = codedInputStream.pushLimit(n2);
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                int n4 = codedInputStream.readEnum();
                                this.ensureBodyPartsIsMutable();
                                this.bodyParts_.add(n4);
                            }
                            codedInputStream.popLimit(n3);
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

        private void ensureBodyPartsIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.bodyParts_ = new ArrayList<Integer>(this.bodyParts_);
                this.bitField0_ |= 2;
            }
        }

        @Override
        public List<BodyPart> getBodyPartsList() {
            return new Internal.ListAdapter(this.bodyParts_, bodyParts_converter_);
        }

        @Override
        public int getBodyPartsCount() {
            return this.bodyParts_.size();
        }

        @Override
        public BodyPart getBodyParts(int n) {
            return (BodyPart)bodyParts_converter_.convert(this.bodyParts_.get(n));
        }

        public Builder setBodyParts(int n, BodyPart bodyPart) {
            if (bodyPart == null) {
                throw new NullPointerException();
            }
            this.ensureBodyPartsIsMutable();
            this.bodyParts_.set(n, bodyPart.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addBodyParts(BodyPart bodyPart) {
            if (bodyPart == null) {
                throw new NullPointerException();
            }
            this.ensureBodyPartsIsMutable();
            this.bodyParts_.add(bodyPart.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addAllBodyParts(Iterable<? extends BodyPart> iterable) {
            this.ensureBodyPartsIsMutable();
            for (BodyPart bodyPart : iterable) {
                this.bodyParts_.add(bodyPart.getNumber());
            }
            this.onChanged();
            return this;
        }

        public Builder clearBodyParts() {
            this.bodyParts_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        @Override
        public List<Integer> getBodyPartsValueList() {
            return Collections.unmodifiableList(this.bodyParts_);
        }

        @Override
        public int getBodyPartsValue(int n) {
            return this.bodyParts_.get(n);
        }

        public Builder setBodyPartsValue(int n, int n2) {
            this.ensureBodyPartsIsMutable();
            this.bodyParts_.set(n, n2);
            this.onChanged();
            return this;
        }

        public Builder addBodyPartsValue(int n) {
            this.ensureBodyPartsIsMutable();
            this.bodyParts_.add(n);
            this.onChanged();
            return this;
        }

        public Builder addAllBodyPartsValue(Iterable<Integer> iterable) {
            this.ensureBodyPartsIsMutable();
            for (int n : iterable) {
                this.bodyParts_.add(n);
            }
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

