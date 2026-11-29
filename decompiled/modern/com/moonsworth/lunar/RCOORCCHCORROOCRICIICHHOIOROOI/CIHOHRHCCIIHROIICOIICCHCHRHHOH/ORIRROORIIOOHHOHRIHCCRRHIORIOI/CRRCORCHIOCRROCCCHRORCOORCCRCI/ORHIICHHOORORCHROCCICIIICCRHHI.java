package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Vec2.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI {
   @Mutable
   @Accessor("x")
   void bridge$setX(float var1);

   @Mutable
   @Accessor("y")
   void bridge$setY(float var1);
}
