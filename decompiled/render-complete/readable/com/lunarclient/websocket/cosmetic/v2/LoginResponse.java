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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.CosmeticOwnershipVisibility;
import com.lunarclient.websocket.cosmetic.v2.LoginResponseOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.Outfit;
import com.lunarclient.websocket.cosmetic.v2.OutfitOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OutfitTree;
import com.lunarclient.websocket.cosmetic.v2.OutfitTreeOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OwnedCosmetic;
import com.lunarclient.websocket.cosmetic.v2.OwnedCosmeticOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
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
    final public static int LOGO_COLOR_FIELD_NUMBER = 1;
    private Color logoColor_;
    final public static int LOGO_ALWAYS_SHOW_FIELD_NUMBER = 2;
    private boolean logoAlwaysShow_ = false;
    final public static int PLUS_COLOR_FIELD_NUMBER = 3;
    private Color plusColor_;
    final public static int AVAILABLE_LUNAR_PLUS_COLORS_FIELD_NUMBER = 4;
    private List<Color> availableLunarPlusColors_;
    final public static int LUNAR_PLUS_FREE_COSMETIC_IDS_FIELD_NUMBER = 5;
    private Internal.IntList lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
    private int lunarPlusFreeCosmeticIdsMemoizedSerializedSize = -1;
    final public static int OWNED_COSMETICS_FIELD_NUMBER = 6;
    private List<OwnedCosmetic> ownedCosmetics_;
    final public static int HAS_ALL_COSMETICS_FLAG_FIELD_NUMBER = 7;
    private boolean hasAllCosmeticsFlag_ = false;
    final public static int RANK_NAME_FIELD_NUMBER = 8;
    private volatile Object rankName_ = "";
    final public static int FAVORITE_COSMETIC_IDS_FIELD_NUMBER = 9;
    private Internal.IntList favoriteCosmeticIds_ = LoginResponse.emptyIntList();
    private int favoriteCosmeticIdsMemoizedSerializedSize = -1;
    final public static int OUTFITS_FIELD_NUMBER = 10;
    private List<Outfit> outfits_;
    final public static int OUTFIT_TREE_FIELD_NUMBER = 11;
    private OutfitTree outfitTree_;
    final public static int ARTIST_TOOLS_FIELD_NUMBER = 12;
    private boolean artistTools_ = false;
    final public static int COSMETIC_OWNERSHIP_VISIBILITY_FIELD_NUMBER = 13;
    private int cosmeticOwnershipVisibility_ = 0;
    final public static int TESTER_TOOLS_FIELD_NUMBER = 14;
    private boolean testerTools_ = false;
    private byte memoizedIsInitialized = -1;
    final private static LoginResponse DEFAULT_INSTANCE = new LoginResponse();
    final private static Parser<LoginResponse> PARSER = new AbstractParser<LoginResponse>(){

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v2_LoginResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LoginResponse.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private LoginResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LoginResponse() {
        super();
        this.availableLunarPlusColors_ = Collections.emptyList();
        this.lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
        this.ownedCosmetics_ = Collections.emptyList();
        this.rankName_ = "";
        this.favoriteCosmeticIds_ = LoginResponse.emptyIntList();
        this.outfits_ = Collections.emptyList();
        this.cosmeticOwnershipVisibility_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LoginResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoginResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoginResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoginResponse.class, Builder.class);
    }

    @Override
    public boolean hasLogoColor() {
        return (this.bitField0_ & 1) != 0;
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
    public boolean hasPlusColor() {
        return (this.bitField0_ & 2) != 0;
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
    public List<Integer> getFavoriteCosmeticIdsList() {
        return this.favoriteCosmeticIds_;
    }

    @Override
    public int getFavoriteCosmeticIdsCount() {
        return this.favoriteCosmeticIds_.size();
    }

    @Override
    public int getFavoriteCosmeticIds(int n) {
        return this.favoriteCosmeticIds_.getInt(n);
    }

    @Override
    public List<Outfit> getOutfitsList() {
        return this.outfits_;
    }

    @Override
    public List<? extends OutfitOrBuilder> getOutfitsOrBuilderList() {
        return this.outfits_;
    }

    @Override
    public int getOutfitsCount() {
        return this.outfits_.size();
    }

    @Override
    public Outfit getOutfits(int n) {
        return this.outfits_.get(n);
    }

    @Override
    public OutfitOrBuilder getOutfitsOrBuilder(int n) {
        return this.outfits_.get(n);
    }

    @Override
    public boolean hasOutfitTree() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public OutfitTree getOutfitTree() {
        return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
    }

    @Override
    public OutfitTreeOrBuilder getOutfitTreeOrBuilder() {
        return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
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
            codedOutputStream.writeMessage(1, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            codedOutputStream.writeBool(2, this.logoAlwaysShow_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getPlusColor());
        }
        for (n = 0; n < this.availableLunarPlusColors_.size(); ++n) {
            codedOutputStream.writeMessage(4, this.availableLunarPlusColors_.get(n));
        }
        if (this.getLunarPlusFreeCosmeticIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(42);
            codedOutputStream.writeUInt32NoTag(this.lunarPlusFreeCosmeticIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.lunarPlusFreeCosmeticIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.lunarPlusFreeCosmeticIds_.getInt(n));
        }
        for (n = 0; n < this.ownedCosmetics_.size(); ++n) {
            codedOutputStream.writeMessage(6, this.ownedCosmetics_.get(n));
        }
        if (this.hasAllCosmeticsFlag_) {
            codedOutputStream.writeBool(7, this.hasAllCosmeticsFlag_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.rankName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 8, this.rankName_);
        }
        if (this.getFavoriteCosmeticIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(74);
            codedOutputStream.writeUInt32NoTag(this.favoriteCosmeticIdsMemoizedSerializedSize);
        }
        for (n = 0; n < this.favoriteCosmeticIds_.size(); ++n) {
            codedOutputStream.writeInt32NoTag(this.favoriteCosmeticIds_.getInt(n));
        }
        for (n = 0; n < this.outfits_.size(); ++n) {
            codedOutputStream.writeMessage(10, this.outfits_.get(n));
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(11, this.getOutfitTree());
        }
        if (this.artistTools_) {
            codedOutputStream.writeBool(12, this.artistTools_);
        }
        if (this.cosmeticOwnershipVisibility_ != CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(13, this.cosmeticOwnershipVisibility_);
        }
        if (this.testerTools_) {
            codedOutputStream.writeBool(14, this.testerTools_);
        }
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n;
        int n2;
        int n3 = this.memoizedSize;
        if (n3 != -1) {
            return n3;
        }
        n3 = 0;
        if ((this.bitField0_ & 1) != 0) {
            n3 += CodedOutputStream.computeMessageSize(1, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            n3 += CodedOutputStream.computeBoolSize(2, this.logoAlwaysShow_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n3 += CodedOutputStream.computeMessageSize(3, this.getPlusColor());
        }
        for (n2 = 0; n2 < this.availableLunarPlusColors_.size(); ++n2) {
            n3 += CodedOutputStream.computeMessageSize(4, this.availableLunarPlusColors_.get(n2));
        }
        n2 = 0;
        for (n = 0; n < this.lunarPlusFreeCosmeticIds_.size(); ++n) {
            n2 += CodedOutputStream.computeInt32SizeNoTag(this.lunarPlusFreeCosmeticIds_.getInt(n));
        }
        n3 += n2;
        if (!this.getLunarPlusFreeCosmeticIdsList().isEmpty()) {
            ++n3;
            n3 += CodedOutputStream.computeInt32SizeNoTag(n2);
        }
        this.lunarPlusFreeCosmeticIdsMemoizedSerializedSize = n2;
        for (n2 = 0; n2 < this.ownedCosmetics_.size(); ++n2) {
            n3 += CodedOutputStream.computeMessageSize(6, this.ownedCosmetics_.get(n2));
        }
        if (this.hasAllCosmeticsFlag_) {
            n3 += CodedOutputStream.computeBoolSize(7, this.hasAllCosmeticsFlag_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.rankName_)) {
            n3 += GeneratedMessageV3.computeStringSize(8, this.rankName_);
        }
        n2 = 0;
        for (n = 0; n < this.favoriteCosmeticIds_.size(); ++n) {
            n2 += CodedOutputStream.computeInt32SizeNoTag(this.favoriteCosmeticIds_.getInt(n));
        }
        n3 += n2;
        if (!this.getFavoriteCosmeticIdsList().isEmpty()) {
            ++n3;
            n3 += CodedOutputStream.computeInt32SizeNoTag(n2);
        }
        this.favoriteCosmeticIdsMemoizedSerializedSize = n2;
        for (n2 = 0; n2 < this.outfits_.size(); ++n2) {
            n3 += CodedOutputStream.computeMessageSize(10, this.outfits_.get(n2));
        }
        if ((this.bitField0_ & 4) != 0) {
            n3 += CodedOutputStream.computeMessageSize(11, this.getOutfitTree());
        }
        if (this.artistTools_) {
            n3 += CodedOutputStream.computeBoolSize(12, this.artistTools_);
        }
        if (this.cosmeticOwnershipVisibility_ != CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED.getNumber()) {
            n3 += CodedOutputStream.computeEnumSize(13, this.cosmeticOwnershipVisibility_);
        }
        if (this.testerTools_) {
            n3 += CodedOutputStream.computeBoolSize(14, this.testerTools_);
        }
        this.memoizedSize = n3 += this.getUnknownFields().getSerializedSize();
        return n3;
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
        if (this.hasLogoColor() != loginResponse.hasLogoColor()) {
            return false;
        }
        if (this.hasLogoColor() && !this.getLogoColor().equals(loginResponse.getLogoColor())) {
            return false;
        }
        if (this.getLogoAlwaysShow() != loginResponse.getLogoAlwaysShow()) {
            return false;
        }
        if (this.hasPlusColor() != loginResponse.hasPlusColor()) {
            return false;
        }
        if (this.hasPlusColor() && !this.getPlusColor().equals(loginResponse.getPlusColor())) {
            return false;
        }
        if (!this.getAvailableLunarPlusColorsList().equals(loginResponse.getAvailableLunarPlusColorsList())) {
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
        if (!this.getFavoriteCosmeticIdsList().equals(loginResponse.getFavoriteCosmeticIdsList())) {
            return false;
        }
        if (!this.getOutfitsList().equals(loginResponse.getOutfitsList())) {
            return false;
        }
        if (this.hasOutfitTree() != loginResponse.hasOutfitTree()) {
            return false;
        }
        if (this.hasOutfitTree() && !this.getOutfitTree().equals(loginResponse.getOutfitTree())) {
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
        if (this.hasLogoColor()) {
            n = 37 * n + 1;
            n = 53 * n + this.getLogoColor().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + Internal.hashBoolean(this.getLogoAlwaysShow());
        if (this.hasPlusColor()) {
            n = 37 * n + 3;
            n = 53 * n + this.getPlusColor().hashCode();
        }
        if (this.getAvailableLunarPlusColorsCount() > 0) {
            n = 37 * n + 4;
            n = 53 * n + this.getAvailableLunarPlusColorsList().hashCode();
        }
        if (this.getLunarPlusFreeCosmeticIdsCount() > 0) {
            n = 37 * n + 5;
            n = 53 * n + this.getLunarPlusFreeCosmeticIdsList().hashCode();
        }
        if (this.getOwnedCosmeticsCount() > 0) {
            n = 37 * n + 6;
            n = 53 * n + this.getOwnedCosmeticsList().hashCode();
        }
        n = 37 * n + 7;
        n = 53 * n + Internal.hashBoolean(this.getHasAllCosmeticsFlag());
        n = 37 * n + 8;
        n = 53 * n + this.getRankName().hashCode();
        if (this.getFavoriteCosmeticIdsCount() > 0) {
            n = 37 * n + 9;
            n = 53 * n + this.getFavoriteCosmeticIdsList().hashCode();
        }
        if (this.getOutfitsCount() > 0) {
            n = 37 * n + 10;
            n = 53 * n + this.getOutfitsList().hashCode();
        }
        if (this.hasOutfitTree()) {
            n = 37 * n + 11;
            n = 53 * n + this.getOutfitTree().hashCode();
        }
        n = 37 * n + 12;
        n = 53 * n + Internal.hashBoolean(this.getArtistTools());
        n = 37 * n + 13;
        n = 53 * n + this.cosmeticOwnershipVisibility_;
        n = 37 * n + 14;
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
    public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_newBuilderForType() {
        return LoginResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(LoginResponse loginResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_toBuilder().mergeFrom(loginResponse);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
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
    public LoginResponse com_lunarclient_websocket_cosmetic_v2_LoginResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_getDefaultInstanceForType();
    }

    static Internal.IntList access$2400() {
        return LoginResponse.emptyIntList();
    }

    static Internal.IntList access$2800() {
        return LoginResponse.emptyIntList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LoginResponseOrBuilder {
        private int bitField0_;
        private Color logoColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> logoColorBuilder_;
        private boolean logoAlwaysShow_;
        private Color plusColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> plusColorBuilder_;
        private List<Color> availableLunarPlusColors_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> availableLunarPlusColorsBuilder_;
        private Internal.IntList lunarPlusFreeCosmeticIds_ = LoginResponse.access$2400();
        private List<OwnedCosmetic> ownedCosmetics_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<OwnedCosmetic, OwnedCosmetic.Builder, OwnedCosmeticOrBuilder> ownedCosmeticsBuilder_;
        private boolean hasAllCosmeticsFlag_;
        private Object rankName_ = "";
        private Internal.IntList favoriteCosmeticIds_ = LoginResponse.access$2800();
        private List<Outfit> outfits_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Outfit, Outfit.Builder, OutfitOrBuilder> outfitsBuilder_;
        private OutfitTree outfitTree_;
        private SingleFieldBuilderV3<OutfitTree, OutfitTree.Builder, OutfitTreeOrBuilder> outfitTreeBuilder_;
        private boolean artistTools_;
        private int cosmeticOwnershipVisibility_ = 0;
        private boolean testerTools_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoginResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoginResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(LoginResponse.class, Builder.class);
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
                this.getLogoColorFieldBuilder();
                this.getPlusColorFieldBuilder();
                this.getAvailableLunarPlusColorsFieldBuilder();
                this.getOwnedCosmeticsFieldBuilder();
                this.getOutfitsFieldBuilder();
                this.getOutfitTreeFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.logoAlwaysShow_ = false;
            this.plusColor_ = null;
            if (this.plusColorBuilder_ != null) {
                this.plusColorBuilder_.dispose();
                this.plusColorBuilder_ = null;
            }
            if (this.availableLunarPlusColorsBuilder_ == null) {
                this.availableLunarPlusColors_ = Collections.emptyList();
            } else {
                this.availableLunarPlusColors_ = null;
                this.availableLunarPlusColorsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFF7;
            this.lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ownedCosmetics_ = Collections.emptyList();
            } else {
                this.ownedCosmetics_ = null;
                this.ownedCosmeticsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFDF;
            this.hasAllCosmeticsFlag_ = false;
            this.rankName_ = "";
            this.favoriteCosmeticIds_ = LoginResponse.emptyIntList();
            if (this.outfitsBuilder_ == null) {
                this.outfits_ = Collections.emptyList();
            } else {
                this.outfits_ = null;
                this.outfitsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFDFF;
            this.outfitTree_ = null;
            if (this.outfitTreeBuilder_ != null) {
                this.outfitTreeBuilder_.dispose();
                this.outfitTreeBuilder_ = null;
            }
            this.artistTools_ = false;
            this.cosmeticOwnershipVisibility_ = 0;
            this.testerTools_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_LoginResponse_descriptor;
        }

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v2_LoginResponse_getDefaultInstanceForType() {
            return LoginResponse.getDefaultInstance();
        }

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v2_LoginResponse_build() {
            LoginResponse loginResponse = this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial();
            if (!loginResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(loginResponse);
            }
            return loginResponse;
        }

        @Override
        public LoginResponse com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial() {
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
                if ((this.bitField0_ & 8) != 0) {
                    this.availableLunarPlusColors_ = Collections.unmodifiableList(this.availableLunarPlusColors_);
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                loginResponse.availableLunarPlusColors_ = this.availableLunarPlusColors_;
            } else {
                loginResponse.availableLunarPlusColors_ = this.availableLunarPlusColorsBuilder_.build();
            }
            if (this.ownedCosmeticsBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0) {
                    this.ownedCosmetics_ = Collections.unmodifiableList(this.ownedCosmetics_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                loginResponse.ownedCosmetics_ = this.ownedCosmetics_;
            } else {
                loginResponse.ownedCosmetics_ = this.ownedCosmeticsBuilder_.build();
            }
            if (this.outfitsBuilder_ == null) {
                if ((this.bitField0_ & 0x200) != 0) {
                    this.outfits_ = Collections.unmodifiableList(this.outfits_);
                    this.bitField0_ &= 0xFFFFFDFF;
                }
                loginResponse.outfits_ = this.outfits_;
            } else {
                loginResponse.outfits_ = this.outfitsBuilder_.build();
            }
        }

        private void buildPartial0(LoginResponse loginResponse) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                loginResponse.logoColor_ = this.logoColorBuilder_ == null ? this.logoColor_ : this.logoColorBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                loginResponse.logoAlwaysShow_ = this.logoAlwaysShow_;
            }
            if ((n & 4) != 0) {
                loginResponse.plusColor_ = this.plusColorBuilder_ == null ? this.plusColor_ : this.plusColorBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x10) != 0) {
                this.lunarPlusFreeCosmeticIds_.makeImmutable();
                loginResponse.lunarPlusFreeCosmeticIds_ = this.lunarPlusFreeCosmeticIds_;
            }
            if ((n & 0x40) != 0) {
                loginResponse.hasAllCosmeticsFlag_ = this.hasAllCosmeticsFlag_;
            }
            if ((n & 0x80) != 0) {
                loginResponse.rankName_ = this.rankName_;
            }
            if ((n & 0x100) != 0) {
                this.favoriteCosmeticIds_.makeImmutable();
                loginResponse.favoriteCosmeticIds_ = this.favoriteCosmeticIds_;
            }
            if ((n & 0x400) != 0) {
                loginResponse.outfitTree_ = this.outfitTreeBuilder_ == null ? this.outfitTree_ : this.outfitTreeBuilder_.build();
                n2 |= 4;
            }
            if ((n & 0x800) != 0) {
                loginResponse.artistTools_ = this.artistTools_;
            }
            if ((n & 0x1000) != 0) {
                loginResponse.cosmeticOwnershipVisibility_ = this.cosmeticOwnershipVisibility_;
            }
            if ((n & 0x2000) != 0) {
                loginResponse.testerTools_ = this.testerTools_;
            }
            LoginResponse loginResponse2 = loginResponse;
            loginResponse2.bitField0_ = loginResponse2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(Message message) {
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
            if (loginResponse.hasLogoColor()) {
                this.mergeLogoColor(loginResponse.getLogoColor());
            }
            if (loginResponse.getLogoAlwaysShow()) {
                this.setLogoAlwaysShow(loginResponse.getLogoAlwaysShow());
            }
            if (loginResponse.hasPlusColor()) {
                this.mergePlusColor(loginResponse.getPlusColor());
            }
            if (this.availableLunarPlusColorsBuilder_ == null) {
                if (!loginResponse.availableLunarPlusColors_.isEmpty()) {
                    if (this.availableLunarPlusColors_.isEmpty()) {
                        this.availableLunarPlusColors_ = loginResponse.availableLunarPlusColors_;
                        this.bitField0_ &= 0xFFFFFFF7;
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
                    this.bitField0_ &= 0xFFFFFFF7;
                    this.availableLunarPlusColorsBuilder_ = alwaysUseFieldBuilders ? this.getAvailableLunarPlusColorsFieldBuilder() : null;
                } else {
                    this.availableLunarPlusColorsBuilder_.addAllMessages(loginResponse.availableLunarPlusColors_);
                }
            }
            if (!loginResponse.lunarPlusFreeCosmeticIds_.isEmpty()) {
                if (this.lunarPlusFreeCosmeticIds_.isEmpty()) {
                    this.lunarPlusFreeCosmeticIds_ = loginResponse.lunarPlusFreeCosmeticIds_;
                    this.lunarPlusFreeCosmeticIds_.makeImmutable();
                    this.bitField0_ |= 0x10;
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
                        this.bitField0_ &= 0xFFFFFFDF;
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
                    this.bitField0_ &= 0xFFFFFFDF;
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
                this.bitField0_ |= 0x80;
                this.onChanged();
            }
            if (!loginResponse.favoriteCosmeticIds_.isEmpty()) {
                if (this.favoriteCosmeticIds_.isEmpty()) {
                    this.favoriteCosmeticIds_ = loginResponse.favoriteCosmeticIds_;
                    this.favoriteCosmeticIds_.makeImmutable();
                    this.bitField0_ |= 0x100;
                } else {
                    this.ensureFavoriteCosmeticIdsIsMutable();
                    this.favoriteCosmeticIds_.addAll(loginResponse.favoriteCosmeticIds_);
                }
                this.onChanged();
            }
            if (this.outfitsBuilder_ == null) {
                if (!loginResponse.outfits_.isEmpty()) {
                    if (this.outfits_.isEmpty()) {
                        this.outfits_ = loginResponse.outfits_;
                        this.bitField0_ &= 0xFFFFFDFF;
                    } else {
                        this.ensureOutfitsIsMutable();
                        this.outfits_.addAll(loginResponse.outfits_);
                    }
                    this.onChanged();
                }
            } else if (!loginResponse.outfits_.isEmpty()) {
                if (this.outfitsBuilder_.isEmpty()) {
                    this.outfitsBuilder_.dispose();
                    this.outfitsBuilder_ = null;
                    this.outfits_ = loginResponse.outfits_;
                    this.bitField0_ &= 0xFFFFFDFF;
                    this.outfitsBuilder_ = alwaysUseFieldBuilders ? this.getOutfitsFieldBuilder() : null;
                } else {
                    this.outfitsBuilder_.addAllMessages(loginResponse.outfits_);
                }
            }
            if (loginResponse.hasOutfitTree()) {
                this.mergeOutfitTree(loginResponse.getOutfitTree());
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
            this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeUnknownFields(loginResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block24: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block24;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getLogoColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block24;
                        }
                        case 16: {
                            this.logoAlwaysShow_ = codedInputStream.readBool();
                            this.bitField0_ |= 2;
                            continue block24;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getPlusColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block24;
                        }
                        case 34: {
                            Color color = codedInputStream.readMessage(Color.parser(), extensionRegistryLite);
                            if (this.availableLunarPlusColorsBuilder_ == null) {
                                this.ensureAvailableLunarPlusColorsIsMutable();
                                this.availableLunarPlusColors_.add(color);
                                continue block24;
                            }
                            this.availableLunarPlusColorsBuilder_.addMessage(color);
                            continue block24;
                        }
                        case 40: {
                            int n2 = codedInputStream.readInt32();
                            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
                            this.lunarPlusFreeCosmeticIds_.addInt(n2);
                            continue block24;
                        }
                        case 42: {
                            int n3 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n3);
                            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.lunarPlusFreeCosmeticIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block24;
                        }
                        case 50: {
                            OwnedCosmetic ownedCosmetic = codedInputStream.readMessage(OwnedCosmetic.parser(), extensionRegistryLite);
                            if (this.ownedCosmeticsBuilder_ == null) {
                                this.ensureOwnedCosmeticsIsMutable();
                                this.ownedCosmetics_.add(ownedCosmetic);
                                continue block24;
                            }
                            this.ownedCosmeticsBuilder_.addMessage(ownedCosmetic);
                            continue block24;
                        }
                        case 56: {
                            this.hasAllCosmeticsFlag_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x40;
                            continue block24;
                        }
                        case 66: {
                            this.rankName_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x80;
                            continue block24;
                        }
                        case 72: {
                            int n5 = codedInputStream.readInt32();
                            this.ensureFavoriteCosmeticIdsIsMutable();
                            this.favoriteCosmeticIds_.addInt(n5);
                            continue block24;
                        }
                        case 74: {
                            int n6 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n6);
                            this.ensureFavoriteCosmeticIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.favoriteCosmeticIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n4);
                            continue block24;
                        }
                        case 82: {
                            Outfit outfit = codedInputStream.readMessage(Outfit.parser(), extensionRegistryLite);
                            if (this.outfitsBuilder_ == null) {
                                this.ensureOutfitsIsMutable();
                                this.outfits_.add(outfit);
                                continue block24;
                            }
                            this.outfitsBuilder_.addMessage(outfit);
                            continue block24;
                        }
                        case 90: {
                            codedInputStream.readMessage(this.getOutfitTreeFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x400;
                            continue block24;
                        }
                        case 96: {
                            this.artistTools_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x800;
                            continue block24;
                        }
                        case 104: {
                            this.cosmeticOwnershipVisibility_ = codedInputStream.readEnum();
                            this.bitField0_ |= 0x1000;
                            continue block24;
                        }
                        case 112: {
                            this.testerTools_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x2000;
                            continue block24;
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
        public boolean hasLogoColor() {
            return (this.bitField0_ & 1) != 0;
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setLogoColor(Color.Builder builder) {
            if (this.logoColorBuilder_ == null) {
                this.logoColor_ = builder.build();
            } else {
                this.logoColorBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeLogoColor(Color color) {
            if (this.logoColorBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.logoColor_ != null && this.logoColor_ != Color.getDefaultInstance()) {
                    this.getLogoColorBuilder().mergeFrom(color);
                } else {
                    this.logoColor_ = color;
                }
            } else {
                this.logoColorBuilder_.mergeFrom(color);
            }
            if (this.logoColor_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLogoColor() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getLogoColorBuilder() {
            this.bitField0_ |= 1;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearLogoAlwaysShow() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.logoAlwaysShow_ = false;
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

        private void ensureAvailableLunarPlusColorsIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.availableLunarPlusColors_ = new ArrayList<Color>(this.availableLunarPlusColors_);
                this.bitField0_ |= 8;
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
                this.bitField0_ &= 0xFFFFFFF7;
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
                this.availableLunarPlusColorsBuilder_ = new RepeatedFieldBuilderV3(this.availableLunarPlusColors_, (this.bitField0_ & 8) != 0, this.getParentForChildren(), this.isClean());
                this.availableLunarPlusColors_ = null;
            }
            return this.availableLunarPlusColorsBuilder_;
        }

        private void ensureLunarPlusFreeCosmeticIdsIsMutable() {
            if (!this.lunarPlusFreeCosmeticIds_.isModifiable()) {
                this.lunarPlusFreeCosmeticIds_ = (Internal.IntList)LoginResponse.makeMutableCopy(this.lunarPlusFreeCosmeticIds_);
            }
            this.bitField0_ |= 0x10;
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
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder addLunarPlusFreeCosmeticIds(int n) {
            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
            this.lunarPlusFreeCosmeticIds_.addInt(n);
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder addAllLunarPlusFreeCosmeticIds(Iterable<? extends Integer> iterable) {
            this.ensureLunarPlusFreeCosmeticIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.lunarPlusFreeCosmeticIds_);
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearLunarPlusFreeCosmeticIds() {
            this.lunarPlusFreeCosmeticIds_ = LoginResponse.emptyIntList();
            this.bitField0_ &= 0xFFFFFFEF;
            this.onChanged();
            return this;
        }

        private void ensureOwnedCosmeticsIsMutable() {
            if ((this.bitField0_ & 0x20) == 0) {
                this.ownedCosmetics_ = new ArrayList<OwnedCosmetic>(this.ownedCosmetics_);
                this.bitField0_ |= 0x20;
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
                this.ownedCosmetics_.set(n, builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build());
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build());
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
                this.ownedCosmetics_.add(builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build());
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build());
            }
            return this;
        }

        public Builder addOwnedCosmetics(int n, OwnedCosmetic.Builder builder) {
            if (this.ownedCosmeticsBuilder_ == null) {
                this.ensureOwnedCosmeticsIsMutable();
                this.ownedCosmetics_.add(n, builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build());
                this.onChanged();
            } else {
                this.ownedCosmeticsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build());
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
                this.bitField0_ &= 0xFFFFFFDF;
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
                this.ownedCosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.ownedCosmetics_, (this.bitField0_ & 0x20) != 0, this.getParentForChildren(), this.isClean());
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
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearHasAllCosmeticsFlag() {
            this.bitField0_ &= 0xFFFFFFBF;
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
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearRankName() {
            this.rankName_ = LoginResponse.getDefaultInstance().getRankName();
            this.bitField0_ &= 0xFFFFFF7F;
            this.onChanged();
            return this;
        }

        public Builder setRankNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            LoginResponse.checkByteStringIsUtf8(byteString);
            this.rankName_ = byteString;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        private void ensureFavoriteCosmeticIdsIsMutable() {
            if (!this.favoriteCosmeticIds_.isModifiable()) {
                this.favoriteCosmeticIds_ = (Internal.IntList)LoginResponse.makeMutableCopy(this.favoriteCosmeticIds_);
            }
            this.bitField0_ |= 0x100;
        }

        @Override
        public List<Integer> getFavoriteCosmeticIdsList() {
            this.favoriteCosmeticIds_.makeImmutable();
            return this.favoriteCosmeticIds_;
        }

        @Override
        public int getFavoriteCosmeticIdsCount() {
            return this.favoriteCosmeticIds_.size();
        }

        @Override
        public int getFavoriteCosmeticIds(int n) {
            return this.favoriteCosmeticIds_.getInt(n);
        }

        public Builder setFavoriteCosmeticIds(int n, int n2) {
            this.ensureFavoriteCosmeticIdsIsMutable();
            this.favoriteCosmeticIds_.setInt(n, n2);
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder addFavoriteCosmeticIds(int n) {
            this.ensureFavoriteCosmeticIdsIsMutable();
            this.favoriteCosmeticIds_.addInt(n);
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder addAllFavoriteCosmeticIds(Iterable<? extends Integer> iterable) {
            this.ensureFavoriteCosmeticIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.favoriteCosmeticIds_);
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder clearFavoriteCosmeticIds() {
            this.favoriteCosmeticIds_ = LoginResponse.emptyIntList();
            this.bitField0_ &= 0xFFFFFEFF;
            this.onChanged();
            return this;
        }

        private void ensureOutfitsIsMutable() {
            if ((this.bitField0_ & 0x200) == 0) {
                this.outfits_ = new ArrayList<Outfit>(this.outfits_);
                this.bitField0_ |= 0x200;
            }
        }

        @Override
        public List<Outfit> getOutfitsList() {
            if (this.outfitsBuilder_ == null) {
                return Collections.unmodifiableList(this.outfits_);
            }
            return this.outfitsBuilder_.getMessageList();
        }

        @Override
        public int getOutfitsCount() {
            if (this.outfitsBuilder_ == null) {
                return this.outfits_.size();
            }
            return this.outfitsBuilder_.getCount();
        }

        @Override
        public Outfit getOutfits(int n) {
            if (this.outfitsBuilder_ == null) {
                return this.outfits_.get(n);
            }
            return this.outfitsBuilder_.getMessage(n);
        }

        public Builder setOutfits(int n, Outfit outfit) {
            if (this.outfitsBuilder_ == null) {
                if (outfit == null) {
                    throw new NullPointerException();
                }
                this.ensureOutfitsIsMutable();
                this.outfits_.set(n, outfit);
                this.onChanged();
            } else {
                this.outfitsBuilder_.setMessage(n, outfit);
            }
            return this;
        }

        public Builder setOutfits(int n, Outfit.Builder builder) {
            if (this.outfitsBuilder_ == null) {
                this.ensureOutfitsIsMutable();
                this.outfits_.set(n, builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build());
                this.onChanged();
            } else {
                this.outfitsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build());
            }
            return this;
        }

        public Builder addOutfits(Outfit outfit) {
            if (this.outfitsBuilder_ == null) {
                if (outfit == null) {
                    throw new NullPointerException();
                }
                this.ensureOutfitsIsMutable();
                this.outfits_.add(outfit);
                this.onChanged();
            } else {
                this.outfitsBuilder_.addMessage(outfit);
            }
            return this;
        }

        public Builder addOutfits(int n, Outfit outfit) {
            if (this.outfitsBuilder_ == null) {
                if (outfit == null) {
                    throw new NullPointerException();
                }
                this.ensureOutfitsIsMutable();
                this.outfits_.add(n, outfit);
                this.onChanged();
            } else {
                this.outfitsBuilder_.addMessage(n, outfit);
            }
            return this;
        }

        public Builder addOutfits(Outfit.Builder builder) {
            if (this.outfitsBuilder_ == null) {
                this.ensureOutfitsIsMutable();
                this.outfits_.add(builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build());
                this.onChanged();
            } else {
                this.outfitsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build());
            }
            return this;
        }

        public Builder addOutfits(int n, Outfit.Builder builder) {
            if (this.outfitsBuilder_ == null) {
                this.ensureOutfitsIsMutable();
                this.outfits_.add(n, builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build());
                this.onChanged();
            } else {
                this.outfitsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build());
            }
            return this;
        }

        public Builder addAllOutfits(Iterable<? extends Outfit> iterable) {
            if (this.outfitsBuilder_ == null) {
                this.ensureOutfitsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.outfits_);
                this.onChanged();
            } else {
                this.outfitsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearOutfits() {
            if (this.outfitsBuilder_ == null) {
                this.outfits_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFDFF;
                this.onChanged();
            } else {
                this.outfitsBuilder_.clear();
            }
            return this;
        }

        public Builder removeOutfits(int n) {
            if (this.outfitsBuilder_ == null) {
                this.ensureOutfitsIsMutable();
                this.outfits_.remove(n);
                this.onChanged();
            } else {
                this.outfitsBuilder_.remove(n);
            }
            return this;
        }

        public Outfit.Builder getOutfitsBuilder(int n) {
            return this.getOutfitsFieldBuilder().getBuilder(n);
        }

        @Override
        public OutfitOrBuilder getOutfitsOrBuilder(int n) {
            if (this.outfitsBuilder_ == null) {
                return this.outfits_.get(n);
            }
            return this.outfitsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends OutfitOrBuilder> getOutfitsOrBuilderList() {
            if (this.outfitsBuilder_ != null) {
                return this.outfitsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.outfits_);
        }

        public Outfit.Builder addOutfitsBuilder() {
            return this.getOutfitsFieldBuilder().addBuilder(Outfit.getDefaultInstance());
        }

        public Outfit.Builder addOutfitsBuilder(int n) {
            return this.getOutfitsFieldBuilder().addBuilder(n, Outfit.getDefaultInstance());
        }

        public List<Outfit.Builder> getOutfitsBuilderList() {
            return this.getOutfitsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Outfit, Outfit.Builder, OutfitOrBuilder> getOutfitsFieldBuilder() {
            if (this.outfitsBuilder_ == null) {
                this.outfitsBuilder_ = new RepeatedFieldBuilderV3(this.outfits_, (this.bitField0_ & 0x200) != 0, this.getParentForChildren(), this.isClean());
                this.outfits_ = null;
            }
            return this.outfitsBuilder_;
        }

        @Override
        public boolean hasOutfitTree() {
            return (this.bitField0_ & 0x400) != 0;
        }

        @Override
        public OutfitTree getOutfitTree() {
            if (this.outfitTreeBuilder_ == null) {
                return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
            }
            return this.outfitTreeBuilder_.getMessage();
        }

        public Builder setOutfitTree(OutfitTree outfitTree) {
            if (this.outfitTreeBuilder_ == null) {
                if (outfitTree == null) {
                    throw new NullPointerException();
                }
                this.outfitTree_ = outfitTree;
            } else {
                this.outfitTreeBuilder_.setMessage(outfitTree);
            }
            this.bitField0_ |= 0x400;
            this.onChanged();
            return this;
        }

        public Builder setOutfitTree(OutfitTree.Builder builder) {
            if (this.outfitTreeBuilder_ == null) {
                this.outfitTree_ = builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree_build();
            } else {
                this.outfitTreeBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_OutfitTree_build());
            }
            this.bitField0_ |= 0x400;
            this.onChanged();
            return this;
        }

        public Builder mergeOutfitTree(OutfitTree outfitTree) {
            if (this.outfitTreeBuilder_ == null) {
                if ((this.bitField0_ & 0x400) != 0 && this.outfitTree_ != null && this.outfitTree_ != OutfitTree.getDefaultInstance()) {
                    this.getOutfitTreeBuilder().mergeFrom(outfitTree);
                } else {
                    this.outfitTree_ = outfitTree;
                }
            } else {
                this.outfitTreeBuilder_.mergeFrom(outfitTree);
            }
            if (this.outfitTree_ != null) {
                this.bitField0_ |= 0x400;
                this.onChanged();
            }
            return this;
        }

        public Builder clearOutfitTree() {
            this.bitField0_ &= 0xFFFFFBFF;
            this.outfitTree_ = null;
            if (this.outfitTreeBuilder_ != null) {
                this.outfitTreeBuilder_.dispose();
                this.outfitTreeBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public OutfitTree.Builder getOutfitTreeBuilder() {
            this.bitField0_ |= 0x400;
            this.onChanged();
            return this.getOutfitTreeFieldBuilder().getBuilder();
        }

        @Override
        public OutfitTreeOrBuilder getOutfitTreeOrBuilder() {
            if (this.outfitTreeBuilder_ != null) {
                return this.outfitTreeBuilder_.getMessageOrBuilder();
            }
            return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
        }

        private SingleFieldBuilderV3<OutfitTree, OutfitTree.Builder, OutfitTreeOrBuilder> getOutfitTreeFieldBuilder() {
            if (this.outfitTreeBuilder_ == null) {
                this.outfitTreeBuilder_ = new SingleFieldBuilderV3(this.getOutfitTree(), this.getParentForChildren(), this.isClean());
                this.outfitTree_ = null;
            }
            return this.outfitTreeBuilder_;
        }

        @Override
        public boolean getArtistTools() {
            return this.artistTools_;
        }

        public Builder setArtistTools(boolean bl) {
            this.artistTools_ = bl;
            this.bitField0_ |= 0x800;
            this.onChanged();
            return this;
        }

        public Builder clearArtistTools() {
            this.bitField0_ &= 0xFFFFF7FF;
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
            this.bitField0_ |= 0x1000;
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
            this.bitField0_ |= 0x1000;
            this.cosmeticOwnershipVisibility_ = cosmeticOwnershipVisibility.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearCosmeticOwnershipVisibility() {
            this.bitField0_ &= 0xFFFFEFFF;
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
            this.bitField0_ |= 0x2000;
            this.onChanged();
            return this;
        }

        public Builder clearTesterTools() {
            this.bitField0_ &= 0xFFFFDFFF;
            this.testerTools_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_LoginResponse$Builder_clone();
        }
    }
}

