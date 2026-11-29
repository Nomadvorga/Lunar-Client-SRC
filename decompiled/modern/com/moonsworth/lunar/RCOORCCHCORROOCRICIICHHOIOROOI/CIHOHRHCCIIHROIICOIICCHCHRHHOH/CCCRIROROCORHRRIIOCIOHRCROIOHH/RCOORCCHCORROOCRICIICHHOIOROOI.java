package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import org.joml.Vector3ic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Vec3i.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI implements OOCOCHORHCRCROHCICCHIIRCHCOIIR {
   @Shadow
   public int x;
   @Shadow
   public int y;
   @Shadow
   public int z;

   public OOCOCHORHCRCROHCICCHIIRCHCOIIR bridge$add(Vector3ic var1) {
      return (OOCOCHORHCRCROHCICCHIIRCHCOIIR)(new BlockPos(this.bridge$getX() + var1.x(), this.bridge$getY() + var1.y(), this.bridge$getZ() + var1.z()));
   }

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
