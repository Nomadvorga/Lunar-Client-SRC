/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.vignette;

import com.lunarclient.apollo.module.vignette.Vignette;
import com.lunarclient.apollo.module.vignette.VignetteModule;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.util.Ranges;
import com.lunarclient.apollo.vignette.v1.DisplayVignetteMessage;
import com.lunarclient.apollo.vignette.v1.ResetVignetteMessage;
import lombok.NonNull;

public final class VignetteModuleImpl
extends VignetteModule {
    public VignetteModuleImpl() {
        super();
    }

    @Override
    public void displayVignette(@NonNull Recipients recipients2, @NonNull Vignette vignette) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (vignette == null) {
            throw new NullPointerException("vignette is marked non-null but is null");
        }
        DisplayVignetteMessage displayVignetteMessage = DisplayVignetteMessage.newBuilder().setResourceLocation(vignette.getResourceLocation()).setOpacity(Ranges.checkRange(vignette.getOpacity(), 0.0f, 1.0f, "Vignette#opacity")).com_lunarclient_apollo_vignette_v1_DisplayVignetteMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayVignetteMessage));
    }

    @Override
    public void resetVignette(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetVignetteMessage resetVignetteMessage = ResetVignetteMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetVignetteMessage));
    }
}

