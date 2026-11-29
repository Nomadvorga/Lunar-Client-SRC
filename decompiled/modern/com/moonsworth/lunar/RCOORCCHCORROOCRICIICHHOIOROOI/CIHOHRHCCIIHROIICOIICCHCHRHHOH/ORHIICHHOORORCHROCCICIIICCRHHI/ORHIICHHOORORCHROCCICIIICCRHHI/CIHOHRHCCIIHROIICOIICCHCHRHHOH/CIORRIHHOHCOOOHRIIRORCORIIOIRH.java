package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.renderer.PanoramaRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({TitleScreen.class})
public abstract class CIORRIHHOHCOOOHRIIRORCORIIOIRH implements RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PanoramaRenderer;render$v1_16_1(FF)V"
      )}
   )
   private void lunar$swapVanillaPanorama$pre_v1_20(PanoramaRenderer var1, float var2, float var3, Operation<Void> var4, @Local(argsOnly = true) PoseStack var5) {
      if (this.lunar$shouldUseLunarPanorama()) {
         this.lunar$renderLunarPanorama(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5,
            null,
            var2
         );
      } else {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PanoramaRenderer;render$v1_16_1(FF)V"
      )}
   )
   private void lunar$swapVanillaPanorama$v1_20_0(PanoramaRenderer var1, float var2, float var3, Operation<Void> var4, @Local(argsOnly = true) GuiGraphics var5) {
      if (this.lunar$shouldUseLunarPanorama()) {
         this.lunar$renderLunarPanorama(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5.pose$v1_20_0(),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var5,
            var2
         );
      } else {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/TitleScreen;renderPanorama$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;F)V"
      )}
   )
   private void lunar$blurCustomVanillaMenuPanorama$v1_20_5(TitleScreen var1, GuiGraphics var2, float var3, Operation<Void> var4) {
      var4.call(new Object[]{var1, var2, var3});
      if (this.lunar$shouldBlurCustomVanillaMenuPanorama()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var2.blurBeforeThisStratum$v1_21_6();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            Minecraft.getInstance().gameRenderer.processBlurEffect$v1_20_5(var3);
         } else {
            Minecraft.getInstance().gameRenderer.processBlurEffect$v1_21_2();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
            Minecraft.getInstance().getMainRenderTarget$v1_16_1().bindWrite$v1_16_1(false);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/TitleScreen;extractPanorama$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;F)V"
      )}
   )
   private void lunar$blurCustomVanillaMenuPanorama$v26_1(TitleScreen var1, GuiGraphicsExtractor var2, float var3, Operation<Void> var4) {
      var4.call(new Object[]{var1, var2, var3});
      if (this.lunar$shouldBlurCustomVanillaMenuPanorama()) {
         var2.blurBeforeThisStratum();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void lunar$tickLunarPanorama$v1_16_1(CallbackInfo var1) {
      if (this.lunar$shouldUseLunarPanorama()) {
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CORRCHHHHOOROOHIRICRHCRROIIOHH()
            .IRCHOCRCCRRCCIOCCOORHCRIIOROIO();
      }
   }

   @Unique
   private boolean lunar$shouldUseLunarPanorama() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIORRHORRCHIRHOIHCIIOHOORIIHIO()
         && com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRHRRIOHOIRIHOHHCIRCRICROIRRH()
            != null
         && !com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRHRRIOHOIRIHOHHCIRCRICROIRRH()
            .HCIICOCCCHICCORORCRORHOOIRICCR();
   }

   @Unique
   private boolean lunar$shouldBlurCustomVanillaMenuPanorama() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIORRHORRCHIRHOIHCIIOHOORIIHIO()
         && com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRHRRIOHOIRIHOHHCIRCRICROIRRH()
            != null
         && !com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRHRRIOHOIRIHOHHCIRCRICROIRRH()
            .HCIICOCCCHICCORORCRORHOOIRICCR();
   }

   @Unique
   private void lunar$renderLunarPanorama(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2,
      float var3
   ) {
      Minecraft var4 = Minecraft.getInstance();
      int var5 = var4.window.getGuiScaledWidth();
      int var6 = var4.window.getGuiScaledHeight();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(var1)
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
               .bridge$getRenderBuffers()
               .bridge$bufferSource()
         )
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR());
      if (var2 != null) {
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
      }

      com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI(
         var7.CHOOORROCOIIRRHCOHHHIIIRCIORCI(), (float)var5, (float)var6, var3
      );
   }
}
