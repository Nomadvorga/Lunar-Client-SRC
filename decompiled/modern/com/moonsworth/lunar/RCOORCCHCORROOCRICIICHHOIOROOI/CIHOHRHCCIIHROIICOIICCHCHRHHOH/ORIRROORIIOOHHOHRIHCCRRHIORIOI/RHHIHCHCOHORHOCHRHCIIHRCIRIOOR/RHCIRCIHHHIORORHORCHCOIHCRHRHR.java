package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ChunkPos.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Mutable
   @Accessor("x")
   void bridge$setX(int var1);

   @Mutable
   @Accessor("z")
   void bridge$setZ(int var1);
}
