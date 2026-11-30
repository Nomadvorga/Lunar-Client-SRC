/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH;

import com.google.common.collect.Sets;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Supplier;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private static Set<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COROHCIICICRRHCRRCOOOCCIRICIHI = null;
    private final Set<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IIOIRCCORRIHCHCICCRCRHOCCIOIOR = Sets.newSetFromMap(new IdentityHashMap());
    private final Runnable RHOOIOIIICOHOOCCCORCCRHRIHIORC;

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Runnable runnable) {
        super();
        this.RHOOIOIIICOHOOCCCORCCRHRIHIORC = runnable;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (COROHCIICICRRHCRRCOOOCCIRICIHI == null) {
            return;
        }
        if (!CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOIHCCRRCOHIIOHCHCCHCHOHIHOOCC()) {
            return;
        }
        COROHCIICICRRHCRRCOOOCCIRICIHI.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CICIOCIOOCROCIORCRHOHHRRIOOHHI(Runnable runnable) {
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(runnable);
    }

    public <T> T CCHCCRIHHCROOCROOIHHOOORCOOHIO(Supplier<T> supplier) {
        return (T)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(() -> {
            Set set;
            COROHCIICICRRHCRRCOOOCCIRICIHI = set = Sets.newSetFromMap(new IdentityHashMap());
            Object t2 = supplier.get();
            COROHCIICICRRHCRRCOOOCCIRICIHI = null;
            Iterator<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> iterator = this.IIOIRCCORRIHCHCICCRCRHOCCIOIOR.iterator();
            while (iterator.hasNext()) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = iterator.next();
                if (set.contains(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORROHCOIIRHIHRRRICICIHOOCIOIRO(this.RHOOIOIIICOHOOCCCORCCRHRIHIORC);
                iterator.remove();
            }
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : set) {
                if (!this.IIOIRCCORRIHCHCICCRCRHOCCIOIOR.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CORCRIRHROCICICHRHCIRCIHRHCIIO(this.RHOOIOIIICOHOOCCCORCCRHRIHIORC);
            }
            return t2;
        });
    }

    static {
    }
}

