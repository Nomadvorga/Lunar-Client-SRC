package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   public static void ROIOORHHOCHOHROOHIRCCICHHHORIC() {
      Minecraft var0 = Minecraft.getInstance();
      FeatureRenderDispatcher var1 = var0.gameRenderer.featureRenderDispatcher$v1_21_9;
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var0.levelRenderer.submitNodeStorage$v1_21_9);
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0, SubmitNodeStorage var1) {
      Minecraft var2 = Minecraft.getInstance();
      FeatureRenderDispatcher var3 = var2.gameRenderer.featureRenderDispatcher$v1_21_9;
      ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3)
         .bridge$setCustomBufferSource(var0);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3, var1);
      ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3)
         .bridge$setCustomBufferSource(null);
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var0, FeatureRenderDispatcher var1, SubmitNodeStorage var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         RenderTarget var3 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
         if (var1.preparedFrame$v26_2.context != null) {
            RenderPass var4 = RenderSystem.getDevice$v26_3()
               .createCommandEncoder()
               .createRenderPass(
                  () -> "Feature early rendering", var3.getColorTextureView$v26_3(), Optional.empty(), var3.getDepthTextureView$v26_3(), OptionalDouble.empty()
               );

            try {
               RenderSystem.bindDefaultUniforms$v26_3(var4);
               var1.preparedFrame$v26_2.executeSolid$v26_3(var4);
               var1.preparedFrame$v26_2.executeTranslucent$v26_3(var4);
               var1.preparedFrame$v26_2.executeTranslucentAfterTerrain$v26_3(var4);
               var1.preparedFrame$v26_2.executeAlwaysOnTop$v26_3(var4);
            } catch (Throwable var12) {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var10) {
                     var12.addSuppressed(var10);
                  }
               }

               throw var12;
            }

            if (var4 != null) {
               var4.close();
            }
         } else {
            PreparedFrame var14 = var1.prepareFrame$v26_2(var2);

            try {
               RenderPass var5 = RenderSystem.getDevice$v26_3()
                  .createCommandEncoder()
                  .createRenderPass(
                     () -> "Feature early rendering",
                     var3.getColorTextureView$v26_3(),
                     Optional.empty(),
                     var3.getDepthTextureView$v26_3(),
                     OptionalDouble.empty()
                  );

               try {
                  RenderSystem.bindDefaultUniforms$v26_3(var5);
                  FeatureRenderDispatcher.renderAllFeatures$v26_3(var5, var14);
               } catch (Throwable var11) {
                  if (var5 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var9) {
                        var11.addSuppressed(var9);
                     }
                  }

                  throw var11;
               }

               if (var5 != null) {
                  var5.close();
               }
            } catch (Throwable var13) {
               if (var14 != null) {
                  try {
                     var14.close();
                  } catch (Throwable var8) {
                     var13.addSuppressed(var8);
                  }
               }

               throw var13;
            }

            if (var14 != null) {
               var14.close();
            }
         }
      } else if (var1.preparedFrame$v26_2.context != null) {
         var1.preparedFrame$v26_2.executeSolid$v26_2();
         var1.preparedFrame$v26_2.executeTranslucent$v26_2();
         var1.preparedFrame$v26_2.executeTranslucentAfterTerrain$v26_2();
         var1.preparedFrame$v26_2.executeAlwaysOnTop$v26_2();
      } else {
         var1.renderAllFeatures$v26_2(var2);
      }
   }
}
