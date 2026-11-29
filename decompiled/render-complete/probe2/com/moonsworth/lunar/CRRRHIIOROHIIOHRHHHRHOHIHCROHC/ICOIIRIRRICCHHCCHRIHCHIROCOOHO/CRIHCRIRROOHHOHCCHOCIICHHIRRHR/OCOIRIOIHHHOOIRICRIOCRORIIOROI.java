/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.MediaType
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.common.net.MediaType;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.File;
import java.util.concurrent.CompletableFuture;

public interface OCOIRIOIHHHOOIRICRIOCRORIIOROI
extends CRHICOOOCRHRIIHHOHHCRHICHIHROC {
    default public void bridge$setImageFound(boolean bl) {
    }

    public File bridge$getFile();

    public CompletableFuture<OOOIOHCCCRHHIIRHHIORRIOIRORICO> bridge$requestContent();

    public void setMimeType(MediaType var1);
}

