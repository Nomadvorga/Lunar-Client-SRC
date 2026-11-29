/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.cooldown;

import com.lunarclient.apollo.cooldown.v1.CooldownStyle;
import com.lunarclient.apollo.cooldown.v1.DisplayCooldownMessage;
import com.lunarclient.apollo.cooldown.v1.RemoveCooldownMessage;
import com.lunarclient.apollo.cooldown.v1.ResetCooldownsMessage;
import com.lunarclient.apollo.module.cooldown.Cooldown;
import com.lunarclient.apollo.module.cooldown.CooldownModule;
import com.lunarclient.apollo.module.cooldown.CooldownStyle;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.awt.Color;
import lombok.NonNull;

public final class CooldownModuleImpl
extends CooldownModule {
    public CooldownModuleImpl() {
        super();
    }

    @Override
    public void displayCooldown(@NonNull Recipients recipients2, @NonNull Cooldown cooldown) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (cooldown == null) {
            throw new NullPointerException("cooldown is marked non-null but is null");
        }
        DisplayCooldownMessage.Builder builder = DisplayCooldownMessage.newBuilder().setName(cooldown.getName()).setDuration(NetworkTypes.toProtobuf(cooldown.getDuration())).setIcon(NetworkTypes.toProtobuf(cooldown.getIcon()));
        CooldownStyle cooldownStyle = cooldown.getStyle();
        if (cooldownStyle != null) {
            builder.setStyle(this.toProtobuf(cooldownStyle));
        }
        DisplayCooldownMessage displayCooldownMessage = builder.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayCooldownMessage));
    }

    @Override
    public void removeCooldown(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("cooldownName is marked non-null but is null");
        }
        RemoveCooldownMessage removeCooldownMessage = RemoveCooldownMessage.newBuilder().setName(string).com_lunarclient_apollo_cooldown_v1_RemoveCooldownMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeCooldownMessage));
    }

    @Override
    public void removeCooldown(@NonNull Recipients recipients, @NonNull Cooldown cooldown) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (cooldown == null) {
            throw new NullPointerException("cooldown is marked non-null but is null");
        }
        this.removeCooldown(recipients, cooldown.getName());
    }

    @Override
    public void resetCooldowns(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetCooldownsMessage resetCooldownsMessage = ResetCooldownsMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetCooldownsMessage));
    }

    private com.lunarclient.apollo.cooldown.v1.CooldownStyle toProtobuf(CooldownStyle cooldownStyle) {
        Color color;
        Color color2;
        Color color3;
        CooldownStyle.Builder builder = com.lunarclient.apollo.cooldown.v1.CooldownStyle.newBuilder();
        Color color4 = cooldownStyle.getCircleStartColor();
        if (color4 != null) {
            builder.setCircleStartColor(NetworkTypes.toProtobuf(color4));
        }
        if ((color3 = cooldownStyle.getCircleEndColor()) != null) {
            builder.setCircleEndColor(NetworkTypes.toProtobuf(color3));
        }
        if ((color2 = cooldownStyle.getCircleEdgeColor()) != null) {
            builder.setCircleEdgeColor(NetworkTypes.toProtobuf(color2));
        }
        if ((color = cooldownStyle.getTextColor()) != null) {
            builder.setTextColor(NetworkTypes.toProtobuf(color));
        }
        return builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle_build();
    }
}

