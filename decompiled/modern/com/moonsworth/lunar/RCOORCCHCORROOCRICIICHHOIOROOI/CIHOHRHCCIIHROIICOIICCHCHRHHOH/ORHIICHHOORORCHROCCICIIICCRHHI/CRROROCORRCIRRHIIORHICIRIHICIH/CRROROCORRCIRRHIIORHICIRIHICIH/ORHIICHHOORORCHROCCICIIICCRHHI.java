package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.mojang.blaze3d.opengl.GlProgram;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.client.renderer.PostPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({PostPass.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract EffectInstance getEffect$v1_16_1();

   @Shadow
   public abstract GlProgram getShader$v1_21_2();

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR bridge$getShaderUniforms() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         return (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
            ? (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.getShader$v1_21_2()
            : (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.getEffect$v1_16_1();
      }
   }
}
