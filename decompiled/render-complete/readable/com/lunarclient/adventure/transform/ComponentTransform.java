/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.transform;

import com.lunarclient.adventure.transform.AddPosition;
import com.lunarclient.adventure.transform.TransformFunctor;
import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.transform.transformation.TransformationAction;
import com.lunarclient.adventure.transform.transformation.TransformationAdd;
import com.lunarclient.adventure.transform.transformation.TransformationFunctor;
import com.lunarclient.adventure.transform.transformation.TransformationImpl;
import com.lunarclient.adventure.transform.transformation.TransformationMove;
import com.lunarclient.adventure.utils.ComponentType;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.MatchResult;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.format.MutableStyleSetter;
import net.kyori.adventure.text.format.ShadowColor;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.StyleSetter;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.util.ARGBLike;
import net.kyori.adventure.util.Buildable;
import net.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ComponentTransform
implements Buildable<ComponentTransform, Builder>,
Examinable {
    private final Map<ComponentType<?, ?>, List<Transformation<?, ?>>> transformations;

    public ComponentTransform(Map<ComponentType<?, ?>, List<Transformation<?, ?>>> map) {
        super();
        this.transformations = map;
    }

    @Nullable
    public <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> List<Transformation<C, B>> getTransformations(ComponentType<C, B> componentType) {
        return this.transformations.get(componentType);
    }

    @NotNull
    public static ComponentTransform replace(String string) {
        return ComponentTransform.builder().replaceText(string).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform replace(ComponentBuilder componentBuilder) {
        return ComponentTransform.builder().replace(componentBuilder).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform replace(BuildableComponent buildableComponent) {
        return ComponentTransform.builder().replace(buildableComponent).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform textReplace(ComponentBuilder componentBuilder) {
        return ComponentTransform.builder().textReplace(componentBuilder).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform textReplace(BuildableComponent buildableComponent) {
        return ComponentTransform.builder().textReplace(buildableComponent).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform functor(TransformFunctor transformFunctor) {
        return ComponentTransform.builder().functor(transformFunctor).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform textFunctor(TransformFunctor<TextComponent, TextComponent.Builder> transformFunctor) {
        return ComponentTransform.builder().functor(ComponentType.TEXT, transformFunctor).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform style(Style style) {
        return ComponentTransform.builder().style(style).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform color(TextColor textColor) {
        return ComponentTransform.builder().com_lunarclient_adventure_transform_ComponentTransform$Builder_color(textColor).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform decorate(TextDecoration textDecoration) {
        return ComponentTransform.builder().com_lunarclient_adventure_transform_ComponentTransform$Builder_decorate(textDecoration).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform prepend(Component component) {
        return ComponentTransform.builder().prepend(component).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform append(Component component) {
        return ComponentTransform.builder().append(component).com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform remove() {
        return ComponentTransform.builder().removeComponent().com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @NotNull
    public static ComponentTransform removeChildren() {
        return ComponentTransform.builder().removeAllChildren().com_lunarclient_adventure_transform_ComponentTransform_build();
    }

    @Override
    @NotNull
    public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_toBuilder() {
        Builder builder = new Builder();
        builder.transformations.putAll(this.transformations);
        return builder;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    @NotNull
    public Buildable.Builder net_kyori_adventure_util_Buildable$Builder_toBuilder() {
        return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_toBuilder();
    }

    public static class Builder
    implements MutableStyleSetter<Builder>,
    Buildable.Builder<ComponentTransform> {
        protected final Map<ComponentType<?, ?>, List<Transformation<?, ?>>> transformations = new HashMap();

        public Builder() {
            super();
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> Builder transformation(@NotNull ComponentType<C, B> componentType, @NotNull Transformation<C, B> transformation) {
            this.getTransformations(componentType).add(transformation);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder textTransformation(@NotNull Transformation<TextComponent, TextComponent.Builder> transformation) {
            this.getTransformations(ComponentType.TEXT).add(transformation);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder textReplace(@NotNull ComponentBuilder componentBuilder) {
            this.addModifyTransformFunctor((matchResult, componentBuilder2) -> {
                if (componentBuilder2 instanceof TextComponent.Builder) {
                    return componentBuilder;
                }
                return componentBuilder2;
            });
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder textReplace(@NotNull BuildableComponent buildableComponent) {
            this.addModifyTransformFunctor((matchResult, componentBuilder) -> {
                if (componentBuilder instanceof TextComponent.Builder) {
                    return buildableComponent.toBuilder();
                }
                return componentBuilder;
            });
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder functor(@NotNull TransformFunctor transformFunctor) {
            return this.functor(ComponentType.COMPONENT, transformFunctor);
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> Builder functor(@NotNull ComponentType<C, B> componentType, @NotNull TransformFunctor<C, B> transformFunctor) {
            return this.addModifyTransformFunctor(componentType, transformFunctor);
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> Builder replace(@NotNull ComponentType<C, B> componentType, @NotNull B b) {
            this.getTransformations(componentType).add(new TransformationFunctor(TransformationAction.MODIFY, (matchResult, componentBuilder2) -> b));
            return this;
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> Builder replace(@NotNull ComponentType<C, B> componentType, @NotNull C c) {
            this.getTransformations(componentType).add(new TransformationFunctor(TransformationAction.MODIFY, (matchResult, componentBuilder) -> c.toBuilder()));
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder replace(@NotNull ComponentBuilder componentBuilder) {
            return this.addModifyTransformFunctor((matchResult, componentBuilder2) -> componentBuilder);
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder replace(@NotNull BuildableComponent buildableComponent) {
            return this.replace((ComponentBuilder)buildableComponent.toBuilder());
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder appendChild(@NotNull ComponentLike componentLike) {
            return this.appendChild(componentLike.asComponent());
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder appendChildren(ComponentLike ... componentLikeArray) {
            return this.addChildrenTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.append(componentLikeArray));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder appendChild(@NotNull Component component) {
            return this.addChildrenTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.append(component));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder appendChildren(Component ... componentArray) {
            return this.addChildrenTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.append(componentArray));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder prependChild(@NotNull ComponentBuilder componentBuilder) {
            return this.addChildrenTransformationFunctor((matchResult, componentBuilder2) -> {
                AtomicReference atomicReference = new AtomicReference();
                Object b = componentBuilder2.mapChildren(object -> {
                    if (atomicReference.get() == null) {
                        atomicReference.set((BuildableComponent)object);
                        return componentBuilder.build();
                    }
                    BuildableComponent buildableComponent = (BuildableComponent)atomicReference.get();
                    atomicReference.set((BuildableComponent)object);
                    return buildableComponent;
                });
                BuildableComponent buildableComponent = (BuildableComponent)atomicReference.get();
                if (buildableComponent != null) {
                    b.append((Component)atomicReference.get());
                } else {
                    b.append((Component)componentBuilder.build());
                }
                return b;
            });
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder prependChildren(@NotNull List<ComponentBuilder> list) {
            return this.addChildrenTransformationFunctor((matchResult, componentBuilder) -> {
                ArrayList arrayList = new ArrayList(list);
                ArrayList arrayList2 = new ArrayList();
                Object b = componentBuilder.mapChildren(object -> {
                    if (!arrayList.isEmpty()) {
                        arrayList2.add((BuildableComponent)object);
                        return ((ComponentBuilder)arrayList.remove(0)).build();
                    }
                    BuildableComponent buildableComponent = (BuildableComponent)arrayList2.remove(0);
                    arrayList2.add((BuildableComponent)object);
                    return buildableComponent;
                });
                if (arrayList2.isEmpty()) {
                    b.append((Component)componentBuilder.build());
                } else {
                    b.append(arrayList2);
                }
                return b;
            });
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder prependChild(@NotNull BuildableComponent buildableComponent) {
            return this.prependChild((ComponentBuilder)buildableComponent.toBuilder());
        }

        @Contract(value="-> this")
        @NotNull
        public Builder removeAllChildren() {
            return this.addChildrenTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.mapChildren(object -> Component.empty()));
        }

        @Contract(value="-> this")
        @NotNull
        public Builder removeComponent() {
            this.getTransformations(ComponentType.COMPONENT).add(new TransformationImpl(TransformationAction.REMOVE));
            return this;
        }

        @Contract(value="-> this")
        @NotNull
        public Builder resetStyle() {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.resetStyle()));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder style(@NotNull Style style) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.style(style)));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder style(@NotNull Consumer<Style.Builder> consumer) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.style(consumer)));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder mergeStyle(@NotNull Component component) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.mergeStyle(component)));
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public Builder mergeStyle(@NotNull Component component, Style.Merge ... mergeArray) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.mergeStyle(component, mergeArray)));
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public Builder mergeStyle(@NotNull Component component, @NotNull Set<Style.Merge> set) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.mergeStyle(component, set)));
        }

        @Contract(value="-> this")
        @NotNull
        public Builder removeAllDecorations() {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decorations((Set)Set.of(TextDecoration.values()), false)));
        }

        @Contract(value="-> this")
        @NotNull
        public Builder enableAllDecorations() {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decorations((Set)Set.of(TextDecoration.values()), true)));
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_decorations(@NotNull Set<TextDecoration> set, boolean bl) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decorations((Set)set, bl)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_decorations(@NotNull Map<TextDecoration, TextDecoration.State> map) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decorations((Map)map)));
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_decoration(@NotNull TextDecoration textDecoration, boolean bl) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decoration(textDecoration, bl)));
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_decoration(@NotNull TextDecoration textDecoration, @NotNull TextDecoration.State state) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decoration(textDecoration, state)));
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_decorationIfAbsent(@NotNull TextDecoration textDecoration, @NotNull TextDecoration.State state) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decorationIfAbsent(textDecoration, state)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_decorate(@NotNull TextDecoration textDecoration) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decorate(textDecoration)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_decorate(TextDecoration ... textDecorationArray) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.decorate(textDecorationArray)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_font(@Nullable Key key) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.font(key)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_color(@Nullable TextColor textColor) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.color(textColor)));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder color(@Nullable Color color) {
            if (color == null) {
                return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_color((TextColor)null);
            }
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_color(TextColor.color(color.getRGB()));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_colorIfAbsent(@Nullable TextColor textColor) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.colorIfAbsent(textColor)));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder colorIfAbsent(@Nullable Color color) {
            if (color == null) {
                return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_colorIfAbsent((TextColor)null);
            }
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_colorIfAbsent(TextColor.color(color.getRGB()));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_shadowColor(@Nullable ARGBLike aRGBLike) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> (ComponentBuilder)componentBuilder.shadowColor(aRGBLike)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_shadowColorIfAbsent(@Nullable ARGBLike aRGBLike) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> (ComponentBuilder)componentBuilder.shadowColorIfAbsent(aRGBLike)));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder shadowColor(@Nullable Color color) {
            if (color == null) {
                return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_shadowColor((ARGBLike)null);
            }
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_shadowColor(ShadowColor.shadowColor(color.getRGB()));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_clickEvent(@Nullable ClickEvent clickEvent) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.clickEvent(clickEvent)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_hoverEvent(@Nullable HoverEventSource<?> hoverEventSource) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.hoverEvent((HoverEventSource)hoverEventSource)));
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public Builder com_lunarclient_adventure_transform_ComponentTransform$Builder_insertion(@Nullable String string) {
            return this.addTransformationFunctor(ComponentType.COMPONENT, this.createModifyTransformationFunctor((matchResult, componentBuilder) -> componentBuilder.insertion(string)));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder move(int n) {
            this.getTransformations(ComponentType.COMPONENT).add(new TransformationMove(n));
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder append(@NotNull Component component) {
            return this.add(AddPosition.APPEND, component);
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder prepend(@NotNull Component component) {
            return this.add(AddPosition.PREPEND, component);
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public Builder add(@NotNull AddPosition addPosition, @NotNull Component component) {
            this.getTransformations(ComponentType.COMPONENT).add(new TransformationAdd(addPosition, component));
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder append(@NotNull ComponentLike componentLike) {
            return this.append(componentLike.asComponent());
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder prepend(@NotNull ComponentLike componentLike) {
            return this.prepend(componentLike.asComponent());
        }

        @Contract(value="_,_ -> this")
        @NotNull
        public Builder add(@NotNull AddPosition addPosition, @NotNull ComponentLike componentLike) {
            return this.add(addPosition, componentLike.asComponent());
        }

        @Contract(value="-> this")
        @NotNull
        public Builder removeText() {
            return this.addTextTransformationFunctor((matchResult, builder) -> builder.content(""));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder replaceText(@NotNull String string) {
            return this.addTextTransformationFunctor((matchResult, builder) -> builder.content(string));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder appendText(@NotNull String string) {
            return this.addTextTransformationFunctor((matchResult, builder) -> builder.content(builder.content() + string));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder prependText(@NotNull String string) {
            return this.addTextTransformationFunctor((matchResult, builder) -> builder.content(string + builder.content()));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder textFunctor(@NotNull Function<String, String> function) {
            return this.addTextTransformationFunctor((matchResult, builder) -> matchResult == null ? builder : builder.content((String)function.apply(matchResult.group())));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder textMatchFunctor(@NotNull Function<@Nullable MatchResult, String> function) {
            return this.addTextTransformationFunctor((matchResult, builder) -> builder.content((String)function.apply(matchResult)));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder replaceTranslatableKey(@NotNull String string) {
            return this.addTranslatableTransformationFunctor((matchResult, builder) -> builder.key(string));
        }

        @Contract(value="_ -> this")
        @NotNull
        public Builder translatableFunctor(@NotNull TransformFunctor<TranslatableComponent, TranslatableComponent.Builder> transformFunctor) {
            return this.addTranslatableTransformationFunctor(transformFunctor);
        }

        @Contract(value="_ -> new")
        @NotNull
        private <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> TransformationFunctor<C, B> createModifyTransformationFunctor(@NotNull TransformFunctor<C, B> transformFunctor) {
            return new TransformationFunctor<C, B>(TransformationAction.MODIFY, transformFunctor);
        }

        @Contract(value="_ -> new")
        @NotNull
        private <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> TransformationFunctor<C, B> createChildrenTransformationFunctor(@NotNull TransformFunctor<C, B> transformFunctor) {
            return new TransformationFunctor<C, B>(TransformationAction.CHILDREN, transformFunctor);
        }

        @Contract(value="_ -> this")
        @NotNull
        private Builder addModifyTransformFunctor(@NotNull TransformFunctor transformFunctor) {
            this.getTransformations(ComponentType.COMPONENT).add(this.createModifyTransformationFunctor(transformFunctor));
            return this;
        }

        @Contract(value="_,_ -> this")
        @NotNull
        private <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> Builder addModifyTransformFunctor(@NotNull ComponentType<C, B> componentType, @NotNull TransformFunctor<C, B> transformFunctor) {
            this.getTransformations(componentType).add(this.createModifyTransformationFunctor(transformFunctor));
            return this;
        }

        @Contract(value="_,_,_ -> this")
        @NotNull
        private <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> Builder addTransformFunctor(@NotNull ComponentType<C, B> componentType, @NotNull TransformationAction transformationAction, @NotNull TransformFunctor<C, B> transformFunctor) {
            this.getTransformations(componentType).add(new TransformationFunctor<C, B>(transformationAction, transformFunctor));
            return this;
        }

        @Contract(value="_,_ -> this")
        @NotNull
        private <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> Builder addTransformationFunctor(@NotNull ComponentType<C, B> componentType, @NotNull TransformationFunctor<C, B> transformationFunctor) {
            this.getTransformations(componentType).add(transformationFunctor);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        private Builder addTextTransformationFunctor(@NotNull TransformFunctor<TextComponent, TextComponent.Builder> transformFunctor) {
            TransformationFunctor<TextComponent, TextComponent.Builder> transformationFunctor = new TransformationFunctor<TextComponent, TextComponent.Builder>(TransformationAction.MODIFY, transformFunctor);
            this.getTransformations(ComponentType.TEXT).add(transformationFunctor);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        private Builder addTranslatableTransformationFunctor(@NotNull TransformFunctor<TranslatableComponent, TranslatableComponent.Builder> transformFunctor) {
            TransformationFunctor<TranslatableComponent, TranslatableComponent.Builder> transformationFunctor = new TransformationFunctor<TranslatableComponent, TranslatableComponent.Builder>(TransformationAction.MODIFY, transformFunctor);
            this.getTransformations(ComponentType.TRANSLATABLE).add(transformationFunctor);
            return this;
        }

        @Contract(value="_ -> this")
        @NotNull
        private Builder addChildrenTransformationFunctor(@NotNull TransformFunctor transformFunctor) {
            TransformationFunctor transformationFunctor = new TransformationFunctor(TransformationAction.CHILDREN, transformFunctor);
            this.getTransformations(ComponentType.COMPONENT).add(transformationFunctor);
            return this;
        }

        @NotNull
        private <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> List<Transformation<C, B>> getTransformations(ComponentType<C, B> componentType2) {
            return this.transformations.computeIfAbsent(componentType2, componentType -> new ArrayList());
        }

        @Override
        @NotNull
        public ComponentTransform com_lunarclient_adventure_transform_ComponentTransform_build() {
            return new ComponentTransform(Map.copyOf(this.transformations));
        }

        @Override
        @NotNull
        public Object java_lang_Object_build() {
            return this.com_lunarclient_adventure_transform_ComponentTransform_build();
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public MutableStyleSetter net_kyori_adventure_text_format_MutableStyleSetter_decorations(@NotNull Set set, boolean bl) {
            return this.net_kyori_adventure_text_format_MutableStyleSetter_decorations(set, bl);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public MutableStyleSetter net_kyori_adventure_text_format_MutableStyleSetter_decorations(@NotNull Map map) {
            return this.net_kyori_adventure_text_format_MutableStyleSetter_decorations(map);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public MutableStyleSetter net_kyori_adventure_text_format_MutableStyleSetter_decorate(@NotNull @NotNull TextDecoration @NotNull [] textDecorationArray) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_decorate(textDecorationArray);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_insertion(@Nullable String string) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_insertion(string);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_hoverEvent(@Nullable HoverEventSource hoverEventSource) {
            return this.net_kyori_adventure_text_format_StyleSetter_hoverEvent(hoverEventSource);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_clickEvent(@Nullable ClickEvent clickEvent) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_clickEvent(clickEvent);
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorations(@NotNull Set set, boolean bl) {
            return this.net_kyori_adventure_text_format_MutableStyleSetter_decorations(set, bl);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorations(@NotNull Map map) {
            return this.net_kyori_adventure_text_format_MutableStyleSetter_decorations(map);
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorationIfAbsent(@NotNull TextDecoration textDecoration, @NotNull TextDecoration.State state) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_decorationIfAbsent(textDecoration, state);
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_decoration(@NotNull TextDecoration textDecoration, @NotNull TextDecoration.State state) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_decoration(textDecoration, state);
        }

        @Override
        @Contract(value="_,_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_decoration(@NotNull TextDecoration textDecoration, boolean bl) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_decoration(textDecoration, bl);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorate(@NotNull @NotNull TextDecoration @NotNull [] textDecorationArray) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_decorate(textDecorationArray);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_decorate(@NotNull TextDecoration textDecoration) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_decorate(textDecoration);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_shadowColorIfAbsent(@Nullable ARGBLike aRGBLike) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_shadowColorIfAbsent(aRGBLike);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_shadowColor(@Nullable ARGBLike aRGBLike) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_shadowColor(aRGBLike);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_colorIfAbsent(@Nullable TextColor textColor) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_colorIfAbsent(textColor);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_color(@Nullable TextColor textColor) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_color(textColor);
        }

        @Override
        @Contract(value="_ -> this")
        @NotNull
        public StyleSetter net_kyori_adventure_text_format_StyleSetter_font(@Nullable Key key) {
            return this.com_lunarclient_adventure_transform_ComponentTransform$Builder_font(key);
        }
    }
}

