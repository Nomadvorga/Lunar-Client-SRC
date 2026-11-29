/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import lombok.Generated;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.ComponentIteratorFlag;
import net.kyori.adventure.text.ComponentIteratorType;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.PatternReplacementResult;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.format.ShadowColor;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.StyleBuilderApplicable;
import net.kyori.adventure.text.format.StyleSetter;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.util.ARGBLike;
import net.kyori.adventure.util.IntFunction2;
import net.kyori.examination.ExaminableProperty;
import net.kyori.examination.Examiner;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
Component {
    private Object IRRROOIIOCHHOIROCRCICOROCIORCO;
    private int width = -1;
    final private Component HIHHHCIRHCOIOHOHIHROOICROROCCO;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Component component) {
        super();
        this.HIHHHCIRHCOIOHOHIHROOICROROCCO = component;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int n) {
        this.width = n;
    }

    public Object RHCICIHCRHOOHCHOIHIIHRCOOHIIIO() {
        return this.IRRROOIIOCHHOIROCRCICOROCIORCO;
    }

    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(Object object) {
        this.IRRROOIIOCHHOIROCRCICOROCIORCO = object;
    }

    @Override
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC moonBridge$asBridgeComponent() {
        return ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)this.HIHHHCIRHCOIOHOHIHROOICROROCCO)).moonBridge$asBridgeComponent();
    }

    @Override
    @Generated
    public List<Component> children() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.children();
    }

    @Override
    @Generated
    public Component children(List<? extends ComponentLike> list) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.children(list);
    }

    @Override
    @Generated
    public boolean contains(Component component) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.contains(component);
    }

    @Override
    @Generated
    public boolean contains(Component component, BiPredicate<? super Component, ? super Component> biPredicate) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.contains(component, biPredicate);
    }

    @Override
    @Deprecated
    @Generated
    public void detectCycle(Component component) {
        this.HIHHHCIRHCOIOHOHIHROOICROROCCO.detectCycle(component);
    }

    @Override
    @Generated
    public Component append(Component component) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.append(component);
    }

    @Override
    @Generated
    public Component append(ComponentLike componentLike) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.append(componentLike);
    }

    @Override
    @Generated
    public Component append(ComponentBuilder<?, ?> componentBuilder) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.append(componentBuilder);
    }

    @Override
    @Generated
    public Component appendNewline() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.appendNewline();
    }

    @Override
    @Generated
    public Component appendSpace() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.appendSpace();
    }

    @Override
    @Generated
    public Component append(ComponentLike ... componentLikeArray) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.append(componentLikeArray);
    }

    @Override
    @Generated
    public Component append(List<? extends ComponentLike> list) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.append(list);
    }

    @Override
    @Generated
    public Component applyFallbackStyle(Style style) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.applyFallbackStyle(style);
    }

    @Override
    @Generated
    public Component applyFallbackStyle(StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.applyFallbackStyle(styleBuilderApplicableArray);
    }

    @Override
    @Generated
    public Style style() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.style();
    }

    @Override
    @Generated
    public Component style(Style style) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.style(style);
    }

    @Override
    @Generated
    public Component style(Consumer<Style.Builder> consumer) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.style(consumer);
    }

    @Override
    @Generated
    public Component style(Consumer<Style.Builder> consumer, Style.Merge.Strategy strategy) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.style(consumer, strategy);
    }

    @Override
    @Generated
    public Component style(Style.Builder builder) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.style(builder);
    }

    @Override
    @Generated
    public Component mergeStyle(Component component) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.mergeStyle(component);
    }

    @Override
    @Generated
    public Component mergeStyle(Component component, Style.Merge ... mergeArray) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.mergeStyle(component, mergeArray);
    }

    @Override
    @Generated
    public Component mergeStyle(Component component, Set<Style.Merge> set) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.mergeStyle(component, set);
    }

    @Override
    @Generated
    public Key font() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.font();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_font(Key key) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.font(key);
    }

    @Override
    @Generated
    public TextColor color() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.color();
    }

    @Override
    @Generated
    public ShadowColor shadowColor() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.shadowColor();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_color(TextColor textColor) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.color(textColor);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_colorIfAbsent(TextColor textColor) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.colorIfAbsent(textColor);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_shadowColor(ARGBLike aRGBLike) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.shadowColor(aRGBLike);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_shadowColorIfAbsent(ARGBLike aRGBLike) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.shadowColorIfAbsent(aRGBLike);
    }

    @Override
    @Generated
    public boolean hasDecoration(TextDecoration textDecoration) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.hasDecoration(textDecoration);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorate(TextDecoration textDecoration) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decorate(textDecoration);
    }

    @Override
    @Generated
    public TextDecoration.State decoration(TextDecoration textDecoration) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decoration(textDecoration);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decoration(TextDecoration textDecoration, boolean bl) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decoration(textDecoration, bl);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decoration(TextDecoration textDecoration, TextDecoration.State state) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decoration(textDecoration, state);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorationIfAbsent(TextDecoration textDecoration, TextDecoration.State state) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decorationIfAbsent(textDecoration, state);
    }

    @Override
    @Generated
    public Map<TextDecoration, TextDecoration.State> decorations() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decorations();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorations(Map<TextDecoration, TextDecoration.State> map) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decorations((Map)map);
    }

    @Override
    @Generated
    public ClickEvent clickEvent() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.clickEvent();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_clickEvent(ClickEvent clickEvent) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.clickEvent(clickEvent);
    }

    @Override
    @Generated
    public HoverEvent<?> hoverEvent() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.hoverEvent();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_hoverEvent(HoverEventSource<?> hoverEventSource) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.hoverEvent((HoverEventSource)hoverEventSource);
    }

    @Override
    @Generated
    public String insertion() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.insertion();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_insertion(String string) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.insertion(string);
    }

    @Override
    @Generated
    public boolean hasStyling() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.hasStyling();
    }

    @Override
    @Generated
    public Component replaceText(Consumer<TextReplacementConfig.Builder> consumer) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(consumer);
    }

    @Override
    @Generated
    public Component replaceText(TextReplacementConfig textReplacementConfig) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(textReplacementConfig);
    }

    @Override
    @Generated
    public Component compact() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.compact();
    }

    @Override
    @Generated
    public Component compact(Style style) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.compact(style);
    }

    @Override
    @Generated
    public Iterable<Component> iterable(ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.iterable(componentIteratorType, componentIteratorFlagArray);
    }

    @Override
    @Generated
    public Iterable<Component> iterable(ComponentIteratorType componentIteratorType, Set<ComponentIteratorFlag> set) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.iterable(componentIteratorType, set);
    }

    @Override
    @Generated
    public Iterator<Component> iterator(ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.iterator(componentIteratorType, componentIteratorFlagArray);
    }

    @Override
    @Generated
    public Iterator<Component> iterator(ComponentIteratorType componentIteratorType, Set<ComponentIteratorFlag> set) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.iterator(componentIteratorType, set);
    }

    @Override
    @Generated
    public Spliterator<Component> spliterator(ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.spliterator(componentIteratorType, componentIteratorFlagArray);
    }

    @Override
    @Generated
    public Spliterator<Component> spliterator(ComponentIteratorType componentIteratorType, Set<ComponentIteratorFlag> set) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.spliterator(componentIteratorType, set);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(String string, ComponentLike componentLike) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(string, componentLike);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(pattern, function);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceFirstText(String string, ComponentLike componentLike) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceFirstText(string, componentLike);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceFirstText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceFirstText(pattern, function);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(String string, ComponentLike componentLike, int n) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(string, componentLike, n);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function, int n) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(pattern, function, n);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(String string, ComponentLike componentLike, IntFunction2<PatternReplacementResult> intFunction2) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(string, componentLike, intFunction2);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function, IntFunction2<PatternReplacementResult> intFunction2) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.replaceText(pattern, function, intFunction2);
    }

    @Override
    @Generated
    public void componentBuilderApply(ComponentBuilder<?, ?> componentBuilder) {
        this.HIHHHCIRHCOIOHOHIHROOICROROCCO.componentBuilderApply(componentBuilder);
    }

    @Override
    @Generated
    public Component asComponent() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.asComponent();
    }

    @Override
    @Generated
    public HoverEvent<Component> asHoverEvent(UnaryOperator<Component> unaryOperator) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.asHoverEvent(unaryOperator);
    }

    @Override
    @Generated
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.examinableProperties();
    }

    @Override
    @Generated
    public String examinableName() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.examinableName();
    }

    @Override
    @Generated
    public <R> R examine(Examiner<R> examiner) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.examine(examiner);
    }

    @Override
    @Generated
    public HoverEvent<Component> asHoverEvent() {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO.asHoverEvent();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorate(TextDecoration ... textDecorationArray) {
        return (Component)this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decorate(textDecorationArray);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorations(Set<TextDecoration> set, boolean bl) {
        return (Component)this.HIHHHCIRHCOIOHOHIHROOICROROCCO.decorations(set, bl);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_insertion(String string) {
        return this.net_kyori_adventure_text_Component_insertion(string);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_hoverEvent(HoverEventSource hoverEventSource) {
        return this.net_kyori_adventure_text_format_StyleSetter_hoverEvent(hoverEventSource);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_clickEvent(ClickEvent clickEvent) {
        return this.net_kyori_adventure_text_Component_clickEvent(clickEvent);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorations(Set set, boolean bl) {
        return this.net_kyori_adventure_text_format_StyleSetter_decorations(set, bl);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorations(Map map) {
        return this.net_kyori_adventure_text_format_StyleSetter_decorations(map);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorationIfAbsent(TextDecoration textDecoration, TextDecoration.State state) {
        return this.net_kyori_adventure_text_Component_decorationIfAbsent(textDecoration, state);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_decoration(TextDecoration textDecoration, TextDecoration.State state) {
        return this.net_kyori_adventure_text_Component_decoration(textDecoration, state);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_decoration(TextDecoration textDecoration, boolean bl) {
        return this.net_kyori_adventure_text_Component_decoration(textDecoration, bl);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorate(TextDecoration[] textDecorationArray) {
        return this.net_kyori_adventure_text_Component_decorate(textDecorationArray);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorate(TextDecoration textDecoration) {
        return this.net_kyori_adventure_text_Component_decorate(textDecoration);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_shadowColorIfAbsent(ARGBLike aRGBLike) {
        return this.net_kyori_adventure_text_Component_shadowColorIfAbsent(aRGBLike);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_shadowColor(ARGBLike aRGBLike) {
        return this.net_kyori_adventure_text_Component_shadowColor(aRGBLike);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_colorIfAbsent(TextColor textColor) {
        return this.net_kyori_adventure_text_Component_colorIfAbsent(textColor);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_color(TextColor textColor) {
        return this.net_kyori_adventure_text_Component_color(textColor);
    }

    @Override
    @Generated
    public StyleSetter net_kyori_adventure_text_format_StyleSetter_font(Key key) {
        return this.net_kyori_adventure_text_Component_font(key);
    }
}

