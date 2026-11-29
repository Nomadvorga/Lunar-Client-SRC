/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.Pair;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private static final boolean RCCCOOHIHCHHIOORRRRRHCRCOHCHHH = !com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC;
    private static final boolean HRCCCHCOOICCRICRHIOOCICCCOCCRI = !OCCCRIOCCCOCOHHROCOICRIIHCICIC.RHHRHCIHOHICCRCRRCIOOCIHOCOCII && (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC || COIRICIRIIORIRCORHOHICHOHHHRHO.CROIIORRHHRHRRICHHCIORICHCCHCO && com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.THROW_ON_WRONG_THREAD_BETA.isEnabled() || COIRICIRIIORIRCORHOHICHOHHHRHO.OCOIOIROIRCIHIOOIOCICCCROHIHCR && com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.THROW_ON_WRONG_THREAD_DEV.isEnabled());
    private static final boolean HICIRORRHIRHHRCICHHRORHRCCOCOH = com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC && (!COIRICIRIIORIRCORHOHICHOHHHRHO.CROIIORRHHRHRRICHHCIORICHCCHCO || com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IGNORE_EXTERNAL_THREAD_BETA.isEnabled());
    private static final CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCOIIRIRHOCIICORCHRIICOCCRCRCI = RCCCOOHIHCHHIOORRRRRHCRCOHCHHH ? new com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() : new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    private final ReentrantLock RCCOICOIOCOHIROCIRHRHHRRRIRHRR = new ReentrantLock();
    protected final List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?>> CCICRHHRIORRRIICHIOIOHCIIICOHR = new ArrayList();
    protected final AtomicInteger OOORHRIROCRCCIIROICHOHCHHHHRIH = new AtomicInteger();
    protected final HashMap<Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>, ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>[]> COIRIOOCCIHHHCORHRIRRCRIRRICRR = new HashMap();
    public static final int RCHCCCCOOIHRCIIOICHOROROIRIIOO = 100;

    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Runnable runnable) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, (T oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) -> runnable.run());
    }

    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<T> clazz, Consumer<T> consumer) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, consumer, 100);
    }

    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Runnable runnable, int n) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> runnable.run(), n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<T> clazz, Consumer<T> consumer, int n) {
        if (this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread()) {
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, consumer, n);
            return;
        }
        this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.lock();
        try {
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, consumer, n);
        }
        finally {
            this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.unlock();
        }
    }

    private <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<T> clazz2, Consumer<T> consumer, int n) {
        if (this.OOORHRIROCRCCIIROICHOHCHHHHRIH.get() != 0) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>(true, clazz2, consumer, n));
            return;
        }
        Object[] objectArray = this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.get(clazz2);
        if (objectArray == null || objectArray.length == 0) {
            this.OHICCRROROHOORIOHHOIHIHHIRCOHC(clazz2);
        }
        this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.compute(clazz2, (clazz, iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray) -> {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2 = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO[(iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray == null ? 0 : ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO[])iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray).length) + 1];
            iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2[iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray == null ? 0 : iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray.length] = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n, consumer);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2.length > 1) {
                System.arraycopy(iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray, 0, iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2, 0, ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO[])iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray).length);
                Arrays.sort(iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2, Comparator.comparingInt(iCOIIRIRRICCHHCCHRIHCHIROCOOHO -> -iCOIIRIRRICCHHCCHRIHCHIROCOOHO.priority()));
            }
            return iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2;
        });
    }

    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<T> clazz, Consumer<T> consumer) {
        if (this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread()) {
            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(clazz, consumer);
            return;
        }
        this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.lock();
        try {
            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(clazz, consumer);
        }
        finally {
            this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.unlock();
        }
    }

    private <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Class<T> clazz2, Consumer<T> consumer) {
        if (this.OOORHRIROCRCCIIROICHOHCHHHHRIH.get() != 0) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>(false, clazz2, consumer, 0));
            return;
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2 = this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.computeIfPresent(clazz2, (clazz, iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray) -> {
            ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> arrayList = new ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO>();
            for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO : iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray) {
                if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CCOHOHHOORIICIHOICHORCHOHORHOR() == consumer) continue;
                arrayList.add(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList.toArray(new ICOIIRIRRICCHHCCHRIHCHIROCOOHO[0]);
        });
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2 == null) {
            this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(clazz2);
        }
    }

    protected <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, @Nullable T object, @Nullable Supplier<T> supplier) {
        int n;
        if (object == null && supplier == null || this.CCICRHHRIORRRIICHIOIOHCIIICOHR.isEmpty()) {
            return;
        }
        boolean bl = false;
        int n2 = 0;
        do {
            n = this.CCICRHHRIORRRIICHIOIOHCIIICOHR.size();
            for (int i = n2; i < n; ++i) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CCICRHHRIORRRIICHIOIOHCIIICOHR.get(i);
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICRCIHHHHOICIRCOORHIOOORROO || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORIROOCCIOCOHCHRHIIOCRCRHCHHRH != clazz) continue;
                try {
                    if (object == null) {
                        object = (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)supplier.get();
                        if (object == null) {
                            return;
                        }
                        this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(clazz);
                        bl = true;
                    }
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOIOORHRCIIIOIHRRCOIRIRHICCOCR.accept(object);
                    continue;
                }
                catch (Error | Exception throwable) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, clazz);
                }
            }
        } while (n != (n2 = this.CCICRHHRIORRRIICHIOIOHCIIICOHR.size()));
        if (bl) {
            this.ICCIRIHOICCOORCIHRIHIOCOOROHOI();
        }
    }

    private void OHICCRROROHOORIOHHOIHIHHIRCOHC(Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz) {
        this.COCIOCRRHIIRIROIHICIROOIIHCHIR(clazz).ifPresent(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC::CIICCHIIIRCRICORICCOIIOOCRROHO);
    }

    private void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz) {
        this.COCIOCRRHIIRIROIHICIROOIIHCHIR(clazz).ifPresent(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC::IIIOCRHCCHCOCCICHOHRIHHHHROCCH);
    }

    private Optional<com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> COCIOCRRHIIRIROIHICIROOIIHCHIR(Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz) {
        com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = clazz.getAnnotation(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class);
        if (!com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class.isAssignableFrom(clazz)) {
            if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC != null) {
                throw new RuntimeException("Event " + clazz.getName() + " has a @TriggeredBy annotation, but does not extend DynamicListenerEvent");
            }
            return Optional.empty();
        }
        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC == null) {
            throw new RuntimeException("DynamicListenerEvent must be annotated with @TriggeredBy, " + clazz.getName());
        }
        return Optional.of(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.value()));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Supplier<T> supplier) {
        this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(clazz);
        if (this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread()) {
            return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, supplier);
        }
        this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.lock();
        try {
            T t2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, supplier);
            return t2;
        }
        finally {
            this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.unlock();
        }
    }

    @Nullable
    private <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<T> clazz, Supplier<T> supplier) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.get(clazz);
        com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = null;
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray != null) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)supplier.get();
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
                this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(clazz);
                try {
                    for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> iCOIIRIRRICCHHCCHRIHCHIROCOOHO : iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray) {
                        try {
                            Consumer<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> consumer = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CCOHOHHOORIICIHOICHORCHOHORHOR();
                            consumer.accept(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                        }
                        catch (Throwable throwable) {
                            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, throwable);
                        }
                    }
                }
                catch (Error | Exception throwable) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, clazz);
                }
            } else {
                return null;
            }
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, supplier);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray != null) {
            this.ICCIRIHOICCOORCIHRIHIOCOOROHOI();
        }
        return (T)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Class<T> clazz, Consumer<Consumer<T>> consumer) {
        this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(clazz);
        if (this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread()) {
            this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(clazz, consumer);
        } else {
            this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.lock();
            try {
                this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(clazz, consumer);
            }
            finally {
                this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.unlock();
            }
        }
    }

    private <T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<T> clazz, Consumer<Consumer<T>> consumer) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.get(clazz);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray != null) {
            this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(clazz);
            try {
                consumer.accept(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> {
                    if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
                        for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO : iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray) {
                            try {
                                Consumer<com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> consumer = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CCOHOHHOORIICIHOICHORCHOHORHOR();
                                consumer.accept((com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                            }
                            catch (Throwable throwable) {
                                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>)clazz, throwable);
                            }
                        }
                    }
                });
            }
            catch (Error | Exception throwable) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, clazz);
            }
        }
        if (!this.CCICRHHRIORRRIICHIOIOHCIIICOHR.isEmpty()) {
            consumer.accept(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, null));
        }
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray != null) {
            this.ICCIRIHOICCOORCIHRIHIOCOOROHOI();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public <PRE extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, POST extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<PRE> clazz, Class<POST> clazz2, Function<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Pair<PRE, POST>> function, Runnable runnable) {
        this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(clazz);
        this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(clazz2);
        if (this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread()) {
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, clazz2, function, runnable);
        } else {
            this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.lock();
            try {
                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, clazz2, function, runnable);
            }
            finally {
                this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.unlock();
            }
        }
    }

    private <PRE extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, POST extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<PRE> clazz, Class<POST> clazz2, Function<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Pair<PRE, POST>> function, Runnable runnable) {
        block20: {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.get(clazz);
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2 = this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.get(clazz2);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray != null || iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2 != null) {
                try {
                    Consumer<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> consumer;
                    com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
                    Pair<PRE, POST> pair = function.apply(!this.CCICRHHRIORRRIICHIOIOHCIIICOHR.isEmpty() ? OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BOTH : (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray == null ? OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.POST : (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2 == null ? OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.PRE : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BOTH)));
                    if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray != null) {
                        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)pair.first();
                        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
                            this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(clazz);
                            Object object = iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray;
                            int n = ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>[])object).length;
                            for (int i = 0; i < n; ++i) {
                                ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> iCOIIRIRRICCHHCCHRIHCHIROCOOHO = object[i];
                                try {
                                    consumer = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CCOHOHHOORIICIHOICHORCHOHORHOR();
                                    consumer.accept(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                                    continue;
                                }
                                catch (Throwable throwable) {
                                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, throwable);
                                }
                            }
                            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, null);
                            this.ICCIRIHOICCOORCIHRIHIOCOOROHOI();
                            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC && ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)(object = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)).isCancelled()) {
                                return;
                            }
                        }
                    } else {
                        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)pair.first(), null);
                    }
                    runnable.run();
                    if (iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2 != null) {
                        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)pair.second();
                        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
                            this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(clazz2);
                            for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> iCOIIRIRRICCHHCCHRIHCHIROCOOHO : iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray2) {
                                try {
                                    consumer = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CCOHOHHOORIICIHOICHORCHOHORHOR();
                                    consumer.accept(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                                }
                                catch (Throwable throwable) {
                                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz2, throwable);
                                }
                            }
                            this.ICCIRIHOICCOORCIHRIHIOCOOROHOI();
                        }
                        break block20;
                    }
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz2, (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)pair.second(), null);
                }
                catch (Error | Exception throwable) {
                    if (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC) {
                        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("EventBus [" + String.valueOf(clazz) + "][" + String.valueOf(clazz2) + "]"), new Object[0]);
                        throw throwable;
                    }
                    if (throwable instanceof AbstractMethodError || throwable instanceof IllegalAccessError) {
                        throw throwable;
                    }
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("EventBus [" + String.valueOf(clazz) + "][" + String.valueOf(clazz2) + "]: " + String.valueOf(throwable.getClass()) + ":" + throwable.getMessage()), new Object[0]);
                    throwable.printStackTrace();
                }
            } else if (!this.CCICRHHRIORRRIICHIOIOHCIIICOHR.isEmpty()) {
                Pair<PRE, POST> pair = function.apply(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BOTH);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)pair.first(), null);
                runnable.run();
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz2, (com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)pair.second(), null);
            } else {
                runnable.run();
            }
        }
    }

    protected void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz) {
        this.OOORHRIROCRCCIIROICHOHCHHHHRIH.incrementAndGet();
    }

    protected void ICCIRIHOICCOORCIHRIHIOCOOROHOI() {
        if (this.OOORHRIROCRCCIIROICHOHCHHHHRIH.decrementAndGet() == 0) {
            this.OIHOIRCCRHOIIIRICRRRRCHOHIROOC();
        }
    }

    protected void OIHOIRCCRHOIIIRICRRRRCHOHIROOC() {
        if (this.CCICRHHRIORRRIICHIOIOHCIIICOHR.isEmpty()) {
            return;
        }
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.CCICRHHRIORRRIICHIOIOHCIIICOHR) {
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICRCIHHHHOICIRCOORHIOOORROO) {
                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORIROOCCIOCOHCHRHIIOCRCRHCHHRH, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOIOORHRCIIIOIHRRCOIRIRHICCOCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHHOIRRHRIIRRHOCOHCHRRRIHRHORH);
                continue;
            }
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORIROOCCIOCOHCHRHIIOCRCRHCHHRH, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOIOORHRCIIIOIHRRCOIRIRHICCOCR);
        }
        this.CCICRHHRIORRRIICHIOIOHCIIICOHR.clear();
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.CCICRHHRIORRRIICHIOIOHCIIICOHR.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz, Throwable throwable) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("EventBus [" + String.valueOf(clazz) + "]: " + throwable.getMessage()), new Object[0]);
        com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, "EventBus", !com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC, null);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz) {
        if (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("EventBus [" + String.valueOf(clazz) + "]"), new Object[0]);
            throw throwable;
        }
        if (throwable instanceof AbstractMethodError || throwable instanceof IllegalAccessError) {
            throw throwable;
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("EventBus [" + String.valueOf(clazz) + "]: " + String.valueOf(throwable.getClass()) + ":" + throwable.getMessage()), new Object[0]);
        throwable.printStackTrace();
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Runnable runnable) {
        if (this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread()) {
            runnable.run();
            return;
        }
        this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.lock();
        try {
            runnable.run();
        }
        finally {
            this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.unlock();
        }
    }

    public <T> T CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Supplier<T> supplier) {
        if (this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread()) {
            return supplier.get();
        }
        this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.lock();
        try {
            T t2 = supplier.get();
            return t2;
        }
        finally {
            this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.unlock();
        }
    }

    public boolean OOIHCCRRCOHIIOHCHCCHCHOHIHOOCC() {
        return this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR.isHeldByCurrentThread();
    }

    private void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(Class<? extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz) {
        if (!HRCCCHCOOICCRICRHIOOCICCCOCCRI) {
            return;
        }
        if (com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class.isAssignableFrom(clazz)) {
            return;
        }
        if (!com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().RHOIOHIHROOCRCOOHRHHRHHIOOOOOR()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Event [" + clazz.getSimpleName() + "] was fired on the wrong thread! If this is intentional, make it implement ThreadedEvent"), new Object[0]);
            Thread.dumpStack();
        }
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Generated
    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CHICOCHHHIRRCIRCCRIIHRHRROICOH() {
        return HCOIIRIRHOCIICORCHRIICOCCRCRCI;
    }

    @Generated
    public ReentrantLock ICRCCRROIHIOIRIHORIHIRRRIRHOOH() {
        return this.RCCOICOIOCOHIROCIRHRHHRRRIRHRR;
    }

    static {
    }

    protected static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
    extends Record {
        private final boolean ICCICRCIHHHHOICIRCOORHIOOORROO;
        private final Class<T> ORIROOCCIOCOHCHRHIIOCRCRHCHHRH;
        private final Consumer<T> HOIOORHRCIIIOIHRRCOIRIRHICCOCR;
        private final int RHHOIRRHRIIRRHOCOHCHRRRIHRHORH;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, Class<T> clazz, Consumer<T> consumer, int n) {
            super();
            this.ICCICRCIHHHHOICIRCOORHIOOORROO = bl;
            this.ORIROOCCIOCOHCHRHIIOCRCRHCHHRH = clazz;
            this.HOIOORHRCIIIOIHRRCOIRIRHICCOCR = consumer;
            this.RHHOIRRHRIIRRHOCOHCHRRRIHRHORH = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "register;event;consumer;priority", "ICCICRCIHHHHOICIRCOORHIOOORROO", "ORIROOCCIOCOHCHRHIIOCRCRHCHHRH", "HOIOORHRCIIIOIHRRCOIRIRHICCOCR", "RHHOIRRHRIIRRHOCOHCHRRRIHRHORH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "register;event;consumer;priority", "ICCICRCIHHHHOICIRCOORHIOOORROO", "ORIROOCCIOCOHCHRHIIOCRCRHCHHRH", "HOIOORHRCIIIOIHRRCOIRIRHICCOCR", "RHHOIRRHRIIRRHOCOHCHRRRIHRHORH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "register;event;consumer;priority", "ICCICRCIHHHHOICIRCOORHIOOORROO", "ORIROOCCIOCOHCHRHIIOCRCRHCHHRH", "HOIOORHRCIIIOIHRRCOIRIRHICCOCR", "RHHOIRRHRIIRRHOCOHCHRRRIHRHORH"}, this, object);
        }

        public boolean HOIHHHORRROHCRHICCIRIHCOHOCCCR() {
            return this.ICCICRCIHHHHOICIRCOORHIOOORROO;
        }

        public Class<T> HIIOOOHRHIORIOHCIROICORICICCIH() {
            return this.ORIROOCCIOCOHCHRHIIOCRCRHCHHRH;
        }

        public Consumer<T> CCOHOHHOORIICIHOICHORCHOHORHOR() {
            return this.HOIOORHRCIIIOIHRRCOIRIRHICCOCR;
        }

        public int priority() {
            return this.RHHOIRRHRIIRRHOCOHCHRRRIHRHORH;
        }
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        PRE(true, false),
        POST(false, true),
        BOTH(true, true);

        private final boolean pre;
        private final boolean post;

        public <PRE extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, POST extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> Pair<PRE, POST> wrapEvents(Supplier<PRE> supplier, Supplier<POST> supplier2) {
            if (this == BOTH) {
                return Pair.of((Object)((com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)supplier.get()), (Object)((com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)supplier2.get()));
            }
            return this == PRE ? Pair.of((Object)((com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)supplier.get()), null) : Pair.of(null, (Object)((com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)supplier2.get()));
        }

        @Generated
        public boolean isPre() {
            return this.pre;
        }

        @Generated
        public boolean isPost() {
            return this.post;
        }

        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl, boolean bl2) {
            this.pre = bl;
            this.post = bl2;
        }

        static {
        }
    }
}

