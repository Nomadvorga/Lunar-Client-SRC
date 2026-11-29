package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({SectionPos.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH extends Vec3i implements COCRRIIORICRHHIIIIORHRCHRIOCHR, OOCOCHORHCRCROHCICCHIIRCHCOIIR {
   public int bridge$getX() {
      return this.x;
   }

   public int bridge$getY() {
      return this.y;
   }

   public int bridge$getZ() {
      return this.z;
   }
}
