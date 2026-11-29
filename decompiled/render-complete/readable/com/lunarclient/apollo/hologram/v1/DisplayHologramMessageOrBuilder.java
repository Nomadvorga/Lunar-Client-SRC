/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.hologram.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import java.util.List;

public interface DisplayHologramMessageOrBuilder
extends MessageOrBuilder {
    public String getId();

    public ByteString getIdBytes();

    public boolean hasLocation();

    public Location getLocation();

    public LocationOrBuilder getLocationOrBuilder();

    @Deprecated
    public List<Component> getLinesList();

    @Deprecated
    public Component getLines(int var1);

    @Deprecated
    public int getLinesCount();

    @Deprecated
    public List<? extends ComponentOrBuilder> getLinesOrBuilderList();

    @Deprecated
    public ComponentOrBuilder getLinesOrBuilder(int var1);

    public boolean getShowThroughWalls();

    public boolean getShowShadow();

    public boolean getShowBackground();

    public List<String> getAdventureJsonLinesList();

    public int getAdventureJsonLinesCount();

    public String getAdventureJsonLines(int var1);

    public ByteString getAdventureJsonLinesBytes(int var1);
}

