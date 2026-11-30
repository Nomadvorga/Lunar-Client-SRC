/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.GraphicsEnvironment;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.util.function.Consumer;
import lombok.Generated;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private static boolean isRunning = false;
    private static final int CCCCOICICOIOHIRCOHRIHOCHCRCROC = 8;
    private static final int RRHICOCOHIOIHOHORRHORRHROCOIHC = 560;
    private static final int RIORROCOHIIOROOCCCCHCORORCRHRR = 125;
    private static final int HHHCHOOCHCRHHRCIRCHRHCOCCIOOHH = 70;
    private boolean reset = false;
    private final Consumer<COIRICIRIIORIRCORHOHICHOHHHRHO> RICRRRRCOICCIHCIHRIOICHOOHIOCR = cOIRICIRIIORIRCORHOHICHOHHHRHO -> {
        this.reset = true;
    };

    public void start() {
        if (GraphicsEnvironment.isHeadless()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Unable to start polling detection thread in headless client!", new Object[0]);
        } else if (!isRunning) {
            isRunning = true;
            Thread thread = new Thread(this::ICCIIHOIOIRHHCIIOCCOOHCOHCHOCO);
            thread.setName("PollingRateDetectionThread");
            thread.start();
            this.handle(COIRICIRIIORIRCORHOHICHOHHHRHO.class, this.RICRRRRCOICCIHCIHRIOICHOOHIOCR);
        }
    }

    public void ICCIIHOIOIRHHCIIOCCOOHCOHCHOCO() {
        boolean bl = false;
        int n = 32;
        int n2 = 0;
        long l = 0L;
        long l2 = 0L;
        Point point = null;
        long l3 = System.currentTimeMillis();
        int n3 = 0;
        int n4 = 0;
        while (true) {
            PointerInfo pointerInfo;
            if (this.reset) {
                this.reset = false;
                n2 = 0;
                l = 0L;
                l2 = 0L;
                point = null;
                l3 = System.currentTimeMillis();
                n3 = 0;
                n4 = 0;
            }
            if (n3 > 0) {
                --n3;
            } else {
                if (n4 > 100) {
                    bl = true;
                }
                try {
                    Thread.sleep(1L);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
                n3 = n4;
            }
            if ((pointerInfo = MouseInfo.getPointerInfo()) == null) continue;
            Point point2 = pointerInfo.getLocation();
            if (!point2.equals(point)) {
                point = point2;
                ++l2;
            }
            ++l;
            if (System.currentTimeMillis() - l3 < 125L) continue;
            if (l / 2L < 70L) {
                ++n4;
            }
            if (l2 - 1L >= 70L) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                    OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = new OOOIOHCCCRHHIIRHHIORRIOIRORICO(RRHICHRIRRRCORIIIOICHIOIROCCRO.WARNING.getIcon(), OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("polling_rate", "title", new Object[0]), OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("polling_rate", "desc", new Object[0]));
                    oOOIOHCCCRHHIIRHHIORRIOIRORICO.RHOIROOICIIRHHIHICCHOCCHIOHROO(6000L);
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().COICICRRCRICROHHCHCCRRRCHHHCOR().OCOCOCCRHCHOHCCHOROCHRHOIIIIRR("event:lunar.polling_rate", 1);
                });
                break;
            }
            if (l2 + 14L >= 70L) {
                n4 += 2;
            } else if (l2 + 35L >= 70L) {
                ++n4;
            } else if (l2 != 0L) {
                if (++n2 > 30) {
                    break;
                }
            } else {
                n2 = 0;
            }
            l2 = 0L;
            l = 0L;
            if (bl) {
                if (n-- == 0) {
                    break;
                }
            } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.IHORCCRIHROICOIRHOCICHIOOIHIIR() != CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class) {
                bl = true;
            }
            l3 = System.currentTimeMillis();
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(COIRICIRIIORIRCORHOHICHOHHHRHO.class, this.RICRRRRCOICCIHCIHRIOICHOOHIOCR));
    }

    @Generated
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    static {
    }
}

