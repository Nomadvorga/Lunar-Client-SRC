package com.moonsworth.lunar.modern.optifine.mixin;

import com.mojang.blaze3d.pipeline.RenderTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({RenderTarget.class})
public abstract class HRHRHOIHHCROROIOIRHOCRRIROCIRH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public int height;
   @Shadow
   public int width;

   @Inject(
      method = {"_resize"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;viewHeight:I",
         opcode = 181
      )}
   )
   private void lunar$onResize(int var1, int var2, boolean var3, CallbackInfo var4) {
      this.width = var1;
      this.height = var2;
   }
}
