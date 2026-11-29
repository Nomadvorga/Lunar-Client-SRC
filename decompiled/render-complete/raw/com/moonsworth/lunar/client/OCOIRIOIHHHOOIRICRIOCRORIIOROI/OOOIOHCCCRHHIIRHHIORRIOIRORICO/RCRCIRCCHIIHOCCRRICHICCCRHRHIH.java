/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lombok.Generated;

public class RCRCIRCCHIIHOCCRRICHICCCRHRHIH {
    private static final ExecutorService HORCORIIHCHRRIIHHCRIHHOOIIHIOC = Executors.newSingleThreadExecutor();
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COOHOORRCIRHHCHIHHIOHIIOOHIICC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    private boolean HRHOROHOOHHORICRCCCHCRCORORCCO = false;
    private long RHOIIIRHHROOROIRCHHIOCOICOCHHI = 0L;

    public RCRCIRCCHIIHOCCRRICHICCCRHRHIH() {
        super();
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, this::HCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
    }

    public boolean OCCOIROHIOHCCHOROCCIOHORCOOCRI() {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHCOOCHHHOROIHCCOCOCOORCHRIOI().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORIRORORCOHCIICORIICHHHOHCICI().get() == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ALWAYS_ON) {
                return true;
            }
            return this.HRHOROHOOHHORICRCCCHCRCORORCCO;
        }
        return false;
    }

    private void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        if (System.currentTimeMillis() - this.RHOIIIRHHROOROIRCHHIOCOICOCHHI < 10000L) {
            return;
        }
        this.RHOIIIRHHROOROIRCHHIOCOICOCHHI = System.currentTimeMillis();
        if (!OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().ROHCOOCHHHOROIHCCOCOCOORCHRIOI().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            this.HRHOROHOOHHORICRCCCHCRCORORCCO = false;
            return;
        }
        HORCORIIHCHRRIIHHCRIHHOOIIHIOC.submit(() -> {
            this.HRHOROHOOHHORICRCCCHCRCORORCCO = this.COOHOORRCIRHHCHIHHIOHIIOOHIICC.IHCOHRRIHCRCICORCHOCCIRIHIIHHH();
        });
    }

    @Generated
    public boolean IHCOHRRIHCRCICORCHOCCIRIHIIHHH() {
        return this.HRHOROHOOHHORICRCCCHCRCORORCCO;
    }

    static {
    }

    static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final List<String> HOCCROCRORHHORCRHCHOIRIHROHOIO = List.of("obs64.exe", "obs32.exe", "obs-studio.exe", "StreamlabsDesktop.exe", "XSplit.Core.exe", "xsplitcore.exe", "TwitchStudio.exe", "vMix.exe", "Wirecast.exe");
        private final List<String> HOHOCRIOOOCCIHOCCHOIROCCIHCOHO = List.of("OBS", "Wirecast", "Ecamm Live");
        private final List<String> IIIOICHOOHROICRHORIOOCCIIOIORI = List.of("obs");

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public boolean IHCOHRRIHCRCICORCHOCCIRIHIIHHH() {
            List<String> list = RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isWindows() ? this.HOCCROCRORHHORCRHCHOIRIHROHOIO : (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isMacos() ? this.HOHOCRIOOOCCIHOCCHOIROCCIHCOHO : this.IIIOICHOOHROICRHORIOOCCIIOIORI);
            return ProcessHandle.allProcesses().anyMatch(processHandle -> {
                Optional<String> optional = processHandle.info().command();
                if (optional.isEmpty()) {
                    return false;
                }
                for (String string : list) {
                    if (!optional.get().toLowerCase().contains(string.toLowerCase())) continue;
                    return true;
                }
                return false;
            });
        }
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC,
    COCIOCRRHIIRIROIHICIROOIIHCHIR
    {
        AUTOMATIC("automatic", "streamerModeAutomatic"),
        ALWAYS_ON("alwaysOn", "streamerModeAlwaysOn");

        private final String id;
        private final String description;

        @Override
        public String id() {
            return this.id;
        }

        @Override
        public String toString() {
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
        }

        @Override
        public String description() {
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.description, new Object[0]);
        }

        @Override
        public String getLanguagePath() {
            return "settings";
        }

        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3) {
            this.id = string2;
            this.description = string3;
        }

        static {
        }
    }
}

