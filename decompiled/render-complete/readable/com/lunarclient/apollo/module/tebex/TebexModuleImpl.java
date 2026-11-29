/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.tebex;

import com.lunarclient.apollo.module.tebex.TebexModule;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.tebex.v1.OpenTebexEmbeddedCheckoutMessage;
import lombok.NonNull;

public final class TebexModuleImpl
extends TebexModule {
    public TebexModuleImpl() {
        super();
    }

    @Override
    public void displayTebexEmbeddedCheckout(@NonNull Recipients recipients, @NonNull String string) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("basketIdent is marked non-null but is null");
        }
        this.displayTebexEmbeddedCheckout(recipients, string, null);
    }

    @Override
    public void displayTebexEmbeddedCheckout(@NonNull Recipients recipients2, @NonNull String string, String string2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("basketIdent is marked non-null but is null");
        }
        OpenTebexEmbeddedCheckoutMessage.Builder builder = OpenTebexEmbeddedCheckoutMessage.newBuilder().setBasketIdent(string);
        if (string2 != null) {
            builder.setLocale(string2);
        }
        OpenTebexEmbeddedCheckoutMessage openTebexEmbeddedCheckoutMessage = builder.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(openTebexEmbeddedCheckoutMessage));
    }
}

