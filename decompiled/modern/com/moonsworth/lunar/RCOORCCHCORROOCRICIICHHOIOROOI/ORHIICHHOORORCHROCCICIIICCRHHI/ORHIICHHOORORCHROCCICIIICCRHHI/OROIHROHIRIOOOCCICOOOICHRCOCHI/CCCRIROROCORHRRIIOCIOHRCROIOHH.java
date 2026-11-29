package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.TextureUtil;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import org.lwjgl.system.MemoryUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({TextureUtil.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"solidify$v1_21_11"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$fasterSolidify(NativeImage var0, CallbackInfo var1) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         int var2 = var0.getWidth();
         int var3 = var0.getHeight();
         int var4 = var2 * var3;
         int[] var5 = var0.getPixelsABGR$v1_21_2();
         int[] var6 = new int[var4];
         int[] var7 = new int[var4];
         int[] var8 = new int[var4];
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;

         for (int var12 = 0; var11 < var3; var11++) {
            for (int var13 = 0; var13 < var2; var12++) {
               if ((var5[var12] & 0xFF000000) != 0) {
                  var6[var12] = var5[var12];
                  var7[var10] = var12;
                  var8[var10] = var13;
                  var10++;
               }

               var13++;
            }
         }

         if (var10 != var4) {
            while (var9 < var10) {
               var11 = var7[var9];
               int var17 = var8[var9];
               var9++;
               int var18 = var6[var11];
               int var14;
               if ((var14 = var11 - var2) >= 0 && var6[var14] == 0) {
                  var6[var14] = var18;
                  var7[var10] = var14;
                  var8[var10] = var17;
                  var10++;
               }

               if ((var14 = var11 + var2) < var4 && var6[var14] == 0) {
                  var6[var14] = var18;
                  var7[var10] = var14;
                  var8[var10] = var17;
                  var10++;
               }

               if (var17 > 0 && var6[var14 = var11 - 1] == 0) {
                  var6[var14] = var18;
                  var7[var10] = var14;
                  var8[var10] = var17 - 1;
                  var10++;
               }

               if (var17 < var2 - 1 && var6[var14 = var11 + 1] == 0) {
                  var6[var14] = var18;
                  var7[var10] = var14;
                  var8[var10] = var17 + 1;
                  var10++;
               }
            }

            for (int var16 = 0; var16 < var4; var16++) {
               if ((var5[var16] & 0xFF000000) == 0) {
                  var5[var16] = var6[var16] & 16777215;
               }
            }

            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0)
               .bridge$checkAllocated();
            MemoryUtil.memIntBuffer(var0.pixels, var4).put(var5);
            var1.cancel();
         }
      }
   }
}
