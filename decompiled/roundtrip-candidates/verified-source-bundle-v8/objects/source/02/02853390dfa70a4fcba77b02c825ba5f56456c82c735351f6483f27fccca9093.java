/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final int CIOCCHRCCCRRHIHHHCHRHHOCCRRRHI;
    private final String COOCRRCOHCIOOIIIRCIHRCHOHHHCRC;
    private final String RHHCHRCHCIOHHIHRCCHRRROICCHHHO;
    private final String IIIHRORRHHOIICHIRHOHRCOOIIHHCI;
    private final String OHCIRRIHHIHIROOCRRRCOHICOHOHIC;
    private final String link;
    private final boolean CCHICIHOOOHORRRRCIIHIHIIHOCHII;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR ROORHOOHIHRRCRRHHOCCORCRCOIICH;
    private static final Pattern RIHHCOIHIROHHHICRCIHHOHROORCIR = Pattern.compile("\\{COUNTDOWN:(.*?)\\}");

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, String string, String string2, String string3, String string4, String string5, boolean bl) {
        super();
        this.CIOCCHRCCCRRHIHHHCHRHHOCCRRRHI = n;
        this.COOCRRCOHCIOOIIIRCIHRCHOHHHCRC = string;
        this.RHHCHRCHCIOHHIHRCCHRRROICCHHHO = string2;
        this.IIIHRORRHHOIICHIRHOHRCOOIIHHCI = string3;
        this.OHCIRRIHHIHIROOCRRRCOHICOHOHIC = string4;
        this.link = string5;
        this.CCHICIHOOOHORRRRCIIHIHIIHOCHII = bl;
        this.ROORHOOHIHRRCRRHHOCCORCRCOIICH = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/alerts/" + this.OHCIRRIHHIHIROOCRRRCOHICOHOHIC.toLowerCase() + ".webp");
    }

    public String ICRROOCROICIIHOHIORRCCICCCOHII() {
        Matcher matcher = RIHHCOIHIROHHHICRCIHHOHROORCIR.matcher(this.RHHCHRCHCIOHHIHRCCHRRROICCHHHO);
        String string = "";
        if (matcher.find()) {
            long l = Integer.parseInt(matcher.group(1).trim());
            long l2 = System.currentTimeMillis() / 1000L;
            string = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(l, l2);
        }
        return this.RHHCHRCHCIOHHIHRCCHRRROICCHHHO.replaceAll(RIHHCOIHIROHHHICRCIHHOHROORCIR.pattern(), string);
    }

    private static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(long l, long l2) {
        Object object = "now";
        if (l > l2) {
            long l3 = l - l2;
            int n = Math.round((float)l3 / 86400.0f);
            int n2 = Math.round((float)l3 % 86400.0f / 3600.0f);
            int n3 = Math.round((float)l3 % 3600.0f / 60.0f);
            int n4 = Math.round(l3 % 60L);
            object = n + "d " + n2 + "h " + n3 + "m " + n4 + "s";
        }
        return object;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.CIOCCHRCCCRRHIHHHCHRHHOCCRRRHI);
        jsonObject.addProperty("name", this.COOCRRCOHCIOOIIIRCIHRCHOHHHCRC);
        jsonObject.addProperty("text", this.ICRROOCROICIIHOHIORRCCICCCOHII());
        jsonObject.addProperty("color", this.IIIHRORRHHOIICHIRHOHRCOOIIHHCI);
        jsonObject.addProperty("icon", this.OHCIRRIHHIHIROOCRRRCOHICOHOHIC.toLowerCase());
        jsonObject.addProperty("link", this.link);
        jsonObject.addProperty("dismissible", this.CCHICIHOOOHORRRRCIIHIHIIHOCHII);
        return jsonObject;
    }

    @Generated
    public int getId() {
        return this.CIOCCHRCCCRRHIHHHCHRHHOCCRRRHI;
    }

    @Generated
    public String getName() {
        return this.COOCRRCOHCIOOIIIRCIHRCHOHHHCRC;
    }

    @Generated
    public String getText() {
        return this.RHHCHRCHCIOHHIHRCCHRRROICCHHHO;
    }

    @Generated
    public String getColor() {
        return this.IIIHRORRHHOIICHIRHOHRCOOIIHHCI;
    }

    @Generated
    public String getIcon() {
        return this.OHCIRRIHHIHIROOCRRRCOHICOHOHIC;
    }

    @Generated
    public String ORHCRRHICHROIIRRHHRRRCHOOOOHHR() {
        return this.link;
    }

    @Generated
    public boolean OCHRHIIHIIOCIRCCRRIICRHRCHHRHR() {
        return this.CCHICIHOOOHORRRRCIIHIHIIHOCHII;
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR CHCCHHIHOORIICIHHIRIICIHHHCORR() {
        return this.ROORHOOHIHRRCRRHHOCCORCRCOIICH;
    }

    static {
    }
}

