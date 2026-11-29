package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.IHCOHCICCORIIRCIRIORIICICHOIRC;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Direction.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements IHCOHCICCORIIRCIRIORIICICHOIRC {
   @Final
   @Shadow
   public int data2d;
   @Final
   @Shadow
   public int data3d;

   public int bridge$index() {
      return this.data3d;
   }

   public int bridge$horizontalIndex() {
      return this.data2d;
   }
}
