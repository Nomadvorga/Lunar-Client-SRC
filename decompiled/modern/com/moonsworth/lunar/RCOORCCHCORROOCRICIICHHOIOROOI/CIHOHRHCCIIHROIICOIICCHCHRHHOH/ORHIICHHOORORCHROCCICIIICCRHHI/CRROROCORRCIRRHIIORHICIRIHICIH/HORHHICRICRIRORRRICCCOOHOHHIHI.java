package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import net.minecraft.client.renderer.RenderStateShard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 34
)
@Mixin({RenderStateShard.class})
public interface HORHHICRICRIRORRRICCCOOHOHHIHI {
   @Mutable
   @Accessor("setupState")
   void bridge$setSetupState(Runnable var1);

   @Mutable
   @Accessor("clearState")
   void bridge$setClearState(Runnable var1);

   @Invoker("setupGlintTexturing")
   static void bridge$setupGlintTexturing(float var0) {
      throw new AssertionError();
   }
}
