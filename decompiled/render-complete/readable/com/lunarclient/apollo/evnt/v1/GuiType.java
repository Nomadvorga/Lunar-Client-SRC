/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.evnt.v1.GuiProto;

public enum GuiType implements ProtocolMessageEnum
{
    GUI_TYPE_UNSPECIFIED(0),
    GUI_TYPE_SUIT(1),
    GUI_TYPE_CHARACTER_SELECTION(2),
    GUI_TYPE_OBSERVER_UI(3),
    GUI_TYPE_WELCOME_UI(4),
    GUI_TYPE_ESC(5),
    GUI_TYPE_PLAYER_INVENTORY(6),
    UNRECOGNIZED(-1);

    public static final int GUI_TYPE_UNSPECIFIED_VALUE = 0;
    public static final int GUI_TYPE_SUIT_VALUE = 1;
    public static final int GUI_TYPE_CHARACTER_SELECTION_VALUE = 2;
    public static final int GUI_TYPE_OBSERVER_UI_VALUE = 3;
    public static final int GUI_TYPE_WELCOME_UI_VALUE = 4;
    public static final int GUI_TYPE_ESC_VALUE = 5;
    public static final int GUI_TYPE_PLAYER_INVENTORY_VALUE = 6;
    private static final Internal.EnumLiteMap<GuiType> internalValueMap;
    private static final GuiType[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static GuiType valueOf(int n) {
        return GuiType.forNumber(n);
    }

    public static GuiType forNumber(int n) {
        switch (n) {
            case 0: {
                return GUI_TYPE_UNSPECIFIED;
            }
            case 1: {
                return GUI_TYPE_SUIT;
            }
            case 2: {
                return GUI_TYPE_CHARACTER_SELECTION;
            }
            case 3: {
                return GUI_TYPE_OBSERVER_UI;
            }
            case 4: {
                return GUI_TYPE_WELCOME_UI;
            }
            case 5: {
                return GUI_TYPE_ESC;
            }
            case 6: {
                return GUI_TYPE_PLAYER_INVENTORY;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<GuiType> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return GuiType.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return GuiType.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return GuiProto.getDescriptor().getEnumTypes().get(0);
    }

    public static GuiType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != GuiType.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private GuiType(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<GuiType>(){

            @Override
            public GuiType com_lunarclient_apollo_evnt_v1_GuiType_findValueByNumber(int n) {
                return GuiType.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_evnt_v1_GuiType_findValueByNumber(n);
            }
        };
        VALUES = GuiType.values();
    }
}

