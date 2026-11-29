package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 39
)
@Mixin({ItemInHandRenderer.class})
public abstract class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public ItemStack mainHandItem;
   @Shadow
   public ItemStack offHandItem;
   @Unique
   private int lunar$previousSlot;
   @Unique
   private Item lunar$previousItem;

   @Shadow
   public abstract void applyItemArmAttackTransform(PoseStack var1, HumanoidArm var2, float var3);

   @Inject(
      method = {"renderHandsWithItems$v1_16_1", "renderHandsWithItems$v1_21_9", "submitHandsWithItems$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderFirstPersonHandsEvent(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIICOCHROOOORCCICIOIOHIOCCROHR::new
         );
      if (var2 != null && var2.isCancelled()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Redirect(
      method = {"renderHandsWithItems$v1_21_9(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V", "submitHandsWithItems$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;lerp(FFF)F",
         ordinal = 2
      )}
   )
   public float impl$lerp$v1_21_9(float var1, float var2, float var3) {
      return this.lunar$lerp(var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Redirect(
      method = {"renderHandsWithItems$v1_16_1(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;lerp(FFF)F",
         ordinal = 2
      )}
   )
   public float impl$lerp$v1_16_1(float var1, float var2, float var3) {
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

   @WrapOperation(
      method = {"renderHandsWithItems$v1_16_1(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/player/LocalPlayer;I)V", "renderHandsWithItems$v1_21_9(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V", "submitHandsWithItems$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getAttackAnim$v1_16_1(F)F"
      )}
   )
   private float lunar$filterUseSwing$v1_16_1(LocalPlayer var1, float var2, Operation<Float> var3) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .CHHRCCCIRCIRIIHOIIICCCHRHCOHOR((Float)var3.call(new Object[]{var1, var2}));
   }

   @WrapOperation(
      method = {"renderArmWithItem$v1_16_1", "renderArmWithItem$v1_21_9", "submitArmWithItem$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;isUsingItem()Z",
         ordinal = 1
      )}
   )
   private boolean lunar$legacyServerSwordBlock$v1_16_1(AbstractClientPlayer var1, Operation<Boolean> var2, @Local(argsOnly = true) InteractionHand var3) {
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
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale$v1_21_11(F)F"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getAttackStrengthScale(F)F"
      )}
   )
   private float lunar$legacySwingHook(LocalPlayer var1, float var2, Operation<Float> var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.minecraft
         .player
         .getItemInHand(InteractionHand.MAIN_HAND);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .COIIHHICRRRHRRCHHOIIORHHICIOOO(var4)
         ? 1.0F
         : (Float)var3.call(new Object[]{var1, var2});
   }

   @Inject(
      method = {"itemUsed"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelReEquip(InteractionHand var1, CallbackInfo var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.minecraft
         .player
         .getItemInHand(var1);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .IHICIIIIHOCIORORIHRRHCIRCCRHOR()
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .IIHCRRRORCCHCOCRHOIHICRHROHRHO(var3)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void lunar$cancelReEquipUpdate(CallbackInfo var1) {
      ItemStack var2 = this.minecraft.player.getMainHandItem();
      ItemStack var3 = this.minecraft.player.getOffhandItem();
      boolean var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
         .RIHHHOORHORRCIOHCIRHOHORHIORRO()
         .IHICIIIIHOCIORORIHRRHCIRCCRHOR();
      int var5 = this.minecraft.player.inventory.selected;
      if (var4 && var5 == this.lunar$previousSlot) {
         this.mainHandItem = var2;
      }

      this.lunar$previousSlot = var5;
      if (var4 && var3 != null && var3.getItem() == this.lunar$previousItem) {
         this.offHandItem = var3;
      }

      this.lunar$previousItem = var3 == null ? null : var3.getItem();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @WrapOperation(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(DDD)V",
         ordinal = 1
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/player/AbstractClientPlayer;isAutoSpinAttack()Z"
         )
      )}
   )
   private void lunar$cancelAttackTransform$1_16_1(PoseStack var1, double var2, double var4, double var6, Operation<Void> var8) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
         .HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(false)) {
         var8.call(new Object[]{var1, var2, var4, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 27
   )
   @WrapOperation(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V",
         ordinal = 1
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/player/AbstractClientPlayer;isAutoSpinAttack()Z"
         )
      )}
   )
   private void lunar$cancelAttackTransform$1_19_3(PoseStack var1, float var2, float var3, float var4, Operation<Void> var5) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
         .HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(false)) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28
   )
   @WrapOperation(
      method = {"swingArm$v1_21_4", "swingArm$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V"
      )}
   )
   private void lunar$cancelAttackTransform$v1_21_4(PoseStack var1, float var2, float var3, float var4, Operation<Void> var5) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
         .HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(false)) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   @WrapOperation(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;sin(F)F"
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/player/AbstractClientPlayer;isAutoSpinAttack()Z"
         )
      )}
   )
   private float lunar$scaledSwingHook$1_16_1(float var1, Operation<Float> var2, @Local(argsOnly = true) InteractionHand var3) {
      HumanoidArm var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? (HumanoidArm)this.minecraft.options.mainHand$v1_19_pre.get()
         : this.minecraft.options.mainHand$v1_16_1;
      return (Float)var2.call(new Object[]{var1}) * this.lunar$getSwingScale(var3 == InteractionHand.MAIN_HAND ? var4 : var4.getOpposite());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 34
   )
   @WrapOperation(
      method = {"swingArm$v1_21_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;sin$v1_16_1(F)F"
      )}
   )
   private float lunar$scaledSwingHook$1_21_4(float var1, Operation<Float> var2, @Local(argsOnly = true) HumanoidArm var3) {
      return (Float)var2.call(new Object[]{var1}) * this.lunar$getSwingScale(var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"swingArm$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;sin$v1_21_11(D)F"
      )}
   )
   private float lunar$scaledSwingHook$1_21_11(double var1, Operation<Float> var3, @Local(argsOnly = true) HumanoidArm var4) {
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
            ItemStack var4;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var4 = this.minecraft.player.getItemHeldByArm$v1_21_2(var1);
            } else {
               var4 = this.minecraft.player.getMainArm() == var1 ? this.minecraft.player.getMainHandItem() : this.minecraft.player.getOffhandItem();
            }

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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V",
         shift = Shift.AFTER
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;getUseAnimation()Lnet/minecraft/world/item/ItemUseAnimation;"
         ),
         to = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/player/AbstractClientPlayer;isAutoSpinAttack()Z"
         )
      )}
   )
   private void lunar$blockAnimationHook$v1_16_1(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      MultiBufferSource var9,
      int var10,
      CallbackInfo var11
   ) {
      if (var4 == InteractionHand.MAIN_HAND
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.minecraft
                  .player
                  .getMainHandItem(),
               false
            )) {
         HumanoidArm var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
            ? (HumanoidArm)this.minecraft.options.mainHand$v1_19_pre().get()
            : this.minecraft.options.mainHand$v1_16_1;
         this.applyItemArmAttackTransform(var8, var12, var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"renderArmWithItem$v1_21_9", "submitArmWithItem$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V",
         shift = Shift.AFTER
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyEatTransform$v1_21_0(Lcom/mojang/blaze3d/vertex/PoseStack;FLnet/minecraft/world/entity/HumanoidArm;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/player/Player;)V"
         ),
         to = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"
         )
      )}
   )
   private void lunar$blockAnimationHook$v1_21_9$drink(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      if (var4 == InteractionHand.MAIN_HAND
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var6, false
            )) {
         this.applyItemArmAttackTransform(var8, (HumanoidArm)this.minecraft.options.mainHand$v1_19_pre().get(), var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapOperation(
      method = {"renderArmWithItem$v1_21_9", "submitArmWithItem$v26_2"},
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
   private void lunar$blockAnimationHook$v1_21_9$bow(
      PoseStack var1,
      float var2,
      float var3,
      float var4,
      Operation<Void> var5,
      @Local(argsOnly = true) InteractionHand var6,
      @Local(argsOnly = true,ordinal = 2) float var7,
      @Local(argsOnly = true) ItemStack var8,
      @Local(argsOnly = true) PoseStack var9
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

   @Inject(
      method = {"applyEatTransform$v1_16_1", "applyEatTransform$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$modifyEatTransform(
      CallbackInfo var1,
      @Local(argsOnly = true) PoseStack var2,
      @Local(argsOnly = true) ItemStack var3,
      @Local(argsOnly = true) float var4,
      @Local(argsOnly = true) HumanoidArm var5
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var3;
      if (var5 == HumanoidArm.RIGHT
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var6)) {
         var1.cancel();
         float var7 = (float)this.minecraft.player.getUseItemRemainingTicks() - var4 + 1.0F;
         float var8 = 1.0F
            - var7
               / (float)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 23 ? var3.getUseDuration$v1_21_0(this.minecraft.player) : var3.getUseDuration$v1_16_1());
         float var9 = 1.0F - var8;
         var9 = var9 * var9 * var9;
         var9 = var9 * var9 * var9;
         var9 = var9 * var9 * var9;
         float var10 = 1.0F - var9;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var11 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2;
         var11.bridge$translate(0.0, Math.abs(Math.cos((double)(var7 / 4.0F * (float) Math.PI)) * 0.1F) * (double)((float)((double)var8 > 0.2 ? 1 : 0)), 0.0);
         if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .IOCRIIOCICCCCOOIHIRIHIORIHCCII()) {
            var11.bridge$translate((double)(var10 * 0.6F), (double)(-var10 * 0.5F), 0.0);
            var11.bridge$rotateDegrees(0.0F, var10 * 90.0F, 0.0F);
            var11.bridge$rotateDegrees(var10 * 10.0F, 0.0F, 0.0F);
            var11.bridge$rotateDegrees(0.0F, 0.0F, var10 * 30.0F);
         }
      }
   }

   @Inject(
      method = {"applyEatTransform$v1_16_1", "applyEatTransform$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Math;pow(DD)D"
      )},
      cancellable = true
   )
   private void lunar$rotationlessDrinkHook(CallbackInfo var1, @Local(argsOnly = true) ItemStack var2) {
      if (var2 != null
         && (var2.getUseAnimation() == ItemUseAnimation.DRINK || var2.getUseAnimation() == ItemUseAnimation.EAT)
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .IOCRIIOCICCCCOOIHIRIHIORIHCCII()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"renderPlayerArm$v1_16_1", "renderPlayerArm$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderArmPre(CallbackInfo var1, @Local(argsOnly = true) HumanoidArm var2, @Local(argsOnly = true) PoseStack var3) {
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
      method = {"renderPlayerArm$v1_16_1", "renderPlayerArm$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V",
         shift = Shift.AFTER,
         ordinal = 2
      ), @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(DDD)V",
         shift = Shift.AFTER,
         ordinal = 2
      )}
   )
   private void lunar$onRenderArmPost(CallbackInfo var1, @Local(argsOnly = true) HumanoidArm var2, @Local(argsOnly = true) PoseStack var3) {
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"renderItem$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderItem$v1_16_1(
      LivingEntity var1, ItemStack var2, TransformType var3, boolean var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      if (var1 instanceof Player var9) {
         this.lunar$onRenderHeldItem(
            var9,
            var2,
            var5,
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var3.ordinal()]
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 28
   )
   @Inject(
      method = {"renderItem$v1_19_4"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderItem$v1_19_4(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, boolean var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      if (var1 instanceof Player var9) {
         this.lunar$onRenderHeldItem(
            var9,
            var2,
            var5,
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var3.getId()]
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Inject(
      method = {"renderItem$v1_21_5"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderItem$v1_21_5(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, PoseStack var4, MultiBufferSource var5, int var6, CallbackInfo var7
   ) {
      if (var1 instanceof Player var8) {
         this.lunar$onRenderHeldItem(
            var8,
            var2,
            var4,
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var3.getId()]
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"renderItem$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderItem$v1_21_5(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, PoseStack var4, SubmitNodeCollector var5, int var6, CallbackInfo var7
   ) {
      if (var1 instanceof Player var8) {
         this.lunar$onRenderHeldItem(
            var8,
            var2,
            var4,
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var3.getId()]
         );
      }
   }

   @Unique
   private void lunar$onRenderHeldItem(
      Player var1,
      ItemStack var2,
      PoseStack var3,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var4
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var3
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var1,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var2,
                  var4,
                  var4x
               );
            }
         );
   }
}
