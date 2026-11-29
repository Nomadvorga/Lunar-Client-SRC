package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import net.minecraft.client.renderer.texture.MipmapGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({MipmapGenerator.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"alphaTestCoverage$v1_21_11"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$fasterAlphaCoverageCheck(NativeImage var0, float var1, float var2, CallbackInfoReturnable<Float> var3) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         int var4 = var0.getWidth();
         int var5 = var0.getHeight();
         int var6 = var4 * var5;
         int[] var7 = var0.getPixelsABGR$v1_21_2();
         float[] var8 = new float[var6];

         for (int var9 = 0; var9 < var6; var9++) {
            var8[var9] = com.moonsworth.lunar.client.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.clamp(
               (float)(var7[var9] >>> 24) / 255.0F * var2, 0.0F, 1.0F
            );
         }

         float[] var30 = new float[]{0.125F, 0.375F, 0.625F, 0.875F};
         float[] var10 = new float[]{0.875F, 0.625F, 0.375F, 0.125F};
         float var11 = 0.0F;

         for (int var12 = 0; var12 < var5 - 1; var12++) {
            int var13 = var12 * var4;

            for (int var14 = 0; var14 < var4 - 1; var14++) {
               int var15 = var13 + var14;
               float var16 = var8[var15];
               float var17 = var8[var15 + 1];
               float var18 = var8[var15 + var4];
               float var19 = var8[var15 + var4 + 1];
               float var20 = Math.max(Math.max(var16, var17), Math.max(var18, var19));
               if (!(var20 <= var1)) {
                  float var21 = Math.min(Math.min(var16, var17), Math.min(var18, var19));
                  if (var21 > var1) {
                     var11++;
                  } else {
                     int var22 = 0;

                     for (int var23 = 0; var23 < 4; var23++) {
                        float var24 = var30[var23];
                        float var25 = var10[var23];

                        for (int var26 = 0; var26 < 4; var26++) {
                           float var27 = var30[var26];
                           float var28 = var10[var26];
                           float var29 = var16 * var28 * var25 + var17 * var27 * var25 + var18 * var28 * var24 + var19 * var27 * var24;
                           if (var29 > var1) {
                              var22++;
                           }
                        }
                     }

                     var11 += (float)var22 / 16.0F;
                  }
               }
            }
         }

         var3.setReturnValue(var11 / (float)((var4 - 1) * (var5 - 1)));
      }
   }
}
