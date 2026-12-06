package dev.renderhud.deobfuscated.visual.mixin;

import net.minecraft.util.shape.VoxelSet;
import net.minecraft.util.math.AxisCycleDirection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(VoxelSet.class)
public interface VoxelSetAccess {
    @Invoker("forEachEdge") void renderhud$edges(VoxelSet.PositionBiConsumer consumer, AxisCycleDirection cycle, boolean merge);
}
