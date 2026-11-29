/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.CaseFormat
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.common.base.CaseFormat;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lunarclient.apollo.module.modsetting.ModSettingModule;
import com.lunarclient.dfu.serialization.Codec;
import com.lunarclient.dfu.serialization.DataResult;
import com.lunarclient.dfu.serialization.JsonOps;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import lombok.Generated;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

public abstract class HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
OOOIOHCCCRHHIIRHHIORRIOIRORICO,
com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC,
CRRRHIIOROHIIOHRHHHRHOHIHCROHC<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, T>,
com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
CRIHCRIRROOHHOHCCHOCIICHHIRRHR,
Cloneable {
    private final static Map<Runnable, Consumer<?>> IICIORRCCCOOHIRRRCHIOIICOCORHO = new WeakHashMap();
    @RRRHHRIRCHOHIRORRCRCHIROOHCHRO
    private final String HCCCHHCOIOIOHORCICOORRORHRCIHI;
    private String CIICIRHOHHOIRHOHIHRRIIRIIOHIRH;
    @NotNull
    private final Codec<T> RIHRIOOHHOHHIRIOCHHCRCORRHHORO;
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HHIIOOCRCROOOHOOORRHCIICCOHOIC;
    private List<Consumer<T>> CORRHCRCRORCCOIORIROCIIOOCRCIR = new com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Consumer<T>>(0);
    private T defaultValue;
    private T value;
    @NotNull
    private com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> OCIOORORHRHHRCCRIOCCHIHRRICICI;
    @Nullable
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> HCIHIIIOIIIROCCIHOCHCHCOCICRIR = null;
    private boolean OHHOOCHRCCHIIHHICIIHICIOICRCRH;
    private boolean HROCHHHOIIRHCHIIRHCRCCORRORCCH;
    protected Set<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIRCOICOORRHOCICCCRHROORCIRRHH;
    private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCORCIOOOCRICOCCHRICIRIRIOOICC;
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCCRCORRIIRCCCHCORIOOCHCOCCIOR;

    protected HHIICHROIRHHCIRCIIOCOOHICCRIOC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, @NotNull Codec<T> codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, T t2) {
        super();
        this.HCCCHHCOIOIOHORCICOORRORHRCIHI = string;
        this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO = codec;
        this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        this.defaultValue = t2;
        this.value = this.defaultValue;
        this.OCIOORORHRHHRCCRIOCCHIHRRICICI = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, List.of(), null);
    }

    public HHIICHROIRHHCIRCIIOCOOHICCRIOC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, @NotNull Codec<T> codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, T t2, BooleanSupplier booleanSupplier) {
        super();
        this.HCCCHHCOIOIOHORCICOORRORHRCIHI = string;
        this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO = codec;
        this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        this.defaultValue = t2;
        this.value = this.defaultValue;
        this.OCIOORORHRHHRCCRIOCCHIHRRICICI = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, List.of(), booleanSupplier);
    }

    @MustBeInvokedByOverriders
    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
    }

    public T IHORCIOIOOHIHRRIIHHCRIOOHOHROO() {
        return this.value;
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(BooleanSupplier booleanSupplier) {
        this.OCIOORORHRHHRCCRIOCCHIHRRICICI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(booleanSupplier);
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S COCRHOOHOCCIIRORRHHCRCHOHHCHCI(Consumer<T> consumer) {
        this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(consumer);
        try {
            consumer.accept(this.value);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return (S)this;
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S HRIOHIIRHHRHHCRORHHIIIICCRRICC(Consumer<T> consumer) {
        this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(consumer);
        return (S)this;
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(Runnable runnable) {
        this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(object -> runnable.run());
        return (S)this;
    }

    @Override
    public void CORCRIRHROCICICHRHCIRCIHRHCIIO(Runnable runnable) {
        Consumer<Object> consumer = object -> runnable.run();
        IICIORRCCCOOHIRRRCHIOIICOCORHO.put(runnable, consumer);
        this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(consumer);
    }

    @Override
    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Runnable runnable) {
        this.CORRHCRCRORCCOIORIROCIIOOCRCIR.remove(IICIORRCCCOOHIRRRCHIOIICOCORHO.remove(runnable));
    }

    public void HHOROIOROHOCRHCRCCCHORRCIORIRI(Consumer consumer) {
        this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(consumer);
        for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC : this.getChildren()) {
            hHIICHROIRHHCIRCIIOCOOHICCRIOC.HHOROIOROHOCRHCRCCCHORRCIORIRI(consumer);
        }
    }

    public String HOOHCOIOHIORRRICRIIRHRHOCCCIOI() {
        if (this.CIICIRHOHHOIRHOHIHRRIIRIIOHIRH == null) {
            this.CIICIRHOHHOIRHOHIHRRIIRIIOHIRH = CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_HYPHEN, this.getId());
        }
        return this.CIICIRHOHHOIRHOHIHRRIIRIIOHIRH;
    }

    public abstract void RROROORHOCIHOHRICIOICCHICCRORH(String var1);

    public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(T t2) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(t2, false);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T t2, boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = !Objects.equals(this.value, t2);
        if (bl || bl2) {
            this.value = t2;
            if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null || this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().isEmpty()) {
                this.ROOCCOCIHOOIHIIICCIOORRHCHHHIC();
                if (bl2) {
                    this.RRIRRIHICRHRRHORRCIRIRRCRHHROR(t2);
                }
            }
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null && !OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC()) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(this);
            }
        }
    }

    private void RRIRRIHICRHRRHORRCIRIRRCRHHROR(T t2) {
        if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC() == null) {
            return;
        }
        try {
            com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().CCIOHICRRROIHRRIIRCIHCRCHCOIRI();
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(ModSettingModule.class).ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> ((com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC).HOICCRHOIRIRIIHCOOHCIHIOHHHOHR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, t2));
            }
        }
        catch (Throwable throwable) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Apollo", (Object)"Apollo broadcast failed", throwable);
        }
    }

    protected void ROOCCOCIHOOIHIIICCIOORRHCHHHIC() {
        this.CORRHCRCRORCCOIORIROCIIOOCRCIR.forEach(consumer -> consumer.accept(this.value));
    }

    public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(T t2) {
        if (!Objects.equals(this.value, t2)) {
            this.value = t2;
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(this);
            }
        }
    }

    public void COIRICIRIIORIRCORHOHICHOHHHRHO(Object object) {
        if (object instanceof HHIICHROIRHHCIRCIIOCOOHICCRIOC) {
            HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC = (HHIICHROIRHHCIRCIIOCOOHICCRIOC)object;
            object = hHIICHROIRHHCIRCIIOCOOHICCRIOC.get();
        }
        if (object.getClass().isInstance(this.value)) {
            this.value = object;
        }
    }

    public void RHRIIIOICIOOICOHOIHHIIRORHORIR(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        Class<?> clazz;
        Object obj = hHIICHROIRHHCIRCIIOCOOHICCRIOC.get();
        if (obj == null) {
            throw new IllegalArgumentException("Can't set value to null!");
        }
        if (this.value == null) {
            throw new IllegalArgumentException("Can't copy into a null option!");
        }
        Class<?> clazz2 = this.value.getClass();
        if (!Objects.equals(clazz2, clazz = obj.getClass())) {
            String string = String.format("Can't set '%s %s' option value, expected %s, got %s from '%s %s'", this.getId(), this.getClass().getName(), clazz2, clazz, hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId(), hHIICHROIRHHCIRCIIOCOOHICCRIOC.getClass().getName());
            throw new IllegalArgumentException(string);
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(obj, false);
    }

    @Override
    @Nullable
    public com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRHHORRHICRCCCHRCRHRCRIROIRCHH() {
        return this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null ? null : this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IRHHORRHICRCCCHRCRHRCRIROIRCHH();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Predicate<@Nullable String> predicate, T t2) {
        if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null) {
            this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        }
        this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(predicate, t2);
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, @Nullable String string) {
        if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR != null && this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.test(string)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC, com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_CRITERIA, this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IOCRIHHICHOCRCRCCHORCICCCCHICI());
        }
    }

    public void COIRICIRIIORIRCORHOHICHOHHHRHO(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR != null && this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IRHHORRHICRCCCHRCRHRCRIROIRCHH() == com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_CRITERIA) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC, com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_CRITERIA, (T)null);
        }
    }

    @Override
    public Optional<T> IHOORRIHIRHRHOIOOOICHRCOIHIIRH() {
        return this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null ? Optional.empty() : this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IHOORRIHIRHRHOIOOOICHRCOIHIIRH();
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, @Nullable T t2) {
        if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null) {
            if (t2 == null) {
                return false;
            }
            this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        }
        T t3 = this.get();
        if (t2 == null) {
            if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.RRHHRIICRHOCIRRHCCCRIHRICHOIOR()) {
                this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR = null;
            }
        } else {
            this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, t2);
        }
        Object t4 = this.get();
        this.RRIRRIHICRHRRHORRCIRIRRCRHHROR(t4);
        if (t3 != t4) {
            this.CORRHCRCRORCCOIORIROCIIOOCRCIR.forEach(consumer -> consumer.accept(t4));
            return true;
        }
        return false;
    }

    @com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HOCIRIHOICOCRRIRHCRCCHCOHCRHHH=CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DYNAMICLISTENER_ISENABLED)
    public T get() {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
        return this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null ? this.value : this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().orElse(this.value);
    }

    public boolean isHidden() {
        return this.OCIOORORHRHHRCCRIOCCHIHRRICICI.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(this);
    }

    @VisibleForTesting
    public boolean RIRCHOHHRCORHIRHHCORCRHHHIHROR(boolean bl) {
        return this.OCIOORORHRHHRCCRIOCCHIHRRICICI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, bl);
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        JsonObject jsonObject2;
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LinkedList::new, null);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        LinkedList linkedList = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.build();
        JsonObject jsonObject3 = jsonObject2 = linkedList == null ? jsonObject : new JsonObject();
        if (!Objects.equals(this.value, this.getDefaultValue())) {
            this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO.encodeStart(JsonOps.INSTANCE, (JsonElement)this.value).ifError(error -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((DataResult.Error<?>)error, false)).ifSuccess(jsonElement -> {
                if (linkedList == null) {
                    if (jsonElement instanceof JsonObject) {
                        JsonObject jsonObject2 = (JsonObject)jsonElement;
                        if (!jsonObject2.isEmpty()) {
                            jsonObject2.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, jsonObject2);
                        }
                    } else if (jsonElement instanceof JsonArray) {
                        JsonArray jsonArray = (JsonArray)jsonElement;
                        if (!jsonArray.isEmpty()) {
                            jsonObject2.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, jsonArray);
                        }
                    } else if (!jsonElement.isJsonNull()) {
                        jsonObject2.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, (JsonElement)jsonElement);
                    }
                } else {
                    jsonObject2.add("value", (JsonElement)jsonElement);
                }
            });
        } else if (linkedList == null) {
            jsonObject2.remove(this.HCCCHHCOIOIOHORCICOORRORHRCIHI);
        }
        if (linkedList != null) {
            for (HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC : linkedList) {
                hHIICHROIRHHCIRCIIOCOOHICCRIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject2);
            }
            if (!jsonObject2.isEmpty()) {
                jsonObject.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, jsonObject2);
            }
        }
    }

    @Override
    public void load(JsonObject jsonObject) {
        if (!jsonObject.has(this.HCCCHHCOIOIOHORCICOORRORHRCIHI) || jsonObject.get(this.HCCCHHCOIOIOHORCICOORRORHRCIHI).isJsonNull()) {
            this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.getDefaultValue());
            return;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LinkedList::new, null);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        LinkedList linkedList = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.build();
        JsonElement jsonElement = jsonObject.get(this.HCCCHHCOIOIOHORCICOORRORHRCIHI);
        if (linkedList == null || !jsonElement.isJsonObject()) {
            this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO.parse(JsonOps.INSTANCE, jsonElement).ifError(error -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((DataResult.Error<?>)error, true)).ifSuccess(this::RCOOHCHOIROIOIOHIOHIHIOOIRHOOR);
        } else {
            String string;
            JsonObject jsonObject2 = jsonElement.getAsJsonObject();
            if (jsonObject2.has(string = "value") && !jsonObject2.get(string).isJsonNull()) {
                this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO.parse(JsonOps.INSTANCE, jsonObject2.get(string)).ifError(error -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((DataResult.Error<?>)error, true)).ifSuccess(this::RCOOHCHOIROIOIOHIOHIHIOOIRHOOR);
            }
            for (HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC : linkedList) {
                hHIICHROIRHHCIRCIIOCOOHICCRIOC.load(jsonObject2);
            }
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DataResult.Error<?> error, boolean bl) {
        if (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SENTRY_OPTION_PARSING.isEnabled()) {
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new IOException((bl ? "Error loading option " : "Error saving option ") + String.valueOf(this) + ": " + String.valueOf(error)), bl ? "Option Load" : "Option Save");
        } else {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)((bl ? "Error loading option " : "Error saving option ") + String.valueOf(this) + ": " + String.valueOf(error)), new Object[0]);
        }
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, boolean bl) {
        try {
            this.load(jsonObject);
        }
        finally {
            if (bl) {
                this.ROOCCOCIHOOIHIIICCIOORRHCHHHIC();
            }
        }
    }

    public void reset() {
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.getDefaultValue());
    }

    public boolean isDefault() {
        return Objects.equals(this.value, this.getDefaultValue());
    }

    public abstract HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    @Override
    public String getLanguagePath() {
        return "settings";
    }

    public String getName() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, new Object[0]);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI hRCICCIHHCRCROOIHHCIIHRHOIHOOI) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hRCICCIHHCRCROOIHHCIIHRHOIHOOI, null);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI hRCICCIHHCRCROOIHHCIIHRHOIHOOI, String string) {
        com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hRCICCIHHCRCROOIHHCIIHRHOIHOOI, string, this.provide());
    }

    @Override
    public JsonElement provide() {
        Object object;
        String string;
        String string2;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.HCCCHHCOIOIOHORCICOORRORHRCIHI);
        jsonObject.addProperty("name", this.getName());
        jsonObject.addProperty("type", this.HHIIOOCRCROOOHOOORRHCIICCOHOIC.getId());
        jsonObject.add("value", this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(this.value));
        jsonObject.add("default", this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(this.defaultValue));
        jsonObject.addProperty("isDefault", this.isDefault());
        jsonObject.addProperty("isHidden", this.RIRCHOHHRCORHIRHHCORCRHHHIHROR(false));
        if (this.RCORCIOOOCRICOCCHRICIRIRIOOICC != null) {
            jsonObject.addProperty("icon", this.RCORCIOOOCRICOCCHRICIRIRIOOICC.ordinal());
        }
        if (!(string2 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(string = this.HCCCHHCOIOIOHORCICOORRORHRCIHI + "Description", new Object[0])).equals(string)) {
            jsonObject.addProperty("description", string2);
        }
        JsonArray jsonArray = new JsonArray(this.getChildren().size());
        for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> object2 : this.getChildren()) {
            jsonArray.add(object2.provide());
        }
        jsonObject.add("children", jsonArray);
        if (this.CIRCOICOORRHOCICCCRHROORCIRRHH != null && !this.CIRCOICOORRHOCICCCRHROORCIRRHH.isEmpty()) {
            object = new JsonArray(this.CIRCOICOORRHOCICCCRHROORCIRRHH.size());
            for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.CIRCOICOORRHOCICCCRHROORCIRRHH) {
                ((JsonArray)object).add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.id);
            }
            jsonObject.add("badges", (JsonElement)object);
        } else {
            jsonObject.add("badges", new JsonArray());
        }
        if (this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR != null) {
            object = new JsonObject();
            if (this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR.icon() != null) {
                ((JsonObject)object).addProperty("icon", this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR.icon().ordinal());
            }
            ((JsonObject)object).addProperty("text", this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR.text());
            jsonObject.add("actionButton", (JsonElement)object);
        }
        return jsonObject;
    }

    protected JsonPrimitive RCOROIRCCIOOIOHIOICHOHIHCRIRRO(T t2) {
        if (t2 == null) {
            return new JsonPrimitive("null");
        }
        Class<?> clazz = t2.getClass();
        if (clazz == String.class) {
            return new JsonPrimitive((String)t2);
        }
        if (clazz == Boolean.class) {
            return new JsonPrimitive((Boolean)t2);
        }
        if (clazz == Integer.class) {
            return new JsonPrimitive((Integer)t2);
        }
        if (clazz == Float.class) {
            return new JsonPrimitive((Float)t2);
        }
        if (clazz == Double.class) {
            return new JsonPrimitive((Double)t2);
        }
        return new JsonPrimitive(t2.toString());
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        return this.provide();
    }

    public HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> IOOROROCOIIIHHHIIRCORRHRORORRO() {
        try {
            HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC = (HHIICHROIRHHCIRCIIOCOOHICCRIOC)super.clone();
            hHIICHROIRHHCIRCIIOCOOHICCRIOC.CORRHCRCRORCCOIORIROCIIOOCRCIR = new com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Consumer<T>>();
            return hHIICHROIRHHCIRCIIOCOOHICCRIOC;
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new AssertionError();
        }
    }

    @NotNull
    public com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> ROHHOORCORICROIRIRIORRRRCIHRRR() {
        return this.OCIOORORHRHHRCCRIOCCHIHRRICICI;
    }

    public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> getChildren() {
        return this.OCIOORORHRHHRCCRIOCCHIHRRICICI.getChildren();
    }

    protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (this.CIRCOICOORRHOCICCCRHROORCIRRHH == null) {
            this.CIRCOICOORRHOCICCCRHROORCIRRHH = new HashSet<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        }
        return this.CIRCOICOORRHOCICCCRHROORCIRRHH.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OCOCRRORIHIROOHORHOCOIIOOOHIHI() {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ADVANCED);
        return (S)this;
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        return (S)this;
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (this.HHIIOOCRCROOOHOOORRHCIICCOHOIC != CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CATEGORY && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getType() != CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.STROKE) {
            throw new IllegalArgumentException("Option icons must be of type 'stroke'");
        }
        this.RCORCIOOOCRICOCCHRICIRIRIOOICC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        return (S)this;
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        return (S)this;
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S HIORHHOIOHCCIOCRRCCRRIHOOHICCR() {
        this.HROCHHHOIIRHCHIIRHCRCCORRORCCH = true;
        return (S)this;
    }

    public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, Runnable runnable) {
        this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, string, runnable);
        return (S)this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RORCRHOOIRHCCICRRHIHRHOOOOOCIO() {
        return this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR;
    }

    public String toString() {
        String string = this.getClass().getTypeName();
        return string.substring(string.lastIndexOf(".") + 1) + "[" + this.HCCCHHCOIOIOHORCICOORRORHRCIHI + "]";
    }

    @Generated
    public String getId() {
        return this.HCCCHHCOIOIOHORCICOORRORHRCIHI;
    }

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OHCICROCHOCICHCHCHIOCHCHHHRCRR() {
        return this.HHIIOOCRCROOOHOOORRHCIICCOHOIC;
    }

    @Generated
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Generated
    public List<Consumer<T>> IOIOROOCOHOOHCOHCIHHRIIHHHCHHH() {
        return this.CORRHCRCRORCCOIORIROCIIOOCRCIR;
    }

    @Generated
    public T getDefaultValue() {
        return this.defaultValue;
    }

    @Generated
    public void RRIIHIRHRCOROIRHHIRRIROHCOCRRH(T t2) {
        this.defaultValue = t2;
    }

    @Generated
    protected T getValue() {
        return this.value;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            throw new NullPointerException("node is marked non-null but is null");
        }
        this.OCIOORORHRHHRCCRIOCCHIHRRICICI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public boolean HCHHIHHHCORCORRRCCHROCCIIRIRCH() {
        return this.OHHOOCHRCCHIIHHICIIHICIOICRCRH;
    }

    @Generated
    public void ICRHICRHRIOHRORRIHIIHOIIROIOHC(boolean bl) {
        this.OHHOOCHRCCHIIHHICIIHICIOICRCRH = bl;
    }

    @Generated
    public boolean OOCCOOOHIOORRRIICRHCIHCRHOCOHC() {
        return this.HROCHHHOIIRHCHIIRHCRCCORRORCCH;
    }

    public Object clone() {
        return this.IOOROROCOIIIHHHIIRCORRHRORORRO();
    }

    @Override
    public void CCIHRCIHIIRIRCCRORROORHRRRICCC(Object object) {
        this.COIRICIRIIORIRCORHOHICHOHHHRHO((HHIICHROIRHHCIRCIIOCOOHICCRIOC)object);
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Object object, @Nullable String string) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((HHIICHROIRHHCIRCIIOCOOHICCRIOC)object, string);
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, @Nullable Object object2) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((HHIICHROIRHHCIRCIIOCOOHICCRIOC)object, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, object2);
    }

    static {
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCIHHHCRHHCOOIORRIHORCHRCRIIIH;
        private final String OOOCCHHCRROIHRIHOOHCIRIHOIICIH;
        private final Runnable OOOCCHIHIOOIHHHCIRROORCCIHCCII;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, Runnable runnable) {
            super();
            this.RCIHHHCRHHCOOIORRIHORCHRCRIIIH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            this.OOOCCHHCRROIHRIHOOHCIRIHOIICIH = string;
            this.OOOCCHIHIOOIHHHCIRROORCCIHCCII = runnable;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "icon;text;onClick", "RCIHHHCRHHCOOIORRIHORCHRCRIIIH", "OOOCCHHCRROIHRIHOOHCIRIHOIICIH", "OOOCCHIHIOOIHHHCIRROORCCIHCCII"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "icon;text;onClick", "RCIHHHCRHHCOOIORRIHORCHRCRIIIH", "OOOCCHHCRROIHRIHOOHCIRIHOIICIH", "OOOCCHIHIOOIHHHCIRROORCCIHCCII"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "icon;text;onClick", "RCIHHHCRHHCOOIORRIHORCHRCRIIIH", "OOOCCHHCRROIHRIHOOHCIRIHOIICIH", "OOOCCHIHIOOIHHHCIRROORCCIHCCII"}, this, object);
        }

        public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC icon() {
            return this.RCIHHHCRHHCOOIORRIHORCHRCRIIIH;
        }

        public String text() {
            return this.OOOCCHHCRROIHRIHOOHCIRIHOIICIH;
        }

        public Runnable RIRORHHORICRCRHRIHOICRHCHHHCRC() {
            return this.OOOCCHIHIOOIHHHCIRROORCCIHCCII;
        }
    }
}

