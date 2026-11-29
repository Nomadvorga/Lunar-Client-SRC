/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ORHCIRRHIIIOHOCOOIOIRORIOCCICR;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    static final private List<Function<String, Optional<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>>> RIRICOCIORCHCIORHRIIIOOROHIRRH = List.of(CRIHCRIRROOHHOHCCHOCIICHHIRRHR::IRIOIICOCIHIICHCIOCIOIHRHCOIHR, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::IRIOIICOCIHIICHCIOCIOIHRHCOIHR, RRHICHRIRRRCORIIIOICHIOIROCCRO::IRIOIICOCIHIICHCIOCIOIHRHCOIHR, HRIIORRRCCIIHRRIOHOHHIHROCIOHI::IRIOIICOCIHIICHCIOCIOIHRHCOIHR, OOOIOHCCCRHHIIRHHIORRIOIRORICO::IRIOIICOCIHIICHCIOCIOIHRHCOIHR, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC::IRIOIICOCIHIICHCIOCIOIHRHCOIHR, ICOIIRIRRICCHHCCHRIHCHIROCOOHO::IRIOIICOCIHIICHCIOCIOIHRHCOIHR, CRRRHIIOROHIIOHRHHHRHOHIHCROHC::IRIOIICOCIHIICHCIOCIOIHRHCOIHR);

    public static Optional<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CHOOCCCIRRHRHCHRCORCHCRHORRHOI(String string) {
        for (Function<String, Optional<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>> function : RIRICOCIORCHCIORHRIIIOOROHIRRH) {
            Optional<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> optional = function.apply(string);
            if (!optional.isPresent()) continue;
            return optional;
        }
        return Optional.empty();
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }

    public static final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private String OIRRRHRRICHRORICRCHIOIHIIICHHC;
        final private String ORRCRRRIHHOCRHOOHHORHHRROHIROC;
        final private String HICCHHCRCIRRROIROOHICOIOHOOCIC;
        static final private Pattern HHROHIHHRRRHRHHOICHHORIIHCIOOO = Pattern.compile("^Co-op > (?:\\[(?<rank>[^]]+)] )?(?<name>\\w+): (?<msg>.+)$");

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable String string, String string2, String string3) {
            super();
            this.OIRRRHRRICHRORICRCHIOIHIIICHHC = string;
            this.ORRCRRRIHHOCRHOOHHORHHRROHIROC = string2;
            this.HICCHHCRCIRRROIROOHICOIOHOOCIC = string3;
        }

        public static Optional<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = HHROHIHHRRRHRHHOICHHORIIHCIOOO.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(matcher.group("rank"), matcher.group("name"), matcher.group("msg")));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "senderRank;sender;message", "OIRRRHRRICHRORICRCHIOIHIIICHHC", "ORRCRRRIHHOCRHOOHHORHHRROHIROC", "HICCHHCRCIRRROIROOHICOIOHOOCIC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "senderRank;sender;message", "OIRRRHRRICHRORICRCHIOIHIIICHHC", "ORRCRRRIHHOCRHOOHHORHHRROHIROC", "HICCHHCRCIRRROIROOHICOIOHOOCIC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "senderRank;sender;message", "OIRRRHRRICHRORICRCHIOIHIIICHHC", "ORRCRRRIHHOCRHOOHHORHHRROHIROC", "HICCHHCRCIRRROIROOHICOIOHOOCIC"}, this, object);
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.OIRRRHRRICHRORICRCHIOIHIIICHHC;
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return this.ORRCRRRIHHOCRHOOHHORHHRROHIROC;
        }

        @Override
        public String message() {
            return this.HICCHHCRCIRRROIROOHICOIOHOOCIC;
        }

        static {
        }
    }

    public static final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private String HOHHCICROOOHRIIOCIHOOIRCIRIICC;
        final private String ICHRROORCICHICHIRRHROHICCIRHOI;
        final private String HHOCIHCIOORCHOOHRHROORORORORCC;
        static final private Pattern RIHIHHHCHOICIIIIRCICIHIROOOCCR = Pattern.compile("^To (?:\\[(?<rank>[^]]+)] )?(?<name>\\w+): (?<msg>.+)$");

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable String string, String string2, String string3) {
            super();
            this.HOHHCICROOOHRIIOCIHOOIRCIRIICC = string;
            this.ICHRROORCICHICHIRRHROHICCIRHOI = string2;
            this.HHOCIHCIOORCHOOHRHROORORORORCC = string3;
        }

        public static Optional<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = RIHIHHHCHOICIIIIRCICIHIROOOCCR.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(matcher.group("rank"), matcher.group("name"), matcher.group("msg")));
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName();
        }

        @Override
        public boolean IHHIHHICIRCOICHOIHCICOICHCOIOI() {
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "senderRank;receiver;message", "HOHHCICROOOHRIIOCIHOOIRCIRIICC", "ICHRROORCICHICHIRRHROHICCIRHOI", "HHOCIHCIOORCHOOHRHROORORORORCC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "senderRank;receiver;message", "HOHHCICROOOHRIIOCIHOOIRCIRIICC", "ICHRROORCICHICHIRRHROHICCIRHOI", "HHOCIHCIOORCHOOHRHROORORORORCC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "senderRank;receiver;message", "HOHHCICROOOHRIIOCIHOOIRCIRIICC", "ICHRROORCICHICHIRRHROHICCIRHOI", "HHOCIHCIOORCHOOHRHROORORORORCC"}, this, object);
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.HOHHCICROOOHRIIOCIHOOIRCIRIICC;
        }

        public String OHCIIROCHIHCCRHIOOHCHCHICRICHC() {
            return this.ICHRROORCICHICHIRRHROHICCIRHOI;
        }

        @Override
        public String message() {
            return this.HHOCIHCIOORCHOOHRHROORORORORCC;
        }

        static {
        }
    }

    public static final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private String IOOOOIHOCOHIHCRIHOHRHCOIOIOICI;
        final private String OHHRHOCIHICHIIOHCOOOHIRORCIROC;
        final private String OORRHOOIHORHOHRCCROCIHOOIRCRRC;
        static final private Pattern CICCIRHHOCRICHCOOCRIIOICIIOOIR = Pattern.compile("^From (?:\\[(?<rank>[^]]+)] )?(?<name>\\w+): (?<msg>.+)$");

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@Nullable String string, String string2, String string3) {
            super();
            this.IOOOOIHOCOHIHCRIHOHRHCOIOIOICI = string;
            this.OHHRHOCIHICHIIOHCOOOHIRORCIROC = string2;
            this.OORRHOOIHORHOHRCCROCIHOOIRCRRC = string3;
        }

        public static Optional<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = CICCIRHHOCRICHCOOCRIIOICIIOOIR.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(matcher.group("rank"), matcher.group("name"), matcher.group("msg")));
        }

        @Override
        public boolean IHHIHHICIRCOICHOIHCICOICHCOIOI() {
            return false;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "senderRank;sender;message", "IOOOOIHOCOHIHCRIHOHRHCOIOIOICI", "OHHRHOCIHICHIIOHCOOOHIRORCIROC", "OORRHOOIHORHOHRCCROCIHOOIRCRRC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "senderRank;sender;message", "IOOOOIHOCOHIHCRIHOHRHCOIOIOICI", "OHHRHOCIHICHIIOHCOOOHIRORCIROC", "OORRHOOIHORHOHRCCROCIHOOIRCRRC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "senderRank;sender;message", "IOOOOIHOCOHIHCRIHOHRHCOIOIOICI", "OHHRHOCIHICHIIOHCOOOHIRORCIROC", "OORRHOOIHORHOHRCCROCIHOOIRCRRC"}, this, object);
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.IOOOOIHOCOHIHCRIHOHRHCOIOIOICI;
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return this.OHHRHOCIHICHIIOHCOOOHIRORCIROC;
        }

        @Override
        public String message() {
            return this.OORRHOOIHORHOHRCCROCIHOOIRCRRC;
        }

        static {
        }
    }

    public static final class OOOIOHCCCRHHIIRHHIORRIOIRORICO
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private String IICRIOIOHICHORORICIHOOCIRRHIIR;
        final private String RCOCCHHIHRRCOHIRROCIHRRHIOHOIH;
        @Nullable
        final private String ICCCRIOIRHHOCHHHRRIOOIHHCCORIH;
        final private String IOHOOCHRIRCHHRIIOHIOCRIHRROHRR;
        static final private Pattern ORRCORCCCOCRCIHROIRIIOCCOHICCC = Pattern.compile("^Officer > (?:\\[(?<rank>[^]]+)] )?(?<name>\\w+)(?: \\[(?<guildRank>[^]]+)\\])?: (?<msg>.+)$");

        public OOOIOHCCCRHHIIRHHIORRIOIRORICO(@Nullable String string, String string2, @Nullable String string3, String string4) {
            super();
            this.IICRIOIOHICHORORICIHOOCIRRHIIR = string;
            this.RCOCCHHIHRRCOHIRROCIHRRHIOHOIH = string2;
            this.ICCCRIOIRHHOCHHHRRIOOIHHCCORIH = string3;
            this.IOHOOCHRIRCHHRIIOHIOCRIHRROHRR = string4;
        }

        public static Optional<OOOIOHCCCRHHIIRHHIORRIOIRORICO> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = ORRCORCCCOCRCIHROIRIIOCCOHICCC.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new OOOIOHCCCRHHIIRHHIORRIOIRORICO(matcher.group("rank"), matcher.group("name"), matcher.group("guildRank"), matcher.group("msg")));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "senderRank;sender;senderGuildRank;message", "IICRIOIOHICHORORICIHOOCIRRHIIR", "RCOCCHHIHRRCOHIRROCIHRRHIOHOIH", "ICCCRIOIRHHOCHHHRRIOOIHHCCORIH", "IOHOOCHRIRCHHRIIOHIOCRIHRROHRR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "senderRank;sender;senderGuildRank;message", "IICRIOIOHICHORORICIHOOCIRRHIIR", "RCOCCHHIHRRCOHIRROCIHRRHIOHOIH", "ICCCRIOIRHHOCHHHRRIOOIHHCCORIH", "IOHOOCHRIRCHHRIIOHIOCRIHRROHRR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOOIOHCCCRHHIIRHHIORRIOIRORICO.class, "senderRank;sender;senderGuildRank;message", "IICRIOIOHICHORORICIHOOCIRRHIIR", "RCOCCHHIHRRCOHIRROCIHRRHIOHOIH", "ICCCRIOIRHHOCHHHRRIOOIHHCCORIH", "IOHOOCHRIRCHHRIIOHIOCRIHRROHRR"}, this, object);
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.IICRIOIOHICHORORICIHOOCIRRHIIR;
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return this.RCOCCHHIHRRCOHIRROCIHRRHIOHOIH;
        }

        @Nullable
        public String OOOIRRHOIIOHRCOIHROOHCHIICOORI() {
            return this.ICCCRIOIRHHOCHHHRRIOOIHHCCORIH;
        }

        @Override
        public String message() {
            return this.IOHOOCHRIRCHHRIIOHIOCRIHRROHRR;
        }

        static {
        }
    }

    public static final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private String HCCHRCRHHOROIRROHCOOHOCCOHIRRH;
        final private String HCHRRRCRCICOOICRCIIIRIIORRCRIC;
        @Nullable
        final private String OICHOHOIOHOOOIHCICRCICCRCOOHHC;
        final private String HHOHIHOICHOHROHRHHORHHRCHCCRHR;
        static final private Pattern ICOHHICRHRICRICIOOOROHRIHIOOIO = Pattern.compile("^Guild > (?:\\[(?<rank>[^]]+)] )?(?<name>\\w+)(?: \\[(?<guildRank>[^]]+)\\])?: (?<msg>.+)$");

        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(@Nullable String string, String string2, @Nullable String string3, String string4) {
            super();
            this.HCCHRCRHHOROIRROHCOOHOCCOHIRRH = string;
            this.HCHRRRCRCICOOICRCIIIRIIORRCRIC = string2;
            this.OICHOHOIOHOOOIHCICRCICCRCOOHHC = string3;
            this.HHOHIHOICHOHROHRHHORHHRCHCCRHR = string4;
        }

        public static Optional<HRIIORRRCCIIHRRIOHOHHIHROCIOHI> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = ICOHHICRHRICRICIOOOROHRIHIOOIO.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(matcher.group("rank"), matcher.group("name"), matcher.group("guildRank"), matcher.group("msg")));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "senderRank;sender;senderGuildRank;message", "HCCHRCRHHOROIRROHCOOHOCCOHIRRH", "HCHRRRCRCICOOICRCIIIRIIORRCRIC", "OICHOHOIOHOOOIHCICRCICCRCOOHHC", "HHOHIHOICHOHROHRHHORHHRCHCCRHR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "senderRank;sender;senderGuildRank;message", "HCCHRCRHHOROIRROHCOOHOCCOHIRRH", "HCHRRRCRCICOOICRCIIIRIIORRCRIC", "OICHOHOIOHOOOIHCICRCICCRCOOHHC", "HHOHIHOICHOHROHRHHORHHRCHCCRHR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class, "senderRank;sender;senderGuildRank;message", "HCCHRCRHHOROIRROHCOOHOCCOHIRRH", "HCHRRRCRCICOOICRCIIIRIIORRCRIC", "OICHOHOIOHOOOIHCICRCICCRCOOHHC", "HHOHIHOICHOHROHRHHORHHRCHCCRHR"}, this, object);
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.HCCHRCRHHOROIRROHCOOHOCCOHIRRH;
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return this.HCHRRRCRCICOOICRCIIIRIIORRCRIC;
        }

        @Nullable
        public String OOOIRRHOIIOHRCOIHROOHCHIICOORI() {
            return this.OICHOHOIOHOOOIHCICRCICCRCOOHHC;
        }

        @Override
        public String message() {
            return this.HHOHIHOICHOHROHRHHORHHRCHCCRHR;
        }

        static {
        }
    }

    public static final class RRHICHRIRRRCORIIIOICHIOIROCCRO
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private String OHICHHCOIHRHHOCHCCHOCIIIHRCICI;
        final private String RHICRRRIHCIIOOIORORORCCIORHIIR;
        final private String CCRHROOOIHOROHRRRHCCORHRCHCCOI;
        static final private Pattern HICHRCICRIHCCRICOICOCIOCIRHIOC = Pattern.compile("^Party > (?:\\[(?<rank>[^]]+)] )?(?<name>\\w+): (?<msg>.+)$");

        public RRHICHRIRRRCORIIIOICHIOIROCCRO(@Nullable String string, String string2, String string3) {
            super();
            this.OHICHHCOIHRHHOCHCCHOCIIIHRCICI = string;
            this.RHICRRRIHCIIOOIORORORCCIORHIIR = string2;
            this.CCRHROOOIHOROHRRRHCCORHRCHCCOI = string3;
        }

        public static Optional<RRHICHRIRRRCORIIIOICHIOIROCCRO> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = HICHRCICRIHCCRICOICOCIOCIRHIOC.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new RRHICHRIRRRCORIIIOICHIOIROCCRO(matcher.group("rank"), matcher.group("name"), matcher.group("msg")));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{RRHICHRIRRRCORIIIOICHIOIROCCRO.class, "senderRank;sender;message", "OHICHHCOIHRHHOCHCCHOCIIIHRCICI", "RHICRRRIHCIIOOIORORORCCIORHIIR", "CCRHROOOIHOROHRRRHCCORHRCHCCOI"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{RRHICHRIRRRCORIIIOICHIOIROCCRO.class, "senderRank;sender;message", "OHICHHCOIHRHHOCHCCHOCIIIHRCICI", "RHICRRRIHCIIOOIORORORCCIORHIIR", "CCRHROOOIHOROHRRRHCCORHRCHCCOI"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{RRHICHRIRRRCORIIIOICHIOIROCCRO.class, "senderRank;sender;message", "OHICHHCOIHRHHOCHCCHOCIIIHRCICI", "RHICRRRIHCIIOOIORORORCCIORHIIR", "CCRHROOOIHOROHRRRHCCORHRCHCCOI"}, this, object);
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.OHICHHCOIHRHHOCHCCHOCIIIHRCICI;
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return this.RHICRRRIHCIIOOIORORORCCIORHIIR;
        }

        @Override
        public String message() {
            return this.CCRHROOOIHOROHRRRHCCORHRCHCCOI;
        }

        static {
        }
    }

    public static final class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private Integer RIROOIOOCCIOHRRHICIOCIIHIRRCCO;
        @Nullable
        final private String CRCIIHCHHOHOIICRHOHROHORRCHOCO;
        @Nullable
        final private String HRHRCOHOICIIOCHIHIRHHCCIOCHRIO;
        final private String ICIORHOCHRIORCORIHRORIHROHCIIR;
        final private String IOCHHRROCHHHIORHCORHOIICRRHORC;
        static final private Pattern COORCCIHIICHCIIIHCIOCOHCRRRHCH = Pattern.compile("^(?:\\[(?<sblvl>\\d+)] )?(?:(?<emblems>[^a-zA-Z\\[ ]{1,3}) )?\\[\u270c] (?:\\[(?<rank>[^]]+)] )?(?<name>\\w+): (?<msg>.+)$");

        public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(@Nullable Integer n, @Nullable String string, @Nullable String string2, String string3, String string4) {
            super();
            this.RIROOIOOCCIOHRRHICIOCIIHIRRCCO = n;
            this.CRCIIHCHHOHOIICRHOHROHORRCHOCO = string;
            this.HRHRCOHOICIIOCHIHIRHHCCIOCHRIO = string2;
            this.ICIORHOCHRIORCORIHRORIHROHCIIR = string3;
            this.IOCHHRROCHHHIORHCORHOIICRRHORC = string4;
        }

        public static Optional<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = COORCCIHIICHCIIIHCIOCOHCRRRHCH.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(matcher.group("sblvl")).orElse(null), matcher.group("emblems"), matcher.group("rank"), matcher.group("name"), matcher.group("msg")));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "senderSbLvl;senderEmblems;senderRank;sender;message", "RIROOIOOCCIOHRRHICIOCIIHIRRCCO", "CRCIIHCHHOHOIICRHOHROHORRCHOCO", "HRHRCOHOICIIOCHIHIRHHCCIOCHRIO", "ICIORHOCHRIORCORIHRORIHROHCIIR", "IOCHHRROCHHHIORHCORHOIICRRHORC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "senderSbLvl;senderEmblems;senderRank;sender;message", "RIROOIOOCCIOHRRHICIOCIIHIRRCCO", "CRCIIHCHHOHOIICRHOHROHORRCHOCO", "HRHRCOHOICIIOCHIHIRHHCCIOCHRIO", "ICIORHOCHRIORCORIHRORIHROHCIIR", "IOCHHRROCHHHIORHCORHOIICRRHORC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class, "senderSbLvl;senderEmblems;senderRank;sender;message", "RIROOIOOCCIOHRRHICIOCIIHIRRCCO", "CRCIIHCHHOHOIICRHOHROHORRCHOCO", "HRHRCOHOICIIOCHIHIRHHCCIOCHRIO", "ICIORHOCHRIORCORIHRORIHROHCIIR", "IOCHHRROCHHHIORHCORHOIICRRHORC"}, this, object);
        }

        @Nullable
        public Integer OHIRICCCCHIOIIOCIRROHRCCHRRRHR() {
            return this.RIROOIOOCCIOHRRHICIOCIIHIRRCCO;
        }

        @Nullable
        public String IRHRICCCHRHRIICCRCCCOOHHCCICOI() {
            return this.CRCIIHCHHOHOIICRHOHROHORRCHOCO;
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.HRHRCOHOICIIOCHIHIRHHCCIOCHRIO;
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return this.ICIORHOCHRIORCORIHRORIHROHCIIR;
        }

        @Override
        public String message() {
            return this.IOCHHRROCHHHIORHCORHOIICRRHORC;
        }

        static {
        }
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        final private Integer HIROHHHICRORIHIOCRCHOCRCOHIIRC;
        @Nullable
        final private String HHRHCICCHRRCRRHOHROIORROIROOHC;
        @Nullable
        final private String HCCCOCOCOCCOOHOORIOIOCCHCCOCOR;
        final private String OROIHOIOOIRRCHIOOCRIIHHROROCRH;
        final private String ICCCOHCIOIHOCHRHCOICRRCCOCCRIH;
        static final private Pattern ROHCIRIIHCOICOOCHCHRCIHOOIHHOH = Pattern.compile("^(?:\\[(?<sblvl>\\d+)] )?(?:(?<emblems>[^a-zA-Z\\[ ]{1,3}) )?(?:\\[(?<rank>[^]]+)] )?(?<name>\\w+): (?<msg>.+)$");

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable Integer n, @Nullable String string, @Nullable String string2, String string3, String string4) {
            super();
            this.HIROHHHICRORIHIOCRCHOCRCOHIIRC = n;
            this.HHRHCICCHRRCRRHOHROIORROIROOHC = string;
            this.HCCCOCOCOCCOOHOORIOIOCCHCCOCOR = string2;
            this.OROIHOIOOIRRCHIOOCRIIHHROROCRH = string3;
            this.ICCCOHCIOIHOCHRHCOICRRCCOCCRIH = string4;
        }

        public static Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IRIOIICOCIHIICHCIOCIOIHRHCOIHR(String string) {
            Matcher matcher = ROHCIRIIHCOICOOCHCHRCIHOOIHHOH.matcher(string);
            if (!matcher.matches()) {
                return Optional.empty();
            }
            return Optional.of(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(matcher.group("sblvl")).orElse(null), matcher.group("emblems"), matcher.group("rank"), matcher.group("name"), matcher.group("msg")));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "senderSbLvl;senderEmblems;senderRank;sender;message", "HIROHHHICRORIHIOCRCHOCRCOHIIRC", "HHRHCICCHRRCRRHOHROIORROIROOHC", "HCCCOCOCOCCOOHOORIOIOCCHCCOCOR", "OROIHOIOOIRRCHIOOCRIIHHROROCRH", "ICCCOHCIOIHOCHRHCOICRRCCOCCRIH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "senderSbLvl;senderEmblems;senderRank;sender;message", "HIROHHHICRORIHIOCRCHOCRCOHIIRC", "HHRHCICCHRRCRRHOHROIORROIROOHC", "HCCCOCOCOCCOOHOORIOIOCCHCCOCOR", "OROIHOIOOIRRCHIOOCRIIHHROROCRH", "ICCCOHCIOIHOCHRHCOICRRCCOCCRIH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "senderSbLvl;senderEmblems;senderRank;sender;message", "HIROHHHICRORIHIOCRCHOCRCOHIIRC", "HHRHCICCHRRCRRHOHROIORROIROOHC", "HCCCOCOCOCCOOHOORIOIOCCHCCOCOR", "OROIHOIOOIRRCHIOOCRIIHHROROCRH", "ICCCOHCIOIHOCHRHCOICRRCCOCCRIH"}, this, object);
        }

        @Nullable
        public Integer OHIRICCCCHIOIIOCIRROHRCCHRRRHR() {
            return this.HIROHHHICRORIHIOCRCHOCRCOHIIRC;
        }

        @Nullable
        public String IRHRICCCHRHRIICCRCCCOOHHCCICOI() {
            return this.HHRHCICCHRRCRRHOHROIORROIROOHC;
        }

        @Nullable
        public String IIHCIRCORRCRHHRHHRRCCICCRRIOCI() {
            return this.HCCCOCOCOCCOOHOORIOIOCCHCCOCOR;
        }

        @Override
        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI() {
            return this.OROIHOIOOIRRCHIOOCRIIHHROROCRH;
        }

        @Override
        public String message() {
            return this.ICCCOHCIOIHOCHRHCOICRRCCOCCRIH;
        }

        static {
        }
    }

    public static interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        public String message();

        public String OIHRIOHCHHOCRHHHIOCIHCICHCIHCI();

        default public boolean IHHIHHICIRCOICHOIHCICOICHCOIOI() {
            return this.OIHRIOHCHHOCRHHHIOCIHCICHCIHCI().equals(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName()) || com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIRCCICOOCRHICHHIHHIHCHCOCCCHR != null && this.OIHRIOHCHHOCRHHHIOCIHCICHCIHCI().equals(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIRCCICOOCRHICHHIHHIHCHCOCCCHR);
        }
    }
}

