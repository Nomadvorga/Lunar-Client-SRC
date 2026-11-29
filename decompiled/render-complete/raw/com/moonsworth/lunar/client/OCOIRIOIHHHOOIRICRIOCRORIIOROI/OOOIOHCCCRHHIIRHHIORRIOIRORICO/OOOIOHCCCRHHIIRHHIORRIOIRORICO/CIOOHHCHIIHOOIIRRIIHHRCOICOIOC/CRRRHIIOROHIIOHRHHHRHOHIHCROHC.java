/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.IOUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RCIHRICOHHRRCHICIICHOHCCIROROH;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Optional;
import javax.imageio.ImageIO;
import lombok.Generated;
import org.apache.commons.io.IOUtils;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR HROIIHCIRICIHHHICHHHHICIHIRRRR;
    private final int RHCCRORICOCRCCCRRIHORICIRCRRCO;
    private final int HIORIOHIHCCICHORCHIICHOOROHRRR;
    private final boolean HHCOHIIHIIIIOORORRCHHCOOICHHIO;
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ORRHRCCCHHHRHIIHCRHCRROHIOIHCO;
    private BufferedImage image;
    private HHHIHHHCCHIORIOORIHOICHOORCOOR CRIROHIRHRCOIOOOICICCOHCIRHRIC;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(boolean bl, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, int n, int n2, boolean bl2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, BufferedImage bufferedImage) {
        super(bl);
        this.HROIIHCIRICIHHHICHHHHICIHIRRRR = hHHIHHHCCHIORIOORIHOICHOORCOOR;
        this.RHCCRORICOCRCCCRRIHORICIRCRRCO = n;
        this.HIORIOHIHCCICHORCHIICHOOROHRRR = n2;
        this.HHCOHIIHIIIIOORORRCHHCOOICHHIO = bl2;
        this.ORRHRCCCHHHRHIIHCRHCRROHIOIHCO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.image = bufferedImage;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, String string, float f, float f2, float f3, float f4, int n, int n2) {
        Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional;
        BufferedImage bufferedImage;
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR;
        InputStream inputStream;
        block18: {
            block17: {
                inputStream = null;
                hHHIHHHCCHIORIOORIHOICHOORCOOR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string);
                try {
                    inputStream = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.bridge$getInputStream(hHHIHHHCCHIORIOORIHOICHOORCOOR);
                }
                catch (Exception exception) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Reading pack resource " + string + " in pack " + cRIHCRIRROOHHOHCCHOCIICHHIRRHR.bridge$getPackName() + ", falling back to vanilla (" + exception.getMessage() + ")"), new Object[0]);
                }
                if (inputStream != null) break block17;
                Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional2 = Optional.empty();
                IOUtils.closeQuietly((InputStream)inputStream);
                return optional2;
            }
            bufferedImage = ImageIO.read(inputStream);
            if (bufferedImage != null) break block18;
            Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional3 = Optional.empty();
            IOUtils.closeQuietly((InputStream)inputStream);
            return optional3;
        }
        try {
            boolean bl = false;
            int n3 = bufferedImage.getWidth();
            int n4 = bufferedImage.getHeight();
            if (n3 != n4) {
                try (InputStream inputStream2 = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.bridge$getInputStream(HHHIHHHCCHIORIOORIHOICHOORCOOR.create(String.valueOf(hHHIHHHCCHIORIOORIHOICHOORCOOR) + ".mcmeta"));){
                    bl = true;
                    n4 = n3;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            int n5 = (int)Math.floor(f * (float)n3);
            int n6 = (int)Math.floor(f2 * (float)n4);
            int n7 = (int)Math.floor(f3 * (float)n3);
            int n8 = (int)Math.floor(f4 * (float)n4);
            n5 = Math.max(0, Math.min(n5, n3 - 1));
            n6 = Math.max(0, Math.min(n6, n4 - 1));
            n7 = Math.max(0, Math.min(n7, n3 - 1)) + 1;
            n8 = Math.max(0, Math.min(n8, n4 - 1)) + 1;
            n3 = n7 - n5;
            n4 = n8 - n6;
            bufferedImage = bufferedImage.getSubimage(n5, n6, n3, n4);
            optional = Optional.of(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR == OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDefaultResourcePack(), hHHIHHHCCHIORIOORIHOICHOORCOOR, n3, n4, bl, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n, n2), RCIHRICOHHRRCHICIICHOHCCIROROH.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(bufferedImage)));
        }
        catch (Exception exception) {
            try {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Error while reading resource pack for preview %s%s", cRIHCRIRROOHHOHCCHOCIICHHIRRHR.bridge$getPackName(), hHHIHHHCCHIORIOORIHOICHOORCOOR.toString());
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(inputStream);
                throw throwable;
            }
            IOUtils.closeQuietly((InputStream)inputStream);
            return Optional.empty();
        }
        IOUtils.closeQuietly((InputStream)inputStream);
        return optional;
    }

    public static Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, String string, int n, int n2) {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR, string, 0.0f, 0.0f, 1.0f, 1.0f, n, n2);
    }

    @Override
    public boolean HOIHOIRCRCOCHCHCOHROCIOHHRRRRO() {
        if (this.image != null && this.CRIROHIRHRCOIOOOICICCOHCIRHRIC == null) {
            BufferedImage bufferedImage = this.image;
            this.image = null;
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage);
            String string = this.HROIIHCIRICIHHHICHHHHICIHIRRRR.bridge$getPath().replaceAll("/", "_");
            this.CRIROHIRHRCOIOOOICICCOHCIRHRIC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$getDynamicTextureLocation(string, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
        return this.CRIROHIRHRCOIOOOICICCOHCIRHRIC != null;
    }

    @Override
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, int n, int n2, int n3, int n4) {
        if (this.CRIROHIRHRCOIOOOICICCOHCIRHRIC != null) {
            int n5 = Math.min(this.ORRHRCCCHHHRHIIHCRHCRROHIOIHCO.IHICCIOHICICOHCCRIOIIRCHIROICR(), this.RHCCRORICOCRCCCRRIHORICIRCRRCO);
            int n6 = Math.min(this.ORRHRCCCHHHRHIIHCRHCRROHIOIHCO.HRIORROCHCICHCHCIRHRIRHCCCCOII(), this.HIORIOHIHCCICHORCHIICHOOROHRRR);
            if (n6 != n4) {
                n2 += Math.round((float)n4 / 2.0f - (float)n6 / 2.0f);
            }
            if (n5 != n3) {
                n += Math.round((float)n3 / 2.0f - (float)n5 / 2.0f - 0.25f) - 1;
            }
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.CRIROHIRHRCOIOOOICICCOHCIRHRIC, (float)n, (float)n2, (float)n5, (float)n6, -1);
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n5, n6);
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IIHIICROHCOIOCCORHRHIIOHIHROCI;
    }

    @Override
    public void destroy() {
        this.image = null;
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = this.CRIROHIRHRCOIOOOICICCOHCIRHRIC;
        this.CRIROHIRHRCOIOOOICICCOHCIRHRIC = null;
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(hHHIHHHCCHIORIOORIHOICHOORCOOR);
        }
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR CHCCCHHOICOCIIRRCHRIHHHRICHROC() {
        return this.HROIIHCIRICIHHHICHHHHICIHIRRRR;
    }

    @Generated
    public int getWidth() {
        return this.RHCCRORICOCRCCCRRIHORICIRCRRCO;
    }

    @Generated
    public int getHeight() {
        return this.HIORIOHIHCCICHORCHIICHOOROHRRR;
    }

    @Generated
    public boolean RHIRHICCROROHOIOIIORORCCRRCHIH() {
        return this.HHCOHIIHIIIIOORORRCHHCOOICHHIO;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOHHICROCCIHHRHOOHCCRHRIHIHOHH() {
        return this.ORRHRCCCHHHRHIIHCRHCRROHIOIHCO;
    }
}

