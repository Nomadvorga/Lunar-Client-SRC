package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.model.object.skull.SkullModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.SkullBlockRenderer_v1_17_0;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.block.SkullBlock.Type;
import net.minecraft.world.level.block.entity.SkullBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
@Mixin({SkullBlockRenderer_v1_17_0.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   @ModifyArg(
      method = {"createSkullRenderers$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "com/google/common/collect/ImmutableMap$Builder.put (Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableMap$Builder;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/world/level/block/SkullBlock$Types;PLAYER:Lnet/minecraft/world/level/block/SkullBlock$Types;"
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/world/level/block/SkullBlock$Types;ZOMBIE:Lnet/minecraft/world/level/block/SkullBlock$Types;"
         )
      )},
      require = 1,
      allow = 1,
      index = 1
   )
   private static Object lunar$wrapPlayerSkullModel(Object var0) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.create(
         (SkullModel)var0
      );
   }

   @ModifyVariable(
      method = {"render$v1_17_0(Lnet/minecraft/world/level/block/entity/SkullBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", "render$v1_21_5(Lnet/minecraft/world/level/block/entity/SkullBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/world/phys/Vec3;)V", "extractRenderState$v1_21_9(Lnet/minecraft/world/level/block/entity/SkullBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/SkullBlockRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V", "extractRenderState$v26_2(Lnet/minecraft/world/level/block/entity/SkullBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/SkullBlockRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"},
      at = {@At("HEAD")}
   )
   private SkullBlockEntity lunar$prepareSkullRendering(SkullBlockEntity var1) {
      GameProfile var2 = null;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ResolvableProfile var3 = var1.getOwnerProfile$v1_20_5();
         if (var3 != null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               var2 = var3.partialProfile$v1_21_9();
            } else {
               var2 = var3.gameProfile$v1_20_5;
            }
         }
      } else {
         var2 = var1.getOwnerProfile$v1_16_1();
      }

      if (var2 != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2
         );
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"getRenderType$v1_17_0"},
      at = {@At("HEAD")}
   )
   private static void lunar$captureGameProfile$v1_16_5(Type var0, GameProfile var1, CallbackInfoReturnable<RenderType> var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.setGameProfile(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 32
   )
   @Inject(
      method = {"getRenderType$v1_20_5"},
      at = {@At("HEAD")}
   )
   private static void lunar$captureGameProfile$v1_20_5(Type var0, ResolvableProfile var1, CallbackInfoReturnable<RenderType> var2) {
      if (var1 != null) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.setGameProfile(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.gameProfile$v1_20_5
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"resolveSkullRenderType$v1_21_9"},
      at = {@At("HEAD")}
   )
   private static void lunar$captureGameProfile$v1_21_9(Type var0, SkullBlockEntity var1, CallbackInfoReturnable<RenderType> var2) {
      ResolvableProfile var3 = var1.getOwnerProfile$v1_20_5();
      if (var3 != null) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.setGameProfile(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.partialProfile$v1_21_9()
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"resolveSkullRenderType$v1_21_11"},
      at = {@At("HEAD")}
   )
   private static void lunar$captureGameProfile$v1_21_11(
      Type var0, SkullBlockEntity var1, CallbackInfoReturnable<net.minecraft.client.renderer.rendertype.RenderType> var2
   ) {
      ResolvableProfile var3 = var1.getOwnerProfile$v1_20_5();
      if (var3 != null) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.setGameProfile(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.partialProfile$v1_21_9()
         );
      }
   }
}
