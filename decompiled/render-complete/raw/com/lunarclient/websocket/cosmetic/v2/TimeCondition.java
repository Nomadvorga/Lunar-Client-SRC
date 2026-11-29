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
import com.lunarclient.websocket.cosmetic.v2.TimeConditionOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class TimeCondition
extends GeneratedMessageV3
implements TimeConditionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int TIME_FIELD_NUMBER = 1;
    private int time_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final TimeCondition DEFAULT_INSTANCE = new TimeCondition();
    private static final Parser<TimeCondition> PARSER = new AbstractParser<TimeCondition>(){

        @Override
        public TimeCondition parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = TimeCondition.newBuilder();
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

    private TimeCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private TimeCondition() {
        super();
        this.time_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new TimeCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_TimeCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_TimeCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(TimeCondition.class, Builder.class);
    }

    @Override
    public int getTimeValue() {
        return this.time_;
    }

    @Override
    public Time getTime() {
        Time time = Time.forNumber(this.time_);
        return time == null ? Time.UNRECOGNIZED : time;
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
        if (this.time_ != Time.TIME_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.time_);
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
        if (this.time_ != Time.TIME_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.time_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TimeCondition)) {
            return super.equals(object);
        }
        TimeCondition timeCondition = (TimeCondition)object;
        if (this.time_ != timeCondition.time_) {
            return false;
        }
        return this.getUnknownFields().equals(timeCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + TimeCondition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.time_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static TimeCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static TimeCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static TimeCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static TimeCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static TimeCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static TimeCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static TimeCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static TimeCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TimeCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static TimeCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TimeCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static TimeCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return TimeCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(TimeCondition timeCondition) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(timeCondition);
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

    public static TimeCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<TimeCondition> parser() {
        return PARSER;
    }

    public Parser<TimeCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public TimeCondition getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements TimeConditionOrBuilder {
        private int bitField0_;
        private int time_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_TimeCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_TimeCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(TimeCondition.class, Builder.class);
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
            this.time_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_TimeCondition_descriptor;
        }

        @Override
        public TimeCondition getDefaultInstanceForType() {
            return TimeCondition.getDefaultInstance();
        }

        @Override
        public TimeCondition build() {
            TimeCondition timeCondition = this.buildPartial();
            if (!timeCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(timeCondition);
            }
            return timeCondition;
        }

        @Override
        public TimeCondition buildPartial() {
            TimeCondition timeCondition = new TimeCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(timeCondition);
            }
            this.onBuilt();
            return timeCondition;
        }

        private void buildPartial0(TimeCondition timeCondition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                timeCondition.time_ = this.time_;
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
            if (message instanceof TimeCondition) {
                return this.mergeFrom((TimeCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(TimeCondition timeCondition) {
            if (timeCondition == TimeCondition.getDefaultInstance()) {
                return this;
            }
            if (timeCondition.time_ != 0) {
                this.setTimeValue(timeCondition.getTimeValue());
            }
            this.mergeUnknownFields(timeCondition.getUnknownFields());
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
                            this.time_ = codedInputStream.readEnum();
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
        public int getTimeValue() {
            return this.time_;
        }

        public Builder setTimeValue(int n) {
            this.time_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public Time getTime() {
            Time time = Time.forNumber(this.time_);
            return time == null ? Time.UNRECOGNIZED : time;
        }

        public Builder setTime(Time time) {
            if (time == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.time_ = time.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearTime() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.time_ = 0;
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

    public static enum Time implements ProtocolMessageEnum
    {
        TIME_UNSPECIFIED(0),
        TIME_DAY(1),
        TIME_NIGHT(2),
        UNRECOGNIZED(-1);

        public static final int TIME_UNSPECIFIED_VALUE = 0;
        public static final int TIME_DAY_VALUE = 1;
        public static final int TIME_NIGHT_VALUE = 2;
        private static final Internal.EnumLiteMap<Time> internalValueMap;
        private static final Time[] VALUES;
        private final int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Time valueOf(int n) {
            return Time.forNumber(n);
        }

        public static Time forNumber(int n) {
            switch (n) {
                case 0: {
                    return TIME_UNSPECIFIED;
                }
                case 1: {
                    return TIME_DAY;
                }
                case 2: {
                    return TIME_NIGHT;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Time> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Time.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Time.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return TimeCondition.getDescriptor().getEnumTypes().get(0);
        }

        public static Time valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Time.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Time(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Time>(){

                @Override
                public Time findValueByNumber(int n) {
                    return Time.forNumber(n);
                }
            };
            VALUES = Time.values();
        }
    }
}

