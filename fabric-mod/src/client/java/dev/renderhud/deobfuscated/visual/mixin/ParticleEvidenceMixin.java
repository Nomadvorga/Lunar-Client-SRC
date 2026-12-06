package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.VisualEvidence;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BillboardParticle.class)
abstract class ParticleEvidenceMixin {
    @Inject(method = "render", at = @At("RETURN"))
    private void renderhud$particlePaint(VertexConsumer consumer, Camera camera, float delta, CallbackInfo ci) {
        VisualEvidence.particleDraw((Particle) (Object) this);
    }
}
