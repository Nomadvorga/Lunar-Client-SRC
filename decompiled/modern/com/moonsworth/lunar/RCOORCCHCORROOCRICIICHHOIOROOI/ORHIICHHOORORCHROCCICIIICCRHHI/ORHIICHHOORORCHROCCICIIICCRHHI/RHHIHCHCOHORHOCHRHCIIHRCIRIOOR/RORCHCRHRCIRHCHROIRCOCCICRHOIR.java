package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.ArmedModel_v1_16_1;
import net.minecraft.client.model.EntityModel_v1_21_2;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer_v1_16_1;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({ItemInHandLayer_v1_16_1.class})
public class RORCHCRHRCIRHCHROIRCOCCICRHOIR<S extends AvatarRenderState, M extends EntityModel_v1_21_2<S> & ArmedModel_v1_16_1 & HeadedModel> {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 15
   )
   @Inject(
      method = {"renderArmWithItem$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$geckolibCancelItemRendering$v1_16_1(
      LivingEntity var1, ItemStack var2, TransformType var3, HumanoidArm var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
         )
       {
         boolean var9 = com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var2
         );
         if (var9) {
            var8.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Inject(
      method = {"renderArmWithItem$v1_19_4"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$geckolibCancelItemRendering$v1_19_4(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, HumanoidArm var4, PoseStack var5, MultiBufferSource var6, int var7, CallbackInfo var8
   ) {
      if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
         )
       {
         boolean var9 = com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var2
         );
         if (var9) {
            var8.cancel();
         }
      }
   }
}
