package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.particlechanger.ParticleChanger;
import dev.lunarmodules.modules.particlechanger.ParticleType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import java.util.EnumMap;
import java.util.Random;

public final class VisualParticles {
    private static ParticleChanger policy;
    private static final Random RANDOM = new Random();
    private VisualParticles() {}
    public static ParticleChanger policy() {
        if (policy == null) {
            var registry = new EnumMap<ParticleType, ParticleChanger.NativeParticle>(ParticleType.class);
            for (var nativeType : Registries.PARTICLE_TYPE) {
                String name = Registries.PARTICLE_TYPE.getId(nativeType).getPath();
                for (ParticleType type : ParticleType.values()) if (java.util.Arrays.asList(type.resourceLocations()).contains(name))
                    registry.put(type, new ParticleChanger.NativeParticle(Registries.PARTICLE_TYPE.getRawId(nativeType), name));
            }
            policy = new ParticleChanger(registry, false);
        }
        return policy;
    }
    public static ParticleChanger.Child child(ParticleEffect effect) {
        return policy().child(policy().fromNativeId(Registries.PARTICLE_TYPE.getRawId(effect.getType())));
    }
    public static boolean cancelled(ParticleEffect effect) {
        var event = new ParticleChanger.SpawnEvent(policy().fromNativeId(Registries.PARTICLE_TYPE.getRawId(effect.getType())), false);
        policy().onSpawn(event); return event.cancelled;
    }
    public static boolean server() { return MinecraftClient.getInstance().getCurrentServerEntry() != null; }
    public static int amount(ParticleChanger.Child child) { return child == null ? 1 : child.amount(RANDOM, server()); }
    public static double offset(ParticleChanger.Child child, double original) { return child.offset(RANDOM, original); }
    public static double velocity(ParticleChanger.Child child, double original) { return child.velocity(RANDOM, original); }
    public static void customize(Particle particle, ParticleChanger.Child child) {
        if (particle == null || child == null || !child.isActive(server())) return;
        var access = (ParticleColorAccess) particle;
        float w = VisualEnvironment.width(), h = VisualEnvironment.height();
        particle.setColor(child.red(access.renderhud$red(), w, h, System::nanoTime),
                child.green(access.renderhud$green(), w, h, System::nanoTime),
                child.blue(access.renderhud$blue(), w, h, System::nanoTime));
        access.renderhud$alpha(child.alpha(access.renderhud$alpha(), w, h, System::nanoTime));
        boolean evidence = VisualEvidence.watches("particle-changer");
        float before = evidence && particle instanceof net.minecraft.client.particle.BillboardParticle billboard ? billboard.getSize(0) : 0;
        particle.scale(child.scale(1f));
        if (evidence) {
            float after = particle instanceof net.minecraft.client.particle.BillboardParticle billboard ? billboard.getSize(0) : 0;
            VisualEvidence.particleCustomized(particle, child.type(), before, after);
        }
    }
    public static void attack(Entity target) {
        MinecraftClient client = MinecraftClient.getInstance();
        var observed = new ParticleChanger.Entity() {
            public ParticleChanger.World world() { return null; }
            public boolean living() { return target instanceof LivingEntity; }
            public boolean player() { return target instanceof net.minecraft.entity.player.PlayerEntity; }
            public boolean invisible() { return target.isInvisible(); }
            public boolean alive() { return target.isAlive(); }
            public boolean wasJustHurt() { return target instanceof LivingEntity e && e.hurtTime == 10; }
            public double x() { return target.getX(); }
            public double y() { return target.getY(); }
            public double z() { return target.getZ(); }
            public float height() { return target.getHeight(); }
        };
        // This host attack is not the source's C_00767 subtype. Blood has no supplied version renderer.
        policy().onEnchantPreAttack(new ParticleChanger.PreAttack(observed,
                new ParticleChanger.Vec3(target.getX(), target.getY() + target.getHeight() / 2, target.getZ()), false),
                RANDOM, server(), new ParticleChanger.Effects() {
                    public void emitParticleAtEntity(ParticleChanger.Entity entity, ParticleType type) {
                        client.particleManager.addEmitter(target, ParticleTypes.ENCHANTED_HIT);
                    }
                    public void spawnBloodParticles(ParticleChanger.World world, double x, double y, double z) {
                        throw new UnsupportedOperationException("Original blood particle version renderer is absent");
                    }
                });
    }
}
