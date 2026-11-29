/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static public Pattern CHOCROHIICCHOCRIICIOHORIIHIOCH = Pattern.compile("^\\[(?<sbLvl>\\d{1,3})\\] (?:\\[(?<rank>YOUTUBE|ADMIN)\\] )?(?<name>\\w{1,16})(?: (?<emblem>[^\u2672\u24b7\u127e\u2692])?(?<gamemode>[\u2600\u2672\u24b7])?(?<faction>[\u127e\u2692])?)?(?: \\((?<dungeonClass>\\w+)(?: (?<classLevelRoman>[IVXLC]+))?\\))?(?: (?<guest>\\[\u270c\\]))?$");

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCCRHHHHCOIIHHOOCOIIOIHOHHRRRC(String string) {
        int n;
        Matcher matcher = CHOCROHIICCHOCRIICIOHORIIHIOCH.matcher(string);
        if (!matcher.matches()) {
            return null;
        }
        try {
            n = Integer.parseInt(matcher.group("sbLvl"));
        }
        catch (Exception exception) {
            return null;
        }
        String string2 = matcher.group("rank");
        String string3 = matcher.group("name");
        String string4 = matcher.group("emblem");
        String string5 = matcher.group("gamemode");
        String string6 = matcher.group("faction");
        String string7 = matcher.group("dungeonClass");
        String string8 = matcher.group("classLevelRoman");
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, string2, string3, string4, string5, string6, string7, string8);
    }

    static {
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private int IOHIHRHOHHOHHICOHHCCICHHHIIRRO;
        @Nullable
        final private String HROHCOCICIHHOOIRCOHICOHHHICIRI;
        final private String RRHIHCRCHRROCICOIIRRCIOOIIHICH;
        @Nullable
        final private String HIOCHCHHHCRIROROORICRIRHHHCHOH;
        @Nullable
        final private String RICHCRORIIHCROORHIICROOOOIORHR;
        @Nullable
        final private String OIIOHIROIRRCRIIIOHCRCCHIOORIIO;
        @Nullable
        final private String OIOIHOCRORHRHOIHOHOHCRCCOHOCCH;
        @Nullable
        final private String HICRIIOHRHICHOIOCRORHCRORCHCII;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, @Nullable String string, String string2, @Nullable String string3, @Nullable String string4, @Nullable String string5, @Nullable String string6, @Nullable String string7) {
            super();
            this.IOHIHRHOHHOHHICOHHCCICHHHIIRRO = n;
            this.HROHCOCICIHHOOIRCOHICOHHHICIRI = string;
            this.RRHIHCRCHRROCICOIIRRCIOOIIHICH = string2;
            this.HIOCHCHHHCRIROROORICRIRHHHCHOH = string3;
            this.RICHCRORIIHCROORHIICROOOOIORHR = string4;
            this.OIIOHIROIRRCRIIIOHCRCCHIOORIIO = string5;
            this.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH = string6;
            this.HICRIIOHRHICHOIOCRORHCRORCHCII = string7;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "level;rank;playerName;emblem;gameMode;faction;dungeonClass;dungeonClassLevel", "IOHIHRHOHHOHHICOHHCCICHHHIIRRO", "HROHCOCICIHHOOIRCOHICOHHHICIRI", "RRHIHCRCHRROCICOIIRRCIOOIIHICH", "HIOCHCHHHCRIROROORICRIRHHHCHOH", "RICHCRORIIHCROORHIICROOOOIORHR", "OIIOHIROIRRCRIIIOHCRCCHIOORIIO", "OIOIHOCRORHRHOIHOHOHCRCCOHOCCH", "HICRIIOHRHICHOIOCRORHCRORCHCII"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "level;rank;playerName;emblem;gameMode;faction;dungeonClass;dungeonClassLevel", "IOHIHRHOHHOHHICOHHCCICHHHIIRRO", "HROHCOCICIHHOOIRCOHICOHHHICIRI", "RRHIHCRCHRROCICOIIRRCIOOIIHICH", "HIOCHCHHHCRIROROORICRIRHHHCHOH", "RICHCRORIIHCROORHIICROOOOIORHR", "OIIOHIROIRRCRIIIOHCRCCHIOORIIO", "OIOIHOCRORHRHOIHOHOHCRCCOHOCCH", "HICRIIOHRHICHOIOCRORHCRORCHCII"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "level;rank;playerName;emblem;gameMode;faction;dungeonClass;dungeonClassLevel", "IOHIHRHOHHOHHICOHHCCICHHHIIRRO", "HROHCOCICIHHOOIRCOHICOHHHICIRI", "RRHIHCRCHRROCICOIIRRCIOOIIHICH", "HIOCHCHHHCRIROROORICRIRHHHCHOH", "RICHCRORIIHCROORHIICROOOOIORHR", "OIIOHIROIRRCRIIIOHCRCCHIOORIIO", "OIOIHOCRORHRHOIHOHOHCRCCOHOCCH", "HICRIIOHRHICHOIOCRORHCRORCHCII"}, this, object);
        }

        public int level() {
            return this.IOHIHRHOHHOHHICOHHCCICHHHIIRRO;
        }

        @Nullable
        public String rank() {
            return this.HROHCOCICIHHOOIRCOHICOHHHICIRI;
        }

        public String playerName() {
            return this.RRHIHCRCHRROCICOIIRRCIOOIIHICH;
        }

        @Nullable
        public String CCICOHCHIOOHIIRRIIIIHOIRHCRCIC() {
            return this.HIOCHCHHHCRIROROORICRIRHHHCHOH;
        }

        @Nullable
        public String gameMode() {
            return this.RICHCRORIIHCROORHIICROOOOIORHR;
        }

        @Nullable
        public String faction() {
            return this.OIIOHIROIRRCRIIIOHCRCCHIOORIIO;
        }

        @Nullable
        public String dungeonClass() {
            return this.OIOIHOCRORHRHOIHOHOHCRCCOHOCCH;
        }

        @Nullable
        public String IROHOHIOHIHHHCRRCOHHOCHOCRCIIH() {
            return this.HICRIIOHRHICHOIOCRORHCRORCHCII;
        }
    }
}

