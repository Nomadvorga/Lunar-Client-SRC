/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.ServerRichStatus;

public interface ServerRichStatusOrBuilder
extends MessageOrBuilder {
    public int getSourceValue();

    public ServerRichStatus.Source getSource();

    public String getGameName();

    public ByteString getGameNameBytes();

    public String getGameVariantName();

    public ByteString getGameVariantNameBytes();

    public String getGameState();

    public ByteString getGameStateBytes();

    public String getPlayerState();

    public ByteString getPlayerStateBytes();

    public String getMapName();

    public ByteString getMapNameBytes();

    public String getSubServer();

    public ByteString getSubServerBytes();

    public int getTeamCurrentSize();

    public int getTeamMaxSize();
}

