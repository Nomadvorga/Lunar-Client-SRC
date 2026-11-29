/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.transform.renderer;

import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.transform.AddPosition;
import com.lunarclient.adventure.transform.ComponentTransform;
import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.utils.BooleanHolder;
import com.lunarclient.adventure.utils.ComponentType;
import com.lunarclient.adventure.utils.Duo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.flattener.ComponentFlattener;
import net.kyori.adventure.text.flattener.FlattenerListener;
import net.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ComponentTransformRenderer<S extends State>
extends ComponentRenderer<S> {
    @Override
    @NotNull
    default public Component render(@NotNull Component component, @NotNull S s2) {
        if (this.passedIgnoreChecks(component, s2)) {
            return this.render(component, null, s2);
        }
        return component;
    }

    @NotNull
    public Component render(@NotNull Component var1, @Nullable List<Transformation<?, ?>> var2, @NotNull S var3);

    default public boolean passedIgnoreChecks(@NotNull Component component, @NotNull S s2) {
        final Pattern pattern = ((State)s2).getPattern().getIgnorePattern();
        if (pattern != null) {
            final BooleanHolder booleanHolder = new BooleanHolder(true);
            ComponentFlattener.textOnly().flatten(component, new FlattenerListener(){

                @Override
                public void component(@NotNull String string) {
                    if (pattern.matcher(string).find()) {
                        booleanHolder.setFalse();
                    }
                }

                @Override
                public boolean shouldContinue() {
                    return booleanHolder.isTrue();
                }
            });
            return booleanHolder.isTrue();
        }
        return true;
    }

    @NotNull
    public S createState(ComponentPattern var1, ComponentTransform var2);

    default public void applyParentTransformations(List<Transformation<?, ?>> list, List<ComponentLike> list2) {
        if (!list.isEmpty()) {
            int n = list2.size() - 1;
            for (Transformation<?, ?> transformation : list) {
                block0 : switch (transformation.getTransformationAction()) {
                    case ADD: {
                        Duo duo = (Duo)transformation.getData();
                        switch ((AddPosition)((Object)duo.key())) {
                            case START: {
                                list2.add(0, (ComponentLike)duo.value());
                                ++n;
                                break block0;
                            }
                            case PREPEND: {
                                list2.add(n++, (ComponentLike)duo.value());
                                break block0;
                            }
                            case APPEND: {
                                list2.add(n + 1, (ComponentLike)duo.value());
                            }
                        }
                        break;
                    }
                    case MOVE: {
                        int n2 = (Integer)transformation.getData();
                        Collections.swap(list2, n, Math.max(0, n - n2));
                    }
                }
            }
        }
    }

    @Nullable
    default public <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> TransformationResult applyTransformations(ComponentTransform componentTransform, ComponentType<C, B> componentType, @Nullable MatchResult matchResult, Component component, ComponentBuilder componentBuilder, @Nullable List<Transformation<?, ?>> list) {
        List<Transformation<C, B>> list2 = this.getTransformations(componentTransform, componentType);
        if (list2 == null) {
            return new TransformationResult(componentBuilder, false);
        }
        boolean bl = false;
        block5: for (Transformation<C, ComponentBuilder> transformation : list2) {
            switch (transformation.getTransformationAction()) {
                case ADD: 
                case MOVE: {
                    if (list == null) continue block5;
                    list.add(transformation);
                    continue block5;
                }
                case REMOVE: {
                    return null;
                }
                case CHILDREN: {
                    if (bl) break;
                    componentBuilder.append(component.children());
                    bl = true;
                }
            }
            componentBuilder = transformation.applyTransformation(matchResult, component, componentBuilder);
        }
        return new TransformationResult(componentBuilder, bl);
    }

    @Nullable
    default public <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> List<Transformation<C, B>> getTransformations(ComponentTransform componentTransform, ComponentType<C, B> componentType) {
        List<Transformation<? extends BuildableComponent<?, ?>, ? extends ComponentBuilder<?, ?>>> list;
        List<Transformation<C, B>> list2 = componentTransform.getTransformations(componentType);
        if (componentType != ComponentType.COMPONENT && (list = componentTransform.getTransformations(ComponentType.COMPONENT)) != null) {
            list2 = list2 == null ? new ArrayList<Transformation<C, B>>() : new ArrayList<Transformation<C, B>>(list2);
            list2.addAll(list);
        }
        return list2;
    }

    @Override
    @NotNull
    default public Component render(@NotNull Component component, @NotNull Object object) {
        return this.render(component, (S)((State)object));
    }

    public static abstract class State {
        private final ComponentPattern pattern;
        private final ComponentTransform transformation;

        public abstract boolean isRunning();

        public abstract int getMatchCount();

        public abstract int getTransformCount();

        public abstract int getDepth();

        public abstract boolean isFirstMatch();

        public abstract void setRunning(boolean var1);

        public abstract void setMatchCount(int var1);

        public abstract void setTransformCount(int var1);

        public abstract void setDepth(int var1);

        public abstract void setFirstMatch(boolean var1);

        @Generated
        public ComponentPattern getPattern() {
            return this.pattern;
        }

        @Generated
        public ComponentTransform getTransformation() {
            return this.transformation;
        }

        @Generated
        public State(ComponentPattern componentPattern, ComponentTransform componentTransform) {
            super();
            this.pattern = componentPattern;
            this.transformation = componentTransform;
        }
    }

    public static class TransformationResult {
        private final ComponentBuilder<?, ?> matchComponent;
        private final boolean modifiedChildren;

        @Generated
        public ComponentBuilder<?, ?> getMatchComponent() {
            return this.matchComponent;
        }

        @Generated
        public boolean isModifiedChildren() {
            return this.modifiedChildren;
        }

        @Generated
        public TransformationResult(ComponentBuilder<?, ?> componentBuilder, boolean bl) {
            super();
            this.matchComponent = componentBuilder;
            this.modifiedChildren = bl;
        }
    }

    public static class TransformableResult {
        @NotNull
        private final Component transformedComponent;
        private final boolean skipChildrenTransformations;
        private final boolean modifiedChildren;
        private final boolean replaced;

        @NotNull
        @Generated
        public Component getTransformedComponent() {
            return this.transformedComponent;
        }

        @Generated
        public boolean isSkipChildrenTransformations() {
            return this.skipChildrenTransformations;
        }

        @Generated
        public boolean isModifiedChildren() {
            return this.modifiedChildren;
        }

        @Generated
        public boolean isReplaced() {
            return this.replaced;
        }

        @Generated
        public TransformableResult(@NotNull Component component, boolean bl, boolean bl2, boolean bl3) {
            super();
            if (component == null) {
                throw new NullPointerException("transformedComponent is marked non-null but is null");
            }
            this.transformedComponent = component;
            this.skipChildrenTransformations = bl;
            this.modifiedChildren = bl2;
            this.replaced = bl3;
        }
    }
}

