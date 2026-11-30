/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Sets
 *  com.google.common.collect.UnmodifiableIterator
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import com.lunarclient.adventure.matcher.ComponentMatcher;
import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.transform.ComponentTransformer;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRIIHIRHRCOROIRHHIRRIROHCOCRRH;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.HCROIIRROOIHHCRIHOIOCRHRCHRORH;
import com.moonsworth.lunar.client.util.IOHORHROICOIIHOCIHCRCCIOHHIHRH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.client.util.RORRORIHIIOIOOIRHIHIIIHROCOHHR;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final Pattern IHCCRIIORCOROHHIOHCHROOIOHOHHI = Pattern.compile("^From .*: .*");
    private static final Pattern RRHCICIOHRHOCOCIIOCCIRRHRHCHIO = Pattern.compile("^You found .*in the well!");
    private static final Pattern HOCROHIIOOCRRCOOCHRHCRHHIHRIOO = Pattern.compile(".*\\[TEAM] .*: .*");
    private static final Pattern IRRRRHRHOHOHRIRIRRRHCRORICCCCO = Pattern.compile(".*: .*");
    private static final int CIIOOOOOICCHRICIROCRIIIOCHIHHR = 256 - "/achat ".length();
    private static final ImmutableList<String> CROHCOCCRHIRCCOCHCRCIHOHIHCHOC = ImmutableList.of((Object)"Winner #1 (", (Object)"Top Survivors", (Object)"Winners - ", (Object)"Winners: ", (Object)"Winner: ", (Object)"Winning Team: ", (Object)" won the game!", (Object)"Top Seeker: ", (Object)"Last team standing!", (Object)"1st Place: ", (Object)"1st Killer - ", (Object)"1st Place - ", (Object[])new String[]{"Winner: ", " - Damage Dealt - ", "Damage Dealt: ", "Winning Team -", "1st - ", " Duel - ", "Most Wool Placed  -"});
    private static final ComponentMatcher IRRIIIRHHOIRIRCHOHHHCIROHIIRRR = ComponentPattern.regex("joined\\.$", NamedTextColor.YELLOW).toMatcher();
    private static final ComponentMatcher COIRIOCCRHHROIROICCRRHHIIIIRCR = ComponentPattern.regex("left\\.$", NamedTextColor.YELLOW).toMatcher();
    private final com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HCRHRHCROIHCCRHOHCCOHHOCRCHIRC = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCRROIHIRCHHCHOOICIHHOOOHHOOHI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("autoFriend", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRHICIRRCOCCCHHCROHIHRORRCCCHI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("autoGG", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHCHHRCHRHOOIHIIORRCOROCHRHHOI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("antiGG", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCOCHIOOORRRCRIRHORORHOHRHCIII = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("autoTip", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRCHHCCROHRHIICHIOIHIHRCHIHHHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("autoWho", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCHHIROIIIOIHIOCORRRHOOIORCOOO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("levelHead", false);
    private final OHICCRROROHOORIOHHOIHIHHIRCOHC<HRIIORRRCCIIHRRIOHOHHIHROCIOHI> HIHRCOIHIRRIIHOIHICRHOOIHRIRIR = new OHICCRROROHOORIOHHOIHIHHIRCOHC<HRIIORRRCCIIHRRIOHOHHIHROCIOHI>("levelHeadSource", HRIIORRRCCIIHRRIOHOHHIHROCIOHI.NETWORK);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OORHRCRHRCRCOOCOOOICRIOHHRRCCI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hypixelAutocomplete", true);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOHHHHOCOHCHIORCCRHROOCCOICRII = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("shortChannelNames", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCOROOCIOCOOHCOIRCRHOOOIOROROO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("removeGuildOnTab", true);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHCHIOIHCOHIIORIIIRICRHOICCICI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("removeLobbyStatuses", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HIHOCHCOIHOROIHIOOCOOICIRRCHCC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("removeGuildMotd", true);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRIIHCIOICICCOIICRCCOHCIOIHIHR = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("levelAbove", false).IIRRROHRRORIORHIHHHIHHRCROHROC();
    private final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO OROCHRHOOIIIRHROHCOORICIORIOIO = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO("levelColor", -171);
    private final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO HORHCHORHIRRCRRIOCOIHRROOOHHIO = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO("levelHeadNumberColor", -11141121);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RICICCIICRIHOHIRIRRHROCHIRCCRC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("useBedwarsLevelsFormat", true).IIRRROHRRORIORHIHHHIHHRCROHROC();
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OHCIHOOOHRHRROOIOCCROIHOHIRIRR = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideTeamChat", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OORICOIIOCORRCORRRCHRHHICHICIO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideGuildChat", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCHIHOCICHHCCHOCCHHIOOCCCIRIRO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hidePartyChat", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIHROOOROCRHHRIHORCRIOIHRIIROC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideShout", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOIOIORRRIOOCHHCOHRRCIRIIHIRRR = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideSpectatorChat", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIICRCHOOOHIICIHOCOHCROOHIIOCH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideJoinMessages", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCIHCOROCRRRCRHOHCHIHOCORRCOIO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideLeaveMessages", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIRCOCRICHHROHRHHHCHOOCRCOORRC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hidePrivateMessages", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HIRHCCOIOIRCIIOOIICCCIORHIOHHH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideSoulWellAnnouncements", false);
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIICCIICRHOCROORRHIOCCCICIICOI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideMysteryBoxAnnouncements", false);
    private final RRIIHIRHRCOROIRHHIRRIROHCOCRRH OIOCCRRCHRORCICORIICICHHIHRRCO = new RRIIHIRHRCOROIRHHIRRIROHCOCRRH("autoGGMessage", "gg");
    private final Map<UUID, String> OOOOROHHHHICIIRORICCIIOCCOOOIC = new ConcurrentHashMap<UUID, String>();
    private final Map<String, UUID> CCCRCCCRHHOOORHRCRHHCCCOCCICII = new ConcurrentHashMap<String, UUID>();
    private final Set<UUID> HICIRRCOOOCRRCHOIHHHHIHRCORCIO = Sets.newSetFromMap(new ConcurrentHashMap());
    private final JsonParser CRCIIHRCOCOORORRRCOCCOCCRIOCCH = new JsonParser();
    private static final Splitter HIIRHIRIRHOOIHRRRRHIIOCOIOHIIR = Splitter.on((char)' ').trimResults().omitEmptyStrings();
    private static final String IHHOHCRRCHCRHHRHOIOIOOHHHHRICC = "--------------  Guild: Message Of The Day  --------------";
    private static final String RIRRCIRCIOCRHIOCIICICCHHOHICRC = "-------------------------------------------";
    private static final String IOHCOIOIORICIRHRIICRIIIRCOROCR = "lunar:data/hypixel/autocomplete.json";
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHRIHHRRHROHHCCIRIRORIRROIIRIH = null;
    private long ICROICRHROOHOHIRICOHIHRHRIOCOR;
    private long RCOOHCRCRIOCCCRIHIRIICIRRRIICO;
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC HOIIHOHRICOOICRIOCOIRCOIRRRCRI;
    private static final HHHIHHHCCHIORIOORIHOICHOORCOOR HHIHIICHIIOIRHOCICHRHROIHORRRO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar:hypixel/bedwars_levels_format.json");
    private final ICOIIRIRRICCHHCCHRIHCHIROCOOHO CHHRCRIRIOHIHRHIIOCCRCCHOHOHHH = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this);
    private long IHCIROIHCOOIHOHIHOCOHIHROCIIII = 0L;
    private int CHICCIHRIHRRCIROIRRHOIRHIHIHIC = -1;
    private boolean HRIRRRCORHRCHOCOIIHHRCHOIOIORI = false;
    private final ComponentTransformer HRHRIOOICIHIRCIRHIICOROHHOCORH = ComponentTransformer.replaceRegex("^Party", "P");
    private final ComponentTransformer CHCOCOHIRCCOORIOCHOOOOCIIRHICI = ComponentTransformer.replaceRegex("^Guild >", "G >");
    private final ComponentTransformer ORHROCIOCCOCCIHRCHRROOOIICIICH = ComponentTransformer.replaceRegex("^Friend >", "F >");
    private final ComponentTransformer HCRHCOOCCOCIRHORRHORICCRICHOCO = ComponentTransformer.replaceRegex("^Officer >", "O >");

    private void OCICHCOIIHRRHICRRCHRICOORRRHOR() {
        Gson gson = new Gson();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = this.mc.bridge$getResourceManager().bridge$getResource(HHIHIICHIIOIRHOCICHRHROIHORRRO);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Could not find bedwars levels format json file: " + String.valueOf(HHIHIICHIIOIRHOCICHRHROIHORRRO)), new Object[0]);
            return;
        }
        InputStream inputStream = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream));
        this.HOIIHOHRICOOICRIOCOIRCOIRRRCRI = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)gson.fromJson(jsonReader, (Type)((Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class));
    }

    private String COCCOICCHCIOHCHHOHOCIHOHOICIIH(int n) {
        int n2 = Math.min(n / 100, this.HOIIHOHRICOOICRIOCOIRCOIRRRCRI.HIOHRCRRROCHHIORHIHORHRCCOHOHH().size() - 1);
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.HOIIHOHRICOOICRIOCOIRCOIRRRCRI.HIOHRCRRROCHHIORHIHORHRCCOHOHH().get(n2);
        String string = String.valueOf(n);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 5; ++i) {
            stringBuilder.append((Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getByCode(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROOCRORIOIRIIOOCOOCHHICCHCOIOR().charAt(i)));
            if (i >= string.length()) continue;
            stringBuilder.append(string.charAt(i));
        }
        stringBuilder.append(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getSymbol());
        return stringBuilder.toString();
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super(true);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HOORORIIHHIHOORRCIICCCOCOOCRRI, (B cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> ((IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCCCRRICHIIIROHIOOHOIHHHIRIRH()).OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HYPIXEL));
        this.handle(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, this::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        this.handle(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, this::CRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        this.handle(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, this::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        this.handle(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.handle(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.handle(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, this::OOOIOHCCCRHHIIRHHIORRIOIRORICO);
        this.ICROICRHROOHOHIRICOHIHRHRIOCOR = 0L;
        this.OIOCCRRCHRORCICORIICICHHIHRRCO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR((Character c) -> {
            if (((String)this.OIOCCRRCHRORCICORIICICHHIHRRCO.get()).length() > CIIOOOOOICCHRICIROCRIIIOCHIHHR && !RRIIHIRHRCOROIRHHIRRIROHCOCRRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(c.charValue())) {
                return null;
            }
            return c;
        });
        this.OIOCCRRCHRORCICORIICICHHIHRRCO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH((String string) -> {
            if (string.isEmpty()) {
                this.OIOCCRRCHRORCICORIICICHHIHRRCO.RROROORHOCIHOHRICIOICCHICCRORH("gg");
            }
        });
        this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR.HRIOHIIRHHRHHCRORHHIIIICCRRICC(hRIIORRRCCIIHRRIOHOHHIHROCIOHI -> {
            this.OOOOROHHHHICIIRORICCIIOCCOOOIC.clear();
            this.CCCRCCCRHHOOORHRCRHHCCCOCCICII.clear();
            this.HICIRRCOOOCRRCHOIHHHHIHRCORCIO.clear();
        });
        this.RICICCIICRIHOHIRIRRHROCHIRCCRC.HRIOHIIRHHRHHCRORHHIIIICCRRICC(bl -> {
            this.OOOOROHHHHICIIRORICCIIOCCOOOIC.clear();
            this.CCCRCCCRHHOOORHRCRHHCCCOCCICII.clear();
            this.HICIRRCOOOCRRCHOIHHHHIHRCORCIO.clear();
        });
        this.OCICHCOIIHRRHICRRCHRICOORRRHOR();
    }

    @Override
    public String getId() {
        return "HYPIXEL_MOD";
    }

    private void OOOIOHCCCRHHIIRHHIORRIOIRORICO(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        ++this.IHCIROIHCOOIHOHIHOCOHIHROCIIII;
        this.IHCIROIHCOOIHOHIHOCOHIHROCIIII %= 4L;
        if (this.IHCIROIHCOOIHOHIHOCOHIHROCIIII != 0L) {
            return;
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC() == null || this.mc.bridge$getSession() == null || !this.mc.bridge$getSession().bridge$isValidSession()) {
            return;
        }
        String string = RORRORIHIIOIOOIRHIHIIIHROCOHHR.IORIOHHOCCIROHIRHIORRRCRRCCHIR(this.mc.bridge$getSession().bridge$getPlayerID());
        if (this.isEnabled() && this.HCHHIROIIIOIHIOCORRRHOOIORCOOO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && !this.HICIRRCOOOCRRCHOIHHHHIHRCORCIO.isEmpty()) {
            Comparable<UUID> comparable2;
            ImmutableSet immutableSet = ImmutableSet.copyOf(this.HICIRRCOOOCRRCHOIHHHHIHRCORCIO);
            this.HICIRRCOOOCRRCHOIHHHHIHRCORCIO.clear();
            StringBuilder stringBuilder = new StringBuilder("?");
            for (Comparable<UUID> comparable2 : immutableSet) {
                stringBuilder.append("uuid=").append(comparable2).append('&');
            }
            stringBuilder.append("gameMode=").append(HCROIIRROOIHHCRIHOIOCRHRCHRORH.getServer() == null ? "unknown" : URLEncoder.encode(HCROIIRROOIHHCRIHOIOCRHRCHRORH.getServer())).append('&');
            stringBuilder.append("sourceUuid=").append(string).append('&');
            stringBuilder.append("commit=").append(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHHCOCIHRROHCHIIIHROHORICROO).append("&");
            stringBuilder.append("level=").append(((HRIIORRRCCIIHRRIOHOHHIHROCIOHI)this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR.get()).getQueryParam()).append("&");
            stringBuilder.setLength(stringBuilder.length() - 1);
            String string2 = CCIHRCIHIIRIRCCRORROORHRRRICCC.ROIOICCIRRIHCRHCCRROOIIOHRCCIH();
            comparable2 = URI.create((String)string2 + "/hypixel/levelhead" + String.valueOf(stringBuilder));
            HttpRequest.Builder builder = HttpRequest.newBuilder().header("User-Agent", "LunarClient/" + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIRHCRIIRHRIROCCOIHHROHHCCCORR).header("X-Hypixel-Gamemode", HCROIIRROOIHHCRIHOIOCRHRCHRORH.getServer() == null ? "unknown" : URLEncoder.encode(HCROIIRROOIHHCRIHOIOCRHRCHRORH.getServer())).header("X-SourceUuid", string).header("X-LC-Commit", com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHHCOCIHRROHCHIIIHROHORICROO).uri((URI)comparable2).GET();
            HttpClient.newBuilder().build().sendAsync(builder.build(), HttpResponse.BodyHandlers.ofString()).thenAccept(arg_0 -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Set)immutableSet, arg_0));
        }
    }

    private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        this.CCCRCCCRHHOOORHRCRHHCCCOCCICII.clear();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH) {
        Object object = iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.IRIRCICCRIROHIIRCCHICOHIOIIHOR();
        if (!(object instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)) {
            return;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)object;
        if (!this.HCHHIROIIIOIHIOCORRRHOOIORCOOO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            return;
        }
        object = oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getUniqueID();
        if (IOHORHROICOIIHOCIHCRCCIOHHIHRH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO, true)) {
            return;
        }
        Component component = oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getCustomName();
        if (component != null && component.hasDecoration(TextDecoration.OBFUSCATED)) {
            return;
        }
        if (!this.OOOOROHHHHICIIRORICCIIOCCOOOIC.containsKey(object)) {
            if (((UUID)object).version() == 1) {
                int n = ((HRIIORRRCCIIHRRIOHOHHIHROCIOHI)this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR.get()).generateRandomLevelForNicked((UUID)object);
                String string = this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR.get() == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.BEDWARS && this.RICICCIICRIHOHIRIRRHROCHIRCCRC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() != false ? this.COCCOICCHCIOHCHHOHOCIHOHOICIIH(n) : String.valueOf(n);
                this.OOOOROHHHHICIIRORICCIIOCCOOOIC.put((UUID)object, string);
            } else {
                if (this.CCCRCCCRHHOOORHRCRHHCCCOCCICII.containsKey(oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getName())) {
                    return;
                }
                this.CCCRCCCRHHOOORHRCRHHCCCOCCICII.put(oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getName(), (UUID)object);
                this.OOOOROHHHHICIIRORICCIIOCCOOOIC.put((UUID)object, "");
                this.HICIRRCOOOCRRCHOIHHHHIHRCORCIO.add((UUID)object);
            }
            return;
        }
        String string = this.OOOOROHHHHICIIRORICCIIOCCOOOIC.get(oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getUniqueID());
        if (!string.isEmpty() && !iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.isCancelled()) {
            int n = ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(this.OROCHRHOOIIIRHROHCOORICIORIOIO.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(0.0f), this.OROCHRHOOIIIRHROHCOORICIORIOIO.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(0.0f), this.OROCHRHOOIIIRHROHCOORICIORIOIO.RRIRRIHICRHRRHORRCIRIRRCRHHROR(0.0f), 0.8745098f);
            int n2 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(this.HORHCHORHIRRCRRIOCOIHRROOOHHIO.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(0.0f), this.HORHCHORHIRRCRRIOCOIHRROOOHHIO.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(0.0f), this.HORHCHORHIRRCRRIOCOIHRROOOHHIO.RRIRRIHICRHRRHORRCIRIRRCRHHROR(0.0f), 0.8745098f);
            String string2 = ((HRIIORRRCCIIHRRIOHOHHIHROCIOHI)this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR.get()).getNametagPrefix();
            TextComponent textComponent = (TextComponent)Component.text(string2, TextColor.color(n)).append(Component.text(string, TextColor.color(n2)));
            if (this.IRIIHCIOICICCOIICRCCOHCIOIHIHR.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.getLines().add(textComponent);
            } else {
                iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.getLines().add(0, textComponent);
            }
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        if (!this.OORHRCRHRCRCOOCOOOICRIOHHRRCCI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            return;
        }
        if (!oOOIOHCCCRHHIIRHHIORRIOIRORICO.CROIHICOCCHHCHCHHHCHCIOORCHCOR().startsWith("/")) {
            return;
        }
        this.CCHHCRCOOOOIRCRCCRRCROOOROOHRC();
        String string = oOOIOHCCCRHHIIRHHIORRIOIRORICO.CROIHICOCCHHCHCHHHCHCIOORCHCOR().substring(1).toLowerCase(Locale.ROOT);
        ArrayList<String> arrayList = new ArrayList<String>(HIIRHIRIRHOOIHRRRRHIIOCOIOHIIR.splitToList((CharSequence)string));
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.CROIHICOCCHHCHCHHHCHCIOORCHCOR().endsWith(" ")) {
            arrayList.add("");
        }
        if (!arrayList.isEmpty()) {
            this.HCRHRHCROIHCCRHOHCCOHHOCRCHIRC.HIRICHCCOHROCIOCRIOIIICRIROIIH().map(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC::HCHOCHICCOOCROICCCCCCIOICOICOC).ifPresent(set -> {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.RHRIHHRRHROHHCCIRIRORIRROIIRIH;
                for (int i = 0; arrayList.size() > i; ++i) {
                    String string2 = (String)arrayList.get(i);
                    if (i == arrayList.size() - 1) {
                        ArrayList<Object> arrayList = new ArrayList<Object>();
                        for (String string3 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIIIOCCHHOCOIHROHHOIOCCORCHOCC().keySet()) {
                            if (!string3.startsWith(string2)) continue;
                            if (i == 0) {
                                arrayList.add("/" + string3);
                                continue;
                            }
                            arrayList.add(string3);
                        }
                        for (String string4 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getValues()) {
                            if (string4.equals("%PARTY%")) {
                                for (String string5 : set) {
                                    if (!string5.toLowerCase(Locale.ROOT).startsWith(string2)) continue;
                                    arrayList.add(string5);
                                }
                                String string6 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName();
                                if (!string6.toLowerCase(Locale.ROOT).startsWith(string2) || arrayList.contains(string6)) continue;
                                arrayList.add(string6);
                                continue;
                            }
                            if (string4.equals("%PLAYERS%")) {
                                for (String string7 : set) {
                                    if (!string7.toLowerCase(Locale.ROOT).startsWith(string2)) continue;
                                    arrayList.add(string7);
                                }
                                for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : this.mc.bridge$getClientPacketListener().bridge$getPlayerInfoMap()) {
                                    String string8 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getGameProfile().getName();
                                    if (!string8.toLowerCase(Locale.ROOT).startsWith(string2)) continue;
                                    arrayList.add(string8);
                                }
                                continue;
                            }
                            if (!string4.startsWith(string2)) continue;
                            if (i == 0) {
                                arrayList.add("/" + string4);
                                continue;
                            }
                            arrayList.add(string4);
                        }
                        if (arrayList.size() == 1) {
                            String string9 = (String)arrayList.get(0);
                            if (("/" + string).endsWith(string9)) {
                                oOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(new String[0]);
                                return;
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            oOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(arrayList.toArray(new String[0]));
                        }
                        return;
                    }
                    if ((cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIIIOCCHHOCOIHROHHOIOCCORCHOCC().get(string2)) != null) continue;
                    return;
                }
            });
        }
    }

    private void CCHHCRCOOOOIRCRCCRRCROOOROOHRC() {
        if (this.RHRIHHRRHROHHCCIRIRORIRROIIRIH != null) {
            return;
        }
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar:data/hypixel/autocomplete.json");
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getResourceManager().bridge$getResource(hHHIHHHCCHIORIOORIHOICHOORCOOR);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Couldn't find the autocomplete json file: lunar:data/hypixel/autocomplete.json", new Object[0]);
            this.RHRIHHRRHROHHCCIRIRORIRROIIRIH = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[0], new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>());
            return;
        }
        try (InputStreamReader inputStreamReader = new InputStreamReader(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream());){
            this.RHRIHHRRHROHHCCIRIRORIRROIIRIH = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((Reader)inputStreamReader, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.RHRIHHRRHROHHCCIRIRORIRROIIRIH = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[0], new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>());
        }
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new HHIICHROIRHHCIRCIIOCOOHICCRIOC[]{this.HCOROOCIOCOOHCOIRCRHOOOIOROROO, this.HIHOCHCOIHOROIHIOOCOOICIRRCHCC, this.IOHHHHOCOHCHIORCCRHROOCCOICRII, this.RCRROIHIRCHHCHOOICIHHOOOHHOOHI, this.HCOCHIOOORRRCRIRHORORHOHRHCIII});
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HRHICIRRCOCCCHHCROHIHRORRCCCHI, (Parent cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.OIOCCRRCHRORCICORIICICHHIHRRCO));
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new HHIICHROIRHHCIRCIIOCOOHICCRIOC[]{this.IHCHHRCHRHOOIHIIORRCOROCHRHHOI, this.CRCHHCCROHRHIICHIOIHIHRCHIHHHO, this.HCHHIROIIIOIHIOCORRRHOOIORCOOO});
        ((com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.OORHRCRHRCRCOOCOOOICRIOHHRRCCI)).IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(1);
        ((com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC("levelHeadOptions", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR, this.OROCHRHOOIIIRHROHCOORICIORIOIO, this.HORHCHORHIRRCRRIOCOIHRROOOHHIO, this.IRIIHCIOICICCOIICRCCOHCIOIHIHR);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.RICICCIICRIHOHIRIRRHROCHIRCCRC).COCIOCRRHIIRIROIHICIROOIIHCHIR(() -> this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR.get() != HRIIORRRCCIIHRRIOHOHHIHROCIOHI.BEDWARS);
        })).HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(() -> this.HCHHIROIIIOIHIOCORRRHOOIORCOOO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() == false);
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC("chatOptions", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.IIRCOCRICHHROHRHHHCHOOCRCOORRC, this.OHCIHOOOHRHRROOIOCCROIHOHIRIRR, this.RCHIHOCICHHCCHOCCHHIOOCCCIRIRO, this.OORICOIIOCORRCORRRCHRHHICHICIO, this.OIHROOOROCRHHRIHORCRIOIHRIIROC, this.IOIOIORRRIOOCHHCOHRRCIRIIHIRRR, this.RHCHIOIHCOHIIORIIIRICRHOICCICI, this.IIICRCHOOOHIICIHOCOHCROOHIIOCH, this.RCIHCOROCRRRCRHOHCHIHOCORRCOIO, this.HIRHCCOIOIRCIIOOIICCCIORHIOHHH, this.OIICCIICRHOCROORRHIOCCCICIICOI));
        this.OIOCCRRCHRORCICORIICICHHIHRRCO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR((Character c) -> {
            if (((String)this.OIOCCRRCHRORCICORIICICHHIHRRCO.get()).length() > CIIOOOOOICCHRICIROCRIIIOCHIHHR && !RRIIHIRHRCOROIRHHIRRIROHCOCRRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(c.charValue())) {
                return null;
            }
            return c;
        });
        this.OIOCCRRCHRORCICORIICICHHIHRRCO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH((String string) -> {
            if (string.isEmpty()) {
                this.OIOCCRRCHRORCICORIICICHHIHRRCO.RROROORHOCIHOHRICIOICCHICCRORH("gg");
            }
        });
    }

    @Override
    protected OOOIOHCCCRHHIIRHHIORRIOIRORICO HHIIRCIRHHCHRCOIOOIORCIROOOCHH() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CCCHHHHOHHHIIHHHOCICOROHICORII().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRIRCRCRHROOICIHOOIIRIIIOHIOO).OHICCRROROHOORIOHHOIHIHHIRCOHC("Cow (Autocomplete)").RRHICHRIRRRCORIIIOICHIOIROCCRO("AutoGG", "Auto GG", "Level Head").CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this);
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        if (this.mc.bridge$getPlayer() == null) {
            return;
        }
        if (!(!this.HCOCHIOOORRRCRIRHORORHOHRHCIII.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() || (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RIOHICOHHCOICORRHIRICCOOCIICHC()) == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIOCHIOHICHCORROOCCHROORIOROR != null && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCRHHCRORRCHOOIRIHOHOIRCIRIRR.equals("SKYBLOCK") && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIOCHIOHICHCORROOCCHROORIOROR.equals("Dungeon"))) {
            this.mc.bridge$getPlayer().bridge$sendCommand("/tip all");
        }
        if (this.CRCHHCCROHRHIICHIOIHIHRCHIHHHO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            this.mc.bridge$getPlayer().bridge$sendCommand("/who");
            this.HRIRRRCORHRCHOCOIIHHRCHOIOIORI = true;
        }
    }

    private void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        Component component = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICRCRHCRIICORHHIRICCRCOOCOOOH();
        if (this.CHICCIHRIHRRCIROIRRHOIRHIHIHIC >= 0) {
            ++this.CHICCIHRIHRRCIROIRRHOIRHIHIHIC;
            if (this.CHICCIHRIHRRCIROIRRHOIRHIHIHIC != 1 && (this.CHICCIHRIHRRCIROIRRHOIRHIHIHIC >= 6 || component.color() != null && component.color().value() == NamedTextColor.AQUA.value() && com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component).startsWith("-------------------------------------------"))) {
                this.CHICCIHRIHRRCIROIRRHOIRHIHIHIC = -1;
            }
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
            return;
        }
        String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCRRROIROCHOHCCCHCIIICHRICCCRC();
        if (this.CRCHHCCROHRHIICHIOIHIHRCHIHHHO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            if (string.equalsIgnoreCase("Cages opened! FIGHT!")) {
                this.mc.bridge$getPlayer().bridge$sendCommand("/who");
                this.HRIRRRCORHRCHOCOIIHHRCHOIOIORI = true;
            } else if (this.HRIRRRCORHRCHOCOIIHHRCHOIOIORI) {
                if (string.equalsIgnoreCase("This command is not available on this server!") || string.equalsIgnoreCase("Game hasn't started yet!")) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
                    this.HRIRRRCORHRCHOCOIIHHRCHOIOIORI = false;
                } else if (string.startsWith("Mode: ") || string.startsWith("ONLINE: ")) {
                    this.HRIRRRCORHRCHOCOIIHHRCHOIOIORI = false;
                }
            }
        }
        if (this.HCOCHIOOORRRCRIRHORORHOHRHCIII.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && string.equalsIgnoreCase("You already tipped everyone that has boosters active, so there isn't anybody to be tipped right now!")) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
            return;
        }
        if (this.IHCHHRCHRHOOIHIIORRCOROCHRHHOI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            UnmodifiableIterator unmodifiableIterator = string.toLowerCase(Locale.ROOT);
            String string2 = (String)this.OIOCCRRCHRORCICORIICICHHIHRRCO.get();
            if (unmodifiableIterator.endsWith("gg") || unmodifiableIterator.endsWith("good game") || !string2.isEmpty() && unmodifiableIterator.endsWith(string2)) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
            }
        }
        if (this.HRHICIRRCOCCCHHCROHIHRORRCCCHI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime() - this.ICROICRHROOHOHIRICOHIHRHRIOCOR <= TimeUnit.SECONDS.toMillis(2L)) {
                return;
            }
            if (string.startsWith(" ") && !string.startsWith(" + ") && !((String)this.OIOCCRRCHRORCICORIICICHHIHRRCO.get()).isEmpty()) {
                for (String string2 : CROHCOCCRHIRCCOCHCRCIHOHIHCHOC) {
                    if (!string.contains(string2)) continue;
                    this.mc.bridge$getPlayer().bridge$sendCommand("/achat " + (String)this.OIOCCRRCHRORCICORIICICHHIHRRCO.get());
                    this.ICROICRHROOHOHIRICOHIHRHRIOCOR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
                    break;
                }
            }
        }
        if (this.RCRROIHIRCHHCHOOICIHHOOOHHOOHI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && !string.contains(":") && string.contains("Friend request from")) {
            for (UnmodifiableIterator unmodifiableIterator : string.split("\n")) {
                if (!unmodifiableIterator.contains("Friend request from ")) continue;
                String string3 = unmodifiableIterator.replace("Friend request from ", "");
                string3 = string3.split(" ")[string3.split(" ").length - 1];
                this.mc.bridge$getPlayer().bridge$sendCommand("/friend accept " + string3);
                break;
            }
        }
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isCancelled()) {
            return;
        }
        if (this.RHCHIOIHCOHIIORIIIRICRHOICCICI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.containsColoredText(component, (TextColor)NamedTextColor.GOLD, "joined the lobby!", "spooked into the lobby!")) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.IIICRCHOOOHIICIHOCOHCROOHIIOCH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && IRRIIIRHHOIRIRCHOHHHCIROHIIRRR.matches(component)) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.RCIHCOROCRRRCRHOHCHIHOCORRCOIO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && COIRIOCCRHHROIROICCRRHHIIIIRCR.matches(component)) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.IIRCOCRICHHROHRHHHCHOOCRCOORRC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && IHCCRIIORCOROHHIOHCHROOIOHOHHI.matcher(string).matches()) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.OIHROOOROCRHHRIHORCRIOIHRIIROC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.startsWith(component, "[SHOUT]", NamedTextColor.GOLD)) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.IOIOIORRRIOOCHHCOHRRCIRIIHIRRR.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.startsWith(component, "[SPECTATOR]", NamedTextColor.GRAY)) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.HIRHCCOIOIRCIIOOIICCCIORHIOHHH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && RRHCICIOHRHOCOCIIOCCIRRHRHCHIO.matcher(string).matches()) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.OIICCIICRHOCROORRHIOCCCICIICOI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() & com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.startsWith(component, "\u2726") && string.contains("Mystery Box")) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
        } else if (this.OHCIHOOOHRHRROOIOCCROIHOHIRIRR.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CRCICROICOROOHICCHCOHCHIORRICH().CRRCCCICRROCORIRHHORIOHICCIOOO()) {
                if (IRRRRHRHOHOHRIRIRRRHCRORICCCCO.matcher(string).matches()) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
                }
            } else if (HOCROHIIOOCRRCOOCHRHCRHHIHRIOO.matcher(string).matches()) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
            }
        }
        if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isCancelled() && this.HIHOCHCOIHOROIHIOOCOOICIRRCHCC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime() - this.RCOOHCRCRIOCCCRIHIRIICIRRRIICO < 3000L && component.color() != null && component.color().value() == NamedTextColor.AQUA.value() && com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component).equals("--------------  Guild: Message Of The Day  --------------")) {
            this.CHICCIHRIHRRCIROIRRHOIRHIHIHIC = 0;
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCancelled(true);
            return;
        }
        if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isCancelled()) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, string);
        }
    }

    @Override
    public void HIHIOORROORIICRIHCRIIHRRHIRHOR(boolean bl) {
        if (bl) {
            this.RCOOHCRCRIOCCCRIHIRIICIRRRIICO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
        }
    }

    public boolean CROCOHHIHHHOHCRHICOHRCHCCHIOOI() {
        return this.isEnabled() && this.HCOROOCIOCOOHCOIRCRHOOOIOROROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() != false && com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCHROCHIOCRHRCCCOCCRIRIICICORH.ICRCRROHOROIHORIHHIIRICCOCROHI().IICHRCOIHRHIIOORROHOIHCOCCCHHC();
    }

    public String IHOIIRCOCCHIHOOOHOCOIRRHOIICRI(String string) {
        if (!string.endsWith("]") || !this.CROCOHHIHHHOHCRHICOHRCHCCHIOOI()) {
            return string;
        }
        return string.substring(0, string.lastIndexOf(91));
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Component component) {
        if (!string.endsWith("]") || !this.CROCOHHIHHHOHCRHICOHRCHCCHIOOI()) {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge(component);
        }
        String string2 = string.substring(string.lastIndexOf(91));
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge(ComponentTransformer.replaceLiteral(string2, "").transform(component));
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, String string) {
        ComponentTransformer componentTransformer = null;
        if (string.startsWith("Party > ")) {
            if (this.RCHIHOCICHHCCHOCCHHIOOCCCIRIRO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.setCancelled(true);
            } else if (this.IOHHHHOCOHCHIORCCRHROOCCOICRII.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                componentTransformer = this.HRHRIOOICIHIRCIRHIICOROHHOCORH;
            }
        } else if (string.startsWith("Guild > ")) {
            if (this.OORICOIIOCORRCORRRCHRHHICHICIO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.setCancelled(true);
            } else if (this.IOHHHHOCOHCHIORCCRHROOCCOICRII.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                componentTransformer = this.CHCOCOHIRCCOORIOCHOOOOCIIRHICI;
            }
        } else if (this.IOHHHHOCOHCHIORCCRHROOCCOICRII.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            if (string.startsWith("Friend > ")) {
                componentTransformer = this.ORHROCIOCCOCCIHRCHRROOOIICIICH;
            } else if (string.startsWith("Officer > ")) {
                componentTransformer = this.HCRHCOOCCOCIRHORRHORICCRICHOCO;
            }
        }
        if (componentTransformer != null) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(componentTransformer.transform(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HICRCRHCRIICORHHIRICCRCOOCOOOH()));
        }
    }

    @Override
    protected List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> HHCCRHOIRORIHIHRHIIHHIHRHROOOO() {
        return List.of(this.CHHRCRIRIOHIHRHIIOCCRCCHOHOHHH);
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHCHHOCRICHIIRCHCCRCHCOCCRHHCC() {
        return this.RCRROIHIRCHHCHOOICIHHOOOHHOOHI;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HIOIOHRIIORICHCICHRCCHCORCRHIH() {
        return this.HRHICIRRCOCCCHHCROHIHRORRCCCHI;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOIRIOHHICRRCRROCIOHCHRIOOCCCH() {
        return this.IHCHHRCHRHOOIHIIORRCOROCHRHHOI;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOICHROHOHHROHOHHHROHORROHOHIC() {
        return this.HCOCHIOOORRRCRIRHORORHOHRHCIII;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IROOIHOIIORIHOHOHHOHCIHICCHORH() {
        return this.CRCHHCCROHRHIICHIOIHIHRCHIHHHO;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCRCHRCHICIOORCRCOHHOHOHCOOIRC() {
        return this.HCHHIROIIIOIHIOCORRRHOOIORCOOO;
    }

    @Generated
    public OHICCRROROHOORIOHHOIHIHHIRCOHC<HRIIORRRCCIIHRRIOHOHHIHROCIOHI> OOCOIIORIIHCOHIOOHCHCCCCCCHRHR() {
        return this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIHCCCCRHCRHHRROOHCIOOIROIIICI() {
        return this.OORHRCRHRCRCOOCOOOICRIOHHRRCCI;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOHHRRIIHOICOHRRHCCIOHHCCHCOC() {
        return this.IOHHHHOCOHCHIORCCRHROOCCOICRII;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COHHHORRRRHHOIHIOCCORICOCICICH() {
        return this.HCOROOCIOCOOHCOIRCRHOOOIOROROO;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCHIOHRROOOOOOHCCCHIIIIICROHII() {
        return this.RHCHIOIHCOHIIORIIIRICRHOICCICI;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RIOHCOHRRHOOCICHRRCROHIHCOHOOO() {
        return this.HIHOCHCOIHOROIHIOOCOOICIRRCHCC;
    }

    @Generated
    public com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO IRHRICRHCCHCCCOICHHIHIOROCCHIR() {
        return this.OROCHRHOOIIIRHROHCOORICIORIOIO;
    }

    @Generated
    public com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO CRHIRCROICOCIRCOCHOHHRICCRICOI() {
        return this.HORHCHORHIRRCRRIOCOIHRROOOHHIO;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RIIOIRCRHRHIHHRCCIRRCOHOIRCCIC() {
        return this.RICICCIICRIHOHIRIRRHROCHIRCCRC;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHRIIHCCICCICOOOHCHRCIROCCORCO() {
        return this.OHCIHOOOHRHRROOIOCCROIHOHIRIRR;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCIRHRICROOOOHHICCHCHHICIIIOOR() {
        return this.OORICOIIOCORRCORRRCHRHHICHICIO;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOOHHHCIHIRHCIRIIHIOOIIOCIRCIO() {
        return this.RCHIHOCICHHCCHOCCHHIOOCCCIRIRO;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHHHHHHIHCRCCROCRHCCIOOOHRICCC() {
        return this.OIHROOOROCRHHRIHORCRIOIHRIIROC;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCRICRRROCCORHOCIOOROCRCIHCRO() {
        return this.IOIOIORRRIOOCHHCOHRRCIRIIHIRRR;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIHHICRORHHOCIOCHHICCHHCCOIORH() {
        return this.IIICRCHOOOHIICIHOCOHCROOHIIOCH;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCRHIIOOHHIHHRRCIHICORCIIOOHIC() {
        return this.RCIHCOROCRRRCRHOHCHIHOCORRCOIO;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HROCCIOCIIORCCCRRORCHIHHHOCIRR() {
        return this.IIRCOCRICHHROHRHHHCHOOCRCOORRC;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCIIHIIRHCRIIHHHHOIIOIHIROIHOO() {
        return this.HIRHCCOIOIRCIIOOIICCCIORHIOHHH;
    }

    @Generated
    public Map<UUID, String> HRIROCHHIOHHROICCIHOCHCRHIOCCI() {
        return this.OOOOROHHHHICIIRORICCIIOCCOOOIC;
    }

    @Generated
    public Set<UUID> IIOHHIHRCOOCIIHCCRICCICCCCCCCR() {
        return this.HICIRRCOOOCRRCHOIHHHHIHRCORCIO;
    }

    @Generated
    public long HCCOOOCCIHOOOROIOHORHIHICRCORO() {
        return this.ICROICRHROOHOHIRICOHIHRHRIOCOR;
    }

    private /* synthetic */ void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set set, HttpResponse httpResponse) {
        JsonObject jsonObject = null;
        if (httpResponse == null) {
            return;
        }
        String string = (String)httpResponse.body();
        if (string == null) {
            return;
        }
        try {
            jsonObject = this.CRCIIHRCOCOORORRRCOCCOCCRIOCCH.parse(string).getAsJsonObject();
        }
        catch (JsonParseException jsonParseException) {
            // empty catch block
        }
        if (jsonObject == null) {
            return;
        }
        for (UUID uUID : set) {
            JsonElement jsonElement;
            String string2 = uUID.toString();
            if (jsonObject.has(string2) && !(jsonElement = jsonObject.get(string2)).isJsonNull()) {
                String string3 = this.HIHRCOIHIRRIIHOIHICRHOOIHRIRIR.get() == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.BEDWARS && this.RICICCIICRIHOHIRIRRHROCHIRCCRC.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() != false ? this.COCCOICCHCIOHCHHOHOCIHOHOICIIH(jsonElement.getAsInt()) : String.valueOf(jsonElement.getAsInt());
                this.OOOOROHHHHICIIRORICCIIOCCOOOIC.put(uUID, string3);
                continue;
            }
            this.CCCRCCCRHHOOORHRCRHHCCCOCCICII.values().removeIf(uUID2 -> uUID2.equals(uUID));
        }
    }

    static {
    }
}

