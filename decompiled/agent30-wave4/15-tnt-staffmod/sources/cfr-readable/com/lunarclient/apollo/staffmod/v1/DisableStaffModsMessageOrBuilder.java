/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.staffmod.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.staffmod.v1.StaffMod;
import java.util.List;

public interface DisableStaffModsMessageOrBuilder
extends MessageOrBuilder {
    public List<StaffMod> getStaffModsList();

    public int getStaffModsCount();

    public StaffMod getStaffMods(int var1);

    public List<Integer> getStaffModsValueList();

    public int getStaffModsValue(int var1);
}

