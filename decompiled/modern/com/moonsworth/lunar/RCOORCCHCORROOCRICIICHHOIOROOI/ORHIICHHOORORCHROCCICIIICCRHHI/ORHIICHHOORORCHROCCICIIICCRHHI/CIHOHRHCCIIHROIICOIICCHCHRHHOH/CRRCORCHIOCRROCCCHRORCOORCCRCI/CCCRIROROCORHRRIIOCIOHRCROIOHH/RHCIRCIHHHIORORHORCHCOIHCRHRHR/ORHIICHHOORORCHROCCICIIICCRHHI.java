package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.limb.BodyPart;
import com.lunarclient.apollo.module.limb.LimbModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer_v1_21_2;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 27
)
@Mixin({ItemInHandLayer_v1_21_2.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI<S extends LivingEntityRenderState> {
   @Inject(
      method = {"renderArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"
      )},
      cancellable = true
   )
   private void apollo$hideHeldItem(
      S var1, BakedModel var2, ItemStack var3, ItemDisplayContext var4, HumanoidArm var5, PoseStack var6, MultiBufferSource var7, int var8, CallbackInfo var9
   ) {
      if (var1 instanceof AvatarRenderState var10) {
         BodyPart var11 = var5 == HumanoidArm.RIGHT ? BodyPart.RIGHT_ARM : BodyPart.LEFT_ARM;
         if (this.apollo$shouldHideItem(
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var10)
               .bridge$getUniqueID(),
            var11
         )) {
            var9.cancel();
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

   @ModifyExpressionValue(
      method = {"renderArmWithItem(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/entity/HumanoidArm;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/texture/OverlayTexture;NO_OVERLAY:I"
      )}
   )
   private int lunar$colorHeldItem(int var1, @Local(argsOnly = true) S var2) {
      int var3 = IHCOHCICCORIIRCIRIORIICICHOIRC.RROHRHCCHOHRRRCIOHHIICIRHRICCC(var1, var2.hasRedOverlay);
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRCOCROCRCHIRRCOOOOCCIORRHRRHR(
         var3 != var1
      );
      return var3;
   }

   @Inject(
      method = {"renderArmWithItem(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/entity/HumanoidArm;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At("RETURN")}
   )
   private void lunar$stopColoringHeldItem(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRCOCROCRCHIRRCOOOOCCIORRHRRHR(
         false
      );
   }

   @Inject(
      method = {"renderArmWithItem"},
      at = {@At("HEAD")}
   )
   private void lunar$trackShieldHolder(
      S var1, BakedModel var2, ItemStack var3, ItemDisplayContext var4, HumanoidArm var5, PoseStack var6, MultiBufferSource var7, int var8, CallbackInfo var9
   ) {
      UUID var10 = var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var11
         ? var11.bridge$getUniqueID()
         : null;
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH()
         .IHORCHICRROCRHOIHCOIRHCIHIHCII(var10);
   }

   @Inject(
      method = {"renderArmWithItem"},
      at = {@At("RETURN")}
   )
   private void lunar$clearShieldHolder(
      S var1, BakedModel var2, ItemStack var3, ItemDisplayContext var4, HumanoidArm var5, PoseStack var6, MultiBufferSource var7, int var8, CallbackInfo var9
   ) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH()
         .IHORCHICRROCRHOIHCOIRHCIHIHCII(null);
   }

   @Inject(
      method = {"renderArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$onRender(
      S var1, BakedModel var2, ItemStack var3, ItemDisplayContext var4, HumanoidArm var5, PoseStack var6, MultiBufferSource var7, int var8, CallbackInfo var9
   ) {
      ClientLevel var10 = Minecraft.getInstance().level;
      if (var10 != null
         && var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var11
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.class,
               () -> {
                  if (var10.getEntity(var11.bridge$getEntityId()) instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var5x
                     )
                   {
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                        .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var6
                        )
                        .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                     return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                        var5x,
                        (IROORICIORORHHCIRCHOCRHIOOCHHR)var3,
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var4.getId()],
                        var7x
                     );
                  } else {
                     return null;
                  }
               }
            );
      }
   }
}
