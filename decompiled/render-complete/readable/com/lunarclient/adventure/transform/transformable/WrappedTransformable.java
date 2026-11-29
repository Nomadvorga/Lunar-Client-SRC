/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.transform.transformable;

import com.lunarclient.adventure.transform.renderer.ComponentTransformRenderer;
import com.lunarclient.adventure.transform.transformable.ComponentTransformable;
import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.utils.AdventureMixins;
import com.lunarclient.adventure.utils.AdventureUtils;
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
import net.kyori.adventure.text.TranslatableComponent;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.TestOnly;

@TestOnly
public class WrappedTransformable
implements ComponentTransformable,
Component {
    private final Component delegate;

    @Override
    @Nullable
    public <S extends ComponentTransformRenderer.State> ComponentTransformRenderer.TransformableResult renderSelf(@NotNull ComponentTransformRenderer<S> componentTransformRenderer, @NotNull Component component, @Nullable List<Transformation<?, ?>> list, @NotNull S s2) {
        Component component2;
        if (component instanceof WrappedTransformable) {
            component2 = (WrappedTransformable)component;
            component = component2.getDelegate();
        }
        if (component instanceof TextComponent) {
            component2 = (TextComponent)component;
            return AdventureMixins.renderSelfText((TextComponent)component2, componentTransformRenderer, component, list, s2);
        }
        if (component instanceof TranslatableComponent) {
            TranslatableComponent translatableComponent = (TranslatableComponent)component;
            return AdventureMixins.renderSelfTranslatable(translatableComponent, componentTransformRenderer, component, list, s2);
        }
        return null;
    }

    public static Component attemptWrap(Component component) {
        if (!AdventureUtils.IS_RUNNING_TEST) {
            throw new RuntimeException("WrappedTransformable shouldn't be used outside of tests!");
        }
        if (component instanceof TextComponent || component instanceof TranslatableComponent) {
            return new WrappedTransformable(component);
        }
        return component;
    }

    @Generated
    public Component getDelegate() {
        return this.delegate;
    }

    @Generated
    private WrappedTransformable(Component component) {
        super();
        this.delegate = component;
    }

    @Override
    @Generated
    public List<Component> children() {
        return this.getDelegate().children();
    }

    @Override
    @Generated
    public Component children(List<? extends ComponentLike> list) {
        return this.getDelegate().children(list);
    }

    @Override
    @Generated
    public boolean contains(Component component) {
        return this.getDelegate().contains(component);
    }

    @Override
    @Generated
    public boolean contains(Component component, BiPredicate<? super Component, ? super Component> biPredicate) {
        return this.getDelegate().contains(component, biPredicate);
    }

    @Override
    @Deprecated
    @Generated
    public void detectCycle(Component component) {
        this.getDelegate().detectCycle(component);
    }

    @Override
    @Generated
    public Component append(Component component) {
        return this.getDelegate().append(component);
    }

    @Override
    @Generated
    public Component append(ComponentLike componentLike) {
        return this.getDelegate().append(componentLike);
    }

    @Override
    @Generated
    public Component append(ComponentBuilder<?, ?> componentBuilder) {
        return this.getDelegate().append(componentBuilder);
    }

    @Override
    @Generated
    public Component appendNewline() {
        return this.getDelegate().appendNewline();
    }

    @Override
    @Generated
    public Component appendSpace() {
        return this.getDelegate().appendSpace();
    }

    @Override
    @Generated
    public Component append(ComponentLike ... componentLikeArray) {
        return this.getDelegate().append(componentLikeArray);
    }

    @Override
    @Generated
    public Component append(List<? extends ComponentLike> list) {
        return this.getDelegate().append(list);
    }

    @Override
    @Generated
    public Component applyFallbackStyle(Style style) {
        return this.getDelegate().applyFallbackStyle(style);
    }

    @Override
    @Generated
    public Component applyFallbackStyle(StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return this.getDelegate().applyFallbackStyle(styleBuilderApplicableArray);
    }

    @Override
    @Generated
    public Style style() {
        return this.getDelegate().style();
    }

    @Override
    @Generated
    public Component style(Style style) {
        return this.getDelegate().style(style);
    }

    @Override
    @Generated
    public Component style(Consumer<Style.Builder> consumer) {
        return this.getDelegate().style(consumer);
    }

    @Override
    @Generated
    public Component style(Consumer<Style.Builder> consumer, Style.Merge.Strategy strategy) {
        return this.getDelegate().style(consumer, strategy);
    }

    @Override
    @Generated
    public Component style(Style.Builder builder) {
        return this.getDelegate().style(builder);
    }

    @Override
    @Generated
    public Component mergeStyle(Component component) {
        return this.getDelegate().mergeStyle(component);
    }

    @Override
    @Generated
    public Component mergeStyle(Component component, Style.Merge ... mergeArray) {
        return this.getDelegate().mergeStyle(component, mergeArray);
    }

    @Override
    @Generated
    public Component mergeStyle(Component component, Set<Style.Merge> set) {
        return this.getDelegate().mergeStyle(component, set);
    }

    @Override
    @Generated
    public Key font() {
        return this.getDelegate().font();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_font(Key key) {
        return this.getDelegate().font(key);
    }

    @Override
    @Generated
    public TextColor color() {
        return this.getDelegate().color();
    }

    @Override
    @Generated
    public ShadowColor shadowColor() {
        return this.getDelegate().shadowColor();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_color(TextColor textColor) {
        return this.getDelegate().color(textColor);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_colorIfAbsent(TextColor textColor) {
        return this.getDelegate().colorIfAbsent(textColor);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_shadowColor(ARGBLike aRGBLike) {
        return this.getDelegate().shadowColor(aRGBLike);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_shadowColorIfAbsent(ARGBLike aRGBLike) {
        return this.getDelegate().shadowColorIfAbsent(aRGBLike);
    }

    @Override
    @Generated
    public boolean hasDecoration(TextDecoration textDecoration) {
        return this.getDelegate().hasDecoration(textDecoration);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorate(TextDecoration textDecoration) {
        return this.getDelegate().decorate(textDecoration);
    }

    @Override
    @Generated
    public TextDecoration.State decoration(TextDecoration textDecoration) {
        return this.getDelegate().decoration(textDecoration);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decoration(TextDecoration textDecoration, boolean bl) {
        return this.getDelegate().decoration(textDecoration, bl);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decoration(TextDecoration textDecoration, TextDecoration.State state) {
        return this.getDelegate().decoration(textDecoration, state);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorationIfAbsent(TextDecoration textDecoration, TextDecoration.State state) {
        return this.getDelegate().decorationIfAbsent(textDecoration, state);
    }

    @Override
    @Generated
    public Map<TextDecoration, TextDecoration.State> decorations() {
        return this.getDelegate().decorations();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorations(Map<TextDecoration, TextDecoration.State> map) {
        return this.getDelegate().decorations((Map)map);
    }

    @Override
    @Generated
    public ClickEvent clickEvent() {
        return this.getDelegate().clickEvent();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_clickEvent(ClickEvent clickEvent) {
        return this.getDelegate().clickEvent(clickEvent);
    }

    @Override
    @Generated
    public HoverEvent<?> hoverEvent() {
        return this.getDelegate().hoverEvent();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_hoverEvent(HoverEventSource<?> hoverEventSource) {
        return this.getDelegate().hoverEvent((HoverEventSource)hoverEventSource);
    }

    @Override
    @Generated
    public String insertion() {
        return this.getDelegate().insertion();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_insertion(String string) {
        return this.getDelegate().insertion(string);
    }

    @Override
    @Generated
    public boolean hasStyling() {
        return this.getDelegate().hasStyling();
    }

    @Override
    @Generated
    public Component replaceText(Consumer<TextReplacementConfig.Builder> consumer) {
        return this.getDelegate().replaceText(consumer);
    }

    @Override
    @Generated
    public Component replaceText(TextReplacementConfig textReplacementConfig) {
        return this.getDelegate().replaceText(textReplacementConfig);
    }

    @Override
    @Generated
    public Component compact() {
        return this.getDelegate().compact();
    }

    @Override
    @Generated
    public Component compact(Style style) {
        return this.getDelegate().compact(style);
    }

    @Override
    @Generated
    public Iterable<Component> iterable(ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.getDelegate().iterable(componentIteratorType, componentIteratorFlagArray);
    }

    @Override
    @Generated
    public Iterable<Component> iterable(ComponentIteratorType componentIteratorType, Set<ComponentIteratorFlag> set) {
        return this.getDelegate().iterable(componentIteratorType, set);
    }

    @Override
    @Generated
    public Iterator<Component> iterator(ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.getDelegate().iterator(componentIteratorType, componentIteratorFlagArray);
    }

    @Override
    @Generated
    public Iterator<Component> iterator(ComponentIteratorType componentIteratorType, Set<ComponentIteratorFlag> set) {
        return this.getDelegate().iterator(componentIteratorType, set);
    }

    @Override
    @Generated
    public Spliterator<Component> spliterator(ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.getDelegate().spliterator(componentIteratorType, componentIteratorFlagArray);
    }

    @Override
    @Generated
    public Spliterator<Component> spliterator(ComponentIteratorType componentIteratorType, Set<ComponentIteratorFlag> set) {
        return this.getDelegate().spliterator(componentIteratorType, set);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(String string, ComponentLike componentLike) {
        return this.getDelegate().replaceText(string, componentLike);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function) {
        return this.getDelegate().replaceText(pattern, function);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceFirstText(String string, ComponentLike componentLike) {
        return this.getDelegate().replaceFirstText(string, componentLike);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceFirstText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function) {
        return this.getDelegate().replaceFirstText(pattern, function);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(String string, ComponentLike componentLike, int n) {
        return this.getDelegate().replaceText(string, componentLike, n);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function, int n) {
        return this.getDelegate().replaceText(pattern, function, n);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(String string, ComponentLike componentLike, IntFunction2<PatternReplacementResult> intFunction2) {
        return this.getDelegate().replaceText(string, componentLike, intFunction2);
    }

    @Override
    @Deprecated
    @Generated
    public Component replaceText(Pattern pattern, Function<TextComponent.Builder, ComponentLike> function, IntFunction2<PatternReplacementResult> intFunction2) {
        return this.getDelegate().replaceText(pattern, function, intFunction2);
    }

    @Override
    @Generated
    public void componentBuilderApply(ComponentBuilder<?, ?> componentBuilder) {
        this.getDelegate().componentBuilderApply(componentBuilder);
    }

    @Override
    @Generated
    public Component asComponent() {
        return this.getDelegate().asComponent();
    }

    @Override
    @Generated
    public HoverEvent<Component> asHoverEvent(UnaryOperator<Component> unaryOperator) {
        return this.getDelegate().asHoverEvent(unaryOperator);
    }

    @Override
    @Generated
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return this.getDelegate().examinableProperties();
    }

    @Override
    @Generated
    public String examinableName() {
        return this.getDelegate().examinableName();
    }

    @Override
    @Generated
    public <R> R examine(Examiner<R> examiner) {
        return this.getDelegate().examine(examiner);
    }

    @Override
    @Generated
    public HoverEvent<Component> asHoverEvent() {
        return this.getDelegate().asHoverEvent();
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorate(TextDecoration ... textDecorationArray) {
        return (Component)this.getDelegate().decorate(textDecorationArray);
    }

    @Override
    @Generated
    public Component net_kyori_adventure_text_Component_decorations(Set<TextDecoration> set, boolean bl) {
        return (Component)this.getDelegate().decorations(set, bl);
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

