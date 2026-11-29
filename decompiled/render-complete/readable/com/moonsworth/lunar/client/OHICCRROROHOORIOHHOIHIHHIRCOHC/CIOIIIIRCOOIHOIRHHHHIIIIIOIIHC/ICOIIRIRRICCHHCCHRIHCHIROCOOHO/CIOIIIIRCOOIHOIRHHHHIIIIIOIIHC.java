/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RIHCHRHCOIHIIOIRIHOROCOCCCROHH;
import java.util.HashMap;
import java.util.Map;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;

class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    final private Map<Component, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RROOROOOOHRRRHCCCRHICRCORRHRIO = new HashMap<Component, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private Component RORRHHRIOOORRCHHOIOIIIOHOCCIRC;
    private int RIOIOIOORCCOOICOCHHIRROORCCROC;

    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    public void clear() {
        this.RORRHHRIOOORRCHHOIOIIIOHOCCIRC = null;
        this.RIOIOIOORCCOOICOCHHIRROORCCROC = 0;
        this.RROOROOOOHRRRHCCCRHICRCORRHRIO.clear();
    }

    protected void OOOIOHCCCRHHIIRHHIORRIOIRORICO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        Object object;
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CRIOCHHCCIHIRORROOIOROOIHHOIIC();
        Component component = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICRCRHCRIICORHHIRICCRCOOCOOOH();
        int n = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHOHRCICOIHHRIRICHRCHRIHIIIRRR();
        long l = (Integer)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.IRCHRCHIHHOOIRRCRRRHIIIIICICHR().get() * 1000;
        RIHCHRHCOIHIIOIRIHOROCOCCCROHH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.RROOROOOOHRRRHCCCRHICRCORRHRIO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHICOOOCRHRIIHHOHHCRHICHIHROC(l));
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.ICRROIRCRRIRHCOOIRORORIOHCHCIH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.RHORCIICICOHHHHICOIROCIRIIHOIH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            object = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.ICRROIRCRRIRHCOOIRORORIOHCHCIH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && ((String)object).isEmpty()) {
                return;
            }
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.RHORCIICICOHHHHICOIROCIRIIHOIH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && this.CCHOOROORRIIIRCHIROHHRIIHIRRIC((String)object)) {
                return;
            }
        }
        object = this.RROOROOOOHRRRHCCCRHICRCORRHRIO.get(component);
        if (component.equals(this.RORRHHRIOOORRCHHOIOIIIOHOCCIRC)) {
            int n2;
            if (object != null) {
                this.RIOIOIOORCCOOICOCHHIRROORCCROC = n2 = ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(n);
            } else {
                n2 = ++this.RIOIOIOORCCOOICOCHHIRROORCCROC;
            }
            Component component2 = component.append(Component.text(" [x" + n2 + "]").style(Style.empty().color(NamedTextColor.GRAY)));
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(component2);
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IROOICRHIOHHCHCHOCCRCROCRRCOHR(true);
            return;
        }
        this.RORRHHRIOOORRCHHOIOIIIOHOCCIRC = component;
        this.RIOIOIOORCCOOICOCHHIRROORCCROC = 1;
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.ROOOOCHIIOIOCCROHRIIOHRHHHICHR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            return;
        }
        if (object != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$getChatGUI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).RCIOHRORCCIIHIICIOIRRIRCHRIICH);
            int n3 = ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(n) + (this.RIOIOIOORCCOOICOCHHIRROORCCROC - 1);
            Component component3 = component.append(Component.text(" [x" + n3 + "]").style(Style.empty().color(NamedTextColor.GRAY)));
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(component3);
            this.RROOROOOOHRRRHCCCRHICRCORRHRIO.put(component, (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object);
        } else {
            this.RROOROOOOHRRRHCCCRHICRCORRHRIO.put(component, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n));
        }
    }

    private boolean CCHOOROORRIIIRCHIROHHRIIHIRRIC(String string) {
        char c = ' ';
        for (char c2 : string.toCharArray()) {
            if (c == ' ') {
                if (c2 != '-' && c2 != '\u25ac') {
                    return false;
                }
                c = c2;
            }
            if (c2 == c) continue;
            return false;
        }
        return true;
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private int stackSize;
        private long timestamp = System.currentTimeMillis();
        private int RCIOHRORCCIIHIICIOIRRIRCHRIICH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n) {
            super();
            this.RCIOHRORCCIIHIICIOIRRIRCHRIICH = n;
            this.stackSize = 1;
        }

        public int IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(int n) {
            this.timestamp = System.currentTimeMillis();
            this.RCIOHRORCCIIHIICIOIRRIRCHRIICH = n;
            return ++this.stackSize;
        }

        public boolean CRHICOOOCRHRIIHHOHHCRHICHIHROC(long l) {
            return System.currentTimeMillis() > this.timestamp + l;
        }
    }
}

