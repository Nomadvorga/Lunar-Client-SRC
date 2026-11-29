package com.moonsworth.lunar.modern.optifine.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Random;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.optifine.render.RenderEnv;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ModelBlockRenderer.class})
public class OHOICORIHCIHIRCCHHCIRHIIICOOIH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @Inject(
      method = {"tesselateWithAO$v1_16_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void apollo$tesselateWithAO$v1_16_5(
      BlockAndTintGetter var1,
      BakedModel var2,
      BlockState var3,
      BlockPos var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      Random var8,
      long var9,
      int var11,
      CallbackInfoReturnable<Boolean> var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var13.isEnabled()
         && var13.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
         && !var13.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
            .contains((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock())) {
         var12.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 13
   )
   @Inject(
      method = {"tesselateWithAO$v1_19_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void apollo$tesselateWithAO$v1_19_0(
      BlockAndTintGetter var1,
      BakedModel var2,
      BlockState var3,
      BlockPos var4,
      PoseStack var5,
      VertexConsumer var6,
      boolean var7,
      RandomSource var8,
      long var9,
      int var11,
      CallbackInfo var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var13.isEnabled()
         && var13.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
         && !var13.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
            .contains((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getBlock())) {
         var12.cancel();
      }
   }

   @Inject(
      method = {"renderQuadsFlat"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void apollo$renderQuadsFlat(
      BlockAndTintGetter var1,
      BlockState var2,
      BlockPos var3,
      int var4,
      int var5,
      boolean var6,
      PoseStack var7,
      VertexConsumer var8,
      List<BakedQuad> var9,
      RenderEnv var10,
      CallbackInfo var11
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var12.isEnabled()
         && var12.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
         && !var12.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
            .contains((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.getBlock())) {
         var11.cancel();
      }
   }
}
