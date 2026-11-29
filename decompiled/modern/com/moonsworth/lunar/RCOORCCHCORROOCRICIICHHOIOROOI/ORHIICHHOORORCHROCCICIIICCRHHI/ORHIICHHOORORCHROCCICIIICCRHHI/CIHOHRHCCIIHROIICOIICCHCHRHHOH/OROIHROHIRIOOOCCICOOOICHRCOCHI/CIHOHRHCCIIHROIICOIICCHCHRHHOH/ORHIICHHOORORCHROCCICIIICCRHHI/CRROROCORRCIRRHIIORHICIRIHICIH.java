package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.inventory.InventoryModule;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({EffectsInInventory.class})
public class CRROROCORRCIRRHIIORHICIRIHICIH {
   @Final
   @Shadow
   public AbstractContainerScreen<?> screen;
   @Unique
   private int lunar$canSeeEffectsShift;
   @Unique
   private int lunar$inventoryButtonsShift;

   @Inject(
      method = {"canSeeEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$checkEffectRendering(CallbackInfoReturnable<Boolean> var1) {
      boolean var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .isEnabled();
      boolean var3 = (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
         .ROOIHOHOCCRHOCRORCRHCCCIRHHOIR()
         .get();
      if (var3) {
         int var4 = this.screen.leftPos;
         this.screen.leftPos = (this.screen.width - this.screen.imageWidth) / 2;
         if (this.screen.leftPos != var4) {
            for (Renderable var6 : this.screen.renderables$v1_19_3) {
               if (var6 instanceof ImageButton) {
                  ImageButton var7 = (ImageButton)var6;
                  if (var7.x == var4 + 104) {
                     var7.x = this.screen.leftPos + 104;
                  }
               }
            }
         }
      }

      if (var2
         && !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
            .OHICOIIOIHROCICICICRORIHHICHCO()
            .get()) {
         var1.setReturnValue(false);
      } else {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(InventoryModule.class)
            .ifPresent(
               var1x -> {
                  this.lunar$canSeeEffectsShift = ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1x)
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.screen
                     );
                  this.screen.leftPos = this.screen.leftPos + this.lunar$canSeeEffectsShift;
               }
            );
      }
   }

   @Inject(
      method = {"canSeeEffects"},
      at = {@At("RETURN")}
   )
   private void lunar$restoreCanSeeEffectsShift(CallbackInfoReturnable<Boolean> var1) {
      this.screen.leftPos = this.screen.leftPos - this.lunar$canSeeEffectsShift;
      this.lunar$canSeeEffectsShift = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"renderEffects$v1_21_11", "extractEffects$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderEffects(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCIIOIIIRHRICOHCRICCRRHICHORRI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR();
      if (var2.isEnabled() && !(Boolean)var2.OHICOIIOIHROCICICICRORIHHICHCO().get()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"renderEffects$v1_21_2", "render$v1_21_11", "extractRenderState$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$shiftEffectsPanel(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCIIOIIIRHRICOHCRICCRRHICHORRI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR();
      if (var2.isEnabled() && !(Boolean)var2.OHICOIIOIHROCICICICRORIHHICHCO().get()) {
         var1.cancel();
      } else {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(InventoryModule.class)
            .ifPresent(
               var1x -> {
                  this.lunar$inventoryButtonsShift = ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1x)
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.screen
                     );
                  this.screen.leftPos = this.screen.leftPos + this.lunar$inventoryButtonsShift;
               }
            );
      }
   }

   @Inject(
      method = {"renderEffects$v1_21_2", "render$v1_21_11", "extractRenderState$v26_1"},
      at = {@At("RETURN")}
   )
   private void lunar$restoreEffectsShift(CallbackInfo var1) {
      this.screen.leftPos = this.screen.leftPos - this.lunar$inventoryButtonsShift;
      this.lunar$inventoryButtonsShift = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Inject(
      method = {"renderIcons$v1_21_2"},
      at = {@At("RETURN")}
   )
   private void lunar$effectDurationBarHook$v1_21_2(GuiGraphics var1, int var2, int var3, Iterable<MobEffectInstance> var4, boolean var5, CallbackInfo var6) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .ORCHROOOCCHHIHRIOHOOOHRCOROIHI()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var7 = this.lunar$effectBarContext(
            var1
         );
         int var8 = this.screen.topPos;

         for (MobEffectInstance var10 : var4) {
            this.lunar$renderEffectDurationBar(var7, var10, var2, var8, var5 ? 120 : 32);
            var8 += var3;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"renderEffects$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_21_6(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private void lunar$effectDurationBarHook$v1_21_11(
      GuiGraphics var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      int var6,
      int var7,
      Operation<Void> var8,
      @Local MobEffectInstance var9,
      @Local(ordinal = 6) int var10
   ) {
      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .ORCHROOOCCHHIHRIOHOOOHRCOROIHI()) {
         this.lunar$renderEffectDurationBar(this.lunar$effectBarContext(var1), var9, var4 - 7, var5 - 7, var10);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @WrapOperation(
      method = {"extractEffects$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_1(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private void lunar$effectDurationBarHook$v26_1(
      GuiGraphicsExtractor var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      int var6,
      int var7,
      Operation<Void> var8,
      @Local MobEffectInstance var9,
      @Local(ordinal = 6) int var10
   ) {
      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .ORCHROOOCCHHIHRIOHOOOHRCOROIHI()) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var11 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var12 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var11.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         this.lunar$renderEffectDurationBar(var12, var9, var4 - 7, var5 - 7, var10);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"extractEffects$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_3(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private void lunar$effectDurationBarHook$v26_3(
      GuiGraphicsExtractor var1,
      com.mojang.renderpearl.api.pipeline.RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      int var6,
      int var7,
      Operation<Void> var8,
      @Local MobEffectInstance var9,
      @Local(ordinal = 6) int var10
   ) {
      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .ORCHROOOCCHHIHRIOHOOOHRCOROIHI()) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var11 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var12 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var11.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         this.lunar$renderEffectDurationBar(var12, var9, var4 - 7, var5 - 7, var10);
      }
   }

   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI lunar$effectBarContext(
      GuiGraphics var1
   ) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var2 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var2.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0
            )
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0
            )
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
   }

   @Unique
   private void lunar$renderEffectDurationBar(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      MobEffectInstance var2,
      int var3,
      int var4,
      int var5
   ) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2,
            (float)(var3 + 3),
            (float)(var4 + 3),
            (float)(var5 - 6),
            26.0F
         );
   }
}
