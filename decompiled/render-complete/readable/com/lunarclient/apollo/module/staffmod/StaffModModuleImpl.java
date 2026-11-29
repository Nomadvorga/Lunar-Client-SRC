/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.staffmod;

import com.lunarclient.apollo.module.staffmod.StaffMod;
import com.lunarclient.apollo.module.staffmod.StaffModModule;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.staffmod.v1.DisableStaffModsMessage;
import com.lunarclient.apollo.staffmod.v1.EnableStaffModsMessage;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class StaffModModuleImpl
extends StaffModModule {
    private final Set<com.lunarclient.apollo.staffmod.v1.StaffMod> staffMods = Arrays.stream(StaffMod.values()).map(this::toProtobuf).collect(Collectors.toSet());
    private final EnableStaffModsMessage enableAllStaffModsMessage = EnableStaffModsMessage.newBuilder().addAllStaffMods(this.staffMods).com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_build();
    private final DisableStaffModsMessage disableAllStaffModsMessage = DisableStaffModsMessage.newBuilder().addAllStaffMods(this.staffMods).com_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_build();

    public StaffModModuleImpl() {
        super();
    }

    @Override
    public void enableStaffMods(@NonNull Recipients recipients2, @NonNull List<StaffMod> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("mods is marked non-null but is null");
        }
        Set set = list.stream().map(this::toProtobuf).collect(Collectors.toSet());
        EnableStaffModsMessage enableStaffModsMessage = EnableStaffModsMessage.newBuilder().addAllStaffMods(set).com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(enableStaffModsMessage));
    }

    @Override
    public void disableStaffMods(@NonNull Recipients recipients2, @NonNull List<StaffMod> list) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("mods is marked non-null but is null");
        }
        Set set = list.stream().map(this::toProtobuf).collect(Collectors.toSet());
        DisableStaffModsMessage disableStaffModsMessage = DisableStaffModsMessage.newBuilder().addAllStaffMods(set).com_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(disableStaffModsMessage));
    }

    @Override
    public void enableAllStaffMods(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(this.enableAllStaffModsMessage));
    }

    @Override
    public void disableAllStaffMods(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(this.disableAllStaffModsMessage));
    }

    private com.lunarclient.apollo.staffmod.v1.StaffMod toProtobuf(StaffMod staffMod) {
        return com.lunarclient.apollo.staffmod.v1.StaffMod.forNumber(staffMod.ordinal() + 1);
    }
}

