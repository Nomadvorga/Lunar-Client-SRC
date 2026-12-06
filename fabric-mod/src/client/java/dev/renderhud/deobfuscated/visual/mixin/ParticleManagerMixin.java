package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.VisualParticles;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleManager.class)
abstract class ParticleManagerMixin {
    @Shadow private <T extends ParticleEffect> Particle createParticle(T effect, double x, double y, double z, double vx, double vy, double vz) { throw new AssertionError(); }
    @Shadow public abstract void addParticle(Particle particle);
    @Inject(method = "addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;", at = @At("HEAD"), cancellable = true)
    private void renderhud$spawn(ParticleEffect effect, double x, double y, double z, double vx, double vy, double vz, CallbackInfoReturnable<Particle> cir) {
        if (!VisualParticles.policy().enabled()) return;
        if (VisualParticles.cancelled(effect)) { cir.setReturnValue(null); return; }
        var child = VisualParticles.child(effect);
        if (child == null || !child.isActive(VisualParticles.server())) return;
        int amount = VisualParticles.amount(child);
        int created = 0;
        Particle first = null;
        for (int i = 0; i < amount; i++) {
            Particle particle = createParticle(effect,
                    i == 0 ? x : VisualParticles.offset(child, x), i == 0 ? y : VisualParticles.offset(child, y), i == 0 ? z : VisualParticles.offset(child, z),
                    i == 0 ? vx : VisualParticles.velocity(child, vx), i == 0 ? vy : VisualParticles.velocity(child, vy), i == 0 ? vz : VisualParticles.velocity(child, vz));
            if (particle != null) {
                VisualParticles.customize(particle, child); addParticle(particle);
                created++;
                if (first == null) first = particle;
            }
        }
        dev.renderhud.deobfuscated.visual.VisualEvidence.particleSpawn(child.type(), amount, created);
        cir.setReturnValue(first);
    }
    @Inject(method = "addBlockBreakParticles", at = @At("HEAD"), cancellable = true)
    private void renderhud$break(BlockPos pos, BlockState state, CallbackInfo ci) {
        if (VisualParticles.policy().hideBlockBreakParticles()) ci.cancel();
    }
    @Inject(method = "addBlockBreakingParticles", at = @At("HEAD"), cancellable = true)
    private void renderhud$breaking(BlockPos pos, Direction direction, CallbackInfo ci) {
        if (VisualParticles.policy().hideBlockBreakParticles()) ci.cancel();
    }
    @Inject(method = "addEmitter(Lnet/minecraft/entity/Entity;Lnet/minecraft/particle/ParticleEffect;)V", at = @At("HEAD"), cancellable = true)
    private void renderhud$firstPerson(Entity entity, ParticleEffect effect, CallbackInfo ci) {
        var client = MinecraftClient.getInstance();
        if (entity == client.player && client.options.getPerspective().isFirstPerson() && VisualParticles.policy().hideFirstPersonParticles()) ci.cancel();
    }
    @Inject(method = "addEmitter(Lnet/minecraft/entity/Entity;Lnet/minecraft/particle/ParticleEffect;I)V", at = @At("HEAD"), cancellable = true)
    private void renderhud$firstPersonTimed(Entity entity, ParticleEffect effect, int age, CallbackInfo ci) {
        renderhud$firstPerson(entity, effect, ci);
    }
}
