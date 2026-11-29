/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.staffmod.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private SchemaProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        SchemaProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n+lunarclient/apollo/staffmod/v1/schema.proto\u0012\u001elunarclient.apollo.staffmod.v1\"a\n\u0016EnableStaffModsMessage\u0012G\n\nstaff_mods\u0018\u0001 \u0003(\u000e2(.lunarclient.apollo.staffmod.v1.StaffModR\tstaffMods\"b\n\u0017DisableStaffModsMessage\u0012G\n\nstaff_mods\u0018\u0001 \u0003(\u000e2(.lunarclient.apollo.staffmod.v1.StaffModR\tstaffMods*9\n\bStaffMod\u0012\u0019\n\u0015STAFF_MOD_UNSPECIFIED\u0010\u0000\u0012\u0012\n\u000eSTAFF_MOD_XRAY\u0010\u0001B\u00cc\u0001\n\"com.lunarclient.apollo.staffmod.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAS\u00aa\u0002\u001eLunarclient.Apollo.Staffmod.V1\u00ca\u0002\u001eLunarclient\\Apollo\\Staffmod\\V1\u00e2\u0002*Lunarclient\\Apollo\\Staffmod\\V1\\GPBMetadata\u00ea\u0002!Lunarclient::Apollo::Staffmod::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_descriptor, new String[]{"StaffMods"});
        internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_descriptor, new String[]{"StaffMods"});
    }
}

