package dev.renderhud.deobfuscated.model.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingUseAccessor {
    @Accessor("activeItemStack") void model$activeItem(ItemStack stack);
    @Accessor("itemUseTimeLeft") void model$remaining(int ticks);
}
