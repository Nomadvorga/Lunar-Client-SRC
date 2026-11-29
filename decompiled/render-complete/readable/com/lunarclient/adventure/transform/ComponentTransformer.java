/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.transform;

import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.transform.ComponentTransform;
import com.lunarclient.adventure.transform.renderer.ComponentTransformRenderer;
import com.lunarclient.adventure.transform.renderer.ComponentTransformRendererImpl;
import java.util.function.BiFunction;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.NotNull;

public class ComponentTransformer {
    private final ComponentPattern pattern;
    private final ComponentTransform transform;

    @NotNull
    public Component transform(@NotNull Component component) {
        return ComponentTransformRendererImpl.INSTANCE.render(component, new ComponentTransformRendererImpl.StateImpl(this.pattern, this.transform));
    }

    @NotNull
    public <S extends ComponentTransformRenderer.State> Component transform(@NotNull ComponentTransformRenderer<S> componentTransformRenderer, @NotNull Component component) {
        return componentTransformRenderer.render(component, componentTransformRenderer.createState(this.pattern, this.transform));
    }

    @NotNull
    public <S extends ComponentTransformRenderer.State> Component transform(@NotNull ComponentTransformRenderer<S> componentTransformRenderer, @NotNull S s2, @NotNull Component component) {
        return componentTransformRenderer.render(component, s2);
    }

    @NotNull
    public <S extends ComponentTransformRenderer.State> Component transform(@NotNull ComponentTransformRenderer<S> componentTransformRenderer, @NotNull BiFunction<ComponentPattern, ComponentTransform, S> biFunction, @NotNull Component component) {
        return componentTransformRenderer.render(component, (ComponentTransformRenderer.State)biFunction.apply(this.pattern, this.transform));
    }

    @NotNull
    public static ComponentTransformer replaceLiteral(String string, String string2) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.replace(string2));
    }

    @NotNull
    public static ComponentTransformer replaceLiteral(String string, ComponentBuilder componentBuilder) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.textReplace(componentBuilder));
    }

    @NotNull
    public static ComponentTransformer replaceLiteral(String string, BuildableComponent buildableComponent) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.textReplace(buildableComponent));
    }

    @NotNull
    public static ComponentTransformer replaceRegex(@RegExp String string, String string2) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.replace(string2));
    }

    @NotNull
    public static ComponentTransformer replaceRegex(@RegExp String string, ComponentBuilder componentBuilder) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.replace(componentBuilder));
    }

    @NotNull
    public static ComponentTransformer replaceRegex(@RegExp String string, BuildableComponent buildableComponent) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.replace(buildableComponent));
    }

    @NotNull
    public static ComponentTransformer replacePattern(Pattern pattern, String string) {
        return new ComponentTransformer(ComponentPattern.pattern(pattern), ComponentTransform.replace(string));
    }

    @NotNull
    public static ComponentTransformer replacePattern(Pattern pattern, ComponentBuilder componentBuilder) {
        return new ComponentTransformer(ComponentPattern.pattern(pattern), ComponentTransform.replace(componentBuilder));
    }

    @NotNull
    public static ComponentTransformer replacePattern(Pattern pattern, BuildableComponent buildableComponent) {
        return new ComponentTransformer(ComponentPattern.pattern(pattern), ComponentTransform.replace(buildableComponent));
    }

    @NotNull
    public static ComponentTransformer colorLiteral(String string, TextColor textColor) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.color(textColor));
    }

    @NotNull
    public static ComponentTransformer colorRegex(@RegExp String string, TextColor textColor) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.color(textColor));
    }

    @NotNull
    public static ComponentTransformer styleLiteral(String string, Style style) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.style(style));
    }

    @NotNull
    public static ComponentTransformer styleRegex(@RegExp String string, Style style) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.style(style));
    }

    @NotNull
    public static ComponentTransformer appendLiteral(String string, Component component) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.append(component));
    }

    @NotNull
    public static ComponentTransformer appendRegex(@RegExp String string, Component component) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.append(component));
    }

    @NotNull
    public static ComponentTransformer prependLiteral(String string, Component component) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.prepend(component));
    }

    @NotNull
    public static ComponentTransformer prependRegex(@RegExp String string, Component component) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.prepend(component));
    }

    @NotNull
    public static ComponentTransformer removeLiteral(String string) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.remove());
    }

    @NotNull
    public static ComponentTransformer removeRegex(@RegExp String string) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.remove());
    }

    @NotNull
    public static ComponentTransformer removeChildrenLiteral(String string) {
        return new ComponentTransformer(ComponentPattern.literal(string), ComponentTransform.removeChildren());
    }

    @NotNull
    public static ComponentTransformer removeChildrenRegex(@RegExp String string) {
        return new ComponentTransformer(ComponentPattern.regex(string), ComponentTransform.removeChildren());
    }

    public static ComponentTransformer of(String string, ComponentTransform componentTransform) {
        return ComponentTransformer.of(ComponentPattern.literal(string), componentTransform);
    }

    public static ComponentTransformer of(Pattern pattern, ComponentTransform componentTransform) {
        return ComponentTransformer.of(ComponentPattern.pattern(pattern), componentTransform);
    }

    public static ComponentTransformer of(ComponentPattern componentPattern, ComponentTransform componentTransform) {
        return new ComponentTransformer(componentPattern, componentTransform);
    }

    public static ComponentTransformer of(ComponentPattern.Builder builder, ComponentTransform componentTransform) {
        return new ComponentTransformer(builder.build(), componentTransform);
    }

    public static ComponentTransformer of(ComponentPattern componentPattern, ComponentTransform.Builder builder) {
        return new ComponentTransformer(componentPattern, builder.com_lunarclient_adventure_transform_ComponentTransform_build());
    }

    public static ComponentTransformer of(ComponentPattern.Builder builder, ComponentTransform.Builder builder2) {
        return new ComponentTransformer(builder.build(), builder2.com_lunarclient_adventure_transform_ComponentTransform_build());
    }

    @Generated
    public ComponentPattern getPattern() {
        return this.pattern;
    }

    @Generated
    public ComponentTransform getTransform() {
        return this.transform;
    }

    @Generated
    private ComponentTransformer(ComponentPattern componentPattern, ComponentTransform componentTransform) {
        super();
        this.pattern = componentPattern;
        this.transform = componentTransform;
    }
}

