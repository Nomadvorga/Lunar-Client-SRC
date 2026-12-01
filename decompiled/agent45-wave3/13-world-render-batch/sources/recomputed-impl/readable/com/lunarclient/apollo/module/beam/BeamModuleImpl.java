/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.beam;

import com.lunarclient.apollo.beam.v1.DisplayBeaconBeamMessage;
import com.lunarclient.apollo.beam.v1.RemoveBeaconBeamMessage;
import com.lunarclient.apollo.beam.v1.ResetBeaconBeamsMessage;
import com.lunarclient.apollo.module.beam.Beam;
import com.lunarclient.apollo.module.beam.BeamModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import lombok.NonNull;

public final class BeamModuleImpl
extends BeamModule {
    public BeamModuleImpl() {
        super();
    }

    @Override
    public void displayBeam(@NonNull Recipients recipients2, @NonNull Beam beam) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (beam == null) {
            throw new NullPointerException("beam is marked non-null but is null");
        }
        DisplayBeaconBeamMessage displayBeaconBeamMessage = DisplayBeaconBeamMessage.newBuilder().setId(beam.getId()).setLocation(NetworkTypes.toProtobuf(beam.getLocation())).setColor(NetworkTypes.toProtobuf(beam.getColor())).com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayBeaconBeamMessage));
    }

    @Override
    public void removeBeam(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("beamId is marked non-null but is null");
        }
        RemoveBeaconBeamMessage removeBeaconBeamMessage = RemoveBeaconBeamMessage.newBuilder().setId(string).com_lunarclient_apollo_beam_v1_RemoveBeaconBeamMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeBeaconBeamMessage));
    }

    @Override
    public void removeBeam(@NonNull Recipients recipients, @NonNull Beam beam) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (beam == null) {
            throw new NullPointerException("beam is marked non-null but is null");
        }
        this.removeBeam(recipients, beam.getId());
    }

    @Override
    public void resetBeams(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetBeaconBeamsMessage resetBeaconBeamsMessage = ResetBeaconBeamsMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetBeaconBeamsMessage));
    }
}

