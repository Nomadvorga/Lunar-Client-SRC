/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.webosr.javascript.CallbackJS;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    @CallbackJS(value="updateWaypointSortIndexes")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IICOCHCICOCHROHHIHHHRCOICHOIHC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIRORICRHROICHHRIRCIOCORRRCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICIRIRIHRIHRCIIICOCHRIHICCHOH).ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HIHCRHHRRCCOOCIRHHOROHRROOIHCO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IORRCRROCICHORCCHROROOOIIICORH));
        }
        com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().OOCORORCRICIHCCHIHCIRIIROCRCHR();
    }

    @CallbackJS(value="setActiveSortIndex")
    public static void IOOIRIRICCIHRCHRIRIROHIRHICROH(Integer n) {
        com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().HIHCRHHRRCCOOCIRHHOROHRROOIHCO(n);
    }

    private static Optional<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String string, String string2, String string3) {
        return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().CRIHCRIRROOHHOHCCHOCIICHHIRRHR(string, string2, string3);
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        return null;
    }

    @Override
    public JsonElement provide() {
        return null;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        @SerializedName(value="server")
        private final String IICOCHCICOCHROHHIHHHRCOICHOIHC;
        @SerializedName(value="world")
        private final String OOOIRORICRHROICHHRIRCIOCORRRCR;
        @SerializedName(value="name")
        private final String HICIRIRIHRIHRCIIICOCHRIHICCHOH;
        @SerializedName(value="sortIndex")
        private final Integer IORRCRROCICHORCCHROROOOIIICORH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3, Integer n) {
            super();
            this.IICOCHCICOCHROHHIHHHRCOICHOIHC = string;
            this.OOOIRORICRHROICHHRIRCIOCORRRCR = string2;
            this.HICIRIRIHRIHRCIIICOCHRIHICCHOH = string3;
            this.IORRCRROCICHORCCHROROOOIIICORH = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "server;world;name;sortIndex", "IICOCHCICOCHROHHIHHHRCOICHOIHC", "OOOIRORICRHROICHHRIRCIOCORRRCR", "HICIRIRIHRIHRCIIICOCHRIHICCHOH", "IORRCRROCICHORCCHROROOOIIICORH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "server;world;name;sortIndex", "IICOCHCICOCHROHHIHHHRCOICHOIHC", "OOOIRORICRHROICHHRIRCIOCORRRCR", "HICIRIRIHRIHRCIIICOCHRIHICCHOH", "IORRCRROCICHORCCHROROOOIIICORH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "server;world;name;sortIndex", "IICOCHCICOCHROHHIHHHRCOICHOIHC", "OOOIRORICRHROICHHRIRCIOCORRRCR", "HICIRIRIHRIHRCIIICOCHRIHICCHOH", "IORRCRROCICHORCCHROROOOIIICORH"}, this, object);
        }

        @SerializedName(value="server")
        public String CCCIHHIHRRHOROCIHHHHOOCCCOHOCI() {
            return this.IICOCHCICOCHROHHIHHHRCOICHOIHC;
        }

        @SerializedName(value="world")
        public String IRIHOCROCHHHHIRICOOCRCCOHCRRCR() {
            return this.OOOIRORICRHROICHHRIRCIOCORRRCR;
        }

        @SerializedName(value="name")
        public String name() {
            return this.HICIRIRIHRIHRCIIICOCHRIHICCHOH;
        }

        @SerializedName(value="sortIndex")
        public Integer ORCRCHCRHROCHRRROICIIORICHHIHR() {
            return this.IORRCRROCICHORCCHROROOOIIICORH;
        }
    }
}

