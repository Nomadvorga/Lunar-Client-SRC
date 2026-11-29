package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import java.io.File;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({NativeImage.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public int width;
   @Final
   @Shadow
   public int height;
   @Shadow
   public long pixels;
   @Final
   @Shadow
   public long size;
   @Final
   @Shadow
   public Format format;

   @Shadow
   public abstract void checkAllocated();

   @Shadow
   public abstract void close();

   @Shadow
   public abstract void writeToFile(File var1);

   public int bridge$getWidth() {
      return this.width;
   }

   public int bridge$getHeight() {
      return this.height;
   }

   public void bridge$checkAllocated() {
      this.checkAllocated();
   }

   public long bridge$getPixels() {
      return this.pixels;
   }

   public long bridge$size() {
      return this.size;
   }

   public void bridge$close() {
      this.close();
   }

   public void bridge$writeToFile(File var1) {
      this.writeToFile(var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getFormat() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.getStbFormat(
         this.format.components()
      );
   }
}
