package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.platform.NativeImage.Format;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({Format.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public int components;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Redirect(
      method = {"setPackPixelStoreState$v1_16_1"},
      at = {@At(
         target = "Lcom/mojang/blaze3d/platform/NativeImage$Format;components()I",
         value = "INVOKE"
      )}
   )
   private int lunar$setPackPixelStoreState_components(Format var1) {
      return var1 == Format.RGB ? 1 : this.components;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Redirect(
      method = {"setUnpackPixelStoreState$v1_16_1"},
      at = {@At(
         target = "Lcom/mojang/blaze3d/platform/NativeImage$Format;components()I",
         value = "INVOKE"
      )}
   )
   private int lunar$setUnpackPixelStoreState_components(Format var1) {
      return var1 == Format.RGB ? 1 : this.components;
   }
}
