/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final static public int IHCOHIICIHHHHROOHHOOICHHIIHRRH = 8;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static BufferedImage CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BufferedImage bufferedImage, ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR, boolean bl, int n) {
        if (bl) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage, rOHRORIOICHORHHHCRCIIRRHCCCOIR == ROHRORIOICHORHHHCRCIIRRHCCCOIR.LOW, n);
        }
        if (rOHRORIOICHORHHHCRCIIRRHCCCOIR == ROHRORIOICHORHHHCRCIIRRHCCCOIR.LOW) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(bufferedImage, n);
        }
        return bufferedImage;
    }

    public static boolean OCHHHHHRIHRHHOORORCIHOOOIOHIRC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return false;
        }
        RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCCCRICHOCIOIOHROCCRCCOHRIOHC();
        if (rRHICHRIRRRCORIIIOICHIOIROCCRO == null) {
            return false;
        }
        return rRHICHRIRRRCORIIIOICHIOIROCCRO.CIOORRICRRIHROHRHCIOOCIOHOOIRH().contains(hHHIHHHCCHIORIOORIHOICHOORCOOR);
    }

    public static BufferedImage OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(BufferedImage bufferedImage, int n) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage, false, n);
    }

    public static BufferedImage CRRRHIIOROHIIOHRHHHRHOHIHCROHC(BufferedImage bufferedImage, int n) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage, true, n);
    }

    private static BufferedImage CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BufferedImage bufferedImage, boolean bl, int n) {
        float f = (float)bufferedImage.getWidth() / (float)bufferedImage.getHeight();
        if (Math.abs(f - 2.0f) > 0.01f) {
            if (bl) {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(bufferedImage, n);
            }
            return bufferedImage;
        }
        int n2 = bufferedImage.getHeight();
        if (bl) {
            n2 = Math.min(bufferedImage.getHeight(), 32 * n);
        }
        int n3 = n2 * 2;
        int n4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR(n2, 17, 32);
        int n5 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR(n3, 22, 64);
        BufferedImage bufferedImage2 = new BufferedImage(n5, n4, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, n3, n2, null);
        graphics.dispose();
        return bufferedImage2;
    }

    private static BufferedImage CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(BufferedImage bufferedImage, int n) {
        if (bufferedImage.getWidth() <= 17 * n) {
            return bufferedImage;
        }
        int n2 = 22 * n;
        int n3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR(bufferedImage.getHeight(), n2, bufferedImage.getWidth());
        BufferedImage bufferedImage2 = new BufferedImage(n2, n3, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, n2, n3, null);
        graphics.dispose();
        return bufferedImage2;
    }

    private static int COCICIOHOOIIHHHIRCHORHIIHOHRIR(int n, int n2, int n3) {
        long l = (long)n * (long)n2;
        return (int)((l += (long)(n3 - 1)) / (long)n3);
    }
}

