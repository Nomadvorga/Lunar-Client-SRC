package dev.renderhud.deobfuscated.visual.mixin;

import dev.lunarmodules.modules.mobsize.MobSizeModule;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin implements MobSizeModule.LivingEntity {
    @Unique private float renderhud$lunarScale = 1f;
    public float lunarScale() { return renderhud$lunarScale; }
    public void lunarScale(float value) { renderhud$lunarScale = value; }
    public MobSizeModule.SectionPosition renderSectionPosition() { return null; }
}
