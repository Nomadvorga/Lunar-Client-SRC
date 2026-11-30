/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.HCHOIHIRCROIOHHRHIOIOIOORRRIRC;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Child>
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Child> {
    private final String HIOOIRRHCCHOIOCRCOCIHOIRRCIICR;
    private final List<Child> OOHIRRCRHICCIIHRCHHIOOCICOCCII;
    @Nullable
    private BooleanSupplier IIHROOCCCCHCIHCCCOOCIHICIRROHI;
    private boolean IHOICRHIRCIHCCOOCOIHOOOIORRRCO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, List<Child> list, @Nullable BooleanSupplier booleanSupplier) {
        super();
        this.HIOOIRRHCCHOIOCRCOCIHOIRRCIICR = string;
        this.OOHIRRCRHICCIIHRCHHIOOCICOCCII = list;
        this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = booleanSupplier;
        this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO = booleanSupplier != null;
    }

    public boolean OICHIRCRICRRCCOCCIRIIOCOOHOHCR(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC, true);
    }

    @VisibleForTesting
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, boolean bl) {
        if (this.IIHROOCCCCHCIHCCCOOCIHICIRROHI != null) {
            boolean bl2 = this.IIHROOCCCCHCIHCCCOOCIHICIRROHI.getAsBoolean();
            if (this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO != bl2) {
                this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO = bl2;
                if (bl) {
                    HCHOIHIRCROIOHHRHIOIOIOORRRIRC.CCHOCHCICIORICICCHIOHHCOHOHHCC();
                }
            }
            return bl2 || hHIICHROIRHHCIRCIIOCOOHICCRIOC.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().isPresent();
        }
        return hHIICHROIRHHCIRCIIOCOOHICCRIOC.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().isPresent();
    }

    @Generated
    public String getId() {
        return this.HIOOIRRHCCHOIOCRCOCIHOIRRCIICR;
    }

    @Override
    @Generated
    public List<Child> getChildren() {
        return this.OOHIRRCRHICCIIHRCHHIOOCICOCCII;
    }

    @Override
    @Nullable
    @Generated
    public BooleanSupplier IIOHOIRHRHOOCCICHOCOOCRICIOICR() {
        return this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
    }

    @Generated
    public boolean OHOROOIOHRIIOCCORICOHOIHHICHOR() {
        return this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO;
    }

    @Generated
    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(@Nullable BooleanSupplier booleanSupplier) {
        this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = booleanSupplier;
    }
}

