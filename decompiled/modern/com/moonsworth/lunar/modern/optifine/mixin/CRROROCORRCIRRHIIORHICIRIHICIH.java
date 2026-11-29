package com.moonsworth.lunar.modern.optifine.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.level.Level;
import net.optifine.Config;
import net.optifine.CustomSky;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({CustomSky.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH {
   @Inject(
      method = {"renderSky(Lnet/minecraft/world/level/Level;Lnet/minecraft/client/renderer/texture/TextureManager;Lcom/mojang/blaze3d/vertex/PoseStack;F)V", "renderSky(Lnet/minecraft/world/level/Level;Lcom/mojang/blaze3d/vertex/PoseStack;F)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$renderSky(
      CallbackInfo var0, @Local(argsOnly = true) Level var1, @Local(argsOnly = true) PoseStack var2, @Local(argsOnly = true) float var3
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      if (var4.isEnabled() && var4.OCOCHOORIROOHCHOCCCOHIRROHICHH()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var5 = var4.CRIRCCRCHRCOCRCOROHCOOORRHIIHI();
         if (var5 != null && Config.isShaders()) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderBuffers().bridge$bufferSource())
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
            var6.push();
            var6.CCCRIROROCORHRRIIOCIOHRCROIOHH(90.0F, 0.0F, 1.0F, 0.0F);
            var4.RRCIORHRHORHORCRHOCOCOIHCOHOIC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var5);
            var6.pop();
            var4.RRCIORHRHORHORCRHOCOCOIHCOHOIC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, 1.0F - var1.getRainLevel(var3));
         }

         var0.cancel();
      }
   }

   @Inject(
      method = {"hasSkyLayers(Lnet/minecraft/world/level/Level;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$hasSkyLayers(Level var0, CallbackInfoReturnable<Boolean> var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      if (var2.isEnabled() && var2.OCOCHOORIROOHCHOCCCOHIRROHICHH()) {
         var1.setReturnValue(false);
      }
   }
}
