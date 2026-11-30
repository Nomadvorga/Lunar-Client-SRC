/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.io.IOException;
import java.util.HashMap;
import lombok.Generated;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static final String HCOCCHHCIHIHCRIIIHHCOIRRHCHORC;
    public static final String CIRHCRIIRHRIROCCOIHHROHHCCCORR;
    public static final String RIOHHCOCIHRROHCHIIIHROHORICROO;
    public static final boolean RIOHICOHHCOICORRHIRICCOOCIICHC;
    public static final String IIIOIICHCRRHIORICICRIOCIHRHIIR;
    public static final String COCORHIIICHCIHRRHCRCHHIIHIORRC;
    public static final String HICCCCHROHRROHOHIIHCCICOIRRIRO;
    public static final String IOHHCHRCCRRCCROOCIOICORIRRHHCC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    static {
        HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String> hashMap;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray;
        block12: {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values();
            hashMap = new HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String>();
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class.getClassLoader().getResourceAsStream("lunarBuildData.txt");
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray2 != null) {
                try (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray2;){
                    String[] stringArray;
                    block7: for (String string : stringArray = new String(cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray2.readAllBytes()).split("\n")) {
                        int n = (string = string.trim()).indexOf(61);
                        if (n == -1) continue;
                        String string2 = string.substring(0, n);
                        String string3 = string.substring(n + 1);
                        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
                            if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId().equals(string2)) continue;
                            hashMap.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, string3);
                            continue block7;
                        }
                    }
                    break block12;
                }
                catch (IOException iOException) {
                    throw new RuntimeException("Couldn't find lunarBuildData.txt??", iOException);
                }
            }
            throw new RuntimeException("Couldn't find stream for lunarBuildData.txt??");
        }
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
            if (hashMap.containsKey((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
            throw new RuntimeException("\"" + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId() + "\" couldn't be found in lunarBuildData.txt");
        }
        HCOCCHHCIHIHCRIIIHHCOIRRHCHORC = (String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BRANCH);
        CIRHCRIIRHRIROCCOIHHROHHCCCORR = (String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.GIT_HASH);
        RIOHHCOCIHRROHCHIIIHROHORICROO = (String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FULL_GIT_HASH);
        RIOHICOHHCOICORRHIRICCOOCIICHC = Boolean.parseBoolean((String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PRODUCTION));
        IIIOIICHCRRHIORICICRIOCIHRHIIR = (String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PROGUARD_UUID);
        COCORHIIICHCIHRRHCRCHHIIHIORRC = (String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.LUNAR_VERSION);
        HICCCCHROHRROHOHIIHCCICOIRRIRO = (String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.UI_BRANCH);
        IOHHCHRCCRRCCROOCIOICORIRRHHCC = (String)hashMap.get((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.UI_GIT_HASH);
    }

    private static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        BRANCH("gitBranch"),
        GIT_HASH("gitHash"),
        FULL_GIT_HASH("fullGitHash"),
        PRODUCTION("production"),
        PROGUARD_UUID("proguardUuid"),
        LUNAR_VERSION("lunarVersion"),
        UI_BRANCH("uiBranch"),
        UI_GIT_HASH("uiGitHash");

        private final String id;

        @Generated
        public String getId() {
            return this.id;
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
            this.id = string2;
        }

        static {
        }
    }
}

