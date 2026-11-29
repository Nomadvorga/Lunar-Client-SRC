/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.GameProfileRepository
 *  com.mojang.authlib.ProfileLookupCallback
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.ProfileLookupCallback;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import lombok.Generated;

public class CORCRIRHROCICICHRHCIRCIHRHCIIO
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
OOOIOHCCCRHHIIRHHIORRIOIRORICO,
com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    static final private GameProfileRepository IOCOOHICOORHOCIOORHRRROHOOHIOI = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHROHHCOOOHRHHOHIRIRCHHHHHHHHH().createProfileRepository();
    final private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC COICIIHIHCROCOCCIIIRHCHCIIRROR = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    @Nullable
    static final private Method OIOIHRCHHIRICCOCCOCRHIHCOOHOCH;
    final private List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RRHOROIRICHROIHIRCOCOCRRIIOIRI = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
    final private Set<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HOIRHOCOOIROHHCCRRORRHICCIOCRH = new HashSet<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHRCHRIRHHICOOOOHIORCIOHCRRORH;
    private String CROOIOIRHCROCHHOHHHHRCOCHHCIOH = null;

    public CORCRIRHROCICICHRHCIRCIHRHCIIO() {
        super();
    }

    @Override
    protected Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RCRROOHROIHRCRIOHRRIRICOCHIHRI() {
        return new ConcurrentHashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
    }

    @Override
    public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
        return "saved_skins.json";
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (!this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.remove(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) {
            this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.add(0, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        }
        this.IHCROCCHOHCROIOHROOCOIOHHORHIO();
    }

    private void IHCROCCHOHCROIOHROOCOIOHHORHIO() {
        while (this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.size() > 8) {
            this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.remove(this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.size() - 1);
        }
        this.HOIRHOCOOIROHHCCRRORRHICCIOCRH.clear();
        this.HOIRHOCOOIROHHCCRRORRHICCIOCRH.addAll(this.RRHOROIRICHROIHIRCOCOCRRIIOIRI);
        this.ICRORRRHIRCRCOHCCRRIIHRHROIOIO();
    }

    public static boolean RHOOIOOIORIIOOICHOOIICOHORIIHI(UUID uUID) {
        return (uUID.hashCode() & 1) == 1;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHCCCOHRROCHOHHCCCHOORHHIOHOHO(String string) {
        GameProfile gameProfile = CORCRIRHROCICICHRHCIRCIHRHCIIO.OOHHOIRIHORIRICOCRRHOIRCHHOOIO(string);
        gameProfile = CORCRIRHROCICICHRHCIRCIHRHCIIO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(gameProfile);
        return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(gameProfile);
    }

    public static GameProfile OOHHOIRIHORIRICOCRRHOIRCHHOOIO(String string) {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19) {
            IOCOOHICOORHOCIOORHRRROHOOHIOI.findProfilesByNames(new String[]{string}, (ProfileLookupCallback)cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        } else {
            try {
                Class<?> clazz = Class.forName("com.mojang.authlib.Agent");
                IOCOOHICOORHOCIOORHRRROHOOHIOI.getClass().getDeclaredMethod("findProfilesByNames", String[].class, clazz, ProfileLookupCallback.class).invoke((Object)IOCOOHICOORHOCIOORHRRROHOOHIOI, new String[]{string}, clazz.getDeclaredField("MINECRAFT").get(null), cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception);
            }
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCIROHIOHHRIIRRCOCHORROHRHIRR();
    }

    public static GameProfile HRIIORRRCCIIHRRIOHOHHIHROCIOHI(GameProfile gameProfile) {
        MinecraftSessionService minecraftSessionService = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSessionService();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19) {
            gameProfile = minecraftSessionService.fetchProfile(gameProfile.getId(), true).profile();
        } else {
            try {
                gameProfile = (GameProfile)minecraftSessionService.getClass().getDeclaredMethod("fillProfileProperties", GameProfile.class, Boolean.TYPE).invoke((Object)minecraftSessionService, gameProfile, true);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception);
            }
        }
        return gameProfile;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COCCCIIOOIROHHOOOROORIRRCHHCIO() {
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession().bridge$getProfile());
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOOIOHCCCRHHIIRHHIORRIOIRORICO(GameProfile gameProfile) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = gameProfile.getId() != null && CORCRIRHROCICICHRHCIRCIHRHCIIO.RHOOIOOIORIIOOICHOOIICOHORIIHI(gameProfile.getId()) ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.SLIM : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CLASSIC;
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRRRCHORRHOHIIRRROCCHHCRHIRHHI() {
        return this.IHHHIOIOOIIHOCHOIRIRRIOIIIOHII(null);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHHHIOIOOIIHOCHOIRIRRIOIIIOHII(String string) {
        GameProfile gameProfile = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession().bridge$getProfile();
        if (gameProfile.getProperties().isEmpty()) {
            gameProfile = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCIOHCCRRICOHHIOOIRCRHRIIRIRC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(gameProfile, OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getProfileProperties());
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(gameProfile, (String)(string != null ? string : gameProfile.getName() + "'s skin"));
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRIHCRIRROOHHOHCCHOCIICHHIRRHR(GameProfile gameProfile) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(gameProfile, gameProfile.getName() + "'s skin");
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GameProfile gameProfile, String string) {
        MinecraftProfileTexture minecraftProfileTexture = CORCRIRHROCICICHRHCIRCIHRHCIIO.RRHICHRIRRRCORIIIOICHIOIROCCRO(gameProfile);
        if (minecraftProfileTexture != null) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = CORCRIRHROCICICHRHCIRCIHRHCIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(minecraftProfileTexture);
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(minecraftProfileTexture.getUrl(), iCOIIRIRRICCHHCCHRIHCHIROCOOHO, string);
            return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        }
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(gameProfile);
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(MinecraftProfileTexture minecraftProfileTexture) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CLASSIC;
        if ("slim".equals(minecraftProfileTexture.getMetadata("model"))) {
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.SLIM;
        }
        return iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    public static MinecraftProfileTexture RRHICHRIRRRCORIIIOICHIOIROCCRO(GameProfile gameProfile) {
        MinecraftProfileTexture minecraftProfileTexture;
        MinecraftSessionService minecraftSessionService = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSessionService();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 20) {
            minecraftProfileTexture = minecraftSessionService.getTextures(gameProfile).skin();
        } else {
            try {
                Map map = (Map)OIOIHRCHHIRICCOCCOCRHIHCOOHOCH.invoke((Object)minecraftSessionService, gameProfile, false);
                minecraftProfileTexture = (MinecraftProfileTexture)map.get(MinecraftProfileTexture.Type.SKIN);
            }
            catch (Exception exception) {
                throw new IllegalStateException("Failed to get textures for " + gameProfile.getName() + " from MinecraftSessionService", exception);
            }
        }
        return minecraftProfileTexture;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().computeIfAbsent(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getHash(), string -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        String string = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getUserFriendlyName() + "'s skin";
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getDefaultSkinUrl(), ICOIIRIRRICCHHCCHRIHCHIROCOOHO.SLIM, string));
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().remove(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getHash());
    }

    @Override
    public void init() {
        super.init();
        if (!this.IOHICCCIICRHRCRRRHROIHCOCIOICI()) {
            for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values()) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
            }
        }
    }

    @Override
    public void load(JsonObject jsonObject) {
        HashMap<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Integer> hashMap = new HashMap<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Integer>();
        this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.clear();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            String string = entry.getKey();
            if (entry.getValue().isJsonObject()) {
                JsonObject jsonObject2 = entry.getValue().getAsJsonObject();
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.valueOf(jsonObject2.get("type").getAsString().toUpperCase()), jsonObject2.get("name").getAsString());
                JsonElement jsonElement = jsonObject2.get("favoriteIndex");
                if (jsonElement != null) {
                    int n = jsonElement.getAsJsonPrimitive().getAsInt();
                    this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                    hashMap.put(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, n);
                }
            } else {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CLASSIC, "unnamed skin");
            }
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        }
        this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.sort(Comparator.comparing(hashMap::get));
        this.IHCROCCHOHCROIOHROOCOIOHHORHIO();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        this.ICRORRRHIRCRCOHCCRRIIHRHROIOIO();
        this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().values().forEach(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("type", oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORRHHORHCIOCCOHIOCHCHCCCHOCIIO().toString());
            jsonObject2.addProperty("name", oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getName());
            int n = this.RRHOROIRICHROIHIRCOCOCRRIIOIRI.indexOf(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
            if (n != -1) {
                jsonObject2.addProperty("favoriteIndex", n);
            }
            jsonObject.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getUrl(), jsonObject2);
        });
    }

    @Override
    public void close() {
        this.HHRCIRORROORRCRIICRRHCROCOHOOH();
    }

    public void ICRORRRHIRCRCOHCCRRIIHRHROIOIO() {
        if (this.CHRCHRIRHHICOOOOHIORCIOHCRRORH == null) {
            this.CHRCHRIRHHICOOOOHIORCIOHCRRORH = this.IRRRCHORRHOHIIRRROCCHHCRHIRHHI();
        }
        this.COICIIHIHCROCOCCIIIRHCHCIIRROR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("actual", this.CHRCHRIRHHICOOOOHIORCIOHCRRORH.provide());
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO[] iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values();
        JsonArray jsonArray = new JsonArray(iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray.length);
        for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO oOOIOHCCCRHHIIRHHIORRIOIRORICO : iCOIIRIRRICCHHCCHRIHCHIROCOOHOArray) {
            jsonArray.add(oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide());
        }
        this.COICIIHIHCROCOCCIIIRHCHCIIRROR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("skinTypes", jsonArray);
        Collection collection = this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().values();
        JsonArray jsonArray2 = new JsonArray(collection.size());
        Iterator iterator = collection.iterator();
        while (iterator.hasNext()) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)iterator.next();
            jsonArray2.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.provide());
        }
        this.COICIIHIHCROCOCCIIIRHCHCIIRROR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("savedSkins", jsonArray2);
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.CHRCHRIRHHICOOOOHIORCIOHCRRORH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.CROOIOIRHCROCHHOHHHHRCOCHHCIOH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORRHHORHCIOCCOHIOCHCHCCCHOCIIO().toString();
    }

    @Override
    @Generated
    public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return this.COICIIHIHCROCOCCIIIRHCHCIIRROR;
    }

    @Generated
    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RIRCRCOIIRCIRROCICIOOROHIICHHO() {
        return this.RRHOROIRICHROIHIRCOCOCRRIIOIRI;
    }

    @Generated
    public Set<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OCRIRIORRRROCIIHRCCIHIOCICOOOO() {
        return this.HOIRHOCOOIROHHCCRRORRHICCIOCRH;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRHCCICHOHRRHCORIOHHICCCHCCOOO() {
        return this.CHRCHRIRHHICOOOOHIORCIOHCRRORH;
    }

    @Generated
    public void HRRCCCRRRIIOIIHROHICOOIIHCRROC(String string) {
        this.CROOIOIRHCROCHHOHHHHRCOCHHCIOH = string;
    }

    @Generated
    public String IHIIRHCHHIHIHCCRCCHOCIOHHIHCCH() {
        return this.CROOIOIRHCROCHHOHHHHRCOCHHCIOH;
    }

    static {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 20) {
            OIOIHRCHHIRICCOCCOCRHIHCOOHOCH = null;
        } else {
            try {
                OIOIHRCHHIRICCOCCOCRHIHCOOHOCH = MinecraftSessionService.class.getDeclaredMethod("getTextures", GameProfile.class, Boolean.TYPE);
            }
            catch (Exception exception) {
                throw new IllegalStateException("Failed to initialized SavedSkinManager", exception);
            }
        }
    }
}

