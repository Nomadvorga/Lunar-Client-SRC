/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.modsetting.v1;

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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.modsetting.v1.Mod;
import com.lunarclient.apollo.modsetting.v1.ModGroupOrBuilder;
import com.lunarclient.apollo.modsetting.v1.ModOrBuilder;
import com.lunarclient.apollo.modsetting.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModGroup
extends GeneratedMessageV3
implements ModGroupOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int type_ = 0;
    public static final int MODS_FIELD_NUMBER = 2;
    private List<Mod> mods_;
    private byte memoizedIsInitialized = -1;
    private static final ModGroup DEFAULT_INSTANCE = new ModGroup();
    private static final Parser<ModGroup> PARSER = new AbstractParser<ModGroup>(){

        @Override
        public ModGroup com_lunarclient_apollo_modsetting_v1_ModGroup_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ModGroup.newBuilder();
            try {
                builder.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial());
            }
            return builder.com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private ModGroup(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ModGroup() {
        super();
        this.type_ = 0;
        this.mods_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ModGroup();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_ModGroup_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_ModGroup_fieldAccessorTable.ensureFieldAccessorsInitialized(ModGroup.class, Builder.class);
    }

    @Override
    public int getTypeValue() {
        return this.type_;
    }

    @Override
    public Type getType() {
        Type type = Type.forNumber(this.type_);
        return type == null ? Type.UNRECOGNIZED : type;
    }

    @Override
    public List<Mod> getModsList() {
        return this.mods_;
    }

    @Override
    public List<? extends ModOrBuilder> getModsOrBuilderList() {
        return this.mods_;
    }

    @Override
    public int getModsCount() {
        return this.mods_.size();
    }

    @Override
    public Mod getMods(int n) {
        return this.mods_.get(n);
    }

    @Override
    public ModOrBuilder getModsOrBuilder(int n) {
        return this.mods_.get(n);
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
        if (this.type_ != Type.TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.type_);
        }
        for (int i = 0; i < this.mods_.size(); ++i) {
            codedOutputStream.writeMessage(2, this.mods_.get(i));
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
        if (this.type_ != Type.TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.type_);
        }
        for (int i = 0; i < this.mods_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(2, this.mods_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ModGroup)) {
            return super.equals(object);
        }
        ModGroup modGroup = (ModGroup)object;
        if (this.type_ != modGroup.type_) {
            return false;
        }
        if (!this.getModsList().equals(modGroup.getModsList())) {
            return false;
        }
        return this.getUnknownFields().equals(modGroup.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ModGroup.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.type_;
        if (this.getModsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getModsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ModGroup parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ModGroup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ModGroup parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ModGroup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ModGroup parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ModGroup parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ModGroup parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ModGroup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ModGroup parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ModGroup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ModGroup parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ModGroup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_newBuilderForType() {
        return ModGroup.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_toBuilder();
    }

    public static Builder newBuilder(ModGroup modGroup) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_toBuilder().mergeFrom(modGroup);
    }

    @Override
    public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static ModGroup getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ModGroup> parser() {
        return PARSER;
    }

    public Parser<ModGroup> getParserForType() {
        return PARSER;
    }

    @Override
    public ModGroup com_lunarclient_apollo_modsetting_v1_ModGroup_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_modsetting_v1_ModGroup_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_modsetting_v1_ModGroup_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ModGroupOrBuilder {
        private int bitField0_;
        private int type_ = 0;
        private List<Mod> mods_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Mod, Mod.Builder, ModOrBuilder> modsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_ModGroup_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_ModGroup_fieldAccessorTable.ensureFieldAccessorsInitialized(ModGroup.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.type_ = 0;
            if (this.modsBuilder_ == null) {
                this.mods_ = Collections.emptyList();
            } else {
                this.mods_ = null;
                this.modsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFD;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_ModGroup_descriptor;
        }

        @Override
        public ModGroup com_lunarclient_apollo_modsetting_v1_ModGroup_getDefaultInstanceForType() {
            return ModGroup.getDefaultInstance();
        }

        @Override
        public ModGroup com_lunarclient_apollo_modsetting_v1_ModGroup_build() {
            ModGroup modGroup = this.com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial();
            if (!modGroup.isInitialized()) {
                throw Builder.newUninitializedMessageException(modGroup);
            }
            return modGroup;
        }

        @Override
        public ModGroup com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial() {
            ModGroup modGroup = new ModGroup(this);
            this.buildPartialRepeatedFields(modGroup);
            if (this.bitField0_ != 0) {
                this.buildPartial0(modGroup);
            }
            this.onBuilt();
            return modGroup;
        }

        private void buildPartialRepeatedFields(ModGroup modGroup) {
            if (this.modsBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.mods_ = Collections.unmodifiableList(this.mods_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                modGroup.mods_ = this.mods_;
            } else {
                modGroup.mods_ = this.modsBuilder_.build();
            }
        }

        private void buildPartial0(ModGroup modGroup) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                modGroup.type_ = this.type_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(Message message) {
            if (message instanceof ModGroup) {
                return this.mergeFrom((ModGroup)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ModGroup modGroup) {
            if (modGroup == ModGroup.getDefaultInstance()) {
                return this;
            }
            if (modGroup.type_ != 0) {
                this.setTypeValue(modGroup.getTypeValue());
            }
            if (this.modsBuilder_ == null) {
                if (!modGroup.mods_.isEmpty()) {
                    if (this.mods_.isEmpty()) {
                        this.mods_ = modGroup.mods_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensureModsIsMutable();
                        this.mods_.addAll(modGroup.mods_);
                    }
                    this.onChanged();
                }
            } else if (!modGroup.mods_.isEmpty()) {
                if (this.modsBuilder_.isEmpty()) {
                    this.modsBuilder_.dispose();
                    this.modsBuilder_ = null;
                    this.mods_ = modGroup.mods_;
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.modsBuilder_ = alwaysUseFieldBuilders ? this.getModsFieldBuilder() : null;
                } else {
                    this.modsBuilder_.addAllMessages(modGroup.mods_);
                }
            }
            this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeUnknownFields(modGroup.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block10: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block10;
                        }
                        case 8: {
                            this.type_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            Mod mod = codedInputStream.readMessage(Mod.parser(), extensionRegistryLite);
                            if (this.modsBuilder_ == null) {
                                this.ensureModsIsMutable();
                                this.mods_.add(mod);
                                continue block10;
                            }
                            this.modsBuilder_.addMessage(mod);
                            continue block10;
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
        public int getTypeValue() {
            return this.type_;
        }

        public Builder setTypeValue(int n) {
            this.type_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public Type getType() {
            Type type = Type.forNumber(this.type_);
            return type == null ? Type.UNRECOGNIZED : type;
        }

        public Builder setType(Type type) {
            if (type == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.type_ = type.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.type_ = 0;
            this.onChanged();
            return this;
        }

        private void ensureModsIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.mods_ = new ArrayList<Mod>(this.mods_);
                this.bitField0_ |= 2;
            }
        }

        @Override
        public List<Mod> getModsList() {
            if (this.modsBuilder_ == null) {
                return Collections.unmodifiableList(this.mods_);
            }
            return this.modsBuilder_.getMessageList();
        }

        @Override
        public int getModsCount() {
            if (this.modsBuilder_ == null) {
                return this.mods_.size();
            }
            return this.modsBuilder_.getCount();
        }

        @Override
        public Mod getMods(int n) {
            if (this.modsBuilder_ == null) {
                return this.mods_.get(n);
            }
            return this.modsBuilder_.getMessage(n);
        }

        public Builder setMods(int n, Mod mod) {
            if (this.modsBuilder_ == null) {
                if (mod == null) {
                    throw new NullPointerException();
                }
                this.ensureModsIsMutable();
                this.mods_.set(n, mod);
                this.onChanged();
            } else {
                this.modsBuilder_.setMessage(n, mod);
            }
            return this;
        }

        public Builder setMods(int n, Mod.Builder builder) {
            if (this.modsBuilder_ == null) {
                this.ensureModsIsMutable();
                this.mods_.set(n, builder.com_lunarclient_apollo_modsetting_v1_Mod_build());
                this.onChanged();
            } else {
                this.modsBuilder_.setMessage(n, builder.com_lunarclient_apollo_modsetting_v1_Mod_build());
            }
            return this;
        }

        public Builder addMods(Mod mod) {
            if (this.modsBuilder_ == null) {
                if (mod == null) {
                    throw new NullPointerException();
                }
                this.ensureModsIsMutable();
                this.mods_.add(mod);
                this.onChanged();
            } else {
                this.modsBuilder_.addMessage(mod);
            }
            return this;
        }

        public Builder addMods(int n, Mod mod) {
            if (this.modsBuilder_ == null) {
                if (mod == null) {
                    throw new NullPointerException();
                }
                this.ensureModsIsMutable();
                this.mods_.add(n, mod);
                this.onChanged();
            } else {
                this.modsBuilder_.addMessage(n, mod);
            }
            return this;
        }

        public Builder addMods(Mod.Builder builder) {
            if (this.modsBuilder_ == null) {
                this.ensureModsIsMutable();
                this.mods_.add(builder.com_lunarclient_apollo_modsetting_v1_Mod_build());
                this.onChanged();
            } else {
                this.modsBuilder_.addMessage(builder.com_lunarclient_apollo_modsetting_v1_Mod_build());
            }
            return this;
        }

        public Builder addMods(int n, Mod.Builder builder) {
            if (this.modsBuilder_ == null) {
                this.ensureModsIsMutable();
                this.mods_.add(n, builder.com_lunarclient_apollo_modsetting_v1_Mod_build());
                this.onChanged();
            } else {
                this.modsBuilder_.addMessage(n, builder.com_lunarclient_apollo_modsetting_v1_Mod_build());
            }
            return this;
        }

        public Builder addAllMods(Iterable<? extends Mod> iterable) {
            if (this.modsBuilder_ == null) {
                this.ensureModsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.mods_);
                this.onChanged();
            } else {
                this.modsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearMods() {
            if (this.modsBuilder_ == null) {
                this.mods_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFD;
                this.onChanged();
            } else {
                this.modsBuilder_.clear();
            }
            return this;
        }

        public Builder removeMods(int n) {
            if (this.modsBuilder_ == null) {
                this.ensureModsIsMutable();
                this.mods_.remove(n);
                this.onChanged();
            } else {
                this.modsBuilder_.remove(n);
            }
            return this;
        }

        public Mod.Builder getModsBuilder(int n) {
            return this.getModsFieldBuilder().getBuilder(n);
        }

        @Override
        public ModOrBuilder getModsOrBuilder(int n) {
            if (this.modsBuilder_ == null) {
                return this.mods_.get(n);
            }
            return this.modsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ModOrBuilder> getModsOrBuilderList() {
            if (this.modsBuilder_ != null) {
                return this.modsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.mods_);
        }

        public Mod.Builder addModsBuilder() {
            return this.getModsFieldBuilder().addBuilder(Mod.getDefaultInstance());
        }

        public Mod.Builder addModsBuilder(int n) {
            return this.getModsFieldBuilder().addBuilder(n, Mod.getDefaultInstance());
        }

        public List<Mod.Builder> getModsBuilderList() {
            return this.getModsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Mod, Mod.Builder, ModOrBuilder> getModsFieldBuilder() {
            if (this.modsBuilder_ == null) {
                this.modsBuilder_ = new RepeatedFieldBuilderV3(this.mods_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                this.mods_ = null;
            }
            return this.modsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Builder_clone();
        }
    }

    public static enum Type implements ProtocolMessageEnum
    {
        TYPE_UNSPECIFIED(0),
        TYPE_FABRIC_INTERNAL(1),
        TYPE_FABRIC_EXTERNAL(2),
        TYPE_FORGE_INTERNAL(3),
        TYPE_FORGE_EXTERNAL(4),
        UNRECOGNIZED(-1);

        public static final int TYPE_UNSPECIFIED_VALUE = 0;
        public static final int TYPE_FABRIC_INTERNAL_VALUE = 1;
        public static final int TYPE_FABRIC_EXTERNAL_VALUE = 2;
        public static final int TYPE_FORGE_INTERNAL_VALUE = 3;
        public static final int TYPE_FORGE_EXTERNAL_VALUE = 4;
        private static final Internal.EnumLiteMap<Type> internalValueMap;
        private static final Type[] VALUES;
        private final int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Type valueOf(int n) {
            return Type.forNumber(n);
        }

        public static Type forNumber(int n) {
            switch (n) {
                case 0: {
                    return TYPE_UNSPECIFIED;
                }
                case 1: {
                    return TYPE_FABRIC_INTERNAL;
                }
                case 2: {
                    return TYPE_FABRIC_EXTERNAL;
                }
                case 3: {
                    return TYPE_FORGE_INTERNAL;
                }
                case 4: {
                    return TYPE_FORGE_EXTERNAL;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Type> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Type.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Type.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return ModGroup.getDescriptor().getEnumTypes().get(0);
        }

        public static Type valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Type.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Type(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Type>(){

                @Override
                public Type com_lunarclient_apollo_modsetting_v1_ModGroup$Type_findValueByNumber(int n) {
                    return Type.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_apollo_modsetting_v1_ModGroup$Type_findValueByNumber(n);
                }
            };
            VALUES = Type.values();
        }
    }
}

