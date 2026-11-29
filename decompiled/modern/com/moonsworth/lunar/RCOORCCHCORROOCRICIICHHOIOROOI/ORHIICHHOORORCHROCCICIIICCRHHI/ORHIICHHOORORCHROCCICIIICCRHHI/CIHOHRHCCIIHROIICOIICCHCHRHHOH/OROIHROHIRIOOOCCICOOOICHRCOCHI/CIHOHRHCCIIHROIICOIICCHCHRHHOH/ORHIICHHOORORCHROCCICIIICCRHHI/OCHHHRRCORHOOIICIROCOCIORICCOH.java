package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.lunarclient.apollo.module.inventory.InventoryModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.Widget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({EffectRenderingInventoryScreen.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {
   @Shadow
   public boolean doRenderEffects$v1_16_1;
   @Unique
   private int lunar$canSeeEffectsShift;
   @Unique
   private int lunar$inventoryButtonsShift;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Inject(
      method = {"canSeeEffects$v1_18_1"},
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
         int var4 = this.leftPos;
         this.leftPos = (this.width - this.imageWidth) / 2;
         if (this.leftPos != var4) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               for (Renderable var6 : this.renderables$v1_19_3) {
                  if (var6 instanceof ImageButton) {
                     ImageButton var7 = (ImageButton)var6;
                     if (var7.x == var4 + 104) {
                        var7.x = this.leftPos + 104;
                     }
                  }
               }
            } else {
               for (Widget var9 : this.renderables$v1_17_0) {
                  if (var9 instanceof ImageButton) {
                     ImageButton var10 = (ImageButton)var9;
                     if (var10.x == var4 + 104) {
                        var10.x = this.leftPos + 104;
                     }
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
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this
                     );
                  this.leftPos = this.leftPos + this.lunar$canSeeEffectsShift;
               }
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Inject(
      method = {"canSeeEffects$v1_18_1"},
      at = {@At("RETURN")}
   )
   private void lunar$restoreCanSeeEffectsShift(CallbackInfoReturnable<Boolean> var1) {
      this.leftPos = this.leftPos - this.lunar$canSeeEffectsShift;
      this.lunar$canSeeEffectsShift = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"checkEffectRendering$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$checkEffectRendering(CallbackInfo var1) {
      boolean var2 = (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
         .ROOIHOHOCCRHOCRORCRHCCCIRHHOIR()
         .get();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCIIOIIIRHRICOHCRICCRRHICHORRI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR();
      boolean var4 = var3.isEnabled();
      if (var2) {
         this.leftPos = (this.width - this.imageWidth) / 2;
         this.doRenderEffects$v1_16_1 = !this.minecraft.player.getActiveEffects().isEmpty();
      }

      if (var4 && !(Boolean)var3.OHICOIIOIHROCICICICRORIHHICHCO().get()) {
         this.doRenderEffects$v1_16_1 = false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"renderEffects$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderEffects(CallbackInfo var1) {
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
               var2x -> {
                  int var3 = ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR)var2x)
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this
                     );
                  if (var3 > 0 && this.leftPos - 124 - var3 < 0) {
                     var1.cancel();
                  } else {
                     this.lunar$inventoryButtonsShift = var3;
                     this.leftPos -= var3;
                  }
               }
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"renderEffects$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$restoreEffectsShift$v1_16_1(CallbackInfo var1) {
      this.leftPos = this.leftPos + this.lunar$inventoryButtonsShift;
      this.lunar$inventoryButtonsShift = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Inject(
      method = {"renderEffects$v1_18_1", "renderEffects$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderEffectsShifted(CallbackInfo var1) {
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
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this
                     );
                  this.leftPos = this.leftPos + this.lunar$inventoryButtonsShift;
               }
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Inject(
      method = {"renderEffects$v1_18_1", "renderEffects$v1_20_0"},
      at = {@At("RETURN")}
   )
   private void lunar$restoreEffectsShift(CallbackInfo var1) {
      this.leftPos = this.leftPos - this.lunar$inventoryButtonsShift;
      this.lunar$inventoryButtonsShift = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"renderIcons$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$effectDurationBarHook$v1_16_5(PoseStack var1, int var2, int var3, Iterable<MobEffectInstance> var4, CallbackInfo var5) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
         )
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      this.lunar$renderEffectDurationBars(var6, var4, var2, var3, 120);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 16
   )
   @Inject(
      method = {"renderIcons$v1_18_1"},
      at = {@At("RETURN")}
   )
   private void lunar$effectDurationBarHook$v1_18_1(PoseStack var1, int var2, int var3, Iterable<MobEffectInstance> var4, boolean var5, CallbackInfo var6) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
         )
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      this.lunar$renderEffectDurationBars(var7, var4, var2, var3, var5 ? 120 : 32);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 25
   )
   @Inject(
      method = {"renderIcons$v1_20_0"},
      at = {@At("RETURN")}
   )
   private void lunar$effectDurationBarHook$v1_20_0(GuiGraphics var1, int var2, int var3, Iterable<MobEffectInstance> var4, boolean var5, CallbackInfo var6) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0
         )
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0
         )
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      this.lunar$renderEffectDurationBars(var7, var4, var2, var3, var5 ? 120 : 32);
   }

   @Unique
   private void lunar$renderEffectDurationBars(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      Iterable<MobEffectInstance> var2,
      int var3,
      int var4,
      int var5
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCIIOIIIRHRICOHCRICCRRHICHORRI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR();
      if (var6.ORCHROOOCCHHIHRIOHOOOHRCOROIHI()) {
         int var7 = this.topPos;

         for (MobEffectInstance var9 : var2) {
            var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9,
               (float)(var3 + 3),
               (float)(var7 + 3),
               (float)(var5 - 6),
               26.0F
            );
            var7 += var4;
         }
      }
   }
}
