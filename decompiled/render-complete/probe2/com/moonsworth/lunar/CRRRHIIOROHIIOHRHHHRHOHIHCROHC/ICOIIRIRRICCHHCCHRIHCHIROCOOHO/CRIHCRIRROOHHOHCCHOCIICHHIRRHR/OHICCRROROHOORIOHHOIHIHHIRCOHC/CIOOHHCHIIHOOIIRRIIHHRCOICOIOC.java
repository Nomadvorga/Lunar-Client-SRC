/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.awt.image.BufferedImage;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    @NotNull
    private final BufferedImage image;

    @Override
    public int bridge$getWidth() {
        return this.image.getWidth();
    }

    @Override
    public int bridge$getHeight() {
        return this.image.getHeight();
    }

    @Override
    public boolean OHICCRROROHOORIOHHOIHIHHIRCOHC(int n, int n2) {
        return (this.image.getRGB(n, n2) & 0xFF000000) != 0;
    }

    @Override
    public boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(int n, int n2) {
        return (this.image.getRGB(n, n2) & 0xFF000000) == -16777216;
    }

    @Override
    public void close() {
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull BufferedImage bufferedImage) {
        super();
        if (bufferedImage == null) {
            throw new NullPointerException("image is marked non-null but is null");
        }
        this.image = bufferedImage;
    }
}

