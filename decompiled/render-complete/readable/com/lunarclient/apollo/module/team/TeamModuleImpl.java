/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.team;

import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.module.team.TeamMember;
import com.lunarclient.apollo.module.team.TeamModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.team.v1.ResetTeamMembersMessage;
import com.lunarclient.apollo.team.v1.TeamMember;
import com.lunarclient.apollo.team.v1.UpdateTeamMembersMessage;
import java.awt.Color;
import java.util.List;
import java.util.stream.Collectors;
import lombok.NonNull;
import net.kyori.adventure.text.Component;

public final class TeamModuleImpl
extends TeamModule {
    public TeamModuleImpl() {
        super();
    }

    @Override
    public void updateTeamMembers(@NonNull Recipients recipients2, @NonNull List<TeamMember> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("teamMembers is marked non-null but is null");
        }
        List list2 = list.stream().map(this::toProtobuf).collect(Collectors.toList());
        UpdateTeamMembersMessage updateTeamMembersMessage = UpdateTeamMembersMessage.newBuilder().addAllMembers(list2).com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(updateTeamMembersMessage));
    }

    @Override
    public void resetTeamMembers(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetTeamMembersMessage resetTeamMembersMessage = ResetTeamMembersMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetTeamMembersMessage));
    }

    private com.lunarclient.apollo.team.v1.TeamMember toProtobuf(TeamMember teamMember) {
        ApolloLocation apolloLocation;
        Color color;
        TeamMember.Builder builder = com.lunarclient.apollo.team.v1.TeamMember.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(teamMember.getPlayerUuid()));
        Component component = teamMember.getDisplayName();
        if (component != null) {
            builder.setAdventureJsonPlayerName(ApolloComponent.toJson(component));
        }
        if ((color = teamMember.getMarkerColor()) != null) {
            builder.setMarkerColor(NetworkTypes.toProtobuf(color));
        }
        if ((apolloLocation = teamMember.getLocation()) != null) {
            builder.setLocation(NetworkTypes.toProtobuf(apolloLocation));
        }
        return builder.com_lunarclient_apollo_team_v1_TeamMember_build();
    }
}

