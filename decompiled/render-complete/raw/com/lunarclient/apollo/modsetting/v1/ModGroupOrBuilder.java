/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.modsetting.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.modsetting.v1.Mod;
import com.lunarclient.apollo.modsetting.v1.ModGroup;
import com.lunarclient.apollo.modsetting.v1.ModOrBuilder;
import java.util.List;

public interface ModGroupOrBuilder
extends MessageOrBuilder {
    public int getTypeValue();

    public ModGroup.Type getType();

    public List<Mod> getModsList();

    public Mod getMods(int var1);

    public int getModsCount();

    public List<? extends ModOrBuilder> getModsOrBuilderList();

    public ModOrBuilder getModsOrBuilder(int var1);
}

