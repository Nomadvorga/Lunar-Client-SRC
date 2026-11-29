package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.layers.SheepWoolLayer_v1_21_2;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 34
)
@Mixin({SheepWoolLayer_v1_21_2.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Redirect(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/SheepRenderState;FF)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/state/SheepRenderState;customName$v1_21_2:Lnet/minecraft/network/chat/Component;",
         opcode = 180
      )}
   )
   private Component apollo$shouldMakeSheepRainbow_1(SheepRenderState var1, @Share("sheep") LocalRef<SheepRenderState> var2) {
      var2.set(var1);
      return (Component)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
            .filter(var1x -> ((OCHHHRRCORHOOIICIROCOCIORICCOH)var1x).IHHIHHCRHRRICOORHOOHRIHRHICRRH(var1.id$v1_21_2))
            .isPresent()
         ? Component.empty$v1_19_pre()
         : var1.customName$v1_21_2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Redirect(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/SheepRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/String;equals(Ljava/lang/Object;)Z"
      )}
   )
   private boolean apollo$shouldMakeSheepRainbow(String var1, Object var2, @Share("sheep") LocalRef<SheepRenderState> var3) {
      SheepRenderState var4 = (SheepRenderState)var3.get();
      return var4 == null
         ? var1.equals(var2)
         : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
               .filter(var1x -> ((OCHHHRRCORHOOIICIROCOCIORICCOH)var1x).IHHIHHCRHRRICOORHOOHRIHRHICRRH(var4.id$v1_21_2))
               .isPresent()
            || var1.equals(var2);
   }
}
