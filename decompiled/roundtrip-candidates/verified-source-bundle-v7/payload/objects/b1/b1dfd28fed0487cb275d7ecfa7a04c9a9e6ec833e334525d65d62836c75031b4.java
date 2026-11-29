/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.ItemStackIcon;
import com.lunarclient.apollo.common.v1.Profile;
import com.lunarclient.apollo.common.v1.ProfileOrBuilder;

public interface ItemStackIconOrBuilder
extends MessageOrBuilder {
    public boolean hasItemId();

    public int getItemId();

    public boolean hasItemName();

    public String getItemName();

    public ByteString getItemNameBytes();

    public int getCustomModelData();

    public boolean hasProfile();

    public Profile getProfile();

    public ProfileOrBuilder getProfileOrBuilder();

    public ItemStackIcon.ItemCase getItemCase();
}

