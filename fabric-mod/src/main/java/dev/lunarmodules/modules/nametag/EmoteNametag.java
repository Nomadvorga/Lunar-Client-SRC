package dev.lunarmodules.modules.nametag;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

/** The known name-render subpath of EmoteController.renderLegacy, after animation selection. */
public final class EmoteNametag {
    private EmoteNametag() {}
    public record HeadPosition(float x, float y, float z) {}
    public record ViewerPosition(double x, double y, double z) {}
    public record Placement(double x, double y, double z, float sourceFloat,
                            boolean sourceFlagA, boolean sourceFlagB) {}
    /**
     * Exact external C_00231 methods m_00889/m_00890, bound to the original font C_00536.
     * The compositor owns all glyph metrics, billboard passes, backgrounds and native state.
     */
    public interface NativeNameRenderer<C> {
        void multiple(List<C> components, Placement placement, Nametag.Entity player);
        void single(C component, Placement placement, Nametag.Entity player);
    }
    public static <C> boolean renderLegacy(Nametag<C> module, boolean nativeMayRenderName,
            Nametag.Entity player, boolean hideGui, Supplier<HeadPosition> animatedHead,
            ViewerPosition viewer, boolean overrideFeatureEnabled,
            Map<UUID,List<C>> overrideNames, C displayName, NativeNameRenderer<C> renderer) {
        if (!nativeMayRenderName || !Objects.requireNonNull(module).shouldRender(player, hideGui)) return false;
        // The armature head position is computed only after both source predicates pass.
        HeadPosition head = Objects.requireNonNull(animatedHead).get();
        float x = head.x - (float)viewer.x;
        float y = head.y - (float)viewer.y + 0.7f;
        float z = head.z - (float)viewer.z;
        Placement placement = new Placement(x, y, z, -0.3f, false, true);
        if (renderer == null) throw new UnsupportedOperationException(
                "EmoteController requires external C_00231.m_00889/m_00890 name renderer and original C_00536 font");
        if (overrideFeatureEnabled && overrideNames.containsKey(player.uniqueId())) {
            renderer.multiple(overrideNames.get(player.uniqueId()), placement, player);
        } else {
            renderer.single(displayName, placement, player);
        }
        return true;
    }
}
