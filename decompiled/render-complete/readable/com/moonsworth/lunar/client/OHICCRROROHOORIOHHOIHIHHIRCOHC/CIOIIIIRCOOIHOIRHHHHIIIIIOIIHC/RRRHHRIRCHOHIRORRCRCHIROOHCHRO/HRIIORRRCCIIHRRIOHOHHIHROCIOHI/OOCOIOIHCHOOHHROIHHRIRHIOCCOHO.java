/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.lunarclient.profiles.profile.member.Member;
import com.lunarclient.profiles.profile.member.inventory.Inventory;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.ORHCIRRHIIIOHOCOOIOIRORIOCCICR;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.HoverEvent;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    static final private Pattern COOCCRRHIICOIHHCHRRCHOIHCCRHCC = Pattern.compile("^ {2}(?<amount>[+-][\\d,]+) (?<item>[\\w ]+) \\((?<sack>[\\w ]+ Sack)\\)$");
    static final private Pattern ORICIHHHCOCOOCROCCOCIHORCHIROH = Pattern.compile("^\\[Sacks] (?<amount>[+-][0-9,]+) items?\\. \\(Last \\d+s\\.\\)$");
    final private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HICHIHICCORHRHIRIOHCHHHIRICIIH = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class);
    final private Object2IntOpenHashMap<String> CRRIRRCICCOCRRIHICRRRCHCOOCOOH = new Object2IntOpenHashMap();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        this.handle(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, this::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        this.handle(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, this::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        this.handle(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, this::COCIOCRRHIIRIROIHICIROOIIHCHIR);
    }

    public int OHCRICOCHIIHIIICHCRRRCIRHIOHOI(String string) {
        return this.CRRIRRCICCOCRRIHICRRRCHCOOCOOH.getOrDefault((Object)string, 0);
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.CRRIRRCICCOCRRIHICRRRCHCOOCOOH.clear();
    }

    private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HHIOCOROIRHHROIRICHCHROCOCRRRR();
    }

    @Override
    public void onEnable() {
        this.HHIOCOROIRHHROIRICHCHROCOCRRRR();
    }

    private void COCIOCRRHIIRIROIHICIROOIIHCHIR(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIIRCCCHOORCOHIRRRRIIHIIICOOII();
        if (!ORICIHHHCOCOOCROCCOCIHORCHIROH.matcher(string).matches()) {
            return;
        }
        Component component = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOCRCORIHOHOHIROORHRCHHIIIHIH();
        for (Component component2 : component.children()) {
            Object object;
            HoverEvent<?> hoverEvent = component2.hoverEvent();
            if (hoverEvent == null || hoverEvent.action() != HoverEvent.Action.SHOW_TEXT || !((object = hoverEvent.value()) instanceof Component)) continue;
            Component component3 = (Component)object;
            object = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component3);
            for (String string2 : ((String)object).split("\n")) {
                Matcher matcher = COOCCRRHIICOIHHCHRRCHOIHCCRHCC.matcher(string2);
                if (!matcher.matches()) continue;
                int n = ORHCIRRHIIIOHOCOOIOIRORIOCCICR.COCHOCROIRHRRCOIHCHOHOHOOORCCH(matcher.group("amount").replace("+", "").replace(",", ""));
                String string3 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHRRIIHOHRORRIOHOROIRIOIIORHRR.get(matcher.group("item"));
                if (string3 == null) continue;
                int n2 = Math.max(this.CRRIRRCICCOCRRIHICRRRCHCOOCOOH.getOrDefault((Object)string3, 0) + n, 0);
                this.CRRIRRCICCOCRRIHICRRRCHCOOCOOH.put((Object)string3, n2);
            }
            return;
        }
    }

    private void HHIOCOROIRHHROIRICHCHROCOCRRRR() {
        Map map = Optional.ofNullable(this.HICHIHICCORHRHIRIOHCHHHIRICIIH.RCCRCIHOOIOOHCHRRRRCHRORICHHCO()).map(Member::inventory).map(Inventory::sacksCounts).orElse(null);
        if (map == null) {
            return;
        }
        this.CRRIRRCICCOCRRIHICRRRCHCOOCOOH.putAll(map);
    }

    @Generated
    public Object2IntOpenHashMap<String> RIHHCHORHHRRCICIOICIOHCROOIHRH() {
        return this.CRRIRRCICCOCRRIHICRRRCHCOOCOOH;
    }

    static {
    }
}

