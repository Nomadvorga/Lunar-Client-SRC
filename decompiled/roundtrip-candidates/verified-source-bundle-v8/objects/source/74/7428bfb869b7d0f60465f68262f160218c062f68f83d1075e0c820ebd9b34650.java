/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private static final MethodHandles.Lookup CIOHHHCRCIHCHHCHOOHOCIIHOROOCI = MethodHandles.lookup();
    private static final ClassValue<Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>> HCHICOCHOCRCOIORCIIIOHCRORRCRC = new ClassValue<Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>>(){

        protected Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HHHIHHHCCHIORIOORIHOICHOORCOOR(Class<?> clazz) {
            ConcurrentHashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> concurrentHashMap = new ConcurrentHashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(clazz).forEach(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> concurrentHashMap.put(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRCOOIROOHCIICIIIHRHIRICCCOOC, (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO));
            return concurrentHashMap;
        }

        @Override
        protected /* synthetic */ Object computeValue(Class clazz) {
            return this.HHHIHHHCCHIORIOORIHOICHOORCOOR(clazz);
        }
    };
    private final Map<String, Object> OIIRROCHIOHHOOIHCCIOHHCCOIIOHO = new ConcurrentHashMap<String, Object>();
    @Nullable
    private JsonObject ORHCCRROIROOHOCICORICRHHHIOOIC = null;
    private boolean dirty = false;
    private boolean ICHCHRIOOCOCHRHOIORRRHRRRHICRO = false;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public <T> void OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, T[] TArray) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, Arrays.asList(TArray));
    }

    public <T> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, Collection<T> collection) {
        LinkedHashSet<Object> linkedHashSet = new LinkedHashSet<Object>();
        boolean bl = false;
        for (T t2 : collection) {
            Object object;
            if (t2 instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)t2;
                object = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            } else if (t2 instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)t2;
                object = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIHORHCRHIIHROHCIHIIIICCRIOORI();
            } else if (t2 instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
                HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)t2;
                object = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
            } else if (t2 instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
                OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)t2;
                object = oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide();
            } else {
                object = t2 == null || t2 instanceof Boolean || t2 instanceof CharSequence || t2 instanceof Number || t2 instanceof JsonElement ? t2 : this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(t2, string).ORHCIRRHIIIOHOCOOIOIRORIOCCICR(t2);
            }
            bl |= object instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
            linkedHashSet.add(object);
        }
        this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(string, bl ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(linkedHashSet) : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(linkedHashSet));
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string2, @Nullable Object object) {
        Object object3;
        if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
            object3 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        } else if (object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
            object3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIHORHCRHIIHROHCIHIIIICCRIOORI();
        } else if (object instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)object;
            object3 = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(hRIIORRRCCIIHRRIOHOHHIHROCIOHI);
        } else if (object instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)object;
            object3 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide();
        } else {
            object3 = object == null || object instanceof Boolean || object instanceof CharSequence || object instanceof Number || object instanceof JsonElement ? object : this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(object, string2).ORHCIRRHIIIOHOCOOIOIRORIOCCICR(object);
        }
        if (object3 instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            this.ICHCHRIOOCOCHRHOIORRRHRRRHICRO = true;
        }
        this.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO.compute(string2, (string, object2) -> {
            boolean bl;
            boolean bl2 = bl = object2 == null;
            if (bl && object3 == null) {
                return null;
            }
            if (bl || !object2.equals(object3)) {
                this.dirty = true;
            }
            return object3;
        });
    }

    @Override
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        if (this.ICHCHRIOOCOCHRHOIORRRHRRRHICRO && !this.dirty) {
            this.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO.forEach((string, object) -> {
                if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
                    this.dirty |= cRRRHIIOROHIIOHRHHHRHOHIHCROHC.dirty;
                } else if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRHOORHHHHOHCCCHORHCICHIIHHCII();
                }
            });
        }
        if (this.dirty) {
            this.RHCRCCORHHOCHOHHHIROIRRCIIOIOI();
        }
        return this.ORHCCRROIROOHOCICORICRHHHIOOIC;
    }

    private void RHCRCCORHHOCHOHHHIROIRRCIIOIOI() {
        this.dirty = false;
        if (this.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO.isEmpty()) {
            this.ORHCCRROIROOHOCICORICRHHHIOOIC = null;
            return;
        }
        this.ORHCCRROIROOHOCICORICRHHHIOOIC = new JsonObject();
        this.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO.forEach((string, object) -> this.ORHCCRROIROOHOCICORICRHHHIOOIC.add((String)string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(object)));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.ICHCHRIOOCOCHRHOIORRRHRRRHICRO |= cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICHCHRIOOCOCHRHOIORRRHRRRHICRO;
        this.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO.putAll(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO);
        this.dirty = true;
    }

    public void RRHICHRIRRRCORIIIOICHIOIROCCRO(String string, Object object) {
        Object object2 = this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(object, string).ORHCIRRHIIIOHOCOOIOIRORIOCCICR(object);
        if (object2 instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object2;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            return;
        }
        throw new IllegalStateException(string + " is not a ComposingJsonDataProvider");
    }

    public void clear() {
        this.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO.clear();
        this.dirty = true;
    }

    public static JsonElement CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Object object) {
        if (object instanceof JsonElement) {
            JsonElement jsonElement = (JsonElement)object;
            return jsonElement;
        }
        if (object instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)object;
            return oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide();
        }
        if (object instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)object;
            return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.IRHOORHHHHOHCCCHORHCICHIIHHCII();
        }
        return COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJsonTree(object);
    }

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Object object, String string) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = HCHICOCHOCRCOIORCIIIOHCRORRCRC.get(object.getClass()).get(string);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }
        throw new IllegalStateException("No data provider with that name assigned");
    }

    private static Set<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(Class<?> clazz) {
        return Arrays.stream(clazz.getMethods()).filter(method -> method.isAnnotationPresent(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class)).map(method -> com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)method.getAnnotation(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class), (Object)method)).map(CRRRHIIOROHIIOHRHHHRHOHIHCROHC::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC).map(CRRRHIIOROHIIOHRHHHRHOHIHCROHC::CRRRHIIOROHIIOHRHHHRHOHIHCROHC).collect(Collectors.toSet());
    }

    private static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, CallSite> iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        try {
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI).value(), ((CallSite)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO).getTarget().invokeExact());
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    private static com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, CallSite> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, Method> iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        try {
            MethodHandle methodHandle = CIOHHHCRCIHCHHCHOOHOCIIHOROOCI.unreflect((Method)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHICRCORCHCHIIHHOROIORIRRCIIO);
            return com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHRHOHHOORHCHOOHICRRHRRCICCRI), (Object)LambdaMetafactory.metafactory(CIOHHHCRCIHCHHCHOOHOCIIHOROOCI, "apply", MethodType.methodType(Function.class), MethodType.methodType(Object.class, Object.class), methodHandle, methodHandle.type()));
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    @Generated
    public Map<String, Object> CHOOHRRIHIROCCRHCHORHROOIIRCOI() {
        return this.OIIRROCHIOHHOOIHCCIOHHCCOIIOHO;
    }

    static {
    }

    public static interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
    OOOIOHCCCRHHIIRHHIORRIOIRORICO {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI();

        @Override
        @Nullable
        default public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
            if (this.OIHORHCRHIIHROHCIHIIIICCRIOORI() == null) {
                return null;
            }
            return this.OIHORHCRHIIHROHCIHIIIICCRIOORI().IRHOORHHHHOHCCCHORHCICHIIHHCII();
        }

        @Override
        default public JsonElement provide() {
            if (this.OIHORHCRHIIHROHCIHIIIICCRIOORI() == null) {
                return null;
            }
            return this.OIHORHCRHIIHROHCIHIIIICCRIOORI().IRHOORHHHHOHCCCHORHCICHIIHHCII();
        }
    }

    private static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        private final String HRRCOOIROOHCIICIIIHRHIRICCCOOC;
        private final Function<Object, Object> IORRICOHOORIIOCCHIIOROCCICRCCI;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, Function<Object, Object> function) {
            super();
            this.HRRCOOIROOHCIICIIIHRHIRICCCOOC = string;
            this.IORRICOHOORIIOCCHIIOROCCICRCCI = function;
        }

        Object ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Object object) {
            return this.IORRICOHOORIIOCCHIIOROCCICRCCI.apply(object);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "name;function", "HRRCOOIROOHCIICIIIHRHIRICCCOOC", "IORRICOHOORIIOCCHIIOROCCICRCCI"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "name;function", "HRRCOOIROOHCIICIIIHRHIRICCCOOC", "IORRICOHOORIIOCCHIIOROCCICRCCI"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "name;function", "HRRCOOIROOHCIICIIIHRHIRICCCOOC", "IORRICOHOORIIOCCHIIOROCCICRCCI"}, this, object);
        }

        public String name() {
            return this.HRRCOOIROOHCIICIIIHRHIRICCCOOC;
        }

        public Function<Object, Object> HRHORIOHCICCORIOOICRICIOHCCOII() {
            return this.IORRICOHOORIIOCCHIIOROCCICRCCI;
        }
    }

    protected class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        private final HRIIORRRCCIIHRRIOHOHHIHROCIOHI HCOHCCIHHICCOROOHOCOCRHIROCHIO;
        private JsonElement HROOHCHICIORROOIRIHOICRHIHRIRH;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            super();
            this.HROOHCHICIORROOIRIHOICRHIHRIRH = null;
            this.HCOHCCIHHICCOROOHOCOCRHIROCHIO = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        }

        @Override
        @Nullable
        public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
            boolean bl = this.HROOHCHICIORROOIRIHOICRHIHRIRH == null;
            JsonElement jsonElement = this.HCOHCCIHHICCOROOHOCOCRHIROCHIO.IRHOORHHHHOHCCCHORHCICHIIHHCII();
            if (bl && jsonElement == null) {
                return null;
            }
            if (bl || !this.HROOHCHICIORROOIRIHOICRHIHRIRH.equals(jsonElement)) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.this.dirty = true;
            }
            this.HROOHCHICIORROOIRIHOICRHIHRIRH = jsonElement;
            return jsonElement;
        }
    }
}

