/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.LoadTabLogosResponse;
import java.util.List;

public interface LoadTabLogosResponseOrBuilder
extends MessageOrBuilder {
    public List<LoadTabLogosResponse.TabLogo> getTabLogosList();

    public LoadTabLogosResponse.TabLogo getTabLogos(int var1);

    public int getTabLogosCount();

    public List<? extends LoadTabLogosResponse.TabLogoOrBuilder> getTabLogosOrBuilderList();

    public LoadTabLogosResponse.TabLogoOrBuilder getTabLogosOrBuilder(int var1);
}

