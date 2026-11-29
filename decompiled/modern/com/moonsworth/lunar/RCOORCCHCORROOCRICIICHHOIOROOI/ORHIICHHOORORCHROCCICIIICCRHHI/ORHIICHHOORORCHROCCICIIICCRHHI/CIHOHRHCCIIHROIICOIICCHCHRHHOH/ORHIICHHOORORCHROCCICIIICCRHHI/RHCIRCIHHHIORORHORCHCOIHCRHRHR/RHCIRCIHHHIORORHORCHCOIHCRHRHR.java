package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Block.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"shouldRenderFace$v1_16_1"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void apollo$shouldRenderFace$v1_16_1(BlockState var0, BlockGetter var1, BlockPos var2, Direction var3, CallbackInfoReturnable<Boolean> var4) {
      apollo$shouldRenderFace(var0, var4);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Inject(
      method = {"shouldRenderFace$v1_17_0"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void apollo$shouldRenderFace$v1_17_0(
      BlockState var0, BlockGetter var1, BlockPos var2, Direction var3, BlockPos var4, CallbackInfoReturnable<Boolean> var5
   ) {
      apollo$shouldRenderFace(var0, var5);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"shouldRenderFace$v1_21_2"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void apollo$shouldRenderFace$v1_21_2(BlockState var0, BlockState var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      apollo$shouldRenderFace(var0, var3);
   }

   @Unique
   private static void apollo$shouldRenderFace(BlockState var0, CallbackInfoReturnable<Boolean> var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var2.isEnabled() && var2.IIOOORORRCHOCCIHHHOCIIIHHIICRR()) {
         var1.setReturnValue(var2.IIRHRIOCCOHHROICIHOCRHCRRHIHIH().contains(var0.getBlock()));
      }
   }
}
