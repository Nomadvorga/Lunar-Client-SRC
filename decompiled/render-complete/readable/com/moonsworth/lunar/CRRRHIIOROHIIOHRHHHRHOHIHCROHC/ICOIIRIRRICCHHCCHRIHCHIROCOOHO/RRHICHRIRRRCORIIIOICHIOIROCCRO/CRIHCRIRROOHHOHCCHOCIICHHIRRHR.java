/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Optional;

public interface CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    public InputStream bridge$getInputStream(HHHIHHHCCHIORIOORIHOICHOORCOOR var1);

    default public boolean bridge$hasPath(String string) {
        return false;
    }

    public String bridge$getPackName();

    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getDescription() {
        return null;
    }

    default public Optional<BufferedImage> bridge$getPackImage() {
        return Optional.empty();
    }

    default public void bridge$close() {
    }
}

