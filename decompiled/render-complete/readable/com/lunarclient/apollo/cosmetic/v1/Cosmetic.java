/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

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
import com.lunarclient.apollo.cosmetic.v1.BodyOptions;
import com.lunarclient.apollo.cosmetic.v1.BodyOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.CloakOptions;
import com.lunarclient.apollo.cosmetic.v1.CloakOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.CosmeticOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.HatOptions;
import com.lunarclient.apollo.cosmetic.v1.HatOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.PetOptions;
import com.lunarclient.apollo.cosmetic.v1.PetOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Cosmetic
extends GeneratedMessageV3
implements CosmeticOrBuilder {
    private static final long serialVersionUID = 0L;
    private int optionsCase_ = 0;
    private Object options_;
    public static final int ID_FIELD_NUMBER = 1;
    private int id_ = 0;
    public static final int HAT_OPTIONS_FIELD_NUMBER = 2;
    public static final int CLOAK_OPTIONS_FIELD_NUMBER = 3;
    public static final int PET_OPTIONS_FIELD_NUMBER = 4;
    public static final int BODY_OPTIONS_FIELD_NUMBER = 5;
    private byte memoizedIsInitialized = -1;
    private static final Cosmetic DEFAULT_INSTANCE = new Cosmetic();
    private static final Parser<Cosmetic> PARSER = new AbstractParser<Cosmetic>(){

        @Override
        public Cosmetic com_lunarclient_apollo_cosmetic_v1_Cosmetic_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Cosmetic.newBuilder();
            try {
                builder.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial());
            }
            return builder.com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private Cosmetic(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Cosmetic() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Cosmetic();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_Cosmetic_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_Cosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(Cosmetic.class, Builder.class);
    }

    @Override
    public OptionsCase getOptionsCase() {
        return OptionsCase.forNumber(this.optionsCase_);
    }

    @Override
    public int getId() {
        return this.id_;
    }

    @Override
    public boolean hasHatOptions() {
        return this.optionsCase_ == 2;
    }

    @Override
    public HatOptions getHatOptions() {
        if (this.optionsCase_ == 2) {
            return (HatOptions)this.options_;
        }
        return HatOptions.getDefaultInstance();
    }

    @Override
    public HatOptionsOrBuilder getHatOptionsOrBuilder() {
        if (this.optionsCase_ == 2) {
            return (HatOptions)this.options_;
        }
        return HatOptions.getDefaultInstance();
    }

    @Override
    public boolean hasCloakOptions() {
        return this.optionsCase_ == 3;
    }

    @Override
    public CloakOptions getCloakOptions() {
        if (this.optionsCase_ == 3) {
            return (CloakOptions)this.options_;
        }
        return CloakOptions.getDefaultInstance();
    }

    @Override
    public CloakOptionsOrBuilder getCloakOptionsOrBuilder() {
        if (this.optionsCase_ == 3) {
            return (CloakOptions)this.options_;
        }
        return CloakOptions.getDefaultInstance();
    }

    @Override
    public boolean hasPetOptions() {
        return this.optionsCase_ == 4;
    }

    @Override
    public PetOptions getPetOptions() {
        if (this.optionsCase_ == 4) {
            return (PetOptions)this.options_;
        }
        return PetOptions.getDefaultInstance();
    }

    @Override
    public PetOptionsOrBuilder getPetOptionsOrBuilder() {
        if (this.optionsCase_ == 4) {
            return (PetOptions)this.options_;
        }
        return PetOptions.getDefaultInstance();
    }

    @Override
    public boolean hasBodyOptions() {
        return this.optionsCase_ == 5;
    }

    @Override
    public BodyOptions getBodyOptions() {
        if (this.optionsCase_ == 5) {
            return (BodyOptions)this.options_;
        }
        return BodyOptions.getDefaultInstance();
    }

    @Override
    public BodyOptionsOrBuilder getBodyOptionsOrBuilder() {
        if (this.optionsCase_ == 5) {
            return (BodyOptions)this.options_;
        }
        return BodyOptions.getDefaultInstance();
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
        if (this.id_ != 0) {
            codedOutputStream.writeInt32(1, this.id_);
        }
        if (this.optionsCase_ == 2) {
            codedOutputStream.writeMessage(2, (HatOptions)this.options_);
        }
        if (this.optionsCase_ == 3) {
            codedOutputStream.writeMessage(3, (CloakOptions)this.options_);
        }
        if (this.optionsCase_ == 4) {
            codedOutputStream.writeMessage(4, (PetOptions)this.options_);
        }
        if (this.optionsCase_ == 5) {
            codedOutputStream.writeMessage(5, (BodyOptions)this.options_);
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
        if (this.id_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.id_);
        }
        if (this.optionsCase_ == 2) {
            n += CodedOutputStream.computeMessageSize(2, (HatOptions)this.options_);
        }
        if (this.optionsCase_ == 3) {
            n += CodedOutputStream.computeMessageSize(3, (CloakOptions)this.options_);
        }
        if (this.optionsCase_ == 4) {
            n += CodedOutputStream.computeMessageSize(4, (PetOptions)this.options_);
        }
        if (this.optionsCase_ == 5) {
            n += CodedOutputStream.computeMessageSize(5, (BodyOptions)this.options_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Cosmetic)) {
            return super.equals(object);
        }
        Cosmetic cosmetic = (Cosmetic)object;
        if (this.getId() != cosmetic.getId()) {
            return false;
        }
        if (!this.getOptionsCase().equals(cosmetic.getOptionsCase())) {
            return false;
        }
        switch (this.optionsCase_) {
            case 2: {
                if (this.getHatOptions().equals(cosmetic.getHatOptions())) break;
                return false;
            }
            case 3: {
                if (this.getCloakOptions().equals(cosmetic.getCloakOptions())) break;
                return false;
            }
            case 4: {
                if (this.getPetOptions().equals(cosmetic.getPetOptions())) break;
                return false;
            }
            case 5: {
                if (this.getBodyOptions().equals(cosmetic.getBodyOptions())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(cosmetic.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Cosmetic.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId();
        switch (this.optionsCase_) {
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getHatOptions().hashCode();
                break;
            }
            case 3: {
                n = 37 * n + 3;
                n = 53 * n + this.getCloakOptions().hashCode();
                break;
            }
            case 4: {
                n = 37 * n + 4;
                n = 53 * n + this.getPetOptions().hashCode();
                break;
            }
            case 5: {
                n = 37 * n + 5;
                n = 53 * n + this.getBodyOptions().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Cosmetic parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Cosmetic parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Cosmetic parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Cosmetic parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Cosmetic parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Cosmetic parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Cosmetic parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Cosmetic parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Cosmetic parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Cosmetic parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Cosmetic parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Cosmetic parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_newBuilderForType() {
        return Cosmetic.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_toBuilder();
    }

    public static Builder newBuilder(Cosmetic cosmetic) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_toBuilder().mergeFrom(cosmetic);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static Cosmetic getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Cosmetic> parser() {
        return PARSER;
    }

    public Parser<Cosmetic> getParserForType() {
        return PARSER;
    }

    @Override
    public Cosmetic com_lunarclient_apollo_cosmetic_v1_Cosmetic_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements CosmeticOrBuilder {
        private int optionsCase_ = 0;
        private Object options_;
        private int bitField0_;
        private int id_;
        private SingleFieldBuilderV3<HatOptions, HatOptions.Builder, HatOptionsOrBuilder> hatOptionsBuilder_;
        private SingleFieldBuilderV3<CloakOptions, CloakOptions.Builder, CloakOptionsOrBuilder> cloakOptionsBuilder_;
        private SingleFieldBuilderV3<PetOptions, PetOptions.Builder, PetOptionsOrBuilder> petOptionsBuilder_;
        private SingleFieldBuilderV3<BodyOptions, BodyOptions.Builder, BodyOptionsOrBuilder> bodyOptionsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_Cosmetic_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_Cosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(Cosmetic.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = 0;
            if (this.hatOptionsBuilder_ != null) {
                this.hatOptionsBuilder_.clear();
            }
            if (this.cloakOptionsBuilder_ != null) {
                this.cloakOptionsBuilder_.clear();
            }
            if (this.petOptionsBuilder_ != null) {
                this.petOptionsBuilder_.clear();
            }
            if (this.bodyOptionsBuilder_ != null) {
                this.bodyOptionsBuilder_.clear();
            }
            this.optionsCase_ = 0;
            this.options_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_Cosmetic_descriptor;
        }

        @Override
        public Cosmetic com_lunarclient_apollo_cosmetic_v1_Cosmetic_getDefaultInstanceForType() {
            return Cosmetic.getDefaultInstance();
        }

        @Override
        public Cosmetic com_lunarclient_apollo_cosmetic_v1_Cosmetic_build() {
            Cosmetic cosmetic = this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial();
            if (!cosmetic.isInitialized()) {
                throw Builder.newUninitializedMessageException(cosmetic);
            }
            return cosmetic;
        }

        @Override
        public Cosmetic com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial() {
            Cosmetic cosmetic = new Cosmetic(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(cosmetic);
            }
            this.buildPartialOneofs(cosmetic);
            this.onBuilt();
            return cosmetic;
        }

        private void buildPartial0(Cosmetic cosmetic) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                cosmetic.id_ = this.id_;
            }
        }

        private void buildPartialOneofs(Cosmetic cosmetic) {
            cosmetic.optionsCase_ = this.optionsCase_;
            cosmetic.options_ = this.options_;
            if (this.optionsCase_ == 2 && this.hatOptionsBuilder_ != null) {
                cosmetic.options_ = this.hatOptionsBuilder_.build();
            }
            if (this.optionsCase_ == 3 && this.cloakOptionsBuilder_ != null) {
                cosmetic.options_ = this.cloakOptionsBuilder_.build();
            }
            if (this.optionsCase_ == 4 && this.petOptionsBuilder_ != null) {
                cosmetic.options_ = this.petOptionsBuilder_.build();
            }
            if (this.optionsCase_ == 5 && this.bodyOptionsBuilder_ != null) {
                cosmetic.options_ = this.bodyOptionsBuilder_.build();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(Message message) {
            if (message instanceof Cosmetic) {
                return this.mergeFrom((Cosmetic)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Cosmetic cosmetic) {
            if (cosmetic == Cosmetic.getDefaultInstance()) {
                return this;
            }
            if (cosmetic.getId() != 0) {
                this.setId(cosmetic.getId());
            }
            switch (cosmetic.getOptionsCase()) {
                case HAT_OPTIONS: {
                    this.mergeHatOptions(cosmetic.getHatOptions());
                    break;
                }
                case CLOAK_OPTIONS: {
                    this.mergeCloakOptions(cosmetic.getCloakOptions());
                    break;
                }
                case PET_OPTIONS: {
                    this.mergePetOptions(cosmetic.getPetOptions());
                    break;
                }
                case BODY_OPTIONS: {
                    this.mergeBodyOptions(cosmetic.getBodyOptions());
                    break;
                }
            }
            this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeUnknownFields(cosmetic.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 8: {
                            this.id_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getHatOptionsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.optionsCase_ = 2;
                            continue block13;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getCloakOptionsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.optionsCase_ = 3;
                            continue block13;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getPetOptionsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.optionsCase_ = 4;
                            continue block13;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getBodyOptionsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.optionsCase_ = 5;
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
        public OptionsCase getOptionsCase() {
            return OptionsCase.forNumber(this.optionsCase_);
        }

        public Builder clearOptions() {
            this.optionsCase_ = 0;
            this.options_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public int getId() {
            return this.id_;
        }

        public Builder setId(int n) {
            this.id_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.id_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasHatOptions() {
            return this.optionsCase_ == 2;
        }

        @Override
        public HatOptions getHatOptions() {
            if (this.hatOptionsBuilder_ == null) {
                if (this.optionsCase_ == 2) {
                    return (HatOptions)this.options_;
                }
                return HatOptions.getDefaultInstance();
            }
            if (this.optionsCase_ == 2) {
                return this.hatOptionsBuilder_.getMessage();
            }
            return HatOptions.getDefaultInstance();
        }

        public Builder setHatOptions(HatOptions hatOptions) {
            if (this.hatOptionsBuilder_ == null) {
                if (hatOptions == null) {
                    throw new NullPointerException();
                }
                this.options_ = hatOptions;
                this.onChanged();
            } else {
                this.hatOptionsBuilder_.setMessage(hatOptions);
            }
            this.optionsCase_ = 2;
            return this;
        }

        public Builder setHatOptions(HatOptions.Builder builder) {
            if (this.hatOptionsBuilder_ == null) {
                this.options_ = builder.com_lunarclient_apollo_cosmetic_v1_HatOptions_build();
                this.onChanged();
            } else {
                this.hatOptionsBuilder_.setMessage(builder.com_lunarclient_apollo_cosmetic_v1_HatOptions_build());
            }
            this.optionsCase_ = 2;
            return this;
        }

        public Builder mergeHatOptions(HatOptions hatOptions) {
            if (this.hatOptionsBuilder_ == null) {
                this.options_ = this.optionsCase_ == 2 && this.options_ != HatOptions.getDefaultInstance() ? HatOptions.newBuilder((HatOptions)this.options_).mergeFrom(hatOptions).com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial() : hatOptions;
                this.onChanged();
            } else if (this.optionsCase_ == 2) {
                this.hatOptionsBuilder_.mergeFrom(hatOptions);
            } else {
                this.hatOptionsBuilder_.setMessage(hatOptions);
            }
            this.optionsCase_ = 2;
            return this;
        }

        public Builder clearHatOptions() {
            if (this.hatOptionsBuilder_ == null) {
                if (this.optionsCase_ == 2) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                    this.onChanged();
                }
            } else {
                if (this.optionsCase_ == 2) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                }
                this.hatOptionsBuilder_.clear();
            }
            return this;
        }

        public HatOptions.Builder getHatOptionsBuilder() {
            return this.getHatOptionsFieldBuilder().getBuilder();
        }

        @Override
        public HatOptionsOrBuilder getHatOptionsOrBuilder() {
            if (this.optionsCase_ == 2 && this.hatOptionsBuilder_ != null) {
                return this.hatOptionsBuilder_.getMessageOrBuilder();
            }
            if (this.optionsCase_ == 2) {
                return (HatOptions)this.options_;
            }
            return HatOptions.getDefaultInstance();
        }

        private SingleFieldBuilderV3<HatOptions, HatOptions.Builder, HatOptionsOrBuilder> getHatOptionsFieldBuilder() {
            if (this.hatOptionsBuilder_ == null) {
                if (this.optionsCase_ != 2) {
                    this.options_ = HatOptions.getDefaultInstance();
                }
                this.hatOptionsBuilder_ = new SingleFieldBuilderV3((HatOptions)this.options_, this.getParentForChildren(), this.isClean());
                this.options_ = null;
            }
            this.optionsCase_ = 2;
            this.onChanged();
            return this.hatOptionsBuilder_;
        }

        @Override
        public boolean hasCloakOptions() {
            return this.optionsCase_ == 3;
        }

        @Override
        public CloakOptions getCloakOptions() {
            if (this.cloakOptionsBuilder_ == null) {
                if (this.optionsCase_ == 3) {
                    return (CloakOptions)this.options_;
                }
                return CloakOptions.getDefaultInstance();
            }
            if (this.optionsCase_ == 3) {
                return this.cloakOptionsBuilder_.getMessage();
            }
            return CloakOptions.getDefaultInstance();
        }

        public Builder setCloakOptions(CloakOptions cloakOptions) {
            if (this.cloakOptionsBuilder_ == null) {
                if (cloakOptions == null) {
                    throw new NullPointerException();
                }
                this.options_ = cloakOptions;
                this.onChanged();
            } else {
                this.cloakOptionsBuilder_.setMessage(cloakOptions);
            }
            this.optionsCase_ = 3;
            return this;
        }

        public Builder setCloakOptions(CloakOptions.Builder builder) {
            if (this.cloakOptionsBuilder_ == null) {
                this.options_ = builder.com_lunarclient_apollo_cosmetic_v1_CloakOptions_build();
                this.onChanged();
            } else {
                this.cloakOptionsBuilder_.setMessage(builder.com_lunarclient_apollo_cosmetic_v1_CloakOptions_build());
            }
            this.optionsCase_ = 3;
            return this;
        }

        public Builder mergeCloakOptions(CloakOptions cloakOptions) {
            if (this.cloakOptionsBuilder_ == null) {
                this.options_ = this.optionsCase_ == 3 && this.options_ != CloakOptions.getDefaultInstance() ? CloakOptions.newBuilder((CloakOptions)this.options_).mergeFrom(cloakOptions).com_lunarclient_apollo_cosmetic_v1_CloakOptions_buildPartial() : cloakOptions;
                this.onChanged();
            } else if (this.optionsCase_ == 3) {
                this.cloakOptionsBuilder_.mergeFrom(cloakOptions);
            } else {
                this.cloakOptionsBuilder_.setMessage(cloakOptions);
            }
            this.optionsCase_ = 3;
            return this;
        }

        public Builder clearCloakOptions() {
            if (this.cloakOptionsBuilder_ == null) {
                if (this.optionsCase_ == 3) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                    this.onChanged();
                }
            } else {
                if (this.optionsCase_ == 3) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                }
                this.cloakOptionsBuilder_.clear();
            }
            return this;
        }

        public CloakOptions.Builder getCloakOptionsBuilder() {
            return this.getCloakOptionsFieldBuilder().getBuilder();
        }

        @Override
        public CloakOptionsOrBuilder getCloakOptionsOrBuilder() {
            if (this.optionsCase_ == 3 && this.cloakOptionsBuilder_ != null) {
                return this.cloakOptionsBuilder_.getMessageOrBuilder();
            }
            if (this.optionsCase_ == 3) {
                return (CloakOptions)this.options_;
            }
            return CloakOptions.getDefaultInstance();
        }

        private SingleFieldBuilderV3<CloakOptions, CloakOptions.Builder, CloakOptionsOrBuilder> getCloakOptionsFieldBuilder() {
            if (this.cloakOptionsBuilder_ == null) {
                if (this.optionsCase_ != 3) {
                    this.options_ = CloakOptions.getDefaultInstance();
                }
                this.cloakOptionsBuilder_ = new SingleFieldBuilderV3((CloakOptions)this.options_, this.getParentForChildren(), this.isClean());
                this.options_ = null;
            }
            this.optionsCase_ = 3;
            this.onChanged();
            return this.cloakOptionsBuilder_;
        }

        @Override
        public boolean hasPetOptions() {
            return this.optionsCase_ == 4;
        }

        @Override
        public PetOptions getPetOptions() {
            if (this.petOptionsBuilder_ == null) {
                if (this.optionsCase_ == 4) {
                    return (PetOptions)this.options_;
                }
                return PetOptions.getDefaultInstance();
            }
            if (this.optionsCase_ == 4) {
                return this.petOptionsBuilder_.getMessage();
            }
            return PetOptions.getDefaultInstance();
        }

        public Builder setPetOptions(PetOptions petOptions) {
            if (this.petOptionsBuilder_ == null) {
                if (petOptions == null) {
                    throw new NullPointerException();
                }
                this.options_ = petOptions;
                this.onChanged();
            } else {
                this.petOptionsBuilder_.setMessage(petOptions);
            }
            this.optionsCase_ = 4;
            return this;
        }

        public Builder setPetOptions(PetOptions.Builder builder) {
            if (this.petOptionsBuilder_ == null) {
                this.options_ = builder.com_lunarclient_apollo_cosmetic_v1_PetOptions_build();
                this.onChanged();
            } else {
                this.petOptionsBuilder_.setMessage(builder.com_lunarclient_apollo_cosmetic_v1_PetOptions_build());
            }
            this.optionsCase_ = 4;
            return this;
        }

        public Builder mergePetOptions(PetOptions petOptions) {
            if (this.petOptionsBuilder_ == null) {
                this.options_ = this.optionsCase_ == 4 && this.options_ != PetOptions.getDefaultInstance() ? PetOptions.newBuilder((PetOptions)this.options_).mergeFrom(petOptions).com_lunarclient_apollo_cosmetic_v1_PetOptions_buildPartial() : petOptions;
                this.onChanged();
            } else if (this.optionsCase_ == 4) {
                this.petOptionsBuilder_.mergeFrom(petOptions);
            } else {
                this.petOptionsBuilder_.setMessage(petOptions);
            }
            this.optionsCase_ = 4;
            return this;
        }

        public Builder clearPetOptions() {
            if (this.petOptionsBuilder_ == null) {
                if (this.optionsCase_ == 4) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                    this.onChanged();
                }
            } else {
                if (this.optionsCase_ == 4) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                }
                this.petOptionsBuilder_.clear();
            }
            return this;
        }

        public PetOptions.Builder getPetOptionsBuilder() {
            return this.getPetOptionsFieldBuilder().getBuilder();
        }

        @Override
        public PetOptionsOrBuilder getPetOptionsOrBuilder() {
            if (this.optionsCase_ == 4 && this.petOptionsBuilder_ != null) {
                return this.petOptionsBuilder_.getMessageOrBuilder();
            }
            if (this.optionsCase_ == 4) {
                return (PetOptions)this.options_;
            }
            return PetOptions.getDefaultInstance();
        }

        private SingleFieldBuilderV3<PetOptions, PetOptions.Builder, PetOptionsOrBuilder> getPetOptionsFieldBuilder() {
            if (this.petOptionsBuilder_ == null) {
                if (this.optionsCase_ != 4) {
                    this.options_ = PetOptions.getDefaultInstance();
                }
                this.petOptionsBuilder_ = new SingleFieldBuilderV3((PetOptions)this.options_, this.getParentForChildren(), this.isClean());
                this.options_ = null;
            }
            this.optionsCase_ = 4;
            this.onChanged();
            return this.petOptionsBuilder_;
        }

        @Override
        public boolean hasBodyOptions() {
            return this.optionsCase_ == 5;
        }

        @Override
        public BodyOptions getBodyOptions() {
            if (this.bodyOptionsBuilder_ == null) {
                if (this.optionsCase_ == 5) {
                    return (BodyOptions)this.options_;
                }
                return BodyOptions.getDefaultInstance();
            }
            if (this.optionsCase_ == 5) {
                return this.bodyOptionsBuilder_.getMessage();
            }
            return BodyOptions.getDefaultInstance();
        }

        public Builder setBodyOptions(BodyOptions bodyOptions) {
            if (this.bodyOptionsBuilder_ == null) {
                if (bodyOptions == null) {
                    throw new NullPointerException();
                }
                this.options_ = bodyOptions;
                this.onChanged();
            } else {
                this.bodyOptionsBuilder_.setMessage(bodyOptions);
            }
            this.optionsCase_ = 5;
            return this;
        }

        public Builder setBodyOptions(BodyOptions.Builder builder) {
            if (this.bodyOptionsBuilder_ == null) {
                this.options_ = builder.com_lunarclient_apollo_cosmetic_v1_BodyOptions_build();
                this.onChanged();
            } else {
                this.bodyOptionsBuilder_.setMessage(builder.com_lunarclient_apollo_cosmetic_v1_BodyOptions_build());
            }
            this.optionsCase_ = 5;
            return this;
        }

        public Builder mergeBodyOptions(BodyOptions bodyOptions) {
            if (this.bodyOptionsBuilder_ == null) {
                this.options_ = this.optionsCase_ == 5 && this.options_ != BodyOptions.getDefaultInstance() ? BodyOptions.newBuilder((BodyOptions)this.options_).mergeFrom(bodyOptions).com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial() : bodyOptions;
                this.onChanged();
            } else if (this.optionsCase_ == 5) {
                this.bodyOptionsBuilder_.mergeFrom(bodyOptions);
            } else {
                this.bodyOptionsBuilder_.setMessage(bodyOptions);
            }
            this.optionsCase_ = 5;
            return this;
        }

        public Builder clearBodyOptions() {
            if (this.bodyOptionsBuilder_ == null) {
                if (this.optionsCase_ == 5) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                    this.onChanged();
                }
            } else {
                if (this.optionsCase_ == 5) {
                    this.optionsCase_ = 0;
                    this.options_ = null;
                }
                this.bodyOptionsBuilder_.clear();
            }
            return this;
        }

        public BodyOptions.Builder getBodyOptionsBuilder() {
            return this.getBodyOptionsFieldBuilder().getBuilder();
        }

        @Override
        public BodyOptionsOrBuilder getBodyOptionsOrBuilder() {
            if (this.optionsCase_ == 5 && this.bodyOptionsBuilder_ != null) {
                return this.bodyOptionsBuilder_.getMessageOrBuilder();
            }
            if (this.optionsCase_ == 5) {
                return (BodyOptions)this.options_;
            }
            return BodyOptions.getDefaultInstance();
        }

        private SingleFieldBuilderV3<BodyOptions, BodyOptions.Builder, BodyOptionsOrBuilder> getBodyOptionsFieldBuilder() {
            if (this.bodyOptionsBuilder_ == null) {
                if (this.optionsCase_ != 5) {
                    this.options_ = BodyOptions.getDefaultInstance();
                }
                this.bodyOptionsBuilder_ = new SingleFieldBuilderV3((BodyOptions)this.options_, this.getParentForChildren(), this.isClean());
                this.options_ = null;
            }
            this.optionsCase_ = 5;
            this.onChanged();
            return this.bodyOptionsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_Cosmetic$Builder_clone();
        }
    }

    public static enum OptionsCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        HAT_OPTIONS(2),
        CLOAK_OPTIONS(3),
        PET_OPTIONS(4),
        BODY_OPTIONS(5),
        OPTIONS_NOT_SET(0);

        private final int value;

        private OptionsCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static OptionsCase valueOf(int n) {
            return OptionsCase.forNumber(n);
        }

        public static OptionsCase forNumber(int n) {
            switch (n) {
                case 2: {
                    return HAT_OPTIONS;
                }
                case 3: {
                    return CLOAK_OPTIONS;
                }
                case 4: {
                    return PET_OPTIONS;
                }
                case 5: {
                    return BODY_OPTIONS;
                }
                case 0: {
                    return OPTIONS_NOT_SET;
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

