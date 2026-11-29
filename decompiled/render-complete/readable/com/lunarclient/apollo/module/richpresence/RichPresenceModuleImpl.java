/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.richpresence;

import com.lunarclient.apollo.module.richpresence.RichPresenceModule;
import com.lunarclient.apollo.module.richpresence.ServerRichPresence;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.richpresence.v1.OverrideServerRichPresenceMessage;
import com.lunarclient.apollo.richpresence.v1.ResetServerRichPresenceMessage;
import lombok.NonNull;

public final class RichPresenceModuleImpl
extends RichPresenceModule {
    public RichPresenceModuleImpl() {
        super();
    }

    @Override
    public void overrideServerRichPresence(@NonNull Recipients recipients2, @NonNull ServerRichPresence serverRichPresence) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (serverRichPresence == null) {
            throw new NullPointerException("richPresence is marked non-null but is null");
        }
        OverrideServerRichPresenceMessage.Builder builder = OverrideServerRichPresenceMessage.newBuilder().setTeamCurrentSize(serverRichPresence.getTeamCurrentSize()).setTeamMaxSize(serverRichPresence.getTeamMaxSize());
        String string6 = serverRichPresence.getGameName();
        if (string6 != null) {
            builder.setGameName(string6);
        }
        if ((string5 = serverRichPresence.getGameVariantName()) != null) {
            builder.setGameVariantName(string5);
        }
        if ((string4 = serverRichPresence.getGameState()) != null) {
            builder.setGameState(string4);
        }
        if ((string3 = serverRichPresence.getPlayerState()) != null) {
            builder.setPlayerState(string3);
        }
        if ((string2 = serverRichPresence.getMapName()) != null) {
            builder.setMapName(string2);
        }
        if ((string = serverRichPresence.getSubServerName()) != null) {
            builder.setSubServer(string);
        }
        OverrideServerRichPresenceMessage overrideServerRichPresenceMessage = builder.com_lunarclient_apollo_richpresence_v1_OverrideServerRichPresenceMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(overrideServerRichPresenceMessage));
    }

    @Override
    public void resetServerRichPresence(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetServerRichPresenceMessage resetServerRichPresenceMessage = ResetServerRichPresenceMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetServerRichPresenceMessage));
    }
}

