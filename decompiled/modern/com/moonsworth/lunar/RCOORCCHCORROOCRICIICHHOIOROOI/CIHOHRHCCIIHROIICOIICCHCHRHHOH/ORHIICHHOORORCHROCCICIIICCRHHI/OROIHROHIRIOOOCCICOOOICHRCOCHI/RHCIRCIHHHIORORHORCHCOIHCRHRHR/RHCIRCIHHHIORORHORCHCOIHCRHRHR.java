package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin({BlockColors.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"createDefault"},
      at = {@At("TAIL")},
      locals = LocalCapture.CAPTURE_FAILSOFT
   )
   private static void impl$createDefault(CallbackInfoReturnable<BlockColors> var0, BlockColors var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         var1.register$v26_1(List.of(var0x -> -65536), new Block[]{Blocks.TRIPWIRE});
      } else {
         var1.register$v1_16_1((var0x, var1x, var2, var3) -> -65536, new Block[]{Blocks.TRIPWIRE});
      }
   }
}
