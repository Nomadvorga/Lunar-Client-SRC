package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.lunarclient.apollo.module.limb.BodyPart;
import com.lunarclient.apollo.module.limb.LimbModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer_v1_16_1;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({ItemInHandLayer_v1_16_1.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"
      )},
      cancellable = true
   )
   private void apollo$hideHeldItem$v1_16_1(
      LivingEntity var1, ItemStack var2, TransformType var3, HumanoidArm var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      if (var1 instanceof AbstractClientPlayer) {
         BodyPart var9 = var4 == HumanoidArm.RIGHT ? BodyPart.RIGHT_ARM : BodyPart.LEFT_ARM;
         if (this.apollo$shouldHideItem(var1.getUUID(), var9)) {
            var8.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @Inject(
      method = {"renderArmWithItem$v1_19_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"
      )},
      cancellable = true
   )
   private void apollo$hideHeldItem$v1_19_4(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, HumanoidArm var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      if (var1 instanceof AbstractClientPlayer) {
         BodyPart var9 = var4 == HumanoidArm.RIGHT ? BodyPart.RIGHT_ARM : BodyPart.LEFT_ARM;
         if (this.apollo$shouldHideItem(var1.getUUID(), var9)) {
            var8.cancel();
         }
      }
   }

   @Unique
   private boolean apollo$shouldHideItem(UUID var1, BodyPart var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(LimbModule.class)
         .map(var1x -> (Set)((OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var1x).IORIHORIHOCICIRRIHCOROIRICOHCH().get(var1))
         .filter(var1x -> var1x != null && var1x.contains(var2))
         .isPresent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$trackShieldHolder$v1_16_1(
      LivingEntity var1, ItemStack var2, TransformType var3, HumanoidArm var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      this.lunar$trackShieldHolder(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @Inject(
      method = {"renderArmWithItem$v1_19_4"},
      at = {@At("HEAD")}
   )
   private void lunar$trackShieldHolder$v1_19_4(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, HumanoidArm var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      this.lunar$trackShieldHolder(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$clearShieldHolder$v1_16_1(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH()
         .IHORCHICRROCRHOIHCOIRHCIHIHCII(null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @Inject(
      method = {"renderArmWithItem$v1_19_4"},
      at = {@At("RETURN")}
   )
   private void lunar$clearShieldHolder$v1_19_4(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH()
         .IHORCHICRROCRHOIHCOIRHCIHIHCII(null);
   }

   @Unique
   private void lunar$trackShieldHolder(LivingEntity var1) {
      UUID var2 = var1 instanceof Player var3 ? var3.getUUID() : null;
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH()
         .IHORCHICRROCRHOIHCOIRHCIHIHCII(var2);
   }
}
