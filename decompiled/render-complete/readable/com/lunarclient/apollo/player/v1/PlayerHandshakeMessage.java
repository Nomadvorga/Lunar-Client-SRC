/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player.v1;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.MapFieldBuilder;
import com.google.protobuf.MapFieldReflectionAccessor;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.Value;
import com.google.protobuf.ValueOrBuilder;
import com.google.protobuf.WireFormat;
import com.lunarclient.apollo.common.v1.LunarClientVersion;
import com.lunarclient.apollo.common.v1.LunarClientVersionOrBuilder;
import com.lunarclient.apollo.common.v1.MinecraftVersion;
import com.lunarclient.apollo.common.v1.MinecraftVersionOrBuilder;
import com.lunarclient.apollo.player.v1.EmbeddedCheckoutSupport;
import com.lunarclient.apollo.player.v1.HandshakeProto;
import com.lunarclient.apollo.player.v1.ModMessage;
import com.lunarclient.apollo.player.v1.ModMessageOrBuilder;
import com.lunarclient.apollo.player.v1.PlayerHandshakeMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class PlayerHandshakeMessage
extends GeneratedMessageV3
implements PlayerHandshakeMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int MINECRAFT_VERSION_FIELD_NUMBER = 1;
    private MinecraftVersion minecraftVersion_;
    public static final int LUNAR_CLIENT_VERSION_FIELD_NUMBER = 2;
    private LunarClientVersion lunarClientVersion_;
    public static final int INSTALLED_MODS_FIELD_NUMBER = 3;
    private List<ModMessage> installedMods_;
    public static final int EMBEDDED_CHECKOUT_SUPPORT_FIELD_NUMBER = 4;
    private int embeddedCheckoutSupport_ = 0;
    public static final int MOD_STATUS_FIELD_NUMBER = 5;
    private MapField<String, Value> modStatus_;
    private byte memoizedIsInitialized = -1;
    private static final PlayerHandshakeMessage DEFAULT_INSTANCE = new PlayerHandshakeMessage();
    private static final Parser<PlayerHandshakeMessage> PARSER = new AbstractParser<PlayerHandshakeMessage>(){

        @Override
        public PlayerHandshakeMessage com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerHandshakeMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerHandshakeMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerHandshakeMessage() {
        super();
        this.installedMods_ = Collections.emptyList();
        this.embeddedCheckoutSupport_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerHandshakeMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return HandshakeProto.internal_static_lunarclient_apollo_player_v1_PlayerHandshakeMessage_descriptor;
    }

    @Override
    protected MapFieldReflectionAccessor internalGetMapFieldReflection(int n) {
        switch (n) {
            case 5: {
                return this.internalGetModStatus();
            }
        }
        throw new RuntimeException("Invalid map field number: " + n);
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return HandshakeProto.internal_static_lunarclient_apollo_player_v1_PlayerHandshakeMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerHandshakeMessage.class, Builder.class);
    }

    @Override
    public boolean hasMinecraftVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public MinecraftVersion getMinecraftVersion() {
        return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
    }

    @Override
    public MinecraftVersionOrBuilder getMinecraftVersionOrBuilder() {
        return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
    }

    @Override
    public boolean hasLunarClientVersion() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public LunarClientVersion getLunarClientVersion() {
        return this.lunarClientVersion_ == null ? LunarClientVersion.getDefaultInstance() : this.lunarClientVersion_;
    }

    @Override
    public LunarClientVersionOrBuilder getLunarClientVersionOrBuilder() {
        return this.lunarClientVersion_ == null ? LunarClientVersion.getDefaultInstance() : this.lunarClientVersion_;
    }

    @Override
    @Deprecated
    public List<ModMessage> getInstalledModsList() {
        return this.installedMods_;
    }

    @Override
    @Deprecated
    public List<? extends ModMessageOrBuilder> getInstalledModsOrBuilderList() {
        return this.installedMods_;
    }

    @Override
    @Deprecated
    public int getInstalledModsCount() {
        return this.installedMods_.size();
    }

    @Override
    @Deprecated
    public ModMessage getInstalledMods(int n) {
        return this.installedMods_.get(n);
    }

    @Override
    @Deprecated
    public ModMessageOrBuilder getInstalledModsOrBuilder(int n) {
        return this.installedMods_.get(n);
    }

    @Override
    public int getEmbeddedCheckoutSupportValue() {
        return this.embeddedCheckoutSupport_;
    }

    @Override
    public EmbeddedCheckoutSupport getEmbeddedCheckoutSupport() {
        EmbeddedCheckoutSupport embeddedCheckoutSupport = EmbeddedCheckoutSupport.forNumber(this.embeddedCheckoutSupport_);
        return embeddedCheckoutSupport == null ? EmbeddedCheckoutSupport.UNRECOGNIZED : embeddedCheckoutSupport;
    }

    private MapField<String, Value> internalGetModStatus() {
        if (this.modStatus_ == null) {
            return MapField.emptyMapField(ModStatusDefaultEntryHolder.defaultEntry);
        }
        return this.modStatus_;
    }

    @Override
    public int getModStatusCount() {
        return this.internalGetModStatus().getMap().size();
    }

    @Override
    public boolean containsModStatus(String string) {
        if (string == null) {
            throw new NullPointerException("map key");
        }
        return this.internalGetModStatus().getMap().containsKey(string);
    }

    @Override
    @Deprecated
    public Map<String, Value> getModStatus() {
        return this.getModStatusMap();
    }

    @Override
    public Map<String, Value> getModStatusMap() {
        return this.internalGetModStatus().getMap();
    }

    @Override
    public Value getModStatusOrDefault(String string, Value value) {
        if (string == null) {
            throw new NullPointerException("map key");
        }
        Map<String, Value> map = this.internalGetModStatus().getMap();
        return map.containsKey(string) ? map.get(string) : value;
    }

    @Override
    public Value getModStatusOrThrow(String string) {
        if (string == null) {
            throw new NullPointerException("map key");
        }
        Map<String, Value> map = this.internalGetModStatus().getMap();
        if (!map.containsKey(string)) {
            throw new IllegalArgumentException();
        }
        return map.get(string);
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getMinecraftVersion());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getLunarClientVersion());
        }
        for (int i = 0; i < this.installedMods_.size(); ++i) {
            codedOutputStream.writeMessage(3, this.installedMods_.get(i));
        }
        if (this.embeddedCheckoutSupport_ != EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(4, this.embeddedCheckoutSupport_);
        }
        GeneratedMessageV3.serializeStringMapTo(codedOutputStream, this.internalGetModStatus(), ModStatusDefaultEntryHolder.defaultEntry, 5);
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
            n += CodedOutputStream.computeMessageSize(1, this.getMinecraftVersion());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getLunarClientVersion());
        }
        for (int i = 0; i < this.installedMods_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(3, this.installedMods_.get(i));
        }
        if (this.embeddedCheckoutSupport_ != EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(4, this.embeddedCheckoutSupport_);
        }
        for (Map.Entry<String, Value> entry : this.internalGetModStatus().getMap().entrySet()) {
            Message message = ((MapEntry.Builder)ModStatusDefaultEntryHolder.defaultEntry.newBuilderForType()).setKey(entry.getKey()).setValue(entry.getValue()).build();
            n += CodedOutputStream.computeMessageSize(5, message);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerHandshakeMessage)) {
            return super.equals(object);
        }
        PlayerHandshakeMessage playerHandshakeMessage = (PlayerHandshakeMessage)object;
        if (this.hasMinecraftVersion() != playerHandshakeMessage.hasMinecraftVersion()) {
            return false;
        }
        if (this.hasMinecraftVersion() && !this.getMinecraftVersion().equals(playerHandshakeMessage.getMinecraftVersion())) {
            return false;
        }
        if (this.hasLunarClientVersion() != playerHandshakeMessage.hasLunarClientVersion()) {
            return false;
        }
        if (this.hasLunarClientVersion() && !this.getLunarClientVersion().equals(playerHandshakeMessage.getLunarClientVersion())) {
            return false;
        }
        if (!this.getInstalledModsList().equals(playerHandshakeMessage.getInstalledModsList())) {
            return false;
        }
        if (this.embeddedCheckoutSupport_ != playerHandshakeMessage.embeddedCheckoutSupport_) {
            return false;
        }
        if (!this.internalGetModStatus().equals(playerHandshakeMessage.internalGetModStatus())) {
            return false;
        }
        return this.getUnknownFields().equals(playerHandshakeMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerHandshakeMessage.getDescriptor().hashCode();
        if (this.hasMinecraftVersion()) {
            n = 37 * n + 1;
            n = 53 * n + this.getMinecraftVersion().hashCode();
        }
        if (this.hasLunarClientVersion()) {
            n = 37 * n + 2;
            n = 53 * n + this.getLunarClientVersion().hashCode();
        }
        if (this.getInstalledModsCount() > 0) {
            n = 37 * n + 3;
            n = 53 * n + this.getInstalledModsList().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + this.embeddedCheckoutSupport_;
        if (!this.internalGetModStatus().getMap().isEmpty()) {
            n = 37 * n + 5;
            n = 53 * n + this.internalGetModStatus().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerHandshakeMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerHandshakeMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerHandshakeMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerHandshakeMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerHandshakeMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerHandshakeMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerHandshakeMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerHandshakeMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerHandshakeMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerHandshakeMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerHandshakeMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerHandshakeMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_newBuilderForType() {
        return PlayerHandshakeMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerHandshakeMessage playerHandshakeMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_toBuilder().mergeFrom(playerHandshakeMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerHandshakeMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerHandshakeMessage> parser() {
        return PARSER;
    }

    public Parser<PlayerHandshakeMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerHandshakeMessage com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerHandshakeMessageOrBuilder {
        private int bitField0_;
        private MinecraftVersion minecraftVersion_;
        private SingleFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> minecraftVersionBuilder_;
        private LunarClientVersion lunarClientVersion_;
        private SingleFieldBuilderV3<LunarClientVersion, LunarClientVersion.Builder, LunarClientVersionOrBuilder> lunarClientVersionBuilder_;
        private List<ModMessage> installedMods_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<ModMessage, ModMessage.Builder, ModMessageOrBuilder> installedModsBuilder_;
        private int embeddedCheckoutSupport_ = 0;
        private static final ModStatusConverter modStatusConverter = new ModStatusConverter();
        private MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder> modStatus_;

        public static final Descriptors.Descriptor getDescriptor() {
            return HandshakeProto.internal_static_lunarclient_apollo_player_v1_PlayerHandshakeMessage_descriptor;
        }

        @Override
        protected MapFieldReflectionAccessor internalGetMapFieldReflection(int n) {
            switch (n) {
                case 5: {
                    return this.internalGetModStatus();
                }
            }
            throw new RuntimeException("Invalid map field number: " + n);
        }

        @Override
        protected MapFieldReflectionAccessor internalGetMutableMapFieldReflection(int n) {
            switch (n) {
                case 5: {
                    return this.internalGetMutableModStatus();
                }
            }
            throw new RuntimeException("Invalid map field number: " + n);
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return HandshakeProto.internal_static_lunarclient_apollo_player_v1_PlayerHandshakeMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerHandshakeMessage.class, Builder.class);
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
                this.getMinecraftVersionFieldBuilder();
                this.getLunarClientVersionFieldBuilder();
                this.getInstalledModsFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.minecraftVersion_ = null;
            if (this.minecraftVersionBuilder_ != null) {
                this.minecraftVersionBuilder_.dispose();
                this.minecraftVersionBuilder_ = null;
            }
            this.lunarClientVersion_ = null;
            if (this.lunarClientVersionBuilder_ != null) {
                this.lunarClientVersionBuilder_.dispose();
                this.lunarClientVersionBuilder_ = null;
            }
            if (this.installedModsBuilder_ == null) {
                this.installedMods_ = Collections.emptyList();
            } else {
                this.installedMods_ = null;
                this.installedModsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFB;
            this.embeddedCheckoutSupport_ = 0;
            this.internalGetMutableModStatus().clear();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return HandshakeProto.internal_static_lunarclient_apollo_player_v1_PlayerHandshakeMessage_descriptor;
        }

        @Override
        public PlayerHandshakeMessage com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_getDefaultInstanceForType() {
            return PlayerHandshakeMessage.getDefaultInstance();
        }

        @Override
        public PlayerHandshakeMessage com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_build() {
            PlayerHandshakeMessage playerHandshakeMessage = this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial();
            if (!playerHandshakeMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerHandshakeMessage);
            }
            return playerHandshakeMessage;
        }

        @Override
        public PlayerHandshakeMessage com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial() {
            PlayerHandshakeMessage playerHandshakeMessage = new PlayerHandshakeMessage(this);
            this.buildPartialRepeatedFields(playerHandshakeMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerHandshakeMessage);
            }
            this.onBuilt();
            return playerHandshakeMessage;
        }

        private void buildPartialRepeatedFields(PlayerHandshakeMessage playerHandshakeMessage) {
            if (this.installedModsBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0) {
                    this.installedMods_ = Collections.unmodifiableList(this.installedMods_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                playerHandshakeMessage.installedMods_ = this.installedMods_;
            } else {
                playerHandshakeMessage.installedMods_ = this.installedModsBuilder_.build();
            }
        }

        private void buildPartial0(PlayerHandshakeMessage playerHandshakeMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerHandshakeMessage.minecraftVersion_ = this.minecraftVersionBuilder_ == null ? this.minecraftVersion_ : this.minecraftVersionBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerHandshakeMessage.lunarClientVersion_ = this.lunarClientVersionBuilder_ == null ? this.lunarClientVersion_ : this.lunarClientVersionBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                playerHandshakeMessage.embeddedCheckoutSupport_ = this.embeddedCheckoutSupport_;
            }
            if ((n & 0x10) != 0) {
                playerHandshakeMessage.modStatus_ = this.internalGetModStatus().build(ModStatusDefaultEntryHolder.defaultEntry);
            }
            PlayerHandshakeMessage playerHandshakeMessage2 = playerHandshakeMessage;
            playerHandshakeMessage2.bitField0_ = playerHandshakeMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerHandshakeMessage) {
                return this.mergeFrom((PlayerHandshakeMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerHandshakeMessage playerHandshakeMessage) {
            if (playerHandshakeMessage == PlayerHandshakeMessage.getDefaultInstance()) {
                return this;
            }
            if (playerHandshakeMessage.hasMinecraftVersion()) {
                this.mergeMinecraftVersion(playerHandshakeMessage.getMinecraftVersion());
            }
            if (playerHandshakeMessage.hasLunarClientVersion()) {
                this.mergeLunarClientVersion(playerHandshakeMessage.getLunarClientVersion());
            }
            if (this.installedModsBuilder_ == null) {
                if (!playerHandshakeMessage.installedMods_.isEmpty()) {
                    if (this.installedMods_.isEmpty()) {
                        this.installedMods_ = playerHandshakeMessage.installedMods_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    } else {
                        this.ensureInstalledModsIsMutable();
                        this.installedMods_.addAll(playerHandshakeMessage.installedMods_);
                    }
                    this.onChanged();
                }
            } else if (!playerHandshakeMessage.installedMods_.isEmpty()) {
                if (this.installedModsBuilder_.isEmpty()) {
                    this.installedModsBuilder_.dispose();
                    this.installedModsBuilder_ = null;
                    this.installedMods_ = playerHandshakeMessage.installedMods_;
                    this.bitField0_ &= 0xFFFFFFFB;
                    this.installedModsBuilder_ = alwaysUseFieldBuilders ? this.getInstalledModsFieldBuilder() : null;
                } else {
                    this.installedModsBuilder_.addAllMessages(playerHandshakeMessage.installedMods_);
                }
            }
            if (playerHandshakeMessage.embeddedCheckoutSupport_ != 0) {
                this.setEmbeddedCheckoutSupportValue(playerHandshakeMessage.getEmbeddedCheckoutSupportValue());
            }
            this.internalGetMutableModStatus().mergeFrom(playerHandshakeMessage.internalGetModStatus());
            this.bitField0_ |= 0x10;
            this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeUnknownFields(playerHandshakeMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block13: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block13;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getMinecraftVersionFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getLunarClientVersionFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 26: {
                            AbstractMessage abstractMessage = codedInputStream.readMessage(ModMessage.parser(), extensionRegistryLite);
                            if (this.installedModsBuilder_ == null) {
                                this.ensureInstalledModsIsMutable();
                                this.installedMods_.add((ModMessage)abstractMessage);
                                continue block13;
                            }
                            this.installedModsBuilder_.addMessage((ModMessage)abstractMessage);
                            continue block13;
                        }
                        case 32: {
                            this.embeddedCheckoutSupport_ = codedInputStream.readEnum();
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 42: {
                            AbstractMessage abstractMessage = codedInputStream.readMessage(ModStatusDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistryLite);
                            this.internalGetMutableModStatus().ensureBuilderMap().put((String)((MapEntry)abstractMessage).getKey(), (ValueOrBuilder)((MapEntry)abstractMessage).getValue());
                            this.bitField0_ |= 0x10;
                            continue block13;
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
        public boolean hasMinecraftVersion() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public MinecraftVersion getMinecraftVersion() {
            if (this.minecraftVersionBuilder_ == null) {
                return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
            }
            return this.minecraftVersionBuilder_.getMessage();
        }

        public Builder setMinecraftVersion(MinecraftVersion minecraftVersion) {
            if (this.minecraftVersionBuilder_ == null) {
                if (minecraftVersion == null) {
                    throw new NullPointerException();
                }
                this.minecraftVersion_ = minecraftVersion;
            } else {
                this.minecraftVersionBuilder_.setMessage(minecraftVersion);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setMinecraftVersion(MinecraftVersion.Builder builder) {
            if (this.minecraftVersionBuilder_ == null) {
                this.minecraftVersion_ = builder.com_lunarclient_apollo_common_v1_MinecraftVersion_build();
            } else {
                this.minecraftVersionBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_MinecraftVersion_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeMinecraftVersion(MinecraftVersion minecraftVersion) {
            if (this.minecraftVersionBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.minecraftVersion_ != null && this.minecraftVersion_ != MinecraftVersion.getDefaultInstance()) {
                    this.getMinecraftVersionBuilder().mergeFrom(minecraftVersion);
                } else {
                    this.minecraftVersion_ = minecraftVersion;
                }
            } else {
                this.minecraftVersionBuilder_.mergeFrom(minecraftVersion);
            }
            if (this.minecraftVersion_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearMinecraftVersion() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.minecraftVersion_ = null;
            if (this.minecraftVersionBuilder_ != null) {
                this.minecraftVersionBuilder_.dispose();
                this.minecraftVersionBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public MinecraftVersion.Builder getMinecraftVersionBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getMinecraftVersionFieldBuilder().getBuilder();
        }

        @Override
        public MinecraftVersionOrBuilder getMinecraftVersionOrBuilder() {
            if (this.minecraftVersionBuilder_ != null) {
                return this.minecraftVersionBuilder_.getMessageOrBuilder();
            }
            return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
        }

        private SingleFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> getMinecraftVersionFieldBuilder() {
            if (this.minecraftVersionBuilder_ == null) {
                this.minecraftVersionBuilder_ = new SingleFieldBuilderV3(this.getMinecraftVersion(), this.getParentForChildren(), this.isClean());
                this.minecraftVersion_ = null;
            }
            return this.minecraftVersionBuilder_;
        }

        @Override
        public boolean hasLunarClientVersion() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public LunarClientVersion getLunarClientVersion() {
            if (this.lunarClientVersionBuilder_ == null) {
                return this.lunarClientVersion_ == null ? LunarClientVersion.getDefaultInstance() : this.lunarClientVersion_;
            }
            return this.lunarClientVersionBuilder_.getMessage();
        }

        public Builder setLunarClientVersion(LunarClientVersion lunarClientVersion) {
            if (this.lunarClientVersionBuilder_ == null) {
                if (lunarClientVersion == null) {
                    throw new NullPointerException();
                }
                this.lunarClientVersion_ = lunarClientVersion;
            } else {
                this.lunarClientVersionBuilder_.setMessage(lunarClientVersion);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setLunarClientVersion(LunarClientVersion.Builder builder) {
            if (this.lunarClientVersionBuilder_ == null) {
                this.lunarClientVersion_ = builder.com_lunarclient_apollo_common_v1_LunarClientVersion_build();
            } else {
                this.lunarClientVersionBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_LunarClientVersion_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeLunarClientVersion(LunarClientVersion lunarClientVersion) {
            if (this.lunarClientVersionBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.lunarClientVersion_ != null && this.lunarClientVersion_ != LunarClientVersion.getDefaultInstance()) {
                    this.getLunarClientVersionBuilder().mergeFrom(lunarClientVersion);
                } else {
                    this.lunarClientVersion_ = lunarClientVersion;
                }
            } else {
                this.lunarClientVersionBuilder_.mergeFrom(lunarClientVersion);
            }
            if (this.lunarClientVersion_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLunarClientVersion() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.lunarClientVersion_ = null;
            if (this.lunarClientVersionBuilder_ != null) {
                this.lunarClientVersionBuilder_.dispose();
                this.lunarClientVersionBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public LunarClientVersion.Builder getLunarClientVersionBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getLunarClientVersionFieldBuilder().getBuilder();
        }

        @Override
        public LunarClientVersionOrBuilder getLunarClientVersionOrBuilder() {
            if (this.lunarClientVersionBuilder_ != null) {
                return this.lunarClientVersionBuilder_.getMessageOrBuilder();
            }
            return this.lunarClientVersion_ == null ? LunarClientVersion.getDefaultInstance() : this.lunarClientVersion_;
        }

        private SingleFieldBuilderV3<LunarClientVersion, LunarClientVersion.Builder, LunarClientVersionOrBuilder> getLunarClientVersionFieldBuilder() {
            if (this.lunarClientVersionBuilder_ == null) {
                this.lunarClientVersionBuilder_ = new SingleFieldBuilderV3(this.getLunarClientVersion(), this.getParentForChildren(), this.isClean());
                this.lunarClientVersion_ = null;
            }
            return this.lunarClientVersionBuilder_;
        }

        private void ensureInstalledModsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.installedMods_ = new ArrayList<ModMessage>(this.installedMods_);
                this.bitField0_ |= 4;
            }
        }

        @Override
        @Deprecated
        public List<ModMessage> getInstalledModsList() {
            if (this.installedModsBuilder_ == null) {
                return Collections.unmodifiableList(this.installedMods_);
            }
            return this.installedModsBuilder_.getMessageList();
        }

        @Override
        @Deprecated
        public int getInstalledModsCount() {
            if (this.installedModsBuilder_ == null) {
                return this.installedMods_.size();
            }
            return this.installedModsBuilder_.getCount();
        }

        @Override
        @Deprecated
        public ModMessage getInstalledMods(int n) {
            if (this.installedModsBuilder_ == null) {
                return this.installedMods_.get(n);
            }
            return this.installedModsBuilder_.getMessage(n);
        }

        @Deprecated
        public Builder setInstalledMods(int n, ModMessage modMessage) {
            if (this.installedModsBuilder_ == null) {
                if (modMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureInstalledModsIsMutable();
                this.installedMods_.set(n, modMessage);
                this.onChanged();
            } else {
                this.installedModsBuilder_.setMessage(n, modMessage);
            }
            return this;
        }

        @Deprecated
        public Builder setInstalledMods(int n, ModMessage.Builder builder) {
            if (this.installedModsBuilder_ == null) {
                this.ensureInstalledModsIsMutable();
                this.installedMods_.set(n, builder.com_lunarclient_apollo_player_v1_ModMessage_build());
                this.onChanged();
            } else {
                this.installedModsBuilder_.setMessage(n, builder.com_lunarclient_apollo_player_v1_ModMessage_build());
            }
            return this;
        }

        @Deprecated
        public Builder addInstalledMods(ModMessage modMessage) {
            if (this.installedModsBuilder_ == null) {
                if (modMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureInstalledModsIsMutable();
                this.installedMods_.add(modMessage);
                this.onChanged();
            } else {
                this.installedModsBuilder_.addMessage(modMessage);
            }
            return this;
        }

        @Deprecated
        public Builder addInstalledMods(int n, ModMessage modMessage) {
            if (this.installedModsBuilder_ == null) {
                if (modMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureInstalledModsIsMutable();
                this.installedMods_.add(n, modMessage);
                this.onChanged();
            } else {
                this.installedModsBuilder_.addMessage(n, modMessage);
            }
            return this;
        }

        @Deprecated
        public Builder addInstalledMods(ModMessage.Builder builder) {
            if (this.installedModsBuilder_ == null) {
                this.ensureInstalledModsIsMutable();
                this.installedMods_.add(builder.com_lunarclient_apollo_player_v1_ModMessage_build());
                this.onChanged();
            } else {
                this.installedModsBuilder_.addMessage(builder.com_lunarclient_apollo_player_v1_ModMessage_build());
            }
            return this;
        }

        @Deprecated
        public Builder addInstalledMods(int n, ModMessage.Builder builder) {
            if (this.installedModsBuilder_ == null) {
                this.ensureInstalledModsIsMutable();
                this.installedMods_.add(n, builder.com_lunarclient_apollo_player_v1_ModMessage_build());
                this.onChanged();
            } else {
                this.installedModsBuilder_.addMessage(n, builder.com_lunarclient_apollo_player_v1_ModMessage_build());
            }
            return this;
        }

        @Deprecated
        public Builder addAllInstalledMods(Iterable<? extends ModMessage> iterable) {
            if (this.installedModsBuilder_ == null) {
                this.ensureInstalledModsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.installedMods_);
                this.onChanged();
            } else {
                this.installedModsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        @Deprecated
        public Builder clearInstalledMods() {
            if (this.installedModsBuilder_ == null) {
                this.installedMods_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFB;
                this.onChanged();
            } else {
                this.installedModsBuilder_.clear();
            }
            return this;
        }

        @Deprecated
        public Builder removeInstalledMods(int n) {
            if (this.installedModsBuilder_ == null) {
                this.ensureInstalledModsIsMutable();
                this.installedMods_.remove(n);
                this.onChanged();
            } else {
                this.installedModsBuilder_.remove(n);
            }
            return this;
        }

        @Deprecated
        public ModMessage.Builder getInstalledModsBuilder(int n) {
            return this.getInstalledModsFieldBuilder().getBuilder(n);
        }

        @Override
        @Deprecated
        public ModMessageOrBuilder getInstalledModsOrBuilder(int n) {
            if (this.installedModsBuilder_ == null) {
                return this.installedMods_.get(n);
            }
            return this.installedModsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        @Deprecated
        public List<? extends ModMessageOrBuilder> getInstalledModsOrBuilderList() {
            if (this.installedModsBuilder_ != null) {
                return this.installedModsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.installedMods_);
        }

        @Deprecated
        public ModMessage.Builder addInstalledModsBuilder() {
            return this.getInstalledModsFieldBuilder().addBuilder(ModMessage.getDefaultInstance());
        }

        @Deprecated
        public ModMessage.Builder addInstalledModsBuilder(int n) {
            return this.getInstalledModsFieldBuilder().addBuilder(n, ModMessage.getDefaultInstance());
        }

        @Deprecated
        public List<ModMessage.Builder> getInstalledModsBuilderList() {
            return this.getInstalledModsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<ModMessage, ModMessage.Builder, ModMessageOrBuilder> getInstalledModsFieldBuilder() {
            if (this.installedModsBuilder_ == null) {
                this.installedModsBuilder_ = new RepeatedFieldBuilderV3(this.installedMods_, (this.bitField0_ & 4) != 0, this.getParentForChildren(), this.isClean());
                this.installedMods_ = null;
            }
            return this.installedModsBuilder_;
        }

        @Override
        public int getEmbeddedCheckoutSupportValue() {
            return this.embeddedCheckoutSupport_;
        }

        public Builder setEmbeddedCheckoutSupportValue(int n) {
            this.embeddedCheckoutSupport_ = n;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        @Override
        public EmbeddedCheckoutSupport getEmbeddedCheckoutSupport() {
            EmbeddedCheckoutSupport embeddedCheckoutSupport = EmbeddedCheckoutSupport.forNumber(this.embeddedCheckoutSupport_);
            return embeddedCheckoutSupport == null ? EmbeddedCheckoutSupport.UNRECOGNIZED : embeddedCheckoutSupport;
        }

        public Builder setEmbeddedCheckoutSupport(EmbeddedCheckoutSupport embeddedCheckoutSupport) {
            if (embeddedCheckoutSupport == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 8;
            this.embeddedCheckoutSupport_ = embeddedCheckoutSupport.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearEmbeddedCheckoutSupport() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.embeddedCheckoutSupport_ = 0;
            this.onChanged();
            return this;
        }

        private MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder> internalGetModStatus() {
            if (this.modStatus_ == null) {
                return new MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder>(modStatusConverter);
            }
            return this.modStatus_;
        }

        private MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder> internalGetMutableModStatus() {
            if (this.modStatus_ == null) {
                this.modStatus_ = new MapFieldBuilder(modStatusConverter);
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this.modStatus_;
        }

        @Override
        public int getModStatusCount() {
            return this.internalGetModStatus().ensureBuilderMap().size();
        }

        @Override
        public boolean containsModStatus(String string) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            return this.internalGetModStatus().ensureBuilderMap().containsKey(string);
        }

        @Override
        @Deprecated
        public Map<String, Value> getModStatus() {
            return this.getModStatusMap();
        }

        @Override
        public Map<String, Value> getModStatusMap() {
            return this.internalGetModStatus().getImmutableMap();
        }

        @Override
        public Value getModStatusOrDefault(String string, Value value) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            Map<String, ValueOrBuilder> map = this.internalGetMutableModStatus().ensureBuilderMap();
            return map.containsKey(string) ? modStatusConverter.build(map.get(string)) : value;
        }

        @Override
        public Value getModStatusOrThrow(String string) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            Map<String, ValueOrBuilder> map = this.internalGetMutableModStatus().ensureBuilderMap();
            if (!map.containsKey(string)) {
                throw new IllegalArgumentException();
            }
            return modStatusConverter.build(map.get(string));
        }

        public Builder clearModStatus() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.internalGetMutableModStatus().clear();
            return this;
        }

        public Builder removeModStatus(String string) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            this.internalGetMutableModStatus().ensureBuilderMap().remove(string);
            return this;
        }

        @Deprecated
        public Map<String, Value> getMutableModStatus() {
            this.bitField0_ |= 0x10;
            return this.internalGetMutableModStatus().ensureMessageMap();
        }

        public Builder putModStatus(String string, Value value) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            if (value == null) {
                throw new NullPointerException("map value");
            }
            this.internalGetMutableModStatus().ensureBuilderMap().put(string, value);
            this.bitField0_ |= 0x10;
            return this;
        }

        public Builder putAllModStatus(Map<String, Value> map) {
            for (Map.Entry<String, Value> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) continue;
                throw new NullPointerException();
            }
            this.internalGetMutableModStatus().ensureBuilderMap().putAll(map);
            this.bitField0_ |= 0x10;
            return this;
        }

        public Value.Builder putModStatusBuilderIfAbsent(String string) {
            Map<String, ValueOrBuilder> map = this.internalGetMutableModStatus().ensureBuilderMap();
            ValueOrBuilder valueOrBuilder = map.get(string);
            if (valueOrBuilder == null) {
                valueOrBuilder = Value.newBuilder();
                map.put(string, valueOrBuilder);
            }
            if (valueOrBuilder instanceof Value) {
                valueOrBuilder = ((Value)valueOrBuilder).toBuilder();
                map.put(string, valueOrBuilder);
            }
            return (Value.Builder)valueOrBuilder;
        }

        @Override
        public final Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_player_v1_PlayerHandshakeMessage$Builder_clone();
        }

        static {
        }

        private static final class ModStatusConverter
        implements MapFieldBuilder.Converter<String, ValueOrBuilder, Value> {
            private ModStatusConverter() {
                super();
            }

            @Override
            public Value build(ValueOrBuilder valueOrBuilder) {
                if (valueOrBuilder instanceof Value) {
                    return (Value)valueOrBuilder;
                }
                return ((Value.Builder)valueOrBuilder).build();
            }

            @Override
            public MapEntry<String, Value> defaultEntry() {
                return ModStatusDefaultEntryHolder.defaultEntry;
            }

            @Override
            public MessageOrBuilder build(MessageOrBuilder messageOrBuilder) {
                return this.build((ValueOrBuilder)messageOrBuilder);
            }
        }
    }

    private static final class ModStatusDefaultEntryHolder {
        static final MapEntry<String, Value> defaultEntry = MapEntry.newDefaultInstance(HandshakeProto.internal_static_lunarclient_apollo_player_v1_PlayerHandshakeMessage_ModStatusEntry_descriptor, WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.getDefaultInstance());

        private ModStatusDefaultEntryHolder() {
            super();
        }

        static {
        }
    }
}

