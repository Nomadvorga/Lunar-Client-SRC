package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.optifine.render.RenderEnv;
import net.optifine.util.BlockUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BlockUtils.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Inject(
      method = {"shouldSideBeRendered"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void apollo$shouldDrawSide(
      BlockState var0, BlockGetter var1, BlockPos var2, Direction var3, RenderEnv var4, CallbackInfoReturnable<Boolean> var5
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var6.isEnabled() && var6.IIOOORORRCHOCCIHHHOCIIIHHIICRR()) {
         var5.setReturnValue(true);
      }
   }

   @Inject(
      method = {"shouldSideBeRenderedCached"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void apollo$shouldDrawSideCached(
      BlockState var0, BlockGetter var1, BlockPos var2, Direction var3, RenderEnv var4, BlockState var5, BlockPos var6, CallbackInfoReturnable<Boolean> var7
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var8.isEnabled() && var8.IIOOORORRCHOCCIHHHOCIIIHHIICRR()) {
         var7.setReturnValue(true);
      }
   }

   @Inject(
      method = {"isFullCube"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void apollo$isFullCube(BlockState var0, BlockGetter var1, BlockPos var2, CallbackInfoReturnable<Boolean> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var4.isEnabled() && var4.IIOOORORRCHOCCIHHHOCIIIHHIICRR()) {
         var3.setReturnValue(true);
      }
   }
}
