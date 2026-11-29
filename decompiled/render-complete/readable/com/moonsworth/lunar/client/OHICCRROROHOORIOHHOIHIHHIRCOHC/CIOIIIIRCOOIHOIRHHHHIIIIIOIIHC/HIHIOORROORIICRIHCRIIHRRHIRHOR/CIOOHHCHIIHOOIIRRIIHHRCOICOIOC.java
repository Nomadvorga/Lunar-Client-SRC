/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIHIOORROORIICRIHCRIIHRRHIRHOR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.IOException;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private CCIHRCIHIIRIRCCRORROORHRRRICCC<Integer> IHHHHRHIIHHIOCOORIIIRIRHIIOCHC = new CCIHRCIHIIRIRCCRORROORHRRRICCC<Integer>("value", 5, 1, Integer.valueOf(10));
    final private OHICCRROROHOORIOHHOIHIHHIRCOHC<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OOCIRORORROCHOCHIROHROHOOHHIHH = new OHICCRROROHOORIOHHOIHIHHIRCOHC<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>("type", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.V3);
    private boolean ROCHOIOCCHHCHOICCRRRIOCIHOCRHO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super(false);
        this.handle(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, this::CRIHCRIRROOHHOHCCHOCIICHHIRRHR);
    }

    @Override
    public String getId() {
        return "MOTION_BLUR";
    }

    private void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        HRRIHIOIRHRCOCIHRHIRIHRROCOOHI hRRIHIOIRHRCOCIHRHIRIHRROCOOHI = this.mc.bridge$getCurrentScreen();
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().ORIIHCRRCCHORRIHCIRIRHRCIOHCOH();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
            hRRIHIOIRHRCOCIHRHIRIHRROCOOHI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIHHORIOCIOICCHHCHCOICORCHRHCO().get().COCHICOCROHCRIOOIRHOOHICHOCCCR().HOCCROIHCCCRRIHRHRRRIOCHHIIICR();
        }
        if (this.ROCHOIOCCHHCHOICCRRRIOCIHOCRHO || hRRIHIOIRHRCOCIHRHIRIHRROCOOHI == null && !this.RCOHIOORROROIOHCOOIHIRIORCRRII()) {
            if (!this.ROCHOIOCCHHCHOICCRRRIOCIHOCRHO && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CHOCIRHRCOHCCIROHRCCORIRIHOCHC().HRHHOCROHHIOHRRHIHRICRIOORICRO()) {
                return;
            }
            this.IIOIIHIICRCHCIHHRHOROIROCHOCIO();
        }
    }

    private boolean RCOHIOORROROIOHCOOIHIRIORCRRII() {
        if (!this.mc.bridge$getGameRenderer().bridge$isShaderActive() || this.mc.bridge$getGameRenderer().bridge$getShaderGroup() == null) {
            return false;
        }
        String string = this.mc.bridge$getGameRenderer().bridge$getShaderGroup().bridge$getShaderGroupName();
        return string.equalsIgnoreCase("minecraft:shaders/post/lunar_motionblur.json") || string.equalsIgnoreCase("minecraft:shaders/post/lunar_motionblur_core.json") || string.equalsIgnoreCase("minecraft:lunar_motionblur_core") || string.equalsIgnoreCase("minecraft:lunar_motionblur_core_v1_12_5");
    }

    @Override
    public void HIHIOORROORIICRIHCRIIHRRHIRHOR(boolean bl) {
        if (!bl && this.mc.bridge$getGameRenderer().bridge$isShaderActive()) {
            this.mc.bridge$getGameRenderer().bridge$stopUseShader();
        }
    }

    private void IIOIIHIICRCHCIHHRHOROIROCHOCIO() {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() == null) {
            return;
        }
        this.ROCHOIOCCHHCHOICCRRRIOCIHOCRHO = false;
        if (!this.RCOHIOORROROIOHCOOIHIRIORCRRII()) {
            try {
                this.mc.bridge$getGameRenderer().bridge$loadPostEffectShader(HHHIHHHCCHIORIOORIHOICHOORCOOR.create("minecraft", "shaders/post/lunar_motionblur.json"), HHHIHHHCCHIORIOORIHOICHOORCOOR.create("minecraft", "shaders/post/lunar_motionblur_core.json"), HHHIHHHCCHIORIOORIHOICHOORCOOR.create("minecraft", "lunar_motionblur_core"));
            }
            catch (IOException iOException) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Loading Motion Shader");
                return;
            }
        }
        float f = (float)((Integer)this.IHHHHRHIIHHIOCOORIIIRIRHIIOCHC.get()).intValue() / 10.0f;
        if (this.OOCIRORORROCHOCHIROHROHOOHHIHH.get() == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.V1) {
            f = 0.7f + (float)((Integer)this.COOCOORHCRIIHCRHOICOCIRHHOORRC().get()).intValue() / 100.0f * 3.0f - 0.01f;
        } else if (this.OOCIRORORROCHOCHIROHROHOOHHIHH.get() == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.V2) {
            if (f >= 1.0f) {
                f = 0.99f;
            }
            f = 1.0f - f;
        }
        float f2 = f;
        if (this.mc.bridge$getGameRenderer().bridge$getShaderGroup() != null) {
            this.mc.bridge$getGameRenderer().bridge$getShaderGroup().bridge$listShaders().forEach(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> {
                CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getShaderUniforms().bridge$getShaderUniform("Phosphor");
                if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC != null) {
                    cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$set(f2, ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)this.OOCIRORORROCHOCHIROHROHOOHHIHH.get()).id, 0.0f);
                }
            });
        }
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new HHIICHROIRHHCIRCIIOCOOHICCRIOC[]{this.OOCIRORORROCHOCHIROHROHOOHHIHH, this.IHHHHRHIIHHIOCOORIIIRIRHIIOCHC});
        this.IHHHHRHIIHHIOCOORIIIRIRHIIOCHC.HRIOHIIRHHRHHCRORHHIIIICCRRICC(n -> {
            this.ROCHOIOCCHHCHOICCRRRIOCIHOCRHO = true;
            if (this.mc.bridge$getCurrentScreen() == null) {
                this.IIOIIHIICRCHCIHHRHOROIROCHOCIO();
            }
        });
        this.OOCIRORORROCHOCHIROHROHOOHHIHH.HRIOHIIRHHRHHCRORHHIIIICCRRICC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            this.ROCHOIOCCHHCHOICCRRRIOCIHOCRHO = true;
            if (this.mc.bridge$getCurrentScreen() == null) {
                this.IIOIIHIICRCHCIHHRHOROIROCHOCIO();
            }
        });
    }

    @Generated
    public CCIHRCIHIIRIRCCRORROORHRRRICCC<Integer> COOCOORHCRIIHCRHOICOCIRHHOORRC() {
        return this.IHHHHRHIIHHIOCOORIIIRIRHIIOCHC;
    }

    @Generated
    public OHICCRROROHOORIOHHOIHIHHIRCOHC<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IRCRICHICRHCHHHRIRHRCHHRRHHOIC() {
        return this.OOCIRORORROCHOCHIROHROHOOHHIHH;
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
    {
        V1("v1", 0),
        V2("v2", 1),
        V3("v3", 2);

        final private String name;
        final private int id;

        @Override
        public String id() {
            return this.name;
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, int n2) {
            this.name = string2;
            this.id = n2;
        }

        static {
        }
    }
}

