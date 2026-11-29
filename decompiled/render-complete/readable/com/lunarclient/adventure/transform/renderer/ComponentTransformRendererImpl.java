/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.transform.renderer;

import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.transform.ComponentTransform;
import com.lunarclient.adventure.transform.renderer.ComponentTransformRenderer;
import com.lunarclient.adventure.transform.transformable.ComponentTransformable;
import com.lunarclient.adventure.transform.transformable.WrappedTransformable;
import com.lunarclient.adventure.transform.transformation.Transformation;
import com.lunarclient.adventure.utils.AdventureUtils;
import com.lunarclient.adventure.utils.ComponentType;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.StyleSetter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ComponentTransformRendererImpl
implements ComponentTransformRenderer<StateImpl> {
    static public final ComponentTransformRendererImpl INSTANCE = new ComponentTransformRendererImpl();

    public ComponentTransformRendererImpl() {
        super();
    }

    @Override
    @NotNull
    public Component render(@NotNull Component component, @Nullable List<Transformation<?, ?>> list, @NotNull StateImpl stateImpl) {
        Component component2;
        List<Component> list2;
        Object object;
        Object object2;
        if (!stateImpl.running) {
            return component;
        }
        boolean bl = stateImpl.firstMatch;
        stateImpl.firstMatch = true;
        ++stateImpl.depth;
        List<Component> list3 = component.children();
        int n = list3.size();
        StyleSetter<Style> styleSetter = component.style();
        ArrayList<Component> arrayList = null;
        boolean bl2 = false;
        ComponentPattern componentPattern = stateImpl.getPattern();
        if (componentPattern.matches(component)) {
            boolean bl3 = false;
            object2 = componentPattern.shouldTraverse(++stateImpl.matchCount, stateImpl.transformCount, stateImpl.depth);
            switch (_1.$SwitchMap$com$lunarclient$adventure$pattern$ComponentPatternResult[((Enum)object2).ordinal()]) {
                case 1: {
                    bl3 = true;
                    break;
                }
                case 2: {
                    bl2 = true;
                    bl3 = true;
                    break;
                }
                case 3: 
                case 4: {
                    stateImpl.running = false;
                    bl3 = true;
                }
            }
            if (!bl3) {
                if (AdventureUtils.IS_RUNNING_TEST) {
                    component = WrappedTransformable.attemptWrap(component);
                }
                if (component instanceof ComponentTransformable) {
                    ComponentTransformable componentTransformable = (ComponentTransformable)((Object)component);
                    object = componentTransformable.renderSelf(this, component, list, stateImpl);
                    if (object == null) {
                        this.beforeReturn(stateImpl, bl);
                        return Component.empty();
                    }
                    component = ((ComponentTransformRenderer.TransformableResult)object).getTransformedComponent();
                    if (((ComponentTransformRenderer.TransformableResult)object).isReplaced() && component.style().hoverEvent() != null) {
                        styleSetter = styleSetter.hoverEvent((HoverEventSource)null);
                    }
                    if (!(list2 = component.children()).isEmpty()) {
                        arrayList = new ArrayList(n + list2.size());
                        arrayList.addAll(list2);
                    }
                    if (((ComponentTransformRenderer.TransformableResult)object).isModifiedChildren()) {
                        list3 = List.of();
                        n = 0;
                    }
                    bl2 = ((ComponentTransformRenderer.TransformableResult)object).isSkipChildrenTransformations();
                } else {
                    object = null;
                    if (component instanceof ComponentBuilder) {
                        list2 = (ComponentBuilder)((Object)component);
                        object = list2;
                    } else if (component instanceof BuildableComponent) {
                        component2 = (BuildableComponent)component;
                        object = component2.toBuilder();
                    }
                    if (object != null) {
                        list2 = componentPattern.shouldMatch(null, stateImpl.getMatchCount(), stateImpl.getTransformCount(), stateImpl.getDepth());
                        boolean bl4 = false;
                        switch (_1.$SwitchMap$com$lunarclient$adventure$pattern$ComponentPatternResult[((Enum)((Object)list2)).ordinal()]) {
                            case 5: {
                                bl4 = true;
                                break;
                            }
                            case 1: {
                                bl4 = true;
                                break;
                            }
                            case 2: {
                                bl2 = true;
                                bl4 = true;
                                break;
                            }
                            case 3: 
                            case 4: {
                                stateImpl.setRunning(false);
                                bl4 = true;
                            }
                        }
                        if (!bl4) {
                            ComponentTransformRenderer.TransformationResult transformationResult = this.applyTransformations(stateImpl.getTransformation(), ComponentType.COMPONENT, null, component, (ComponentBuilder)object, list);
                            if (transformationResult == null) {
                                this.beforeReturn(stateImpl, bl);
                                return Component.empty();
                            }
                            component = transformationResult.getMatchComponent().asComponent();
                            if (component.style().hoverEvent() != null) {
                                styleSetter = styleSetter.hoverEvent((HoverEventSource)null);
                            }
                        }
                    }
                }
            }
        }
        if (stateImpl.running) {
            HoverEvent<?> hoverEvent = styleSetter.hoverEvent();
            if (hoverEvent != null && hoverEvent != (object2 = hoverEvent.withRenderedValue(this, stateImpl))) {
                component = component.style(arg_0 -> ComponentTransformRendererImpl.lambda$render$0((HoverEvent)object2, arg_0));
            }
            boolean bl5 = true;
            for (int i = 0; i < n; ++i) {
                object = list3.get(i);
                if (bl2) continue;
                list2 = new ArrayList();
                component2 = this.render((Component)object, list2, stateImpl);
                if (component2 != object) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(n);
                    }
                    if (bl5) {
                        arrayList.addAll(list3.subList(0, i));
                    }
                    bl5 = false;
                }
                if (arrayList == null || component2.equals(Component.empty())) continue;
                arrayList.add(component2);
                this.applyParentTransformations(list2, (List<ComponentLike>)arrayList);
                bl5 = false;
            }
            if (bl5) {
                if (arrayList == null) {
                    arrayList = new ArrayList<Component>(n);
                }
                arrayList.addAll(list3);
            }
        } else if (arrayList != null) {
            arrayList.addAll(list3);
        }
        this.beforeReturn(stateImpl, bl);
        return arrayList != null ? component.children((List<? extends ComponentLike>)arrayList) : component;
    }

    @Override
    @NotNull
    public StateImpl com_lunarclient_adventure_transform_renderer_ComponentTransformRendererImpl$StateImpl_createState(ComponentPattern componentPattern, ComponentTransform componentTransform) {
        return new StateImpl(componentPattern, componentTransform);
    }

    private void beforeReturn(StateImpl stateImpl, boolean bl) {
        stateImpl.firstMatch = bl;
        --stateImpl.depth;
    }

    @Override
    @NotNull
    public ComponentTransformRenderer.State com_lunarclient_adventure_transform_renderer_ComponentTransformRenderer$State_createState(ComponentPattern componentPattern, ComponentTransform componentTransform) {
        return this.com_lunarclient_adventure_transform_renderer_ComponentTransformRendererImpl$StateImpl_createState(componentPattern, componentTransform);
    }

    @Override
    @NotNull
    public Component render(@NotNull Component component, @Nullable List list, @NotNull ComponentTransformRenderer.State state) {
        return this.render(component, list, (StateImpl)state);
    }

    private static void lambda$render$0(HoverEvent hoverEvent, Style.Builder builder) {
        builder.hoverEvent((HoverEventSource)hoverEvent);
    }

    static {
    }

    public static final class StateImpl
    extends ComponentTransformRenderer.State {
        boolean running = true;
        int matchCount = 0;
        int transformCount = 0;
        int depth = 0;
        boolean firstMatch = true;

        public StateImpl(ComponentPattern componentPattern, ComponentTransform componentTransform) {
            super(componentPattern, componentTransform);
        }

        @Override
        @Generated
        public void setRunning(boolean bl) {
            this.running = bl;
        }

        @Override
        @Generated
        public void setMatchCount(int n) {
            this.matchCount = n;
        }

        @Override
        @Generated
        public void setTransformCount(int n) {
            this.transformCount = n;
        }

        @Override
        @Generated
        public void setDepth(int n) {
            this.depth = n;
        }

        @Override
        @Generated
        public void setFirstMatch(boolean bl) {
            this.firstMatch = bl;
        }

        @Override
        @Generated
        public boolean isRunning() {
            return this.running;
        }

        @Override
        @Generated
        public int getMatchCount() {
            return this.matchCount;
        }

        @Override
        @Generated
        public int getTransformCount() {
            return this.transformCount;
        }

        @Override
        @Generated
        public int getDepth() {
            return this.depth;
        }

        @Override
        @Generated
        public boolean isFirstMatch() {
            return this.firstMatch;
        }
    }
}

