/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.PublicServerColors;
import com.lunarclient.common.v1.PublicServerColorsOrBuilder;
import com.lunarclient.common.v1.PublicServerVersions;
import com.lunarclient.common.v1.PublicServerVersionsOrBuilder;
import com.lunarclient.common.v1.ServerRichStatus;
import com.lunarclient.common.v1.ServerRichStatusOrBuilder;

public interface PublicServerOrBuilder
extends MessageOrBuilder {
    public String getServerMappingsId();

    public ByteString getServerMappingsIdBytes();

    public String getName();

    public ByteString getNameBytes();

    public String getLogoUrl();

    public ByteString getLogoUrlBytes();

    public String getPrimaryAddress();

    public ByteString getPrimaryAddressBytes();

    public boolean hasColors();

    public PublicServerColors getColors();

    public PublicServerColorsOrBuilder getColorsOrBuilder();

    public boolean hasVersions();

    public PublicServerVersions getVersions();

    public PublicServerVersionsOrBuilder getVersionsOrBuilder();

    @Deprecated
    public boolean getSupportsDiscordRichPresence();

    public boolean hasRichStatus();

    public ServerRichStatus getRichStatus();

    public ServerRichStatusOrBuilder getRichStatusOrBuilder();
}

