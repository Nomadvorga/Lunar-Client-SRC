/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.nickhider;

import com.lunarclient.apollo.module.nickhider.NickHiderModule;
import com.lunarclient.apollo.nickhider.v1.OverrideNickHiderMessage;
import com.lunarclient.apollo.nickhider.v1.ResetNickHiderMessage;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import lombok.NonNull;

public final class NickHiderModuleImpl
extends NickHiderModule {
    public NickHiderModuleImpl() {
        super();
    }

    @Override
    public void overrideNick(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("nick is marked non-null but is null");
        }
        OverrideNickHiderMessage overrideNickHiderMessage = OverrideNickHiderMessage.newBuilder().setNick(string).com_lunarclient_apollo_nickhider_v1_OverrideNickHiderMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(overrideNickHiderMessage));
    }

    @Override
    public void resetNick(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetNickHiderMessage resetNickHiderMessage = ResetNickHiderMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetNickHiderMessage));
    }
}

