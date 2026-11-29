/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.ModpackProto;
import com.lunarclient.common.v1.PlayerModpackOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PlayerModpack
extends GeneratedMessageV3
implements PlayerModpackOrBuilder {
    final static private long serialVersionUID = 0L;
    public final static int MODRINTH_ID_FIELD_NUMBER = 1;
    private volatile Object modrinthId_ = "";
    public final static int NAME_FIELD_NUMBER = 2;
    private volatile Object name_ = "";
    public final static int ICON_URL_FIELD_NUMBER = 3;
    private volatile Object iconUrl_ = "";
    public final static int MODRINTH_VERSION_ID_FIELD_NUMBER = 4;
    private volatile Object modrinthVersionId_ = "";
    public final static int CURSEFORGE_ID_FIELD_NUMBER = 5;
    private volatile Object curseforgeId_ = "";
    public final static int CURSEFORGE_FILE_ID_FIELD_NUMBER = 6;
    private volatile Object curseforgeFileId_ = "";
    private byte memoizedIsInitialized = -1;
    final static private PlayerModpack DEFAULT_INSTANCE = new PlayerModpack();
    final static private Parser<PlayerModpack> PARSER = new AbstractParser<PlayerModpack>(){

        @Override
        public PlayerModpack com_lunarclient_common_v1_PlayerModpack_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerModpack.newBuilder();
            try {
                builder.com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_PlayerModpack_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_PlayerModpack_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_PlayerModpack_buildPartial());
            }
            return builder.com_lunarclient_common_v1_PlayerModpack_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PlayerModpack_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerModpack(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerModpack() {
        super();
        this.modrinthId_ = "";
        this.name_ = "";
        this.iconUrl_ = "";
        this.modrinthVersionId_ = "";
        this.curseforgeId_ = "";
        this.curseforgeFileId_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerModpack();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ModpackProto.internal_static_lunarclient_common_v1_PlayerModpack_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ModpackProto.internal_static_lunarclient_common_v1_PlayerModpack_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerModpack.class, Builder.class);
    }

    @Override
    public String getModrinthId() {
        Object object = this.modrinthId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.modrinthId_ = string;
        return string;
    }

    @Override
    public ByteString getModrinthIdBytes() {
        Object object = this.modrinthId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.modrinthId_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getName() {
        Object object = this.name_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.name_ = string;
        return string;
    }

    @Override
    public ByteString getNameBytes() {
        Object object = this.name_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.name_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getIconUrl() {
        Object object = this.iconUrl_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.iconUrl_ = string;
        return string;
    }

    @Override
    public ByteString getIconUrlBytes() {
        Object object = this.iconUrl_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.iconUrl_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getModrinthVersionId() {
        Object object = this.modrinthVersionId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.modrinthVersionId_ = string;
        return string;
    }

    @Override
    public ByteString getModrinthVersionIdBytes() {
        Object object = this.modrinthVersionId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.modrinthVersionId_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getCurseforgeId() {
        Object object = this.curseforgeId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.curseforgeId_ = string;
        return string;
    }

    @Override
    public ByteString getCurseforgeIdBytes() {
        Object object = this.curseforgeId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.curseforgeId_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getCurseforgeFileId() {
        Object object = this.curseforgeFileId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.curseforgeFileId_ = string;
        return string;
    }

    @Override
    public ByteString getCurseforgeFileIdBytes() {
        Object object = this.curseforgeFileId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.curseforgeFileId_ = byteString;
            return byteString;
        }
        return (ByteString)object;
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
        if (!GeneratedMessageV3.isStringEmpty(this.modrinthId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.modrinthId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.iconUrl_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.iconUrl_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modrinthVersionId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.modrinthVersionId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.curseforgeId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.curseforgeId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.curseforgeFileId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 6, this.curseforgeFileId_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.modrinthId_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.modrinthId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.name_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.iconUrl_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.iconUrl_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modrinthVersionId_)) {
            n += GeneratedMessageV3.computeStringSize(4, this.modrinthVersionId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.curseforgeId_)) {
            n += GeneratedMessageV3.computeStringSize(5, this.curseforgeId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.curseforgeFileId_)) {
            n += GeneratedMessageV3.computeStringSize(6, this.curseforgeFileId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerModpack)) {
            return super.equals(object);
        }
        PlayerModpack playerModpack = (PlayerModpack)object;
        if (!this.getModrinthId().equals(playerModpack.getModrinthId())) {
            return false;
        }
        if (!this.getName().equals(playerModpack.getName())) {
            return false;
        }
        if (!this.getIconUrl().equals(playerModpack.getIconUrl())) {
            return false;
        }
        if (!this.getModrinthVersionId().equals(playerModpack.getModrinthVersionId())) {
            return false;
        }
        if (!this.getCurseforgeId().equals(playerModpack.getCurseforgeId())) {
            return false;
        }
        if (!this.getCurseforgeFileId().equals(playerModpack.getCurseforgeFileId())) {
            return false;
        }
        return this.getUnknownFields().equals(playerModpack.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerModpack.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getModrinthId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getName().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getIconUrl().hashCode();
        n = 37 * n + 4;
        n = 53 * n + this.getModrinthVersionId().hashCode();
        n = 37 * n + 5;
        n = 53 * n + this.getCurseforgeId().hashCode();
        n = 37 * n + 6;
        n = 53 * n + this.getCurseforgeFileId().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerModpack parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerModpack parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerModpack parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerModpack parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerModpack parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerModpack parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerModpack parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerModpack parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerModpack parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerModpack parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerModpack parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerModpack parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_PlayerModpack$Builder_newBuilderForType() {
        return PlayerModpack.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_PlayerModpack$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerModpack playerModpack) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_PlayerModpack$Builder_toBuilder().mergeFrom(playerModpack);
    }

    @Override
    public Builder com_lunarclient_common_v1_PlayerModpack$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_PlayerModpack$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerModpack getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerModpack> parser() {
        return PARSER;
    }

    public Parser<PlayerModpack> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerModpack com_lunarclient_common_v1_PlayerModpack_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_PlayerModpack$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_PlayerModpack$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_PlayerModpack$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_PlayerModpack$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_PlayerModpack$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_PlayerModpack_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_PlayerModpack_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerModpackOrBuilder {
        private int bitField0_;
        private Object modrinthId_ = "";
        private Object name_ = "";
        private Object iconUrl_ = "";
        private Object modrinthVersionId_ = "";
        private Object curseforgeId_ = "";
        private Object curseforgeFileId_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return ModpackProto.internal_static_lunarclient_common_v1_PlayerModpack_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ModpackProto.internal_static_lunarclient_common_v1_PlayerModpack_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerModpack.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.modrinthId_ = "";
            this.name_ = "";
            this.iconUrl_ = "";
            this.modrinthVersionId_ = "";
            this.curseforgeId_ = "";
            this.curseforgeFileId_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ModpackProto.internal_static_lunarclient_common_v1_PlayerModpack_descriptor;
        }

        @Override
        public PlayerModpack com_lunarclient_common_v1_PlayerModpack_getDefaultInstanceForType() {
            return PlayerModpack.getDefaultInstance();
        }

        @Override
        public PlayerModpack com_lunarclient_common_v1_PlayerModpack_build() {
            PlayerModpack playerModpack = this.com_lunarclient_common_v1_PlayerModpack_buildPartial();
            if (!playerModpack.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerModpack);
            }
            return playerModpack;
        }

        @Override
        public PlayerModpack com_lunarclient_common_v1_PlayerModpack_buildPartial() {
            PlayerModpack playerModpack = new PlayerModpack(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerModpack);
            }
            this.onBuilt();
            return playerModpack;
        }

        private void buildPartial0(PlayerModpack playerModpack) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                playerModpack.modrinthId_ = this.modrinthId_;
            }
            if ((n & 2) != 0) {
                playerModpack.name_ = this.name_;
            }
            if ((n & 4) != 0) {
                playerModpack.iconUrl_ = this.iconUrl_;
            }
            if ((n & 8) != 0) {
                playerModpack.modrinthVersionId_ = this.modrinthVersionId_;
            }
            if ((n & 0x10) != 0) {
                playerModpack.curseforgeId_ = this.curseforgeId_;
            }
            if ((n & 0x20) != 0) {
                playerModpack.curseforgeFileId_ = this.curseforgeFileId_;
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerModpack) {
                return this.mergeFrom((PlayerModpack)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerModpack playerModpack) {
            if (playerModpack == PlayerModpack.getDefaultInstance()) {
                return this;
            }
            if (!playerModpack.getModrinthId().isEmpty()) {
                this.modrinthId_ = playerModpack.modrinthId_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!playerModpack.getName().isEmpty()) {
                this.name_ = playerModpack.name_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!playerModpack.getIconUrl().isEmpty()) {
                this.iconUrl_ = playerModpack.iconUrl_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            if (!playerModpack.getModrinthVersionId().isEmpty()) {
                this.modrinthVersionId_ = playerModpack.modrinthVersionId_;
                this.bitField0_ |= 8;
                this.onChanged();
            }
            if (!playerModpack.getCurseforgeId().isEmpty()) {
                this.curseforgeId_ = playerModpack.curseforgeId_;
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            if (!playerModpack.getCurseforgeFileId().isEmpty()) {
                this.curseforgeFileId_ = playerModpack.curseforgeFileId_;
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeUnknownFields(playerModpack.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block14: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block14;
                        }
                        case 10: {
                            this.modrinthId_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block14;
                        }
                        case 18: {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block14;
                        }
                        case 26: {
                            this.iconUrl_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
                            continue block14;
                        }
                        case 34: {
                            this.modrinthVersionId_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 8;
                            continue block14;
                        }
                        case 42: {
                            this.curseforgeId_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x10;
                            continue block14;
                        }
                        case 50: {
                            this.curseforgeFileId_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x20;
                            continue block14;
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
        public String getModrinthId() {
            Object object = this.modrinthId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.modrinthId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getModrinthIdBytes() {
            Object object = this.modrinthId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.modrinthId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setModrinthId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.modrinthId_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearModrinthId() {
            this.modrinthId_ = PlayerModpack.getDefaultInstance().getModrinthId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setModrinthIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PlayerModpack.checkByteStringIsUtf8(byteString);
            this.modrinthId_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public String getName() {
            Object object = this.name_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.name_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getNameBytes() {
            Object object = this.name_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.name_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.name_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearName() {
            this.name_ = PlayerModpack.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PlayerModpack.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public String getIconUrl() {
            Object object = this.iconUrl_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.iconUrl_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getIconUrlBytes() {
            Object object = this.iconUrl_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.iconUrl_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setIconUrl(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.iconUrl_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearIconUrl() {
            this.iconUrl_ = PlayerModpack.getDefaultInstance().getIconUrl();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setIconUrlBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PlayerModpack.checkByteStringIsUtf8(byteString);
            this.iconUrl_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public String getModrinthVersionId() {
            Object object = this.modrinthVersionId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.modrinthVersionId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getModrinthVersionIdBytes() {
            Object object = this.modrinthVersionId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.modrinthVersionId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setModrinthVersionId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.modrinthVersionId_ = string;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearModrinthVersionId() {
            this.modrinthVersionId_ = PlayerModpack.getDefaultInstance().getModrinthVersionId();
            this.bitField0_ &= 0xFFFFFFF7;
            this.onChanged();
            return this;
        }

        public Builder setModrinthVersionIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PlayerModpack.checkByteStringIsUtf8(byteString);
            this.modrinthVersionId_ = byteString;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        @Override
        public String getCurseforgeId() {
            Object object = this.curseforgeId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.curseforgeId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getCurseforgeIdBytes() {
            Object object = this.curseforgeId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.curseforgeId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setCurseforgeId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.curseforgeId_ = string;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearCurseforgeId() {
            this.curseforgeId_ = PlayerModpack.getDefaultInstance().getCurseforgeId();
            this.bitField0_ &= 0xFFFFFFEF;
            this.onChanged();
            return this;
        }

        public Builder setCurseforgeIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PlayerModpack.checkByteStringIsUtf8(byteString);
            this.curseforgeId_ = byteString;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        @Override
        public String getCurseforgeFileId() {
            Object object = this.curseforgeFileId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.curseforgeFileId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getCurseforgeFileIdBytes() {
            Object object = this.curseforgeFileId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.curseforgeFileId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setCurseforgeFileId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.curseforgeFileId_ = string;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearCurseforgeFileId() {
            this.curseforgeFileId_ = PlayerModpack.getDefaultInstance().getCurseforgeFileId();
            this.bitField0_ &= 0xFFFFFFDF;
            this.onChanged();
            return this;
        }

        public Builder setCurseforgeFileIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PlayerModpack.checkByteStringIsUtf8(byteString);
            this.curseforgeFileId_ = byteString;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_PlayerModpack$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_PlayerModpack$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_PlayerModpack_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_PlayerModpack_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_PlayerModpack_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_PlayerModpack_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_PlayerModpack_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_PlayerModpack_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_PlayerModpack$Builder_clone();
        }
    }
}

