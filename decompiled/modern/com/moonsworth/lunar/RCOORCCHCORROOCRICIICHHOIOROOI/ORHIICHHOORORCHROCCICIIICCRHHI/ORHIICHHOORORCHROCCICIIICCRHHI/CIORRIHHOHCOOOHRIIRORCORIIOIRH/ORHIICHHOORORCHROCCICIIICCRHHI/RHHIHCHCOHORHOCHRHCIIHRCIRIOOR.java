package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import java.util.List;
import net.minecraft.client.renderer.texture.Stitcher_v1_19_3.Holder;
import net.minecraft.client.renderer.texture.Stitcher_v1_19_3.Region;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({Region.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @Shadow
   @Final
   public int width;
   @Shadow
   @Final
   public int height;
   @Shadow
   public List<?> subSlots;
   @Shadow
   public Holder holder;
   @Unique
   private int lunar$maxFreeWidth;
   @Unique
   private int lunar$maxFreeHeight;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void lunar$initFree(int var1, int var2, int var3, int var4, CallbackInfo var5) {
      this.lunar$maxFreeWidth = var3;
      this.lunar$maxFreeHeight = var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"add"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$prune(Holder var1, CallbackInfoReturnable<Boolean> var2) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         if (this.lunar$maxFreeWidth < var1.width || this.lunar$maxFreeHeight < var1.height) {
            var2.setReturnValue(false);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"add"},
      at = {@At("RETURN")}
   )
   private void lunar$refresh(Holder var1, CallbackInfoReturnable<Boolean> var2) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         if (var2.getReturnValueZ()) {
            if (this.holder != null) {
               this.lunar$maxFreeWidth = 0;
               this.lunar$maxFreeHeight = 0;
            } else if (this.subSlots != null) {
               int var3 = 0;
               int var4 = 0;

               for (Object var6 : this.subSlots) {
                  CRRCORCHIOCRROCCCHRORCOORCCRCI var7 = (CRRCORCHIOCRROCCCHRORCOORCCRCI)var6;
                  int var8 = var7.lunar$maxFreeWidth();
                  int var9 = var7.lunar$maxFreeHeight();
                  if (var8 > var3) {
                     var3 = var8;
                  }

                  if (var9 > var4) {
                     var4 = var9;
                  }
               }

               this.lunar$maxFreeWidth = var3;
               this.lunar$maxFreeHeight = var4;
            } else {
               this.lunar$maxFreeWidth = this.width;
               this.lunar$maxFreeHeight = this.height;
            }
         }
      }
   }

   @Override
   public int lunar$maxFreeWidth() {
      return this.lunar$maxFreeWidth;
   }

   @Override
   public int lunar$maxFreeHeight() {
      return this.lunar$maxFreeHeight;
   }
}
