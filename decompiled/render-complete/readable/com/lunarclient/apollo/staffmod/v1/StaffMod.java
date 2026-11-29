/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.staffmod.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.staffmod.v1.SchemaProto;

public enum StaffMod implements ProtocolMessageEnum
{
    STAFF_MOD_UNSPECIFIED(0),
    STAFF_MOD_XRAY(1),
    UNRECOGNIZED(-1);

    public static final int STAFF_MOD_UNSPECIFIED_VALUE = 0;
    public static final int STAFF_MOD_XRAY_VALUE = 1;
    private static final Internal.EnumLiteMap<StaffMod> internalValueMap;
    private static final StaffMod[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static StaffMod valueOf(int n) {
        return StaffMod.forNumber(n);
    }

    public static StaffMod forNumber(int n) {
        switch (n) {
            case 0: {
                return STAFF_MOD_UNSPECIFIED;
            }
            case 1: {
                return STAFF_MOD_XRAY;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<StaffMod> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return StaffMod.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return StaffMod.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SchemaProto.getDescriptor().getEnumTypes().get(0);
    }

    public static StaffMod valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != StaffMod.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private StaffMod(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<StaffMod>(){

            @Override
            public StaffMod com_lunarclient_apollo_staffmod_v1_StaffMod_findValueByNumber(int n) {
                return StaffMod.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_staffmod_v1_StaffMod_findValueByNumber(n);
            }
        };
        VALUES = StaffMod.values();
    }
}

