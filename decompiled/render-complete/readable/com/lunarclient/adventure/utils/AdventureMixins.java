/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.utils;

import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.pattern.ComponentPatternResult;
import com.lunarclient.adventure.transform.renderer.ComponentTransformRenderer;
import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.utils.ComponentType;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.TranslationArgument;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.format.StyleSetter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AdventureMixins {
    public AdventureMixins() {
        super();
    }

    @Nullable
    public static <S extends ComponentTransformRenderer.State> ComponentTransformRenderer.TransformableResult renderSelfText(@NotNull TextComponent textComponent, @NotNull ComponentTransformRenderer<S> componentTransformRenderer, @NotNull Component component, @Nullable List<Transformation<?, ?>> list, @NotNull S s2) {
        ComponentPattern componentPattern = s2.getPattern();
        String string = textComponent.content();
        StyleSetter<Component> styleSetter = component;
        ArrayList<TextComponent> arrayList = null;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        Pattern pattern = componentPattern.getPattern();
        if (pattern != null) {
            Matcher matcher = pattern.matcher(string);
            int n = 0;
            block12: while (matcher.find()) {
                s2.setMatchCount(s2.getMatchCount() + 1);
                ComponentPatternResult componentPatternResult = componentPattern.shouldMatch(matcher, s2.getMatchCount(), s2.getTransformCount(), s2.getDepth());
                switch (componentPatternResult) {
                    case CONTINUE: {
                        continue block12;
                    }
                    case BREAK: {
                        break block12;
                    }
                    case BREAK_NO_CHILDREN: {
                        bl2 = true;
                        break block12;
                    }
                    case SOFT_STOP: 
                    case STOP: {
                        s2.setRunning(false);
                        break block12;
                    }
                    default: {
                        if (matcher.start() == 0) {
                            if (matcher.end() == string.length()) {
                                var17_20 = componentTransformRenderer.applyTransformations(s2.getTransformation(), ComponentType.TEXT, matcher, component, (ComponentBuilder)Component.text().content(matcher.group()).style(component.style()), list);
                                if (var17_20 == null) {
                                    return null;
                                }
                                styleSetter = var17_20.getMatchComponent().asComponent();
                                bl4 = true;
                                bl3 |= styleSetter.style().hoverEvent() != null;
                                bl |= var17_20.isModifiedChildren();
                                if (arrayList == null) {
                                    arrayList = new ArrayList(styleSetter.children().size());
                                    arrayList.addAll(styleSetter.children());
                                }
                            } else {
                                styleSetter = Component.text("", component.style());
                                bl4 = true;
                                var17_20 = componentTransformRenderer.applyTransformations(s2.getTransformation(), ComponentType.TEXT, matcher, (Component)styleSetter, Component.text().content(matcher.group()), list);
                                if (var17_20 == null) {
                                    return null;
                                }
                                var18_21 = var17_20.getMatchComponent();
                                if (var18_21 != null) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList(1);
                                    }
                                    arrayList.add((TextComponent)var18_21.asComponent());
                                }
                            }
                        } else {
                            if (arrayList == null) {
                                arrayList = new ArrayList(s2.isFirstMatch() ? 1 : 2);
                            }
                            if (s2.isFirstMatch()) {
                                styleSetter = textComponent.content(string.substring(0, matcher.start()));
                                bl4 = true;
                            } else if (n < matcher.start()) {
                                arrayList.add(Component.text(string.substring(n, matcher.start())));
                            }
                            var17_20 = componentTransformRenderer.applyTransformations(s2.getTransformation(), ComponentType.TEXT, matcher, (Component)styleSetter, Component.text().content(matcher.group()), list);
                            if (var17_20 == null) {
                                return null;
                            }
                            var18_21 = var17_20.getMatchComponent();
                            if (var18_21 != null) {
                                arrayList.add((TextComponent)var18_21.asComponent());
                            }
                        }
                        s2.setTransformCount(s2.getTransformCount() + 1);
                        s2.setFirstMatch(false);
                        n = matcher.end();
                        continue block12;
                    }
                }
            }
            if (n < string.length() && n > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList<TextComponent>();
                }
                arrayList.add(Component.text(string.substring(n)));
            }
        } else {
            s2.setMatchCount(s2.getMatchCount() + 1);
            ComponentPatternResult componentPatternResult = componentPattern.shouldMatch(null, s2.getMatchCount(), s2.getTransformCount(), s2.getDepth());
            boolean bl5 = false;
            switch (componentPatternResult) {
                case CONTINUE: {
                    bl5 = true;
                    break;
                }
                case BREAK: {
                    bl5 = true;
                    break;
                }
                case BREAK_NO_CHILDREN: {
                    bl2 = true;
                    bl5 = true;
                    break;
                }
                case SOFT_STOP: 
                case STOP: {
                    s2.setRunning(false);
                    bl5 = true;
                }
            }
            if (!bl5) {
                ComponentTransformRenderer.TransformationResult transformationResult = componentTransformRenderer.applyTransformations(s2.getTransformation(), ComponentType.TEXT, null, (Component)styleSetter, (ComponentBuilder)Component.text().content(string).style(component.style()), list);
                if (transformationResult == null) {
                    return null;
                }
                styleSetter = transformationResult.getMatchComponent().asComponent();
                bl4 = true;
                bl3 |= styleSetter.style().hoverEvent() != null;
                bl = transformationResult.isModifiedChildren();
                s2.setTransformCount(s2.getTransformCount() + 1);
                s2.setFirstMatch(false);
            }
        }
        if (bl4 && !bl3) {
            styleSetter = styleSetter.hoverEvent((HoverEventSource)null);
        }
        styleSetter = styleSetter.children(arrayList == null ? List.of() : arrayList);
        return new ComponentTransformRenderer.TransformableResult((Component)styleSetter, bl2, bl, bl4);
    }

    @Nullable
    public static <S extends ComponentTransformRenderer.State> ComponentTransformRenderer.TransformableResult renderSelfTranslatable(@NotNull TranslatableComponent translatableComponent, @NotNull ComponentTransformRenderer<S> componentTransformRenderer, @NotNull Component component, @Nullable List<Transformation<?, ?>> list, @NotNull S s2) {
        TranslatableComponent translatableComponent2;
        Object object;
        Object object2;
        Pattern pattern = s2.getPattern().getPattern();
        if (pattern == null) {
            object2 = componentTransformRenderer.applyTransformations(s2.getTransformation(), ComponentType.TRANSLATABLE, null, translatableComponent, Component.translatable().key(translatableComponent.key()).arguments(translatableComponent.arguments()), list);
            if (object2 == null) {
                return null;
            }
            component = ((ComponentTransformRenderer.TransformationResult)object2).getMatchComponent().asComponent();
            if (component instanceof TranslatableComponent) {
                object = (TranslatableComponent)component;
                translatableComponent2 = object;
            } else {
                translatableComponent2 = null;
            }
        } else {
            translatableComponent2 = translatableComponent;
        }
        if (translatableComponent2 != null) {
            object2 = translatableComponent2.arguments();
            object = null;
            ArrayList arrayList = new ArrayList();
            int n = object2.size();
            for (int i = 0; i < n; ++i) {
                TranslationArgument translationArgument = (TranslationArgument)object2.get(i);
                Object object3 = translationArgument.value();
                if (!(object3 instanceof Component)) continue;
                Component component2 = (Component)object3;
                if ((object3 = TranslationArgument.component(componentTransformRenderer.render(component2, arrayList, s2))) != translationArgument && object == null) {
                    object = new ArrayList(n);
                    if (i > 0) {
                        object.addAll(object2.subList(0, i));
                    }
                }
                if (object == null) continue;
                object.add(object3);
                componentTransformRenderer.applyParentTransformations(arrayList, (List)object);
            }
            if (object != null) {
                component = translatableComponent2.arguments((List<? extends ComponentLike>)object);
            }
        }
        return new ComponentTransformRenderer.TransformableResult(component.children(List.of()), false, false, true);
    }
}

