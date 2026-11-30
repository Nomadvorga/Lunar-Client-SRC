/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.AbstractIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.objects.ObjectIntPair
 */
package com.moonsworth.lunar.client.util;

import com.google.common.collect.AbstractIterator;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIntPair;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    @Nullable
    public static HRIOHIIRHHRHHCRORHHIIIICCRRICC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC, int n, int n2, Predicate<HRIOHIIRHHRHHCRORHHIIIICCRRICC> predicate) {
        HRIOHIIRHHRHHCRORHHIIIICCRRICC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(0, 0, 0);
        int n3 = 0;
        while (n3 <= n) {
            for (int i = 0; i < n2; ++i) {
                int n4 = 0;
                while (n4 <= i) {
                    int n5;
                    int n6 = n5 = n4 < i && n4 > -i ? i : 0;
                    while (n5 <= i) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hRIOHIIRHHRHHCRORHHIIIICCRRICC, n4, n3 - 1, n5);
                        if (predicate.test(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
                            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIRROIHRIIHRCHRRIHICROHHOCHIOH();
                        }
                        n5 = n5 > 0 ? -n5 : 1 - n5;
                    }
                    n4 = n4 > 0 ? -n4 : 1 - n4;
                }
            }
            n3 = n3 > 0 ? -n3 : 1 - n3;
        }
        return null;
    }

    public static HRIOHIIRHHRHHCRORHHIIIICCRRICC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC, int n, int n2, Predicate<HRIOHIIRHHRHHCRORHHIIIICCRRICC> predicate) {
        LinkedList<HRIOHIIRHHRHHCRORHHIIIICCRRICC> linkedList = new LinkedList<HRIOHIIRHHRHHCRORHHIIIICCRRICC>();
        linkedList.add(hRIOHIIRHHRHHCRORHHIIIICCRRICC);
        while (!linkedList.isEmpty()) {
            HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC2 = (HRIOHIIRHHRHHCRORHHIIIICCRRICC)linkedList.poll();
            if (predicate.test(hRIOHIIRHHRHHCRORHHIIIICCRRICC2)) {
                return hRIOHIIRHHRHHCRORHHIIIICCRRICC2;
            }
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
                int n3 = hRIOHIIRHHRHHCRORHHIIIICCRRICC2.bridge$getX() + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOffsetX();
                int n4 = hRIOHIIRHHRHHCRORHHIIIICCRRICC2.bridge$getY() + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOffsetY();
                int n5 = hRIOHIIRHHRHHCRORHHIIIICCRRICC2.bridge$getZ() + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getOffsetX();
                if (Math.abs(n3 - hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX()) > n2 || Math.abs(n4 - hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX()) > n || Math.abs(n5 - hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX()) > n2) continue;
                linkedList.add(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n3, n4, n5));
            }
        }
        return null;
    }

    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2, int n, int n2, Predicate<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> predicate, BiConsumer<CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Consumer<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>> biConsumer) {
        ArrayDeque<ObjectIntPair> arrayDeque = new ArrayDeque<ObjectIntPair>();
        LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
        arrayDeque.add(ObjectIntPair.of((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC2, (int)0));
        int n3 = 0;
        while (!arrayDeque.isEmpty()) {
            ObjectIntPair objectIntPair = (ObjectIntPair)arrayDeque.poll();
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC3 = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)objectIntPair.key();
            int n4 = objectIntPair.valueInt();
            if (!longOpenHashSet.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC3.bridge$asLong()) || n4 >= n || !predicate.test(cRRRHIIOROHIIOHRHHHRHOHIHCROHC3)) continue;
            if (++n3 >= n2) {
                return n3;
            }
            biConsumer.accept(cRRRHIIOROHIIOHRHHHRHOHIHCROHC3, cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> arrayDeque.add(ObjectIntPair.of((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC, (int)(n4 + 1))));
        }
        return n3;
    }

    public static Iterable<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final Random random, final int n, final int n2, final int n3, final int n4, int n5, int n6, int n7) {
        final int n8 = n5 - n2 + 1;
        final int n9 = n6 - n3 + 1;
        final int n10 = n7 - n4 + 1;
        return () -> new AbstractIterator<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>(){
            final HRIOHIIRHHRHHCRORHHIIIICCRRICC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHRICRRROOICHRCCCOCIIOIHHHIIIR;
            int counter;
            {
                super();
                this.IHRICRRROOICHRCCCOCIIOIHHHIIIR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(0, 0, 0);
                this.counter = n;
            }

            protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC OHRCHRIHHOOIIHOOHRICIROIRRRIII() {
                if (this.counter <= 0) {
                    return (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)this.endOfData();
                }
                this.IHRICRRROOICHRCCCOCIIOIHHHIIIR.bridge$setPos(n2 + random.nextInt(n8), n3 + random.nextInt(n9), n4 + random.nextInt(n10));
                --this.counter;
                return this.IHRICRRROOICHRCCCOCIIOIHHHIIIR.RIRROIHRIIHRCHRRIHICROHHOCHIOH();
            }

            protected /* synthetic */ Object computeNext() {
                return this.OHRCHRIHHOOIIHOOHRICIROIRRRIII();
            }
        };
    }
}

