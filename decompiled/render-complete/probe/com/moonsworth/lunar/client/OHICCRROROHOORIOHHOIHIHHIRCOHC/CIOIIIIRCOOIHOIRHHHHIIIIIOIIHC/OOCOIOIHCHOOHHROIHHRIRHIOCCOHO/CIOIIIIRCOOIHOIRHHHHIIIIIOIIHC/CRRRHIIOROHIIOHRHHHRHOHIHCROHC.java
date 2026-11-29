/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final LinkedHashMap<Pattern, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RORHICRHIOCOHIRCIRCHIHCRRHRORR = new LinkedHashMap();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Override
    public void update() {
        Object object = this.playerName;
        String string = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().OCORHOICRHHIIHIIRIIHHRIIORHHCH().RHRIOOCROOHCRCOHCROROOCOIIIHOI().CICIICHRIOIIOOIORHICORCRORCRRI();
        if (string.length() > 1) {
            object = "(?:" + this.playerName + "|" + string + ")";
        }
        String string2 = "(?:Red|Blue|Green|Yellow|Aqua|White|Pink|Gray)";
        String string3 = (String)object + "[^A-Za-z0-9_]";
        StringBuilder stringBuilder = new StringBuilder("(?:");
        for (int i = 0; i < this.HHOHHIOOCCHHCHHCCIRICCROOIRROR.size(); ++i) {
            if (i > 0) {
                stringBuilder.append("|");
            }
            stringBuilder.append((String)this.HHOHHIOOCCHHCHHCCIRICCROOIRROR.get(i));
        }
        String string4 = stringBuilder.append(")").toString();
        String string5 = "FINAL KILL!";
        Pattern pattern = Pattern.compile("^ {2}.*" + string2 + " - .*[^A-Za-z0-9_]." + (String)object + "[^A-Za-z0-9_].*");
        Pattern pattern2 = Pattern.compile("^ {2}.*" + string2 + " - .*");
        Pattern pattern3 = Pattern.compile("^" + string4 + "[^A-Za-z0-9_].*" + string3 + ".*" + string5);
        Pattern pattern4 = Pattern.compile("^" + (String)object + "[^A-Za-z0-9_].*" + string5);
        Pattern pattern5 = Pattern.compile("^" + string4 + "[^A-Za-z0-9_].*" + string3 + ".*");
        Pattern pattern6 = Pattern.compile("^" + (String)object + "[^A-Za-z0-9_].*");
        Pattern pattern7 = Pattern.compile("^BED DESTRUCTION > Your Bed .*");
        Pattern pattern8 = Pattern.compile("^BED DESTRUCTION > .*" + string3 + ".*");
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.clear();
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.WIN);
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.LOSS);
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern3, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.FINAL_KILL);
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern4, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.FINAL_DEATH);
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern5, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KILL);
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern6, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.DEATH);
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern7, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BED_LOSS);
        this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.put(pattern8, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BED_BREAK);
    }

    @Override
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHROOHHRIHOHOROCRRHRCCIIHRROIR(String string) {
        if (string.contains(":")) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.NONE;
        }
        String string2 = string.replace("\n", "");
        for (Map.Entry<Pattern, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> entry : this.RORHICRHIOCOHIRCIRCHIHCRRHRORR.entrySet()) {
            Matcher matcher = entry.getKey().matcher(string2);
            if (!matcher.matches()) continue;
            if (entry.getValue() == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BED_LOSS) {
                this.ICHOCIRIRIORHHOHOHRHROORCHHOCR = true;
            }
            return entry.getValue();
        }
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.NONE;
    }
}

