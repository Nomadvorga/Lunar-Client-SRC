/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.common.v1.Location;
import com.lunarclient.common.v1.RadioInfo;
import com.lunarclient.common.v1.RadioTrack;
import com.lunarclient.common.v1.UserSocial;
import com.lunarclient.websocket.friend.v1.FriendSocials;
import com.lunarclient.websocket.hostedworld.v1.Joinability;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.CROHOCIHCIORCIRRCHOHHRORIOHRHH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.UUID;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private UUID COCIHROHOHCHIOOCCCRHOHCHCRCROH;
    private String name;
    private String CICRCICHIOIOCIRRHIOOCCOIHOOIOO;
    private Location COORHCHOHRCRCCCHCCRRRCORCROHOI;
    private com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OROCIORHCCIOIOCHRIRRCHIORRCIHO;
    private long OHHCHHCHHIRRHIRIRCRORRRCOICOOH;
    @Nullable
    private Instant IRICRIHRIIORHRHHIOROIROCCCICII;
    @Nullable
    private FriendSocials HROHOCOIOCCOCRHRICHIOORRRCIHCH;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO HCHOHHOHCRHHIHRRCOCIOCOORICIRH = RRHICHRIRRRCORIIIOICHIOIROCCRO.OFFLINE;
    private Joinability CCRCHRHIIIROHIRIOORIRCOOOHIOIH;
    private boolean HRORRCOCRIOOOROHROCCCCIIIIHCRI;
    private long durationMs;
    private int color = -1;
    private long OCORHOOHHIICOOCIRCORIIRIHHHIIO;
    private COCRHOOHOCCIIRORRHHCRCHOHHCHCI CIHIIORRIRIICRHCCIOIROIHRHIICC;
    private COCRHOOHOCCIIRORRHHCRCHOHHCHCI IORORORIOCOHRORHHIHCOHRHCCCHIO;
    private long RIRICHHCIOCCRHIHOHRRICCOCIIOHR;
    private long HHIOHCOCCOCHIHHORHIHCOOHCCHOHO;
    @Nullable
    private String RHOHHHHIIIRROHCOIHROHCIROROCOC;
    @Nullable
    private Component RCOIHHOCHHHCCCOHCIHCIHOIHRRORO;
    @Nullable
    private RadioInfo CRCCOHHROIORHCCRCOCOIRIOIROORC;
    private int HOORCORCIORCOHHIHHCCROOOIRRIHR;
    private int IHIHHIRICCOIOOOOIROIOORHOOCHII;
    @Nullable
    private com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCROCHOICORCROHOHRCIOIIRRHRRHR;
    @Nullable
    private String rank;
    private boolean RHHIIHHRHHIRIHRCCHCIIHORORHOOI;
    private boolean HOHIIIRRIOROHCOOIRRHOCIOORHRRO;
    private boolean HOOORIIICIOIRRHICRIHHICCICROCR;
    private String RICOHHHIOOOIRORIICHIICHHOHOIIR = "steve.png";

    @Deprecated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID) {
        super();
        this.COCIHROHOHCHIOOCCCRHOHCHCRCROH = uUID;
        this.OHIOIHICRIRIHROIOCOHRCCCOOOCCO();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID, String string) {
        this(uUID);
        this.setName(string);
    }

    public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) {
        this.CIHIIORRIRIICRHCCIOIROIHRHIICC = this.IORORORIOCOHRORHHIHCOHRHCCCHIO == null ? cOCRHOOHOCCIIRORRHHCRCHOHHCHCI : this.IORORORIOCOHRORHHIHCOHRHCCCHIO;
        this.IORORORIOCOHRORHHIHCOHRHCCCHIO = cOCRHOOHOCCIIRORRHHCRCHOHHCHCI;
        long l = System.currentTimeMillis();
        if (this.RIRICHHCIOCCRHIHOHRRICCOCIIOHR != 0L) {
            this.HHIOHCOCCOCHIHHORHIHCOOHCCHOHO = l - this.RIRICHHCIOCCRHIHOHRRICCOCIIOHR;
        }
        this.RIRICHHCIOCCRHIHOHRRICCOCIIOHR = l;
    }

    public void ORIHHHHHCIIRHCICCRORCRRHRRIRCC() {
        this.CIHIIORRIRIICRHCCIOIROIHRHIICC = null;
        this.IORORORIOCOHRORHHIHCOHRHCCCHIO = null;
    }

    public double RCCOCOROOOHRRIOICOIORIRRRRRORC() {
        if (this.HHIOHCOCCOCHIHHORHIHCOOHCCHOHO <= 0L) {
            return 1.0;
        }
        double d = System.currentTimeMillis() - this.RIRICHHCIOCCRHIHOHRRICCOCIIOHR;
        return Math.min(1.0, d / (double)this.HHIOHCOCCOCHIHHORHIHCOOHCCHOHO);
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        this.HCHOHHOHCRHHIHRRCOCIOCOORICIRH = rRHICHRIRRRCORIIIOICHIOIROCCRO;
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC() != null && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO() != null && this == OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHRIIIRRHCIHROHICRHROCHRRORRRI()) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO().OIHORHCRHIIHROHCIHIIIICCRIOORI().CRIHCRIRROOHHOHCCHOCIICHHIRRHR("onlineStatus", rRHICHRIRRRCORIIIOICHIOIROCCRO.getName());
        }
    }

    public int OOOOIRCRHRIRHRHOCOIOICIIHRCOOR() {
        int n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HCHOHHOHCRHHIHRRCOCIOCOORICIRH);
        return n;
    }

    public boolean OHHRRHORHRRHCRIROROHRCIOHRHRHR() {
        return this.HCHOHHOHCRHHIHRRCOCIOCOORICIRH != RRHICHRIRRRCORIIIOICHIOIROCCRO.OFFLINE;
    }

    public static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        if (rRHICHRIRRRCORIIIOICHIOIROCCRO == null) {
            return -4210753;
        }
        return switch (rRHICHRIRRRCORIIIOICHIOIROCCRO) {
            default -> throw new IncompatibleClassChangeError();
            case RRHICHRIRRRCORIIIOICHIOIROCCRO.AWAY -> -5991424;
            case RRHICHRIRRRCORIIIOICHIOIROCCRO.BUSY -> -904879;
            case RRHICHRIRRRCORIIIOICHIOIROCCRO.INVISIBLE, RRHICHRIRRRCORIIIOICHIOIROCCRO.OFFLINE -> -4210753;
            case RRHICHRIRRRCORIIIOICHIOIROCCRO.ONLINE -> -12209557;
        };
    }

    public void setName(String string) {
        this.name = string;
        this.CICRCICHIOIOCIRRHIOOCCOIHOOIOO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(string);
    }

    private void OHIOIHICRIRIHROIOCOHRCCCOOOCCO() {
        String string = this.COCIHROHOHCHIOOCCCRHOHCHCRCROH.toString() + ".png";
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.IOORIOOCORORRHHCHIHOHHRCICHRRR;
        try {
            Files.createDirectories(path, new FileAttribute[0]);
        }
        catch (IOException iOException) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Loading Avatars");
            return;
        }
        File[] fileArray = path.toFile().listFiles();
        if (fileArray == null) {
            return;
        }
        if (Arrays.stream(fileArray).noneMatch(file -> file.getName().equals(string))) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("WebOSR", (Object)("Avatar doesn't exist, download: " + string), new Object[0]);
            new Thread(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this)).start();
        } else {
            this.HIRORCRIIHIOCHHHOCHHICRROICCHH(string);
        }
    }

    @CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(value="friends")
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO ROROCRCHHOHIOICROIHROIHIOIOHIH() {
        return () -> {
            Object object;
            Object object2;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("uuid", this.COCIHROHOHCHIOOCCCRHOHCHCRCROH.toString());
            jsonObject.addProperty("file", this.RICOHHHIOOOIRORIICHIICHHOHOIIR);
            jsonObject.addProperty("formattedName", this.name);
            jsonObject.addProperty("name", this.CICRCICHIOIOCIRRHIOOCCOIHOOIOO);
            jsonObject.addProperty("online", this.HCHOHHOHCRHHIHRRCOCIOCOORICIRH.getName());
            jsonObject.addProperty("version", this.OROCIORHCCIOIOCHRIRRCHIORRCIHO == null ? null : this.OROCIORHCCIOIOCHRIRRCHIORRCIHO.HRCIRHOCOCHHOHOCCIHICCHOOOHIHC());
            jsonObject.add("statusDetails", CROHOCIHCIORCIRRCHOHHRORIOHRHH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.COCIHROHOHCHIOOCCCRHOHCHCRCROH, this.COORHCHOHRCRCCCHCCRRRCORCROHOI, this.HCHOHHOHCRHHIHRRCOCIOCOORICIRH, this.OHHCHHCHHIRRHIRIRCRORRRCOICOOH));
            jsonObject.addProperty("invitedMeToHostedWorld", this.HRORRCOCRIOOOROHROCCCCIIIIHCRI);
            jsonObject.addProperty("hostedWorldJoinability", this.CCRCHRHIIIROHIRIOORIRCOOOHIOIH != null ? this.CCRCHRHIIIROHIRIOORIRCOOOHIOIH.name() : Joinability.JOINABILITY_UNSPECIFIED.name());
            jsonObject.addProperty("canJoinServer", this.getLocation() != null && this.getLocation().getLocationCase() == Location.LocationCase.PUBLIC_SERVER);
            if (this.CRCCOHHROIORHCCRCOCOIRIOIROORC != null && !this.CRCCOHHROIORHCCRCOCOIRIOIROORC.getTrack().getTitle().isEmpty()) {
                object2 = this.CRCCOHHROIORHCCRCOCOIRIOIROORC.getTrack();
                jsonObject.addProperty("isRadioPlaying", true);
                jsonObject.addProperty("radioTitle", ((RadioTrack)object2).getTitle());
                jsonObject.addProperty("radioArtist", String.join((CharSequence)", ", ((RadioTrack)object2).getArtistNamesList()));
                jsonObject.addProperty("radioCoverArt", ((RadioTrack)object2).getImageUrl());
            } else {
                jsonObject.addProperty("isRadioPlaying", false);
            }
            if (this.RCROCHOICORCROHOHRCIOIIRRHRRHR != null) {
                jsonObject.add("badge", this.RCROCHOICORCROHOHRCIOIIRRHRRHR.RIOHOIRRRCCHRIOOHOOCORHIHCHRCC());
            }
            if (this.rank != null) {
                jsonObject.addProperty("rank", this.rank);
            }
            object2 = new JsonObject();
            ((JsonObject)object2).addProperty("isLunarPlus", this.HOORCORCIORCOHHIHHCCROOOIRRIHR != 0);
            ((JsonObject)object2).addProperty("plusColor", String.format("#%06X", 0xFFFFFF & this.ICOIHHIROHOOIHICHORCCCOCHORRRH()));
            ((JsonObject)object2).addProperty("logoColor", String.format("#%06X", 0xFFFFFF & this.HHOHORCRHHHOOCCRORORORHIHIIHII()));
            jsonObject.add("lunarPlus", (JsonElement)object2);
            jsonObject.addProperty("pinned", this.HOOORIIICIOIRRHICRIHHICCICROCR);
            if (this.IRICRIHRIIORHRHHIOROIROCCCICII != null && this.IRICRIHRIIORHRHHIOROIROCCCICII.toEpochMilli() > 0L) {
                object = LocalDateTime.ofInstant(this.IRICRIHRIIORHRHHIOROIROCCCICII, ZoneId.systemDefault());
                jsonObject.addProperty("friendsSince", ((LocalDateTime)object).format(OCOIRIOIHHHOOIRICRIOCRORIIOROI.ORHIIHOHHCRRHIIIHHCCOORCHIIIRO));
            }
            if (this.HROHOCOIOCCOCRHRICHIOORRRCIHCH != null) {
                object = new JsonObject();
                ((JsonObject)object).addProperty("hidden", this.HROHOCOIOCCOCRHRICHIOORRRCIHCH.getHidden());
                JsonArray jsonArray = new JsonArray();
                for (UserSocial userSocial : this.HROHOCOIOCCOCRHRICHIOORRRCIHCH.getLinkedList()) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("platform", userSocial.getPlatform().name());
                    jsonObject2.addProperty("username", userSocial.getUsername());
                    jsonObject2.addProperty("avatar", userSocial.getAvatar());
                    jsonArray.add(jsonObject2);
                }
                ((JsonObject)object).add("linked", jsonArray);
                jsonObject.add("socials", (JsonElement)object);
            }
            return jsonObject;
        };
    }

    @Generated
    public UUID OHOCHHIRIOHRROOHICCRIROIIROCRR() {
        return this.COCIHROHOHCHIOOCCCRHOHCHCRCROH;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String ICHHHRROOHHHOOOHRICIOHHORRIHRI() {
        return this.CICRCICHIOIOCIRRHIOOCCOIHOOIOO;
    }

    @Generated
    public Location getLocation() {
        return this.COORHCHOHRCRCCCHCCRRRCORCROHOI;
    }

    @Generated
    public com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHRCHOCRRCHHCOIHCHRIICRCRICROH() {
        return this.OROCIORHCCIOIOCHRIRRCHIORRCIHO;
    }

    @Generated
    public long RIHRHOIICOCOIORCHRRCRCHIRIHOOI() {
        return this.OHHCHHCHHIRRHIRIRCRORRRCOICOOH;
    }

    @Nullable
    @Generated
    public Instant RIHOCORRCRCROIOORCIOIICHOICICC() {
        return this.IRICRIHRIIORHRHHIOROIROCCCICII;
    }

    @Nullable
    @Generated
    public FriendSocials ICCIOHHOCHCHIRHCOOIHORRHOIIIRO() {
        return this.HROHOCOIOCCOCRHRICHIOORRRCIHCH;
    }

    @Generated
    public RRHICHRIRRRCORIIIOICHIOIROCCRO CRROCRCIHORRHOOIHHCCHCHHOHORRI() {
        return this.HCHOHHOHCRHHIHRRCOCIOCOORICIRH;
    }

    @Generated
    public Joinability getHostedWorldJoinability() {
        return this.CCRCHRHIIIROHIRIOORIRCOOOHIOIH;
    }

    @Generated
    public boolean HOCROHIHOCHHOOHCHCCRCHHCRIIOCH() {
        return this.HRORRCOCRIOOOROHROCCCCIIIIHCRI;
    }

    @Generated
    public long getDurationMs() {
        return this.durationMs;
    }

    @Generated
    public int getColor() {
        return this.color;
    }

    @Generated
    public long RRICCCHHICORRORRIHHIOORRIHOOHI() {
        return this.OCORHOOHHIICOOCIRCORIIRIHHHIIO;
    }

    @Generated
    public COCRHOOHOCCIIRORRHHCRCHOHHCHCI ORCORRHOOOIRCIRRORHHOCIOIRCHIH() {
        return this.CIHIIORRIRIICRHCCIOIROIHRHIICC;
    }

    @Generated
    public COCRHOOHOCCIIRORRHHCRCHOHHCHCI ROIHCCCRHCORIIIOCHHOHRRRICCHHI() {
        return this.IORORORIOCOHRORHHIHCOHRHCCCHIO;
    }

    @Generated
    public long IIORICIRHHHIRRROOHCOHRHHORCCRI() {
        return this.RIRICHHCIOCCRHIHOHRRICCOCIIOHR;
    }

    @Generated
    public long HHIRROCHOOIOCORRICHIHCIRIRIORR() {
        return this.HHIOHCOCCOCHIHHORHIHCOOHCCHOHO;
    }

    @Nullable
    @Generated
    public String HOHRHIOOOCROHRIICCCCHOHRCRCOHO() {
        return this.RHOHHHHIIIRROHCOIHROHCIROROCOC;
    }

    @Nullable
    @Generated
    public Component COCCCOHHOCOCRCCIOORHIICIHHRIOI() {
        return this.RCOIHHOCHHHCCCOHCIHCIHOIHRRORO;
    }

    @Nullable
    @Generated
    public RadioInfo getRadioInfo() {
        return this.CRCCOHHROIORHCCRCOCOIRIOIROORC;
    }

    @Generated
    public int ICOIHHIROHOOIHICHORCCCOCHORRRH() {
        return this.HOORCORCIORCOHHIHHCCROOOIRRIHR;
    }

    @Generated
    public int HHOHORCRHHHOOCCRORORORHIHIIHII() {
        return this.IHIHHIRICCOIOOOOIROIOORHOOCHII;
    }

    @Nullable
    @Generated
    public com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOHRIHCCHICIHHHIIHOIHOHHIHRRRH() {
        return this.RCROCHOICORCROHOHRCIOIIRRHRRHR;
    }

    @Nullable
    @Generated
    public String IHCHICCOIOOCRIHIHCCHIICCRCORCI() {
        return this.rank;
    }

    @Generated
    public boolean RIOIIHRCOIOCRHCHHCOHHORHHRORCH() {
        return this.RHHIIHHRHHIRIHRCCHCIIHORORHOOI;
    }

    @Generated
    public boolean OORHCIOIOROHHCCIIHCHRICIRRHCHC() {
        return this.HOHIIIRRIOROHCOOIRRHOCIOORHRRO;
    }

    @Generated
    public boolean CHOIRIIOHICOOHCOIRHOCCHCCCRROR() {
        return this.HOOORIIICIOIRRHICRIHHICCICROCR;
    }

    @Generated
    public String RIHOOIOICOHCRHORHOHCCHORCORROI() {
        return this.RICOHHHIOOOIRORIICHIICHHOHOIIR;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Location location) {
        this.COORHCHOHRCRCCCHCCRRRCORCROHOI = location;
    }

    @Generated
    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.OROCIORHCCIOIOCHRIRRCHIORRCIHO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public void HCCROCCCIOOCIORICICOICCCCIIIOI(long l) {
        this.OHHCHHCHHIRRHIRIRCRORRRCOICOOH = l;
    }

    @Generated
    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(@Nullable Instant instant) {
        this.IRICRIHRIIORHRHHIOROIROCCCICII = instant;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable FriendSocials friendSocials) {
        this.HROHOCOIOCCOCRHRICHIOORRRCIHCH = friendSocials;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Joinability joinability) {
        this.CCRCHRHIIIROHIRIOORIRCOOOHIOIH = joinability;
    }

    @Generated
    public void IHORIIIOCHRCRIROCRHCHCRHIRRIIO(boolean bl) {
        this.HRORRCOCRIOOOROHROCCCCIIIIHCRI = bl;
    }

    @Generated
    public void setDurationMs(long l) {
        this.durationMs = l;
    }

    @Generated
    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int n) {
        this.color = n;
    }

    @Generated
    public void ICIRHCORRIORIIHIHICIIIHIOROHRC(long l) {
        this.OCORHOOHHIICOOCIRCORIIRIHHHIIO = l;
    }

    @Generated
    public void IHCORIRCHCIHRIRHRCCORCIOROORHO(@Nullable String string) {
        this.RHOHHHHIIIRROHCOIHROHCIROROCOC = string;
    }

    @Generated
    public void HHIICHROIRHHCIRCIIOCOOHICCRIOC(@Nullable Component component) {
        this.RCOIHHOCHHHCCCOHCIHCIHOIHRRORO = component;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable RadioInfo radioInfo) {
        this.CRCCOHHROIORHCCRCOCOIRIOIROORC = radioInfo;
    }

    @Generated
    public void CICOHICROHIIIHCOIIROCCICOHOIHI(int n) {
        this.HOORCORCIORCOHHIHHCCROOOIRRIHR = n;
    }

    @Generated
    public void HCIHCHOIRHICOHOIRCIHCRCICRRCOO(int n) {
        this.IHIHHIRICCOIOOOOIROIOORHOOCHII = n;
    }

    @Generated
    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@Nullable com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.RCROCHOICORCROHOHRCIOIIRRHRRHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public void RROOORRICRROHHROORHRRIOOCRRCOH(@Nullable String string) {
        this.rank = string;
    }

    @Generated
    public void OIROHRRIROOOROOHRRHCICHOHRIIIR(boolean bl) {
        this.RHHIIHHRHHIRIHRCCHCIIHORORHOOI = bl;
    }

    @Generated
    public void ORHOOCHHOHCOIHHIOHRICRIHCIOHHH(boolean bl) {
        this.HOHIIIRRIOROHCOOIRRHOCIOORHRRO = bl;
    }

    @Generated
    public void IRHCIOORICHCIHORHRIICCOOHIRCCO(boolean bl) {
        this.HOOORIIICIOIRRHICRIHHICCICROCR = bl;
    }

    @Generated
    public void HIRORCRIIHIOCHHHOCHHICRROICCHH(String string) {
        this.RICOHHHIOOOIRORIICHIICHHOHOIIR = string;
    }
}

