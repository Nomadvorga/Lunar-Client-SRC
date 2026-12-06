package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.block.entity.BedBlockEntity;
import net.minecraft.client.render.block.entity.BedBlockEntityRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.DyeColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(BedBlockEntityRenderer.class)
abstract class BedTextureMixin {
    @Redirect(method = "render(Lnet/minecraft/block/entity/BedBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/TexturedRenderLayers;getBedTextureId(Lnet/minecraft/util/DyeColor;)Lnet/minecraft/client/util/SpriteIdentifier;"))
    private SpriteIdentifier renderhud$bedColor(DyeColor original, BedBlockEntity bed, float delta, MatrixStack poses, VertexConsumerProvider consumers, int light, int overlay) {
        return TexturedRenderLayers.getBedTextureId(ServerFeatureModules.bedColor(bed, original));
    }
}
