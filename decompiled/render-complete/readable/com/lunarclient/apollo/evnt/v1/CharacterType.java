/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.evnt.v1.CharacterProto;

public enum CharacterType implements ProtocolMessageEnum
{
    CHARACTER_TYPE_UNSPECIFIED(0),
    CHARACTER_TYPE_ANGEL(1),
    CHARACTER_TYPE_AXEL(2),
    CHARACTER_TYPE_BANJAX(3),
    CHARACTER_TYPE_DAEDRA(4),
    CHARACTER_TYPE_FROSKA(5),
    CHARACTER_TYPE_GRANNY(6),
    CHARACTER_TYPE_GREAT_MAGE(7),
    CHARACTER_TYPE_IGNUS(8),
    CHARACTER_TYPE_TULABOT(9),
    CHARACTER_TYPE_SIR_BLOCK(10),
    CHARACTER_TYPE_HARMONY(11),
    UNRECOGNIZED(-1);

    public static final int CHARACTER_TYPE_UNSPECIFIED_VALUE = 0;
    public static final int CHARACTER_TYPE_ANGEL_VALUE = 1;
    public static final int CHARACTER_TYPE_AXEL_VALUE = 2;
    public static final int CHARACTER_TYPE_BANJAX_VALUE = 3;
    public static final int CHARACTER_TYPE_DAEDRA_VALUE = 4;
    public static final int CHARACTER_TYPE_FROSKA_VALUE = 5;
    public static final int CHARACTER_TYPE_GRANNY_VALUE = 6;
    public static final int CHARACTER_TYPE_GREAT_MAGE_VALUE = 7;
    public static final int CHARACTER_TYPE_IGNUS_VALUE = 8;
    public static final int CHARACTER_TYPE_TULABOT_VALUE = 9;
    public static final int CHARACTER_TYPE_SIR_BLOCK_VALUE = 10;
    public static final int CHARACTER_TYPE_HARMONY_VALUE = 11;
    private static final Internal.EnumLiteMap<CharacterType> internalValueMap;
    private static final CharacterType[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static CharacterType valueOf(int n) {
        return CharacterType.forNumber(n);
    }

    public static CharacterType forNumber(int n) {
        switch (n) {
            case 0: {
                return CHARACTER_TYPE_UNSPECIFIED;
            }
            case 1: {
                return CHARACTER_TYPE_ANGEL;
            }
            case 2: {
                return CHARACTER_TYPE_AXEL;
            }
            case 3: {
                return CHARACTER_TYPE_BANJAX;
            }
            case 4: {
                return CHARACTER_TYPE_DAEDRA;
            }
            case 5: {
                return CHARACTER_TYPE_FROSKA;
            }
            case 6: {
                return CHARACTER_TYPE_GRANNY;
            }
            case 7: {
                return CHARACTER_TYPE_GREAT_MAGE;
            }
            case 8: {
                return CHARACTER_TYPE_IGNUS;
            }
            case 9: {
                return CHARACTER_TYPE_TULABOT;
            }
            case 10: {
                return CHARACTER_TYPE_SIR_BLOCK;
            }
            case 11: {
                return CHARACTER_TYPE_HARMONY;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<CharacterType> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return CharacterType.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return CharacterType.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return CharacterProto.getDescriptor().getEnumTypes().get(0);
    }

    public static CharacterType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != CharacterType.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private CharacterType(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<CharacterType>(){

            @Override
            public CharacterType com_lunarclient_apollo_evnt_v1_CharacterType_findValueByNumber(int n) {
                return CharacterType.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_evnt_v1_CharacterType_findValueByNumber(n);
            }
        };
        VALUES = CharacterType.values();
    }
}

