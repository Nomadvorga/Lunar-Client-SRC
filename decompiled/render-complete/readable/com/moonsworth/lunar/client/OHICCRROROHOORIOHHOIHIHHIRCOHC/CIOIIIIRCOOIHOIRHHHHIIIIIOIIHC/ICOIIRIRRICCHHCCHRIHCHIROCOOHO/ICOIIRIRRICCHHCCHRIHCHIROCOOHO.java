/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Lists
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.transform.ComponentTransform;
import com.lunarclient.adventure.transform.ComponentTransformer;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    @Nullable
    private List<ComponentTransformer> CROCOIRROOHHIHCCCHCRHCRCOIHRRC = null;
    private Pattern RIOHOHHHORIIOIOCHHIRCHRRRICCRC = Pattern.compile("");

    ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    protected boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        Examinable examinable;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CRIOCHHCCIHIRORROOIOROOIHHOIIC();
        boolean bl = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCCOIRCCRORRHOOHCCICHRRHOCCOHC().get() != OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OFF;
        boolean bl2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCRHOCIOHICCOIICCCIOIHOROCOOI().CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
        boolean bl3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIRCHRCHORHOORICRRHHIHRCCIROII().CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
        boolean bl4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICRHRRHIHIIHROCIOORCHCIICCRIRI().CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
        boolean bl5 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICHCOOHRIIORIRHRRHCORRORHOHORI().CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
        boolean bl6 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIICIRHOHHOIRHOHIHRRIIRIIOHIRH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
        if (bl || bl2 || bl3 || bl4 || bl5 || bl6) {
            Component component;
            examinable = ((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCCOIRCCRORRHOOHCCICHRRHOCCOHC().get()).getColor().getAdventureColor();
            Component component2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HICRCRHCRIICORHHIRICCRCOOCOOOH();
            String string = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName();
            TextComponent.Builder builder = (TextComponent.Builder)Component.text().content(string).color((TextColor)examinable);
            if (bl2) {
                builder.decorate(TextDecoration.BOLD);
            }
            if (bl3) {
                builder.decorate(TextDecoration.ITALIC);
            }
            if (bl4) {
                builder.decorate(TextDecoration.UNDERLINED);
            }
            if (bl5) {
                builder.decorate(TextDecoration.STRIKETHROUGH);
            }
            if (bl6) {
                builder.decorate(TextDecoration.OBFUSCATED);
            }
            if (!(component = ComponentTransformer.replaceLiteral(string, (BuildableComponent)builder.build()).transform(component2)).equals(component2)) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(component);
            }
        }
        if ((examinable = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HICRCRHCRIICORHHIRICCRCOOCOOOH(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC)) != null) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((Component)examinable);
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROHCCCORIIRICOCIHHROIOCRRRHOO() && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCICCHCHRHRIORHCOHCCORHOHRRHIH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.setCancelled(true);
            return true;
        }
        return false;
    }

    @Nullable
    private Component CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Component component, com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (this.CROCOIRROOHHIHCCCHCRHCRCOIHRRC == null) {
            return null;
        }
        Component component2 = component;
        for (ComponentTransformer componentTransformer : this.CROCOIRROOHHIHCCCHCRHCRCOIHRRC) {
            component2 = componentTransformer.transform(component2);
        }
        if (component.equals(component2)) {
            return null;
        }
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORIHRCOHCICICRHCIOHIIROOHRHOII = true;
        return component2;
    }

    @Contract(value="null -> null; !null -> !null")
    private List<Pattern> RCRCIRCCHIIHOCCRRICHICCCRHRHIH(@Nullable List<Pattern> list) {
        if (list == null) {
            return null;
        }
        ArrayList<Pattern> arrayList = new ArrayList<Pattern>();
        for (Pattern pattern : list) {
            if (pattern.toString().isEmpty() || pattern.toString().contains("()")) continue;
            arrayList.add(pattern);
        }
        return arrayList;
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        Pattern pattern;
        Object object;
        List<Pattern> list = this.RCRCIRCCHIIHOCCRRICHICCCRHRHIH((List<Pattern>)(switch (hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            default -> throw new IncompatibleClassChangeError();
            case HRIIORRRCCIIHRRIOHOHHIHROCIOHI.NORMAL -> {
                object = Lists.newArrayList(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHRCIIICIHCROIHIRHCIOIOCRCCIOC().ROIRORCRRHORHOIICCRIHOHOOOIORH());
                pattern = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHRCIIICIHCROIHIRHCIOIOCRCCIOC().HHOOIRHOCHHCIIIRIOOHIOHIOCIOCO();
                if (pattern != null) {
                    object.add(pattern);
                }
                object.add(this.RIOHOHHHORIIOIOCHHIRCHRRRICCRC);
                yield object;
            }
            case HRIIORRRCCIIHRRIOHOHHIHROCIOHI.HIGH -> {
                object = Lists.newArrayList(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHRCIIICIHCROIHIRHCIOIOCRCCIOC().RCOCOHIRRICHRCCIHICHHIIIHCHHHI());
                pattern = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHRCIIICIHCROIHIRHCIOIOCRCCIOC().RRHHCROHOCHICOCIIIROHHCORHRHIR();
                if (pattern != null) {
                    object.add(pattern);
                }
                object.add(this.RIOHOHHHORIIOIOCHHIRCHRRRICCRC);
                yield object;
            }
            case HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CUSTOM -> List.of(this.RIOHOHHHORIIOIOCHHIRCHRRRICCRC);
            case HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OFF -> null;
        }));
        if (list == null) {
            this.CROCOIRROOHHIHCCCHCRHCRCOIHRRC = null;
        } else {
            object = ComponentTransform.builder().textFunctor(string -> Strings.repeat((String)"*", (int)string.length())).build();
            pattern = new ImmutableList.Builder();
            for (Pattern pattern2 : list) {
                pattern.add(ComponentTransformer.of(ComponentPattern.pattern(pattern2), (ComponentTransform)object));
            }
            this.CROCOIRROOHHIHCCCHCRHCRCOIHRRC = pattern.build();
        }
    }

    protected void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(File file) {
        Object object;
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            object = "(";
            String string = ")";
            this.RIOHOHHHORIIOIOCHHIRCHRRRICCRC = Pattern.compile((String)object + this.CCHRCIIOCOOCHICHORRHRRORCHOIOH(Files.readAllLines(file.toPath())) + string, 2);
        }
        catch (IOException iOException) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Loading ChatMod");
        }
        object = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CRIOCHHCCIHIRORROOIOROOIHHOIIC();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((HRIIORRRCCIIHRRIOHOHHIHROCIOHI)((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).CHIHCIHOIOOIORICHOORIIOOCHIIRH().get());
    }

    private String CCHRCIIOCOOCHICHORRHRRORCHOIOH(List<String> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < list.size(); ++i) {
            String string = list.get(i);
            if (string.isBlank()) continue;
            stringBuilder.append('(');
            stringBuilder.append(Pattern.quote(string));
            stringBuilder.append(")");
            if (i == list.size() - 1) continue;
            stringBuilder.append('|');
        }
        return stringBuilder.toString();
    }
}

