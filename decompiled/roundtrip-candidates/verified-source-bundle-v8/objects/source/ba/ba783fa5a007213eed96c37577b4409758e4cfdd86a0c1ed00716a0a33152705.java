/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.StringUtils
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import java.util.function.Function;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRHHCRIHHHCHHICHIHICOORORIRIIO;
    private String text = "";
    private final String CRRRICHHICOOCIRHIHICHCIICHRHCC;
    private int color;
    private int RIHHIRHOIICIHOCHCRIOHOCRRHHICI;
    private int HRCOHCRICIHIROHOCRICHCRRCHICIO;
    private int IIORORCHRIICHOROHRHOIIHIOHHHRR = 256;
    private int RHIRHICCROROHOIOIIORORCCRRCHIH;
    private int CCCCRHCHCHIOICHIOOOOIRORHCCHHC;
    private int IIRCHCCORRIRHORCIHHORIORORROIR;
    private int HOOOHHHHIRORRIRHCHRHROROORICHO;
    private boolean HIRCIROIOIRRICROCORHHCIICRHOOI;
    private boolean IRCOCOHHHHHOICRRHOHCICRCHHCOHO = true;
    private boolean visible = true;
    private boolean ICCIOHIRCCHRHRHOCOROHOIIIICHOI = true;
    private boolean OHIIRHHOOOHIOIOOHHHIRICCHCORRO = true;
    private boolean isEnabled = true;
    private boolean OIROROCOIORCOIHOORCRRIICIHIOII = false;
    private Function<String, String> HRROCHIROICCRHOIHOOCICCOIRROII = string -> string;
    private boolean HHRCRCROORHOORHICHCCRCHCIIOCII;
    private Runnable OCORIOCRRICHHHOCORCRRCHRIOIORC;
    private Runnable RHHIRORHCCOIORICHCOHRIIIHOCHOO;
    public Runnable HHHOCCICOHOCOIHOROIHCRIOCRORCR;
    private HHHIHHHCCHIORIOORIHOICHOORCOOR CCIIRHOCCHOOCIIHIIORHIORCIRCRO = null;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, String string, int n, int n2) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, string, n, n2);
        this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = hHHIHHHCCHIORIOORIHOICHOORCOOR;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, String string2, int n2, int n3) {
        super(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.HRHHCRIHHHCHHICHIHICOORORIRIIO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.CRRRICHHICOOCIRHIHICHCIICHRHCC = string2;
        this.color = n2;
        this.HRCOHCRICIHIROHOCRICHCRRCHICIO = 0;
        this.RIHHIRHOIICIHOCHCRIOHOCRRHHICI = n3;
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((f, f2, n) -> {
            boolean bl = this.COCIOCRRHIIRIROIHICIROOIIHCHIR(f, f2);
            if (this.IRCOCOHHHHHOICRRHOHCICRCHHCOHO && n == 1 && bl) {
                this.setText("");
            }
            if (this.OHIIRHHOOOHIOIOOHHHIRICCHCORRO) {
                this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(bl);
            }
            if (this.HHRCRCROORHOORHICHCCRCHCIIOCII && n == 0) {
                float f3 = f - this.x;
                if (this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI) {
                    f3 -= 4.0f;
                }
                if (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null) {
                    f3 -= 12.0f;
                }
                String string = this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text.substring(this.IIRCHCCORRIRHORCIHHORIORORROIR), this.IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO());
                this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, f3).length() + this.IIRCHCCORRIRHORCIHHORIORORROIR);
            }
            return true;
        });
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((f, f2, n) -> {
            if (this.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
                this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
            }
            return false;
        });
    }

    public void CCIRCCRHCIIRHRCHRRIOICCIHRIROC() {
        ++this.HOOOHHHHIRORRIRHCHRHROROORICHO;
    }

    public void setText(String string) {
        this.text = string.length() > this.IIORORCHRIICHOROHRHOIIHIOHHHRR ? string.substring(0, this.IIORORCHRIICHOROHRHOIIHIOHHHRR) : string;
        this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
    }

    public String getText() {
        return this.text;
    }

    public String CRORICRRRHHHRROORCOOCOIOIIIIIO() {
        int n = Math.min(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
        int n2 = Math.max(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
        return this.text.substring(n, n2);
    }

    public void OROHIRHOOHCCHCCOIIOCRORIORRHRC(String string) {
        int n;
        Object object = "";
        String string2 = COCIOCRRHIIRIROIHICIROOIIHCHIR.CCCIRHHCRIIRRORHCICOIOOIICCCCI(string);
        string2 = this.HRROCHIROICCRHOIHOOCICCOIRROII.apply(string2);
        int n2 = Math.min(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
        int n3 = Math.max(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
        int n4 = this.IIORORCHRIICHOROHRHOIIHIOHHHRR - this.text.length() - (n2 - this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
        if (this.text.length() > 0) {
            object = (String)object + this.text.substring(0, n2);
        }
        if (n4 < string2.length()) {
            object = (String)object + string2.substring(0, n4);
            n = n4;
        } else {
            object = (String)object + string2;
            n = string2.length();
        }
        if (this.text.length() > 0 && n3 <= this.text.length()) {
            object = (String)object + this.text.substring(n3);
        }
        this.text = object;
        this.COIHOHIIRHHRROORIIRORHIOHHRCRO(n2 - this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC + n);
    }

    public void HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(int n) {
        if (this.text.isEmpty()) {
            return;
        }
        if (this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC != this.RHIRHICCROROHOIOIIORORCCRRCHIH) {
            this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
        } else {
            this.IIROHCHIHCHRRIHCCHHHRIHIHICRII(this.IICRCIROHRRHRCCHOOOCCRHCRRRCRH(n) - this.RHIRHICCROROHOIOIIORORCCRRCHIH);
        }
    }

    public void IIROHCHIHCHRRIHCCHHHRIHIHICRII(int n) {
        if (this.text.isEmpty()) {
            return;
        }
        if (this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC != this.RHIRHICCROROHOIOIIORORCCRRCHIH) {
            this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
            return;
        }
        boolean bl = n < 0;
        int n2 = bl ? this.RHIRHICCROROHOIOIIORORCCRRCHIH + n : this.RHIRHICCROROHOIOIIORORCCRRCHIH;
        int n3 = bl ? this.RHIRHICCROROHOIOIIORORCCRRCHIH : this.RHIRHICCROROHOIOIIORORCCRRCHIH + n;
        Object object = "";
        if (n2 >= 0) {
            object = this.text.substring(0, n2);
        }
        if (n3 < this.text.length()) {
            object = (String)object + this.text.substring(n3);
        }
        this.text = object;
        if (bl) {
            this.COIHOHIIRHHRROORIIRORHIOHHRCRO(n);
        }
    }

    public int IICRCIROHRRHRCCHOOOCCRHCRRRCRH(int n) {
        return this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(n, this.RIOCHIIIHIOIHIRCHIOHIIRHRIHCIH());
    }

    public int IIOCHICCOCIOOHOOIRIROHRHHIOIHH(int n, int n2) {
        return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(n, n2, true);
    }

    public int CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int n, int n2, boolean bl) {
        boolean bl2 = n < 0;
        int n3 = Math.abs(n);
        for (int i = 0; i < n3; ++i) {
            if (bl2) {
                while (bl && n2 > 0 && this.text.charAt(n2 - 1) == ' ') {
                    --n2;
                }
                while (n2 > 0 && this.text.charAt(n2 - 1) != ' ') {
                    --n2;
                }
                continue;
            }
            int n4 = this.text.length();
            if ((n2 = this.text.indexOf(32, n2)) == -1) {
                n2 = n4;
                continue;
            }
            while (bl && n2 < n4 && this.text.charAt(n2) == ' ') {
                ++n2;
            }
        }
        return n2;
    }

    public void COIHOHIIRHHRROORIIRORHIOHHRCRO(int n) {
        this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC + n);
    }

    public void OOICCIORCRIRCCCHICHOOCHIOOORIC(int n) {
        this.RHIRHICCROROHOIOIIORORCCRRCHIH = n;
        int n2 = this.text.length();
        if (this.RHIRHICCROROHOIOIIORORCCRRCHIH < 0) {
            this.RHIRHICCROROHOIOIIORORCCRRCHIH = 0;
        }
        if (this.RHIRHICCROROHOIOIIORORCCRRCHIH > n2) {
            this.RHIRHICCROROHOIOIIORORCCRRCHIH = n2;
        }
        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.RHIRHICCROROHOIOIIORORCCRRCHIH);
        if (this.HHHOCCICOHOCOIHOROIHCRIOCRORCR != null) {
            this.HHHOCCICOHOCOIHOROIHCRIOCRORCR.run();
        }
    }

    public void HRCCHOORIIHHCRROROCRCRRIIHHHRR() {
        this.OOICCIORCRIRCCCHICHOOCHIOOORIC(0);
    }

    public void HOIHIIHOIHCHRHHCHHHCOOOROHHRIH() {
        this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.text.length());
    }

    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(char c, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        String string;
        String string2;
        boolean bl;
        if (!this.HHRCRCROORHOORHICHCCRCHCIIOCII) {
            return false;
        }
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHCOHRIHROHHICHRHIIOOHCIIOIH();
        switch (c) {
            case '\u0001': {
                this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
                this.OOHOHORRHICIRHROHCORROIIOIRICO(0);
                return true;
            }
            case '\u0003': {
                cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
                return true;
            }
            case '\u0016': {
                if (this.isEnabled) {
                    this.OROHIRHOOHCCHCCOIIOCRORIORRHRC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOORRHHHHCRHCIRCCHCCCORCRRRHO());
                }
                return true;
            }
            case '\u0018': {
                cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
                if (this.isEnabled) {
                    this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
                }
                return true;
            }
        }
        switch (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            case KEY_BACK: {
                if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                    if (this.isEnabled) {
                        this.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(-1);
                    }
                } else if (this.isEnabled) {
                    this.IIROHCHIHCHRRIHCCHHHRIHIHICRII(-1);
                }
                return true;
            }
            case KEY_HOME: {
                if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT)) {
                    this.OOHOHORRHICIRHROHCORROIIOIRICO(0);
                } else {
                    this.HRCCHOORIIHHCRROROCRCRRIIHHHRR();
                }
                return true;
            }
            case KEY_LEFT: {
                if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT)) {
                    if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(-1, this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO()));
                    } else {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO() - 1);
                    }
                } else if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                    this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.IICRCIROHRRHRCCHOOOCCRHCRRRCRH(-1));
                } else {
                    this.COIHOHIIRHHRROORIIRORHIOHHRCRO(-1);
                }
                return true;
            }
            case KEY_RIGHT: {
                if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT)) {
                    if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(1, this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO()));
                    } else {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO() + 1);
                    }
                } else if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                    this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.IICRCIROHRRHRCCHOOOCCRHCRRRCRH(1));
                } else {
                    this.COIHOHIIRHHRROORIIRORHIOHHRCRO(1);
                }
                return true;
            }
            case KEY_END: {
                if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT)) {
                    this.OOHOHORRHICIRHROHCORROIIOIRICO(this.text.length());
                } else {
                    this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
                }
                return true;
            }
            case KEY_DELETE: {
                if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                    if (this.isEnabled) {
                        this.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(1);
                    }
                } else if (this.isEnabled) {
                    this.IIROHCHIHCHRRIHCCHHHRIHIHICRII(1);
                }
                return true;
            }
            case KEY_RETURN: {
                if (this.RHHIRORHCCOIORICHCOHRIIIHOCHOO != null) {
                    this.RHHIRORHCCOIORICHCOHRIIIHOCHOO.run();
                }
                return true;
            }
        }
        boolean bl2 = bl = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU) || com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RMENU);
        if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown() && !bl && !ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isShiftKeyDown()) {
            switch (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
                case KEY_A: {
                    this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
                    this.OOHOHORRHICIRHROHCORROIIOIRICO(0);
                    return true;
                }
                case KEY_C: {
                    cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
                    return true;
                }
                case KEY_X: {
                    cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
                    if (this.isEnabled) {
                        this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
                    }
                    return true;
                }
                case KEY_V: {
                    if (this.isEnabled) {
                        this.OROHIRHOOHCCHCCOIIOCRORIORRHRC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOORRHHHHCRHCIRCCHCCCORCRRRHO());
                    }
                    return true;
                }
            }
        }
        if ((string2 = this.HRROCHIROICCRHOIHOOCICCOIRROII.apply(string = String.valueOf(c))).equals(string) || COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(c)) {
            if (this.isEnabled) {
                this.OROHIRHOOHCCHCCOIIOCRORIORRHRC(Character.toString(c));
            }
            return true;
        }
        return false;
    }

    public abstract void CORCRIRHROCICICHRHCIRCIHRHCIIO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1);

    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        boolean bl;
        if (!this.isVisible()) {
            return;
        }
        if (this.HRRRIRCCRHIHHHCORHCCHIIRRRHROR()) {
            this.CORCRIRHROCICICHRHCIRCIHRHCIIO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR);
        }
        int n = this.RHIRHICCROROHOIOIIORORCCRRCHIH - this.IIRCHCCORRIRHORCIHHORIORORROIR;
        int n2 = this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC - this.IIRCHCCORRIRHORCIHHORIORORROIR;
        String string = this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text.substring(this.IIRCHCCORRIRHORCIHHORIORORROIR), this.IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO());
        boolean bl2 = n >= 0 && n <= string.length();
        boolean bl3 = bl = this.HHRCRCROORHOORHICHCCRCHCIIOCII && this.HOOOHHHHIRORRIRHCHRHROROORICHO / 6 % 2 == 0 && bl2;
        float f = this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI ? this.x + 4.0f + (float)(this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null ? 12 : 0) : this.x;
        float f2 = this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI ? this.y + (this.height - 8.0f) / 2.0f : this.y;
        float f3 = f;
        if (n2 > string.length()) {
            n2 = string.length();
        }
        if (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO, 2.75f, this.x + 7.0f, this.y + 4.5f, 0x33FFFFFF);
        }
        if (string.length() > 0) {
            String string2 = bl2 ? string.substring(0, n) : string;
            f3 = this.HRHHCRIHHHCHHICHIHICOORORIRIIO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.OIROROCOIORCOIHOORCRRIICIHIOII ? StringUtils.repeat((char)'*', (int)string2.length()) : string2, f, f2, -1862270977);
        } else if (!this.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
            this.HRHHCRIHHHCHHICHIHICOORORIRIIO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.CRRRICHHICOOCIRHIHICHCIICHRHCC, new Object[0]), f, f2, 0x30FFFFFF);
        }
        boolean bl4 = this.RHIRHICCROROHOIOIIORORCCRRCHIH < this.text.length() || this.text.length() >= this.getMaxStringLength();
        float f4 = f3;
        if (!bl2) {
            f4 = n > 0 ? f + this.width - 8.0f : f;
        } else if (bl4) {
            f4 = f3 - 1.0f;
            f3 -= 1.0f;
        }
        if (string.length() > 0 && bl2 && n < string.length()) {
            String string3 = string.substring(n);
            this.HRHHCRIHHHCHHICHIHICOORORIRIIO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.OIROROCOIORCOIHOORCRRIICIHIOII ? StringUtils.repeat((char)'*', (int)string3.length()) : string3, f3 + 2.0f, f2, -1862270977);
        }
        if (bl) {
            if (bl4) {
                ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, f4 + 1.5f, f2 + 1.0f, f4 + 2.0f, f2 + 3.0f + (float)this.HRHHCRIHHHCHHICHIHICOORORIRIIO.getHeight(), -3092272);
            } else {
                this.HRHHCRIHHHCHHICHIHICOORORIRIIO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, "_", f4, f2, -1862270977);
            }
        }
        if (n2 != n) {
            float f5 = f + this.HRHHCRIHHHCHHICHIHICOORORIRIIO.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(string.substring(0, n2));
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, f4, f2 - 1.0f + 2.0f, f5 - 1.0f, f2 + 1.0f + (float)this.HRHHCRIHHHCHHICHIHICOORORIRIIO.getHeight() + 2.0f);
        }
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, float f, float f2, float f3, float f4) {
        float f5;
        if (f < f3) {
            f5 = f;
            f = f3;
            f3 = f5;
        }
        if (f2 < f4) {
            f5 = f2;
            f2 = f4;
            f4 = f5;
        }
        if (f3 > this.x + this.width) {
            f3 = this.x + this.width;
        }
        if (f > this.x + this.width) {
            f = this.x + this.width;
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CICOHICROHIIIHCOIIROCCICOHOIHI();
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, f, f2, f3 - f, f4 - f2, -16776961);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORHRRCORORRHIRIHHHICIOORIHOOIR();
    }

    public void COCIOHCCRRICOHHIOOIRCRHRIIRIRC(boolean bl) {
        if (bl && !this.HHRCRCROORHOORHICHCCRCHCIIOCII) {
            this.HOOOHHHHIRORRIRHCHRHROROORICHO = 0;
        }
        if (bl && this.OCORIOCRRICHHHOCORCRRCHRIOIORC != null) {
            this.OCORIOCRRICHHHOCORCRRCHRIOIORC.run();
        }
        this.HHRCRCROORHOORHICHCCRCHCIIOCII = bl;
    }

    public boolean OIIHHRRIHCRRICCOOIOORIIROOCIRI() {
        return this.HHRCRCROORHOORHICHCCRCHCIIOCII;
    }

    public float IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO() {
        return this.HRRRIRCCRHIHHHCORHCCHIIRRRHROR() ? this.width - 8.0f - (float)(this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null ? 12 : 0) : this.width - 6.0f - (float)(this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null ? 18 : 0);
    }

    public void OOHOHORRHICIRHROHCORROIIOIRICO(int n) {
        int n2 = this.text.length();
        if (n > n2) {
            n = n2;
        }
        if (n < 0) {
            n = 0;
        }
        this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC = n;
        if (this.HRHHCRIHHHCHHICHIHICOORORIRIIO != null) {
            if (this.IIRCHCCORRIRHORCIHHORIORORROIR > n2) {
                this.IIRCHCCORRIRHORCIHHORIORORROIR = n2;
            }
            float f = this.IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO();
            String string = this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text.substring(this.IIRCHCCORRIRHORCIHHORIORORROIR), f);
            int n3 = string.length() + this.IIRCHCCORRIRHORCIHHORIORORROIR;
            if (n == this.IIRCHCCORRIRHORCIHHORIORORROIR) {
                this.IIRCHCCORRIRHORCIHHORIORORROIR -= this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text, f, true).length();
            }
            if (n > n3) {
                this.IIRCHCCORRIRHORCIHHORIORORROIR += n - n3;
            } else if (n <= this.IIRCHCCORRIRHORCIHHORIORORROIR) {
                this.IIRCHCCORRIRHORCIHHORIORORROIR -= this.IIRCHCCORRIRHORCIHHORIORORROIR - n;
            }
            if (this.IIRCHCCORRIRHORCIHHORIORORROIR < 0) {
                this.IIRCHCCORRIRHORCIHHORIORORROIR = 0;
            }
            if (this.IIRCHCCORRIRHORCIHHORIORORROIR > n2) {
                this.IIRCHCCORRIRHORCIHHORIORORROIR = n2;
            }
        }
    }

    @Override
    public void update() {
        this.CCIRCCRHCIIRHRCHRRIOICCIHRIROC();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, float f, float f2, boolean bl) {
        this.ORROHCOIIRHIHRRRICICIHOOCIOIRO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR);
        if (this.COCIOCRRHIIRIROIHICIROOIIHCHIR(f, f2)) {
            IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IBEAM);
        }
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char c, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE) {
            this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
        }
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(c, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    @Override
    public void close() {
    }

    @Override
    public boolean isEditing() {
        return this.HHRCRCROORHOORHICHCCRCHCIIOCII;
    }

    @Generated
    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int n) {
        this.color = n;
    }

    @Generated
    public void CIROCHRHRCOOIIRIOROIOICOOHHORH(int n) {
        this.RIHHIRHOIICIHOCHCRIOHOCRRHHICI = n;
    }

    @Generated
    public void OICOICRCRHCRORHRCCOCRRHROCOORR(int n) {
        this.HRCOHCRICIHIROHOCRICHCRRCHICIO = n;
    }

    @Generated
    public int getColor() {
        return this.color;
    }

    @Generated
    public int OCCOOIIOHCOIHHOOCRRRHICICCIOHH() {
        return this.RIHHIRHOIICIHOCHCRIOHOCRRHHICI;
    }

    @Generated
    public int OHRROCORRIOOOICCOHCOOCIHIIRHRO() {
        return this.HRCOHCRICIHIROHOCRICHCRRCHICIO;
    }

    @Generated
    public void RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(int n) {
        this.IIORORCHRIICHOROHRHOIIHIOHHHRR = n;
    }

    @Generated
    public int getMaxStringLength() {
        return this.IIORORCHRIICHOROHRHOIIHIOHHHRR;
    }

    @Generated
    public int RIOCHIIIHIOIHIRCHIOHIIRHRIHCIH() {
        return this.RHIRHICCROROHOIOIIORORCCRRCHIH;
    }

    @Generated
    public int RORIHCOCCIIIHHCRHOHOIRIIHRHOHO() {
        return this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC;
    }

    @Generated
    public void ICCOICHROCRHRICRIIHRRHRIOOOIRO(int n) {
        this.IIRCHCCORRIRHORCIHHORIORORROIR = n;
    }

    @Generated
    public boolean RRCHHHOHHHHORCCOCRRHRICCCCCOOO() {
        return this.HIRCIROIOIRRICROCORHHCIICRHOOI;
    }

    @Generated
    public void RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(boolean bl) {
        this.HIRCIROIOIRRICROCORHHCIICRHOOI = bl;
    }

    @Generated
    public boolean CRHOHHRRHHCCCOIROIOOHORORRRHOC() {
        return this.IRCOCOHHHHHOICRRHOHCICRCHHCOHO;
    }

    @Generated
    public void IHCRIIRRIRRHRCIOCRHICOICCIOCCH(boolean bl) {
        this.IRCOCOHHHHHOICRRHOHCICRCHHCOHO = bl;
    }

    @Generated
    public boolean isVisible() {
        return this.visible;
    }

    @Generated
    public void setVisible(boolean bl) {
        this.visible = bl;
    }

    @Generated
    public boolean HRRRIRCCRHIHHHCORHCCHIIRRRHROR() {
        return this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI;
    }

    @Generated
    public boolean RHHOCIHRROHOORIIOOOOIROIICICCC() {
        return this.OHIIRHHOOOHIOIOOHHHIRICCHCORRO;
    }

    @Generated
    public void setEnabled(boolean bl) {
        this.isEnabled = bl;
    }

    @Generated
    public void OIICHCHIHRRRIHHRCRHCRIIROIRRHI(boolean bl) {
        this.OIROROCOIORCOIHOORCRRIICIHIOII = bl;
    }

    @Generated
    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(Function<String, String> function) {
        this.HRROCHIROICCRHOIHOOCICCOIRROII = function;
    }

    @Generated
    public void HHIICHROIRHHCIRCIIOCOOHICCRIOC(Runnable runnable) {
        this.OCORIOCRRICHHHOCORCRRCHRIOIORC = runnable;
    }

    @Generated
    public void HRCICCIHHCRCROOIHHCIIHRHOIHOOI(Runnable runnable) {
        this.RHHIRORHCCOIORICHCOHRIIIHOCHOO = runnable;
    }
}

