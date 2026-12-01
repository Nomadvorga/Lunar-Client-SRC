/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.border;

import com.lunarclient.apollo.border.v1.DisplayBorderMessage;
import com.lunarclient.apollo.border.v1.RemoveBorderMessage;
import com.lunarclient.apollo.border.v1.ResetBordersMessage;
import com.lunarclient.apollo.module.border.Border;
import com.lunarclient.apollo.module.border.BorderModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.util.Ranges;
import lombok.NonNull;

public final class BorderModuleImpl
extends BorderModule {
    public BorderModuleImpl() {
        super();
    }

    @Override
    public void displayBorder(@NonNull Recipients recipients2, @NonNull Border border) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (border == null) {
            throw new NullPointerException("border is marked non-null but is null");
        }
        DisplayBorderMessage displayBorderMessage = DisplayBorderMessage.newBuilder().setId(border.getId()).setWorld(border.getWorld()).setCancelEntry(border.isCancelEntry()).setCancelExit(border.isCancelExit()).setCanShrinkOrExpand(border.isCanShrinkOrExpand()).setColor(NetworkTypes.toProtobuf(border.getColor())).setBounds(NetworkTypes.toProtobuf(border.getBounds())).setDurationTicks(Ranges.checkPositive(border.getDurationTicks(), "Border#durationTicks")).com_lunarclient_apollo_border_v1_DisplayBorderMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayBorderMessage));
    }

    @Override
    public void removeBorder(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("borderId is marked non-null but is null");
        }
        RemoveBorderMessage removeBorderMessage = RemoveBorderMessage.newBuilder().setId(string).com_lunarclient_apollo_border_v1_RemoveBorderMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeBorderMessage));
    }

    @Override
    public void removeBorder(@NonNull Recipients recipients, @NonNull Border border) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (border == null) {
            throw new NullPointerException("border is marked non-null but is null");
        }
        this.removeBorder(recipients, border.getId());
    }

    @Override
    public void resetBorders(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetBordersMessage resetBordersMessage = ResetBordersMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetBordersMessage));
    }
}

