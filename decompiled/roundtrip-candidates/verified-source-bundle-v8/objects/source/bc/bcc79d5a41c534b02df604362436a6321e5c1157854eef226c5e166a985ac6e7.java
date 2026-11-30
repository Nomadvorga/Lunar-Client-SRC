/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.tntcountdown.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.common.v1.EntityidProto;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n/lunarclient/apollo/tntcountdown/v1/schema.proto\u0012\"lunarclient.apollo.tntcountdown.v1\u001a+lunarclient/apollo/common/v1/entityid.proto\"\u0084\u0001\n\u0016SetTntCountdownMessage\u0012C\n\tentity_id\u0018\u0001 \u0001(\u000b2&.lunarclient.apollo.common.v1.EntityIdR\bentityId\u0012%\n\u000eduration_ticks\u0018\u0002 \u0001(\u0005R\rdurationTicksB\u00e0\u0001\n&com.lunarclient.apollo.tntcountdown.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAT\u00aa\u0002\"Lunarclient.Apollo.Tntcountdown.V1\u00ca\u0002\"Lunarclient\\Apollo\\Tntcountdown\\V1\u00e2\u0002.Lunarclient\\Apollo\\Tntcountdown\\V1\\GPBMetadata\u00ea\u0002%Lunarclient::Apollo::Tntcountdown::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{EntityidProto.getDescriptor()});
        internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_descriptor, new String[]{"EntityId", "DurationTicks"});
        EntityidProto.getDescriptor();
    }
}

