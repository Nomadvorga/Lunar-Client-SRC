package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import net.minecraft.world.entity.item.PrimedTnt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({PrimedTnt.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI implements RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Unique
   private int lunar$maximumFuse = 80;

   public int bridge$getMaximumFuse() {
      return this.lunar$maximumFuse;
   }

   public void bridge$setMaximumFuse(int var1) {
      this.lunar$maximumFuse = var1;
   }
}
