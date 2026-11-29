/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.limb.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.limb.v1.SchemaProto;

public enum ArmorPiece implements ProtocolMessageEnum
{
    ARMOR_PIECE_UNSPECIFIED(0),
    ARMOR_PIECE_HELMET(1),
    ARMOR_PIECE_CHESTPLATE(2),
    ARMOR_PIECE_LEGGINGS(3),
    ARMOR_PIECE_BOOTS(4),
    UNRECOGNIZED(-1);

    public static final int ARMOR_PIECE_UNSPECIFIED_VALUE = 0;
    public static final int ARMOR_PIECE_HELMET_VALUE = 1;
    public static final int ARMOR_PIECE_CHESTPLATE_VALUE = 2;
    public static final int ARMOR_PIECE_LEGGINGS_VALUE = 3;
    public static final int ARMOR_PIECE_BOOTS_VALUE = 4;
    private static final Internal.EnumLiteMap<ArmorPiece> internalValueMap;
    private static final ArmorPiece[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static ArmorPiece valueOf(int n) {
        return ArmorPiece.forNumber(n);
    }

    public static ArmorPiece forNumber(int n) {
        switch (n) {
            case 0: {
                return ARMOR_PIECE_UNSPECIFIED;
            }
            case 1: {
                return ARMOR_PIECE_HELMET;
            }
            case 2: {
                return ARMOR_PIECE_CHESTPLATE;
            }
            case 3: {
                return ARMOR_PIECE_LEGGINGS;
            }
            case 4: {
                return ARMOR_PIECE_BOOTS;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<ArmorPiece> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return ArmorPiece.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return ArmorPiece.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SchemaProto.getDescriptor().getEnumTypes().get(0);
    }

    public static ArmorPiece valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != ArmorPiece.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private ArmorPiece(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<ArmorPiece>(){

            @Override
            public ArmorPiece com_lunarclient_apollo_limb_v1_ArmorPiece_findValueByNumber(int n) {
                return ArmorPiece.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_limb_v1_ArmorPiece_findValueByNumber(n);
            }
        };
        VALUES = ArmorPiece.values();
    }
}

