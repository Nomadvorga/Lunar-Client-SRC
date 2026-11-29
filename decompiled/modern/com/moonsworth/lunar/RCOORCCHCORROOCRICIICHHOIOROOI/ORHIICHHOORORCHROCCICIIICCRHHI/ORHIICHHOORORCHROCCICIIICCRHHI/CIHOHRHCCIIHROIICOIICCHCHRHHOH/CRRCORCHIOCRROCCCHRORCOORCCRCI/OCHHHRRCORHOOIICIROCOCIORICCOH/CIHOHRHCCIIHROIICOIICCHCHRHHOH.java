package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.limb.ArmorPiece;
import com.lunarclient.apollo.module.limb.LimbModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.model.EntityModel_v1_21_2;
import net.minecraft.client.model.HumanoidModel_v1_21_2;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer_v1_21_2;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({HumanoidArmorLayer_v1_21_2.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH<S extends HumanoidRenderState, M extends EntityModel_v1_21_2<S>, A extends EntityModel_v1_21_2<S>> {
   @Final
   @Shadow
   public EquipmentLayerRenderer equipmentRenderer;
   @Unique
   private static final int lunar$RED_OVERLAY = OverlayTexture.pack(0, 3);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer_v1_21_2;renderArmorPiece$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;ILnet/minecraft/client/model/HumanoidModel_v1_21_2;)V"
      )}
   )
   private void lunar$wrapArmorRender$v1_21_2(
      HumanoidArmorLayer_v1_21_2<?, ?, ?> var1,
      PoseStack var2,
      MultiBufferSource var3,
      ItemStack var4,
      EquipmentSlot var5,
      int var6,
      HumanoidModel_v1_21_2 var7,
      Operation<Void> var8,
      @Local(argsOnly = true) S var9
   ) {
      if (!(
         var9 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var10
      )) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IORIHICHCIOCHRIOOCCIRHRCHRICOI();
         boolean var12 = (var10.bridge$getHurtTime() > 0 || var10.bridge$getDeathTime() > 0.0F)
            && var11.isEnabled()
            && (Boolean)var11.RHCCHHIRCRHORHCRHROHRIOOIRHORO().get();
         if (var12) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.equipmentRenderer)
               .bridge$setNextOverlayTexture(lunar$RED_OVERLAY);
         }

         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
         if (var12) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.equipmentRenderer)
               .bridge$setNextOverlayTexture(-1);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer_v1_21_2;renderArmorPiece$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V"
      )}
   )
   private void lunar$wrapArmorRender$v1_21_9(
      HumanoidArmorLayer_v1_21_2 var1, PoseStack var2, SubmitNodeCollector var3, ItemStack var4, EquipmentSlot var5, int var6, S var7, Operation<Void> var8
   ) {
      if (!(
         var7 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var9
      )) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IORIHICHCIOCHRIOOCCIRHRCHRICOI();
         boolean var11 = (var9.bridge$getHurtTime() > 0 || var9.bridge$getDeathTime() > 0.0F)
            && var10.isEnabled()
            && (Boolean)var10.RHCCHHIRCRHORHCRHROHRIOOIRHORO().get();
         if (var11) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.equipmentRenderer)
               .bridge$setNextOverlayTexture(lunar$RED_OVERLAY);
         }

         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
         if (var11) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.equipmentRenderer)
               .bridge$setNextOverlayTexture(-1);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapWithCondition(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer_v1_21_2;renderArmorPiece$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;ILnet/minecraft/client/model/HumanoidModel_v1_21_2;)V"
      )}
   )
   private boolean lunar$hideArmor$v1_21_2(
      HumanoidArmorLayer_v1_21_2<?, ?, ?> var1,
      PoseStack var2,
      MultiBufferSource var3,
      ItemStack var4,
      EquipmentSlot var5,
      int var6,
      HumanoidModel_v1_21_2 var7,
      @Local(argsOnly = true) S var8
   ) {
      return this.lunar$hideArmor(var5, (S)var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapWithCondition(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer_v1_21_2;renderArmorPiece$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V"
      )}
   )
   private boolean lunar$hideArmor$v1_21_9(
      HumanoidArmorLayer_v1_21_2 var1, PoseStack var2, SubmitNodeCollector var3, ItemStack var4, EquipmentSlot var5, int var6, S var7
   ) {
      return this.lunar$hideArmor(var5, (S)var7);
   }

   @Unique
   private boolean lunar$hideArmor(EquipmentSlot var1, S var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI() == null) {
         return true;
      } else {
         if (var2 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3) {
            Optional var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(LimbModule.class);
            UUID var5 = var3.bridge$getUniqueID();
            if (var4.isPresent()) {
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = (OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var4.get();
               Set var7 = (Set)var6.RHRHROHCOHHOHRIHOOCIHHIOCCCCCR().get(var5);
               if (var7 != null) {
                  if (var1 == EquipmentSlot.HEAD && var7.contains(ArmorPiece.HELMET)) {
                     return false;
                  }

                  if (var1 == EquipmentSlot.CHEST && var7.contains(ArmorPiece.CHESTPLATE)) {
                     return false;
                  }

                  if (var1 == EquipmentSlot.LEGS && var7.contains(ArmorPiece.LEGGINGS)) {
                     return false;
                  }

                  if (var1 == EquipmentSlot.FEET && var7.contains(ArmorPiece.BOOTS)) {
                     return false;
                  }
               }
            }

            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
            if (var1 == EquipmentSlot.HEAD
               && var8.ORHIICHHOORORCHROCCICIIICCRHHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var2
               )) {
               return false;
            }

            if (var1 == EquipmentSlot.CHEST
               && var8.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var2
               )) {
               return false;
            }

            if (var1 == EquipmentSlot.LEGS
               && var8.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var2
               )) {
               return false;
            }

            if (var1 == EquipmentSlot.FEET
               && var8.RCOORCCHCORROOCRICIICHHOIOROOI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var2
               )) {
               return false;
            }
         }

         return true;
      }
   }
}
