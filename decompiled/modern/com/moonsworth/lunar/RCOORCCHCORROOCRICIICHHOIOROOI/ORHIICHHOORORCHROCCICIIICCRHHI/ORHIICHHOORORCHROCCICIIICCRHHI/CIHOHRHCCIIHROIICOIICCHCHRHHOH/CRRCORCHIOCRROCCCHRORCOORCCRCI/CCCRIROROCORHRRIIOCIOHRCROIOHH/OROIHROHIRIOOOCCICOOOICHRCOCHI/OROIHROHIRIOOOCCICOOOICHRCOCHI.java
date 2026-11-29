package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.List;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({AvatarRenderState.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Unique
   private List<com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR> lunar$renderSubmits$v1_21_2 = List.of();
   @Unique
   private float lunar$partialTick$v1_21_2;

   @Override
   public List<com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR> lunar$getRenderSubmits$v1_21_2() {
      return this.lunar$renderSubmits$v1_21_2;
   }

   @Override
   public void lunar$setRenderSubmits$v1_21_2(List<com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1) {
      this.lunar$renderSubmits$v1_21_2 = List.copyOf(var1);
   }

   @Override
   public float lunar$getPartialTick$v1_21_2() {
      return this.lunar$partialTick$v1_21_2;
   }

   @Override
   public void lunar$setPartialTick$v1_21_2(float var1) {
      this.lunar$partialTick$v1_21_2 = var1;
   }
}
