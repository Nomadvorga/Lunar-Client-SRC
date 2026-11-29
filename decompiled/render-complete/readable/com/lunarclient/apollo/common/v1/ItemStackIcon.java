/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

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
import com.lunarclient.apollo.common.v1.IconProto;
import com.lunarclient.apollo.common.v1.ItemStackIconOrBuilder;
import com.lunarclient.apollo.common.v1.Profile;
import com.lunarclient.apollo.common.v1.ProfileOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ItemStackIcon
extends GeneratedMessageV3
implements ItemStackIconOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    private int itemCase_ = 0;
    private Object item_;
    public static final int ITEM_ID_FIELD_NUMBER = 1;
    public static final int ITEM_NAME_FIELD_NUMBER = 2;
    public static final int CUSTOM_MODEL_DATA_FIELD_NUMBER = 3;
    private int customModelData_ = 0;
    public static final int PROFILE_FIELD_NUMBER = 4;
    private Profile profile_;
    private byte memoizedIsInitialized = -1;
    private static final ItemStackIcon DEFAULT_INSTANCE = new ItemStackIcon();
    private static final Parser<ItemStackIcon> PARSER = new AbstractParser<ItemStackIcon>(){

        @Override
        public ItemStackIcon com_lunarclient_apollo_common_v1_ItemStackIcon_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ItemStackIcon.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private ItemStackIcon(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ItemStackIcon() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ItemStackIcon();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_ItemStackIcon_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_ItemStackIcon_fieldAccessorTable.ensureFieldAccessorsInitialized(ItemStackIcon.class, Builder.class);
    }

    @Override
    public ItemCase getItemCase() {
        return ItemCase.forNumber(this.itemCase_);
    }

    @Override
    public boolean hasItemId() {
        return this.itemCase_ == 1;
    }

    @Override
    public int getItemId() {
        if (this.itemCase_ == 1) {
            return (Integer)this.item_;
        }
        return 0;
    }

    @Override
    public boolean hasItemName() {
        return this.itemCase_ == 2;
    }

    @Override
    public String getItemName() {
        Object object = "";
        if (this.itemCase_ == 2) {
            object = this.item_;
        }
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        if (this.itemCase_ == 2) {
            this.item_ = string;
        }
        return string;
    }

    @Override
    public ByteString getItemNameBytes() {
        Object object = "";
        if (this.itemCase_ == 2) {
            object = this.item_;
        }
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            if (this.itemCase_ == 2) {
                this.item_ = byteString;
            }
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getCustomModelData() {
        return this.customModelData_;
    }

    @Override
    public boolean hasProfile() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Profile getProfile() {
        return this.profile_ == null ? Profile.getDefaultInstance() : this.profile_;
    }

    @Override
    public ProfileOrBuilder getProfileOrBuilder() {
        return this.profile_ == null ? Profile.getDefaultInstance() : this.profile_;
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
        if (this.itemCase_ == 1) {
            codedOutputStream.writeInt32(1, (Integer)this.item_);
        }
        if (this.itemCase_ == 2) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.item_);
        }
        if (this.customModelData_ != 0) {
            codedOutputStream.writeInt32(3, this.customModelData_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(4, this.getProfile());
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
        if (this.itemCase_ == 1) {
            n += CodedOutputStream.computeInt32Size(1, (Integer)this.item_);
        }
        if (this.itemCase_ == 2) {
            n += GeneratedMessageV3.computeStringSize(2, this.item_);
        }
        if (this.customModelData_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.customModelData_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getProfile());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ItemStackIcon)) {
            return super.equals(object);
        }
        ItemStackIcon itemStackIcon = (ItemStackIcon)object;
        if (this.getCustomModelData() != itemStackIcon.getCustomModelData()) {
            return false;
        }
        if (this.hasProfile() != itemStackIcon.hasProfile()) {
            return false;
        }
        if (this.hasProfile() && !this.getProfile().equals(itemStackIcon.getProfile())) {
            return false;
        }
        if (!this.getItemCase().equals(itemStackIcon.getItemCase())) {
            return false;
        }
        switch (this.itemCase_) {
            case 1: {
                if (this.getItemId() == itemStackIcon.getItemId()) break;
                return false;
            }
            case 2: {
                if (this.getItemName().equals(itemStackIcon.getItemName())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(itemStackIcon.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ItemStackIcon.getDescriptor().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getCustomModelData();
        if (this.hasProfile()) {
            n = 37 * n + 4;
            n = 53 * n + this.getProfile().hashCode();
        }
        switch (this.itemCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getItemId();
                break;
            }
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getItemName().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ItemStackIcon parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ItemStackIcon parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ItemStackIcon parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ItemStackIcon parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ItemStackIcon parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ItemStackIcon parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ItemStackIcon parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ItemStackIcon parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ItemStackIcon parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ItemStackIcon parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ItemStackIcon parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ItemStackIcon parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_newBuilderForType() {
        return ItemStackIcon.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_toBuilder();
    }

    public static Builder newBuilder(ItemStackIcon itemStackIcon) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_toBuilder().mergeFrom(itemStackIcon);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static ItemStackIcon getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ItemStackIcon> parser() {
        return PARSER;
    }

    public Parser<ItemStackIcon> getParserForType() {
        return PARSER;
    }

    @Override
    public ItemStackIcon com_lunarclient_apollo_common_v1_ItemStackIcon_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_ItemStackIcon_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_ItemStackIcon_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ItemStackIconOrBuilder {
        private int itemCase_ = 0;
        private Object item_;
        private int bitField0_;
        private int customModelData_;
        private Profile profile_;
        private SingleFieldBuilderV3<Profile, Profile.Builder, ProfileOrBuilder> profileBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_ItemStackIcon_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_ItemStackIcon_fieldAccessorTable.ensureFieldAccessorsInitialized(ItemStackIcon.class, Builder.class);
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
                this.getProfileFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.customModelData_ = 0;
            this.profile_ = null;
            if (this.profileBuilder_ != null) {
                this.profileBuilder_.dispose();
                this.profileBuilder_ = null;
            }
            this.itemCase_ = 0;
            this.item_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_ItemStackIcon_descriptor;
        }

        @Override
        public ItemStackIcon com_lunarclient_apollo_common_v1_ItemStackIcon_getDefaultInstanceForType() {
            return ItemStackIcon.getDefaultInstance();
        }

        @Override
        public ItemStackIcon com_lunarclient_apollo_common_v1_ItemStackIcon_build() {
            ItemStackIcon itemStackIcon = this.com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial();
            if (!itemStackIcon.isInitialized()) {
                throw Builder.newUninitializedMessageException(itemStackIcon);
            }
            return itemStackIcon;
        }

        @Override
        public ItemStackIcon com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial() {
            ItemStackIcon itemStackIcon = new ItemStackIcon(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(itemStackIcon);
            }
            this.buildPartialOneofs(itemStackIcon);
            this.onBuilt();
            return itemStackIcon;
        }

        private void buildPartial0(ItemStackIcon itemStackIcon) {
            int n = this.bitField0_;
            if ((n & 4) != 0) {
                itemStackIcon.customModelData_ = this.customModelData_;
            }
            int n2 = 0;
            if ((n & 8) != 0) {
                itemStackIcon.profile_ = this.profileBuilder_ == null ? this.profile_ : this.profileBuilder_.build();
                n2 |= 1;
            }
            ItemStackIcon itemStackIcon2 = itemStackIcon;
            itemStackIcon2.bitField0_ = itemStackIcon2.bitField0_ | n2;
        }

        private void buildPartialOneofs(ItemStackIcon itemStackIcon) {
            itemStackIcon.itemCase_ = this.itemCase_;
            itemStackIcon.item_ = this.item_;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(Message message) {
            if (message instanceof ItemStackIcon) {
                return this.mergeFrom((ItemStackIcon)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ItemStackIcon itemStackIcon) {
            if (itemStackIcon == ItemStackIcon.getDefaultInstance()) {
                return this;
            }
            if (itemStackIcon.getCustomModelData() != 0) {
                this.setCustomModelData(itemStackIcon.getCustomModelData());
            }
            if (itemStackIcon.hasProfile()) {
                this.mergeProfile(itemStackIcon.getProfile());
            }
            switch (itemStackIcon.getItemCase()) {
                case ITEM_ID: {
                    this.setItemId(itemStackIcon.getItemId());
                    break;
                }
                case ITEM_NAME: {
                    this.itemCase_ = 2;
                    this.item_ = itemStackIcon.item_;
                    this.onChanged();
                    break;
                }
            }
            this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeUnknownFields(itemStackIcon.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 8: {
                            this.item_ = codedInputStream.readInt32();
                            this.itemCase_ = 1;
                            continue block12;
                        }
                        case 18: {
                            String string = codedInputStream.readStringRequireUtf8();
                            this.itemCase_ = 2;
                            this.item_ = string;
                            continue block12;
                        }
                        case 24: {
                            this.customModelData_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getProfileFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block12;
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
        public ItemCase getItemCase() {
            return ItemCase.forNumber(this.itemCase_);
        }

        public Builder clearItem() {
            this.itemCase_ = 0;
            this.item_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasItemId() {
            return this.itemCase_ == 1;
        }

        @Override
        public int getItemId() {
            if (this.itemCase_ == 1) {
                return (Integer)this.item_;
            }
            return 0;
        }

        public Builder setItemId(int n) {
            this.itemCase_ = 1;
            this.item_ = n;
            this.onChanged();
            return this;
        }

        public Builder clearItemId() {
            if (this.itemCase_ == 1) {
                this.itemCase_ = 0;
                this.item_ = null;
                this.onChanged();
            }
            return this;
        }

        @Override
        public boolean hasItemName() {
            return this.itemCase_ == 2;
        }

        @Override
        public String getItemName() {
            Object object = "";
            if (this.itemCase_ == 2) {
                object = this.item_;
            }
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                if (this.itemCase_ == 2) {
                    this.item_ = string;
                }
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getItemNameBytes() {
            Object object = "";
            if (this.itemCase_ == 2) {
                object = this.item_;
            }
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                if (this.itemCase_ == 2) {
                    this.item_ = byteString;
                }
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setItemName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.itemCase_ = 2;
            this.item_ = string;
            this.onChanged();
            return this;
        }

        public Builder clearItemName() {
            if (this.itemCase_ == 2) {
                this.itemCase_ = 0;
                this.item_ = null;
                this.onChanged();
            }
            return this;
        }

        public Builder setItemNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ItemStackIcon.checkByteStringIsUtf8(byteString);
            this.itemCase_ = 2;
            this.item_ = byteString;
            this.onChanged();
            return this;
        }

        @Override
        public int getCustomModelData() {
            return this.customModelData_;
        }

        public Builder setCustomModelData(int n) {
            this.customModelData_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearCustomModelData() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.customModelData_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasProfile() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public Profile getProfile() {
            if (this.profileBuilder_ == null) {
                return this.profile_ == null ? Profile.getDefaultInstance() : this.profile_;
            }
            return this.profileBuilder_.getMessage();
        }

        public Builder setProfile(Profile profile) {
            if (this.profileBuilder_ == null) {
                if (profile == null) {
                    throw new NullPointerException();
                }
                this.profile_ = profile;
            } else {
                this.profileBuilder_.setMessage(profile);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setProfile(Profile.Builder builder) {
            if (this.profileBuilder_ == null) {
                this.profile_ = builder.com_lunarclient_apollo_common_v1_Profile_build();
            } else {
                this.profileBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Profile_build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeProfile(Profile profile) {
            if (this.profileBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.profile_ != null && this.profile_ != Profile.getDefaultInstance()) {
                    this.getProfileBuilder().mergeFrom(profile);
                } else {
                    this.profile_ = profile;
                }
            } else {
                this.profileBuilder_.mergeFrom(profile);
            }
            if (this.profile_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearProfile() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.profile_ = null;
            if (this.profileBuilder_ != null) {
                this.profileBuilder_.dispose();
                this.profileBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Profile.Builder getProfileBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getProfileFieldBuilder().getBuilder();
        }

        @Override
        public ProfileOrBuilder getProfileOrBuilder() {
            if (this.profileBuilder_ != null) {
                return this.profileBuilder_.getMessageOrBuilder();
            }
            return this.profile_ == null ? Profile.getDefaultInstance() : this.profile_;
        }

        private SingleFieldBuilderV3<Profile, Profile.Builder, ProfileOrBuilder> getProfileFieldBuilder() {
            if (this.profileBuilder_ == null) {
                this.profileBuilder_ = new SingleFieldBuilderV3(this.getProfile(), this.getParentForChildren(), this.isClean());
                this.profile_ = null;
            }
            return this.profileBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_ItemStackIcon$Builder_clone();
        }
    }

    public static enum ItemCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        ITEM_ID(1),
        ITEM_NAME(2),
        ITEM_NOT_SET(0);

        private final int value;

        private ItemCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static ItemCase valueOf(int n) {
            return ItemCase.forNumber(n);
        }

        public static ItemCase forNumber(int n) {
            switch (n) {
                case 1: {
                    return ITEM_ID;
                }
                case 2: {
                    return ITEM_NAME;
                }
                case 0: {
                    return ITEM_NOT_SET;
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

