package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastManager;
import net.minecraft.client.gui.components.toasts.TutorialToast;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastId;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastIds;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ToastManager.class})
public class HRHRHOIHHCROROIOIRHOCRRIROCIRH {
   @Inject(
      method = {"addToast"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onAddToast(Toast var1, CallbackInfo var2) {
      if (var1 instanceof TutorialToast
         && !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .CHORHHIOCRHCRCOHIHCCICOIOIOCIH()
            .get()) {
         var2.cancel();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14
         && var1 instanceof SystemToast var3
         && var3.getToken()
            == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19 ? SystemToastIds.UNSECURE_SERVER_WARNING$v1_19_2 : SystemToastId.UNSECURE_SERVER_WARNING)
         && !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .COCRROCIOORHCOIHRCROCCIORROIHO()
            .get()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$renderOverlays(PoseStack var1, CallbackInfo var2) {
      lunar$renderOverlays(null, var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("RETURN")}
   )
   private void lunar$renderOverlays$v1_20_0(GuiGraphics var1, CallbackInfo var2) {
      lunar$renderOverlays(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
            .bridge$getPoseStack()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At("RETURN")}
   )
   private void lunar$renderOverlays$v26_1(GuiGraphicsExtractor var1, CallbackInfo var2) {
      lunar$renderOverlays(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
            .bridge$getPoseStack()
      );
   }

   @Unique
   private static void lunar$renderOverlays(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var0,
      PoseStack var1
   ) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH();
      if (var2 != null) {
         float var3 = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.getScale();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers()
            .bridge$bufferSource();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4)
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         var4.bridge$endBatch();
         var5.push();
         var5.scale(var3, var3, var3);
         var2.OOCOOHHOIIOIORIOOORRRROCCCRIRC().draw(var5);
         var4.bridge$endBatch();
         var5.pop();
         var5.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }
}
