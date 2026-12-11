package dev.renderhud.cosmetics.render.mixin;

import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.equipment.EquipmentModelLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Reads the same resource-pack equipment layers used by vanilla cape visibility and armor offset. */
@Mixin(EntityRenderDispatcher.class)
public interface CosmeticEquipmentAccessor {
    @Accessor("equipmentModelLoader")
    EquipmentModelLoader renderhud$equipmentModels();
}
