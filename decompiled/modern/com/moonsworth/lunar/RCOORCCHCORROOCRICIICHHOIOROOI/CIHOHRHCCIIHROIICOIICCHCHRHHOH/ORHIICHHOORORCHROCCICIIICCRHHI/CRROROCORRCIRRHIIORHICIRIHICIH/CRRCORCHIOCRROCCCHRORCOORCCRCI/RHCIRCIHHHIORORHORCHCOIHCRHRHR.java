package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.client.renderer.item.BlockModelWrapper;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28,
   max = 35
)
@Mixin({BlockModelWrapper.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("hasSpecialAnimatedTexture")
   static boolean bridge$hasSpecialAnimatedTexture(ItemStack var0) {
      throw new AssertionError();
   }
}
