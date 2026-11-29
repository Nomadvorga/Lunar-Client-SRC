/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.util.function.LongConsumer;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public String bridge$serverIP();

    public void bridge$setPingToServer(long var1);

    public long bridge$getPingToServer();

    public String getLunarServer();

    public String bridge$getServerName();

    public void setLunarServer(String var1);

    public String bridge$getBase64Icon();

    public void bridge$setPingCallback(LongConsumer var1);

    public LongConsumer bridge$getPingCallback();

    public void bridge$disableResourcePack();

    public boolean bridge$wasPinnedClicked();

    public void bridge$setPinnedClicked(boolean var1);

    public boolean bridge$isPinned();

    public void bridge$setIsPinned(boolean var1);

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$init(String var1);
}

