package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.ParticleColorAccess;
import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Particle.class)
public interface ParticleColorMixin extends ParticleColorAccess {
    @Accessor("red") float renderhud$red();
    @Accessor("green") float renderhud$green();
    @Accessor("blue") float renderhud$blue();
    @Accessor("alpha") float renderhud$alpha();
    @Accessor("alpha") void renderhud$alpha(float value);
}
