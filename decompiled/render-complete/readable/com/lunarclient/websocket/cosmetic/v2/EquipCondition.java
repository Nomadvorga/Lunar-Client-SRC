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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v2.BiomeTemperatureCondition;
import com.lunarclient.websocket.cosmetic.v2.BiomeTemperatureConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.DimensionCondition;
import com.lunarclient.websocket.cosmetic.v2.DimensionConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.EquipConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.InLiquidCondition;
import com.lunarclient.websocket.cosmetic.v2.InLiquidConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.MovementStateCondition;
import com.lunarclient.websocket.cosmetic.v2.MovementStateConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OnFireCondition;
import com.lunarclient.websocket.cosmetic.v2.OnFireConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.PassengerOfEntityCondition;
import com.lunarclient.websocket.cosmetic.v2.PassengerOfEntityConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.RadioPlayingCondition;
import com.lunarclient.websocket.cosmetic.v2.RadioPlayingConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServerCondition;
import com.lunarclient.websocket.cosmetic.v2.ServerConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.TimeCondition;
import com.lunarclient.websocket.cosmetic.v2.TimeConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.WeatherCondition;
import com.lunarclient.websocket.cosmetic.v2.WeatherConditionOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EquipCondition
extends GeneratedMessageV3
implements EquipConditionOrBuilder {
    final private static long serialVersionUID = 0L;
    private int conditionCase_ = 0;
    private Object condition_;
    final public static int DIMENSION_FIELD_NUMBER = 1;
    final public static int WEATHER_FIELD_NUMBER = 2;
    final public static int BIOME_TEMPERATURE_FIELD_NUMBER = 3;
    final public static int PASSENGER_OF_ENTITY_FIELD_NUMBER = 4;
    final public static int MOVEMENT_STATE_FIELD_NUMBER = 5;
    final public static int IN_LIQUID_FIELD_NUMBER = 6;
    final public static int RADIO_PLAYING_FIELD_NUMBER = 7;
    final public static int ON_FIRE_FIELD_NUMBER = 8;
    final public static int SERVER_FIELD_NUMBER = 9;
    final public static int TIME_FIELD_NUMBER = 10;
    private byte memoizedIsInitialized = -1;
    final private static EquipCondition DEFAULT_INSTANCE = new EquipCondition();
    final private static Parser<EquipCondition> PARSER = new AbstractParser<EquipCondition>(){

        @Override
        public EquipCondition com_lunarclient_websocket_cosmetic_v2_EquipCondition_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EquipCondition.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EquipCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EquipCondition() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EquipCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquipCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquipCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(EquipCondition.class, Builder.class);
    }

    @Override
    public ConditionCase getConditionCase() {
        return ConditionCase.forNumber(this.conditionCase_);
    }

    @Override
    public boolean hasDimension() {
        return this.conditionCase_ == 1;
    }

    @Override
    public DimensionCondition getDimension() {
        if (this.conditionCase_ == 1) {
            return (DimensionCondition)this.condition_;
        }
        return DimensionCondition.getDefaultInstance();
    }

    @Override
    public DimensionConditionOrBuilder getDimensionOrBuilder() {
        if (this.conditionCase_ == 1) {
            return (DimensionCondition)this.condition_;
        }
        return DimensionCondition.getDefaultInstance();
    }

    @Override
    public boolean hasWeather() {
        return this.conditionCase_ == 2;
    }

    @Override
    public WeatherCondition getWeather() {
        if (this.conditionCase_ == 2) {
            return (WeatherCondition)this.condition_;
        }
        return WeatherCondition.getDefaultInstance();
    }

    @Override
    public WeatherConditionOrBuilder getWeatherOrBuilder() {
        if (this.conditionCase_ == 2) {
            return (WeatherCondition)this.condition_;
        }
        return WeatherCondition.getDefaultInstance();
    }

    @Override
    public boolean hasBiomeTemperature() {
        return this.conditionCase_ == 3;
    }

    @Override
    public BiomeTemperatureCondition getBiomeTemperature() {
        if (this.conditionCase_ == 3) {
            return (BiomeTemperatureCondition)this.condition_;
        }
        return BiomeTemperatureCondition.getDefaultInstance();
    }

    @Override
    public BiomeTemperatureConditionOrBuilder getBiomeTemperatureOrBuilder() {
        if (this.conditionCase_ == 3) {
            return (BiomeTemperatureCondition)this.condition_;
        }
        return BiomeTemperatureCondition.getDefaultInstance();
    }

    @Override
    public boolean hasPassengerOfEntity() {
        return this.conditionCase_ == 4;
    }

    @Override
    public PassengerOfEntityCondition getPassengerOfEntity() {
        if (this.conditionCase_ == 4) {
            return (PassengerOfEntityCondition)this.condition_;
        }
        return PassengerOfEntityCondition.getDefaultInstance();
    }

    @Override
    public PassengerOfEntityConditionOrBuilder getPassengerOfEntityOrBuilder() {
        if (this.conditionCase_ == 4) {
            return (PassengerOfEntityCondition)this.condition_;
        }
        return PassengerOfEntityCondition.getDefaultInstance();
    }

    @Override
    public boolean hasMovementState() {
        return this.conditionCase_ == 5;
    }

    @Override
    public MovementStateCondition getMovementState() {
        if (this.conditionCase_ == 5) {
            return (MovementStateCondition)this.condition_;
        }
        return MovementStateCondition.getDefaultInstance();
    }

    @Override
    public MovementStateConditionOrBuilder getMovementStateOrBuilder() {
        if (this.conditionCase_ == 5) {
            return (MovementStateCondition)this.condition_;
        }
        return MovementStateCondition.getDefaultInstance();
    }

    @Override
    public boolean hasInLiquid() {
        return this.conditionCase_ == 6;
    }

    @Override
    public InLiquidCondition getInLiquid() {
        if (this.conditionCase_ == 6) {
            return (InLiquidCondition)this.condition_;
        }
        return InLiquidCondition.getDefaultInstance();
    }

    @Override
    public InLiquidConditionOrBuilder getInLiquidOrBuilder() {
        if (this.conditionCase_ == 6) {
            return (InLiquidCondition)this.condition_;
        }
        return InLiquidCondition.getDefaultInstance();
    }

    @Override
    public boolean hasRadioPlaying() {
        return this.conditionCase_ == 7;
    }

    @Override
    public RadioPlayingCondition getRadioPlaying() {
        if (this.conditionCase_ == 7) {
            return (RadioPlayingCondition)this.condition_;
        }
        return RadioPlayingCondition.getDefaultInstance();
    }

    @Override
    public RadioPlayingConditionOrBuilder getRadioPlayingOrBuilder() {
        if (this.conditionCase_ == 7) {
            return (RadioPlayingCondition)this.condition_;
        }
        return RadioPlayingCondition.getDefaultInstance();
    }

    @Override
    public boolean hasOnFire() {
        return this.conditionCase_ == 8;
    }

    @Override
    public OnFireCondition getOnFire() {
        if (this.conditionCase_ == 8) {
            return (OnFireCondition)this.condition_;
        }
        return OnFireCondition.getDefaultInstance();
    }

    @Override
    public OnFireConditionOrBuilder getOnFireOrBuilder() {
        if (this.conditionCase_ == 8) {
            return (OnFireCondition)this.condition_;
        }
        return OnFireCondition.getDefaultInstance();
    }

    @Override
    public boolean hasServer() {
        return this.conditionCase_ == 9;
    }

    @Override
    public ServerCondition getServer() {
        if (this.conditionCase_ == 9) {
            return (ServerCondition)this.condition_;
        }
        return ServerCondition.getDefaultInstance();
    }

    @Override
    public ServerConditionOrBuilder getServerOrBuilder() {
        if (this.conditionCase_ == 9) {
            return (ServerCondition)this.condition_;
        }
        return ServerCondition.getDefaultInstance();
    }

    @Override
    public boolean hasTime() {
        return this.conditionCase_ == 10;
    }

    @Override
    public TimeCondition getTime() {
        if (this.conditionCase_ == 10) {
            return (TimeCondition)this.condition_;
        }
        return TimeCondition.getDefaultInstance();
    }

    @Override
    public TimeConditionOrBuilder getTimeOrBuilder() {
        if (this.conditionCase_ == 10) {
            return (TimeCondition)this.condition_;
        }
        return TimeCondition.getDefaultInstance();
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
        if (this.conditionCase_ == 1) {
            codedOutputStream.writeMessage(1, (DimensionCondition)this.condition_);
        }
        if (this.conditionCase_ == 2) {
            codedOutputStream.writeMessage(2, (WeatherCondition)this.condition_);
        }
        if (this.conditionCase_ == 3) {
            codedOutputStream.writeMessage(3, (BiomeTemperatureCondition)this.condition_);
        }
        if (this.conditionCase_ == 4) {
            codedOutputStream.writeMessage(4, (PassengerOfEntityCondition)this.condition_);
        }
        if (this.conditionCase_ == 5) {
            codedOutputStream.writeMessage(5, (MovementStateCondition)this.condition_);
        }
        if (this.conditionCase_ == 6) {
            codedOutputStream.writeMessage(6, (InLiquidCondition)this.condition_);
        }
        if (this.conditionCase_ == 7) {
            codedOutputStream.writeMessage(7, (RadioPlayingCondition)this.condition_);
        }
        if (this.conditionCase_ == 8) {
            codedOutputStream.writeMessage(8, (OnFireCondition)this.condition_);
        }
        if (this.conditionCase_ == 9) {
            codedOutputStream.writeMessage(9, (ServerCondition)this.condition_);
        }
        if (this.conditionCase_ == 10) {
            codedOutputStream.writeMessage(10, (TimeCondition)this.condition_);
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
        if (this.conditionCase_ == 1) {
            n += CodedOutputStream.computeMessageSize(1, (DimensionCondition)this.condition_);
        }
        if (this.conditionCase_ == 2) {
            n += CodedOutputStream.computeMessageSize(2, (WeatherCondition)this.condition_);
        }
        if (this.conditionCase_ == 3) {
            n += CodedOutputStream.computeMessageSize(3, (BiomeTemperatureCondition)this.condition_);
        }
        if (this.conditionCase_ == 4) {
            n += CodedOutputStream.computeMessageSize(4, (PassengerOfEntityCondition)this.condition_);
        }
        if (this.conditionCase_ == 5) {
            n += CodedOutputStream.computeMessageSize(5, (MovementStateCondition)this.condition_);
        }
        if (this.conditionCase_ == 6) {
            n += CodedOutputStream.computeMessageSize(6, (InLiquidCondition)this.condition_);
        }
        if (this.conditionCase_ == 7) {
            n += CodedOutputStream.computeMessageSize(7, (RadioPlayingCondition)this.condition_);
        }
        if (this.conditionCase_ == 8) {
            n += CodedOutputStream.computeMessageSize(8, (OnFireCondition)this.condition_);
        }
        if (this.conditionCase_ == 9) {
            n += CodedOutputStream.computeMessageSize(9, (ServerCondition)this.condition_);
        }
        if (this.conditionCase_ == 10) {
            n += CodedOutputStream.computeMessageSize(10, (TimeCondition)this.condition_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EquipCondition)) {
            return super.equals(object);
        }
        EquipCondition equipCondition = (EquipCondition)object;
        if (!this.getConditionCase().equals(equipCondition.getConditionCase())) {
            return false;
        }
        switch (this.conditionCase_) {
            case 1: {
                if (this.getDimension().equals(equipCondition.getDimension())) break;
                return false;
            }
            case 2: {
                if (this.getWeather().equals(equipCondition.getWeather())) break;
                return false;
            }
            case 3: {
                if (this.getBiomeTemperature().equals(equipCondition.getBiomeTemperature())) break;
                return false;
            }
            case 4: {
                if (this.getPassengerOfEntity().equals(equipCondition.getPassengerOfEntity())) break;
                return false;
            }
            case 5: {
                if (this.getMovementState().equals(equipCondition.getMovementState())) break;
                return false;
            }
            case 6: {
                if (this.getInLiquid().equals(equipCondition.getInLiquid())) break;
                return false;
            }
            case 7: {
                if (this.getRadioPlaying().equals(equipCondition.getRadioPlaying())) break;
                return false;
            }
            case 8: {
                if (this.getOnFire().equals(equipCondition.getOnFire())) break;
                return false;
            }
            case 9: {
                if (this.getServer().equals(equipCondition.getServer())) break;
                return false;
            }
            case 10: {
                if (this.getTime().equals(equipCondition.getTime())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(equipCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EquipCondition.getDescriptor().hashCode();
        switch (this.conditionCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getDimension().hashCode();
                break;
            }
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getWeather().hashCode();
                break;
            }
            case 3: {
                n = 37 * n + 3;
                n = 53 * n + this.getBiomeTemperature().hashCode();
                break;
            }
            case 4: {
                n = 37 * n + 4;
                n = 53 * n + this.getPassengerOfEntity().hashCode();
                break;
            }
            case 5: {
                n = 37 * n + 5;
                n = 53 * n + this.getMovementState().hashCode();
                break;
            }
            case 6: {
                n = 37 * n + 6;
                n = 53 * n + this.getInLiquid().hashCode();
                break;
            }
            case 7: {
                n = 37 * n + 7;
                n = 53 * n + this.getRadioPlaying().hashCode();
                break;
            }
            case 8: {
                n = 37 * n + 8;
                n = 53 * n + this.getOnFire().hashCode();
                break;
            }
            case 9: {
                n = 37 * n + 9;
                n = 53 * n + this.getServer().hashCode();
                break;
            }
            case 10: {
                n = 37 * n + 10;
                n = 53 * n + this.getTime().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EquipCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EquipCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EquipCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EquipCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EquipCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EquipCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EquipCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EquipCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquipCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EquipCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquipCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EquipCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_newBuilderForType() {
        return EquipCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_toBuilder();
    }

    public static Builder newBuilder(EquipCondition equipCondition) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_toBuilder().mergeFrom(equipCondition);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EquipCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EquipCondition> parser() {
        return PARSER;
    }

    public Parser<EquipCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public EquipCondition com_lunarclient_websocket_cosmetic_v2_EquipCondition_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EquipConditionOrBuilder {
        private int conditionCase_ = 0;
        private Object condition_;
        private int bitField0_;
        private SingleFieldBuilderV3<DimensionCondition, DimensionCondition.Builder, DimensionConditionOrBuilder> dimensionBuilder_;
        private SingleFieldBuilderV3<WeatherCondition, WeatherCondition.Builder, WeatherConditionOrBuilder> weatherBuilder_;
        private SingleFieldBuilderV3<BiomeTemperatureCondition, BiomeTemperatureCondition.Builder, BiomeTemperatureConditionOrBuilder> biomeTemperatureBuilder_;
        private SingleFieldBuilderV3<PassengerOfEntityCondition, PassengerOfEntityCondition.Builder, PassengerOfEntityConditionOrBuilder> passengerOfEntityBuilder_;
        private SingleFieldBuilderV3<MovementStateCondition, MovementStateCondition.Builder, MovementStateConditionOrBuilder> movementStateBuilder_;
        private SingleFieldBuilderV3<InLiquidCondition, InLiquidCondition.Builder, InLiquidConditionOrBuilder> inLiquidBuilder_;
        private SingleFieldBuilderV3<RadioPlayingCondition, RadioPlayingCondition.Builder, RadioPlayingConditionOrBuilder> radioPlayingBuilder_;
        private SingleFieldBuilderV3<OnFireCondition, OnFireCondition.Builder, OnFireConditionOrBuilder> onFireBuilder_;
        private SingleFieldBuilderV3<ServerCondition, ServerCondition.Builder, ServerConditionOrBuilder> serverBuilder_;
        private SingleFieldBuilderV3<TimeCondition, TimeCondition.Builder, TimeConditionOrBuilder> timeBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquipCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquipCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(EquipCondition.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.dimensionBuilder_ != null) {
                this.dimensionBuilder_.clear();
            }
            if (this.weatherBuilder_ != null) {
                this.weatherBuilder_.clear();
            }
            if (this.biomeTemperatureBuilder_ != null) {
                this.biomeTemperatureBuilder_.clear();
            }
            if (this.passengerOfEntityBuilder_ != null) {
                this.passengerOfEntityBuilder_.clear();
            }
            if (this.movementStateBuilder_ != null) {
                this.movementStateBuilder_.clear();
            }
            if (this.inLiquidBuilder_ != null) {
                this.inLiquidBuilder_.clear();
            }
            if (this.radioPlayingBuilder_ != null) {
                this.radioPlayingBuilder_.clear();
            }
            if (this.onFireBuilder_ != null) {
                this.onFireBuilder_.clear();
            }
            if (this.serverBuilder_ != null) {
                this.serverBuilder_.clear();
            }
            if (this.timeBuilder_ != null) {
                this.timeBuilder_.clear();
            }
            this.conditionCase_ = 0;
            this.condition_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquipCondition_descriptor;
        }

        @Override
        public EquipCondition com_lunarclient_websocket_cosmetic_v2_EquipCondition_getDefaultInstanceForType() {
            return EquipCondition.getDefaultInstance();
        }

        @Override
        public EquipCondition com_lunarclient_websocket_cosmetic_v2_EquipCondition_build() {
            EquipCondition equipCondition = this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial();
            if (!equipCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(equipCondition);
            }
            return equipCondition;
        }

        @Override
        public EquipCondition com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial() {
            EquipCondition equipCondition = new EquipCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(equipCondition);
            }
            this.buildPartialOneofs(equipCondition);
            this.onBuilt();
            return equipCondition;
        }

        private void buildPartial0(EquipCondition equipCondition) {
            int n = this.bitField0_;
        }

        private void buildPartialOneofs(EquipCondition equipCondition) {
            equipCondition.conditionCase_ = this.conditionCase_;
            equipCondition.condition_ = this.condition_;
            if (this.conditionCase_ == 1 && this.dimensionBuilder_ != null) {
                equipCondition.condition_ = this.dimensionBuilder_.build();
            }
            if (this.conditionCase_ == 2 && this.weatherBuilder_ != null) {
                equipCondition.condition_ = this.weatherBuilder_.build();
            }
            if (this.conditionCase_ == 3 && this.biomeTemperatureBuilder_ != null) {
                equipCondition.condition_ = this.biomeTemperatureBuilder_.build();
            }
            if (this.conditionCase_ == 4 && this.passengerOfEntityBuilder_ != null) {
                equipCondition.condition_ = this.passengerOfEntityBuilder_.build();
            }
            if (this.conditionCase_ == 5 && this.movementStateBuilder_ != null) {
                equipCondition.condition_ = this.movementStateBuilder_.build();
            }
            if (this.conditionCase_ == 6 && this.inLiquidBuilder_ != null) {
                equipCondition.condition_ = this.inLiquidBuilder_.build();
            }
            if (this.conditionCase_ == 7 && this.radioPlayingBuilder_ != null) {
                equipCondition.condition_ = this.radioPlayingBuilder_.build();
            }
            if (this.conditionCase_ == 8 && this.onFireBuilder_ != null) {
                equipCondition.condition_ = this.onFireBuilder_.build();
            }
            if (this.conditionCase_ == 9 && this.serverBuilder_ != null) {
                equipCondition.condition_ = this.serverBuilder_.build();
            }
            if (this.conditionCase_ == 10 && this.timeBuilder_ != null) {
                equipCondition.condition_ = this.timeBuilder_.build();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(Message message) {
            if (message instanceof EquipCondition) {
                return this.mergeFrom((EquipCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EquipCondition equipCondition) {
            if (equipCondition == EquipCondition.getDefaultInstance()) {
                return this;
            }
            switch (equipCondition.getConditionCase()) {
                case DIMENSION: {
                    this.mergeDimension(equipCondition.getDimension());
                    break;
                }
                case WEATHER: {
                    this.mergeWeather(equipCondition.getWeather());
                    break;
                }
                case BIOME_TEMPERATURE: {
                    this.mergeBiomeTemperature(equipCondition.getBiomeTemperature());
                    break;
                }
                case PASSENGER_OF_ENTITY: {
                    this.mergePassengerOfEntity(equipCondition.getPassengerOfEntity());
                    break;
                }
                case MOVEMENT_STATE: {
                    this.mergeMovementState(equipCondition.getMovementState());
                    break;
                }
                case IN_LIQUID: {
                    this.mergeInLiquid(equipCondition.getInLiquid());
                    break;
                }
                case RADIO_PLAYING: {
                    this.mergeRadioPlaying(equipCondition.getRadioPlaying());
                    break;
                }
                case ON_FIRE: {
                    this.mergeOnFire(equipCondition.getOnFire());
                    break;
                }
                case SERVER: {
                    this.mergeServer(equipCondition.getServer());
                    break;
                }
                case TIME: {
                    this.mergeTime(equipCondition.getTime());
                    break;
                }
            }
            this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeUnknownFields(equipCondition.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block18: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block18;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getDimensionFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 1;
                            continue block18;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getWeatherFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 2;
                            continue block18;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getBiomeTemperatureFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 3;
                            continue block18;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getPassengerOfEntityFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 4;
                            continue block18;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getMovementStateFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 5;
                            continue block18;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getInLiquidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 6;
                            continue block18;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getRadioPlayingFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 7;
                            continue block18;
                        }
                        case 66: {
                            codedInputStream.readMessage(this.getOnFireFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 8;
                            continue block18;
                        }
                        case 74: {
                            codedInputStream.readMessage(this.getServerFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 9;
                            continue block18;
                        }
                        case 82: {
                            codedInputStream.readMessage(this.getTimeFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.conditionCase_ = 10;
                            continue block18;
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
        public ConditionCase getConditionCase() {
            return ConditionCase.forNumber(this.conditionCase_);
        }

        public Builder clearCondition() {
            this.conditionCase_ = 0;
            this.condition_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasDimension() {
            return this.conditionCase_ == 1;
        }

        @Override
        public DimensionCondition getDimension() {
            if (this.dimensionBuilder_ == null) {
                if (this.conditionCase_ == 1) {
                    return (DimensionCondition)this.condition_;
                }
                return DimensionCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 1) {
                return this.dimensionBuilder_.getMessage();
            }
            return DimensionCondition.getDefaultInstance();
        }

        public Builder setDimension(DimensionCondition dimensionCondition) {
            if (this.dimensionBuilder_ == null) {
                if (dimensionCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = dimensionCondition;
                this.onChanged();
            } else {
                this.dimensionBuilder_.setMessage(dimensionCondition);
            }
            this.conditionCase_ = 1;
            return this;
        }

        public Builder setDimension(DimensionCondition.Builder builder) {
            if (this.dimensionBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_DimensionCondition_build();
                this.onChanged();
            } else {
                this.dimensionBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_DimensionCondition_build());
            }
            this.conditionCase_ = 1;
            return this;
        }

        public Builder mergeDimension(DimensionCondition dimensionCondition) {
            if (this.dimensionBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 1 && this.condition_ != DimensionCondition.getDefaultInstance() ? DimensionCondition.newBuilder((DimensionCondition)this.condition_).mergeFrom(dimensionCondition).com_lunarclient_websocket_cosmetic_v2_DimensionCondition_buildPartial() : dimensionCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 1) {
                this.dimensionBuilder_.mergeFrom(dimensionCondition);
            } else {
                this.dimensionBuilder_.setMessage(dimensionCondition);
            }
            this.conditionCase_ = 1;
            return this;
        }

        public Builder clearDimension() {
            if (this.dimensionBuilder_ == null) {
                if (this.conditionCase_ == 1) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 1) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.dimensionBuilder_.clear();
            }
            return this;
        }

        public DimensionCondition.Builder getDimensionBuilder() {
            return this.getDimensionFieldBuilder().getBuilder();
        }

        @Override
        public DimensionConditionOrBuilder getDimensionOrBuilder() {
            if (this.conditionCase_ == 1 && this.dimensionBuilder_ != null) {
                return this.dimensionBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 1) {
                return (DimensionCondition)this.condition_;
            }
            return DimensionCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<DimensionCondition, DimensionCondition.Builder, DimensionConditionOrBuilder> getDimensionFieldBuilder() {
            if (this.dimensionBuilder_ == null) {
                if (this.conditionCase_ != 1) {
                    this.condition_ = DimensionCondition.getDefaultInstance();
                }
                this.dimensionBuilder_ = new SingleFieldBuilderV3((DimensionCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 1;
            this.onChanged();
            return this.dimensionBuilder_;
        }

        @Override
        public boolean hasWeather() {
            return this.conditionCase_ == 2;
        }

        @Override
        public WeatherCondition getWeather() {
            if (this.weatherBuilder_ == null) {
                if (this.conditionCase_ == 2) {
                    return (WeatherCondition)this.condition_;
                }
                return WeatherCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 2) {
                return this.weatherBuilder_.getMessage();
            }
            return WeatherCondition.getDefaultInstance();
        }

        public Builder setWeather(WeatherCondition weatherCondition) {
            if (this.weatherBuilder_ == null) {
                if (weatherCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = weatherCondition;
                this.onChanged();
            } else {
                this.weatherBuilder_.setMessage(weatherCondition);
            }
            this.conditionCase_ = 2;
            return this;
        }

        public Builder setWeather(WeatherCondition.Builder builder) {
            if (this.weatherBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_WeatherCondition_build();
                this.onChanged();
            } else {
                this.weatherBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_WeatherCondition_build());
            }
            this.conditionCase_ = 2;
            return this;
        }

        public Builder mergeWeather(WeatherCondition weatherCondition) {
            if (this.weatherBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 2 && this.condition_ != WeatherCondition.getDefaultInstance() ? WeatherCondition.newBuilder((WeatherCondition)this.condition_).mergeFrom(weatherCondition).com_lunarclient_websocket_cosmetic_v2_WeatherCondition_buildPartial() : weatherCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 2) {
                this.weatherBuilder_.mergeFrom(weatherCondition);
            } else {
                this.weatherBuilder_.setMessage(weatherCondition);
            }
            this.conditionCase_ = 2;
            return this;
        }

        public Builder clearWeather() {
            if (this.weatherBuilder_ == null) {
                if (this.conditionCase_ == 2) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 2) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.weatherBuilder_.clear();
            }
            return this;
        }

        public WeatherCondition.Builder getWeatherBuilder() {
            return this.getWeatherFieldBuilder().getBuilder();
        }

        @Override
        public WeatherConditionOrBuilder getWeatherOrBuilder() {
            if (this.conditionCase_ == 2 && this.weatherBuilder_ != null) {
                return this.weatherBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 2) {
                return (WeatherCondition)this.condition_;
            }
            return WeatherCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<WeatherCondition, WeatherCondition.Builder, WeatherConditionOrBuilder> getWeatherFieldBuilder() {
            if (this.weatherBuilder_ == null) {
                if (this.conditionCase_ != 2) {
                    this.condition_ = WeatherCondition.getDefaultInstance();
                }
                this.weatherBuilder_ = new SingleFieldBuilderV3((WeatherCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 2;
            this.onChanged();
            return this.weatherBuilder_;
        }

        @Override
        public boolean hasBiomeTemperature() {
            return this.conditionCase_ == 3;
        }

        @Override
        public BiomeTemperatureCondition getBiomeTemperature() {
            if (this.biomeTemperatureBuilder_ == null) {
                if (this.conditionCase_ == 3) {
                    return (BiomeTemperatureCondition)this.condition_;
                }
                return BiomeTemperatureCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 3) {
                return this.biomeTemperatureBuilder_.getMessage();
            }
            return BiomeTemperatureCondition.getDefaultInstance();
        }

        public Builder setBiomeTemperature(BiomeTemperatureCondition biomeTemperatureCondition) {
            if (this.biomeTemperatureBuilder_ == null) {
                if (biomeTemperatureCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = biomeTemperatureCondition;
                this.onChanged();
            } else {
                this.biomeTemperatureBuilder_.setMessage(biomeTemperatureCondition);
            }
            this.conditionCase_ = 3;
            return this;
        }

        public Builder setBiomeTemperature(BiomeTemperatureCondition.Builder builder) {
            if (this.biomeTemperatureBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_build();
                this.onChanged();
            } else {
                this.biomeTemperatureBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_build());
            }
            this.conditionCase_ = 3;
            return this;
        }

        public Builder mergeBiomeTemperature(BiomeTemperatureCondition biomeTemperatureCondition) {
            if (this.biomeTemperatureBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 3 && this.condition_ != BiomeTemperatureCondition.getDefaultInstance() ? BiomeTemperatureCondition.newBuilder((BiomeTemperatureCondition)this.condition_).mergeFrom(biomeTemperatureCondition).com_lunarclient_websocket_cosmetic_v2_BiomeTemperatureCondition_buildPartial() : biomeTemperatureCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 3) {
                this.biomeTemperatureBuilder_.mergeFrom(biomeTemperatureCondition);
            } else {
                this.biomeTemperatureBuilder_.setMessage(biomeTemperatureCondition);
            }
            this.conditionCase_ = 3;
            return this;
        }

        public Builder clearBiomeTemperature() {
            if (this.biomeTemperatureBuilder_ == null) {
                if (this.conditionCase_ == 3) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 3) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.biomeTemperatureBuilder_.clear();
            }
            return this;
        }

        public BiomeTemperatureCondition.Builder getBiomeTemperatureBuilder() {
            return this.getBiomeTemperatureFieldBuilder().getBuilder();
        }

        @Override
        public BiomeTemperatureConditionOrBuilder getBiomeTemperatureOrBuilder() {
            if (this.conditionCase_ == 3 && this.biomeTemperatureBuilder_ != null) {
                return this.biomeTemperatureBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 3) {
                return (BiomeTemperatureCondition)this.condition_;
            }
            return BiomeTemperatureCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<BiomeTemperatureCondition, BiomeTemperatureCondition.Builder, BiomeTemperatureConditionOrBuilder> getBiomeTemperatureFieldBuilder() {
            if (this.biomeTemperatureBuilder_ == null) {
                if (this.conditionCase_ != 3) {
                    this.condition_ = BiomeTemperatureCondition.getDefaultInstance();
                }
                this.biomeTemperatureBuilder_ = new SingleFieldBuilderV3((BiomeTemperatureCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 3;
            this.onChanged();
            return this.biomeTemperatureBuilder_;
        }

        @Override
        public boolean hasPassengerOfEntity() {
            return this.conditionCase_ == 4;
        }

        @Override
        public PassengerOfEntityCondition getPassengerOfEntity() {
            if (this.passengerOfEntityBuilder_ == null) {
                if (this.conditionCase_ == 4) {
                    return (PassengerOfEntityCondition)this.condition_;
                }
                return PassengerOfEntityCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 4) {
                return this.passengerOfEntityBuilder_.getMessage();
            }
            return PassengerOfEntityCondition.getDefaultInstance();
        }

        public Builder setPassengerOfEntity(PassengerOfEntityCondition passengerOfEntityCondition) {
            if (this.passengerOfEntityBuilder_ == null) {
                if (passengerOfEntityCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = passengerOfEntityCondition;
                this.onChanged();
            } else {
                this.passengerOfEntityBuilder_.setMessage(passengerOfEntityCondition);
            }
            this.conditionCase_ = 4;
            return this;
        }

        public Builder setPassengerOfEntity(PassengerOfEntityCondition.Builder builder) {
            if (this.passengerOfEntityBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_build();
                this.onChanged();
            } else {
                this.passengerOfEntityBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_build());
            }
            this.conditionCase_ = 4;
            return this;
        }

        public Builder mergePassengerOfEntity(PassengerOfEntityCondition passengerOfEntityCondition) {
            if (this.passengerOfEntityBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 4 && this.condition_ != PassengerOfEntityCondition.getDefaultInstance() ? PassengerOfEntityCondition.newBuilder((PassengerOfEntityCondition)this.condition_).mergeFrom(passengerOfEntityCondition).com_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_buildPartial() : passengerOfEntityCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 4) {
                this.passengerOfEntityBuilder_.mergeFrom(passengerOfEntityCondition);
            } else {
                this.passengerOfEntityBuilder_.setMessage(passengerOfEntityCondition);
            }
            this.conditionCase_ = 4;
            return this;
        }

        public Builder clearPassengerOfEntity() {
            if (this.passengerOfEntityBuilder_ == null) {
                if (this.conditionCase_ == 4) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 4) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.passengerOfEntityBuilder_.clear();
            }
            return this;
        }

        public PassengerOfEntityCondition.Builder getPassengerOfEntityBuilder() {
            return this.getPassengerOfEntityFieldBuilder().getBuilder();
        }

        @Override
        public PassengerOfEntityConditionOrBuilder getPassengerOfEntityOrBuilder() {
            if (this.conditionCase_ == 4 && this.passengerOfEntityBuilder_ != null) {
                return this.passengerOfEntityBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 4) {
                return (PassengerOfEntityCondition)this.condition_;
            }
            return PassengerOfEntityCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<PassengerOfEntityCondition, PassengerOfEntityCondition.Builder, PassengerOfEntityConditionOrBuilder> getPassengerOfEntityFieldBuilder() {
            if (this.passengerOfEntityBuilder_ == null) {
                if (this.conditionCase_ != 4) {
                    this.condition_ = PassengerOfEntityCondition.getDefaultInstance();
                }
                this.passengerOfEntityBuilder_ = new SingleFieldBuilderV3((PassengerOfEntityCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 4;
            this.onChanged();
            return this.passengerOfEntityBuilder_;
        }

        @Override
        public boolean hasMovementState() {
            return this.conditionCase_ == 5;
        }

        @Override
        public MovementStateCondition getMovementState() {
            if (this.movementStateBuilder_ == null) {
                if (this.conditionCase_ == 5) {
                    return (MovementStateCondition)this.condition_;
                }
                return MovementStateCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 5) {
                return this.movementStateBuilder_.getMessage();
            }
            return MovementStateCondition.getDefaultInstance();
        }

        public Builder setMovementState(MovementStateCondition movementStateCondition) {
            if (this.movementStateBuilder_ == null) {
                if (movementStateCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = movementStateCondition;
                this.onChanged();
            } else {
                this.movementStateBuilder_.setMessage(movementStateCondition);
            }
            this.conditionCase_ = 5;
            return this;
        }

        public Builder setMovementState(MovementStateCondition.Builder builder) {
            if (this.movementStateBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_build();
                this.onChanged();
            } else {
                this.movementStateBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_build());
            }
            this.conditionCase_ = 5;
            return this;
        }

        public Builder mergeMovementState(MovementStateCondition movementStateCondition) {
            if (this.movementStateBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 5 && this.condition_ != MovementStateCondition.getDefaultInstance() ? MovementStateCondition.newBuilder((MovementStateCondition)this.condition_).mergeFrom(movementStateCondition).com_lunarclient_websocket_cosmetic_v2_MovementStateCondition_buildPartial() : movementStateCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 5) {
                this.movementStateBuilder_.mergeFrom(movementStateCondition);
            } else {
                this.movementStateBuilder_.setMessage(movementStateCondition);
            }
            this.conditionCase_ = 5;
            return this;
        }

        public Builder clearMovementState() {
            if (this.movementStateBuilder_ == null) {
                if (this.conditionCase_ == 5) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 5) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.movementStateBuilder_.clear();
            }
            return this;
        }

        public MovementStateCondition.Builder getMovementStateBuilder() {
            return this.getMovementStateFieldBuilder().getBuilder();
        }

        @Override
        public MovementStateConditionOrBuilder getMovementStateOrBuilder() {
            if (this.conditionCase_ == 5 && this.movementStateBuilder_ != null) {
                return this.movementStateBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 5) {
                return (MovementStateCondition)this.condition_;
            }
            return MovementStateCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<MovementStateCondition, MovementStateCondition.Builder, MovementStateConditionOrBuilder> getMovementStateFieldBuilder() {
            if (this.movementStateBuilder_ == null) {
                if (this.conditionCase_ != 5) {
                    this.condition_ = MovementStateCondition.getDefaultInstance();
                }
                this.movementStateBuilder_ = new SingleFieldBuilderV3((MovementStateCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 5;
            this.onChanged();
            return this.movementStateBuilder_;
        }

        @Override
        public boolean hasInLiquid() {
            return this.conditionCase_ == 6;
        }

        @Override
        public InLiquidCondition getInLiquid() {
            if (this.inLiquidBuilder_ == null) {
                if (this.conditionCase_ == 6) {
                    return (InLiquidCondition)this.condition_;
                }
                return InLiquidCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 6) {
                return this.inLiquidBuilder_.getMessage();
            }
            return InLiquidCondition.getDefaultInstance();
        }

        public Builder setInLiquid(InLiquidCondition inLiquidCondition) {
            if (this.inLiquidBuilder_ == null) {
                if (inLiquidCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = inLiquidCondition;
                this.onChanged();
            } else {
                this.inLiquidBuilder_.setMessage(inLiquidCondition);
            }
            this.conditionCase_ = 6;
            return this;
        }

        public Builder setInLiquid(InLiquidCondition.Builder builder) {
            if (this.inLiquidBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_InLiquidCondition_build();
                this.onChanged();
            } else {
                this.inLiquidBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_InLiquidCondition_build());
            }
            this.conditionCase_ = 6;
            return this;
        }

        public Builder mergeInLiquid(InLiquidCondition inLiquidCondition) {
            if (this.inLiquidBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 6 && this.condition_ != InLiquidCondition.getDefaultInstance() ? InLiquidCondition.newBuilder((InLiquidCondition)this.condition_).mergeFrom(inLiquidCondition).com_lunarclient_websocket_cosmetic_v2_InLiquidCondition_buildPartial() : inLiquidCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 6) {
                this.inLiquidBuilder_.mergeFrom(inLiquidCondition);
            } else {
                this.inLiquidBuilder_.setMessage(inLiquidCondition);
            }
            this.conditionCase_ = 6;
            return this;
        }

        public Builder clearInLiquid() {
            if (this.inLiquidBuilder_ == null) {
                if (this.conditionCase_ == 6) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 6) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.inLiquidBuilder_.clear();
            }
            return this;
        }

        public InLiquidCondition.Builder getInLiquidBuilder() {
            return this.getInLiquidFieldBuilder().getBuilder();
        }

        @Override
        public InLiquidConditionOrBuilder getInLiquidOrBuilder() {
            if (this.conditionCase_ == 6 && this.inLiquidBuilder_ != null) {
                return this.inLiquidBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 6) {
                return (InLiquidCondition)this.condition_;
            }
            return InLiquidCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InLiquidCondition, InLiquidCondition.Builder, InLiquidConditionOrBuilder> getInLiquidFieldBuilder() {
            if (this.inLiquidBuilder_ == null) {
                if (this.conditionCase_ != 6) {
                    this.condition_ = InLiquidCondition.getDefaultInstance();
                }
                this.inLiquidBuilder_ = new SingleFieldBuilderV3((InLiquidCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 6;
            this.onChanged();
            return this.inLiquidBuilder_;
        }

        @Override
        public boolean hasRadioPlaying() {
            return this.conditionCase_ == 7;
        }

        @Override
        public RadioPlayingCondition getRadioPlaying() {
            if (this.radioPlayingBuilder_ == null) {
                if (this.conditionCase_ == 7) {
                    return (RadioPlayingCondition)this.condition_;
                }
                return RadioPlayingCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 7) {
                return this.radioPlayingBuilder_.getMessage();
            }
            return RadioPlayingCondition.getDefaultInstance();
        }

        public Builder setRadioPlaying(RadioPlayingCondition radioPlayingCondition) {
            if (this.radioPlayingBuilder_ == null) {
                if (radioPlayingCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = radioPlayingCondition;
                this.onChanged();
            } else {
                this.radioPlayingBuilder_.setMessage(radioPlayingCondition);
            }
            this.conditionCase_ = 7;
            return this;
        }

        public Builder setRadioPlaying(RadioPlayingCondition.Builder builder) {
            if (this.radioPlayingBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_RadioPlayingCondition_build();
                this.onChanged();
            } else {
                this.radioPlayingBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_RadioPlayingCondition_build());
            }
            this.conditionCase_ = 7;
            return this;
        }

        public Builder mergeRadioPlaying(RadioPlayingCondition radioPlayingCondition) {
            if (this.radioPlayingBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 7 && this.condition_ != RadioPlayingCondition.getDefaultInstance() ? RadioPlayingCondition.newBuilder((RadioPlayingCondition)this.condition_).mergeFrom(radioPlayingCondition).com_lunarclient_websocket_cosmetic_v2_RadioPlayingCondition_buildPartial() : radioPlayingCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 7) {
                this.radioPlayingBuilder_.mergeFrom(radioPlayingCondition);
            } else {
                this.radioPlayingBuilder_.setMessage(radioPlayingCondition);
            }
            this.conditionCase_ = 7;
            return this;
        }

        public Builder clearRadioPlaying() {
            if (this.radioPlayingBuilder_ == null) {
                if (this.conditionCase_ == 7) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 7) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.radioPlayingBuilder_.clear();
            }
            return this;
        }

        public RadioPlayingCondition.Builder getRadioPlayingBuilder() {
            return this.getRadioPlayingFieldBuilder().getBuilder();
        }

        @Override
        public RadioPlayingConditionOrBuilder getRadioPlayingOrBuilder() {
            if (this.conditionCase_ == 7 && this.radioPlayingBuilder_ != null) {
                return this.radioPlayingBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 7) {
                return (RadioPlayingCondition)this.condition_;
            }
            return RadioPlayingCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<RadioPlayingCondition, RadioPlayingCondition.Builder, RadioPlayingConditionOrBuilder> getRadioPlayingFieldBuilder() {
            if (this.radioPlayingBuilder_ == null) {
                if (this.conditionCase_ != 7) {
                    this.condition_ = RadioPlayingCondition.getDefaultInstance();
                }
                this.radioPlayingBuilder_ = new SingleFieldBuilderV3((RadioPlayingCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 7;
            this.onChanged();
            return this.radioPlayingBuilder_;
        }

        @Override
        public boolean hasOnFire() {
            return this.conditionCase_ == 8;
        }

        @Override
        public OnFireCondition getOnFire() {
            if (this.onFireBuilder_ == null) {
                if (this.conditionCase_ == 8) {
                    return (OnFireCondition)this.condition_;
                }
                return OnFireCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 8) {
                return this.onFireBuilder_.getMessage();
            }
            return OnFireCondition.getDefaultInstance();
        }

        public Builder setOnFire(OnFireCondition onFireCondition) {
            if (this.onFireBuilder_ == null) {
                if (onFireCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = onFireCondition;
                this.onChanged();
            } else {
                this.onFireBuilder_.setMessage(onFireCondition);
            }
            this.conditionCase_ = 8;
            return this;
        }

        public Builder setOnFire(OnFireCondition.Builder builder) {
            if (this.onFireBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_OnFireCondition_build();
                this.onChanged();
            } else {
                this.onFireBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_OnFireCondition_build());
            }
            this.conditionCase_ = 8;
            return this;
        }

        public Builder mergeOnFire(OnFireCondition onFireCondition) {
            if (this.onFireBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 8 && this.condition_ != OnFireCondition.getDefaultInstance() ? OnFireCondition.newBuilder((OnFireCondition)this.condition_).mergeFrom(onFireCondition).com_lunarclient_websocket_cosmetic_v2_OnFireCondition_buildPartial() : onFireCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 8) {
                this.onFireBuilder_.mergeFrom(onFireCondition);
            } else {
                this.onFireBuilder_.setMessage(onFireCondition);
            }
            this.conditionCase_ = 8;
            return this;
        }

        public Builder clearOnFire() {
            if (this.onFireBuilder_ == null) {
                if (this.conditionCase_ == 8) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 8) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.onFireBuilder_.clear();
            }
            return this;
        }

        public OnFireCondition.Builder getOnFireBuilder() {
            return this.getOnFireFieldBuilder().getBuilder();
        }

        @Override
        public OnFireConditionOrBuilder getOnFireOrBuilder() {
            if (this.conditionCase_ == 8 && this.onFireBuilder_ != null) {
                return this.onFireBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 8) {
                return (OnFireCondition)this.condition_;
            }
            return OnFireCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<OnFireCondition, OnFireCondition.Builder, OnFireConditionOrBuilder> getOnFireFieldBuilder() {
            if (this.onFireBuilder_ == null) {
                if (this.conditionCase_ != 8) {
                    this.condition_ = OnFireCondition.getDefaultInstance();
                }
                this.onFireBuilder_ = new SingleFieldBuilderV3((OnFireCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 8;
            this.onChanged();
            return this.onFireBuilder_;
        }

        @Override
        public boolean hasServer() {
            return this.conditionCase_ == 9;
        }

        @Override
        public ServerCondition getServer() {
            if (this.serverBuilder_ == null) {
                if (this.conditionCase_ == 9) {
                    return (ServerCondition)this.condition_;
                }
                return ServerCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 9) {
                return this.serverBuilder_.getMessage();
            }
            return ServerCondition.getDefaultInstance();
        }

        public Builder setServer(ServerCondition serverCondition) {
            if (this.serverBuilder_ == null) {
                if (serverCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = serverCondition;
                this.onChanged();
            } else {
                this.serverBuilder_.setMessage(serverCondition);
            }
            this.conditionCase_ = 9;
            return this;
        }

        public Builder setServer(ServerCondition.Builder builder) {
            if (this.serverBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_ServerCondition_build();
                this.onChanged();
            } else {
                this.serverBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_ServerCondition_build());
            }
            this.conditionCase_ = 9;
            return this;
        }

        public Builder mergeServer(ServerCondition serverCondition) {
            if (this.serverBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 9 && this.condition_ != ServerCondition.getDefaultInstance() ? ServerCondition.newBuilder((ServerCondition)this.condition_).mergeFrom(serverCondition).com_lunarclient_websocket_cosmetic_v2_ServerCondition_buildPartial() : serverCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 9) {
                this.serverBuilder_.mergeFrom(serverCondition);
            } else {
                this.serverBuilder_.setMessage(serverCondition);
            }
            this.conditionCase_ = 9;
            return this;
        }

        public Builder clearServer() {
            if (this.serverBuilder_ == null) {
                if (this.conditionCase_ == 9) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 9) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.serverBuilder_.clear();
            }
            return this;
        }

        public ServerCondition.Builder getServerBuilder() {
            return this.getServerFieldBuilder().getBuilder();
        }

        @Override
        public ServerConditionOrBuilder getServerOrBuilder() {
            if (this.conditionCase_ == 9 && this.serverBuilder_ != null) {
                return this.serverBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 9) {
                return (ServerCondition)this.condition_;
            }
            return ServerCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<ServerCondition, ServerCondition.Builder, ServerConditionOrBuilder> getServerFieldBuilder() {
            if (this.serverBuilder_ == null) {
                if (this.conditionCase_ != 9) {
                    this.condition_ = ServerCondition.getDefaultInstance();
                }
                this.serverBuilder_ = new SingleFieldBuilderV3((ServerCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 9;
            this.onChanged();
            return this.serverBuilder_;
        }

        @Override
        public boolean hasTime() {
            return this.conditionCase_ == 10;
        }

        @Override
        public TimeCondition getTime() {
            if (this.timeBuilder_ == null) {
                if (this.conditionCase_ == 10) {
                    return (TimeCondition)this.condition_;
                }
                return TimeCondition.getDefaultInstance();
            }
            if (this.conditionCase_ == 10) {
                return this.timeBuilder_.getMessage();
            }
            return TimeCondition.getDefaultInstance();
        }

        public Builder setTime(TimeCondition timeCondition) {
            if (this.timeBuilder_ == null) {
                if (timeCondition == null) {
                    throw new NullPointerException();
                }
                this.condition_ = timeCondition;
                this.onChanged();
            } else {
                this.timeBuilder_.setMessage(timeCondition);
            }
            this.conditionCase_ = 10;
            return this;
        }

        public Builder setTime(TimeCondition.Builder builder) {
            if (this.timeBuilder_ == null) {
                this.condition_ = builder.com_lunarclient_websocket_cosmetic_v2_TimeCondition_build();
                this.onChanged();
            } else {
                this.timeBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_TimeCondition_build());
            }
            this.conditionCase_ = 10;
            return this;
        }

        public Builder mergeTime(TimeCondition timeCondition) {
            if (this.timeBuilder_ == null) {
                this.condition_ = this.conditionCase_ == 10 && this.condition_ != TimeCondition.getDefaultInstance() ? TimeCondition.newBuilder((TimeCondition)this.condition_).mergeFrom(timeCondition).com_lunarclient_websocket_cosmetic_v2_TimeCondition_buildPartial() : timeCondition;
                this.onChanged();
            } else if (this.conditionCase_ == 10) {
                this.timeBuilder_.mergeFrom(timeCondition);
            } else {
                this.timeBuilder_.setMessage(timeCondition);
            }
            this.conditionCase_ = 10;
            return this;
        }

        public Builder clearTime() {
            if (this.timeBuilder_ == null) {
                if (this.conditionCase_ == 10) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                    this.onChanged();
                }
            } else {
                if (this.conditionCase_ == 10) {
                    this.conditionCase_ = 0;
                    this.condition_ = null;
                }
                this.timeBuilder_.clear();
            }
            return this;
        }

        public TimeCondition.Builder getTimeBuilder() {
            return this.getTimeFieldBuilder().getBuilder();
        }

        @Override
        public TimeConditionOrBuilder getTimeOrBuilder() {
            if (this.conditionCase_ == 10 && this.timeBuilder_ != null) {
                return this.timeBuilder_.getMessageOrBuilder();
            }
            if (this.conditionCase_ == 10) {
                return (TimeCondition)this.condition_;
            }
            return TimeCondition.getDefaultInstance();
        }

        private SingleFieldBuilderV3<TimeCondition, TimeCondition.Builder, TimeConditionOrBuilder> getTimeFieldBuilder() {
            if (this.timeBuilder_ == null) {
                if (this.conditionCase_ != 10) {
                    this.condition_ = TimeCondition.getDefaultInstance();
                }
                this.timeBuilder_ = new SingleFieldBuilderV3((TimeCondition)this.condition_, this.getParentForChildren(), this.isClean());
                this.condition_ = null;
            }
            this.conditionCase_ = 10;
            this.onChanged();
            return this.timeBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_EquipCondition$Builder_clone();
        }
    }

    public static enum ConditionCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        DIMENSION(1),
        WEATHER(2),
        BIOME_TEMPERATURE(3),
        PASSENGER_OF_ENTITY(4),
        MOVEMENT_STATE(5),
        IN_LIQUID(6),
        RADIO_PLAYING(7),
        ON_FIRE(8),
        SERVER(9),
        TIME(10),
        CONDITION_NOT_SET(0);

        final private int value;

        private ConditionCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static ConditionCase valueOf(int n) {
            return ConditionCase.forNumber(n);
        }

        public static ConditionCase forNumber(int n) {
            switch (n) {
                case 1: {
                    return DIMENSION;
                }
                case 2: {
                    return WEATHER;
                }
                case 3: {
                    return BIOME_TEMPERATURE;
                }
                case 4: {
                    return PASSENGER_OF_ENTITY;
                }
                case 5: {
                    return MOVEMENT_STATE;
                }
                case 6: {
                    return IN_LIQUID;
                }
                case 7: {
                    return RADIO_PLAYING;
                }
                case 8: {
                    return ON_FIRE;
                }
                case 9: {
                    return SERVER;
                }
                case 10: {
                    return TIME;
                }
                case 0: {
                    return CONDITION_NOT_SET;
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

