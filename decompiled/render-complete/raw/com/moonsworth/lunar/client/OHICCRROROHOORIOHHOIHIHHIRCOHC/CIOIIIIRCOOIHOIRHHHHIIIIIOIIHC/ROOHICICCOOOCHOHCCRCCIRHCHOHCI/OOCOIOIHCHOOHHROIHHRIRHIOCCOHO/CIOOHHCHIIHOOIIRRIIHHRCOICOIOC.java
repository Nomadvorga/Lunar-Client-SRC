/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.UUID;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    @SerializedName(value="id")
    final UUID HRORIOROICHOCICIIHOICOHRHCHOOR = UUID.randomUUID();
    @SerializedName(value="recorderVersion")
    int HIHOICOIRHHHCHIHIOCIICHHHOCOHH = 0;
    @SerializedName(value="rewindProtocolVersion")
    final int CHHCHHICCOOICROOOHOCCRIIIRCCCC = 0;
    @SerializedName(value="minecraftVersion")
    String IHIHICCCCHRHHOHICICOIHCCIRRIII = "Unknown";
    @SerializedName(value="minecraftProtocolVersion")
    int CRCHRIIRIIOIHHHCRROHICHRCOIRHI = -1;
    @SerializedName(value="duration")
    long duration = -1L;
    @SerializedName(value="timestamp")
    long timestamp = -1L;
    @SerializedName(value="markers")
    List<Long> markers = new ArrayList<Long>();
    @SerializedName(value="snapshots")
    TreeMap<Long, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HRHCCOIOICCRCCHCIIRHOOHHHIIOHC = new TreeMap();
    @SerializedName(value="playerName")
    String playerName = "Unknown";
    @SerializedName(value="playerUUID")
    UUID RRCOCHHHCCRCHOHIIHROOHICIHICCH = null;
    @SerializedName(value="locations")
    Map<String, String> ORRCOHOIOHCHRIOCROROOICRRIOIOH = new LinkedHashMap<String, String>();
    @SerializedName(value="shadow")
    boolean shadow = false;
    @SerializedName(value="externalMods")
    Map<String, String> OICOIROHOOROOOOCHCOHIICICOHIHO = new HashMap<String, String>();
    @SerializedName(value="mainCompression")
    com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOCRRRICHOHCCRRICHRCIRHHIIRIHC = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ZLIB;
    @SerializedName(value="snapshotsCompression")
    com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHORICRCHCIORRRCHCIHROROIHHCIH = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ZLIB;

    public long HORCOCCRIOHRHCIHIORHRRHICCIHCI() {
        if (this.HRHCCOIOICCRCCHCIIRHOOHHHIIOHC.isEmpty()) {
            return this.duration;
        }
        return this.duration - this.HRHCCOIOICCRCCHCIIRHOOHHHIIOHC.firstKey();
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Generated
    public UUID getId() {
        return this.HRORIOROICHOCICIIHOICOHRHCHOOR;
    }

    @Generated
    public int ROHOOOCCCRICHRRRRICIIIHOOHOORC() {
        return this.HIHOICOIRHHHCHIHIOCIICHHHOCOHH;
    }

    @Generated
    public int ORHOIHIRICIHICRCCHHIIHIRHRRCOI() {
        Objects.requireNonNull(this);
        return 0;
    }

    @Generated
    public String COCCOICCHCIOHCHHOHOCIHOHOICIIH() {
        return this.IHIHICCCCHRHHOHICICOIHCCIRRIII;
    }

    @Generated
    public int IHIIRICIRHRIRIOROCOIOHCRHHRIRR() {
        return this.CRCHRIIRIIOIHHHCRROHICHRCOIRHI;
    }

    @Generated
    public long IRCHIHICCOCIROHHOORRRRIROIICIO() {
        return this.duration;
    }

    @Generated
    public long getTimestamp() {
        return this.timestamp;
    }

    @Generated
    public List<Long> getMarkers() {
        return this.markers;
    }

    @Generated
    public TreeMap<Long, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ICOHHIORRCCIRIIIORHRIIIRCOHIIR() {
        return this.HRHCCOIOICCRCCHCIIRHOOHHHIIOHC;
    }

    @Generated
    public String getPlayerName() {
        return this.playerName;
    }

    @Generated
    public UUID IRRCHIHIOOROCRIRCOCHIRHHROOOCC() {
        return this.RRCOCHHHCCRCHOHIIHROOHICIHICCH;
    }

    @Generated
    public Map<String, String> CHCCHCIORHRCHOOIIOORCIROCRHORC() {
        return this.ORRCOHOIOHCHRIOCROROOICRRIOIOH;
    }

    @Generated
    public boolean OHOOCHCRROHRHCRRHOHOOCHHRHOHRC() {
        return this.shadow;
    }

    @Generated
    public Map<String, String> HOOROHHRROCHOIOCHRHRROHHHOIIRR() {
        return this.OICOIROHOOROOOOCHCOHIICICOHIHO;
    }

    @Generated
    public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOORCOCRRHCCCRHHIOHCCHCIRRCHRI() {
        return this.HOCRRRICHOHCCRRICHRCIRHHIIRIHC;
    }

    @Generated
    public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIIICHOCIICHOHOIHIIORIICOICCIO() {
        return this.OHORICRCHCIORRRCHCIHROROIHHCIH;
    }

    @Generated
    public void HHOOHHCICIICOHRRCORRHIOOCORHII(int n) {
        this.HIHOICOIRHHHCHIHIOCIICHHHOCOHH = n;
    }

    @Generated
    public void COCICIOHOOIIHHHIRCHORHIIHOHRIR(String string) {
        this.IHIHICCCCHRHHOHICICOIHCCIRRIII = string;
    }

    @Generated
    public void RIHOOHIRHCIOROHICIIRRRHOICHOCC(int n) {
        this.CRCHRIIRIIOIHHHCRROHICHRCOIRHI = n;
    }

    @Generated
    public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(long l) {
        this.duration = l;
    }

    @Generated
    public void setTimestamp(long l) {
        this.timestamp = l;
    }

    @Generated
    public void CROHIIIHCIROOIIIRHORHOIIHOICHO(List<Long> list) {
        this.markers = list;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TreeMap<Long, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> treeMap) {
        this.HRHCCOIOICCRCCHCIIRHOOHHHIIOHC = treeMap;
    }

    @Generated
    public void setPlayerName(String string) {
        this.playerName = string;
    }

    @Generated
    public void RRIIHIRHRCOROIRHHIRRIROHCOCRRH(UUID uUID) {
        this.RRCOCHHHCCRCHOHIIHROOHICIHICCH = uUID;
    }

    @Generated
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Map<String, String> map) {
        this.ORRCOHOIOHCHRIOCROROOICRRIOIOH = map;
    }

    @Generated
    public void setShadow(boolean bl) {
        this.shadow = bl;
    }

    @Generated
    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Map<String, String> map) {
        this.OICOIROHOOROOOOCHCOHIICICOHIHO = map;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HOCRRRICHOHCCRRICHRCIRHHIIRIHC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.OHORICRCHCIORRRCHCIHROROIHHCIH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.canEqual(this)) {
            return false;
        }
        if (this.ROHOOOCCCRICHRRRRICIIIHOOHOORC() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHOOOCCCRICHRRRRICIIIHOOHOORC()) {
            return false;
        }
        if (this.ORHOIHIRICIHICRCCHHIIHIRHRRCOI() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHOIHIRICIHICRCCHHIIHIRHRRCOI()) {
            return false;
        }
        if (this.IHIIRICIRHRIRIOROCOIOHCRHHRIRR() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHIIRICIRHRIRIOROCOIOHCRHHRIRR()) {
            return false;
        }
        if (this.IRCHIHICCOCIROHHOORRRRIROIICIO() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRCHIHICCOCIROHHOORRRRIROIICIO()) {
            return false;
        }
        if (this.getTimestamp() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getTimestamp()) {
            return false;
        }
        if (this.OHOOCHCRROHRHCRRHOHOOCHHRHOHRC() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHOOCHCRROHRHCRRHOHOOCHHRHOHRC()) {
            return false;
        }
        UUID uUID = this.getId();
        UUID uUID2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId();
        if (uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2)) {
            return false;
        }
        String string = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH();
        String string2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCCOICCHCIOHCHHOHOCIHOHOICIIH();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        List<Long> list = this.getMarkers();
        List<Long> list2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMarkers();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        TreeMap<Long, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> treeMap = this.ICOHHIORRCCIRIIIORHRIIIRCOHIIR();
        TreeMap<Long, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> treeMap2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOHHIORRCCIRIIIORHRIIIRCOHIIR();
        if (treeMap == null ? treeMap2 != null : !((Object)treeMap).equals(treeMap2)) {
            return false;
        }
        String string3 = this.getPlayerName();
        String string4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPlayerName();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        UUID uUID3 = this.IRRCHIHIOOROCRIRCOCHIRHHROOOCC();
        UUID uUID4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRRCHIHIOOROCRIRCOCHIRHHROOOCC();
        if (uUID3 == null ? uUID4 != null : !((Object)uUID3).equals(uUID4)) {
            return false;
        }
        Map<String, String> map = this.CHCCHCIORHRCHOOIIOORCIROCRHORC();
        Map<String, String> map2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCCHCIORHRCHOOIIOORCIROCRHORC();
        if (map == null ? map2 != null : !((Object)map).equals(map2)) {
            return false;
        }
        Map<String, String> map3 = this.HOOROHHRROCHOIOCHRHRROHHHOIIRR();
        Map<String, String> map4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOOROHHRROCHOIOCHRHRROHHHOIIRR();
        if (map3 == null ? map4 != null : !((Object)map3).equals(map4)) {
            return false;
        }
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = this.HOORCOCRRHCCCRHHIOHCCHCIRRCHRI();
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOORCOCRRHCCCRHHIOHCCHCIRRCHRI();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == null ? cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 != null : !((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2)).equals((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3)) {
            return false;
        }
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC4 = this.HIIICHOCIICHOHOIHIIORIICOICCIO();
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC5 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIIICHOCIICHOHOIHIIORIICOICCIO();
        return !(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC4 == null ? cIOOHHCHIIHOOIIRRIIHHRCOICOIOC5 != null : !((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC4)).equals((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC5));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.ROHOOOCCCRICHRRRRICIIIHOOHOORC();
        n2 = n2 * 59 + this.ORHOIHIRICIHICRCCHHIIHIRHRRCOI();
        n2 = n2 * 59 + this.IHIIRICIRHRIRIOROCOIOHCRHHRIRR();
        long l = this.IRCHIHICCOCIROHHOORRRRIROIICIO();
        n2 = n2 * 59 + (int)(l >>> 32 ^ l);
        long l2 = this.getTimestamp();
        n2 = n2 * 59 + (int)(l2 >>> 32 ^ l2);
        n2 = n2 * 59 + (this.OHOOCHCRROHRHCRRHOHOOCHHRHOHRC() ? 79 : 97);
        UUID uUID = this.getId();
        n2 = n2 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
        String string = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        List<Long> list = this.getMarkers();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        TreeMap<Long, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> treeMap = this.ICOHHIORRCCIRIIIORHRIIIRCOHIIR();
        n2 = n2 * 59 + (treeMap == null ? 43 : ((Object)treeMap).hashCode());
        String string2 = this.getPlayerName();
        n2 = n2 * 59 + (string2 == null ? 43 : string2.hashCode());
        UUID uUID2 = this.IRRCHIHIOOROCRIRCOCHIRHHROOOCC();
        n2 = n2 * 59 + (uUID2 == null ? 43 : ((Object)uUID2).hashCode());
        Map<String, String> map = this.CHCCHCIORHRCHOOIIOORCIROCRHORC();
        n2 = n2 * 59 + (map == null ? 43 : ((Object)map).hashCode());
        Map<String, String> map2 = this.HOOROHHRROCHOIOCHRHRROHHHOIIRR();
        n2 = n2 * 59 + (map2 == null ? 43 : ((Object)map2).hashCode());
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HOORCOCRRHCCCRHHIOHCCHCIRRCHRI();
        n2 = n2 * 59 + (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? 43 : ((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)).hashCode());
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = this.HIIICHOCIICHOHOIHIIORIICOICCIO();
        n2 = n2 * 59 + (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == null ? 43 : ((Object)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2)).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "RewindMetadata(id=" + String.valueOf(this.getId()) + ", recorderVersion=" + this.ROHOOOCCCRICHRRRRICIIIHOOHOORC() + ", rewindProtocolVersion=" + this.ORHOIHIRICIHICRCCHHIIHIRHRRCOI() + ", minecraftVersion=" + this.COCCOICCHCIOHCHHOHOCIHOHOICIIH() + ", minecraftProtocolVersion=" + this.IHIIRICIRHRIRIOROCOIOHCRHHRIRR() + ", duration=" + this.IRCHIHICCOCIROHHOORRRRIROIICIO() + ", timestamp=" + this.getTimestamp() + ", markers=" + String.valueOf(this.getMarkers()) + ", snapshots=" + String.valueOf(this.ICOHHIORRCCIRIIIORHRIIIRCOHIIR()) + ", playerName=" + this.getPlayerName() + ", playerUUID=" + String.valueOf(this.IRRCHIHIOOROCRIRCOCHIRHHROOOCC()) + ", locations=" + String.valueOf(this.CHCCHCIORHRCHOOIIOORCIROCRHORC()) + ", shadow=" + this.OHOOCHCRROHRHCRRHOHOOCHHRHOHRC() + ", externalMods=" + String.valueOf(this.HOOROHHRROCHOIOCHRHRROHHHOIIRR()) + ", mainCompression=" + String.valueOf((Object)this.HOORCOCRRHCCCRHHIOHCCHCIRRCHRI()) + ", snapshotsCompression=" + String.valueOf((Object)this.HIIICHOCIICHOHOIHIIORIICOICCIO()) + ")";
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        @SerializedName(value="position")
        private final long CORRIIOROCORHOCCOOCOCRIHCRICCR;
        @SerializedName(value="uuid")
        private final String RIROIROCHROHHOIRHRIHRHORCOICCO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, String string) {
            super();
            this.CORRIIOROCORHOCCOOCOCRIHCRICCR = l;
            this.RIROIROCHROHHOIRHRIHRHORCOICCO = string;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "position;uuid", "CORRIIOROCORHOCCOOCOCRIHCRICCR", "RIROIROCHROHHOIRHRIHRHORCOICCO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "position;uuid", "CORRIIOROCORHOCCOOCOCRIHCRICCR", "RIROIROCHROHHOIRHRIHRHORCOICCO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "position;uuid", "CORRIIOROCORHOCCOOCOCRIHCRICCR", "RIROIROCHROHHOIRHRIHRHORCOICCO"}, this, object);
        }

        @SerializedName(value="position")
        public long position() {
            return this.CORRIIOROCORHOCCOOCOCRIHCRICCR;
        }

        @SerializedName(value="uuid")
        public String uuid() {
            return this.RIROIROCHROHHOIRHRIHRHORCOICCO;
        }
    }
}

