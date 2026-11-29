package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LoadingOverlay.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH extends Overlay {
   @Unique
   private static boolean lunar$mainMenuReload = true;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Final
   @Shadow
   public ReloadInstance reload;
   @Final
   @Shadow
   public Consumer<Optional<Throwable>> onFinish;
   @Shadow
   public long fadeOutStart;
   @Final
   @Shadow
   public boolean fadeIn;
   @Final
   @Shadow
   public static IntSupplier BRAND_BACKGROUND$v1_17_0;
   @Shadow
   public long fadeInStart;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$bypassRender$v1_16_1(PoseStack var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (lunar$mainMenuReload) {
         if (this.lunar$canRenderScreenDuringReload()) {
            Screen var6 = Minecraft.getInstance().screen$v1_16_1;
            var6.render$v1_16_1(var1, var2, var3, var4);
         }

         this.lunar$runReloadLogic();
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$bypassRender$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (lunar$mainMenuReload) {
         boolean var6 = true;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            var6 = Minecraft.getInstance().shaderManager$v1_21_2.compilationCache.programs$v1_21_2.size() > 10;
         }

         if (this.lunar$isLiveGuiGraphics$v1_20_0(var1) && this.lunar$canRenderScreenDuringReload()) {
            if (var6) {
               Screen var7 = Minecraft.getInstance().screen$v1_16_1;
               var7.render$v1_20_0(var1, 0, 0, var4);
            } else {
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.HORROICRCOHRRHHIIICOHRROOCCORC()
                  .draw(
                     com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.HORROICRCOHRRHHIIICOHRROOCCORC()
                        .RHCHRRIHOICRCRRHIOOORIRORHCICI()
                  );
            }
         }

         this.lunar$runReloadLogic();
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$bypassRender$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (lunar$mainMenuReload) {
         boolean var6 = true;
         if (this.lunar$isLiveGuiGraphics$v26_1(var1) && this.lunar$canRenderScreenDuringReload()) {
            if (var6) {
               Screen var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
                  ? Minecraft.getInstance().gui.screen$v26_2
                  : Minecraft.getInstance().screen$v1_16_1;
               var7.extractRenderState$v26_1(var1, 0, 0, var4);
            } else {
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.HORROICRCOHRRHHIIICOHRROOCCORC()
                  .draw(
                     com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.HORROICRCOHRRHHIIICOHRROOCCORC()
                        .RHCHRRIHOICRCRRHIOOORIRORHCICI()
                  );
            }
         }

         this.lunar$runReloadLogic();
         var5.cancel();
      }
   }

   @Unique
   private boolean lunar$canRenderScreenDuringReload() {
      Screen var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? Minecraft.getInstance().gui.screen$v26_2 : Minecraft.getInstance().screen$v1_16_1;
      if (var1 == null) {
         return false;
      } else {
         long var2 = Util.getMillis();
         if (this.fadeIn && this.fadeInStart == -1L) {
            this.fadeInStart = var2;
         }

         float var4 = this.fadeInStart > -1L ? (float)(var2 - this.fadeInStart) / 500.0F : -1.0F;
         return this.fadeOutStart != -1L || this.fadeIn && !(var4 >= 1.0F) ? !this.lunar$isMainMenuReloadScreen(var1) || this.reload.isDone() : false;
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   private boolean lunar$isLiveGuiGraphics$v1_20_0(GuiGraphics var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
         ? var1.guiRenderState$v1_21_6 != null && var1.guiRenderState$v1_21_6 == this.minecraft.gameRenderer.guiRenderState$v1_21_6
         : var1.bufferSource$v1_20_0 != null && var1.bufferSource$v1_20_0 == this.minecraft.renderBuffers$v1_16_1.bufferSource$v1_16_1();
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   private boolean lunar$isLiveGuiGraphics$v26_1(GuiGraphicsExtractor var1) {
      return var1.guiRenderState != null && var1.guiRenderState == this.minecraft.gameRenderer.gameRenderState$v26_1.guiRenderState;
   }

   @Unique
   private void lunar$runReloadLogic() {
      if (this.reload.isDone()) {
         lunar$mainMenuReload = false;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            this.minecraft.gui.setOverlay$v26_2(null);
         } else {
            this.minecraft.setOverlay$v1_16_1(null);
         }

         try {
            this.reload.checkExceptions();
            this.onFinish.accept(Optional.empty());
         } catch (Throwable var2) {
            this.onFinish.accept(Optional.of(var2));
         }

         this.lunar$reinitializeScreenAfterReload();
      }
   }

   @Unique
   private void lunar$reinitializeScreenAfterReload() {
      Screen var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? Minecraft.getInstance().gui.screen$v26_2 : Minecraft.getInstance().screen$v1_16_1;
      if (var1 != null) {
         if (this.lunar$isMainMenuReloadScreen(var1)) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               this.minecraft.gui.setScreen$v26_2(var1);
            } else {
               this.minecraft.setScreen$v1_16_1(var1);
            }
         } else {
            int var2 = this.minecraft.getWindow().getGuiScaledWidth();
            int var3 = this.minecraft.getWindow().getGuiScaledHeight();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
               var1.init$v1_21_11(var2, var3);
            } else {
               var1.init$v1_16_1(this.minecraft, var2, var3);
            }
         }
      }
   }

   @Unique
   private boolean lunar$isMainMenuReloadScreen(Screen var1) {
      return com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null
         && com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().OIORRHORRCHIRHOIHCIIOHOORIIHIO()
         && var1 instanceof RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
   }

   @Inject(
      at = {@At("TAIL")},
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"}
   )
   private void lunar$skipFadeOut(CallbackInfo var1) {
      boolean var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
      if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .CIIOHROOOHRORHOCHIICCORCOIRHRO()
            .get()
         || var2) {
         if (var2 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.tick$v1_21_9();
         }

         if (this.fadeOutStart != -1L && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$areResourcesLoaded()) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               this.minecraft.gui.setOverlay$v26_2(null);
            } else {
               this.minecraft.setOverlay$v1_16_1(null);
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      at = {@At("HEAD")},
      method = {"isReadyToFadeOut$v1_21_9"},
      cancellable = true
   )
   private void lunar$alwaysReadyToFadeOut$v1_21_9(CallbackInfoReturnable<Boolean> var1) {
      if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .CIIOHROOOHRORHOCHIICCORCOIRHRO()
            .get()
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var1.setReturnValue(true);
      }
   }

   @Redirect(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/screens/LoadingOverlay;fadeIn:Z",
         opcode = 180
      )},
      require = 0,
      expect = 0
   )
   private boolean lunar$skipFadeIn(LoadingOverlay var1) {
      return !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .CIIOHROOOHRORHOCHIICCORCOIRHRO()
            .get()
         && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         && this.fadeIn;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearColorTexture(Lcom/mojang/blaze3d/textures/GpuTexture;I)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$afterClear(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      var1.nextStratum$v1_21_6();
      var1.fill(0, 0, var1.guiWidth(), var1.guiWidth(), BRAND_BACKGROUND$v1_17_0.getAsInt());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/gui/GuiRenderState;clearColorOverride:I",
         shift = Shift.AFTER,
         opcode = 181
      )}
   )
   private void lunar$afterClear$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      var1.nextStratum();
      var1.fill(0, 0, var1.guiWidth(), var1.guiWidth(), BRAND_BACKGROUND$v1_17_0.getAsInt());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/ARGB;setVector4fFromARGB32$v26_2(Lorg/joml/Vector4f;I)Lorg/joml/Vector4f;",
         shift = Shift.AFTER
      )}
   )
   private void lunar$afterClear$v26_2(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      var1.nextStratum();
      var1.fill(0, 0, var1.guiWidth(), var1.guiWidth(), BRAND_BACKGROUND$v1_17_0.getAsInt());
   }
}
