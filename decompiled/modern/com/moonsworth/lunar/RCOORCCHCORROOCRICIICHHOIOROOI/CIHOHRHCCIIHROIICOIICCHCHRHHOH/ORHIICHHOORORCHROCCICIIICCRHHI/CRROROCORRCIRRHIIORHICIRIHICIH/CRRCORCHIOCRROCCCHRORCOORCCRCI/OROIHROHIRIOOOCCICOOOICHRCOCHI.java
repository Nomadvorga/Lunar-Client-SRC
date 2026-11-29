package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({CuboidItemModelWrapper.class})
public interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Invoker("hasSpecialAnimatedTexture")
   static boolean bridge$hasSpecialAnimatedTexture(ItemStack var0) {
      throw new AssertionError();
   }
}
