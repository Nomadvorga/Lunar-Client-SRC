/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMaps
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.ints.IntArraySet
 *  it.unimi.dsi.fastutil.ints.IntConsumer
 *  it.unimi.dsi.fastutil.ints.IntIterator
 *  it.unimi.dsi.fastutil.ints.IntPredicate
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMaps
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC;

import com.google.common.collect.Iterators;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.util.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntConsumer;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntPredicate;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends CRIHCRIRROOHHOHCCHOCIICHHIRRHR,
Iterable<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?>> {
    public COCIOCRRHIIRIROIHICIROOIIHCHIR IHOOCOICRCHRHHIIRHHHOOOIROOOIR();

    public IntSet HIIHOIRROICRHOROIHOHROOOHIRCOH();

    public Collection<?> values();

    @Override
    default public boolean RCORHCHCCORHIOICHIHCOOHHHOOHHH(RHRIIIOICIOOICOHOIHHIIRORHORIR<?> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        return this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(rHRIIIOICIOOICOHOIHHIIRORHORIR) != null;
    }

    @Nullable
    public <T> T get(int var1);

    @Override
    @Nullable
    default public <T> T HRHHIHCRCCIORIOOIIHROOIIRHIOHH(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        return this.get(rHRIIIOICIOOICOHOIHHIIRORHORIR.getId());
    }

    @Nullable
    default public <T> ICOIIRIRRICCHHCCHRIHCHIROCOOHO<T> OCIRCIICHCCHIORIIRIHIOROROCOOI(int n) {
        T t2 = this.get(n);
        return t2 != null ? new ICOIIRIRRICCHHCCHRIHCHIROCOOHO<T>(n, t2) : null;
    }

    @Override
    @NotNull
    default public <T> T ORRHOCCIOCCOHRHRRCRHRCROROCIOI(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        T t2 = this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(rHRIIIOICIOOICOHOIHHIIRORHORIR);
        if (t2 == null) {
            throw new RuntimeException("Trait \"" + this.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OICOHIHIOROHRIRIIHCHOCOHHCCHOH(rHRIIIOICIOOICOHOIHHIIRORHORIR.getId()) + "\" hasn't been set!");
        }
        return t2;
    }

    @Override
    @NotNull
    default public Iterator<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?>> iterator() {
        return Iterators.transform((Iterator)this.HIIHOIRROICRHOROIHOHROOOHIRCOH().iterator(), n -> Objects.requireNonNull(this.OCIRCIICHCCHIORIIRIHIOROROCOOI((int)n)));
    }

    default public Stream<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?>> stream() {
        return StreamSupport.stream(Spliterators.spliterator(this.iterator(), (long)this.size(), 1345), false);
    }

    default public int size() {
        return this.HIIHOIRROICRHOROIHOHROOOHIRCOH().size();
    }

    default public boolean isEmpty() {
        return this.size() == 0;
    }

    default public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final IntPredicate intPredicate) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(){

            @Override
            @Nullable
            public <T> T get(int n) {
                return intPredicate.test(n) ? (T)HRIIORRRCCIIHRRIOHOHHIHROCIOHI.this.get(n) : null;
            }

            @Override
            public COCIOCRRHIIRIROIHICIROOIIHCHIR IHOOCOICRCHRHHIIRHHHOOOIROOOIR() {
                return HRIIORRRCCIIHRRIOHOHHIHROCIOHI.this.IHOOCOICRCHRHHIIRHHHOOOIROOOIR();
            }

            @Override
            public IntSet HIIHOIRROICRHOROIHOHROOOHIRCOH() {
                IntArraySet intArraySet = new IntArraySet();
                IntIterator intIterator = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.this.HIIHOIRROICRHOROIHOHROOOHIRCOH().iterator();
                while (intIterator.hasNext()) {
                    int n = (Integer)intIterator.next();
                    if (!intPredicate.test(n)) continue;
                    intArraySet.add(n);
                }
                return intArraySet;
            }

            @Override
            public Collection<?> values() {
                ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?> iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
                ArrayList arrayList = new ArrayList();
                Iterator<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?>> iterator = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.this.iterator();
                if (iterator.hasNext() && intPredicate.test((iCOIIRIRRICCHHCCHRIHCHIROCOOHO = iterator.next()).type())) {
                    arrayList.add(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.value());
                }
                return arrayList;
            }
        };
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR, int n, IntPredicate intPredicate, IntConsumer intConsumer, boolean bl, boolean bl2, int n2) {
        Map<CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int[]> map = cOCIOCRRHIIRIROIHICIROOIIHCHIR.CRCORIHCIRCIIOOOHHCCOOCRRCOIOO(n);
        if (map != null) {
            block7: for (Map.Entry<CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int[]> entry : map.entrySet()) {
                switch (entry.getKey()) {
                    case CONFLICTS: {
                        for (int n3 : entry.getValue()) {
                            if (!intPredicate.test(n3)) continue;
                            throw new COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n), cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n3));
                        }
                        continue block7;
                    }
                    case REQUIRES: {
                        if (!bl && bl2 && (n2 == -1 || n != n2)) break;
                        for (int n3 : entry.getValue()) {
                            if (intPredicate.test(n3)) continue;
                            throw new COIRICIRIIORIRCORHOHICHOHHHRHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n), cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n3));
                        }
                        continue block7;
                    }
                    case REMOVE: {
                        if (!bl && !bl2) break;
                        for (int n3 : entry.getValue()) {
                            intConsumer.accept(n3);
                        }
                        break;
                    }
                }
            }
        }
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR, Int2ObjectMap<?> int2ObjectMap) {
        IntIterator intIterator = new IntArraySet(int2ObjectMap.keySet()).iterator();
        while (intIterator.hasNext()) {
            int n = (Integer)intIterator.next();
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cOCIOCRRHIIRIROIHICIROOIIHCHIR, n, arg_0 -> int2ObjectMap.containsKey(arg_0), arg_0 -> int2ObjectMap.remove(arg_0), true, true, -1);
        }
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHCHCRIHIOORCICIIICRRHRCICROOO() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    public static class com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final Int2ObjectMap<Supplier<?>> RICOCHOHCCRCRRIIHCIHCOIIRHCIOH = new Int2ObjectOpenHashMap();

        public <T> com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR, @Nullable Supplier<T> supplier) {
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(rHRIIIOICIOOICOHOIHHIIRORHORIR, supplier);
            return this;
        }

        public <T> com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR, RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI<T> rHRCHOOIIHCRHHHOIOHIHRIIIOOCHI) {
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(rHRIIIOICIOOICOHOIHHIIRORHORIR, rHRCHOOIIHCRHHHOIOHIHRIIIOOCHI::build);
            return this;
        }

        public <T, B extends RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI<T>> com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T, B> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Consumer<B> consumer) {
            B b = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRICHRIIHCCHRRRIRCCCIHCHCRIRO();
            consumer.accept(b);
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, () -> b.build());
            return this;
        }

        <T> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RHRIIIOICIOOICOHOIHHIIRORHORIR<T> rHRIIIOICIOOICOHOIHHIIRORHORIR, @Nullable Supplier<?> supplier) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(rHRIIIOICIOOICOHOIHHIIRORHORIR.getId(), supplier);
        }

        <T> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, @Nullable Supplier<?> supplier) {
            if (supplier != null) {
                this.RICOCHOHCCRCRRIIHCIHCOIIRHCIOH.put(n, supplier);
            } else {
                this.RICOCHOHCCRCRRIIHCIHCOIIRHCIOH.remove(n);
            }
        }

        public com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?> iCOIIRIRRICCHHCCHRIHCHIROCOOHO : hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
                this.RICOCHOHCCRCRRIIHCIHCOIIRHCIOH.put(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.type(), iCOIIRIRRICCHHCCHRIHCHIROCOOHO::value);
            }
            return this;
        }

        public com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
            for (Reference2ObjectMap.Entry entry : Reference2ObjectMaps.fastIterable(cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHCRHHIIOIROOCHCRIRIHICHOOOIOI)) {
                ((Optional)entry.getValue()).ifPresent(object -> this.RICOCHOHCCRCRRIIHCIHCOIIRHCIOH.put(((RHRIIIOICIOOICOHOIHHIIRORHORIR)entry.getKey()).getId(), () -> object));
            }
            return this;
        }

        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR) {
            Int2ObjectMap<Object> int2ObjectMap = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cOCIOCRRHIIRIROIHICIROOIIHCHIR);
            Int2ObjectMap int2ObjectMap2 = int2ObjectMap.isEmpty() ? Int2ObjectMaps.emptyMap() : (int2ObjectMap.size() < 8 ? new Int2ObjectArrayMap(int2ObjectMap) : new Int2ObjectOpenHashMap(int2ObjectMap));
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cOCIOCRRHIIRIROIHICIROOIIHCHIR, (Int2ObjectMap<Object>)int2ObjectMap2);
        }

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR) {
            Int2ObjectMap<Object> int2ObjectMap = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cOCIOCRRHIIRIROIHICIROOIIHCHIR);
            Int2ObjectArrayMap int2ObjectArrayMap = int2ObjectMap.isEmpty() ? new Int2ObjectArrayMap(2) : (int2ObjectMap.size() < 8 ? new Int2ObjectArrayMap(int2ObjectMap) : new Int2ObjectOpenHashMap(int2ObjectMap));
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cOCIOCRRHIIRIROIHICIROOIIHCHIR, (Int2ObjectMap<Object>)int2ObjectArrayMap);
        }

        private Int2ObjectMap<Object> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR) {
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cOCIOCRRHIIRIROIHICIROOIIHCHIR, this.RICOCHOHCCRCRRIIHCIHCOIIRHCIOH);
            Int2ObjectArrayMap int2ObjectArrayMap = new Int2ObjectArrayMap(this.RICOCHOHCCRCRRIIHCIHCOIIRHCIOH.size());
            for (Int2ObjectMap.Entry entry : this.RICOCHOHCCRCRRIIHCIHCOIIRHCIOH.int2ObjectEntrySet()) {
                int2ObjectArrayMap.put(entry.getIntKey(), ((Supplier)entry.getValue()).get());
            }
            return int2ObjectArrayMap;
        }

        @Generated
        private com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
        extends Record
        implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
            private final COCIOCRRHIIRIROIHICIROOIIHCHIR ROCCHHRROCICRHOORHORCROHICRRRO;
            private final Int2ObjectMap<Object> CHOOOOHOHIIORCOOIIICHROCRCIOHR;

            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR, Int2ObjectMap<Object> int2ObjectMap) {
                super();
                this.ROCCHHRROCICRHOORHORCROHICRRRO = cOCIOCRRHIIRIROIHICIROOIIHCHIR;
                this.CHOOOOHOHIIORCOOIIICHROCRCIOHR = int2ObjectMap;
            }

            @Override
            @Nullable
            public <T> T get(int n) {
                return (T)this.CHOOOOHOHIIORCOOIIICHROCRCIOHR.get(n);
            }

            @Override
            public boolean RCORHCHCCORHIOICHIHCOOHHHOOHHH(RHRIIIOICIOOICOHOIHHIIRORHORIR<?> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
                return this.CHOOOOHOHIIORCOOIIICHROCRCIOHR.containsKey(rHRIIIOICIOOICOHOIHHIIRORHORIR.getId());
            }

            @Override
            public IntSet HIIHOIRROICRHOROIHOHROOOHIRCOH() {
                return this.CHOOOOHOHIIORCOOIIICHROCRCIOHR.keySet();
            }

            @Override
            public Collection<?> values() {
                return this.CHOOOOHOHIIORCOOIIICHROCRCIOHR.values();
            }

            @Override
            @NotNull
            public Iterator<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?>> iterator() {
                return Iterators.transform((Iterator)Int2ObjectMaps.fastIterator(this.CHOOOOHOHIIORCOOIIICHROCRCIOHR), ICOIIRIRRICCHHCCHRIHCHIROCOOHO::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
            }

            @Override
            public int size() {
                return this.CHOOOOHOHIIORCOOIIICHROCRCIOHR.size();
            }

            @Override
            @NotNull
            public String toString() {
                return this.CHOOOOHOHIIORCOOIIICHROCRCIOHR.toString();
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "registry;map", "ROCCHHRROCICRHOORHORCROHICRRRO", "CHOOOOHOHIIORCOOIIICHROCRCIOHR"}, this);
            }

            @Override
            public final boolean equals(Object object) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "registry;map", "ROCCHHRROCICRHOORHORCROHICRRRO", "CHOOOOHOHIIORCOOIIICHROCRCIOHR"}, this, object);
            }

            @Override
            public COCIOCRRHIIRIROIHICIROOIIHCHIR IHOOCOICRCHRHHIIRHHHOOOIROOOIR() {
                return this.ROCCHHRROCICRHOORHORCROHICRRRO;
            }

            public Int2ObjectMap<Object> RCOICCROCOOCRCRRHRORRHOCHCOCIC() {
                return this.CHOOOOHOHIIORCOOIIICHROCRCIOHR;
            }
        }
    }
}

