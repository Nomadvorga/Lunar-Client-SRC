/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.title.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.title.v1.SchemaProto;

public enum TitleType implements ProtocolMessageEnum
{
    TITLE_TYPE_UNSPECIFIED(0),
    TITLE_TYPE_TITLE(1),
    TITLE_TYPE_SUBTITLE(2),
    UNRECOGNIZED(-1);

    public static final int TITLE_TYPE_UNSPECIFIED_VALUE = 0;
    public static final int TITLE_TYPE_TITLE_VALUE = 1;
    public static final int TITLE_TYPE_SUBTITLE_VALUE = 2;
    private static final Internal.EnumLiteMap<TitleType> internalValueMap;
    private static final TitleType[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static TitleType valueOf(int n) {
        return TitleType.forNumber(n);
    }

    public static TitleType forNumber(int n) {
        switch (n) {
            case 0: {
                return TITLE_TYPE_UNSPECIFIED;
            }
            case 1: {
                return TITLE_TYPE_TITLE;
            }
            case 2: {
                return TITLE_TYPE_SUBTITLE;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<TitleType> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return TitleType.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return TitleType.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SchemaProto.getDescriptor().getEnumTypes().get(0);
    }

    public static TitleType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != TitleType.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private TitleType(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<TitleType>(){

            @Override
            public TitleType com_lunarclient_apollo_title_v1_TitleType_findValueByNumber(int n) {
                return TitleType.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_title_v1_TitleType_findValueByNumber(n);
            }
        };
        VALUES = TitleType.values();
    }
}

