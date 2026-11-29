package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.platform.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({NativeImage.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("checkAllocated")
   void bridge$checkAllocated();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Invoker("setPixelABGR$v1_21_2")
   void bridge$setPixelABGR$v1_21_2(int var1, int var2, int var3);
}
