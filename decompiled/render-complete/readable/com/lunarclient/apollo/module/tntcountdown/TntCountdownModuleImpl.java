/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.tntcountdown;

import com.lunarclient.apollo.common.ApolloEntity;
import com.lunarclient.apollo.module.tntcountdown.TntCountdownModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.tntcountdown.v1.SetTntCountdownMessage;
import com.lunarclient.apollo.util.Ranges;
import lombok.NonNull;

public final class TntCountdownModuleImpl
extends TntCountdownModule {
    public TntCountdownModuleImpl() {
        super();
    }

    @Override
    public void setTntCountdown(@NonNull ApolloEntity apolloEntity, int n) {
        if (apolloEntity == null) {
            throw new NullPointerException("entity is marked non-null but is null");
        }
        this.setTntCountdown(Recipients.ofEveryone(), apolloEntity, n);
    }

    @Override
    public void setTntCountdown(@NonNull Recipients recipients2, @NonNull ApolloEntity apolloEntity, int n) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (apolloEntity == null) {
            throw new NullPointerException("entity is marked non-null but is null");
        }
        SetTntCountdownMessage setTntCountdownMessage = SetTntCountdownMessage.newBuilder().setEntityId(NetworkTypes.toProtobuf(apolloEntity)).setDurationTicks(Ranges.checkPositive(n, "TntCountdown#ticks")).com_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(setTntCountdownMessage));
    }
}

