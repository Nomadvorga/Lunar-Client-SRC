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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.common.v1.ComponentProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Deprecated
public final class Component
extends GeneratedMessageV3
implements ComponentOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int CONTENT_FIELD_NUMBER = 1;
    volatile private Object content_ = "";
    public static final int COLOR_FIELD_NUMBER = 2;
    private Color color_;
    public static final int DECORATORS_FIELD_NUMBER = 3;
    private List<Integer> decorators_;
    private static final Internal.ListAdapter.Converter<Integer, TextDecorator> decorators_converter_ = new Internal.ListAdapter.Converter<Integer, TextDecorator>(){

        @Override
        public TextDecorator convert(Integer n) {
            TextDecorator textDecorator = TextDecorator.forNumber(n);
            return textDecorator == null ? TextDecorator.UNRECOGNIZED : textDecorator;
        }

        @Override
        public Object convert(Object object) {
            return this.convert((Integer)object);
        }
    };
    private int decoratorsMemoizedSerializedSize;
    public static final int CHILDREN_FIELD_NUMBER = 4;
    private List<Component> children_;
    private byte memoizedIsInitialized = -1;
    private static final Component DEFAULT_INSTANCE = new Component();
    private static final Parser<Component> PARSER = new AbstractParser<Component>(){

        @Override
        public Component com_lunarclient_apollo_common_v1_Component_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Component.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Component_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Component_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Component_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_Component_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Component_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private Component(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Component() {
        super();
        this.content_ = "";
        this.decorators_ = Collections.emptyList();
        this.children_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Component();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ComponentProto.internal_static_lunarclient_apollo_common_v1_Component_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ComponentProto.internal_static_lunarclient_apollo_common_v1_Component_fieldAccessorTable.ensureFieldAccessorsInitialized(Component.class, Builder.class);
    }

    @Override
    public String getContent() {
        Object object = this.content_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.content_ = string;
        return string;
    }

    @Override
    public ByteString getContentBytes() {
        Object object = this.content_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.content_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasColor() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Color getColor() {
        return this.color_ == null ? Color.getDefaultInstance() : this.color_;
    }

    @Override
    public ColorOrBuilder getColorOrBuilder() {
        return this.color_ == null ? Color.getDefaultInstance() : this.color_;
    }

    @Override
    public List<TextDecorator> getDecoratorsList() {
        return new Internal.ListAdapter<Integer, TextDecorator>(this.decorators_, decorators_converter_);
    }

    @Override
    public int getDecoratorsCount() {
        return this.decorators_.size();
    }

    @Override
    public TextDecorator getDecorators(int n) {
        return decorators_converter_.convert(this.decorators_.get(n));
    }

    @Override
    public List<Integer> getDecoratorsValueList() {
        return this.decorators_;
    }

    @Override
    public int getDecoratorsValue(int n) {
        return this.decorators_.get(n);
    }

    @Override
    public List<Component> getChildrenList() {
        return this.children_;
    }

    @Override
    public List<? extends ComponentOrBuilder> getChildrenOrBuilderList() {
        return this.children_;
    }

    @Override
    public int getChildrenCount() {
        return this.children_.size();
    }

    @Override
    public Component getChildren(int n) {
        return this.children_.get(n);
    }

    @Override
    public ComponentOrBuilder getChildrenOrBuilder(int n) {
        return this.children_.get(n);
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
        if (!GeneratedMessageV3.isStringEmpty(this.content_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.content_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getColor());
        }
        if (this.getDecoratorsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(26);
            codedOutputStream.writeUInt32NoTag(this.decoratorsMemoizedSerializedSize);
        }
        for (n = 0; n < this.decorators_.size(); ++n) {
            codedOutputStream.writeEnumNoTag(this.decorators_.get(n));
        }
        for (n = 0; n < this.children_.size(); ++n) {
            codedOutputStream.writeMessage(4, this.children_.get(n));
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
        if (!GeneratedMessageV3.isStringEmpty(this.content_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.content_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getColor());
        }
        int n2 = 0;
        for (int i = 0; i < this.decorators_.size(); ++i) {
            n2 += CodedOutputStream.computeEnumSizeNoTag(this.decorators_.get(i));
        }
        n += n2;
        if (!this.getDecoratorsList().isEmpty()) {
            ++n;
            n += CodedOutputStream.computeUInt32SizeNoTag(n2);
        }
        this.decoratorsMemoizedSerializedSize = n2;
        for (n2 = 0; n2 < this.children_.size(); ++n2) {
            n += CodedOutputStream.computeMessageSize(4, this.children_.get(n2));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Component)) {
            return super.equals(object);
        }
        Component component = (Component)object;
        if (!this.getContent().equals(component.getContent())) {
            return false;
        }
        if (this.hasColor() != component.hasColor()) {
            return false;
        }
        if (this.hasColor() && !this.getColor().equals(component.getColor())) {
            return false;
        }
        if (!this.decorators_.equals(component.decorators_)) {
            return false;
        }
        if (!this.getChildrenList().equals(component.getChildrenList())) {
            return false;
        }
        return this.getUnknownFields().equals(component.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Component.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getContent().hashCode();
        if (this.hasColor()) {
            n = 37 * n + 2;
            n = 53 * n + this.getColor().hashCode();
        }
        if (this.getDecoratorsCount() > 0) {
            n = 37 * n + 3;
            n = 53 * n + this.decorators_.hashCode();
        }
        if (this.getChildrenCount() > 0) {
            n = 37 * n + 4;
            n = 53 * n + this.getChildrenList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Component parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Component parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Component parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Component parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Component parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Component parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Component parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Component parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Component parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Component parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Component parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Component parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Component$Builder_newBuilderForType() {
        return Component.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Component$Builder_toBuilder();
    }

    public static Builder newBuilder(Component component) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Component$Builder_toBuilder().mergeFrom(component);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Component$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_Component$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static Component getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Component> parser() {
        return PARSER;
    }

    public Parser<Component> getParserForType() {
        return PARSER;
    }

    @Override
    public Component com_lunarclient_apollo_common_v1_Component_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_Component$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Component$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Component$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Component$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Component$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Component_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Component_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ComponentOrBuilder {
        private int bitField0_;
        private Object content_ = "";
        private Color color_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> colorBuilder_;
        private List<Integer> decorators_ = Collections.emptyList();
        private List<Component> children_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Component, Builder, ComponentOrBuilder> childrenBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ComponentProto.internal_static_lunarclient_apollo_common_v1_Component_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ComponentProto.internal_static_lunarclient_apollo_common_v1_Component_fieldAccessorTable.ensureFieldAccessorsInitialized(Component.class, Builder.class);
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
                this.getColorFieldBuilder();
                this.getChildrenFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.content_ = "";
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.decorators_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFB;
            if (this.childrenBuilder_ == null) {
                this.children_ = Collections.emptyList();
            } else {
                this.children_ = null;
                this.childrenBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFF7;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ComponentProto.internal_static_lunarclient_apollo_common_v1_Component_descriptor;
        }

        @Override
        public Component com_lunarclient_apollo_common_v1_Component_getDefaultInstanceForType() {
            return Component.getDefaultInstance();
        }

        @Override
        public Component com_lunarclient_apollo_common_v1_Component_build() {
            Component component = this.com_lunarclient_apollo_common_v1_Component_buildPartial();
            if (!component.isInitialized()) {
                throw Builder.newUninitializedMessageException(component);
            }
            return component;
        }

        @Override
        public Component com_lunarclient_apollo_common_v1_Component_buildPartial() {
            Component component = new Component(this);
            this.buildPartialRepeatedFields(component);
            if (this.bitField0_ != 0) {
                this.buildPartial0(component);
            }
            this.onBuilt();
            return component;
        }

        private void buildPartialRepeatedFields(Component component) {
            if ((this.bitField0_ & 4) != 0) {
                this.decorators_ = Collections.unmodifiableList(this.decorators_);
                this.bitField0_ &= 0xFFFFFFFB;
            }
            component.decorators_ = this.decorators_;
            if (this.childrenBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0) {
                    this.children_ = Collections.unmodifiableList(this.children_);
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                component.children_ = this.children_;
            } else {
                component.children_ = this.childrenBuilder_.build();
            }
        }

        private void buildPartial0(Component component) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                component.content_ = this.content_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                component.color_ = this.colorBuilder_ == null ? this.color_ : this.colorBuilder_.build();
                n2 |= 1;
            }
            Component component2 = component;
            component2.bitField0_ = component2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(Message message) {
            if (message instanceof Component) {
                return this.mergeFrom((Component)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Component component) {
            if (component == Component.getDefaultInstance()) {
                return this;
            }
            if (!component.getContent().isEmpty()) {
                this.content_ = component.content_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (component.hasColor()) {
                this.mergeColor(component.getColor());
            }
            if (!component.decorators_.isEmpty()) {
                if (this.decorators_.isEmpty()) {
                    this.decorators_ = component.decorators_;
                    this.bitField0_ &= 0xFFFFFFFB;
                } else {
                    this.ensureDecoratorsIsMutable();
                    this.decorators_.addAll(component.decorators_);
                }
                this.onChanged();
            }
            if (this.childrenBuilder_ == null) {
                if (!component.children_.isEmpty()) {
                    if (this.children_.isEmpty()) {
                        this.children_ = component.children_;
                        this.bitField0_ &= 0xFFFFFFF7;
                    } else {
                        this.ensureChildrenIsMutable();
                        this.children_.addAll(component.children_);
                    }
                    this.onChanged();
                }
            } else if (!component.children_.isEmpty()) {
                if (this.childrenBuilder_.isEmpty()) {
                    this.childrenBuilder_.dispose();
                    this.childrenBuilder_ = null;
                    this.children_ = component.children_;
                    this.bitField0_ &= 0xFFFFFFF7;
                    this.childrenBuilder_ = alwaysUseFieldBuilders ? this.getChildrenFieldBuilder() : null;
                } else {
                    this.childrenBuilder_.addAllMessages(component.children_);
                }
            }
            this.com_lunarclient_apollo_common_v1_Component$Builder_mergeUnknownFields(component.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.content_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 24: {
                            int n2 = codedInputStream.readEnum();
                            this.ensureDecoratorsIsMutable();
                            this.decorators_.add(n2);
                            continue block13;
                        }
                        case 26: {
                            int n3 = codedInputStream.readRawVarint32();
                            int n4 = codedInputStream.pushLimit(n3);
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                int n5 = codedInputStream.readEnum();
                                this.ensureDecoratorsIsMutable();
                                this.decorators_.add(n5);
                            }
                            codedInputStream.popLimit(n4);
                            continue block13;
                        }
                        case 34: {
                            Component component = codedInputStream.readMessage(Component.parser(), extensionRegistryLite);
                            if (this.childrenBuilder_ == null) {
                                this.ensureChildrenIsMutable();
                                this.children_.add(component);
                                continue block13;
                            }
                            this.childrenBuilder_.addMessage(component);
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
        public String getContent() {
            Object object = this.content_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.content_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getContentBytes() {
            Object object = this.content_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.content_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setContent(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.content_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearContent() {
            this.content_ = Component.getDefaultInstance().getContent();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setContentBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            Component.checkByteStringIsUtf8(byteString);
            this.content_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasColor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Color getColor() {
            if (this.colorBuilder_ == null) {
                return this.color_ == null ? Color.getDefaultInstance() : this.color_;
            }
            return this.colorBuilder_.getMessage();
        }

        public Builder setColor(Color color) {
            if (this.colorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.color_ = color;
            } else {
                this.colorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setColor(Color.Builder builder) {
            if (this.colorBuilder_ == null) {
                this.color_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.colorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeColor(Color color) {
            if (this.colorBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.color_ != null && this.color_ != Color.getDefaultInstance()) {
                    this.getColorBuilder().mergeFrom(color);
                } else {
                    this.color_ = color;
                }
            } else {
                this.colorBuilder_.mergeFrom(color);
            }
            if (this.color_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearColor() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getColorBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getColorOrBuilder() {
            if (this.colorBuilder_ != null) {
                return this.colorBuilder_.getMessageOrBuilder();
            }
            return this.color_ == null ? Color.getDefaultInstance() : this.color_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getColorFieldBuilder() {
            if (this.colorBuilder_ == null) {
                this.colorBuilder_ = new SingleFieldBuilderV3(this.getColor(), this.getParentForChildren(), this.isClean());
                this.color_ = null;
            }
            return this.colorBuilder_;
        }

        private void ensureDecoratorsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.decorators_ = new ArrayList<Integer>(this.decorators_);
                this.bitField0_ |= 4;
            }
        }

        @Override
        public List<TextDecorator> getDecoratorsList() {
            return new Internal.ListAdapter(this.decorators_, decorators_converter_);
        }

        @Override
        public int getDecoratorsCount() {
            return this.decorators_.size();
        }

        @Override
        public TextDecorator getDecorators(int n) {
            return (TextDecorator)decorators_converter_.convert(this.decorators_.get(n));
        }

        public Builder setDecorators(int n, TextDecorator textDecorator) {
            if (textDecorator == null) {
                throw new NullPointerException();
            }
            this.ensureDecoratorsIsMutable();
            this.decorators_.set(n, textDecorator.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addDecorators(TextDecorator textDecorator) {
            if (textDecorator == null) {
                throw new NullPointerException();
            }
            this.ensureDecoratorsIsMutable();
            this.decorators_.add(textDecorator.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addAllDecorators(Iterable<? extends TextDecorator> iterable) {
            this.ensureDecoratorsIsMutable();
            for (TextDecorator textDecorator : iterable) {
                this.decorators_.add(textDecorator.getNumber());
            }
            this.onChanged();
            return this;
        }

        public Builder clearDecorators() {
            this.decorators_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        @Override
        public List<Integer> getDecoratorsValueList() {
            return Collections.unmodifiableList(this.decorators_);
        }

        @Override
        public int getDecoratorsValue(int n) {
            return this.decorators_.get(n);
        }

        public Builder setDecoratorsValue(int n, int n2) {
            this.ensureDecoratorsIsMutable();
            this.decorators_.set(n, n2);
            this.onChanged();
            return this;
        }

        public Builder addDecoratorsValue(int n) {
            this.ensureDecoratorsIsMutable();
            this.decorators_.add(n);
            this.onChanged();
            return this;
        }

        public Builder addAllDecoratorsValue(Iterable<Integer> iterable) {
            this.ensureDecoratorsIsMutable();
            for (int n : iterable) {
                this.decorators_.add(n);
            }
            this.onChanged();
            return this;
        }

        private void ensureChildrenIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.children_ = new ArrayList<Component>(this.children_);
                this.bitField0_ |= 8;
            }
        }

        @Override
        public List<Component> getChildrenList() {
            if (this.childrenBuilder_ == null) {
                return Collections.unmodifiableList(this.children_);
            }
            return this.childrenBuilder_.getMessageList();
        }

        @Override
        public int getChildrenCount() {
            if (this.childrenBuilder_ == null) {
                return this.children_.size();
            }
            return this.childrenBuilder_.getCount();
        }

        @Override
        public Component getChildren(int n) {
            if (this.childrenBuilder_ == null) {
                return this.children_.get(n);
            }
            return this.childrenBuilder_.getMessage(n);
        }

        public Builder setChildren(int n, Component component) {
            if (this.childrenBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureChildrenIsMutable();
                this.children_.set(n, component);
                this.onChanged();
            } else {
                this.childrenBuilder_.setMessage(n, component);
            }
            return this;
        }

        public Builder setChildren(int n, Builder builder) {
            if (this.childrenBuilder_ == null) {
                this.ensureChildrenIsMutable();
                this.children_.set(n, builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.childrenBuilder_.setMessage(n, builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        public Builder addChildren(Component component) {
            if (this.childrenBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureChildrenIsMutable();
                this.children_.add(component);
                this.onChanged();
            } else {
                this.childrenBuilder_.addMessage(component);
            }
            return this;
        }

        public Builder addChildren(int n, Component component) {
            if (this.childrenBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureChildrenIsMutable();
                this.children_.add(n, component);
                this.onChanged();
            } else {
                this.childrenBuilder_.addMessage(n, component);
            }
            return this;
        }

        public Builder addChildren(Builder builder) {
            if (this.childrenBuilder_ == null) {
                this.ensureChildrenIsMutable();
                this.children_.add(builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.childrenBuilder_.addMessage(builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        public Builder addChildren(int n, Builder builder) {
            if (this.childrenBuilder_ == null) {
                this.ensureChildrenIsMutable();
                this.children_.add(n, builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.childrenBuilder_.addMessage(n, builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        public Builder addAllChildren(Iterable<? extends Component> iterable) {
            if (this.childrenBuilder_ == null) {
                this.ensureChildrenIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.children_);
                this.onChanged();
            } else {
                this.childrenBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearChildren() {
            if (this.childrenBuilder_ == null) {
                this.children_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFF7;
                this.onChanged();
            } else {
                this.childrenBuilder_.clear();
            }
            return this;
        }

        public Builder removeChildren(int n) {
            if (this.childrenBuilder_ == null) {
                this.ensureChildrenIsMutable();
                this.children_.remove(n);
                this.onChanged();
            } else {
                this.childrenBuilder_.remove(n);
            }
            return this;
        }

        public Builder getChildrenBuilder(int n) {
            return this.getChildrenFieldBuilder().getBuilder(n);
        }

        @Override
        public ComponentOrBuilder getChildrenOrBuilder(int n) {
            if (this.childrenBuilder_ == null) {
                return this.children_.get(n);
            }
            return this.childrenBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ComponentOrBuilder> getChildrenOrBuilderList() {
            if (this.childrenBuilder_ != null) {
                return this.childrenBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.children_);
        }

        public Builder addChildrenBuilder() {
            return this.getChildrenFieldBuilder().addBuilder(Component.getDefaultInstance());
        }

        public Builder addChildrenBuilder(int n) {
            return this.getChildrenFieldBuilder().addBuilder(n, Component.getDefaultInstance());
        }

        public List<Builder> getChildrenBuilderList() {
            return this.getChildrenFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Component, Builder, ComponentOrBuilder> getChildrenFieldBuilder() {
            if (this.childrenBuilder_ == null) {
                this.childrenBuilder_ = new RepeatedFieldBuilderV3(this.children_, (this.bitField0_ & 8) != 0, this.getParentForChildren(), this.isClean());
                this.children_ = null;
            }
            return this.childrenBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Component$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Component$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Component_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_Component_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Component_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_Component_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Component_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Component_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_Component$Builder_clone();
        }
    }

    public static enum TextDecorator implements ProtocolMessageEnum
    {
        TEXT_DECORATOR_UNSPECIFIED(0),
        TEXT_DECORATOR_OBFUSCATED(1),
        TEXT_DECORATOR_BOLD(2),
        TEXT_DECORATOR_STRIKETHROUGH(3),
        TEXT_DECORATOR_UNDERLINED(4),
        TEXT_DECORATOR_ITALIC(5),
        UNRECOGNIZED(-1);

        public static final int TEXT_DECORATOR_UNSPECIFIED_VALUE = 0;
        public static final int TEXT_DECORATOR_OBFUSCATED_VALUE = 1;
        public static final int TEXT_DECORATOR_BOLD_VALUE = 2;
        public static final int TEXT_DECORATOR_STRIKETHROUGH_VALUE = 3;
        public static final int TEXT_DECORATOR_UNDERLINED_VALUE = 4;
        public static final int TEXT_DECORATOR_ITALIC_VALUE = 5;
        private static final Internal.EnumLiteMap<TextDecorator> internalValueMap;
        private static final TextDecorator[] VALUES;
        private final int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static TextDecorator valueOf(int n) {
            return TextDecorator.forNumber(n);
        }

        public static TextDecorator forNumber(int n) {
            switch (n) {
                case 0: {
                    return TEXT_DECORATOR_UNSPECIFIED;
                }
                case 1: {
                    return TEXT_DECORATOR_OBFUSCATED;
                }
                case 2: {
                    return TEXT_DECORATOR_BOLD;
                }
                case 3: {
                    return TEXT_DECORATOR_STRIKETHROUGH;
                }
                case 4: {
                    return TEXT_DECORATOR_UNDERLINED;
                }
                case 5: {
                    return TEXT_DECORATOR_ITALIC;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<TextDecorator> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return TextDecorator.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return TextDecorator.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Component.getDescriptor().getEnumTypes().get(0);
        }

        public static TextDecorator valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != TextDecorator.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private TextDecorator(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<TextDecorator>(){

                @Override
                public TextDecorator com_lunarclient_apollo_common_v1_Component$TextDecorator_findValueByNumber(int n) {
                    return TextDecorator.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_apollo_common_v1_Component$TextDecorator_findValueByNumber(n);
                }
            };
            VALUES = TextDecorator.values();
        }
    }
}

