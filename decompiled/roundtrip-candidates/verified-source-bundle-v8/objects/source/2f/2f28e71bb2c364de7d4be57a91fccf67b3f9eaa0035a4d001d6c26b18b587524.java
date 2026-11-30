/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.TestOnly;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    private final List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> RCOHRCOIRIOIRICCCOCIHHIOCRCCHI;
    private final List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> HIIHROOHIOIHHOIIHOIOORRIICHOOI = new ArrayList();
    @Nullable
    private BooleanSupplier IIHROOCCCCHCIHCCCOOCIHICIRROHI = null;
    private boolean HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
    private boolean IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>[] hHIICHROIRHHCIRCIIOCOOHICCRIOCArray) {
        super();
        this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI = new LinkedList(List.of(hHIICHROIRHHCIRCIIOCOOHICCRIOCArray));
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> ... hHIICHROIRHHCIRCIIOCOOHICCRIOCArray) {
        this.HIIHROOHIOIHHOIIHOIOORRIICHOOI.addAll(Arrays.asList(hHIICHROIRHHCIRCIIOCOOHICCRIOCArray));
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(@NotNull BooleanSupplier booleanSupplier) {
        if (this.IIHROOCCCCHCIHCCCOOCIHICIRROHI == null) {
            this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = booleanSupplier;
        } else {
            BooleanSupplier booleanSupplier2 = this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
            this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = () -> booleanSupplier2.getAsBoolean() || booleanSupplier.getAsBoolean();
        }
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROHRORIOICHORHHHCRCIIRRHCCCOIR(@NotNull BooleanSupplier booleanSupplier) {
        if (booleanSupplier.getAsBoolean()) {
            this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
        }
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOOIOCIHRHIHCRRORICHHOIIRHOCRR(boolean bl) {
        this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO = bl;
        return this;
    }

    @Override
    @TestOnly
    public void CIOOHROCRROCCORRIOOORORRCIRIOH(boolean bl) {
        this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR |= bl;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(int ... nArray) {
        for (int n : nArray) {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION != n) continue;
            return this;
        }
        this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(int ... nArray) {
        for (int n : nArray) {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION != n) continue;
            this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
            break;
        }
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CORCRIRHROCICICHRHCIRCIHRHCIIO(String ... stringArray) {
        for (String string : stringArray) {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.hasModule(string)) continue;
            this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
            break;
        }
        return this;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORROHCOIIRHIHRRRICICIHOOCIOIRO(String ... stringArray) {
        for (String string : stringArray) {
            if (!OCCCRIOCCCOCOHHROCOICRIIHCICIC.hasModule(string)) continue;
            this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
            break;
        }
        return this;
    }

    @Override
    public boolean OCCCCHHHHCOCIHOROCRCCHRRROHOCR() {
        return this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCCCHHOIROHHRCCHROIRHCOCCCOICO(int n) {
        ArrayList arrayList = new ArrayList(this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI.size() - n);
        for (int i = n; i < this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI.size(); ++i) {
            arrayList.add(this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI.remove(n));
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(arrayList);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIIHROOHIOIHHOIIHOIOORRIICHOOI.addAll(this.HIIHROOHIOIHHOIIHOIOORRIICHOOI);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIHROOCCCCHCIHCCCOOCIHICIRROHI = this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    @Generated
    public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
        return this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI;
    }

    @Override
    @Generated
    public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> RHCORROHCCICOHHCICRIOIRIICHOHI() {
        return this.HIIHROOHIOIHHOIIHOIOORRIICHOOI;
    }

    @Override
    @Nullable
    @Generated
    public BooleanSupplier IIOHOIRHRHOOCCICHOCOOCRICIOICR() {
        return this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
    }

    @Override
    @Generated
    public boolean HHCHHOROHHCOHHCHIROIRRHROICIOO() {
        return this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
    }

    @Generated
    public boolean HICOHICHCICICCIICOHICRRRIRHORO() {
        return this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> list) {
        super();
        this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI = list;
    }

    @Override
    public /* synthetic */ Object IHOIIRCOCCHIHOOOHOCOIRRHOIICRI(int n) {
        return this.RCCCHHOIROHHRCCHROIRHCOCCCOICO(n);
    }

    @Override
    public /* synthetic */ Object IOCOIHCIHCHCIHOOICIHHHOCORHCOH(boolean bl) {
        return this.HOOIOCIHRHIHCRRORICHHOIIRHOCRR(bl);
    }

    @Override
    public /* synthetic */ Object OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(@NotNull BooleanSupplier booleanSupplier) {
        return this.ROHRORIOICHORHHHCRCIIRRHCCCOIR(booleanSupplier);
    }

    @Override
    public /* synthetic */ Object COCIOCRRHIIRIROIHICIROOIIHCHIR(@NotNull BooleanSupplier booleanSupplier) {
        return this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(booleanSupplier);
    }

    @Override
    public /* synthetic */ Object OOOIOHCCCRHHIIRHHIORRIOIRORICO(HHIICHROIRHHCIRCIIOCOOHICCRIOC[] hHIICHROIRHHCIRCIIOCOOHICCRIOCArray) {
        return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(hHIICHROIRHHCIRCIIOCOOHICCRIOCArray);
    }

    @Override
    public /* synthetic */ Object HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String[] stringArray) {
        return this.ORROHCOIIRHIHRRRICICIHOOCIOIRO(stringArray);
    }

    @Override
    public /* synthetic */ Object ROHRORIOICHORHHHCRCIIRRHCCCOIR(String[] stringArray) {
        return this.CORCRIRHROCICICHRHCIRCIHRHCIIO(stringArray);
    }

    @Override
    public /* synthetic */ Object CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int[] nArray) {
        return this.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(nArray);
    }

    @Override
    public /* synthetic */ Object ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int[] nArray) {
        return this.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(nArray);
    }
}

