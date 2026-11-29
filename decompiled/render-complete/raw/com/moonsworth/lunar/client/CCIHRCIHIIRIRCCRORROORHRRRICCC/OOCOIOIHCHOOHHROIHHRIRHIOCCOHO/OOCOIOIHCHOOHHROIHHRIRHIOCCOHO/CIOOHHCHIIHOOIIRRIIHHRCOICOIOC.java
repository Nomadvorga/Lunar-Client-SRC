/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.AtomicDouble
 *  lombok.Generated
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.util.concurrent.AtomicDouble;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static final float CCHIOOHHOHCCOOOCOIRIIOOORRIHHH = 0.1f;
    public static final int CRRCRIRRRIOOIHHHCCCOIRRCCROCII = 5;
    public static final int ROHHOCIOHIOOCRCIRIOHCCOHIHIHRH = 8;
    private static final long OOHOIIRRHCCRHHORIICHIHROHRIHOH = TimeUnit.MILLISECONDS.convert(5L, TimeUnit.SECONDS);
    private static final long IIHCIRRCRIIHIIOOCOHCCOHICCOROH = TimeUnit.MILLISECONDS.convert(10L, TimeUnit.MILLISECONDS);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[][] HHCCOHRROCRCCOCRIRCOIRIROICRRC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[5][8];
    private final List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> HHCCHORCHHCCHCCOHIRIRIORCHHIIC = new ArrayList<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>();
    private final AtomicDouble IRORRIHCIOIOICCIIROIIIHROHOCHC = new AtomicDouble();
    private final AtomicDouble IHHRRCCIHRCCIHHRCOORICCIRIOICR = new AtomicDouble();
    private final AtomicDouble OHICCCHCIRCHCHRHICCIOCCRHIOHCC = new AtomicDouble();
    private final AtomicBoolean IOIRICOHIICHORORROIOIRICHRCRHR = new AtomicBoolean();
    private boolean OCOOIRORRCOIOOCICCCHCRHCOCHHOH = false;
    private long HCCOHHIRCRORIOHRHOIOIIOIIRRORR = 0L;
    private long CROCRCROCIOICROOOCOIIHIOCIRICH = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
    private long lastUpdate = 0L;
    public static final Thread RRCOOCIRHCROIORRCRIIIICRIHCRCO = new Thread(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::RICIROCRHIRIHRCCIOROIHCCIIRHOH, "Cloth Cloak Physics Thread");

    public static void RICIROCRHIRIHRCCIOROIHCCIIRHOH() {
        while (true) {
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : RRHICHRIRRRCORIIIOICHIOIROCCRO.ORIORIOHHRRRHIICIOIRICHORCRRRO().values()) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIIRIORIRHIRCOICHRHOCHHICOCCCO();
            }
            Thread.sleep(10L);
        }
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        int n;
        float f = -0.4f;
        for (n = 0; n < 8; ++n) {
            float f2 = -0.25f;
            for (int i = 0; i < 5; ++i) {
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
                float f3 = 5.0E-7f * (float)Math.sin((float)i * 1.2f + (float)n * 0.5f);
                Vector3f vector3f = new Vector3f(f2, f, f3);
                this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[i][n] = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this, vector3f, i, n);
                f2 += 0.1f;
            }
            f += 0.1f;
        }
        this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[0][0].lock();
        this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[4][0].lock();
        for (n = 0; n < 5; ++n) {
            for (int i = 0; i < 8; ++i) {
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[n][i];
                if (n < 4) {
                    this.HHCCHORCHHCCHCCOHIRIRIORCHHIIC.add(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[n + 1][i], 0.1f));
                }
                if (i < 7) {
                    this.HHCCHORCHHCCHCCOHIRIRIORCHHIIC.add(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[n][i + 1], 0.1f));
                }
                if (n < 4 && i < 7) {
                    this.HHCCHORCHHCCHCCOHIRIRIORCHHIIC.add(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[n][i], this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[n + 1][i + 1], 0.14141999f));
                }
                if (n <= 0 || i >= 7) continue;
                this.HHCCHORCHHCCHCCOHIRIRIORCHHIIC.add(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[n][i], this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[n - 1][i + 1], 0.14141999f));
            }
        }
    }

    public void IIIRIORIRHIRCOICHRHOCHHICOCCCO() {
        long l = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
        if (l - this.CROCRCROCIOICROOOCOIIHIOCIRICH > OOHOIIRRHCCRHHORIICHIHROHRIHOH) {
            return;
        }
        long l2 = l - this.lastUpdate;
        if (l2 >= IIHCIRRCRIIHIIOOCOHCCOHICCOROH) {
            float f = (float)((double)l2 / (double)IIHCIRRCRIIHIIOOCOHCCOHICCOROH);
            Vector3f vector3f = new Vector3f((float)(-this.IRORRIHCIOIOICCIIROIIIHROHOCHC.get()), (float)this.IHHRRCCIHRCCIHHRCOORICCIRIOICR.get(), (float)this.OHICCCHCIRCHCHRHICCIOCCRHIOHCC.get());
            vector3f.mul(0.1f);
            vector3f.mul(f);
            float f2 = 0.2f;
            if (vector3f.length() > f2) {
                vector3f.normalize().mul(f2);
            }
            float f3 = 0.95f;
            if (this.OCOOIRORRCOIOOCICCCHCRHCOCHHOH != this.IOIRICOHIICHORORROIOIRICHRCRHR.get()) {
                this.OCOOIRORRCOIOOCICCCHCRHCOCHHOH = this.IOIRICOHIICHORORROIOIRICHRCRHR.get();
                this.HCCOHHIRCRORIOHRHOIOIIOIIRRORR = l;
                if (this.OCOOIRORRCOIOOCICCCHCRHCOCHHOH && vector3f.length() <= 1.0E-4f) {
                    this.RCIIORCICHIORRHOHOIRHHCORIHOOC();
                }
            }
            if (l - this.HCCOHHIRCRORIOHRHOIOIIOIIRRORR < 100L) {
                f3 = 0.75f;
            }
            float f4 = 0.015f;
            for (int i = 0; i < 2; ++i) {
                for (int j = 0; j < 5; ++j) {
                    for (int k = 0; k < 8; ++k) {
                        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[j][k];
                        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, vector3f, f4);
                        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, f4);
                        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, vector3f, j, k, f4);
                        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHHHHCHIOOOCICOIIRCORCIHCRCOII(f3);
                        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI(this.IOIRICOHIICHORORROIOIRICHRCRHR.get());
                        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(j > 0 ? this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[j - 1][k] : this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[j + 1][k], k > 0 ? this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[j][k - 1] : this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[j][k + 1], j > 0 && k > 0 || j == 0 && k == 0);
                    }
                }
                for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : this.HHCCHORCHHCCHCCOHIRIRIORCHHIIC) {
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCRHRIROICCHOCORRROOCIHOIRIOH();
                }
            }
            this.lastUpdate = l;
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Vector3f vector3f, float f) {
        Vector3f vector3f2 = new Vector3f((Vector3fc)vector3f);
        vector3f2.mul(f);
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(vector3f2);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Vector3f vector3f, int n, int n2, float f) {
        long l = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime() % 180000L;
        float f2 = (float)l / 1000.0f;
        float f3 = vector3f.length();
        float f4 = 2.0f * (1.0f + f3 * 4.0f);
        float f5 = 0.3f * (1.0f + f3 * 4.0f);
        float f6 = 2.0E-4f * (1.0f + f3);
        float f7 = f6 * (3.0f + f3 * 4000.0f);
        float f8 = (float)n * 0.3f;
        float f9 = (float)n2 * f5 + f2 * f4 + f8;
        Vector3f vector3f2 = new Vector3f(0.0f, 0.0f, f7 * (float)Math.sin(f9));
        vector3f2.mul(f);
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(vector3f2);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, float f) {
        Vector3f vector3f = new Vector3f();
        float f2 = (float)Math.toRadians(this.IOIRICOHIICHORORROIOIRICHRCRHR.get() ? -30.0 : 0.0);
        float f3 = 0.02f;
        float f4 = f3 * (float)Math.cos(f2);
        float f5 = f3 * (float)Math.sin(f2);
        vector3f.y += f4;
        vector3f.z += f5;
        vector3f.mul(f);
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(vector3f);
    }

    private void RCIIORCICHIORRHOHOIRHHCORIHOOC() {
        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 8; ++j) {
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.HHCCOHRROCRCCOCRIRCOIRIROICRRC[i][j];
                Vector3f vector3f = new Vector3f();
                float f = (float)Math.toRadians(j == 5 ? 0.0 : -30.0);
                float f2 = 4.5f;
                float f3 = f2 * (float)Math.sin(f);
                vector3f.z += f3;
                float f4 = 0.015f;
                vector3f.mul(f4);
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(new Vector3f((Vector3fc)vector3f));
            }
        }
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[][] OOHHOCHHHRRHCRCROIHRRHRIIHCIOO() {
        return this.HHCCOHRROCRCCOCRIRCOIRIROICRRC;
    }

    @Generated
    public List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> OIIHRHHCHROCOORRCIHIIOOOIOOCHO() {
        return this.HHCCHORCHHCCHCCOHIRIRIORCHHIIC;
    }

    @Generated
    public AtomicDouble ROCCRRIHOOIHICOHROIIORCHIIROHI() {
        return this.IRORRIHCIOIOICCIIROIIIHROHOCHC;
    }

    @Generated
    public AtomicDouble CRIORCIHHCIROHCIOHROIRHIRCCCOI() {
        return this.IHHRRCCIHRCCIHHRCOORICCIRIOICR;
    }

    @Generated
    public AtomicDouble RCIHOCHRRHIIHICOOOICIRRHROCROO() {
        return this.OHICCCHCIRCHCHRHICCIOCCRHIOHCC;
    }

    @Generated
    public AtomicBoolean OIIRIROCIOCCCHOIHOOIOCCHHOOHIR() {
        return this.IOIRICOHIICHORORROIOIRICHRCRHR;
    }

    @Generated
    public boolean HORCRICCOOOCOOCOOORIIOIOCOHIHR() {
        return this.OCOOIRORRCOIOOCICCCHCRHCOCHHOH;
    }

    @Generated
    public long OHHICCOCHOCHICROOHCCROOIICICRC() {
        return this.HCCOHHIRCRORIOHRHOIOIIOIIRRORR;
    }

    @Generated
    public long CCHRHHIHIRICROIHIHOIROCOHHRIRC() {
        return this.CROCRCROCIOICROOOCOIIHIOCIRICH;
    }

    @Generated
    public long CICIOCIRORIHHOCCOIHRRCOORIRHRR() {
        return this.lastUpdate;
    }

    @Generated
    public void RRHIROCICOCCHRIIOHHIIIOIHIRRHC(long l) {
        this.CROCRCROCIOICROOOCOIIHIOCIRICH = l;
    }

    static {
        RRCOOCIRHCROIORRCRIIIICRIHCRCO.setDaemon(true);
        RRCOOCIRHCROIORRCRIIIICRIHCRCO.start();
    }
}

