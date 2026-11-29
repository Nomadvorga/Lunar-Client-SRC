/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.AdvancedResourceLocationIcon;
import com.lunarclient.apollo.common.v1.AdvancedResourceLocationIconOrBuilder;
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.ItemStackIcon;
import com.lunarclient.apollo.common.v1.ItemStackIconOrBuilder;
import com.lunarclient.apollo.common.v1.ResourceLocationIcon;
import com.lunarclient.apollo.common.v1.ResourceLocationIconOrBuilder;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationIcon;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationIconOrBuilder;

public interface IconOrBuilder
extends MessageOrBuilder {
    public boolean hasItemStack();

    public ItemStackIcon getItemStack();

    public ItemStackIconOrBuilder getItemStackOrBuilder();

    public boolean hasSimpleResourceLocation();

    public SimpleResourceLocationIcon getSimpleResourceLocation();

    public SimpleResourceLocationIconOrBuilder getSimpleResourceLocationOrBuilder();

    public boolean hasAdvancedResourceLocation();

    public AdvancedResourceLocationIcon getAdvancedResourceLocation();

    public AdvancedResourceLocationIconOrBuilder getAdvancedResourceLocationOrBuilder();

    public boolean hasResourceLocation();

    public ResourceLocationIcon getResourceLocation();

    public ResourceLocationIconOrBuilder getResourceLocationOrBuilder();

    public Icon.ContentsCase getContentsCase();
}

