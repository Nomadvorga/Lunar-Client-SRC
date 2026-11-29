package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC;

import net.minecraft.client.renderer.ShaderInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8,
   max = 25
)
@Mixin({ShaderInstance.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public int programId;
   @Unique
   private Boolean lunar$bypassOptifineShaders;

   @Inject(
      method = {"apply"},
      at = {@At("HEAD")}
   )
   private void lunar$bypassOptifineShaders(CallbackInfo var1) {
      if (this.lunar$bypassOptifineShaders == null) {
         if (this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
            )
          {
            this.lunar$bypassOptifineShaders = var2.lunar$isCustomInjectProgram()
               && com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR().isPresent();
         } else {
            this.lunar$bypassOptifineShaders = false;
         }
      }

      if (this.lunar$bypassOptifineShaders) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
            .ifPresent(var0 -> var0.getShaders().CRIOROCIIHIOIHICRIOHIRHICRORHC());
      }
   }

   @Inject(
      method = {"clear"},
      at = {@At("HEAD")}
   )
   private void lunar$bypassOptifineShadersClear(CallbackInfo var1) {
      if (this.lunar$bypassOptifineShaders != null && this.lunar$bypassOptifineShaders) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
            .ifPresent(var0 -> var0.getShaders().RRHCOHHHIHHIIRIICOOOCIHCOIHCRI());
      }
   }
}
