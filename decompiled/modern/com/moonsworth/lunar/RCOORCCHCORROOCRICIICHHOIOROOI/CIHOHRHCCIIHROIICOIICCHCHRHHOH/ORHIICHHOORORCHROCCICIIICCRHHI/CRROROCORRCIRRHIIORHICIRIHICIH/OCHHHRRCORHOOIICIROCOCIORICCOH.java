package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({FirstPersonHandsAndItemsRenderer.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Shadow
   @Final
   public Minecraft minecraft;

   @Shadow
   public abstract void applyItemArmAttackTransform(PoseStack var1, HumanoidArm var2, float var3);

   @Inject(
      method = {"submitHandsWithItems"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderFirstPersonHandsEvent$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR::new
         );
      if (var2 != null && var2.isCancelled()) {
         var1.cancel();
      }
   }

   @Redirect(
      method = {"submitHandsWithItems"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;lerp(FFF)F",
         ordinal = 0
      )}
   )
   public float impl$lerp$v26_3(float var1, float var2, float var3) {
      return this.lunar$lerp(var1, var2, var3);
   }

   @Unique
   private float lunar$lerp(float var1, float var2, float var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRHHIICHIHHRROHRRHCORCOHRCHCIO.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIOORHHROCCORORIRICORRHCCOOCCC();
      float var5 = Mth.lerp(var1, var2, var3);
      if (var4.isActive()
         && var4.OHRCCRCIIOOOCROOHRHHCRHIHRHCCR().get()
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FIRST
         )
       {
         float var6 = var4.isActive()
            ? (float)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getRotationYaw() - (double)var4.RCOORCHIIOIIHRICIOROHRHHCCIHHC())
            : 0.0F;
         var5 += var6 * 10.0F;
      }

      return var5;
   }

   @ModifyArg(
      method = {"submitHandsWithItems"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;submitArmWithItem(Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )},
      index = 5
   )
   private float lunar$filterUseSwing$v26_3(float var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .CHHRCCCIRCIRIIHOIIICCCHRHCOHOR(var1);
   }

   @WrapOperation(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;isUsingItem:Z",
         ordinal = 1
      )}
   )
   private boolean lunar$legacyServerSwordBlock$v26_3(
      AvatarRenderState var1, Operation<Boolean> var2, @Local(argsOnly = true,name = {"hand"}) InteractionHand var3
   ) {
      return var3 == InteractionHand.MAIN_HAND
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
               .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
               .HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(false)
         ? false
         : (Boolean)var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = {"swingArm"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V"
      )}
   )
   private void lunar$cancelAttackTransform$v26_3(PoseStack var1, float var2, float var3, float var4, Operation<Void> var5) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
         .HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(false)) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @WrapOperation(
      method = {"swingArm"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;sin$v1_21_11(D)F"
      )}
   )
   private float lunar$scaledSwingHook$1_21_11(double var1, Operation<Float> var3, @Local(argsOnly = true,name = {"arm"}) HumanoidArm var4) {
      return (Float)var3.call(new Object[]{var1}) * this.lunar$getSwingScale(var4);
   }

   @Unique
   private float lunar$getSwingScale(HumanoidArm var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRHRIOROIICIHRHHHOOHOIOICCCOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
         .RIHHHOORHORRCIOHCIRHOHORHIORRO();
      if (var2.CCIIOHCOHOIOHICCCRIHCOHIRCCCCO()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRHRIOROIICIHRHHHOOHOIOICCCOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .HHICHOIIIOIHCHOOOCRRCRIOOOHIHH();
         if (var3.isEnabled()) {
            ItemStack var4 = this.minecraft.player.getItemHeldByArm$v1_21_2(var1);
            if (var4 != null && !var4.isEmpty()) {
               return var3.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var4,
                  var1 == HumanoidArm.RIGHT
               );
            }
         }
      }

      return 1.0F;
   }

   @Inject(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V",
         shift = Shift.AFTER
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyEatTransform(Lcom/mojang/blaze3d/vertex/PoseStack;FLnet/minecraft/world/entity/HumanoidArm;FI)V"
         ),
         to = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"
         )
      )}
   )
   private void lunar$blockAnimationHook$v26_3$drink(
      PlayerRenderState var1,
      FirstPersonHandsAndItemsRenderState var2,
      float var3,
      float var4,
      InteractionHand var5,
      float var6,
      ItemStack var7,
      float var8,
      PoseStack var9,
      SubmitNodeCollector var10,
      int var11,
      CallbackInfo var12
   ) {
      if (var5 == InteractionHand.MAIN_HAND
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var7, false
            )) {
         this.applyItemArmAttackTransform(var9, (HumanoidArm)this.minecraft.options.mainHand$v1_19_pre().get(), var6);
      }
   }

   @WrapOperation(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V",
         ordinal = 0
      ), @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V",
         ordinal = 1
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"
         )
      )}
   )
   private void lunar$blockAnimationHook$v26_3$bow(
      PoseStack var1,
      float var2,
      float var3,
      float var4,
      Operation<Void> var5,
      @Local(argsOnly = true,name = {"hand"}) InteractionHand var6,
      @Local(argsOnly = true,name = {"attack"}) float var7,
      @Local(argsOnly = true,name = {"itemStack"}) ItemStack var8,
      @Local(argsOnly = true,name = {"poseStack"}) PoseStack var9
   ) {
      var5.call(new Object[]{var1, var2, var3, var4});
      if (var6 == InteractionHand.MAIN_HAND
         && (var8.getUseAnimation() == ItemUseAnimation.BOW || var8.getUseAnimation() == ItemUseAnimation.BLOCK)
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var8, false
            )) {
         this.applyItemArmAttackTransform(var9, (HumanoidArm)this.minecraft.options.mainHand$v1_19_pre().get(), var7);
      }
   }

   @WrapWithCondition(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyEatTransform(Lcom/mojang/blaze3d/vertex/PoseStack;FLnet/minecraft/world/entity/HumanoidArm;FI)V"
      )}
   )
   private boolean lunar$modifyEatTransform(
      FirstPersonHandsAndItemsRenderer var1,
      PoseStack var2,
      float var3,
      HumanoidArm var4,
      float var5,
      int var6,
      @Local(argsOnly = true,name = {"itemStack"}) ItemStack var7
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var7;
      if (var4 == HumanoidArm.RIGHT
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var8)) {
         float var9 = (float)this.minecraft.player.getUseItemRemainingTicks() - var3 + 1.0F;
         float var10 = 1.0F - var9 / (float)var7.getUseDuration$v1_21_0(this.minecraft.player);
         float var11 = 1.0F - var10;
         var11 = var11 * var11 * var11;
         var11 = var11 * var11 * var11;
         var11 = var11 * var11 * var11;
         float var12 = 1.0F - var11;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2;
         var13.bridge$translate(0.0, Math.abs(Math.cos((double)(var9 / 4.0F * (float) Math.PI)) * 0.1F) * (double)((float)((double)var10 > 0.2 ? 1 : 0)), 0.0);
         if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .IOCRIIOCICCCCOOIHIRIHIORIHCCII()) {
            var13.bridge$translate((double)(var12 * 0.6F), (double)(-var12 * 0.5F), 0.0);
            var13.bridge$rotateDegrees(0.0F, var12 * 90.0F, 0.0F);
            var13.bridge$rotateDegrees(var12 * 10.0F, 0.0F, 0.0F);
            var13.bridge$rotateDegrees(0.0F, 0.0F, var12 * 30.0F);
         }

         return false;
      } else {
         return true;
      }
   }

   @Inject(
      method = {"applyEatTransform"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Math;pow(DD)D"
      )},
      cancellable = true
   )
   private void lunar$rotationlessDrinkHook(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
         .RIHHHOORHORRCIOHCIRHOHORHIORRO()
         .IOCRIIOCICCCCOOIHIRIHIORIHCCII()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"renderPlayerArm"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderArmPre(
      CallbackInfo var1, @Local(argsOnly = true,name = {"arm"}) HumanoidArm var2, @Local(argsOnly = true,name = {"poseStack"}) PoseStack var3
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var2 == HumanoidArm.LEFT
               )
         );
      if (var4 != null) {
         var3.translate((double)var4.getXOffset(), (double)var4.getYOffset(), (double)var4.HOORIHICIOICHORRHCCHORRORICHHH());
      }
   }

   @Inject(
      method = {"renderPlayerArm"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V",
         shift = Shift.AFTER,
         ordinal = 2
      )}
   )
   private void lunar$onRenderArmPost(
      CallbackInfo var1, @Local(argsOnly = true,name = {"arm"}) HumanoidArm var2, @Local(argsOnly = true,name = {"poseStack"}) PoseStack var3
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var2 == HumanoidArm.LEFT
               )
         );
      if (var4 != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var3;
         var5.bridge$rotateDegrees(var4.COCICROICCHCIIROOCCHHCCHRHOOOO(), var4.RHHRIOOCIIICROIICCCROOIHICCOCC(), var4.HCRCCIRCHRRRCCICHOHIORCICOIORO());
         float var6 = var4.getScale();
         var5.bridge$scale(var6, var6, var6);
      }
   }

   @Inject(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"
      )}
   )
   private void lunar$onRenderItem$v26_3(
      PlayerRenderState var1,
      FirstPersonHandsAndItemsRenderState var2,
      float var3,
      float var4,
      InteractionHand var5,
      float var6,
      ItemStack var7,
      float var8,
      PoseStack var9,
      SubmitNodeCollector var10,
      int var11,
      CallbackInfo var12,
      @Local(name = {"isMainHand"}) boolean var13
   ) {
      ItemStackRenderState var14 = var13 ? var2.mainHandRenderState : var2.offHandRenderState;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var15 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var14.displayContext
         .getId()];
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var3x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var9
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI(),
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var7,
                  var15,
                  var3x
               );
            }
         );
   }
}
