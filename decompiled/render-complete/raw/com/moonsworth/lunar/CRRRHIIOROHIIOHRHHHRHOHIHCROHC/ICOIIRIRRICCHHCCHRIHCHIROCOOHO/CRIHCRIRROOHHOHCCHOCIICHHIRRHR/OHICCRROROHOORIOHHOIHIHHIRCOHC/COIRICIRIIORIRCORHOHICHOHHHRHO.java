/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.jetbrains.annotations.Nullable;

public interface COIRICIRIIORIRCORHOHICHOHHHRHO {
    public String bridge$getName();

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=15)
    default public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getContents() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8, max=14)
    default public void bridge$setShouldAlwaysAnimate(boolean bl) {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8, max=14)
    default public boolean bridge$shouldAlwaysAnimate() {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    default public HRIIORRRCCIIHRRIOHOHHIHROCIOHI bridge$wrap(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @Nullable
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getSourceImage();

    public void bridge$setSourceImage(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final int[] OHRHRORHIORRHHCRORCORIHIOIHCOH;
        private final int RHRORICOIHIRRRRRHCCCCRROORICHI;
        private final int ORCIHICCCCOIORCICCOCOCOICHICCR;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int[] nArray, int n, int n2) {
            super();
            this.OHRHRORHIORRHHCRORCORIHIOIHCOH = nArray;
            this.RHRORICOIHIRRRRRHCCCCRROORICHI = n;
            this.ORCIHICCCCOIORCICCOCOCOICHICCR = n2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "pixels;width;height", "OHRHRORHIORRHHCRORCORIHIOIHCOH", "RHRORICOIHIRRRRRHCCCCRROORICHI", "ORCIHICCCCOIORCICCOCOCOICHICCR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "pixels;width;height", "OHRHRORHIORRHHCRORCORIHIOIHCOH", "RHRORICOIHIRRRRRHCCCCRROORICHI", "ORCIHICCCCOIORCICCOCOCOICHICCR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "pixels;width;height", "OHRHRORHIORRHHCRORCORIHIOIHCOH", "RHRORICOIHIRRRRRHCCCCRROORICHI", "ORCIHICCCCOIORCICCOCOCOICHICCR"}, this, object);
        }

        public int[] IORRHHCRCRICHHOCHRCOCIOIHHRHOR() {
            return this.OHRHRORHIORRHHCRORCORIHIOIHCOH;
        }

        public int IHICCIOHICICOHCCRIOIIRCHIROICR() {
            return this.RHRORICOIHIRRRRRHCCCCRROORICHI;
        }

        public int HRIORROCHCICHCHCIRHRIRHCCCCOII() {
            return this.ORCIHICCCCOIORCICCOCOCOICHICCR;
        }
    }
}

