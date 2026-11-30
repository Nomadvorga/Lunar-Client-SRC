/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.paynow.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;

public final class SchemaProto {
    static final Descriptors.Descriptor internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_fieldAccessorTable;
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
        String[] stringArray = new String[]{"\n)lunarclient/apollo/paynow/v1/schema.proto\u0012\u001clunarclient.apollo.paynow.v1\"J\n!OpenPayNowEmbeddedCheckoutMessage\u0012%\n\u000echeckout_token\u0018\u0001 \u0001(\tR\rcheckoutTokenB\u00c2\u0001\n com.lunarclient.apollo.paynow.v1B\u000bSchemaProtoP\u0001\u00a2\u0002\u0003LAP\u00aa\u0002\u001cLunarclient.Apollo.Paynow.V1\u00ca\u0002\u001cLunarclient\\Apollo\\Paynow\\V1\u00e2\u0002(Lunarclient\\Apollo\\Paynow\\V1\\GPBMetadata\u00ea\u0002\u001fLunarclient::Apollo::Paynow::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[0]);
        internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_descriptor = SchemaProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_descriptor, new String[]{"CheckoutToken"});
    }
}

