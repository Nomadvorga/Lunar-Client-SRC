package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.mobsize.MobSizeModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.Registries;
import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.Map;

public final class VisualMobs {
    private static MobSizeModule policy;
    private VisualMobs() {}
    public static MobSizeModule policy() {
        if (policy == null) {
            Map<String, Class<? extends MobSizeModule.Entity>> classes = new HashMap<>();
            // The actual vanilla classes implement the portable interface through LivingEntityMixin.
            // Generic EntityType declarations supply exact runtime classes without spawning world entities.
            for (var field : EntityType.class.getFields()) {
                if (field.getType() != EntityType.class || !(field.getGenericType() instanceof ParameterizedType generic)) continue;
                if (!(generic.getActualTypeArguments()[0] instanceof Class<?> type) || !LivingEntity.class.isAssignableFrom(type)) continue;
                try {
                    EntityType<?> entityType = (EntityType<?>) field.get(null);
                    @SuppressWarnings("unchecked")
                    Class<? extends MobSizeModule.Entity> portable = (Class<? extends MobSizeModule.Entity>) (Class<?>) type;
                    classes.put(Registries.ENTITY_TYPE.getId(entityType).getPath(), portable);
                } catch (IllegalAccessException failure) { throw new IllegalStateException("Native entity class registry", failure); }
            }
            policy = new MobSizeModule(classes, new MobSizeModule.NativeContext() {
                public int version() { return VisualModules.VERSION; }
                public boolean skyblockPredicate_C_04237_m_23931() { return VisualEnvironment.skyblock(); }
                public boolean onHypixel() {
                    var server = MinecraftClient.getInstance().getCurrentServerEntry();
                    if (server == null) return false;
                    String address = server.address.toLowerCase(java.util.Locale.ROOT).split(":")[0];
                    return address.equals("hypixel.net") || address.endsWith(".hypixel.net");
                }
                public MobSizeModule.World world() { return null; }
                public MobSizeModule.TurboEntities turboEntities() { return null; }
            });
            policy.initializeMobOptions();
        }
        return policy;
    }
    public static void update(LivingEntity entity, LivingEntityRenderState state) {
        var portable = (MobSizeModule.LivingEntity) entity;
        var event = new MobSizeModule.ScaleEvent(portable, 1f);
        policy().onScale(event);
        state.baseScale *= event.scale();
        if (state.nameLabelPos != null) {
            MobSizeModule.LabelEvent label = new MobSizeModule.LabelEvent(new MobSizeModule.LabelEntity() {
                public double height() { return entity.getHeight(); }
                public float lunarScale() { return portable.lunarScale(); }
            }, state.nameLabelPos.y);
            policy().onLabel(label);
            state.nameLabelPos = new net.minecraft.util.math.Vec3d(state.nameLabelPos.x, label.y(), state.nameLabelPos.z);
        }
        VisualEvidence.livingUpdated(entity, state, event.scale());
    }
}
