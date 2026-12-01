/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.CaseFormat
 *  lombok.Generated
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.util;

import com.google.common.base.CaseFormat;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.apache.commons.lang3.text.WordUtils;
import org.intellij.lang.annotations.Subst;

public final class HOCOROROOHOOCRHOROHHCIOOHIIIRO {
    public static List<String> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, float f, boolean bl) {
        f -= bl ? 15.5f : 0.0f;
        if (!string.contains(" ")) {
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, f);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        float f2 = 0.0f;
        for (String string2 : string.split(" ")) {
            float f3 = f2 + HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(string2);
            if (f3 < f) {
                stringBuilder.append(string2).append(" ");
                f2 = f3 + 1.0f;
                continue;
            }
            if (f2 == 0.0f) {
                arrayList.addAll(HOCOROROOHOOCRHOROHHCIOOHIIIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string2, f, false));
                continue;
            }
            arrayList.add(stringBuilder.toString().charAt(stringBuilder.length() - 1) == ' ' ? stringBuilder.toString().substring(0, stringBuilder.toString().length() - 1) : stringBuilder.toString());
            f2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(string2) + 1.0f;
            stringBuilder = new StringBuilder(string2).append(" ");
        }
        arrayList.add(stringBuilder.toString().charAt(stringBuilder.length() - 1) == ' ' ? stringBuilder.toString().substring(0, stringBuilder.toString().length() - 1) : stringBuilder.toString());
        return arrayList;
    }

    public static boolean OCCIOIROROCRRHIOHHCCOHHOICOORR(String string) {
        return string.length() <= 16 && string.chars().filter(n -> n <= 32 || n >= 127).findAny().isEmpty();
    }

    public static String HOOOIOROIRCICCRORHCORIHRRICHRI(String string) {
        if (string.isEmpty()) {
            return " ";
        }
        return string.substring(0, 1).toUpperCase();
    }

    public static String ICRIOHICHCCOIOCRCIICRICORRIHCR(String string) {
        String string2 = string.replaceAll("_", " ");
        return WordUtils.capitalize((String)string2);
    }

    @Subst(value="UPPER_SNAKE")
    public static String ICORIIHHHHOCIHIOOCRHCROHRHHCII(String string) {
        string = string.replace("-", "_");
        StringBuilder stringBuilder = new StringBuilder(String.valueOf(Character.toUpperCase(string.charAt(0))));
        boolean bl = false;
        for (int i = 1; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c == '_') {
                bl = true;
                stringBuilder.append(c);
                continue;
            }
            if (Character.isLowerCase(c)) {
                bl = false;
                stringBuilder.append(Character.toUpperCase(c));
                continue;
            }
            if (!bl) {
                stringBuilder.append("_");
            }
            bl = true;
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    @Subst(value="CamelCase")
    public static String HRHHIHCRCCIORIOOIIHROOIIRHIOHH(String string, boolean bl) {
        string = string.replace("-", "_");
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl2 = !bl;
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c == '_') {
                bl2 = false;
                continue;
            }
            if (bl2) {
                stringBuilder.append(Character.toLowerCase(c));
                continue;
            }
            stringBuilder.append(Character.toUpperCase(c));
            bl2 = true;
        }
        return stringBuilder.toString();
    }

    @Subst(value="kebab-case")
    public static String RHIIOCICCIIRHCRRHOCRIIOROHIRHI(String string) {
        return CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_HYPHEN, string);
    }

    @Generated
    private HOCOROROOHOOCRHOROHHCIOOHIIIRO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

