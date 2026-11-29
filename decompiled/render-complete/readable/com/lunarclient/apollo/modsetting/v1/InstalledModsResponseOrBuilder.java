/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.modsetting.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.modsetting.v1.ModGroup;
import com.lunarclient.apollo.modsetting.v1.ModGroupOrBuilder;
import java.util.List;

public interface InstalledModsResponseOrBuilder
extends MessageOrBuilder {
    public ByteString getRequestId();

    public int getPage();

    public int getTotalPages();

    public List<ModGroup> getModGroupsList();

    public ModGroup getModGroups(int var1);

    public int getModGroupsCount();

    public List<? extends ModGroupOrBuilder> getModGroupsOrBuilderList();

    public ModGroupOrBuilder getModGroupsOrBuilder(int var1);
}

