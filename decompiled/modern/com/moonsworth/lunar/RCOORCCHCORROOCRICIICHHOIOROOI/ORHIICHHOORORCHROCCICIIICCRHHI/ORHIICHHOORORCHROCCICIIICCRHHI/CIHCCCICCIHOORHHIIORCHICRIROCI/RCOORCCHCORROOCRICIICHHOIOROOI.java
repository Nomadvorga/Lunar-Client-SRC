package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import net.minecraft.client.model.object.skull.SkullModel;
import net.minecraft.client.renderer.blockentity.SkullBlockRenderer_v1_16_1;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.block.SkullBlock.Type;
import net.minecraft.world.level.block.SkullBlock.Types;
import net.minecraft.world.level.block.entity.SkullBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 7
)
@Mixin({SkullBlockRenderer_v1_16_1.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Final
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   public static Map<Object, SkullModel> MODEL_BY_TYPE;

   @ModifyVariable(
      method = {"render(Lnet/minecraft/world/level/block/entity/SkullBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V"},
      at = {@At("HEAD")}
   )
   private SkullBlockEntity lunar$prepareSkullRendering(SkullBlockEntity var1) {
      GameProfile var2 = null;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ResolvableProfile var3 = var1.getOwnerProfile$v1_20_5();
         if (var3 != null) {
            var2 = var3.gameProfile$v1_20_5();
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
      method = {"getRenderType"},
      at = {@At("HEAD")}
   )
   private static void lunar$captureGameProfile$v1_16_5(Type var0, GameProfile var1, CallbackInfoReturnable<RenderType> var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.setGameProfile(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
      );
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         MODEL_BY_TYPE.put(
            Types.PLAYER,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.create(
               MODEL_BY_TYPE.get(Types.PLAYER)
            )
         );
      }
   }
}
