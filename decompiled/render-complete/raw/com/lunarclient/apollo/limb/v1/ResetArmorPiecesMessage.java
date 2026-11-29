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
import com.lunarclient.apollo.limb.v1.ArmorPiece;
import com.lunarclient.apollo.limb.v1.ResetArmorPiecesMessageOrBuilder;
import com.lunarclient.apollo.limb.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ResetArmorPiecesMessage
extends GeneratedMessageV3
implements ResetArmorPiecesMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int ARMOR_PIECES_FIELD_NUMBER = 2;
    private List<Integer> armorPieces_;
    private static final Internal.ListAdapter.Converter<Integer, ArmorPiece> armorPieces_converter_ = new Internal.ListAdapter.Converter<Integer, ArmorPiece>(){

        @Override
        public ArmorPiece convert(Integer n) {
            ArmorPiece armorPiece = ArmorPiece.forNumber(n);
            return armorPiece == null ? ArmorPiece.UNRECOGNIZED : armorPiece;
        }
    };
    private int armorPiecesMemoizedSerializedSize;
    private byte memoizedIsInitialized = (byte)-1;
    private static final ResetArmorPiecesMessage DEFAULT_INSTANCE = new ResetArmorPiecesMessage();
    private static final Parser<ResetArmorPiecesMessage> PARSER = new AbstractParser<ResetArmorPiecesMessage>(){

        @Override
        public ResetArmorPiecesMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ResetArmorPiecesMessage.newBuilder();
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

    private ResetArmorPiecesMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ResetArmorPiecesMessage() {
        super();
        this.armorPieces_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ResetArmorPiecesMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetArmorPiecesMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetArmorPiecesMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetArmorPiecesMessage.class, Builder.class);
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
    public List<ArmorPiece> getArmorPiecesList() {
        return new Internal.ListAdapter<Integer, ArmorPiece>(this.armorPieces_, armorPieces_converter_);
    }

    @Override
    public int getArmorPiecesCount() {
        return this.armorPieces_.size();
    }

    @Override
    public ArmorPiece getArmorPieces(int n) {
        return armorPieces_converter_.convert(this.armorPieces_.get(n));
    }

    @Override
    public List<Integer> getArmorPiecesValueList() {
        return this.armorPieces_;
    }

    @Override
    public int getArmorPiecesValue(int n) {
        return this.armorPieces_.get(n);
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
        if (this.getArmorPiecesList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(18);
            codedOutputStream.writeUInt32NoTag(this.armorPiecesMemoizedSerializedSize);
        }
        for (int i = 0; i < this.armorPieces_.size(); ++i) {
            codedOutputStream.writeEnumNoTag(this.armorPieces_.get(i));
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
        for (int i = 0; i < this.armorPieces_.size(); ++i) {
            n2 += CodedOutputStream.computeEnumSizeNoTag(this.armorPieces_.get(i));
        }
        n += n2;
        if (!this.getArmorPiecesList().isEmpty()) {
            ++n;
            n += CodedOutputStream.computeUInt32SizeNoTag(n2);
        }
        this.armorPiecesMemoizedSerializedSize = n2;
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ResetArmorPiecesMessage)) {
            return super.equals(object);
        }
        ResetArmorPiecesMessage resetArmorPiecesMessage = (ResetArmorPiecesMessage)object;
        if (this.hasPlayerUuid() != resetArmorPiecesMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(resetArmorPiecesMessage.getPlayerUuid())) {
            return false;
        }
        if (!this.armorPieces_.equals(resetArmorPiecesMessage.armorPieces_)) {
            return false;
        }
        return this.getUnknownFields().equals(resetArmorPiecesMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ResetArmorPiecesMessage.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.getArmorPiecesCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.armorPieces_.hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ResetArmorPiecesMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ResetArmorPiecesMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ResetArmorPiecesMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ResetArmorPiecesMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ResetArmorPiecesMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ResetArmorPiecesMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ResetArmorPiecesMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ResetArmorPiecesMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetArmorPiecesMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ResetArmorPiecesMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetArmorPiecesMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ResetArmorPiecesMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return ResetArmorPiecesMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(ResetArmorPiecesMessage resetArmorPiecesMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(resetArmorPiecesMessage);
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

    public static ResetArmorPiecesMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResetArmorPiecesMessage> parser() {
        return PARSER;
    }

    public Parser<ResetArmorPiecesMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public ResetArmorPiecesMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ResetArmorPiecesMessageOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private List<Integer> armorPieces_ = Collections.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetArmorPiecesMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetArmorPiecesMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetArmorPiecesMessage.class, Builder.class);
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
            this.armorPieces_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_limb_v1_ResetArmorPiecesMessage_descriptor;
        }

        @Override
        public ResetArmorPiecesMessage getDefaultInstanceForType() {
            return ResetArmorPiecesMessage.getDefaultInstance();
        }

        @Override
        public ResetArmorPiecesMessage build() {
            ResetArmorPiecesMessage resetArmorPiecesMessage = this.buildPartial();
            if (!resetArmorPiecesMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(resetArmorPiecesMessage);
            }
            return resetArmorPiecesMessage;
        }

        @Override
        public ResetArmorPiecesMessage buildPartial() {
            ResetArmorPiecesMessage resetArmorPiecesMessage = new ResetArmorPiecesMessage(this);
            this.buildPartialRepeatedFields(resetArmorPiecesMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(resetArmorPiecesMessage);
            }
            this.onBuilt();
            return resetArmorPiecesMessage;
        }

        private void buildPartialRepeatedFields(ResetArmorPiecesMessage resetArmorPiecesMessage) {
            if ((this.bitField0_ & 2) != 0) {
                this.armorPieces_ = Collections.unmodifiableList(this.armorPieces_);
                this.bitField0_ &= 0xFFFFFFFD;
            }
            resetArmorPiecesMessage.armorPieces_ = this.armorPieces_;
        }

        private void buildPartial0(ResetArmorPiecesMessage resetArmorPiecesMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                resetArmorPiecesMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            ResetArmorPiecesMessage resetArmorPiecesMessage2 = resetArmorPiecesMessage;
            resetArmorPiecesMessage2.bitField0_ = resetArmorPiecesMessage2.bitField0_ | n2;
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
            if (message instanceof ResetArmorPiecesMessage) {
                return this.mergeFrom((ResetArmorPiecesMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ResetArmorPiecesMessage resetArmorPiecesMessage) {
            if (resetArmorPiecesMessage == ResetArmorPiecesMessage.getDefaultInstance()) {
                return this;
            }
            if (resetArmorPiecesMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(resetArmorPiecesMessage.getPlayerUuid());
            }
            if (!resetArmorPiecesMessage.armorPieces_.isEmpty()) {
                if (this.armorPieces_.isEmpty()) {
                    this.armorPieces_ = resetArmorPiecesMessage.armorPieces_;
                    this.bitField0_ &= 0xFFFFFFFD;
                } else {
                    this.ensureArmorPiecesIsMutable();
                    this.armorPieces_.addAll(resetArmorPiecesMessage.armorPieces_);
                }
                this.onChanged();
            }
            this.mergeUnknownFields(resetArmorPiecesMessage.getUnknownFields());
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
                            this.ensureArmorPiecesIsMutable();
                            this.armorPieces_.add(n2);
                            continue block11;
                        }
                        case 18: {
                            int n2 = codedInputStream.readRawVarint32();
                            int n3 = codedInputStream.pushLimit(n2);
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                int n4 = codedInputStream.readEnum();
                                this.ensureArmorPiecesIsMutable();
                                this.armorPieces_.add(n4);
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

        private void ensureArmorPiecesIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.armorPieces_ = new ArrayList<Integer>(this.armorPieces_);
                this.bitField0_ |= 2;
            }
        }

        @Override
        public List<ArmorPiece> getArmorPiecesList() {
            return new Internal.ListAdapter(this.armorPieces_, armorPieces_converter_);
        }

        @Override
        public int getArmorPiecesCount() {
            return this.armorPieces_.size();
        }

        @Override
        public ArmorPiece getArmorPieces(int n) {
            return (ArmorPiece)armorPieces_converter_.convert(this.armorPieces_.get(n));
        }

        public Builder setArmorPieces(int n, ArmorPiece armorPiece) {
            if (armorPiece == null) {
                throw new NullPointerException();
            }
            this.ensureArmorPiecesIsMutable();
            this.armorPieces_.set(n, armorPiece.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addArmorPieces(ArmorPiece armorPiece) {
            if (armorPiece == null) {
                throw new NullPointerException();
            }
            this.ensureArmorPiecesIsMutable();
            this.armorPieces_.add(armorPiece.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addAllArmorPieces(Iterable<? extends ArmorPiece> iterable) {
            this.ensureArmorPiecesIsMutable();
            for (ArmorPiece armorPiece : iterable) {
                this.armorPieces_.add(armorPiece.getNumber());
            }
            this.onChanged();
            return this;
        }

        public Builder clearArmorPieces() {
            this.armorPieces_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        @Override
        public List<Integer> getArmorPiecesValueList() {
            return Collections.unmodifiableList(this.armorPieces_);
        }

        @Override
        public int getArmorPiecesValue(int n) {
            return this.armorPieces_.get(n);
        }

        public Builder setArmorPiecesValue(int n, int n2) {
            this.ensureArmorPiecesIsMutable();
            this.armorPieces_.set(n, n2);
            this.onChanged();
            return this;
        }

        public Builder addArmorPiecesValue(int n) {
            this.ensureArmorPiecesIsMutable();
            this.armorPieces_.add(n);
            this.onChanged();
            return this;
        }

        public Builder addAllArmorPiecesValue(Iterable<Integer> iterable) {
            this.ensureArmorPiecesIsMutable();
            for (int n : iterable) {
                this.armorPieces_.add(n);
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

