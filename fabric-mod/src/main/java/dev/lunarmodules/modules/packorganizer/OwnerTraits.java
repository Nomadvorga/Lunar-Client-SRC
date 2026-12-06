package dev.lunarmodules.modules.packorganizer;

import java.util.function.BooleanSupplier;

/** C_04625's stable zero-based allocation order, including otherwise unused ids. */
public final class OwnerTraits {
    public static final TraitMap.Registry REGISTRY=new TraitMap.Registry();
    public static final TraitMap.Key<Object> HUD=REGISTRY.register("hud_renderer");
    public static final TraitMap.Key<Object> STAFF=REGISTRY.register("staff_mod");
    public static final TraitMap.Key<Object> ICHOR_KEYS=REGISTRY.register("feature_ichor_keybind");
    public static final TraitMap.Key<AllowedState> ALLOWED=REGISTRY.register("feature_intercept");
    public static final TraitMap.Key<Object> CHILDREN=REGISTRY.register("feature_children");
    public static final TraitMap.Key<OwnerLifecycle.EnabledState> ENABLED=REGISTRY.register("feature_enabled");
    public static final TraitMap.Key<OwnerLifecycle.Stage> STAGE=REGISTRY.register("feature_load_state");
    public static final TraitMap.Key<OwnerLifecycle.SearchIndex> INDEX=REGISTRY.register("feature_index");
    public static final TraitMap.Key<PanelState> PANEL=REGISTRY.register("feature_panel");
    public static final TraitMap.Key<Object> PAGE=REGISTRY.register("feature_page");
    public static final TraitMap.Key<Object> EVENTS=REGISTRY.register("feature_events");
    public static final TraitMap.Key<OwnerLifecycle.Details> DETAILS=REGISTRY.register("feature_details");
    public static final TraitMap.Key<SettingsRegistry> OPTIONS=REGISTRY.register("feature_options");
    public static final TraitMap.Key<FeatureDisplay> DISPLAY=REGISTRY.register("feature_display");
    public static final TraitMap.Key<BooleanSupplier> PARENT=REGISTRY.register("feature_child");
    public static final TraitMap.Key<Object> LABEL=REGISTRY.register("feature_label");
    public static final TraitMap.Key<OwnerLifecycle.Support> SUPPORT=REGISTRY.register("feature_support");
    public static final TraitMap.Key<OwnerLifecycle.Dynamic> DYNAMIC=REGISTRY.register("feature_dynamic");
    static {
        REGISTRY.relation(PARENT,TraitMap.Relation.REMOVE,DISPLAY,ICHOR_KEYS);
        REGISTRY.relation(LABEL,TraitMap.Relation.REQUIRES,PARENT);
    }
    private OwnerTraits(){ }
}
