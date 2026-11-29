/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.base.Strings;
import com.lunarclient.adventure.matcher.ComponentMatcher;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.apache.commons.lang3.mutable.MutableInt;

@RRHICHRIRRRCORIIIOICHIOIROCCRO
public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private static final Pattern STRIP_COLOR_PATTERN = Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public static String stripColor(String string) {
        return STRIP_COLOR_PATTERN.matcher(string).replaceAll("");
    }

    public static String getTextContentForRendering(Component component) {
        StringBuilder stringBuilder = new StringBuilder();
        if (component.decoration(TextDecoration.OBFUSCATED) == TextDecoration.State.TRUE) {
            stringBuilder.append("\u00a7k");
        }
        if (component.decoration(TextDecoration.BOLD) == TextDecoration.State.TRUE) {
            stringBuilder.append("\u00a7l");
        }
        if (component.decoration(TextDecoration.STRIKETHROUGH) == TextDecoration.State.TRUE) {
            stringBuilder.append("\u00a7m");
        }
        if (component.decoration(TextDecoration.UNDERLINED) == TextDecoration.State.TRUE) {
            stringBuilder.append("\u00a7n");
        }
        if (component.decoration(TextDecoration.ITALIC) == TextDecoration.State.TRUE) {
            stringBuilder.append("\u00a7o");
        }
        if (stringBuilder.isEmpty()) {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asLegacyString(component);
        }
        return stringBuilder.append(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asLegacyString(component)).append("\u00a7r").toString();
    }

    public static String getTextContent(@Nullable Component component) {
        StringBuilder stringBuilder = new StringBuilder();
        if (component instanceof TextComponent) {
            TextComponent textComponent = (TextComponent)component;
            stringBuilder.append(textComponent.content());
        } else if (component instanceof TranslatableComponent) {
            return STRIP_COLOR_PATTERN.matcher(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRRHOCROIIICHCOICOCCCHIOROOHIO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge(component))).replaceAll("");
        }
        if (component != null) {
            for (Component component2 : component.children()) {
                stringBuilder.append(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component2));
            }
        }
        return stringBuilder.toString();
    }

    public static Component asAdventure(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.moonBridge$asAdventureComponent();
        }
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public static Component asAdventureCached(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.moonBridge$asAdventureComponent());
        }
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public static Style asAdventureStyle(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return ((HRIIORRRCCIIHRRIOHOHHIHROCIOHI)((Object)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)).moonBridge$asAdventureStyle();
    }

    public static Optional<TextComponent> asAdventureText(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        Component component = ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)((Object)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)).moonBridge$asAdventureComponent();
        if (component instanceof TextComponent) {
            return Optional.of((TextComponent)component);
        }
        return Optional.empty();
    }

    public static com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC asBridge(Component component) {
        if (component == null) {
            return null;
        }
        return ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)component)).moonBridge$asBridgeComponent();
    }

    public static com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO asBridgeStyle(Style style) {
        return ((com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)((Object)style)).moonBridge$asBridgeStyle();
    }

    public static String asLegacyString(Component component) {
        return LegacyComponentSerializer.legacySection().serialize(component);
    }

    public static TextComponent asAdventure(String string) {
        if (string == null) {
            return Component.empty();
        }
        if (string.contains("\u00a7")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string.charAt(0));
            for (int i = 1; i < string.length(); ++i) {
                if (string.charAt(i - 1) == '\u00a7') {
                    stringBuilder.append(Character.toLowerCase(string.charAt(i)));
                    continue;
                }
                stringBuilder.append(string.charAt(i));
            }
            return LegacyComponentSerializer.legacySection().deserialize(stringBuilder.toString());
        }
        return Component.text(string);
    }

    @Nullable
    public static Boolean asBoolean(TextDecoration.State state) {
        if (state == TextDecoration.State.TRUE) {
            return true;
        }
        if (state == TextDecoration.State.FALSE) {
            return false;
        }
        return null;
    }

    public static boolean doesComponentContain(Component component, String ... stringArray) {
        for (String string : stringArray) {
            if (string == null || string.isEmpty() || !ComponentMatcher.literal(string).matches(component)) continue;
            return true;
        }
        return false;
    }

    public static boolean doesComponentContainWord(Component component, String ... stringArray) {
        for (String string : stringArray) {
            if (Strings.isNullOrEmpty((String)string) || !ComponentMatcher.regex("(^|\\W)" + Pattern.quote(string) + "(\\W|$)").matches(component)) continue;
            return true;
        }
        return false;
    }

    public static boolean doesComponentEqual(Component component, String string) {
        if (string == null) {
            return false;
        }
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component).equals(string);
    }

    @Nullable
    public static TextComponent getFirstTextComponent(Component component) {
        Object object;
        if (component instanceof TextComponent && !(object = (TextComponent)component).content().isEmpty()) {
            return object;
        }
        for (Component component2 : component.children()) {
            TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFirstTextComponent(component2);
            if (textComponent == null) continue;
            return textComponent;
        }
        return null;
    }

    @Nullable
    public static Component getFirstColoredComponent(Component component) {
        if (component.style().color() != null) {
            return component;
        }
        for (Component component2 : component.children()) {
            Component component3 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFirstColoredComponent(component2);
            if (component3 == null) continue;
            return component3;
        }
        return null;
    }

    @Nullable
    public static TextComponent getLastTextComponent(Component component) {
        Object object;
        if (component instanceof TextComponent && !(object = (TextComponent)component).content().isEmpty()) {
            return object;
        }
        object = component.children();
        for (int i = object.size() - 1; i >= 0; --i) {
            TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getLastTextComponent((Component)object.get(i));
            if (textComponent == null) continue;
            return textComponent;
        }
        return null;
    }

    @Nullable
    public static TextComponent forTextComponents(Component component, Predicate<TextComponent> predicate) {
        Object object;
        if (component instanceof TextComponent && !(object = (TextComponent)component).content().isEmpty() && predicate.test((TextComponent)object)) {
            return object;
        }
        for (Component component2 : component.children()) {
            TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.forTextComponents(component2, predicate);
            if (textComponent == null) continue;
            return textComponent;
        }
        return null;
    }

    @Nullable
    private static TextComponent getTextComponentPiece(Component component, MutableInt mutableInt) {
        Object object;
        if (component instanceof TextComponent && !(object = (TextComponent)component).content().isEmpty()) {
            if (mutableInt.getValue() <= 0) {
                return object;
            }
            mutableInt.decrement();
        }
        for (Component component2 : component.children()) {
            TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextComponentPiece(component2, mutableInt);
            if (textComponent == null) continue;
            return textComponent;
        }
        return null;
    }

    @Nullable
    public static TextComponent getTextComponentPiece(Component component, int n) {
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextComponentPiece(component, new MutableInt(n));
    }

    public static boolean containsColoredText(Component component, TextColor textColor, String string) {
        Object object;
        if (component instanceof TextComponent && !(object = (TextComponent)component).content().isEmpty() && component.color() != null && component.color().value() == textColor.value() && object.content().contains(string)) {
            return true;
        }
        for (Component component2 : component.children()) {
            if (!ICOIIRIRRICCHHCCHRIHCHIROCOOHO.containsColoredText(component2, textColor, string)) continue;
            return true;
        }
        return false;
    }

    public static boolean containsColoredText(Component component, TextColor textColor, String ... stringArray) {
        Object object;
        if (component instanceof TextComponent && !(object = (TextComponent)component).content().isEmpty() && component.color() != null && component.color().value() == textColor.value()) {
            String object2 = object.content();
            for (String string : stringArray) {
                if (!object2.contains(string)) continue;
                return true;
            }
        }
        for (Component component2 : component.children()) {
            if (!ICOIIRIRRICCHHCCHRIHCHIROCOOHO.containsColoredText(component2, textColor, stringArray)) continue;
            return true;
        }
        return false;
    }

    public static TextComponent findFirst(Component component, String string) {
        Object object;
        if (component instanceof TextComponent && (object = (TextComponent)component).content().equals(string)) {
            return object;
        }
        for (Component component2 : component.children()) {
            TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.findFirst(component2, string);
            if (textComponent == null) continue;
            return textComponent;
        }
        return null;
    }

    public static boolean startsWith(Component component, String string) {
        TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFirstTextComponent(component);
        return textComponent != null && textComponent.content().startsWith(string);
    }

    public static boolean startsWith(Component component, String string, TextColor textColor) {
        TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFirstTextComponent(component);
        return textComponent != null && textComponent.color() != null && textComponent.color().value() == textColor.value() && textComponent.content().startsWith(string);
    }

    public static boolean startsWith(Component component, TextColor textColor) {
        TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFirstTextComponent(component);
        return textComponent != null && textComponent.color() != null && textComponent.color().value() == textColor.value();
    }

    public static boolean endsWith(Component component, String string) {
        TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFirstTextComponent(component);
        return textComponent != null && textComponent.content().endsWith(string);
    }

    public static boolean endsWith(Component component, String string, TextColor textColor) {
        TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getLastTextComponent(component);
        return textComponent != null && textComponent.color() != null && textComponent.color().value() == textColor.value() && textComponent.content().endsWith(string);
    }

    public static boolean endsWith(Component component, TextColor textColor) {
        TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFirstTextComponent(component);
        return textComponent != null && textComponent.color() != null && textComponent.color().value() == textColor.value();
    }

    public static float getTextWidth(Component component, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        return iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getStringWidth(component);
    }

    static {
    }
}

