package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import org.joml.Vector3ic;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({MutableBlockPos.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   extends BlockPos
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI {
   public void bridge$setPos(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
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

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI bridge$offset(
      int var1, int var2, int var3
   ) {
      return super.bridge$offset(var1, var2, var3);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI bridge$add(Vector3ic var1) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)(
         new MutableBlockPos(this.x + var1.x(), this.y + var1.y(), this.z + var1.z())
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI bridge$above() {
      this.y++;
      return this;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI bridge$below() {
      this.y--;
      return this;
   }

   public long bridge$asLong() {
      return this.asLong();
   }
}
