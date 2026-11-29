package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.WindowRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState.ItemActivationRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ScreenEffectRenderer.class})
public class ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   @Shadow
   public ItemStack itemActivationItem$v1_21_6;
   @Shadow
   public int itemActivationTicks$v1_21_6;
   @Shadow
   @Final
   public Minecraft minecraft$v1_21_6;
   @Shadow
   public float itemActivationOffX$v1_21_6;
   @Shadow
   public float itemActivationOffY$v1_21_6;
   @Shadow
   @Final
   public MultiBufferSource bufferSource$v1_21_6;
   @Shadow
   @Final
   public GameRenderer gameRenderer$v26_3;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Redirect(
      method = {"renderFire$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(DDD)V"
      )}
   )
   @Dynamic
   private static void lunar$renderFire(PoseStack var0, double var1, double var3, double var5) {
      var0.translate(
         var1,
         var3
            * (double)(
               2.0F
                  - OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
                     .OCICCOCORIIHHHRHHHCOHRRHRIOCRC()
            ),
         var5
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 38
   )
   @Redirect(
      method = {"renderFire$v1_16_1", "renderFire$v1_21_4", "renderFire$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V"
      )}
   )
   private static void lunar$renderFire(PoseStack var0, float var1, float var2, float var3) {
      var0.translate(
         (double)var1,
         (double)(
            var2
               * (
                  2.0F
                     - OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                        .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                        .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
                        .OCICCOCORIIHHHRHHHCOHRRHRIOCRC()
               )
         ),
         (double)var3
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Redirect(
      method = {"lambda$submitFire$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix4f;translate(FFF)Lorg/joml/Matrix4f;"
      )}
   )
   private static Matrix4f lunar$renderFire$v26_2(Matrix4f var0, float var1, float var2, float var3) {
      var0.translate(
         var1,
         var2
            * (
               2.0F
                  - OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
                     .OCICCOCORIIHHHRHHHCOHRRHRIOCRC()
            ),
         var3
      );
      return var0;
   }

   @Inject(
      method = {"renderScreenEffect$v1_16_1", "renderScreenEffect$v1_21_4", "renderScreenEffect$v1_21_6", "renderScreenEffect$v1_21_9", "renderScreenEffect$v26_1", "submit$v26_2", "submit$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$rewindDontRenderOverlaysInFreecam(CallbackInfo var0) {
      if (com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.COIHROHOCORIHCOHRHHRHCRIIOIHRI()
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0x -> !var0x.RIIROCOHHROOIHOHHRHCOOCRIOIIIC())) {
         var0.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @Inject(
      method = {"displayItemActivation$v1_21_6"},
      at = {@At("RETURN")}
   )
   private void lunar$onDisplayItemActivation(ItemStack var1, RandomSource var2, CallbackInfo var3) {
      if (this.lunar$isTotemAnimationOverriden()) {
         this.itemActivationTicks$v1_21_6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .CCOCOHIHROHHORCOHRCIOOCOHIOHIR()
            .HCHORIRCHHRRHRHIRRHCHIIHCOOOIH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @WrapMethod(
      method = {"renderItemActivationAnimation$v1_21_6"}
   )
   private void lunar$onRenderItemActivation$v1_21_6(PoseStack var1, float var2, Operation<Void> var3) {
      if (!this.lunar$shouldSkipActivationAnimation()) {
         Runnable var4 = () -> this.minecraft$v1_21_6
               .getItemRenderer$v1_16_1()
               .renderStatic$v1_19_4(
                  this.itemActivationItem$v1_21_6,
                  ItemDisplayContext.FIXED,
                  15728880,
                  OverlayTexture.NO_OVERLAY,
                  var1,
                  this.bufferSource$v1_21_6,
                  this.minecraft$v1_21_6.level,
                  0
               );
         int var5 = this.minecraft$v1_21_6.getWindow().getWidth();
         int var6 = this.minecraft$v1_21_6.getWindow().getHeight();
         if (!this.lunar$renderTotemAnimation(var1, var5, var6, var2, var4)) {
            var3.call(new Object[]{var1, var2});
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 39
   )
   @WrapMethod(
      method = {"renderItemActivationAnimation$v1_21_9"}
   )
   private void lunar$onRenderItemActivation$v1_21_9(PoseStack var1, float var2, SubmitNodeCollector var3, Operation<Void> var4) {
      if (!this.lunar$shouldSkipActivationAnimation()) {
         Runnable var5 = () -> {
            ItemStackRenderState var3x = new ItemStackRenderState();
            this.minecraft$v1_21_6
               .getItemModelResolver$v1_21_4()
               .updateForTopItem$v1_21_9(var3x, this.itemActivationItem$v1_21_6, ItemDisplayContext.FIXED, this.minecraft$v1_21_6.level, null, 0);
            var3x.submit$v1_21_9(var1, var3, 15728880, OverlayTexture.NO_OVERLAY, 0);
         };
         int var6;
         int var7;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            WindowRenderState var8 = null;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
               var8 = this.minecraft$v1_21_6.gameRenderer.getGameRenderState$v26_1().windowRenderState;
            } else {
               var8 = this.minecraft$v1_21_6.gameRenderer.gameRenderState$v26_2().windowRenderState;
            }

            var6 = var8.width;
            var7 = var8.height;
         } else {
            var6 = this.minecraft$v1_21_6.getWindow().getWidth();
            var7 = this.minecraft$v1_21_6.getWindow().getHeight();
         }

         if (!this.lunar$renderTotemAnimation(var1, var6, var7, var2, var5)) {
            var4.call(new Object[]{var1, var2, var3});
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"renderItemActivationAnimation$v26_3"}
   )
   private void lunar$onRenderItemActivation$v26_3(PlayerRenderState var1, PoseStack var2, float var3, SubmitNodeCollector var4, Operation<Void> var5) {
      ItemActivationRenderState var6 = var1.itemActivation;
      if (!this.lunar$shouldSkipActivationAnimation$v26_3(var6)) {
         Runnable var7 = () -> var1.itemActivation.itemState.submit$v1_21_9(var2, var4, 15728880, OverlayTexture.NO_OVERLAY, 0);
         WindowRenderState var8 = this.gameRenderer$v26_3.gameRenderState$v26_2().windowRenderState;
         int var9 = var8.width;
         int var10 = var8.height;
         if (!this.lunar$renderTotemAnimation$v26_3(var6, var2, var9, var10, var3, var7)) {
            var5.call(new Object[]{var1, var2, var3, var4});
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @Unique
   private boolean lunar$shouldSkipActivationAnimation() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()
         ? true
         : this.itemActivationItem$v1_21_6 == null || this.itemActivationTicks$v1_21_6 <= 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private boolean lunar$shouldSkipActivationAnimation$v26_3(ItemActivationRenderState var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()
         ? true
         : var1 == null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @Unique
   private boolean lunar$isTotemAnimationOverriden() {
      if (this.itemActivationItem$v1_21_6 != null && this.itemActivationItem$v1_21_6.getItem() == Items.TOTEM_OF_UNDYING) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         return var1.isEnabled() && var1.CCOCOHIHROHHORCOHRCIOOCOHIOHIR().isEnabled();
      } else {
         return false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private boolean lunar$isTotemAnimationOverriden$v26_3(ItemActivationRenderState var1) {
      if (var1 != null && var1.item != null && var1.item.getItem() == Items.TOTEM_OF_UNDYING) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         return var2.isEnabled() && var2.CCOCOHIHROHHORCOHRCIOOCOHIOHIR().isEnabled();
      } else {
         return false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @Unique
   private boolean lunar$renderTotemAnimation(PoseStack var1, int var2, int var3, float var4, Runnable var5) {
      if (!this.lunar$isTotemAnimationOverriden()) {
         this.itemActivationTicks$v1_21_6 = Math.min(40, this.itemActivationTicks$v1_21_6);
         return false;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .CCOCOHIHROHHORCOHRCIOOCOHIOHIR();
         if (var6.RICHRIRHICIHOIICRRHRRHRHCHOCCI()) {
            return true;
         } else {
            int var7 = var6.HCHORIRCHHRRHRHIRRHCHIIHCOOOIH();
            int var8 = var7 - this.itemActivationTicks$v1_21_6;
            float var9 = ((float)var8 + var4) / (float)var7;
            var9 = Mth.clamp(var9, 0.0F, 1.0F);
            float var10 = var9 * var9;
            float var11 = var9 * var10;
            float var12 = 10.25F * var11 * var10 + -24.95F * var10 * var10 + 25.5F * var11 + -13.8F * var10 + 4.0F * var9;
            var12 *= (float) Math.PI;
            int var13 = var6.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var2);
            int var14 = var6.OCHCHIHOCCCCOHOCCCOHOIHICOCOCO(var3);
            boolean var15 = var6.RHRIHOOHIIHRHRHHIROHRHIHIHOCOH();
            float var16 = (float)var13 / (float)var14;
            float var17 = var15 ? this.itemActivationOffX$v1_21_6 * 0.3F * var16 : 0.0F;
            float var18 = var15 ? this.itemActivationOffY$v1_21_6 * 0.3F : 0.0F;
            CORIOICICHCORORHHHORRIROHHHIOI var19 = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.HOCRIRRHHHROHHRIORRCCIIOOHIRIO();
            float var20 = 10.0F - 9.0F * this.lunar$sin(var12);
            float var21 = var20 * 0.70020753F / (float)var19.getScaledHeight();
            float var22 = var21 * (var6.CHORRCOHCRROIOCRHRCCHRIIIHCHIR(var19.getScaledWidth() / 2) * 2.0F - (float)var19.getScaledWidth());
            float var23 = var21 * ((float)var19.getScaledHeight() - var6.RIIRCHROICOICIIOHCRRRIRRROCORI(var19.getScaledHeight() / 2) * 2.0F);
            var1.pushPose();
            var1.translate$v1_19_3(var22 + var17 * Mth.abs(this.lunar$sin(var12 * 2.0F)), var23 + var18 * Mth.abs(this.lunar$sin(var12 * 2.0F)), -var20);
            float var24 = var6.CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH(false);
            var1.scale(0.8F * var24, 0.8F * var24, 0.8F * var24);
            if (var6.RIRHOICRRHHCROIIOOHHCCCIORICOH()) {
               float var25 = var6.OHOCHIOHCCRIORIIHCRRICCHOORHIO();
               var1.mulPose$v1_21_5(Axis.YP.rotationDegrees(900.0F * this.lunar$sin(var12 * var25)));
               var1.mulPose$v1_21_5(Axis.XP.rotationDegrees(6.0F * this.lunar$cos(var9 * 8.0F * var25)));
               var1.mulPose$v1_21_5(Axis.ZP.rotationDegrees(6.0F * this.lunar$cos(var9 * 8.0F * var25)));
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
               this.minecraft$v1_21_6.gameRenderer.getLighting$v1_21_6().setupFor$v1_21_6(Entry.ITEMS_3D);
            } else {
               this.minecraft$v1_21_6.gameRenderer.lighting$v26_2().setupFor$v1_21_6(Entry.ITEMS_3D);
            }

            var5.run();
            var1.popPose();
            return true;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private boolean lunar$renderTotemAnimation$v26_3(ItemActivationRenderState var1, PoseStack var2, int var3, int var4, float var5, Runnable var6) {
      if (!this.lunar$isTotemAnimationOverriden$v26_3(var1)) {
         return false;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .CCOCOHIHROHHORCOHRCIOOCOHIOHIR();
         if (var7.RICHRIRHICIHOIICRRHRRHRHCHOCCI()) {
            return true;
         } else {
            int var8 = var7.HCHORIRCHHRRHRHIRRHCHIIHCOOOIH();
            int var9 = var8 - var1.ticks;
            float var10 = ((float)var9 + var5) / (float)var8;
            var10 = Mth.clamp(var10, 0.0F, 1.0F);
            float var11 = var10 * var10;
            float var12 = var10 * var11;
            float var13 = 10.25F * var12 * var11 + -24.95F * var11 * var11 + 25.5F * var12 + -13.8F * var11 + 4.0F * var10;
            var13 *= (float) Math.PI;
            int var14 = var7.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var3);
            int var15 = var7.OCHCHIHOCCCCOHOCCCOHOIHICOCOCO(var4);
            boolean var16 = var7.RHRIHOOHIIHRHRHHIROHRHIHIHOCOH();
            float var17 = (float)var14 / (float)var15;
            float var18 = var16 ? var1.offX * 0.3F * var17 : 0.0F;
            float var19 = var16 ? var1.offY * 0.3F : 0.0F;
            CORIOICICHCORORHHHORRIROHHHIOI var20 = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.HOCRIRRHHHROHHRIORRCCIIOOHIRIO();
            float var21 = 10.0F - 9.0F * this.lunar$sin(var13);
            float var22 = var21 * 0.70020753F / (float)var20.getScaledHeight();
            float var23 = var22 * (var7.CHORRCOHCRROIOCRHRCCHRIIIHCHIR(var20.getScaledWidth() / 2) * 2.0F - (float)var20.getScaledWidth());
            float var24 = var22 * ((float)var20.getScaledHeight() - var7.RIIRCHROICOICIIOHCRRRIRRROCORI(var20.getScaledHeight() / 2) * 2.0F);
            var2.pushPose();
            var2.translate$v1_19_3(var23 + var18 * Mth.abs(this.lunar$sin(var13 * 2.0F)), var24 + var19 * Mth.abs(this.lunar$sin(var13 * 2.0F)), -var21);
            float var25 = var7.CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH(false);
            var2.scale(0.8F * var25, 0.8F * var25, 0.8F * var25);
            if (var7.RIRHOICRRHHCROIIOOHHCCCIORICOH()) {
               float var26 = var7.OHOCHIOHCCRIORIIHCRRICCHOORHIO();
               var2.rotateDegrees$v26_3(Axis.YP, 900.0F * this.lunar$sin(var13 * var26));
               var2.rotateDegrees$v26_3(Axis.XP, 6.0F * this.lunar$cos(var10 * 8.0F * var26));
               var2.rotateDegrees$v26_3(Axis.ZP, 6.0F * this.lunar$cos(var10 * 8.0F * var26));
            }

            this.gameRenderer$v26_3.lighting$v26_2().setupFor$v1_21_6(Entry.ITEMS_3D);
            var6.run();
            var2.popPose();
            return true;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   private float lunar$sin(float var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? Mth.sin$v1_21_11((double)var1) : Mth.sin$v1_16_1(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   private float lunar$cos(float var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? Mth.cos$v1_21_11((double)var1) : Mth.cos$v1_16_1(var1);
   }
}
