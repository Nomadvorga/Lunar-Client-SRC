/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import org.jetbrains.annotations.Nullable;

public interface ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public void lunar$setColorHolder(@Nullable Function<Float, Integer> var1);

    @Nullable
    public Function<Float, Integer> lunar$getColorHolder();

    public void lunar$setShadowState(boolean var1);

    public boolean lunar$getShadowState();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    default public String bridge$getFormattedText(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    default public String bridge$getUnFormattedText(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        throw new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    public float bridge$getStringWidth(String var1);

    public float bridge$getStringWidth(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    default public float bridge$getStringWidth(Component component) {
        return this.bridge$getStringWidth(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge(component));
    }

    public float bridge$drawShadow(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, float var3, float var4, int var5);

    default public float bridge$drawShadow(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, int n) {
        return this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.bridge$getFormattedText(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC), f, f2, n);
    }

    default public float bridge$drawShadow(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Component component, float f, float f2, int n) {
        return this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContentForRendering(component), f, f2, n == -1 && component.color() != null ? component.color().value() : n);
    }

    default public float bridge$drawString(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, Function<Float, Integer> function, boolean bl) {
        this.lunar$setColorHolder(function);
        int n = function.apply(Float.valueOf(f + f2));
        if (bl) {
            this.lunar$setShadowState(true);
            this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n);
            this.lunar$setShadowState(false);
        }
        float f3 = this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n, false);
        this.lunar$setColorHolder(null);
        return f3;
    }

    public float bridge$drawString(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, float var3, float var4, int var5, boolean var6);

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Component component, float f, float f2, int n, boolean bl) {
        COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR;
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HRORRRHHCRIIOICRHCORHROIOORRIR() && oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH() && (cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORORRCIRHORCOHRCRHOHRCHHCCCIRH().RIRCHOHHRCORHIRHHCORCRHHHIHROR().orElse(null)) != null) {
            cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, component, Math.round(f), Math.round(f2), n, bl);
            return this.bridge$getStringWidth(component);
        }
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, component, f, f2, n, bl);
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, int n, boolean bl) {
        COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR;
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HRORRRHHCRIIOICRHCORHROIOORRIR() && oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH() && (cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORORRCIRHORCOHRCRHOHRCHHCCCIRH().RIRCHOHHRCORHIRHHCORCRHHHIHROR().orElse(null)) != null) {
            cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(string), Math.round(f), Math.round(f2), n, bl);
            return this.bridge$getStringWidth(string);
        }
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n, bl);
    }

    default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, int n, boolean bl) {
        COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR;
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HRORRRHHCRIIOICRHCORHROIOORRIR() && oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH() && (cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORORRCIRHORCOHRCRHOHRCHHCCCIRH().RIRCHOHHRCORHIRHHCORCRHHHIHROR().orElse(null)) != null) {
            cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.bridge$drawString$v1_20_0(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Math.round(f), Math.round(f2), n, bl);
        } else {
            this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, f, f2, n, bl);
        }
    }

    default public float bridge$drawString(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, Function<Float, Integer> function, boolean bl) {
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.bridge$getFormattedText(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC), f, f2, function, bl);
    }

    default public float bridge$drawString(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, int n, boolean bl) {
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.bridge$getFormattedText(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC), f, f2, n, bl);
    }

    default public float bridge$drawString(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Component component, float f2, float f3, Function<Float, Integer> function, boolean bl) {
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContentForRendering(component), f2, f3, component.color() == null ? function : f -> component.color().value(), bl);
    }

    default public float bridge$drawString(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Component component, float f, float f2, int n, boolean bl) {
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContentForRendering(component), f, f2, n == -1 && component.color() != null ? component.color().value() : n, bl);
    }

    private float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Supplier<Float> supplier, Runnable runnable, boolean bl) {
        if (bl) {
            runnable.run();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(0.0, 0.0, -0.5);
            float f = supplier.get().floatValue();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(0.0, 0.0, 0.5);
            return f + 1.0f;
        }
        return supplier.get().floatValue();
    }

    private float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, float f, float f2, Function<Float, Integer> function, IntFunction<Float> intFunction, IntConsumer intConsumer, boolean bl) {
        this.lunar$setColorHolder(function);
        int n = function.apply(Float.valueOf(f + f2));
        if (bl) {
            this.lunar$setShadowState(true);
            intConsumer.accept(n);
            this.lunar$setShadowState(false);
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(0.0, 0.0, -0.5);
            float f3 = intFunction.apply(n).floatValue();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(0.0, 0.0, 0.5);
            this.lunar$setColorHolder(null);
            return f3 + 1.0f;
        }
        float f4 = intFunction.apply(n).floatValue();
        this.lunar$setColorHolder(null);
        return f4;
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, TextComponent textComponent, float f, float f2, int n, boolean bl, boolean bl2) {
        List<Component> list;
        int n2 = n;
        if (textComponent.style().color() != null) {
            n2 = n & 0xFF000000 | textComponent.style().color().value() & 0xFFFFFF;
        }
        if (bl2) {
            list = ((TextComponent.Builder)((TextComponent.Builder)Component.text().content(textComponent.content()).style(textComponent.style())).color(null)).build();
            f = this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, (Component)((Object)list), f, f2, n2, bl);
        } else {
            f = this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, textComponent.content(), f, f2, n2, bl);
        }
        list = textComponent.children();
        for (int i = 0; i < list.size(); ++i) {
            Component component = list.get(i);
            if (component instanceof TextComponent) {
                TextComponent textComponent2 = (TextComponent)component;
                f = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, textComponent2, f, f2, n, bl, bl2);
                continue;
            }
            f = this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, component, f, f2, n, bl);
        }
        return f;
    }

    default public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, int n, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, () -> Float.valueOf(this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n, false)), () -> this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n), bl);
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, Function<Float, Integer> function, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, f, f2, function, n -> Float.valueOf(this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n, false)), n -> this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n), bl);
    }

    default public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, int n, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, () -> Float.valueOf(this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, f, f2, n, false)), () -> this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, f, f2, n), bl);
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, Function<Float, Integer> function, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, f, f2, function, n -> Float.valueOf(this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, f, f2, n, false)), n -> this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, f, f2, n), bl);
    }

    default public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Component component, float f, float f2, int n, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, () -> Float.valueOf(this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, component, f, f2, n, false)), () -> this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, component, f, f2, n), bl);
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Component component, float f, float f2, Function<Float, Integer> function, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, f, f2, function, n -> Float.valueOf(this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, component, f, f2, n, false)), n -> this.bridge$drawShadow(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, component, f, f2, n), bl);
    }

    default public float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, int n, boolean bl) {
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, f), f2, n, bl);
    }

    default public float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Component component, float f, float f2, int n, boolean bl) {
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, component, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(component, f), f2, n, bl);
    }

    default public float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, int n, boolean bl) {
        return this.bridge$drawString(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, f), f2, n, bl);
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, float f) {
        float f2 = this.bridge$getStringWidth(string);
        return f - f2 / 2.0f;
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f) {
        float f2 = this.bridge$getStringWidth(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        return f - f2 / 2.0f;
    }

    default public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Component component, float f) {
        float f2 = this.bridge$getStringWidth(component);
        return f - f2 / 2.0f;
    }

    public List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> bridge$wrapLines(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, int var2);

    default public int HRORHRCOCCRRRCOOCICOOIIHHOIORO() {
        return 9;
    }

    default public void tick() {
    }

    default public void clearCaches() {
    }

    default public float bridge$boldWidth() {
        return 1.0f;
    }

    @Nullable
    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getCodepointCharData(int n) {
        return null;
    }

    @Nullable
    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] CCOROHICRRICCICCIIOIIORRRIRHIC(String string) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[string.length()];
        for (int i = 0; i < cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray.length; ++i) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray[i] = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.bridge$getCodepointCharData(string.codePointAt(i));
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private float CROHHRIOOOCOHICIORIRIHHRIRHRHC;
        final private float IIIHICHIIRCICHHOCOHRIOOHIRRIHC;
        final private boolean COOOIHRIORIRRCRROHOHOCHRCIIRIR;
        final private int ORRICCHCRRIIHIHCORRORHOIHCCCHI;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, boolean bl, int n) {
            super();
            this.CROHHRIOOOCOHICIORIRIHHRIRHRHC = f;
            this.IIIHICHIIRCICHHOCOHRIOOHIRRIHC = f2;
            this.COOOIHRIORIRRCRROHOHOCHRCIIRIR = bl;
            this.ORRICCHCRRIIHIHCORRORHOIHCCCHI = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "glyphStart;glyphEnd;inBaseAtlas;index", "CROHHRIOOOCOHICIORIRIHHRIRHRHC", "IIIHICHIIRCICHHOCOHRIOOHIRRIHC", "COOOIHRIORIRRCRROHOHOCHRCIIRIR", "ORRICCHCRRIIHIHCORRORHOIHCCCHI"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "glyphStart;glyphEnd;inBaseAtlas;index", "CROHHRIOOOCOHICIORIRIHHRIRHRHC", "IIIHICHIIRCICHHOCOHRIOOHIRRIHC", "COOOIHRIORIRRCRROHOHOCHRCIIRIR", "ORRICCHCRRIIHIHCORRORHOIHCCCHI"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "glyphStart;glyphEnd;inBaseAtlas;index", "CROHHRIOOOCOHICIORIRIHHRIRHRHC", "IIIHICHIIRCICHHOCOHRIOOHIRRIHC", "COOOIHRIORIRRCRROHOHOCHRCIIRIR", "ORRICCHCRRIIHIHCORRORHOIHCCCHI"}, this, object);
        }

        public float RORIIRIHCOCCRRORHRIHRRROOOHOOO() {
            return this.CROHHRIOOOCOHICIORIRIHHRIRHRHC;
        }

        public float CHCOIIHRHRCOHROOORCOHHHCIRHCHI() {
            return this.IIIHICHIIRCICHHOCOHRIOOHIRRIHC;
        }

        public boolean CHHIORCOCROOHIRHRORRICCOHHHHCO() {
            return this.COOOIHRIORIRRCRROHOHOCHRCIIRIR;
        }

        public int index() {
            return this.ORRICCHCRRIIHIHCORRORHOIHCCCHI;
        }
    }
}

