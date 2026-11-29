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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.MapFieldReflectionAccessor;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.WireFormat;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.CommonProto;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettingsOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.EquippedCosmetic;
import com.lunarclient.websocket.cosmetic.v1.EquippedCosmeticOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class CustomizableCosmeticSettings
extends GeneratedMessageV3
implements CustomizableCosmeticSettingsOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int ACTIVE_COSMETIC_IDS_FIELD_NUMBER = 1;
    private Internal.IntList activeCosmeticIds_ = CustomizableCosmeticSettings.emptyIntList();
    private int activeCosmeticIdsMemoizedSerializedSize = -1;
    final public static int CLOTH_CLOAK_FIELD_NUMBER = 2;
    private boolean clothCloak_ = false;
    final public static int PLUS_COLOR_FIELD_NUMBER = 3;
    private Color plusColor_;
    final public static int SHOW_HATS_OVER_HELMET_FIELD_NUMBER = 4;
    private boolean showHatsOverHelmet_ = false;
    final public static int SHOW_HATS_OVER_SKIN_LAYER_FIELD_NUMBER = 5;
    private boolean showHatsOverSkinLayer_ = false;
    final public static int SHOW_OVER_CHESTPLATE_FIELD_NUMBER = 6;
    private boolean showOverChestplate_ = false;
    final public static int SHOW_OVER_LEGGINGS_FIELD_NUMBER = 7;
    private boolean showOverLeggings_ = false;
    final public static int SHOW_OVER_BOOTS_FIELD_NUMBER = 8;
    private boolean showOverBoots_ = false;
    final public static int HAT_HEIGHT_OFFSET_FIELD_NUMBER = 9;
    private MapField<Integer, Float> hatHeightOffset_;
    final public static int FLIP_SHOULDER_PET_FIELD_NUMBER = 10;
    private boolean flipShoulderPet_ = false;
    final public static int EQUIPPED_COSMETICS_FIELD_NUMBER = 11;
    private List<EquippedCosmetic> equippedCosmetics_;
    private byte memoizedIsInitialized = -1;
    final private static CustomizableCosmeticSettings DEFAULT_INSTANCE = new CustomizableCosmeticSettings();
    final private static Parser<CustomizableCosmeticSettings> PARSER = new AbstractParser<CustomizableCosmeticSettings>(){

        @Override
        public CustomizableCosmeticSettings com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = CustomizableCosmeticSettings.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private CustomizableCosmeticSettings(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private CustomizableCosmeticSettings() {
        super();
        this.activeCosmeticIds_ = CustomizableCosmeticSettings.emptyIntList();
        this.equippedCosmetics_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new CustomizableCosmeticSettings();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_descriptor;
    }

    @Override
    protected MapFieldReflectionAccessor internalGetMapFieldReflection(int n) {
        switch (n) {
            case 9: {
                return this.internalGetHatHeightOffset();
            }
        }
        throw new RuntimeException("Invalid map field number: " + n);
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_fieldAccessorTable.ensureFieldAccessorsInitialized(CustomizableCosmeticSettings.class, Builder.class);
    }

    @Override
    @Deprecated
    public List<Integer> getActiveCosmeticIdsList() {
        return this.activeCosmeticIds_;
    }

    @Override
    @Deprecated
    public int getActiveCosmeticIdsCount() {
        return this.activeCosmeticIds_.size();
    }

    @Override
    @Deprecated
    public int getActiveCosmeticIds(int n) {
        return this.activeCosmeticIds_.getInt(n);
    }

    @Override
    public boolean getClothCloak() {
        return this.clothCloak_;
    }

    @Override
    public boolean hasPlusColor() {
        return (this.bitField0_ & 1) != 0;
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
    public boolean getShowHatsOverHelmet() {
        return this.showHatsOverHelmet_;
    }

    @Override
    public boolean getShowHatsOverSkinLayer() {
        return this.showHatsOverSkinLayer_;
    }

    @Override
    public boolean getShowOverChestplate() {
        return this.showOverChestplate_;
    }

    @Override
    public boolean getShowOverLeggings() {
        return this.showOverLeggings_;
    }

    @Override
    public boolean getShowOverBoots() {
        return this.showOverBoots_;
    }

    private MapField<Integer, Float> internalGetHatHeightOffset() {
        if (this.hatHeightOffset_ == null) {
            return MapField.emptyMapField(HatHeightOffsetDefaultEntryHolder.defaultEntry);
        }
        return this.hatHeightOffset_;
    }

    @Override
    public int getHatHeightOffsetCount() {
        return this.internalGetHatHeightOffset().getMap().size();
    }

    @Override
    public boolean containsHatHeightOffset(int n) {
        return this.internalGetHatHeightOffset().getMap().containsKey(n);
    }

    @Override
    @Deprecated
    public Map<Integer, Float> getHatHeightOffset() {
        return this.getHatHeightOffsetMap();
    }

    @Override
    public Map<Integer, Float> getHatHeightOffsetMap() {
        return this.internalGetHatHeightOffset().getMap();
    }

    @Override
    public float getHatHeightOffsetOrDefault(int n, float f) {
        Map<Integer, Float> map = this.internalGetHatHeightOffset().getMap();
        return map.containsKey(n) ? map.get(n).floatValue() : f;
    }

    @Override
    public float getHatHeightOffsetOrThrow(int n) {
        Map<Integer, Float> map = this.internalGetHatHeightOffset().getMap();
        if (!map.containsKey(n)) {
            throw new IllegalArgumentException();
        }
        return map.get(n).floatValue();
    }

    @Override
    public boolean getFlipShoulderPet() {
        return this.flipShoulderPet_;
    }

    @Override
    public List<EquippedCosmetic> getEquippedCosmeticsList() {
        return this.equippedCosmetics_;
    }

    @Override
    public List<? extends EquippedCosmeticOrBuilder> getEquippedCosmeticsOrBuilderList() {
        return this.equippedCosmetics_;
    }

    @Override
    public int getEquippedCosmeticsCount() {
        return this.equippedCosmetics_.size();
    }

    @Override
    public EquippedCosmetic getEquippedCosmetics(int n) {
        return this.equippedCosmetics_.get(n);
    }

    @Override
    public EquippedCosmeticOrBuilder getEquippedCosmeticsOrBuilder(int n) {
        return this.equippedCosmetics_.get(n);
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
        int n;
        this.getSerializedSize();
        if (this.getActiveCosmeticIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(10);
            codedOutputStream.writeUInt32NoTag(this.activeCosmeticIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.activeCosmeticIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.activeCosmeticIds_.getInt(n));
        }
        if (this.clothCloak_) {
            codedOutputStream.writeBool(2, this.clothCloak_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(3, this.getPlusColor());
        }
        if (this.showHatsOverHelmet_) {
            codedOutputStream.writeBool(4, this.showHatsOverHelmet_);
        }
        if (this.showHatsOverSkinLayer_) {
            codedOutputStream.writeBool(5, this.showHatsOverSkinLayer_);
        }
        if (this.showOverChestplate_) {
            codedOutputStream.writeBool(6, this.showOverChestplate_);
        }
        if (this.showOverLeggings_) {
            codedOutputStream.writeBool(7, this.showOverLeggings_);
        }
        if (this.showOverBoots_) {
            codedOutputStream.writeBool(8, this.showOverBoots_);
        }
        GeneratedMessageV3.serializeIntegerMapTo(codedOutputStream, this.internalGetHatHeightOffset(), HatHeightOffsetDefaultEntryHolder.defaultEntry, 9);
        if (this.flipShoulderPet_) {
            codedOutputStream.writeBool(10, this.flipShoulderPet_);
        }
        for (n = 0; n < this.equippedCosmetics_.size(); ++n) {
            codedOutputStream.writeMessage(11, this.equippedCosmetics_.get(n));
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
        int n2 = 0;
        for (int i = 0; i < this.activeCosmeticIds_.size(); ++i) {
            n2 += CodedOutputStream.computeInt32SizeNoTag(this.activeCosmeticIds_.getInt(i));
        }
        n += n2;
        if (!this.getActiveCosmeticIdsList().isEmpty()) {
            ++n;
            n += CodedOutputStream.computeInt32SizeNoTag(n2);
        }
        this.activeCosmeticIdsMemoizedSerializedSize = n2;
        if (this.clothCloak_) {
            n += CodedOutputStream.computeBoolSize(2, this.clothCloak_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getPlusColor());
        }
        if (this.showHatsOverHelmet_) {
            n += CodedOutputStream.computeBoolSize(4, this.showHatsOverHelmet_);
        }
        if (this.showHatsOverSkinLayer_) {
            n += CodedOutputStream.computeBoolSize(5, this.showHatsOverSkinLayer_);
        }
        if (this.showOverChestplate_) {
            n += CodedOutputStream.computeBoolSize(6, this.showOverChestplate_);
        }
        if (this.showOverLeggings_) {
            n += CodedOutputStream.computeBoolSize(7, this.showOverLeggings_);
        }
        if (this.showOverBoots_) {
            n += CodedOutputStream.computeBoolSize(8, this.showOverBoots_);
        }
        for (Map.Entry<Integer, Float> entry : this.internalGetHatHeightOffset().getMap().entrySet()) {
            Message message = ((MapEntry.Builder)HatHeightOffsetDefaultEntryHolder.defaultEntry.newBuilderForType()).setKey(entry.getKey()).setValue(entry.getValue()).build();
            n += CodedOutputStream.computeMessageSize(9, message);
        }
        if (this.flipShoulderPet_) {
            n += CodedOutputStream.computeBoolSize(10, this.flipShoulderPet_);
        }
        for (int i = 0; i < this.equippedCosmetics_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(11, this.equippedCosmetics_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CustomizableCosmeticSettings)) {
            return super.equals(object);
        }
        CustomizableCosmeticSettings customizableCosmeticSettings = (CustomizableCosmeticSettings)object;
        if (!this.getActiveCosmeticIdsList().equals(customizableCosmeticSettings.getActiveCosmeticIdsList())) {
            return false;
        }
        if (this.getClothCloak() != customizableCosmeticSettings.getClothCloak()) {
            return false;
        }
        if (this.hasPlusColor() != customizableCosmeticSettings.hasPlusColor()) {
            return false;
        }
        if (this.hasPlusColor() && !this.getPlusColor().equals(customizableCosmeticSettings.getPlusColor())) {
            return false;
        }
        if (this.getShowHatsOverHelmet() != customizableCosmeticSettings.getShowHatsOverHelmet()) {
            return false;
        }
        if (this.getShowHatsOverSkinLayer() != customizableCosmeticSettings.getShowHatsOverSkinLayer()) {
            return false;
        }
        if (this.getShowOverChestplate() != customizableCosmeticSettings.getShowOverChestplate()) {
            return false;
        }
        if (this.getShowOverLeggings() != customizableCosmeticSettings.getShowOverLeggings()) {
            return false;
        }
        if (this.getShowOverBoots() != customizableCosmeticSettings.getShowOverBoots()) {
            return false;
        }
        if (!this.internalGetHatHeightOffset().equals(customizableCosmeticSettings.internalGetHatHeightOffset())) {
            return false;
        }
        if (this.getFlipShoulderPet() != customizableCosmeticSettings.getFlipShoulderPet()) {
            return false;
        }
        if (!this.getEquippedCosmeticsList().equals(customizableCosmeticSettings.getEquippedCosmeticsList())) {
            return false;
        }
        return this.getUnknownFields().equals(customizableCosmeticSettings.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + CustomizableCosmeticSettings.getDescriptor().hashCode();
        if (this.getActiveCosmeticIdsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getActiveCosmeticIdsList().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + Internal.hashBoolean(this.getClothCloak());
        if (this.hasPlusColor()) {
            n = 37 * n + 3;
            n = 53 * n + this.getPlusColor().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getShowHatsOverHelmet());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getShowHatsOverSkinLayer());
        n = 37 * n + 6;
        n = 53 * n + Internal.hashBoolean(this.getShowOverChestplate());
        n = 37 * n + 7;
        n = 53 * n + Internal.hashBoolean(this.getShowOverLeggings());
        n = 37 * n + 8;
        n = 53 * n + Internal.hashBoolean(this.getShowOverBoots());
        if (!this.internalGetHatHeightOffset().getMap().isEmpty()) {
            n = 37 * n + 9;
            n = 53 * n + this.internalGetHatHeightOffset().hashCode();
        }
        n = 37 * n + 10;
        n = 53 * n + Internal.hashBoolean(this.getFlipShoulderPet());
        if (this.getEquippedCosmeticsCount() > 0) {
            n = 37 * n + 11;
            n = 53 * n + this.getEquippedCosmeticsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static CustomizableCosmeticSettings parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static CustomizableCosmeticSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CustomizableCosmeticSettings parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static CustomizableCosmeticSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static CustomizableCosmeticSettings parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static CustomizableCosmeticSettings parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static CustomizableCosmeticSettings parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CustomizableCosmeticSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CustomizableCosmeticSettings parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CustomizableCosmeticSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CustomizableCosmeticSettings parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CustomizableCosmeticSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_newBuilderForType() {
        return CustomizableCosmeticSettings.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_toBuilder();
    }

    public static Builder newBuilder(CustomizableCosmeticSettings customizableCosmeticSettings) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_toBuilder().mergeFrom(customizableCosmeticSettings);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static CustomizableCosmeticSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CustomizableCosmeticSettings> parser() {
        return PARSER;
    }

    public Parser<CustomizableCosmeticSettings> getParserForType() {
        return PARSER;
    }

    @Override
    public CustomizableCosmeticSettings com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_getDefaultInstanceForType();
    }

    static Internal.IntList access$1900() {
        return CustomizableCosmeticSettings.emptyIntList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements CustomizableCosmeticSettingsOrBuilder {
        private int bitField0_;
        private Internal.IntList activeCosmeticIds_ = CustomizableCosmeticSettings.access$1900();
        private boolean clothCloak_;
        private Color plusColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> plusColorBuilder_;
        private boolean showHatsOverHelmet_;
        private boolean showHatsOverSkinLayer_;
        private boolean showOverChestplate_;
        private boolean showOverLeggings_;
        private boolean showOverBoots_;
        private MapField<Integer, Float> hatHeightOffset_;
        private boolean flipShoulderPet_;
        private List<EquippedCosmetic> equippedCosmetics_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EquippedCosmetic, EquippedCosmetic.Builder, EquippedCosmeticOrBuilder> equippedCosmeticsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_descriptor;
        }

        @Override
        protected MapFieldReflectionAccessor internalGetMapFieldReflection(int n) {
            switch (n) {
                case 9: {
                    return this.internalGetHatHeightOffset();
                }
            }
            throw new RuntimeException("Invalid map field number: " + n);
        }

        @Override
        protected MapFieldReflectionAccessor internalGetMutableMapFieldReflection(int n) {
            switch (n) {
                case 9: {
                    return this.internalGetMutableHatHeightOffset();
                }
            }
            throw new RuntimeException("Invalid map field number: " + n);
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_fieldAccessorTable.ensureFieldAccessorsInitialized(CustomizableCosmeticSettings.class, Builder.class);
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
                this.getPlusColorFieldBuilder();
                this.getEquippedCosmeticsFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.activeCosmeticIds_ = CustomizableCosmeticSettings.emptyIntList();
            this.clothCloak_ = false;
            this.plusColor_ = null;
            if (this.plusColorBuilder_ != null) {
                this.plusColorBuilder_.dispose();
                this.plusColorBuilder_ = null;
            }
            this.showHatsOverHelmet_ = false;
            this.showHatsOverSkinLayer_ = false;
            this.showOverChestplate_ = false;
            this.showOverLeggings_ = false;
            this.showOverBoots_ = false;
            this.internalGetMutableHatHeightOffset().clear();
            this.flipShoulderPet_ = false;
            if (this.equippedCosmeticsBuilder_ == null) {
                this.equippedCosmetics_ = Collections.emptyList();
            } else {
                this.equippedCosmetics_ = null;
                this.equippedCosmeticsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFBFF;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_descriptor;
        }

        @Override
        public CustomizableCosmeticSettings com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_getDefaultInstanceForType() {
            return CustomizableCosmeticSettings.getDefaultInstance();
        }

        @Override
        public CustomizableCosmeticSettings com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build() {
            CustomizableCosmeticSettings customizableCosmeticSettings = this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial();
            if (!customizableCosmeticSettings.isInitialized()) {
                throw Builder.newUninitializedMessageException(customizableCosmeticSettings);
            }
            return customizableCosmeticSettings;
        }

        @Override
        public CustomizableCosmeticSettings com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial() {
            CustomizableCosmeticSettings customizableCosmeticSettings = new CustomizableCosmeticSettings(this);
            this.buildPartialRepeatedFields(customizableCosmeticSettings);
            if (this.bitField0_ != 0) {
                this.buildPartial0(customizableCosmeticSettings);
            }
            this.onBuilt();
            return customizableCosmeticSettings;
        }

        private void buildPartialRepeatedFields(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (this.equippedCosmeticsBuilder_ == null) {
                if ((this.bitField0_ & 0x400) != 0) {
                    this.equippedCosmetics_ = Collections.unmodifiableList(this.equippedCosmetics_);
                    this.bitField0_ &= 0xFFFFFBFF;
                }
                customizableCosmeticSettings.equippedCosmetics_ = this.equippedCosmetics_;
            } else {
                customizableCosmeticSettings.equippedCosmetics_ = this.equippedCosmeticsBuilder_.build();
            }
        }

        private void buildPartial0(CustomizableCosmeticSettings customizableCosmeticSettings) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                this.activeCosmeticIds_.makeImmutable();
                customizableCosmeticSettings.activeCosmeticIds_ = this.activeCosmeticIds_;
            }
            if ((n & 2) != 0) {
                customizableCosmeticSettings.clothCloak_ = this.clothCloak_;
            }
            int n2 = 0;
            if ((n & 4) != 0) {
                customizableCosmeticSettings.plusColor_ = this.plusColorBuilder_ == null ? this.plusColor_ : this.plusColorBuilder_.build();
                n2 |= 1;
            }
            if ((n & 8) != 0) {
                customizableCosmeticSettings.showHatsOverHelmet_ = this.showHatsOverHelmet_;
            }
            if ((n & 0x10) != 0) {
                customizableCosmeticSettings.showHatsOverSkinLayer_ = this.showHatsOverSkinLayer_;
            }
            if ((n & 0x20) != 0) {
                customizableCosmeticSettings.showOverChestplate_ = this.showOverChestplate_;
            }
            if ((n & 0x40) != 0) {
                customizableCosmeticSettings.showOverLeggings_ = this.showOverLeggings_;
            }
            if ((n & 0x80) != 0) {
                customizableCosmeticSettings.showOverBoots_ = this.showOverBoots_;
            }
            if ((n & 0x100) != 0) {
                customizableCosmeticSettings.hatHeightOffset_ = this.internalGetHatHeightOffset();
                customizableCosmeticSettings.hatHeightOffset_.makeImmutable();
            }
            if ((n & 0x200) != 0) {
                customizableCosmeticSettings.flipShoulderPet_ = this.flipShoulderPet_;
            }
            CustomizableCosmeticSettings customizableCosmeticSettings2 = customizableCosmeticSettings;
            customizableCosmeticSettings2.bitField0_ = customizableCosmeticSettings2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(Message message) {
            if (message instanceof CustomizableCosmeticSettings) {
                return this.mergeFrom((CustomizableCosmeticSettings)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (customizableCosmeticSettings == CustomizableCosmeticSettings.getDefaultInstance()) {
                return this;
            }
            if (!customizableCosmeticSettings.activeCosmeticIds_.isEmpty()) {
                if (this.activeCosmeticIds_.isEmpty()) {
                    this.activeCosmeticIds_ = customizableCosmeticSettings.activeCosmeticIds_;
                    this.activeCosmeticIds_.makeImmutable();
                    this.bitField0_ |= 1;
                } else {
                    this.ensureActiveCosmeticIdsIsMutable();
                    this.activeCosmeticIds_.addAll(customizableCosmeticSettings.activeCosmeticIds_);
                }
                this.onChanged();
            }
            if (customizableCosmeticSettings.getClothCloak()) {
                this.setClothCloak(customizableCosmeticSettings.getClothCloak());
            }
            if (customizableCosmeticSettings.hasPlusColor()) {
                this.mergePlusColor(customizableCosmeticSettings.getPlusColor());
            }
            if (customizableCosmeticSettings.getShowHatsOverHelmet()) {
                this.setShowHatsOverHelmet(customizableCosmeticSettings.getShowHatsOverHelmet());
            }
            if (customizableCosmeticSettings.getShowHatsOverSkinLayer()) {
                this.setShowHatsOverSkinLayer(customizableCosmeticSettings.getShowHatsOverSkinLayer());
            }
            if (customizableCosmeticSettings.getShowOverChestplate()) {
                this.setShowOverChestplate(customizableCosmeticSettings.getShowOverChestplate());
            }
            if (customizableCosmeticSettings.getShowOverLeggings()) {
                this.setShowOverLeggings(customizableCosmeticSettings.getShowOverLeggings());
            }
            if (customizableCosmeticSettings.getShowOverBoots()) {
                this.setShowOverBoots(customizableCosmeticSettings.getShowOverBoots());
            }
            this.internalGetMutableHatHeightOffset().mergeFrom(customizableCosmeticSettings.internalGetHatHeightOffset());
            this.bitField0_ |= 0x100;
            if (customizableCosmeticSettings.getFlipShoulderPet()) {
                this.setFlipShoulderPet(customizableCosmeticSettings.getFlipShoulderPet());
            }
            if (this.equippedCosmeticsBuilder_ == null) {
                if (!customizableCosmeticSettings.equippedCosmetics_.isEmpty()) {
                    if (this.equippedCosmetics_.isEmpty()) {
                        this.equippedCosmetics_ = customizableCosmeticSettings.equippedCosmetics_;
                        this.bitField0_ &= 0xFFFFFBFF;
                    } else {
                        this.ensureEquippedCosmeticsIsMutable();
                        this.equippedCosmetics_.addAll(customizableCosmeticSettings.equippedCosmetics_);
                    }
                    this.onChanged();
                }
            } else if (!customizableCosmeticSettings.equippedCosmetics_.isEmpty()) {
                if (this.equippedCosmeticsBuilder_.isEmpty()) {
                    this.equippedCosmeticsBuilder_.dispose();
                    this.equippedCosmeticsBuilder_ = null;
                    this.equippedCosmetics_ = customizableCosmeticSettings.equippedCosmetics_;
                    this.bitField0_ &= 0xFFFFFBFF;
                    this.equippedCosmeticsBuilder_ = alwaysUseFieldBuilders ? this.getEquippedCosmeticsFieldBuilder() : null;
                } else {
                    this.equippedCosmeticsBuilder_.addAllMessages(customizableCosmeticSettings.equippedCosmetics_);
                }
            }
            this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeUnknownFields(customizableCosmeticSettings.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block20: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block20;
                        }
                        case 8: {
                            int n2 = codedInputStream.readInt32();
                            this.ensureActiveCosmeticIdsIsMutable();
                            this.activeCosmeticIds_.addInt(n2);
                            continue block20;
                        }
                        case 10: {
                            int n3 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n3);
                            this.ensureActiveCosmeticIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.activeCosmeticIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block20;
                        }
                        case 16: {
                            this.clothCloak_ = codedInputStream.readBool();
                            this.bitField0_ |= 2;
                            continue block20;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getPlusColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block20;
                        }
                        case 32: {
                            this.showHatsOverHelmet_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block20;
                        }
                        case 40: {
                            this.showHatsOverSkinLayer_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block20;
                        }
                        case 48: {
                            this.showOverChestplate_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x20;
                            continue block20;
                        }
                        case 56: {
                            this.showOverLeggings_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x40;
                            continue block20;
                        }
                        case 64: {
                            this.showOverBoots_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x80;
                            continue block20;
                        }
                        case 74: {
                            MapEntry<Integer, Float> mapEntry = codedInputStream.readMessage(HatHeightOffsetDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistryLite);
                            this.internalGetMutableHatHeightOffset().getMutableMap().put(mapEntry.getKey(), mapEntry.getValue());
                            this.bitField0_ |= 0x100;
                            continue block20;
                        }
                        case 80: {
                            this.flipShoulderPet_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x200;
                            continue block20;
                        }
                        case 90: {
                            EquippedCosmetic equippedCosmetic = codedInputStream.readMessage(EquippedCosmetic.parser(), extensionRegistryLite);
                            if (this.equippedCosmeticsBuilder_ == null) {
                                this.ensureEquippedCosmeticsIsMutable();
                                this.equippedCosmetics_.add(equippedCosmetic);
                                continue block20;
                            }
                            this.equippedCosmeticsBuilder_.addMessage(equippedCosmetic);
                            continue block20;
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

        private void ensureActiveCosmeticIdsIsMutable() {
            if (!this.activeCosmeticIds_.isModifiable()) {
                this.activeCosmeticIds_ = (Internal.IntList)CustomizableCosmeticSettings.makeMutableCopy(this.activeCosmeticIds_);
            }
            this.bitField0_ |= 1;
        }

        @Override
        @Deprecated
        public List<Integer> getActiveCosmeticIdsList() {
            this.activeCosmeticIds_.makeImmutable();
            return this.activeCosmeticIds_;
        }

        @Override
        @Deprecated
        public int getActiveCosmeticIdsCount() {
            return this.activeCosmeticIds_.size();
        }

        @Override
        @Deprecated
        public int getActiveCosmeticIds(int n) {
            return this.activeCosmeticIds_.getInt(n);
        }

        @Deprecated
        public Builder setActiveCosmeticIds(int n, int n2) {
            this.ensureActiveCosmeticIdsIsMutable();
            this.activeCosmeticIds_.setInt(n, n2);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addActiveCosmeticIds(int n) {
            this.ensureActiveCosmeticIdsIsMutable();
            this.activeCosmeticIds_.addInt(n);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addAllActiveCosmeticIds(Iterable<? extends Integer> iterable) {
            this.ensureActiveCosmeticIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.activeCosmeticIds_);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearActiveCosmeticIds() {
            this.activeCosmeticIds_ = CustomizableCosmeticSettings.emptyIntList();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getClothCloak() {
            return this.clothCloak_;
        }

        public Builder setClothCloak(boolean bl) {
            this.clothCloak_ = bl;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearClothCloak() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.clothCloak_ = false;
            this.onChanged();
            return this;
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
        public boolean getShowHatsOverHelmet() {
            return this.showHatsOverHelmet_;
        }

        public Builder setShowHatsOverHelmet(boolean bl) {
            this.showHatsOverHelmet_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearShowHatsOverHelmet() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.showHatsOverHelmet_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowHatsOverSkinLayer() {
            return this.showHatsOverSkinLayer_;
        }

        public Builder setShowHatsOverSkinLayer(boolean bl) {
            this.showHatsOverSkinLayer_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearShowHatsOverSkinLayer() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.showHatsOverSkinLayer_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverChestplate() {
            return this.showOverChestplate_;
        }

        public Builder setShowOverChestplate(boolean bl) {
            this.showOverChestplate_ = bl;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverChestplate() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.showOverChestplate_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverLeggings() {
            return this.showOverLeggings_;
        }

        public Builder setShowOverLeggings(boolean bl) {
            this.showOverLeggings_ = bl;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverLeggings() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.showOverLeggings_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverBoots() {
            return this.showOverBoots_;
        }

        public Builder setShowOverBoots(boolean bl) {
            this.showOverBoots_ = bl;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverBoots() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.showOverBoots_ = false;
            this.onChanged();
            return this;
        }

        private MapField<Integer, Float> internalGetHatHeightOffset() {
            if (this.hatHeightOffset_ == null) {
                return MapField.emptyMapField(HatHeightOffsetDefaultEntryHolder.defaultEntry);
            }
            return this.hatHeightOffset_;
        }

        private MapField<Integer, Float> internalGetMutableHatHeightOffset() {
            if (this.hatHeightOffset_ == null) {
                this.hatHeightOffset_ = MapField.newMapField(HatHeightOffsetDefaultEntryHolder.defaultEntry);
            }
            if (!this.hatHeightOffset_.isMutable()) {
                this.hatHeightOffset_ = this.hatHeightOffset_.copy();
            }
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this.hatHeightOffset_;
        }

        @Override
        public int getHatHeightOffsetCount() {
            return this.internalGetHatHeightOffset().getMap().size();
        }

        @Override
        public boolean containsHatHeightOffset(int n) {
            return this.internalGetHatHeightOffset().getMap().containsKey(n);
        }

        @Override
        @Deprecated
        public Map<Integer, Float> getHatHeightOffset() {
            return this.getHatHeightOffsetMap();
        }

        @Override
        public Map<Integer, Float> getHatHeightOffsetMap() {
            return this.internalGetHatHeightOffset().getMap();
        }

        @Override
        public float getHatHeightOffsetOrDefault(int n, float f) {
            Map<Integer, Float> map = this.internalGetHatHeightOffset().getMap();
            return map.containsKey(n) ? map.get(n).floatValue() : f;
        }

        @Override
        public float getHatHeightOffsetOrThrow(int n) {
            Map<Integer, Float> map = this.internalGetHatHeightOffset().getMap();
            if (!map.containsKey(n)) {
                throw new IllegalArgumentException();
            }
            return map.get(n).floatValue();
        }

        public Builder clearHatHeightOffset() {
            this.bitField0_ &= 0xFFFFFEFF;
            this.internalGetMutableHatHeightOffset().getMutableMap().clear();
            return this;
        }

        public Builder removeHatHeightOffset(int n) {
            this.internalGetMutableHatHeightOffset().getMutableMap().remove(n);
            return this;
        }

        @Deprecated
        public Map<Integer, Float> getMutableHatHeightOffset() {
            this.bitField0_ |= 0x100;
            return this.internalGetMutableHatHeightOffset().getMutableMap();
        }

        public Builder putHatHeightOffset(int n, float f) {
            this.internalGetMutableHatHeightOffset().getMutableMap().put(n, Float.valueOf(f));
            this.bitField0_ |= 0x100;
            return this;
        }

        public Builder putAllHatHeightOffset(Map<Integer, Float> map) {
            this.internalGetMutableHatHeightOffset().getMutableMap().putAll(map);
            this.bitField0_ |= 0x100;
            return this;
        }

        @Override
        public boolean getFlipShoulderPet() {
            return this.flipShoulderPet_;
        }

        public Builder setFlipShoulderPet(boolean bl) {
            this.flipShoulderPet_ = bl;
            this.bitField0_ |= 0x200;
            this.onChanged();
            return this;
        }

        public Builder clearFlipShoulderPet() {
            this.bitField0_ &= 0xFFFFFDFF;
            this.flipShoulderPet_ = false;
            this.onChanged();
            return this;
        }

        private void ensureEquippedCosmeticsIsMutable() {
            if ((this.bitField0_ & 0x400) == 0) {
                this.equippedCosmetics_ = new ArrayList<EquippedCosmetic>(this.equippedCosmetics_);
                this.bitField0_ |= 0x400;
            }
        }

        @Override
        public List<EquippedCosmetic> getEquippedCosmeticsList() {
            if (this.equippedCosmeticsBuilder_ == null) {
                return Collections.unmodifiableList(this.equippedCosmetics_);
            }
            return this.equippedCosmeticsBuilder_.getMessageList();
        }

        @Override
        public int getEquippedCosmeticsCount() {
            if (this.equippedCosmeticsBuilder_ == null) {
                return this.equippedCosmetics_.size();
            }
            return this.equippedCosmeticsBuilder_.getCount();
        }

        @Override
        public EquippedCosmetic getEquippedCosmetics(int n) {
            if (this.equippedCosmeticsBuilder_ == null) {
                return this.equippedCosmetics_.get(n);
            }
            return this.equippedCosmeticsBuilder_.getMessage(n);
        }

        public Builder setEquippedCosmetics(int n, EquippedCosmetic equippedCosmetic) {
            if (this.equippedCosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureEquippedCosmeticsIsMutable();
                this.equippedCosmetics_.set(n, equippedCosmetic);
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.setMessage(n, equippedCosmetic);
            }
            return this;
        }

        public Builder setEquippedCosmetics(int n, EquippedCosmetic.Builder builder) {
            if (this.equippedCosmeticsBuilder_ == null) {
                this.ensureEquippedCosmeticsIsMutable();
                this.equippedCosmetics_.set(n, builder.com_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addEquippedCosmetics(EquippedCosmetic equippedCosmetic) {
            if (this.equippedCosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureEquippedCosmeticsIsMutable();
                this.equippedCosmetics_.add(equippedCosmetic);
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.addMessage(equippedCosmetic);
            }
            return this;
        }

        public Builder addEquippedCosmetics(int n, EquippedCosmetic equippedCosmetic) {
            if (this.equippedCosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureEquippedCosmeticsIsMutable();
                this.equippedCosmetics_.add(n, equippedCosmetic);
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.addMessage(n, equippedCosmetic);
            }
            return this;
        }

        public Builder addEquippedCosmetics(EquippedCosmetic.Builder builder) {
            if (this.equippedCosmeticsBuilder_ == null) {
                this.ensureEquippedCosmeticsIsMutable();
                this.equippedCosmetics_.add(builder.com_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addEquippedCosmetics(int n, EquippedCosmetic.Builder builder) {
            if (this.equippedCosmeticsBuilder_ == null) {
                this.ensureEquippedCosmeticsIsMutable();
                this.equippedCosmetics_.add(n, builder.com_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addAllEquippedCosmetics(Iterable<? extends EquippedCosmetic> iterable) {
            if (this.equippedCosmeticsBuilder_ == null) {
                this.ensureEquippedCosmeticsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.equippedCosmetics_);
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearEquippedCosmetics() {
            if (this.equippedCosmeticsBuilder_ == null) {
                this.equippedCosmetics_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFBFF;
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.clear();
            }
            return this;
        }

        public Builder removeEquippedCosmetics(int n) {
            if (this.equippedCosmeticsBuilder_ == null) {
                this.ensureEquippedCosmeticsIsMutable();
                this.equippedCosmetics_.remove(n);
                this.onChanged();
            } else {
                this.equippedCosmeticsBuilder_.remove(n);
            }
            return this;
        }

        public EquippedCosmetic.Builder getEquippedCosmeticsBuilder(int n) {
            return this.getEquippedCosmeticsFieldBuilder().getBuilder(n);
        }

        @Override
        public EquippedCosmeticOrBuilder getEquippedCosmeticsOrBuilder(int n) {
            if (this.equippedCosmeticsBuilder_ == null) {
                return this.equippedCosmetics_.get(n);
            }
            return this.equippedCosmeticsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EquippedCosmeticOrBuilder> getEquippedCosmeticsOrBuilderList() {
            if (this.equippedCosmeticsBuilder_ != null) {
                return this.equippedCosmeticsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.equippedCosmetics_);
        }

        public EquippedCosmetic.Builder addEquippedCosmeticsBuilder() {
            return this.getEquippedCosmeticsFieldBuilder().addBuilder(EquippedCosmetic.getDefaultInstance());
        }

        public EquippedCosmetic.Builder addEquippedCosmeticsBuilder(int n) {
            return this.getEquippedCosmeticsFieldBuilder().addBuilder(n, EquippedCosmetic.getDefaultInstance());
        }

        public List<EquippedCosmetic.Builder> getEquippedCosmeticsBuilderList() {
            return this.getEquippedCosmeticsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EquippedCosmetic, EquippedCosmetic.Builder, EquippedCosmeticOrBuilder> getEquippedCosmeticsFieldBuilder() {
            if (this.equippedCosmeticsBuilder_ == null) {
                this.equippedCosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.equippedCosmetics_, (this.bitField0_ & 0x400) != 0, this.getParentForChildren(), this.isClean());
                this.equippedCosmetics_ = null;
            }
            return this.equippedCosmeticsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings$Builder_clone();
        }
    }

    private static final class HatHeightOffsetDefaultEntryHolder {
        final static MapEntry<Integer, Float> defaultEntry = MapEntry.newDefaultInstance(CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_HatHeightOffsetEntry_descriptor, WireFormat.FieldType.INT32, 0, WireFormat.FieldType.FLOAT, Float.valueOf(0.0f));

        private HatHeightOffsetDefaultEntryHolder() {
            super();
        }

        static {
        }
    }
}

