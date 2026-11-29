/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.paynow;

import com.lunarclient.apollo.module.paynow.PayNowModule;
import com.lunarclient.apollo.paynow.v1.OpenPayNowEmbeddedCheckoutMessage;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import lombok.NonNull;

public final class PayNowModuleImpl
extends PayNowModule {
    public PayNowModuleImpl() {
        super();
    }

    @Override
    public void displayPayNowEmbeddedCheckout(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("checkoutToken is marked non-null but is null");
        }
        OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage = OpenPayNowEmbeddedCheckoutMessage.newBuilder().setCheckoutToken(string).com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(openPayNowEmbeddedCheckoutMessage));
    }
}

