package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.layers.SheepFurLayer;
import net.minecraft.world.entity.animal.sheep.Sheep;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({SheepFurLayer.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Redirect(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/sheep/Sheep;FFFFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/animal/sheep/Sheep;hasCustomName()Z"
      )}
   )
   private boolean apollo$shouldMakeSheepRainbow_1(Sheep var1, @Share("sheep") LocalRef<Sheep> var2) {
      var2.set(var1);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
            .filter(var1x -> ((OCHHHRRCORHOOIICIROCOCIORICCOH)var1x).OCHHHRRCORHOOIICIROCOCIORICCOH(var1.getUUID()))
            .isPresent()
         || var1.hasCustomName();
   }

   @Redirect(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/sheep/Sheep;FFFFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/String;equals(Ljava/lang/Object;)Z"
      )}
   )
   private boolean apollo$shouldMakeSheepRainbow(String var1, Object var2, @Share("sheep") LocalRef<Sheep> var3) {
      Sheep var4 = (Sheep)var3.get();
      return var4 == null
         ? var1.equals(var2)
         : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
               .filter(var1x -> ((OCHHHRRCORHOOIICIROCOCIORICCOH)var1x).OCHHHRRCORHOOIICIROCOCIORICCOH(var4.getUUID()))
               .isPresent()
            || var1.equals(var2);
   }
}
