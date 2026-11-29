/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COIRICIRIIORIRCORHOHICHOHHHRHO;
import it.unimi.dsi.fastutil.Pair;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.EnumMap;
import java.util.Optional;

public interface HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    default public Optional<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI> bridge$getBuffer(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        return Optional.empty();
    }

    default public void bridge$renderUnbatchableAfter(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO, Runnable runnable) {
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$setupRenderState();
        runnable.run();
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$clearRenderState();
    }

    default public void bridge$renderSortedBatchable(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO, Runnable runnable) {
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$setupRenderState();
        runnable.run();
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$clearRenderState();
    }

    default public void bridge$contributeWeightedOrderings(EnumMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Object2IntMap<Pair<COIRICIRIIORIRCORHOHICHOHHHRHO, COIRICIRIIORIRCORHOHICHOHHHRHO>>> enumMap) {
    }
}

