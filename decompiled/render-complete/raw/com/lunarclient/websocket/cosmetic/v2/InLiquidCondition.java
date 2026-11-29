/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.InLiquidConditionOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class InLiquidCondition
extends GeneratedMessageV3
implements InLiquidConditionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int LIQUID_FIELD_NUMBER = 1;
    private int liquid_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final InLiquidCondition DEFAULT_INSTANCE = new InLiquidCondition();
    private static final Parser<InLiquidCondition> PARSER = new AbstractParser<InLiquidCondition>(){

        @Override
        public InLiquidCondition parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = InLiquidCondition.newBuilder();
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

    private InLiquidCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private InLiquidCondition() {
        super();
        this.liquid_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new InLiquidCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_InLiquidCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_InLiquidCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(InLiquidCondition.class, Builder.class);
    }

    @Override
    public int getLiquidValue() {
        return this.liquid_;
    }

    @Override
    public Liquid getLiquid() {
        Liquid liquid = Liquid.forNumber(this.liquid_);
        return liquid == null ? Liquid.UNRECOGNIZED : liquid;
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
        if (this.liquid_ != Liquid.LIQUID_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.liquid_);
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
        if (this.liquid_ != Liquid.LIQUID_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.liquid_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof InLiquidCondition)) {
            return super.equals(object);
        }
        InLiquidCondition inLiquidCondition = (InLiquidCondition)object;
        if (this.liquid_ != inLiquidCondition.liquid_) {
            return false;
        }
        return this.getUnknownFields().equals(inLiquidCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + InLiquidCondition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.liquid_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static InLiquidCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InLiquidCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InLiquidCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static InLiquidCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static InLiquidCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static InLiquidCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static InLiquidCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InLiquidCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InLiquidCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InLiquidCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InLiquidCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InLiquidCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return InLiquidCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(InLiquidCondition inLiquidCondition) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(inLiquidCondition);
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

    public static InLiquidCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InLiquidCondition> parser() {
        return PARSER;
    }

    public Parser<InLiquidCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public InLiquidCondition getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements InLiquidConditionOrBuilder {
        private int bitField0_;
        private int liquid_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_InLiquidCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_InLiquidCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(InLiquidCondition.class, Builder.class);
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
            this.liquid_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_InLiquidCondition_descriptor;
        }

        @Override
        public InLiquidCondition getDefaultInstanceForType() {
            return InLiquidCondition.getDefaultInstance();
        }

        @Override
        public InLiquidCondition build() {
            InLiquidCondition inLiquidCondition = this.buildPartial();
            if (!inLiquidCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(inLiquidCondition);
            }
            return inLiquidCondition;
        }

        @Override
        public InLiquidCondition buildPartial() {
            InLiquidCondition inLiquidCondition = new InLiquidCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(inLiquidCondition);
            }
            this.onBuilt();
            return inLiquidCondition;
        }

        private void buildPartial0(InLiquidCondition inLiquidCondition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                inLiquidCondition.liquid_ = this.liquid_;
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
            if (message instanceof InLiquidCondition) {
                return this.mergeFrom((InLiquidCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InLiquidCondition inLiquidCondition) {
            if (inLiquidCondition == InLiquidCondition.getDefaultInstance()) {
                return this;
            }
            if (inLiquidCondition.liquid_ != 0) {
                this.setLiquidValue(inLiquidCondition.getLiquidValue());
            }
            this.mergeUnknownFields(inLiquidCondition.getUnknownFields());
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
                block9: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block9;
                        }
                        case 8: {
                            this.liquid_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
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

        @Override
        public int getLiquidValue() {
            return this.liquid_;
        }

        public Builder setLiquidValue(int n) {
            this.liquid_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public Liquid getLiquid() {
            Liquid liquid = Liquid.forNumber(this.liquid_);
            return liquid == null ? Liquid.UNRECOGNIZED : liquid;
        }

        public Builder setLiquid(Liquid liquid) {
            if (liquid == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.liquid_ = liquid.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearLiquid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.liquid_ = 0;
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

    public static enum Liquid implements ProtocolMessageEnum
    {
        LIQUID_UNSPECIFIED(0),
        LIQUID_WATER(1),
        LIQUID_LAVA(2),
        UNRECOGNIZED(-1);

        public static final int LIQUID_UNSPECIFIED_VALUE = 0;
        public static final int LIQUID_WATER_VALUE = 1;
        public static final int LIQUID_LAVA_VALUE = 2;
        private static final Internal.EnumLiteMap<Liquid> internalValueMap;
        private static final Liquid[] VALUES;
        private final int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Liquid valueOf(int n) {
            return Liquid.forNumber(n);
        }

        public static Liquid forNumber(int n) {
            switch (n) {
                case 0: {
                    return LIQUID_UNSPECIFIED;
                }
                case 1: {
                    return LIQUID_WATER;
                }
                case 2: {
                    return LIQUID_LAVA;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Liquid> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Liquid.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Liquid.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return InLiquidCondition.getDescriptor().getEnumTypes().get(0);
        }

        public static Liquid valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Liquid.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Liquid(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Liquid>(){

                @Override
                public Liquid findValueByNumber(int n) {
                    return Liquid.forNumber(n);
                }
            };
            VALUES = Liquid.values();
        }
    }
}

