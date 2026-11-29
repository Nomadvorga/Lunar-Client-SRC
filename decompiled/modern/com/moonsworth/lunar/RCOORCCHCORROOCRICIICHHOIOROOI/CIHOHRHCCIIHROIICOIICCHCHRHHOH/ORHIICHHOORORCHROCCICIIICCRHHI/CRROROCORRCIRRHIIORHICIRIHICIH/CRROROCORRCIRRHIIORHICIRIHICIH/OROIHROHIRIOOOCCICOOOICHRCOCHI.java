package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.mojang.blaze3d.opengl.GlProgram;
import com.mojang.blaze3d.opengl.Uniform_v1_21_5;
import com.mojang.blaze3d.opengl.Uniform_v1_21_6;
import com.mojang.blaze3d.textures.GpuTexture;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin({GlProgram.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR,
   RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Final
   @Shadow
   public int programId;
   @Unique
   private boolean lunar$isCustomInjectedProgram;

   @Shadow
   @Nullable
   public abstract Uniform_v1_21_5 getUniform$v1_21_5(String var1);

   @Shadow
   @Nullable
   public abstract Uniform_v1_21_6 getUniform$v1_21_6(String var1);

   @Shadow
   public abstract void clear$v1_21_5();

   @Shadow
   public abstract void bindSampler$v1_21_5(String var1, GpuTexture var2);

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getShaderUniform(
      String var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI)this.getUniform$v1_21_6(
            var1
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI)this.getUniform$v1_21_5(
            var1
         );
   }

   public void bridge$bindSampler(String var1, CIORRIHHOHCOOOHRIIRORCORIIOIRH var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var3 = (IHCOHCICCORIIRCIRIORIICICHOIRC)var2;
         this.bindSampler$v1_21_5(var1, (GpuTexture)var3.lunar$getTexture());
      }
   }

   public int bridge$getProgram() {
      return this.programId;
   }

   public void bridge$apply() {
   }

   public void bridge$clear() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 29) {
         this.clear$v1_21_5();
      }
   }

   public boolean lunar$isCustomInjectProgram() {
      return this.lunar$isCustomInjectedProgram;
   }

   public void lunar$markCustomInjectedProgram() {
      this.lunar$isCustomInjectedProgram = true;
   }
}
