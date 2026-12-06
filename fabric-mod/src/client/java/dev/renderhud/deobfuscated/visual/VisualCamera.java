package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.fov.Fov;
import dev.lunarmodules.modules.fog.Fog;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.util.Util;
import java.util.Optional;
import java.util.OptionalInt;

public final class VisualCamera {
    private VisualCamera() {}
    public static Fov.Inputs inputs() {
        MinecraftClient client = MinecraftClient.getInstance();
        var p = client.player;
        Optional<Fov.PlayerState> player = p == null ? Optional.empty() : Optional.of(new Fov.PlayerState(
                p.getAbilities().flying, p.isSprinting(), p.getAttributeValue(EntityAttributes.MOVEMENT_SPEED),
                p.getAbilities().getWalkSpeed(), p.hasStatusEffect(StatusEffects.SLOWNESS),
                p.hasStatusEffect(StatusEffects.SPEED) ? OptionalInt.of(p.getStatusEffect(StatusEffects.SPEED).getAmplifier()) : OptionalInt.empty(),
                p.isUsingItem(), p.getActiveItem().isEmpty() ? Fov.ItemInUse.ABSENT
                    : p.getActiveItem().isOf(Items.BOW) ? Fov.ItemInUse.BOW : Fov.ItemInUse.OTHER,
                p.getItemUseTime()));
        return new Fov.Inputs(player, Optional.empty(), Util.getMeasuringTimeMs(), false, false);
    }
    public static float base(float original, float tickDelta, float previous, float current) {
        Fov.BaseFovEvent event = new Fov.BaseFovEvent(original, tickDelta, previous, current);
        VisualModules.FOV.onBaseFov(event, inputs());
        if (VisualEvidence.watches("fov")) VisualEvidence.receipt("fov", new VisualEvidence.FovDraw(original, event.fov(), event.writes()));
        return event.fov();
    }
    public static float multiplier(float original) {
        Fov.MultiplierEvent event = new Fov.MultiplierEvent(original, false);
        VisualModules.FOV.onMultiplier(event, inputs());
        return event.cancelled() ? 1f : event.multiplier();
    }
    public static net.minecraft.client.render.Fog fog(Camera camera, float viewDistance, boolean thick,
                                                     net.minecraft.client.render.Fog original) {
        Fog.Type type = switch (camera.getSubmersionType()) {
            case WATER -> Fog.Type.WATER;
            case LAVA -> Fog.Type.LAVA;
            case POWDER_SNOW -> Fog.Type.POWDER_SNOW;
            default -> Fog.Type.RENDER_DISTANCE;
        };
        if (type == Fog.Type.RENDER_DISTANCE && camera.getFocusedEntity() instanceof LivingEntity living) {
            if (living.hasStatusEffect(StatusEffects.BLINDNESS)) type = Fog.Type.BLINDNESS;
            else if (living.hasStatusEffect(StatusEffects.DARKNESS)) type = Fog.Type.DARKNESS;
        }
        if (type == Fog.Type.RENDER_DISTANCE && thick) type = Fog.Type.DIMENSION;
        Fog.DistanceEvent distances = new Fog.DistanceEvent(type, viewDistance, thick, original.start(), original.end());
        VisualModules.FOG.onDistances(distances, Optional.empty());
        // The native API has a single fog color; no separate atmospheric compositor exists at ordinal 28.
        Fog.ColorEvent color = new Fog.ColorEvent(type, 0, original.red(), original.green(), original.blue());
        VisualModules.FOG.onColor(color, new Fog.ColorContext(VisualEnvironment.width(), VisualEnvironment.height(), new Fog.ColorClock() {
            public boolean replayPlayback() { return false; }
            public long gameSystemTimeMillis() { return Util.getMeasuringTimeMs(); }
            public long monotonicNanoseconds() { return System.nanoTime(); }
        }));
        if (VisualEvidence.watches("fog")) VisualEvidence.receipt("fog", new VisualEvidence.FogDraw(type, original.end(), distances.end(), color.red(), color.green(), color.blue()));
        return new net.minecraft.client.render.Fog(distances.start(), distances.end(), original.shape(),
                color.red(), color.green(), color.blue(), original.alpha());
    }
}
