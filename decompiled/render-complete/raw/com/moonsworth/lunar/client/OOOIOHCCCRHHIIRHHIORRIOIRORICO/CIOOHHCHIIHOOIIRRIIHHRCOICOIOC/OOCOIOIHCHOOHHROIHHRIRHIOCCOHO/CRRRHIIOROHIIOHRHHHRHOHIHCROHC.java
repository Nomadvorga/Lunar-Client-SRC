/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import lombok.Generated;
import lombok.NonNull;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    @NonNull
    private Component COORIHORRHCCIHHIIOORRIHRHOORRH;
    @NonNull
    private final Component OHHIHCRRHRORCIHHRHOIRIIOHOCIRO;
    @NotNull
    private String RHRCOHHCRIHCOCOOCROIHOIOCOOORC;
    @NonNull
    private final String CRHRHIRIOHROIRRHIIHHIOORRIHRHI;
    @NonNull
    private final String RIICHOHOOCHHOCCRRRHOORCCIRRHIH;
    public boolean ORIHRCOHCICICRHCIOHIIROOHRHOII = false;
    private boolean CRHHCOHIHRIHRIIICRHRIHCORIOROR = false;
    private boolean changed = false;

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@NotNull Component component) {
        super();
        this.COORIHORRHCCIHHIIOORRIHRHOORRH = component;
        this.OHHIHCRRHRORCIHHRHOIRIIOHOCIRO = component;
        this.CRHRHIRIOHROIRRHIIHHIOORRIHRHI = this.RHRCOHHCRIHCOCOOCROIHOIOCOOORC = PlainTextComponentSerializer.plainText().serialize(component);
        this.RIICHOHOOCHHOCCRRRHOORCCIRRHIH = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component);
    }

    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@NotNull Component component) {
        this.changed = true;
        this.COORIHORRHCCIHHIIOORRIHRHOORRH = component;
        this.RHRCOHHCRIHCOCOOCROIHOIOCOOORC = PlainTextComponentSerializer.plainText().serialize(component);
    }

    @NonNull
    @Generated
    public Component HICRCRHCRIICORHHIRICCRCOOCOOOH() {
        return this.COORIHORRHCCIHHIIOORRIHRHOORRH;
    }

    @NonNull
    @Generated
    public Component OOOCRCORIHOHOHIROORHRCHHIIIHIH() {
        return this.OHHIHCRRHRORCIHHRHOIRIIOHOCIRO;
    }

    @NotNull
    @Generated
    public String ORCIHIRRIHRCRHOOCIORIIIIIICCHI() {
        return this.RHRCOHHCRIHCOCOOCROIHOIOCOOORC;
    }

    @NonNull
    @Generated
    public String CCRRROIROCHOHCCCHCIIICHRICCCRC() {
        return this.CRHRHIRIOHROIRRHIIHHIOORRIHRHI;
    }

    @NonNull
    @Generated
    public String HIIRCCCHOORCOHIRRRRIIHIIICOOII() {
        return this.RIICHOHOOCHHOCCRRRHOORCCIRRHIH;
    }

    @Generated
    public boolean IROHCCCORIIRICOCIHHROIOCRRRHOO() {
        return this.ORIHRCOHCICICRHCIOHIIROOHRHOII;
    }

    @Generated
    public boolean OOIORHCOHOORROCRCOOORORCIIRHOR() {
        return this.CRHHCOHIHRIHRIIICRHRIHCORIOROR;
    }

    @Generated
    public boolean isChanged() {
        return this.changed;
    }

    @Generated
    public void IROOICRHIOHHCHCHOCCRCROCRRCOHR(boolean bl) {
        this.CRHHCOHIHRIHRIIICRHRIHCORIOROR = bl;
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        @Nullable
        private final Component component;
        @Nullable
        private final String HOCCRIHOCIIRRRHHIROCHCROCCOOOC;
        private final int HCROIRIORHOCOIRRIRORCHICIOCICH;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable Component component, int n) {
            super();
            this.component = component;
            this.HOCCRIHOCIIRRRHHIROCHCROCCOOOC = component == null ? null : PlainTextComponentSerializer.plainText().serialize(component);
            this.HCROIRIORHOCOIRRIRORCHICIOCICH = n;
        }

        @Nullable
        @Generated
        public Component OORCROIHCOHOIHIRORCCRHHRIIRCCR() {
            return this.component;
        }

        @Nullable
        @Generated
        public String ICORHOCRRHRCRCIOROHIHHOHHOOOOR() {
            return this.HOCCRIHOCIIRRRHHIROCHCROCCOOOC;
        }

        @Generated
        public int getType() {
            return this.HCROIRIORHOCOIRRIRORCHICIOCICH;
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull Component component) {
            super(component);
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        private final int IOHHCHOIOHIIIHCOICROCHHHCHRCHI;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@NotNull Component component, int n) {
            super(component);
            this.IOHHCHOIOHIIIHCOICROCHHHCHRCHI = n;
        }

        @Generated
        public int RHOHRCICOIHHRIRICHRCHRIHIIIRRR() {
            return this.IOHHCHOIOHIIIHCOICROCHHHCHRCHI;
        }
    }
}

