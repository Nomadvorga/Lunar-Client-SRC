package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH;

import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Matrix4fStack.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI
   extends Matrix4f
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   private Matrix4f[] mats;
   @Shadow
   private int curr;

   public void bridge$extendSize(int var1) {
      try {
         Matrix4f[] var2 = new Matrix4f[this.mats.length + var1];
         System.arraycopy(this.mats, 0, var2, 0, this.mats.length);

         for (int var3 = this.mats.length; var3 < var2.length; var3++) {
            var2[var3] = new Matrix4f();
         }

         this.mats = var2;
      } catch (Throwable var4) {
         throw var4;
      }
   }

   @Inject(
      method = {"pushMatrix"},
      at = {@At(
         value = "NEW",
         target = "java/lang/IllegalStateException",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void lunar$growStack(CallbackInfoReturnable<Matrix4fStack> var1) {
      this.bridge$extendSize(5);
      this.mats[this.curr++].set(this);
      var1.setReturnValue((Matrix4fStack)this);
   }
}
