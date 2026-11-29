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
import com.lunarclient.apollo.common.v1.AdvancedResourceLocationIcon;
import com.lunarclient.apollo.common.v1.AdvancedResourceLocationIconOrBuilder;
import com.lunarclient.apollo.common.v1.IconOrBuilder;
import com.lunarclient.apollo.common.v1.IconProto;
import com.lunarclient.apollo.common.v1.ItemStackIcon;
import com.lunarclient.apollo.common.v1.ItemStackIconOrBuilder;
import com.lunarclient.apollo.common.v1.ResourceLocationIcon;
import com.lunarclient.apollo.common.v1.ResourceLocationIconOrBuilder;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationIcon;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationIconOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Icon
extends GeneratedMessageV3
implements IconOrBuilder {
    private static final long serialVersionUID = 0L;
    private int contentsCase_ = 0;
    private Object contents_;
    public static final int ITEM_STACK_FIELD_NUMBER = 1;
    public static final int SIMPLE_RESOURCE_LOCATION_FIELD_NUMBER = 2;
    public static final int ADVANCED_RESOURCE_LOCATION_FIELD_NUMBER = 3;
    public static final int RESOURCE_LOCATION_FIELD_NUMBER = 4;
    private byte memoizedIsInitialized = -1;
    private static final Icon DEFAULT_INSTANCE = new Icon();
    private static final Parser<Icon> PARSER = new AbstractParser<Icon>(){

        @Override
        public Icon com_lunarclient_apollo_common_v1_Icon_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Icon.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Icon_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Icon_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Icon_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_Icon_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Icon_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private Icon(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Icon() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Icon();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_Icon_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_Icon_fieldAccessorTable.ensureFieldAccessorsInitialized(Icon.class, Builder.class);
    }

    @Override
    public ContentsCase getContentsCase() {
        return ContentsCase.forNumber(this.contentsCase_);
    }

    @Override
    public boolean hasItemStack() {
        return this.contentsCase_ == 1;
    }

    @Override
    public ItemStackIcon getItemStack() {
        if (this.contentsCase_ == 1) {
            return (ItemStackIcon)this.contents_;
        }
        return ItemStackIcon.getDefaultInstance();
    }

    @Override
    public ItemStackIconOrBuilder getItemStackOrBuilder() {
        if (this.contentsCase_ == 1) {
            return (ItemStackIcon)this.contents_;
        }
        return ItemStackIcon.getDefaultInstance();
    }

    @Override
    public boolean hasSimpleResourceLocation() {
        return this.contentsCase_ == 2;
    }

    @Override
    public SimpleResourceLocationIcon getSimpleResourceLocation() {
        if (this.contentsCase_ == 2) {
            return (SimpleResourceLocationIcon)this.contents_;
        }
        return SimpleResourceLocationIcon.getDefaultInstance();
    }

    @Override
    public SimpleResourceLocationIconOrBuilder getSimpleResourceLocationOrBuilder() {
        if (this.contentsCase_ == 2) {
            return (SimpleResourceLocationIcon)this.contents_;
        }
        return SimpleResourceLocationIcon.getDefaultInstance();
    }

    @Override
    public boolean hasAdvancedResourceLocation() {
        return this.contentsCase_ == 3;
    }

    @Override
    public AdvancedResourceLocationIcon getAdvancedResourceLocation() {
        if (this.contentsCase_ == 3) {
            return (AdvancedResourceLocationIcon)this.contents_;
        }
        return AdvancedResourceLocationIcon.getDefaultInstance();
    }

    @Override
    public AdvancedResourceLocationIconOrBuilder getAdvancedResourceLocationOrBuilder() {
        if (this.contentsCase_ == 3) {
            return (AdvancedResourceLocationIcon)this.contents_;
        }
        return AdvancedResourceLocationIcon.getDefaultInstance();
    }

    @Override
    public boolean hasResourceLocation() {
        return this.contentsCase_ == 4;
    }

    @Override
    public ResourceLocationIcon getResourceLocation() {
        if (this.contentsCase_ == 4) {
            return (ResourceLocationIcon)this.contents_;
        }
        return ResourceLocationIcon.getDefaultInstance();
    }

    @Override
    public ResourceLocationIconOrBuilder getResourceLocationOrBuilder() {
        if (this.contentsCase_ == 4) {
            return (ResourceLocationIcon)this.contents_;
        }
        return ResourceLocationIcon.getDefaultInstance();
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
        if (this.contentsCase_ == 1) {
            codedOutputStream.writeMessage(1, (ItemStackIcon)this.contents_);
        }
        if (this.contentsCase_ == 2) {
            codedOutputStream.writeMessage(2, (SimpleResourceLocationIcon)this.contents_);
        }
        if (this.contentsCase_ == 3) {
            codedOutputStream.writeMessage(3, (AdvancedResourceLocationIcon)this.contents_);
        }
        if (this.contentsCase_ == 4) {
            codedOutputStream.writeMessage(4, (ResourceLocationIcon)this.contents_);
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
        if (this.contentsCase_ == 1) {
            n += CodedOutputStream.computeMessageSize(1, (ItemStackIcon)this.contents_);
        }
        if (this.contentsCase_ == 2) {
            n += CodedOutputStream.computeMessageSize(2, (SimpleResourceLocationIcon)this.contents_);
        }
        if (this.contentsCase_ == 3) {
            n += CodedOutputStream.computeMessageSize(3, (AdvancedResourceLocationIcon)this.contents_);
        }
        if (this.contentsCase_ == 4) {
            n += CodedOutputStream.computeMessageSize(4, (ResourceLocationIcon)this.contents_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Icon)) {
            return super.equals(object);
        }
        Icon icon = (Icon)object;
        if (!this.getContentsCase().equals(icon.getContentsCase())) {
            return false;
        }
        switch (this.contentsCase_) {
            case 1: {
                if (this.getItemStack().equals(icon.getItemStack())) break;
                return false;
            }
            case 2: {
                if (this.getSimpleResourceLocation().equals(icon.getSimpleResourceLocation())) break;
                return false;
            }
            case 3: {
                if (this.getAdvancedResourceLocation().equals(icon.getAdvancedResourceLocation())) break;
                return false;
            }
            case 4: {
                if (this.getResourceLocation().equals(icon.getResourceLocation())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(icon.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Icon.getDescriptor().hashCode();
        switch (this.contentsCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getItemStack().hashCode();
                break;
            }
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getSimpleResourceLocation().hashCode();
                break;
            }
            case 3: {
                n = 37 * n + 3;
                n = 53 * n + this.getAdvancedResourceLocation().hashCode();
                break;
            }
            case 4: {
                n = 37 * n + 4;
                n = 53 * n + this.getResourceLocation().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Icon parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Icon parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Icon parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Icon parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Icon parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Icon parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Icon parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Icon parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Icon parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Icon parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Icon parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Icon parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Icon$Builder_newBuilderForType() {
        return Icon.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Icon$Builder_toBuilder();
    }

    public static Builder newBuilder(Icon icon) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Icon$Builder_toBuilder().mergeFrom(icon);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Icon$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_Icon$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static Icon getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Icon> parser() {
        return PARSER;
    }

    public Parser<Icon> getParserForType() {
        return PARSER;
    }

    @Override
    public Icon com_lunarclient_apollo_common_v1_Icon_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_Icon$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Icon$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Icon$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Icon$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Icon$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Icon_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Icon_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements IconOrBuilder {
        private int contentsCase_ = 0;
        private Object contents_;
        private int bitField0_;
        private SingleFieldBuilderV3<ItemStackIcon, ItemStackIcon.Builder, ItemStackIconOrBuilder> itemStackBuilder_;
        private SingleFieldBuilderV3<SimpleResourceLocationIcon, SimpleResourceLocationIcon.Builder, SimpleResourceLocationIconOrBuilder> simpleResourceLocationBuilder_;
        private SingleFieldBuilderV3<AdvancedResourceLocationIcon, AdvancedResourceLocationIcon.Builder, AdvancedResourceLocationIconOrBuilder> advancedResourceLocationBuilder_;
        private SingleFieldBuilderV3<ResourceLocationIcon, ResourceLocationIcon.Builder, ResourceLocationIconOrBuilder> resourceLocationBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_Icon_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_Icon_fieldAccessorTable.ensureFieldAccessorsInitialized(Icon.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.itemStackBuilder_ != null) {
                this.itemStackBuilder_.clear();
            }
            if (this.simpleResourceLocationBuilder_ != null) {
                this.simpleResourceLocationBuilder_.clear();
            }
            if (this.advancedResourceLocationBuilder_ != null) {
                this.advancedResourceLocationBuilder_.clear();
            }
            if (this.resourceLocationBuilder_ != null) {
                this.resourceLocationBuilder_.clear();
            }
            this.contentsCase_ = 0;
            this.contents_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_Icon_descriptor;
        }

        @Override
        public Icon com_lunarclient_apollo_common_v1_Icon_getDefaultInstanceForType() {
            return Icon.getDefaultInstance();
        }

        @Override
        public Icon com_lunarclient_apollo_common_v1_Icon_build() {
            Icon icon = this.com_lunarclient_apollo_common_v1_Icon_buildPartial();
            if (!icon.isInitialized()) {
                throw Builder.newUninitializedMessageException(icon);
            }
            return icon;
        }

        @Override
        public Icon com_lunarclient_apollo_common_v1_Icon_buildPartial() {
            Icon icon = new Icon(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(icon);
            }
            this.buildPartialOneofs(icon);
            this.onBuilt();
            return icon;
        }

        private void buildPartial0(Icon icon) {
            int n = this.bitField0_;
        }

        private void buildPartialOneofs(Icon icon) {
            icon.contentsCase_ = this.contentsCase_;
            icon.contents_ = this.contents_;
            if (this.contentsCase_ == 1 && this.itemStackBuilder_ != null) {
                icon.contents_ = this.itemStackBuilder_.build();
            }
            if (this.contentsCase_ == 2 && this.simpleResourceLocationBuilder_ != null) {
                icon.contents_ = this.simpleResourceLocationBuilder_.build();
            }
            if (this.contentsCase_ == 3 && this.advancedResourceLocationBuilder_ != null) {
                icon.contents_ = this.advancedResourceLocationBuilder_.build();
            }
            if (this.contentsCase_ == 4 && this.resourceLocationBuilder_ != null) {
                icon.contents_ = this.resourceLocationBuilder_.build();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(Message message) {
            if (message instanceof Icon) {
                return this.mergeFrom((Icon)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Icon icon) {
            if (icon == Icon.getDefaultInstance()) {
                return this;
            }
            switch (icon.getContentsCase()) {
                case ITEM_STACK: {
                    this.mergeItemStack(icon.getItemStack());
                    break;
                }
                case SIMPLE_RESOURCE_LOCATION: {
                    this.mergeSimpleResourceLocation(icon.getSimpleResourceLocation());
                    break;
                }
                case ADVANCED_RESOURCE_LOCATION: {
                    this.mergeAdvancedResourceLocation(icon.getAdvancedResourceLocation());
                    break;
                }
                case RESOURCE_LOCATION: {
                    this.mergeResourceLocation(icon.getResourceLocation());
                    break;
                }
            }
            this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeUnknownFields(icon.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 10: {
                            codedInputStream.readMessage(this.getItemStackFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.contentsCase_ = 1;
                            continue block12;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getSimpleResourceLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.contentsCase_ = 2;
                            continue block12;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getAdvancedResourceLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.contentsCase_ = 3;
                            continue block12;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getResourceLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.contentsCase_ = 4;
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
        public ContentsCase getContentsCase() {
            return ContentsCase.forNumber(this.contentsCase_);
        }

        public Builder clearContents() {
            this.contentsCase_ = 0;
            this.contents_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasItemStack() {
            return this.contentsCase_ == 1;
        }

        @Override
        public ItemStackIcon getItemStack() {
            if (this.itemStackBuilder_ == null) {
                if (this.contentsCase_ == 1) {
                    return (ItemStackIcon)this.contents_;
                }
                return ItemStackIcon.getDefaultInstance();
            }
            if (this.contentsCase_ == 1) {
                return this.itemStackBuilder_.getMessage();
            }
            return ItemStackIcon.getDefaultInstance();
        }

        public Builder setItemStack(ItemStackIcon itemStackIcon) {
            if (this.itemStackBuilder_ == null) {
                if (itemStackIcon == null) {
                    throw new NullPointerException();
                }
                this.contents_ = itemStackIcon;
                this.onChanged();
            } else {
                this.itemStackBuilder_.setMessage(itemStackIcon);
            }
            this.contentsCase_ = 1;
            return this;
        }

        public Builder setItemStack(ItemStackIcon.Builder builder) {
            if (this.itemStackBuilder_ == null) {
                this.contents_ = builder.com_lunarclient_apollo_common_v1_ItemStackIcon_build();
                this.onChanged();
            } else {
                this.itemStackBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_ItemStackIcon_build());
            }
            this.contentsCase_ = 1;
            return this;
        }

        public Builder mergeItemStack(ItemStackIcon itemStackIcon) {
            if (this.itemStackBuilder_ == null) {
                this.contents_ = this.contentsCase_ == 1 && this.contents_ != ItemStackIcon.getDefaultInstance() ? ItemStackIcon.newBuilder((ItemStackIcon)this.contents_).mergeFrom(itemStackIcon).com_lunarclient_apollo_common_v1_ItemStackIcon_buildPartial() : itemStackIcon;
                this.onChanged();
            } else if (this.contentsCase_ == 1) {
                this.itemStackBuilder_.mergeFrom(itemStackIcon);
            } else {
                this.itemStackBuilder_.setMessage(itemStackIcon);
            }
            this.contentsCase_ = 1;
            return this;
        }

        public Builder clearItemStack() {
            if (this.itemStackBuilder_ == null) {
                if (this.contentsCase_ == 1) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                    this.onChanged();
                }
            } else {
                if (this.contentsCase_ == 1) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                }
                this.itemStackBuilder_.clear();
            }
            return this;
        }

        public ItemStackIcon.Builder getItemStackBuilder() {
            return this.getItemStackFieldBuilder().getBuilder();
        }

        @Override
        public ItemStackIconOrBuilder getItemStackOrBuilder() {
            if (this.contentsCase_ == 1 && this.itemStackBuilder_ != null) {
                return this.itemStackBuilder_.getMessageOrBuilder();
            }
            if (this.contentsCase_ == 1) {
                return (ItemStackIcon)this.contents_;
            }
            return ItemStackIcon.getDefaultInstance();
        }

        private SingleFieldBuilderV3<ItemStackIcon, ItemStackIcon.Builder, ItemStackIconOrBuilder> getItemStackFieldBuilder() {
            if (this.itemStackBuilder_ == null) {
                if (this.contentsCase_ != 1) {
                    this.contents_ = ItemStackIcon.getDefaultInstance();
                }
                this.itemStackBuilder_ = new SingleFieldBuilderV3((ItemStackIcon)this.contents_, this.getParentForChildren(), this.isClean());
                this.contents_ = null;
            }
            this.contentsCase_ = 1;
            this.onChanged();
            return this.itemStackBuilder_;
        }

        @Override
        public boolean hasSimpleResourceLocation() {
            return this.contentsCase_ == 2;
        }

        @Override
        public SimpleResourceLocationIcon getSimpleResourceLocation() {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 2) {
                    return (SimpleResourceLocationIcon)this.contents_;
                }
                return SimpleResourceLocationIcon.getDefaultInstance();
            }
            if (this.contentsCase_ == 2) {
                return this.simpleResourceLocationBuilder_.getMessage();
            }
            return SimpleResourceLocationIcon.getDefaultInstance();
        }

        public Builder setSimpleResourceLocation(SimpleResourceLocationIcon simpleResourceLocationIcon) {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (simpleResourceLocationIcon == null) {
                    throw new NullPointerException();
                }
                this.contents_ = simpleResourceLocationIcon;
                this.onChanged();
            } else {
                this.simpleResourceLocationBuilder_.setMessage(simpleResourceLocationIcon);
            }
            this.contentsCase_ = 2;
            return this;
        }

        public Builder setSimpleResourceLocation(SimpleResourceLocationIcon.Builder builder) {
            if (this.simpleResourceLocationBuilder_ == null) {
                this.contents_ = builder.com_lunarclient_apollo_common_v1_SimpleResourceLocationIcon_build();
                this.onChanged();
            } else {
                this.simpleResourceLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_SimpleResourceLocationIcon_build());
            }
            this.contentsCase_ = 2;
            return this;
        }

        public Builder mergeSimpleResourceLocation(SimpleResourceLocationIcon simpleResourceLocationIcon) {
            if (this.simpleResourceLocationBuilder_ == null) {
                this.contents_ = this.contentsCase_ == 2 && this.contents_ != SimpleResourceLocationIcon.getDefaultInstance() ? SimpleResourceLocationIcon.newBuilder((SimpleResourceLocationIcon)this.contents_).mergeFrom(simpleResourceLocationIcon).com_lunarclient_apollo_common_v1_SimpleResourceLocationIcon_buildPartial() : simpleResourceLocationIcon;
                this.onChanged();
            } else if (this.contentsCase_ == 2) {
                this.simpleResourceLocationBuilder_.mergeFrom(simpleResourceLocationIcon);
            } else {
                this.simpleResourceLocationBuilder_.setMessage(simpleResourceLocationIcon);
            }
            this.contentsCase_ = 2;
            return this;
        }

        public Builder clearSimpleResourceLocation() {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 2) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                    this.onChanged();
                }
            } else {
                if (this.contentsCase_ == 2) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                }
                this.simpleResourceLocationBuilder_.clear();
            }
            return this;
        }

        public SimpleResourceLocationIcon.Builder getSimpleResourceLocationBuilder() {
            return this.getSimpleResourceLocationFieldBuilder().getBuilder();
        }

        @Override
        public SimpleResourceLocationIconOrBuilder getSimpleResourceLocationOrBuilder() {
            if (this.contentsCase_ == 2 && this.simpleResourceLocationBuilder_ != null) {
                return this.simpleResourceLocationBuilder_.getMessageOrBuilder();
            }
            if (this.contentsCase_ == 2) {
                return (SimpleResourceLocationIcon)this.contents_;
            }
            return SimpleResourceLocationIcon.getDefaultInstance();
        }

        private SingleFieldBuilderV3<SimpleResourceLocationIcon, SimpleResourceLocationIcon.Builder, SimpleResourceLocationIconOrBuilder> getSimpleResourceLocationFieldBuilder() {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (this.contentsCase_ != 2) {
                    this.contents_ = SimpleResourceLocationIcon.getDefaultInstance();
                }
                this.simpleResourceLocationBuilder_ = new SingleFieldBuilderV3((SimpleResourceLocationIcon)this.contents_, this.getParentForChildren(), this.isClean());
                this.contents_ = null;
            }
            this.contentsCase_ = 2;
            this.onChanged();
            return this.simpleResourceLocationBuilder_;
        }

        @Override
        public boolean hasAdvancedResourceLocation() {
            return this.contentsCase_ == 3;
        }

        @Override
        public AdvancedResourceLocationIcon getAdvancedResourceLocation() {
            if (this.advancedResourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 3) {
                    return (AdvancedResourceLocationIcon)this.contents_;
                }
                return AdvancedResourceLocationIcon.getDefaultInstance();
            }
            if (this.contentsCase_ == 3) {
                return this.advancedResourceLocationBuilder_.getMessage();
            }
            return AdvancedResourceLocationIcon.getDefaultInstance();
        }

        public Builder setAdvancedResourceLocation(AdvancedResourceLocationIcon advancedResourceLocationIcon) {
            if (this.advancedResourceLocationBuilder_ == null) {
                if (advancedResourceLocationIcon == null) {
                    throw new NullPointerException();
                }
                this.contents_ = advancedResourceLocationIcon;
                this.onChanged();
            } else {
                this.advancedResourceLocationBuilder_.setMessage(advancedResourceLocationIcon);
            }
            this.contentsCase_ = 3;
            return this;
        }

        public Builder setAdvancedResourceLocation(AdvancedResourceLocationIcon.Builder builder) {
            if (this.advancedResourceLocationBuilder_ == null) {
                this.contents_ = builder.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_build();
                this.onChanged();
            } else {
                this.advancedResourceLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_build());
            }
            this.contentsCase_ = 3;
            return this;
        }

        public Builder mergeAdvancedResourceLocation(AdvancedResourceLocationIcon advancedResourceLocationIcon) {
            if (this.advancedResourceLocationBuilder_ == null) {
                this.contents_ = this.contentsCase_ == 3 && this.contents_ != AdvancedResourceLocationIcon.getDefaultInstance() ? AdvancedResourceLocationIcon.newBuilder((AdvancedResourceLocationIcon)this.contents_).mergeFrom(advancedResourceLocationIcon).com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial() : advancedResourceLocationIcon;
                this.onChanged();
            } else if (this.contentsCase_ == 3) {
                this.advancedResourceLocationBuilder_.mergeFrom(advancedResourceLocationIcon);
            } else {
                this.advancedResourceLocationBuilder_.setMessage(advancedResourceLocationIcon);
            }
            this.contentsCase_ = 3;
            return this;
        }

        public Builder clearAdvancedResourceLocation() {
            if (this.advancedResourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 3) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                    this.onChanged();
                }
            } else {
                if (this.contentsCase_ == 3) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                }
                this.advancedResourceLocationBuilder_.clear();
            }
            return this;
        }

        public AdvancedResourceLocationIcon.Builder getAdvancedResourceLocationBuilder() {
            return this.getAdvancedResourceLocationFieldBuilder().getBuilder();
        }

        @Override
        public AdvancedResourceLocationIconOrBuilder getAdvancedResourceLocationOrBuilder() {
            if (this.contentsCase_ == 3 && this.advancedResourceLocationBuilder_ != null) {
                return this.advancedResourceLocationBuilder_.getMessageOrBuilder();
            }
            if (this.contentsCase_ == 3) {
                return (AdvancedResourceLocationIcon)this.contents_;
            }
            return AdvancedResourceLocationIcon.getDefaultInstance();
        }

        private SingleFieldBuilderV3<AdvancedResourceLocationIcon, AdvancedResourceLocationIcon.Builder, AdvancedResourceLocationIconOrBuilder> getAdvancedResourceLocationFieldBuilder() {
            if (this.advancedResourceLocationBuilder_ == null) {
                if (this.contentsCase_ != 3) {
                    this.contents_ = AdvancedResourceLocationIcon.getDefaultInstance();
                }
                this.advancedResourceLocationBuilder_ = new SingleFieldBuilderV3((AdvancedResourceLocationIcon)this.contents_, this.getParentForChildren(), this.isClean());
                this.contents_ = null;
            }
            this.contentsCase_ = 3;
            this.onChanged();
            return this.advancedResourceLocationBuilder_;
        }

        @Override
        public boolean hasResourceLocation() {
            return this.contentsCase_ == 4;
        }

        @Override
        public ResourceLocationIcon getResourceLocation() {
            if (this.resourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 4) {
                    return (ResourceLocationIcon)this.contents_;
                }
                return ResourceLocationIcon.getDefaultInstance();
            }
            if (this.contentsCase_ == 4) {
                return this.resourceLocationBuilder_.getMessage();
            }
            return ResourceLocationIcon.getDefaultInstance();
        }

        public Builder setResourceLocation(ResourceLocationIcon resourceLocationIcon) {
            if (this.resourceLocationBuilder_ == null) {
                if (resourceLocationIcon == null) {
                    throw new NullPointerException();
                }
                this.contents_ = resourceLocationIcon;
                this.onChanged();
            } else {
                this.resourceLocationBuilder_.setMessage(resourceLocationIcon);
            }
            this.contentsCase_ = 4;
            return this;
        }

        public Builder setResourceLocation(ResourceLocationIcon.Builder builder) {
            if (this.resourceLocationBuilder_ == null) {
                this.contents_ = builder.com_lunarclient_apollo_common_v1_ResourceLocationIcon_build();
                this.onChanged();
            } else {
                this.resourceLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_ResourceLocationIcon_build());
            }
            this.contentsCase_ = 4;
            return this;
        }

        public Builder mergeResourceLocation(ResourceLocationIcon resourceLocationIcon) {
            if (this.resourceLocationBuilder_ == null) {
                this.contents_ = this.contentsCase_ == 4 && this.contents_ != ResourceLocationIcon.getDefaultInstance() ? ResourceLocationIcon.newBuilder((ResourceLocationIcon)this.contents_).mergeFrom(resourceLocationIcon).com_lunarclient_apollo_common_v1_ResourceLocationIcon_buildPartial() : resourceLocationIcon;
                this.onChanged();
            } else if (this.contentsCase_ == 4) {
                this.resourceLocationBuilder_.mergeFrom(resourceLocationIcon);
            } else {
                this.resourceLocationBuilder_.setMessage(resourceLocationIcon);
            }
            this.contentsCase_ = 4;
            return this;
        }

        public Builder clearResourceLocation() {
            if (this.resourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 4) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                    this.onChanged();
                }
            } else {
                if (this.contentsCase_ == 4) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                }
                this.resourceLocationBuilder_.clear();
            }
            return this;
        }

        public ResourceLocationIcon.Builder getResourceLocationBuilder() {
            return this.getResourceLocationFieldBuilder().getBuilder();
        }

        @Override
        public ResourceLocationIconOrBuilder getResourceLocationOrBuilder() {
            if (this.contentsCase_ == 4 && this.resourceLocationBuilder_ != null) {
                return this.resourceLocationBuilder_.getMessageOrBuilder();
            }
            if (this.contentsCase_ == 4) {
                return (ResourceLocationIcon)this.contents_;
            }
            return ResourceLocationIcon.getDefaultInstance();
        }

        private SingleFieldBuilderV3<ResourceLocationIcon, ResourceLocationIcon.Builder, ResourceLocationIconOrBuilder> getResourceLocationFieldBuilder() {
            if (this.resourceLocationBuilder_ == null) {
                if (this.contentsCase_ != 4) {
                    this.contents_ = ResourceLocationIcon.getDefaultInstance();
                }
                this.resourceLocationBuilder_ = new SingleFieldBuilderV3((ResourceLocationIcon)this.contents_, this.getParentForChildren(), this.isClean());
                this.contents_ = null;
            }
            this.contentsCase_ = 4;
            this.onChanged();
            return this.resourceLocationBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Icon$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Icon$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Icon_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_Icon_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Icon_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_Icon_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Icon_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Icon_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_Icon$Builder_clone();
        }
    }

    public static enum ContentsCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        ITEM_STACK(1),
        SIMPLE_RESOURCE_LOCATION(2),
        ADVANCED_RESOURCE_LOCATION(3),
        RESOURCE_LOCATION(4),
        CONTENTS_NOT_SET(0);

        private final int value;

        private ContentsCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static ContentsCase valueOf(int n) {
            return ContentsCase.forNumber(n);
        }

        public static ContentsCase forNumber(int n) {
            switch (n) {
                case 1: {
                    return ITEM_STACK;
                }
                case 2: {
                    return SIMPLE_RESOURCE_LOCATION;
                }
                case 3: {
                    return ADVANCED_RESOURCE_LOCATION;
                }
                case 4: {
                    return RESOURCE_LOCATION;
                }
                case 0: {
                    return CONTENTS_NOT_SET;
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

