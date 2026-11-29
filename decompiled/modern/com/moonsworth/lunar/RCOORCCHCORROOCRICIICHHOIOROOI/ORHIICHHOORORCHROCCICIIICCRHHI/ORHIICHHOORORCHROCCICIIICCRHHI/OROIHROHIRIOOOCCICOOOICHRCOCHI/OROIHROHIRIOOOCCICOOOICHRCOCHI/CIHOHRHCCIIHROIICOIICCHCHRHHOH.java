package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Set;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin(
   targets = {"com.mojang.blaze3d.opengl.GlRenderPass"}
)
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Mutable
   @Shadow
   @Final
   public Set<String> dirtyUniforms;
   @Mutable
   @Shadow
   @Final
   public Set<String> dirtySamplers$v1_21_5;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void lunar$useReusableDirtySets(CallbackInfo var1) {
      this.dirtyUniforms = new ObjectOpenHashSet();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 29) {
         this.dirtySamplers$v1_21_5 = new ObjectOpenHashSet();
      }
   }
}
