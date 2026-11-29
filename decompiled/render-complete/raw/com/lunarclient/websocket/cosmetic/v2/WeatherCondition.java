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
import com.lunarclient.websocket.cosmetic.v2.WeatherConditionOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class WeatherCondition
extends GeneratedMessageV3
implements WeatherConditionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int WEATHER_FIELD_NUMBER = 1;
    private int weather_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final WeatherCondition DEFAULT_INSTANCE = new WeatherCondition();
    private static final Parser<WeatherCondition> PARSER = new AbstractParser<WeatherCondition>(){

        @Override
        public WeatherCondition parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = WeatherCondition.newBuilder();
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

    private WeatherCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private WeatherCondition() {
        super();
        this.weather_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new WeatherCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_WeatherCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_WeatherCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(WeatherCondition.class, Builder.class);
    }

    @Override
    public int getWeatherValue() {
        return this.weather_;
    }

    @Override
    public Weather getWeather() {
        Weather weather = Weather.forNumber(this.weather_);
        return weather == null ? Weather.UNRECOGNIZED : weather;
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
        if (this.weather_ != Weather.WEATHER_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.weather_);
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
        if (this.weather_ != Weather.WEATHER_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.weather_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof WeatherCondition)) {
            return super.equals(object);
        }
        WeatherCondition weatherCondition = (WeatherCondition)object;
        if (this.weather_ != weatherCondition.weather_) {
            return false;
        }
        return this.getUnknownFields().equals(weatherCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + WeatherCondition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.weather_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static WeatherCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static WeatherCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static WeatherCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static WeatherCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static WeatherCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static WeatherCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static WeatherCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static WeatherCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static WeatherCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static WeatherCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static WeatherCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static WeatherCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return WeatherCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(WeatherCondition weatherCondition) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(weatherCondition);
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

    public static WeatherCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<WeatherCondition> parser() {
        return PARSER;
    }

    public Parser<WeatherCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public WeatherCondition getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements WeatherConditionOrBuilder {
        private int bitField0_;
        private int weather_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_WeatherCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_WeatherCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(WeatherCondition.class, Builder.class);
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
            this.weather_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_WeatherCondition_descriptor;
        }

        @Override
        public WeatherCondition getDefaultInstanceForType() {
            return WeatherCondition.getDefaultInstance();
        }

        @Override
        public WeatherCondition build() {
            WeatherCondition weatherCondition = this.buildPartial();
            if (!weatherCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(weatherCondition);
            }
            return weatherCondition;
        }

        @Override
        public WeatherCondition buildPartial() {
            WeatherCondition weatherCondition = new WeatherCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(weatherCondition);
            }
            this.onBuilt();
            return weatherCondition;
        }

        private void buildPartial0(WeatherCondition weatherCondition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                weatherCondition.weather_ = this.weather_;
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
            if (message instanceof WeatherCondition) {
                return this.mergeFrom((WeatherCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(WeatherCondition weatherCondition) {
            if (weatherCondition == WeatherCondition.getDefaultInstance()) {
                return this;
            }
            if (weatherCondition.weather_ != 0) {
                this.setWeatherValue(weatherCondition.getWeatherValue());
            }
            this.mergeUnknownFields(weatherCondition.getUnknownFields());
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
                            this.weather_ = codedInputStream.readEnum();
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
        public int getWeatherValue() {
            return this.weather_;
        }

        public Builder setWeatherValue(int n) {
            this.weather_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public Weather getWeather() {
            Weather weather = Weather.forNumber(this.weather_);
            return weather == null ? Weather.UNRECOGNIZED : weather;
        }

        public Builder setWeather(Weather weather) {
            if (weather == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.weather_ = weather.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearWeather() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.weather_ = 0;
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

    public static enum Weather implements ProtocolMessageEnum
    {
        WEATHER_UNSPECIFIED(0),
        WEATHER_RAIN(1),
        WEATHER_SNOW(2),
        WEATHER_THUNDERSTORM(3),
        WEATHER_CLEAR(4),
        UNRECOGNIZED(-1);

        public static final int WEATHER_UNSPECIFIED_VALUE = 0;
        public static final int WEATHER_RAIN_VALUE = 1;
        public static final int WEATHER_SNOW_VALUE = 2;
        public static final int WEATHER_THUNDERSTORM_VALUE = 3;
        public static final int WEATHER_CLEAR_VALUE = 4;
        private static final Internal.EnumLiteMap<Weather> internalValueMap;
        private static final Weather[] VALUES;
        private final int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Weather valueOf(int n) {
            return Weather.forNumber(n);
        }

        public static Weather forNumber(int n) {
            switch (n) {
                case 0: {
                    return WEATHER_UNSPECIFIED;
                }
                case 1: {
                    return WEATHER_RAIN;
                }
                case 2: {
                    return WEATHER_SNOW;
                }
                case 3: {
                    return WEATHER_THUNDERSTORM;
                }
                case 4: {
                    return WEATHER_CLEAR;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Weather> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Weather.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Weather.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return WeatherCondition.getDescriptor().getEnumTypes().get(0);
        }

        public static Weather valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Weather.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Weather(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Weather>(){

                @Override
                public Weather findValueByNumber(int n) {
                    return Weather.forNumber(n);
                }
            };
            VALUES = Weather.values();
        }
    }
}

