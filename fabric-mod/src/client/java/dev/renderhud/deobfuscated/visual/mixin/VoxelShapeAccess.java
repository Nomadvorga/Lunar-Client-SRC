package dev.renderhud.deobfuscated.visual.mixin;

import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(VoxelShape.class)
public interface VoxelShapeAccess {
    @Accessor("voxels") VoxelSet renderhud$voxels();
}
