package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ChestBlockEntity.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public float openness$v1_16_1;

   @Shadow
   public abstract float getOpenNess(float var1);

   public boolean bridge$isVisuallyOpen() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7 ? this.openness$v1_16_1 != 0.0F : this.getOpenNess(1.0F) != 0.0F;
   }
}
