/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.title;

import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.module.title.Title;
import com.lunarclient.apollo.module.title.TitleModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.title.v1.DisplayTitleMessage;
import com.lunarclient.apollo.title.v1.ResetTitlesMessage;
import com.lunarclient.apollo.title.v1.TitleType;
import com.lunarclient.apollo.util.Ranges;
import lombok.NonNull;

public final class TitleModuleImpl
extends TitleModule {
    public TitleModuleImpl() {
        super();
    }

    @Override
    public void displayTitle(@NonNull Recipients recipients2, @NonNull Title title) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (title == null) {
            throw new NullPointerException("title is marked non-null but is null");
        }
        DisplayTitleMessage displayTitleMessage = DisplayTitleMessage.newBuilder().setTitleType(TitleType.forNumber(title.getType().ordinal() + 1)).setAdventureJsonMessage(ApolloComponent.toJson(title.getMessage())).setScale(Ranges.checkPositive(title.getScale(), "Title#scale")).setFadeInTime(NetworkTypes.toProtobuf(title.getFadeInTime())).setDisplayTime(NetworkTypes.toProtobuf(title.getDisplayTime())).setFadeOutTime(NetworkTypes.toProtobuf(title.getFadeOutTime())).setInterpolationScale(Ranges.checkPositive(title.getInterpolationScale(), "Title#interpolationScale")).setInterpolationRate(Ranges.checkPositive(title.getInterpolationRate(), "Title#interpolationRate")).com_lunarclient_apollo_title_v1_DisplayTitleMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayTitleMessage));
    }

    @Override
    public void resetTitles(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetTitlesMessage resetTitlesMessage = ResetTitlesMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetTitlesMessage));
    }
}

