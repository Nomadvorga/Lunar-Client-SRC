/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import java.util.Optional;
import java.util.function.BiConsumer;

public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI {
    @Override
    default public Optional<String> IOCCCCHCCRCROCHROIRCHCHHHRIOHC() {
        return Optional.of("Yes No");
    }

    default public BiConsumer<Boolean, Integer> bridge$getYesNoCallback() {
        return (bl, n) -> {};
    }

    default public int bridge$getParentButtonClickedId() {
        return 0;
    }
}

