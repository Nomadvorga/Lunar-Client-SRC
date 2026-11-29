/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.Optional;

public interface CRIHCRIRROOHHOHCCHOCIICHHIRRHR
extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
    public int bridge$getPageCount();

    public int bridge$getCurrentPage();

    public String bridge$getPageContents(int var1);

    @Override
    default public Optional<String> IOCCCCHCCRCROCHROIRCHCHHHRIOHC() {
        return Optional.of("Book");
    }
}

