package dev.renderhud.deobfuscated.navigation.mixin;

import dev.renderhud.deobfuscated.navigation.NavigationModules;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** World receives both the predicted client path and handleBlockUpdate's super call. */
@Mixin(World.class)
abstract class NavigationWorldMixin {
    @Inject(method = "setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;II)Z", at = @At("RETURN"), require = 1)
    private void renderhud$navigationBlockChanged(BlockPos pos, BlockState state, int flags, int maxDepth, CallbackInfoReturnable<Boolean> callback) {
        if (callback.getReturnValueZ() && (Object) this instanceof ClientWorld world) NavigationModules.blockChanged(world, pos);
    }
}
