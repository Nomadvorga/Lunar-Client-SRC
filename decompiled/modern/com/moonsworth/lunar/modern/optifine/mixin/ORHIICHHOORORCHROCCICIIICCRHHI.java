package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Block.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"shouldRenderFace$v1_16_5"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void apollo$shouldRenderFace$v1_16_5(BlockState var0, BlockGetter var1, BlockPos var2, Direction var3, CallbackInfoReturnable<Boolean> var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var5.isEnabled() && var5.IIOOORORRCHOCCIHHHOCIIIHHIICRR()) {
         var4.setReturnValue(var5.IIRHRIOCCOHHROICIHOCRHCRRHIHIH().contains(var0.getBlock()));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 9
   )
   @Inject(
      method = {"shouldRenderFace$v1_17_1"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void apollo$shouldRenderFace$v1_17_1(
      BlockState var0, BlockGetter var1, BlockPos var2, Direction var3, BlockPos var4, CallbackInfoReturnable<Boolean> var5
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var6.isEnabled() && var6.IIOOORORRCHOCCIHHHOCIIIHHIICRR()) {
         var5.setReturnValue(var6.IIRHRIOCCOHHROICIHOCRHCRRHIHIH().contains(var0.getBlock()));
      }
   }
}
