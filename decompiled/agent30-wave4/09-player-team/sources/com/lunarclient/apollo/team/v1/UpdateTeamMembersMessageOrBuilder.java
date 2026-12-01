/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.team.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.team.v1.TeamMember;
import com.lunarclient.apollo.team.v1.TeamMemberOrBuilder;
import java.util.List;

public interface UpdateTeamMembersMessageOrBuilder
extends MessageOrBuilder {
    public List<TeamMember> getMembersList();

    public TeamMember getMembers(int var1);

    public int getMembersCount();

    public List<? extends TeamMemberOrBuilder> getMembersOrBuilderList();

    public TeamMemberOrBuilder getMembersOrBuilder(int var1);
}

