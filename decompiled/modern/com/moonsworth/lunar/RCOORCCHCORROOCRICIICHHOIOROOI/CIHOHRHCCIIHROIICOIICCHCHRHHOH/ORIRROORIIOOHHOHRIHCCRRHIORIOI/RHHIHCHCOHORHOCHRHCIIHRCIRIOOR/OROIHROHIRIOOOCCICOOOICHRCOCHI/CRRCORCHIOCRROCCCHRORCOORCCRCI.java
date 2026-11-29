package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ShulkerBoxBlock.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public DyeColor color;

   public int bridge$getColor() {
      if (this.color == null) {
         return -6986091;
      } else {
         int var1 = this.color.getTextColor();
         return var1 | 0xFF000000;
      }
   }
}
