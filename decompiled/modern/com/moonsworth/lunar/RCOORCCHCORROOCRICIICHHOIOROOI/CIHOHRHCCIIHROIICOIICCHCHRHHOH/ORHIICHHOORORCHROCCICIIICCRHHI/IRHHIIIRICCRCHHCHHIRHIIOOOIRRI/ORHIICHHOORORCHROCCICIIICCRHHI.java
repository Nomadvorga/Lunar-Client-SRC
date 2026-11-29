package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.mojang.blaze3d.shaders.Uniform;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 28
)
@Mixin({Uniform.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI implements RCOORCCHCORROOCRICIICHHOIOROOI {
   @Shadow
   public abstract void set(float var1);

   @Shadow
   public abstract void set(float var1, float var2);

   @Shadow
   public abstract void set(float var1, float var2, float var3);

   @Shadow
   public abstract void set(float[] var1);

   public void bridge$set(float var1) {
      this.set(var1);
   }

   public void bridge$set(float var1, float var2) {
      this.set(var1, var2);
   }

   public void bridge$set(float var1, float var2, float var3) {
      this.set(var1, var2, var3);
   }

   public void bridge$set(float[] var1) {
      this.set(var1);
   }
}
