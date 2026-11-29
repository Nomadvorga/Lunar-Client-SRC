/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIROCCCRORRRCOCCOIRIOIROCIICH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements OHICCRROROHOORIOHHOIHIHHIRCOHC {
    @Nullable
    final private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHORORIRICCROCCCCCCICOORORHIHR;
    final private ICOIIRIRRICCHHCCHRIHCHIROCOOHO OIORRIHIHCHHRRHHIIORHRCOHORHCR;
    @Nullable
    final private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RROOCHRIROORRHRIIHRHOHRROOOORC;
    final private int OHOOIHCROIRCHHHCOCROHOICRHORRH;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, @Nullable com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, iCOIIRIRRICCHHCCHRIHCHIROCOOHO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, 20);
    }

    @Override
    public int getWidth() {
        return this.OHOOIHCROIRCHHHCOCROHOICRHORRH;
    }

    @Override
    public int getHeight() {
        return this.OHOOIHCROIRCHHHCOCROHOICRHORRH + 4;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2) {
        Vector3f vector3f;
        float f = 1.0f;
        boolean bl = false;
        switch (this.OIORRIHIHCHHRRHHIIORHRCOHORHCR.RHHHIHROCHIIHOIHRCCRCRIHCHCROC().IOORIIOIIRIHCOIRIIRHRRHHHICCRI()) {
            case CLOAK: {
                ++n;
                n2 -= 5;
                f = 1.6f;
                break;
            }
            case SUITS: {
                n += 7;
                n2 += 12;
                f = 0.65f;
                break;
            }
            case BACKPACK: {
                n += 5;
                n2 += 10;
                f = 0.65f;
                break;
            }
            case SHOES: {
                n += 3;
                n2 += 9;
                f = 0.9f;
                break;
            }
            case WINGS: {
                if (this.OIORRIHIHCHHRRHHIIORHRCOHORHCR.RHHHIHROCHIIHOIHRCCRCRIHCHCROC().CIRCHRRHIRIOROCOCOOIRHCOICIIII()) {
                    n += 4;
                    n2 += 20;
                    f = 0.5f;
                    break;
                }
                n -= 6;
                n2 -= 12;
                f = 2.1f;
                break;
            }
            case BELTS: {
                n += 4;
                n2 += 9;
                f = 0.9f;
                break;
            }
            case NECKWEAR: {
                n += 5;
                n2 += 11;
                f = 0.75f;
                break;
            }
            case BODYWEAR: {
                n += 3;
                n2 += 10;
                f = 0.9f;
                break;
            }
            case MASK: {
                n += 3;
                n2 += 8;
                break;
            }
            case GLASSES: {
                n2 += 9;
                n += 4;
                f = 0.9f;
                break;
            }
            case BANDANNA: {
                n += 3;
                n2 += 6;
                f = 0.9f;
                break;
            }
            case HAT: {
                n += 4;
                n2 += 10;
                f = 0.75f;
                bl = true;
                break;
            }
            case PET: {
                n += 5;
                n2 += 10;
                f = 0.65f;
                bl = true;
                break;
            }
            case COMPANION: {
                n += 9;
                n2 -= 18;
                f = 0.55f;
            }
        }
        if (bl && this.RROOCHRIROORRHRIIHRHOHRROOOORC != null && (vector3f = new Vector3f((float)(this.RROOCHRIROORRHRIIHRHOHRROOOORC.bridge$getMaxX() - this.RROOCHRIROORRHRIIHRHOHRROOOORC.bridge$getMinX()), (float)(this.RROOCHRIROORRHRIIHRHOHRROOOORC.bridge$getMaxY() - this.RROOCHRIROORRHRIIHRHOHRROOOORC.bridge$getMinY()), (float)(this.RROOCHRIROORRHRIIHRHOHRROOOORC.bridge$getMaxZ() - this.RROOCHRIROORRHRIIHRHOHRROOOORC.bridge$getMinZ())).normalize()).y() > Math.max(vector3f.x(), vector3f.z())) {
            f = vector3f.y();
            n += (int)(((float)this.OHOOIHCROIRCHHHCOCROHOICRHORRH - (float)this.OHOOIHCROIRCHHHCOCROHOICRHORRH * f) / 2.0f);
            n2 += (int)(((float)this.OHOOIHCROIRCHHHCOCROHOICRHORRH - (float)this.OHOOIHCROIRCHHHCOCROHOICRHORRH * f) / 3.0f);
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(f, f, f);
        this.OIORRIHIHCHHRRHHIIORHRCOHORHCR.RHHHIHROCHIIHOIHRCCRCRIHCHCROC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OIORRIHIHCHHRRHHIIORHRCOHORHCR, this.HHORORIRICCROCCCCCCICOORORHIHR, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, (float)n / f, (float)n2 / f, this.OHOOIHCROIRCHHHCOCROHOICRHORRH, this.OHOOIHCROIRCHHHCOCROHOICRHORRH, -1);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORHRRCORORRHIRIHHHICIOORIHOOIR();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, @Nullable com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, int n) {
        super();
        this.HHORORIRICCROCCCCCCICOORORHIHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.OIORRIHIHCHHRRHHIIORHRCOHORHCR = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        this.RROOCHRIROORRHRIIHRHOHRROOOORC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2;
        this.OHOOIHCROIRCHHHCOCROHOICRHORRH = n;
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO OROOIOCIIOOCHIRHCHCHIOIHRIIOIR() {
        return this.OIORRIHIHCHHRRHHIIORHRCOHORHCR;
    }
}

