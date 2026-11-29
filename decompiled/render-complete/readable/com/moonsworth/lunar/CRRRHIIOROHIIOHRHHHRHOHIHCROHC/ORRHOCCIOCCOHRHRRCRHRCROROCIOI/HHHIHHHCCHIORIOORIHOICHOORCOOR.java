/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Contract;

@CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/util/ResourceLocation"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/resources/ResourceLocation"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=35, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/resources/Identifier"})})})
public interface HHHIHHHCCHIORIOORIHOICHOORCOOR {
    @CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"resourceDomain"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=5, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"namespace"})})})
    public String bridge$getDomain();

    @CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"resourcePath"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=5, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"path"})})})
    public String bridge$getPath();

    @CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(value="<init>(Ljava/lang/String;Ljava/lang/String;)V")
    @Contract(value="_, _ -> new")
    public static HHHIHHHCCHIORIOORIHOICHOORCOOR create(String string, String string2) {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"<init>(Ljava/lang/String;)V"})}), @HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=24, ICRIROOHCRHHCHROORRCROOIOOROOI={})})
    @Contract(value="_ -> new")
    public static HHHIHHHCCHIORIOORIHOICHOORCOOR create(String string) {
        String[] stringArray = new String[]{"minecraft", string};
        int n = string.indexOf(58);
        if (n >= 0) {
            stringArray[1] = string.substring(n + 1);
            if (n >= 1) {
                stringArray[0] = string.substring(0, n);
            }
        }
        return HHHIHHHCCHIORIOORIHOICHOORCOOR.create(stringArray[0], stringArray[1]);
    }

    @Contract(value="_, _ -> new")
    public static HHHIHHHCCHIORIOORIHOICHOORCOOR OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, String string2) {
        if (string.contains(":")) {
            return HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string);
        }
        return HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string2, string);
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char c) {
        return c >= '0' && c <= '9' || c >= 'a' && c <= 'z' || c == '_' || c == ':' || c == '/' || c == '.' || c == '-';
    }

    public static boolean isValidPath(String string) {
        for (int i = 0; i < string.length(); ++i) {
            if (HHHIHHHCCHIORIOORIHOICHOORCOOR.validPathChar(string.charAt(i))) continue;
            return false;
        }
        return true;
    }

    public static boolean IRRRICRICIOHRRICOROHRIRIHRIOOI(String string) {
        for (int i = 0; i < string.length(); ++i) {
            if (HHHIHHHCCHIORIOORIHOICHOORCOOR.validNamespaceChar(string.charAt(i))) continue;
            return false;
        }
        return true;
    }

    public static boolean validPathChar(char c) {
        return c == '_' || c == '-' || c >= 'a' && c <= 'z' || c >= '0' && c <= '9' || c == '/' || c == '.';
    }

    public static boolean validNamespaceChar(char c) {
        return c == '_' || c == '-' || c >= 'a' && c <= 'z' || c >= '0' && c <= '9' || c == '.';
    }

    public static boolean ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(String string) {
        String[] stringArray = HHHIHHHCCHIORIOORIHOICHOORCOOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, ':');
        return HHHIHHHCCHIORIOORIHOICHOORCOOR.IRRRICRICIOHRRICOROHRIRIHRIOOI(StringUtils.isEmpty((CharSequence)stringArray[0]) ? "minecraft" : stringArray[0]) && HHHIHHHCCHIORIOORIHOICHOORCOOR.isValidPath(stringArray[1]);
    }

    private static String[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, char c) {
        String[] stringArray = new String[]{"minecraft", string};
        int n = string.indexOf(c);
        if (n >= 0) {
            stringArray[1] = string.substring(n + 1);
            if (n >= 1) {
                stringArray[0] = string.substring(0, n);
            }
        }
        return stringArray;
    }
}

