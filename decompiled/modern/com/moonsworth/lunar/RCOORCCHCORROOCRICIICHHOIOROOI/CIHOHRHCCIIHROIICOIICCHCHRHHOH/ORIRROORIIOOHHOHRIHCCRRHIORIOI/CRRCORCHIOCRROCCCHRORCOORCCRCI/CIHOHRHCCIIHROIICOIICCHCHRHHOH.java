package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Vec3.class})
public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Mutable
   @Accessor("x")
   void bridge$setX(double var1);

   @Mutable
   @Accessor("y")
   void bridge$setY(double var1);

   @Mutable
   @Accessor("z")
   void bridge$setZ(double var1);
}
