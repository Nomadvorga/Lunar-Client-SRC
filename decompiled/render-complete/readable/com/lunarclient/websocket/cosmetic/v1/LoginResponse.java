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
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.CosmeticOwnershipVisibility;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettings;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettingsOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.LoginResponseOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.OwnedCosmetic;
import com.lunarclient.websocket.cosmetic.v1.OwnedCosmeticOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.ServiceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LoginResponse
extends GeneratedMessageV3
implements LoginResponseOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int SETTINGS_FIELD_NUMBER = 1;
    private CustomizableCosmeticSettings settings_;
    final public static int OWNED_COSMETIC_IDS_FIELD_NUMBER = 2;
    private Internal.IntList ownedCosmeticIds_ = LoginResponse.emptyIntList();
    private int ownedCosmeticIdsMemoizedSerializedSize = -1;
    final public static int AVAILABLE_LUNAR_PLUS_COLORS_FIELD_NUMBER = 3;
    private List<Color> availableLunarPlusColors_;
    final public static int LOGO_COLOR_FIELD_NUMBER = 4;
    private Color logoColor_;
    final public static int LOGO_ALWAYS_SHOW_FIELD_NUMBER = 5;
    private boolean logoAlwaysShow_ = false;
    final public static int LUNAR_PLUS_FREE_COSMETIC_IDS_FIELD_NUMBER = 6;
    private Internal.IntList lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
    private int lunarPlusFreeCosmeticIdsMemoizedSerializedSize = -1;
    final public static int OWNED_COSMETICS_FIELD_NUMBER = 7;
    private List<OwnedCosmetic> ownedCosmetics_;
    final public static int HAS_ALL_COSMETICS_FLAG_FIELD_NUMBER = 8;
    private boolean hasAllCosmeticsFlag_ = false;
    final public static int RANK_NAME_FIELD_NUMBER = 9;
    private volatile Object rankName_ = "";
    final public static int ARTIST_TOOLS_FIELD_NUMBER = 10;
    private boolean artistTools_ = false;
    final public static int COSMETIC_OWNERSHIP_VISIBILITY_FIELD_NUMBER = 11;
    private int cosmeticOwnershipVisibility_ = 0;
    final public static int TESTER_TOOLS_FIELD_NUMBER = 12;
    private boolean testerTools_ = false;
    private byte memoizedIsInitialized = -1;
    final private static LoginResponse DEFAULT_INSTANCE = new LoginResponse();
    final private static Parser<LoginResponse> PARSER = new AbstractParser<LoginResponse>(){

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v1_LoginResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LoginResponse.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private LoginResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LoginResponse() {
        super();
        this.ownedCosmeticIds_ = LoginResponse.emptyIntList();
        this.availableLunarPlusColors_ = Collections.emptyList();
        this.lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
        this.ownedCosmetics_ = Collections.emptyList();
        this.rankName_ = "";
        this.cosmeticOwnershipVisibility_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LoginResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoginResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoginResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoginResponse.class, Builder.class);
    }

    @Override
    public boolean hasSettings() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public CustomizableCosmeticSettings getSettings() {
        return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
    }

    @Override
    public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder() {
        return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
    }

    @Override
    @Deprecated
    public List<Integer> getOwnedCosmeticIdsList() {
        return this.ownedCosmeticIds_;
    }

    @Override
    @Deprecated
    public int getOwnedCosmeticIdsCount() {
        return this.ownedCosmeticIds_.size();
    }

    @Override
    @Deprecated
    public int getOwnedCosmeticIds(int n) {
        return this.ownedCosmeticIds_.getInt(n);
    }

    @Override
    public List<Color> getAvailableLunarPlusColorsList() {
        return this.availableLunarPlusColors_;
    }

    @Override
    public List<? extends ColorOrBuilder> getAvailableLunarPlusColorsOrBuilderList() {
        return this.availableLunarPlusColors_;
    }

    @Override
    public int getAvailableLunarPlusColorsCount() {
        return this.availableLunarPlusColors_.size();
    }

    @Override
    public Color getAvailableLunarPlusColors(int n) {
        return this.availableLunarPlusColors_.get(n);
    }

    @Override
    public ColorOrBuilder getAvailableLunarPlusColorsOrBuilder(int n) {
        return this.availableLunarPlusColors_.get(n);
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
    public boolean getLogoAlwaysShow() {
        return this.logoAlwaysShow_;
    }

    @Override
    public List<Integer> getLunarPlusFreeCosmeticIdsList() {
        return this.lunarPlusFreeCosmeticIds_;
    }

    @Override
    public int getLunarPlusFreeCosmeticIdsCount() {
        return this.lunarPlusFreeCosmeticIds_.size();
    }

    @Override
    public int getLunarPlusFreeCosmeticIds(int n) {
        return this.lunarPlusFreeCosmeticIds_.getInt(n);
    }

    @Override
    public List<OwnedCosmetic> getOwnedCosmeticsList() {
        return this.ownedCosmetics_;
    }

    @Override
    public List<? extends OwnedCosmeticOrBuilder> getOwnedCosmeticsOrBuilderList() {
        return this.ownedCosmetics_;
    }

    @Override
    public int getOwnedCosmeticsCount() {
        return this.ownedCosmetics_.size();
    }

    @Override
    public OwnedCosmetic getOwnedCosmetics(int n) {
        return this.ownedCosmetics_.get(n);
    }

    @Override
    public OwnedCosmeticOrBuilder getOwnedCosmeticsOrBuilder(int n) {
        return this.ownedCosmetics_.get(n);
    }

    @Override
    public boolean getHasAllCosmeticsFlag() {
        return this.hasAllCosmeticsFlag_;
    }

    @Override
    public String getRankName() {
        Object object = this.rankName_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.rankName_ = string;
        return string;
    }

    @Override
    public ByteString getRankNameBytes() {
        Object object = this.rankName_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.rankName_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean getArtistTools() {
        return this.artistTools_;
    }

    @Override
    public int getCosmeticOwnershipVisibilityValue() {
        return this.cosmeticOwnershipVisibility_;
    }

    @Override
    public CosmeticOwnershipVisibility getCosmeticOwnershipVisibility() {
        CosmeticOwnershipVisibility cosmeticOwnershipVisibility = CosmeticOwnershipVisibility.forNumber(this.cosmeticOwnershipVisibility_);
        return cosmeticOwnershipVisibility == null ? CosmeticOwnershipVisibility.UNRECOGNIZED : cosmeticOwnershipVisibility;
    }

    @Override
    public boolean getTesterTools() {
        return this.testerTools_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getSettings());
        }
        if (this.getOwnedCosmeticIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(18);
            codedOutputStream.writeUInt32NoTag(this.ownedCosmeticIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.ownedCosmeticIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.ownedCosmeticIds_.getInt(n));
        }
        for (n = 0; n < this.availableLunarPlusColors_.size(); ++n) {
            codedOutputStream.writeMessage(3, this.availableLunarPlusColors_.get(n));
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(4, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            codedOutputStream.writeBool(5, this.logoAlwaysShow_);
        }
        if (this.getLunarPlusFreeCosmeticIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(50);
            codedOutputStream.writeUInt32NoTag(this.lunarPlusFreeCosmeticIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.lunarPlusFreeCosmeticIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.lunarPlusFreeCosmeticIds_.getInt(n));
        }
        for (n = 0; n < this.ownedCosmetics_.size(); ++n) {
            codedOutputStream.writeMessage(7, this.ownedCosmetics_.get(n));
        }
        if (this.hasAllCosmeticsFlag_) {
            codedOutputStream.writeBool(8, this.hasAllCosmeticsFlag_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.rankName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 9, this.rankName_);
        }
        if (this.artistTools_) {
            codedOutputStream.writeBool(10, this.artistTools_);
        }
        if (this.cosmeticOwnershipVisibility_ != CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(11, this.cosmeticOwnershipVisibility_);
        }
        if (this.testerTools_) {
            codedOutputStream.writeBool(12, this.testerTools_);
        }
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n;
        int n2 = this.memoizedSize;
        if (n2 != -1) {
            return n2;
        }
        n2 = 0;
        if ((this.bitField0_ & 1) != 0) {
            n2 += CodedOutputStream.computeMessageSize(1, this.getSettings());
        }
        int n3 = 0;
        for (n = 0; n < this.ownedCosmeticIds_.size(); ++n) {
            n3 += CodedOutputStream.computeInt32SizeNoTag(this.ownedCosmeticIds_.getInt(n));
        }
        n2 += n3;
        if (!this.getOwnedCosmeticIdsList().isEmpty()) {
            ++n2;
            n2 += CodedOutputStream.computeInt32SizeNoTag(n3);
        }
        this.ownedCosmeticIdsMemoizedSerializedSize = n3;
        for (n3 = 0; n3 < this.availableLunarPlusColors_.size(); ++n3) {
            n2 += CodedOutputStream.computeMessageSize(3, this.availableLunarPlusColors_.get(n3));
        }
        if ((this.bitField0_ & 2) != 0) {
            n2 += CodedOutputStream.computeMessageSize(4, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            n2 += CodedOutputStream.computeBoolSize(5, this.logoAlwaysShow_);
        }
        n3 = 0;
        for (n = 0; n < this.lunarPlusFreeCosmeticIds_.size(); ++n) {
            n3 += CodedOutputStream.computeInt32SizeNoTag(this.lunarPlusFreeCosmeticIds_.getInt(n));
        }
        n2 += n3;
        if (!this.getLunarPlusFreeCosmeticIdsList().isEmpty()) {
            ++n2;
            n2 += CodedOutputStream.computeInt32SizeNoTag(n3);
        }
        this.lunarPlusFreeCosmeticIdsMemoizedSerializedSize = n3;
        for (n3 = 0; n3 < this.ownedCosmetics_.size(); ++n3) {
            n2 += CodedOutputStream.computeMessageSize(7, this.ownedCosmetics_.get(n3));
        }
        if (this.hasAllCosmeticsFlag_) {
            n2 += CodedOutputStream.computeBoolSize(8, this.hasAllCosmeticsFlag_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.rankName_)) {
            n2 += GeneratedMessageV3.computeStringSize(9, this.rankName_);
        }
        if (this.artistTools_) {
            n2 += CodedOutputStream.computeBoolSize(10, this.artistTools_);
        }
        if (this.cosmeticOwnershipVisibility_ != CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED.getNumber()) {
            n2 += CodedOutputStream.computeEnumSize(11, this.cosmeticOwnershipVisibility_);
        }
        if (this.testerTools_) {
            n2 += CodedOutputStream.computeBoolSize(12, this.testerTools_);
        }
        this.memoizedSize = n2 += this.getUnknownFields().getSerializedSize();
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginResponse)) {
            return super.equals(object);
        }
        LoginResponse loginResponse = (LoginResponse)object;
        if (this.hasSettings() != loginResponse.hasSettings()) {
            return false;
        }
        if (this.hasSettings() && !this.getSettings().equals(loginResponse.getSettings())) {
            return false;
        }
        if (!this.getOwnedCosmeticIdsList().equals(loginResponse.getOwnedCosmeticIdsList())) {
            return false;
        }
        if (!this.getAvailableLunarPlusColorsList().equals(loginResponse.getAvailableLunarPlusColorsList())) {
            return false;
        }
        if (this.hasLogoColor() != loginResponse.hasLogoColor()) {
            return false;
        }
        if (this.hasLogoColor() && !this.getLogoColor().equals(loginResponse.getLogoColor())) {
            return false;
        }
        if (this.getLogoAlwaysShow() != loginResponse.getLogoAlwaysShow()) {
            return false;
        }
        if (!this.getLunarPlusFreeCosmeticIdsList().equals(loginResponse.getLunarPlusFreeCosmeticIdsList())) {
            return false;
        }
        if (!this.getOwnedCosmeticsList().equals(loginResponse.getOwnedCosmeticsList())) {
            return false;
        }
        if (this.getHasAllCosmeticsFlag() != loginResponse.getHasAllCosmeticsFlag()) {
            return false;
        }
        if (!this.getRankName().equals(loginResponse.getRankName())) {
            return false;
        }
        if (this.getArtistTools() != loginResponse.getArtistTools()) {
            return false;
        }
        if (this.cosmeticOwnershipVisibility_ != loginResponse.cosmeticOwnershipVisibility_) {
            return false;
        }
        if (this.getTesterTools() != loginResponse.getTesterTools()) {
            return false;
        }
        return this.getUnknownFields().equals(loginResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + LoginResponse.getDescriptor().hashCode();
        if (this.hasSettings()) {
            n = 37 * n + 1;
            n = 53 * n + this.getSettings().hashCode();
        }
        if (this.getOwnedCosmeticIdsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getOwnedCosmeticIdsList().hashCode();
        }
        if (this.getAvailableLunarPlusColorsCount() > 0) {
            n = 37 * n + 3;
            n = 53 * n + this.getAvailableLunarPlusColorsList().hashCode();
        }
        if (this.hasLogoColor()) {
            n = 37 * n + 4;
            n = 53 * n + this.getLogoColor().hashCode();
        }
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getLogoAlwaysShow());
        if (this.getLunarPlusFreeCosmeticIdsCount() > 0) {
            n = 37 * n + 6;
            n = 53 * n + this.getLunarPlusFreeCosmeticIdsList().hashCode();
        }
        if (this.getOwnedCosmeticsCount() > 0) {
            n = 37 * n + 7;
            n = 53 * n + this.getOwnedCosmeticsList().hashCode();
        }
        n = 37 * n + 8;
        n = 53 * n + Internal.hashBoolean(this.getHasAllCosmeticsFlag());
        n = 37 * n + 9;
        n = 53 * n + this.getRankName().hashCode();
        n = 37 * n + 10;
        n = 53 * n + Internal.hashBoolean(this.getArtistTools());
        n = 37 * n + 11;
        n = 53 * n + this.cosmeticOwnershipVisibility_;
        n = 37 * n + 12;
        n = 53 * n + Internal.hashBoolean(this.getTesterTools());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static LoginResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LoginResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LoginResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static LoginResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LoginResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoginResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LoginResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LoginResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LoginResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_newBuilderForType() {
        return LoginResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(LoginResponse loginResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_toBuilder().mergeFrom(loginResponse);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static LoginResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<LoginResponse> parser() {
        return PARSER;
    }

    public Parser<LoginResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public LoginResponse com_lunarclient_websocket_cosmetic_v1_LoginResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_getDefaultInstanceForType();
    }

    static Internal.IntList access$2100() {
        return LoginResponse.emptyIntList();
    }

    static Internal.IntList access$2400() {
        return LoginResponse.emptyIntList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LoginResponseOrBuilder {
        private int bitField0_;
        private CustomizableCosmeticSettings settings_;
        private SingleFieldBuilderV3<CustomizableCosmeticSettings, CustomizableCosmeticSettings.Builder, CustomizableCosmeticSettingsOrBuilder> settingsBuilder_;
        private Internal.IntList ownedCosmeticIds_ = LoginResponse.access$2100();
        private List<Color> availableLunarPlusColors_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> availableLunarPlusColorsBuilder_;
        private Color logoColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> logoColorBuilder_;
        private boolean logoAlwaysShow_;
        private Internal.IntList lunarPlusFreeCosmeticIds_ = LoginResponse.access$2400();
        private List<OwnedCosmetic> ownedCosmetics_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<OwnedCosmetic, OwnedCosmetic.Builder, OwnedCosmeticOrBuilder> ownedCosmeticsBuilder_;
        private boolean hasAllCosmeticsFlag_;
        private Object rankName_ = "";
        private boolean artistTools_;
        private int cosmeticOwnershipVisibility_ = 0;
        private boolean testerTools_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoginResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoginResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoginResponse.class, Builder.class);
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
                this.getSettingsFieldBuilder();
                this.getAvailableLunarPlusColorsFieldBuilder();
                this.getLogoColorFieldBuilder();
                this.getOwnedCosmeticsFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.settings_ = null;
            if (this.settingsBuilder_ != null) {
                this.settingsBuilder_.dispose();
                this.settingsBuilder_ = null;
            }
            this.ownedCosmeticIds_ = LoginResponse.emptyIntList();
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.availableLunarPlusColors_ = Collections.emptyList();
            } else {
                this.availableLunarPlusColors_ = null;
                this.availableLunarPlusColorsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFB;
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.logoAlwaysShow_ = false;
            this.lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ownedCosmetics_ = Collections.emptyList();
            } else {
                this.ownedCosmetics_ = null;
                this.ownedCosmeticsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFBF;
            this.hasAllCosmeticsFlag_ = false;
            this.rankName_ = "";
            this.artistTools_ = false;
            this.cosmeticOwnershipVisibility_ = 0;
            this.testerTools_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_LoginResponse_descriptor;
        }

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v1_LoginResponse_getDefaultInstanceForType() {
            return LoginResponse.getDefaultInstance();
        }

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v1_LoginResponse_build() {
            LoginResponse loginResponse = this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial();
            if (!loginResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(loginResponse);
            }
            return loginResponse;
        }

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial() {
            LoginResponse loginResponse = new LoginResponse(this);
            this.buildPartialRepeatedFields(loginResponse);
            if (this.bitField0_ != 0) {
                this.buildPartial0(loginResponse);
            }
            this.onBuilt();
            return loginResponse;
        }

        private void buildPartialRepeatedFields(LoginResponse loginResponse) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0) {
                    this.availableLunarPlusColors_ = Collections.unmodifiableList(this.availableLunarPlusColors_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                loginResponse.availableLunarPlusColors_ = this.availableLunarPlusColors_;
            } else {
                loginResponse.availableLunarPlusColors_ = this.availableLunarPlusColorsBuilder_.build();
            }
            if (this.ownedCosmeticsBuilder_ == null) {
                if ((this.bitField0_ & 0x40) != 0) {
                    this.ownedCosmetics_ = Collections.unmodifiableList(this.ownedCosmetics_);
                    this.bitField0_ &= 0xFFFFFFBF;
                }
                loginResponse.ownedCosmetics_ = this.ownedCosmetics_;
            } else {
                loginResponse.ownedCosmetics_ = this.ownedCosmeticsBuilder_.build();
            }
        }

        private void buildPartial0(LoginResponse loginResponse) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                loginResponse.settings_ = this.settingsBuilder_ == null ? this.settings_ : this.settingsBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                this.ownedCosmeticIds_.makeImmutable();
                loginResponse.ownedCosmeticIds_ = this.ownedCosmeticIds_;
            }
            if ((n & 8) != 0) {
                loginResponse.logoColor_ = this.logoColorBuilder_ == null ? this.logoColor_ : this.logoColorBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x10) != 0) {
                loginResponse.logoAlwaysShow_ = this.logoAlwaysShow_;
            }
            if ((n & 0x20) != 0) {
                this.lunarPlusFreeCosmeticIds_.makeImmutable();
                loginResponse.lunarPlusFreeCosmeticIds_ = this.lunarPlusFreeCosmeticIds_;
            }
            if ((n & 0x80) != 0) {
                loginResponse.hasAllCosmeticsFlag_ = this.hasAllCosmeticsFlag_;
            }
            if ((n & 0x100) != 0) {
                loginResponse.rankName_ = this.rankName_;
            }
            if ((n & 0x200) != 0) {
                loginResponse.artistTools_ = this.artistTools_;
            }
            if ((n & 0x400) != 0) {
                loginResponse.cosmeticOwnershipVisibility_ = this.cosmeticOwnershipVisibility_;
            }
            if ((n & 0x800) != 0) {
                loginResponse.testerTools_ = this.testerTools_;
            }
            LoginResponse loginResponse2 = loginResponse;
            loginResponse2.bitField0_ = loginResponse2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(Message message) {
            if (message instanceof LoginResponse) {
                return this.mergeFrom((LoginResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(LoginResponse loginResponse) {
            if (loginResponse == LoginResponse.getDefaultInstance()) {
                return this;
            }
            if (loginResponse.hasSettings()) {
                this.mergeSettings(loginResponse.getSettings());
            }
            if (!loginResponse.ownedCosmeticIds_.isEmpty()) {
                if (this.ownedCosmeticIds_.isEmpty()) {
                    this.ownedCosmeticIds_ = loginResponse.ownedCosmeticIds_;
                    this.ownedCosmeticIds_.makeImmutable();
                    this.bitField0_ |= 2;
                } else {
                    this.ensureOwnedCosmeticIdsIsMutable();
                    this.ownedCosmeticIds_.addAll(loginResponse.ownedCosmeticIds_);
                }
                this.onChanged();
            }
            if (this.availableLunarPlusColorsBuilder_ == null) {
                if (!loginResponse.availableLunarPlusColors_.isEmpty()) {
                    if (this.availableLunarPlusColors_.isEmpty()) {
                        this.availableLunarPlusColors_ = loginResponse.availableLunarPlusColors_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    } else {
                        this.ensureAvailableLunarPlusColorsIsMutable();
                        this.availableLunarPlusColors_.addAll(loginResponse.availableLunarPlusColors_);
                    }
                    this.onChanged();
                }
            } else if (!loginResponse.availableLunarPlusColors_.isEmpty()) {
                if (this.availableLunarPlusColorsBuilder_.isEmpty()) {
                    this.availableLunarPlusColorsBuilder_.dispose();
                    this.availableLunarPlusColorsBuilder_ = null;
                    this.availableLunarPlusColors_ = loginResponse.availableLunarPlusColors_;
                    this.bitField0_ &= 0xFFFFFFFB;
                    this.availableLunarPlusColorsBuilder_ = alwaysUseFieldBuilders ? this.getAvailableLunarPlusColorsFieldBuilder() : null;
                } else {
                    this.availableLunarPlusColorsBuilder_.addAllMessages(loginResponse.availableLunarPlusColors_);
                }
            }
            if (loginResponse.hasLogoColor()) {
                this.mergeLogoColor(loginResponse.getLogoColor());
            }
            if (loginResponse.getLogoAlwaysShow()) {
                this.setLogoAlwaysShow(loginResponse.getLogoAlwaysShow());
            }
            if (!loginResponse.lunarPlusFreeCosmeticIds_.isEmpty()) {
                if (this.lunarPlusFreeCosmeticIds_.isEmpty()) {
                    this.lunarPlusFreeCosmeticIds_ = loginResponse.lunarPlusFreeCosmeticIds_;
                    this.lunarPlusFreeCosmeticIds_.makeImmutable();
                    this.bitField0_ |= 0x20;
                } else {
                    this.ensureLunarPlusFreeCosmeticIdsIsMutable();
                    this.lunarPlusFreeCosmeticIds_.addAll(loginResponse.lunarPlusFreeCosmeticIds_);
                }
                this.onChanged();
            }
            if (this.ownedCosmeticsBuilder_ == null) {
                if (!loginResponse.ownedCosmetics_.isEmpty()) {
                    if (this.ownedCosmetics_.isEmpty()) {
                        this.ownedCosmetics_ = loginResponse.ownedCosmetics_;
                        this.bitField0_ &= 0xFFFFFFBF;
                    } else {
                        this.ensureOwnedCosmeticsIsMutable();
                        this.ownedCosmetics_.addAll(loginResponse.ownedCosmetics_);
                    }
                    this.onChanged();
                }
            } else if (!loginResponse.ownedCosmetics_.isEmpty()) {
                if (this.ownedCosmeticsBuilder_.isEmpty()) {
                    this.ownedCosmeticsBuilder_.dispose();
                    this.ownedCosmeticsBuilder_ = null;
                    this.ownedCosmetics_ = loginResponse.ownedCosmetics_;
                    this.bitField0_ &= 0xFFFFFFBF;
                    this.ownedCosmeticsBuilder_ = alwaysUseFieldBuilders ? this.getOwnedCosmeticsFieldBuilder() : null;
                } else {
                    this.ownedCosmeticsBuilder_.addAllMessages(loginResponse.ownedCosmetics_);
                }
            }
            if (loginResponse.getHasAllCosmeticsFlag()) {
                this.setHasAllCosmeticsFlag(loginResponse.getHasAllCosmeticsFlag());
            }
            if (!loginResponse.getRankName().isEmpty()) {
                this.rankName_ = loginResponse.rankName_;
                this.bitField0_ |= 0x100;
                this.onChanged();
            }
            if (loginResponse.getArtistTools()) {
                this.setArtistTools(loginResponse.getArtistTools());
            }
            if (loginResponse.cosmeticOwnershipVisibility_ != 0) {
                this.setCosmeticOwnershipVisibilityValue(loginResponse.getCosmeticOwnershipVisibilityValue());
            }
            if (loginResponse.getTesterTools()) {
                this.setTesterTools(loginResponse.getTesterTools());
            }
            this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeUnknownFields(loginResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block22: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block22;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getSettingsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block22;
                        }
                        case 16: {
                            int n2 = codedInputStream.readInt32();
                            this.ensureOwnedCosmeticIdsIsMutable();
                            this.ownedCosmeticIds_.addInt(n2);
                            continue block22;
                        }
                        case 18: {
                            int n3 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n3);
                            this.ensureOwnedCosmeticIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.ownedCosmeticIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block22;
                        }
                        case 26: {
                            Color color = codedInputStream.readMessage(Color.parser(), extensionRegistryLite);
                            if (this.availableLunarPlusColorsBuilder_ == null) {
                                this.ensureAvailableLunarPlusColorsIsMutable();
                                this.availableLunarPlusColors_.add(color);
                                continue block22;
                            }
                            this.availableLunarPlusColorsBuilder_.addMessage(color);
                            continue block22;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getLogoColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block22;
                        }
                        case 40: {
                            this.logoAlwaysShow_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block22;
                        }
                        case 48: {
                            int n5 = codedInputStream.readInt32();
                            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
                            this.lunarPlusFreeCosmeticIds_.addInt(n5);
                            continue block22;
                        }
                        case 50: {
                            int n6 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n6);
                            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.lunarPlusFreeCosmeticIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block22;
                        }
                        case 58: {
                            OwnedCosmetic ownedCosmetic = codedInputStream.readMessage(OwnedCosmetic.parser(), extensionRegistryLite);
                            if (this.ownedCosmeticsBuilder_ == null) {
                                this.ensureOwnedCosmeticsIsMutable();
                                this.ownedCosmetics_.add(ownedCosmetic);
                                continue block22;
                            }
                            this.ownedCosmeticsBuilder_.addMessage(ownedCosmetic);
                            continue block22;
                        }
                        case 64: {
                            this.hasAllCosmeticsFlag_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x80;
                            continue block22;
                        }
                        case 74: {
                            this.rankName_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x100;
                            continue block22;
                        }
                        case 80: {
                            this.artistTools_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x200;
                            continue block22;
                        }
                        case 88: {
                            this.cosmeticOwnershipVisibility_ = codedInputStream.readEnum();
                            this.bitField0_ |= 0x400;
                            continue block22;
                        }
                        case 96: {
                            this.testerTools_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x800;
                            continue block22;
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
        public boolean hasSettings() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public CustomizableCosmeticSettings getSettings() {
            if (this.settingsBuilder_ == null) {
                return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
            }
            return this.settingsBuilder_.getMessage();
        }

        public Builder setSettings(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (this.settingsBuilder_ == null) {
                if (customizableCosmeticSettings == null) {
                    throw new NullPointerException();
                }
                this.settings_ = customizableCosmeticSettings;
            } else {
                this.settingsBuilder_.setMessage(customizableCosmeticSettings);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setSettings(CustomizableCosmeticSettings.Builder builder) {
            if (this.settingsBuilder_ == null) {
                this.settings_ = builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build();
            } else {
                this.settingsBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeSettings(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (this.settingsBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.settings_ != null && this.settings_ != CustomizableCosmeticSettings.getDefaultInstance()) {
                    this.getSettingsBuilder().mergeFrom(customizableCosmeticSettings);
                } else {
                    this.settings_ = customizableCosmeticSettings;
                }
            } else {
                this.settingsBuilder_.mergeFrom(customizableCosmeticSettings);
            }
            if (this.settings_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearSettings() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.settings_ = null;
            if (this.settingsBuilder_ != null) {
                this.settingsBuilder_.dispose();
                this.settingsBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public CustomizableCosmeticSettings.Builder getSettingsBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getSettingsFieldBuilder().getBuilder();
        }

        @Override
        public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder() {
            if (this.settingsBuilder_ != null) {
                return this.settingsBuilder_.getMessageOrBuilder();
            }
            return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
        }

        private SingleFieldBuilderV3<CustomizableCosmeticSettings, CustomizableCosmeticSettings.Builder, CustomizableCosmeticSettingsOrBuilder> getSettingsFieldBuilder() {
            if (this.settingsBuilder_ == null) {
                this.settingsBuilder_ = new SingleFieldBuilderV3(this.getSettings(), this.getParentForChildren(), this.isClean());
                this.settings_ = null;
            }
            return this.settingsBuilder_;
        }

        private void ensureOwnedCosmeticIdsIsMutable() {
            if (!this.ownedCosmeticIds_.isModifiable()) {
                this.ownedCosmeticIds_ = (Internal.IntList)LoginResponse.makeMutableCopy(this.ownedCosmeticIds_);
            }
            this.bitField0_ |= 2;
        }

        @Override
        @Deprecated
        public List<Integer> getOwnedCosmeticIdsList() {
            this.ownedCosmeticIds_.makeImmutable();
            return this.ownedCosmeticIds_;
        }

        @Override
        @Deprecated
        public int getOwnedCosmeticIdsCount() {
            return this.ownedCosmeticIds_.size();
        }

        @Override
        @Deprecated
        public int getOwnedCosmeticIds(int n) {
            return this.ownedCosmeticIds_.getInt(n);
        }

        @Deprecated
        public Builder setOwnedCosmeticIds(int n, int n2) {
            this.ensureOwnedCosmeticIdsIsMutable();
            this.ownedCosmeticIds_.setInt(n, n2);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addOwnedCosmeticIds(int n) {
            this.ensureOwnedCosmeticIdsIsMutable();
            this.ownedCosmeticIds_.addInt(n);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder addAllOwnedCosmeticIds(Iterable<? extends Integer> iterable) {
            this.ensureOwnedCosmeticIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.ownedCosmeticIds_);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearOwnedCosmeticIds() {
            this.ownedCosmeticIds_ = LoginResponse.emptyIntList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        private void ensureAvailableLunarPlusColorsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.availableLunarPlusColors_ = new ArrayList<Color>(this.availableLunarPlusColors_);
                this.bitField0_ |= 4;
            }
        }

        @Override
        public List<Color> getAvailableLunarPlusColorsList() {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                return Collections.unmodifiableList(this.availableLunarPlusColors_);
            }
            return this.availableLunarPlusColorsBuilder_.getMessageList();
        }

        @Override
        public int getAvailableLunarPlusColorsCount() {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                return this.availableLunarPlusColors_.size();
            }
            return this.availableLunarPlusColorsBuilder_.getCount();
        }

        @Override
        public Color getAvailableLunarPlusColors(int n) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                return this.availableLunarPlusColors_.get(n);
            }
            return this.availableLunarPlusColorsBuilder_.getMessage(n);
        }

        public Builder setAvailableLunarPlusColors(int n, Color color) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.ensureAvailableLunarPlusColorsIsMutable();
                this.availableLunarPlusColors_.set(n, color);
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.setMessage(n, color);
            }
            return this;
        }

        public Builder setAvailableLunarPlusColors(int n, Color.Builder builder) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.ensureAvailableLunarPlusColorsIsMutable();
                this.availableLunarPlusColors_.set(n, builder.build());
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.setMessage(n, builder.build());
            }
            return this;
        }

        public Builder addAvailableLunarPlusColors(Color color) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.ensureAvailableLunarPlusColorsIsMutable();
                this.availableLunarPlusColors_.add(color);
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.addMessage(color);
            }
            return this;
        }

        public Builder addAvailableLunarPlusColors(int n, Color color) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.ensureAvailableLunarPlusColorsIsMutable();
                this.availableLunarPlusColors_.add(n, color);
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.addMessage(n, color);
            }
            return this;
        }

        public Builder addAvailableLunarPlusColors(Color.Builder builder) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.ensureAvailableLunarPlusColorsIsMutable();
                this.availableLunarPlusColors_.add(builder.build());
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.addMessage(builder.build());
            }
            return this;
        }

        public Builder addAvailableLunarPlusColors(int n, Color.Builder builder) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.ensureAvailableLunarPlusColorsIsMutable();
                this.availableLunarPlusColors_.add(n, builder.build());
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.addMessage(n, builder.build());
            }
            return this;
        }

        public Builder addAllAvailableLunarPlusColors(Iterable<? extends Color> iterable) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.ensureAvailableLunarPlusColorsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.availableLunarPlusColors_);
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearAvailableLunarPlusColors() {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.availableLunarPlusColors_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFB;
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.clear();
            }
            return this;
        }

        public Builder removeAvailableLunarPlusColors(int n) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.ensureAvailableLunarPlusColorsIsMutable();
                this.availableLunarPlusColors_.remove(n);
                this.onChanged();
            } else {
                this.availableLunarPlusColorsBuilder_.remove(n);
            }
            return this;
        }

        public Color.Builder getAvailableLunarPlusColorsBuilder(int n) {
            return this.getAvailableLunarPlusColorsFieldBuilder().getBuilder(n);
        }

        @Override
        public ColorOrBuilder getAvailableLunarPlusColorsOrBuilder(int n) {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                return this.availableLunarPlusColors_.get(n);
            }
            return this.availableLunarPlusColorsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ColorOrBuilder> getAvailableLunarPlusColorsOrBuilderList() {
            if (this.availableLunarPlusColorsBuilder_ != null) {
                return this.availableLunarPlusColorsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.availableLunarPlusColors_);
        }

        public Color.Builder addAvailableLunarPlusColorsBuilder() {
            return this.getAvailableLunarPlusColorsFieldBuilder().addBuilder(Color.getDefaultInstance());
        }

        public Color.Builder addAvailableLunarPlusColorsBuilder(int n) {
            return this.getAvailableLunarPlusColorsFieldBuilder().addBuilder(n, Color.getDefaultInstance());
        }

        public List<Color.Builder> getAvailableLunarPlusColorsBuilderList() {
            return this.getAvailableLunarPlusColorsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getAvailableLunarPlusColorsFieldBuilder() {
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.availableLunarPlusColorsBuilder_ = new RepeatedFieldBuilderV3(this.availableLunarPlusColors_, (this.bitField0_ & 4) != 0, this.getParentForChildren(), this.isClean());
                this.availableLunarPlusColors_ = null;
            }
            return this.availableLunarPlusColorsBuilder_;
        }

        @Override
        public boolean hasLogoColor() {
            return (this.bitField0_ & 8) != 0;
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
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setLogoColor(Color.Builder builder) {
            if (this.logoColorBuilder_ == null) {
                this.logoColor_ = builder.build();
            } else {
                this.logoColorBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeLogoColor(Color color) {
            if (this.logoColorBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.logoColor_ != null && this.logoColor_ != Color.getDefaultInstance()) {
                    this.getLogoColorBuilder().mergeFrom(color);
                } else {
                    this.logoColor_ = color;
                }
            } else {
                this.logoColorBuilder_.mergeFrom(color);
            }
            if (this.logoColor_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLogoColor() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getLogoColorBuilder() {
            this.bitField0_ |= 8;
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
        public boolean getLogoAlwaysShow() {
            return this.logoAlwaysShow_;
        }

        public Builder setLogoAlwaysShow(boolean bl) {
            this.logoAlwaysShow_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearLogoAlwaysShow() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.logoAlwaysShow_ = false;
            this.onChanged();
            return this;
        }

        private void ensureLunarPlusFreeCosmeticIdsIsMutable() {
            if (!this.lunarPlusFreeCosmeticIds_.isModifiable()) {
                this.lunarPlusFreeCosmeticIds_ = (Internal.IntList)LoginResponse.makeMutableCopy(this.lunarPlusFreeCosmeticIds_);
            }
            this.bitField0_ |= 0x20;
        }

        @Override
        public List<Integer> getLunarPlusFreeCosmeticIdsList() {
            this.lunarPlusFreeCosmeticIds_.makeImmutable();
            return this.lunarPlusFreeCosmeticIds_;
        }

        @Override
        public int getLunarPlusFreeCosmeticIdsCount() {
            return this.lunarPlusFreeCosmeticIds_.size();
        }

        @Override
        public int getLunarPlusFreeCosmeticIds(int n) {
            return this.lunarPlusFreeCosmeticIds_.getInt(n);
        }

        public Builder setLunarPlusFreeCosmeticIds(int n, int n2) {
            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
            this.lunarPlusFreeCosmeticIds_.setInt(n, n2);
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder addLunarPlusFreeCosmeticIds(int n) {
            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
            this.lunarPlusFreeCosmeticIds_.addInt(n);
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder addAllLunarPlusFreeCosmeticIds(Iterable<? extends Integer> iterable) {
            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.lunarPlusFreeCosmeticIds_);
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearLunarPlusFreeCosmeticIds() {
            this.lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
            this.bitField0_ &= 0xFFFFFFDF;
            this.onChanged();
            return this;
        }

        private void ensureOwnedCosmeticsIsMutable() {
            if ((this.bitField0_ & 0x40) == 0) {
                this.ownedCosmetics_ = new ArrayList<OwnedCosmetic>(this.ownedCosmetics_);
                this.bitField0_ |= 0x40;
            }
        }

        @Override
        public List<OwnedCosmetic> getOwnedCosmeticsList() {
            if (this.ownedCosmeticsBuilder_ == null) {
                return Collections.unmodifiableList(this.ownedCosmetics_);
            }
            return this.ownedCosmeticsBuilder_.getMessageList();
        }

        @Override
        public int getOwnedCosmeticsCount() {
            if (this.ownedCosmeticsBuilder_ == null) {
                return this.ownedCosmetics_.size();
            }
            return this.ownedCosmeticsBuilder_.getCount();
        }

        @Override
        public OwnedCosmetic getOwnedCosmetics(int n) {
            if (this.ownedCosmeticsBuilder_ == null) {
                return this.ownedCosmetics_.get(n);
            }
            return this.ownedCosmeticsBuilder_.getMessage(n);
        }

        public Builder setOwnedCosmetics(int n, OwnedCosmetic ownedCosmetic) {
            if (this.ownedCosmeticsBuilder_ == null) {
                if (ownedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.set(n, ownedCosmetic);
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.setMessage(n, ownedCosmetic);
            }
            return this;
        }

        public Builder setOwnedCosmetics(int n, OwnedCosmetic.Builder builder) {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.set(n, builder.com_lunarclient_websocket_cosmetic_v1_OwnedCosmetic_build());
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v1_OwnedCosmetic_build());
            }
            return this;
        }

        public Builder addOwnedCosmetics(OwnedCosmetic ownedCosmetic) {
            if (this.ownedCosmeticsBuilder_ == null) {
                if (ownedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.add(ownedCosmetic);
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.addMessage(ownedCosmetic);
            }
            return this;
        }

        public Builder addOwnedCosmetics(int n, OwnedCosmetic ownedCosmetic) {
            if (this.ownedCosmeticsBuilder_ == null) {
                if (ownedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.add(n, ownedCosmetic);
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.addMessage(n, ownedCosmetic);
            }
            return this;
        }

        public Builder addOwnedCosmetics(OwnedCosmetic.Builder builder) {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.add(builder.com_lunarclient_websocket_cosmetic_v1_OwnedCosmetic_build());
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v1_OwnedCosmetic_build());
            }
            return this;
        }

        public Builder addOwnedCosmetics(int n, OwnedCosmetic.Builder builder) {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.add(n, builder.com_lunarclient_websocket_cosmetic_v1_OwnedCosmetic_build());
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v1_OwnedCosmetic_build());
            }
            return this;
        }

        public Builder addAllOwnedCosmetics(Iterable<? extends OwnedCosmetic> iterable) {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ensureOwnedCosmeticsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.ownedCosmetics_);
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearOwnedCosmetics() {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ownedCosmetics_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFBF;
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.clear();
            }
            return this;
        }

        public Builder removeOwnedCosmetics(int n) {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.remove(n);
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.remove(n);
            }
            return this;
        }

        public OwnedCosmetic.Builder getOwnedCosmeticsBuilder(int n) {
            return this.getOwnedCosmeticsFieldBuilder().getBuilder(n);
        }

        @Override
        public OwnedCosmeticOrBuilder getOwnedCosmeticsOrBuilder(int n) {
            if (this.ownedCosmeticsBuilder_ == null) {
                return this.ownedCosmetics_.get(n);
            }
            return this.ownedCosmeticsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends OwnedCosmeticOrBuilder> getOwnedCosmeticsOrBuilderList() {
            if (this.ownedCosmeticsBuilder_ != null) {
                return this.ownedCosmeticsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.ownedCosmetics_);
        }

        public OwnedCosmetic.Builder addOwnedCosmeticsBuilder() {
            return this.getOwnedCosmeticsFieldBuilder().addBuilder(OwnedCosmetic.getDefaultInstance());
        }

        public OwnedCosmetic.Builder addOwnedCosmeticsBuilder(int n) {
            return this.getOwnedCosmeticsFieldBuilder().addBuilder(n, OwnedCosmetic.getDefaultInstance());
        }

        public List<OwnedCosmetic.Builder> getOwnedCosmeticsBuilderList() {
            return this.getOwnedCosmeticsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<OwnedCosmetic, OwnedCosmetic.Builder, OwnedCosmeticOrBuilder> getOwnedCosmeticsFieldBuilder() {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ownedCosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.ownedCosmetics_, (this.bitField0_ & 0x40) != 0, this.getParentForChildren(), this.isClean());
                this.ownedCosmetics_ = null;
            }
            return this.ownedCosmeticsBuilder_;
        }

        @Override
        public boolean getHasAllCosmeticsFlag() {
            return this.hasAllCosmeticsFlag_;
        }

        public Builder setHasAllCosmeticsFlag(boolean bl) {
            this.hasAllCosmeticsFlag_ = bl;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearHasAllCosmeticsFlag() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.hasAllCosmeticsFlag_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public String getRankName() {
            Object object = this.rankName_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.rankName_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getRankNameBytes() {
            Object object = this.rankName_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.rankName_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setRankName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.rankName_ = string;
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder clearRankName() {
            this.rankName_ = LoginResponse.getDefaultInstance().getRankName();
            this.bitField0_ &= 0xFFFFFEFF;
            this.onChanged();
            return this;
        }

        public Builder setRankNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            LoginResponse.checkByteStringIsUtf8(byteString);
            this.rankName_ = byteString;
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getArtistTools() {
            return this.artistTools_;
        }

        public Builder setArtistTools(boolean bl) {
            this.artistTools_ = bl;
            this.bitField0_ |= 0x200;
            this.onChanged();
            return this;
        }

        public Builder clearArtistTools() {
            this.bitField0_ &= 0xFFFFFDFF;
            this.artistTools_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public int getCosmeticOwnershipVisibilityValue() {
            return this.cosmeticOwnershipVisibility_;
        }

        public Builder setCosmeticOwnershipVisibilityValue(int n) {
            this.cosmeticOwnershipVisibility_ = n;
            this.bitField0_ |= 0x400;
            this.onChanged();
            return this;
        }

        @Override
        public CosmeticOwnershipVisibility getCosmeticOwnershipVisibility() {
            CosmeticOwnershipVisibility cosmeticOwnershipVisibility = CosmeticOwnershipVisibility.forNumber(this.cosmeticOwnershipVisibility_);
            return cosmeticOwnershipVisibility == null ? CosmeticOwnershipVisibility.UNRECOGNIZED : cosmeticOwnershipVisibility;
        }

        public Builder setCosmeticOwnershipVisibility(CosmeticOwnershipVisibility cosmeticOwnershipVisibility) {
            if (cosmeticOwnershipVisibility == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 0x400;
            this.cosmeticOwnershipVisibility_ = cosmeticOwnershipVisibility.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearCosmeticOwnershipVisibility() {
            this.bitField0_ &= 0xFFFFFBFF;
            this.cosmeticOwnershipVisibility_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getTesterTools() {
            return this.testerTools_;
        }

        public Builder setTesterTools(boolean bl) {
            this.testerTools_ = bl;
            this.bitField0_ |= 0x800;
            this.onChanged();
            return this;
        }

        public Builder clearTesterTools() {
            this.bitField0_ &= 0xFFFFF7FF;
            this.testerTools_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_LoginResponse$Builder_clone();
        }
    }
}

