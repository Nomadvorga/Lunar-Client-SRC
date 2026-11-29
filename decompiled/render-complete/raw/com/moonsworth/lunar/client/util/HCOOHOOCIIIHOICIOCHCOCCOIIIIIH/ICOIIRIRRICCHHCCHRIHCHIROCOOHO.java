/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ORHIRORROOIHCIRIOHOOIOIRRHCRCC = null;

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ROHRORIOICHORHHHCRCIIRRHCCCOIR.class, (T rOHRORIOICHORHHHCRCIIRRHCCCOIR) -> rOHRORIOICHORHHHCRCIIRRHCCCOIR.ORRHIHOROOHRRRCRIOICOORCRRIOOH().thenRun(() -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(this::update)), Integer.MAX_VALUE);
    }

    public Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        if (this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC.get(cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$getName()));
    }

    public Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IIHOCIRIHHRRCOOOIHICOCRICICHRC(String string) {
        if (this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC.get(string));
    }

    @Override
    protected void onEnable() {
        this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC = new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        this.update();
    }

    @Override
    protected void onDisable() {
        if (this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC != null) {
            this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC.clear();
            this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC = null;
        }
    }

    @Override
    protected boolean isEnabled() {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHHIIRHIHORROIHCOCCRIHCRRHRCHC().isPresent();
    }

    private void update() {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[][] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray;
        if (this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC == null) {
            return;
        }
        this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC.clear();
        Optional<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> optional = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHHIIRHIHORROIHCOCCRIHCRRHRCHC();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 1 && !optional.get().getConfig().hasConnectedTextures()) {
            return;
        }
        HashMap<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashMap = new HashMap<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[][] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray2 = optional.get().getConnectedTextures().getTileProperties();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray2 != null) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray = oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray2;
            int n = oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray.length;
            for (int i = 0; i < n; ++i) {
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray3 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray[i];
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray3 == null) continue;
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray3, hashMap);
            }
        }
        if ((oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray = optional.get().getConnectedTextures().getBlockProperties()) != null) {
            for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray4 : oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray4 == null) continue;
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray4, hashMap);
            }
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray, Map<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> map) {
        for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 : oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 == null) continue;
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3 = map.computeIfAbsent(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO());
            Set<String> set = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.RHIIOOCIHCHOIICROCRCIOHHOCIICI;
            if (set == null) {
                set = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.RHIIOOCIHCHOIICROCRCIOHHOCIICI = new HashSet<String>();
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getMatchTiles(), set, null);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$parseMatchBlocks(), set, null);
            }
            for (String string2 : set) {
                LinkedHashSet<String> linkedHashSet = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.CCIRRIOOOOORRRCORCRHIRHOORRORI;
                if (linkedHashSet == null) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.CCIRRIOOOOORRRCORCRHIRHOORRORI = new LinkedHashSet();
                    linkedHashSet = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.CCIRRIOOOOORRRCORCRHIRHOORRORI;
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getTiles(), linkedHashSet, string -> !(string = string.toLowerCase(Locale.ROOT)).endsWith("<default>") && !string.endsWith("<skip>") && string.contains("ctm/") && (string.contains("optifine") || string.contains("mcpatcher")));
                }
                if (linkedHashSet.isEmpty()) continue;
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.ORHIRORROOIHCIRIOHOOIOIRRHCRCC.computeIfAbsent(string2, string -> new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
                int n = 0;
                for (String string3 : linkedHashSet) {
                    if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRCCRIORRHHOCCRHCRCIORCIRORRRO.containsKey(string3)) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRCCRIORRHHOCCRHCRCIORCIRORRRO.put(string3, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getMethod(), n));
                    }
                    ++n;
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String[] stringArray, Set<String> set, @Nullable Predicate<String> predicate) {
        if (stringArray != null) {
            for (String string : stringArray) {
                void object;
                if (string == null || predicate != null && !predicate.test(string)) continue;
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 1) {
                    HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string);
                    Object object2 = hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath();
                    if (((String)object2).startsWith("textures/")) {
                        object2 = ((String)object2).substring("textures/".length());
                    }
                    if (!((String)object2).contains("/")) {
                        object2 = (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5 ? "block/" : "blocks/") + (String)object2;
                    }
                    if (((String)object2).endsWith(".png")) {
                        object2 = ((String)object2).substring(0, ((String)object2).length() - ".png".length());
                    }
                    String string2 = hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getDomain() + ":" + (String)object2;
                }
                set.add((String)object);
            }
        }
    }

    public static class com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IRCCRIORRHHOCCRHCRCIORCIRORRRO = new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();

        public com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COHIHHOHRHHOOIIOHIIIIOCCCIROOC(String string) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.IRCCRIORRHHOCCRHCRCIORCIRORRRO.get(string);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE;
            }
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICHIHROHIIIOIRCICROHCHIRCIRHH;
        }

        public boolean RRRHOOHHCCRHIIROCCHOOHOIHRCHCI(String string) {
            return this.IRCCRIORRHHOCCRHCRCIORCIRORRRO.containsKey(string);
        }

        public int CHHRRRCCHHRIHROIRIORCIHHIROHOH(String string) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.IRCCRIORRHHOCCRHCRCIORCIRORRRO.get(string);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                return -1;
            }
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCIHCOOHRRRIHIIRCICCHOCHRIICRH;
        }

        public Set<String> HHOCHCCHRIOOOOHIICROCIIHCHHORI() {
            return this.IRCCRIORRHHOCCRHCRCIORCIRORRRO.keySet();
        }

        private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
        extends Record {
            private final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OICHIHROHIIIOIRCICROHCHIRCIRHH;
            private final int RCIHCOOHRRRIHIIRCICCHOCHRIICRH;

            private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
                super();
                this.OICHIHROHIIIOIRCICROHCHIRCIRHH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
                this.RCIHCOOHRRRIHIIRCICCHOCHRIICRH = n;
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "method;ctmIndex", "OICHIHROHIIIOIRCICROHCHIRCIRHH", "RCIHCOOHRRRIHIIRCICCHOCHRIICRH"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "method;ctmIndex", "OICHIHROHIIIOIRCICROHCHIRCIRHH", "RCIHCOOHRRRIHIIRCICCHOCHRIICRH"}, this);
            }

            @Override
            public final boolean equals(Object object) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "method;ctmIndex", "OICHIHROHIIIOIRCICROHCHIRCIRHH", "RCIHCOOHRRRIHIIRCICCHOCHRIICRH"}, this, object);
            }

            public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOICRCHCHOCRCCHOCHIIOHCIOIRHHH() {
                return this.OICHIHROHIIIOIRCICROHCHIRCIRHH;
            }

            public int HROCCIIROHRRHRHRCRHOIIHOHRIIIR() {
                return this.RCIHCOOHRRRIHIIRCICCHOCHRIICRH;
            }
        }
    }

    private static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        private LinkedHashSet<String> CCIRRIOOOOORRRCORCRHIRHOORRORI = null;
        private Set<String> RHIIOOCIHCHOIICROCRCIOHHOCIICI = null;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }
    }
}

