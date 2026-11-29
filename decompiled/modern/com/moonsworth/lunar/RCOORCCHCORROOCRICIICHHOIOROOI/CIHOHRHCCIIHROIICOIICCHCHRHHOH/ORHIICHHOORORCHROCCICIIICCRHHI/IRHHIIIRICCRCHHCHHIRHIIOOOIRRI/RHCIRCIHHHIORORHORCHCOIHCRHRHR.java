package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.mojang.blaze3d.shaders.Uniform;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.IntSupplier;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.EffectInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({EffectInstance.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Final
   @Shadow
   public int programId;

   @Shadow
   @Nullable
   public abstract Uniform getUniform(String var1);

   @Shadow
   public abstract void setSampler$v1_16_1(String var1, Object var2);

   @Shadow
   public abstract void setSampler$v1_16_5(String var1, IntSupplier var2);

   @Shadow
   public abstract void apply();

   @Shadow
   public abstract void clear();

   public RCOORCCHCORROOCRICIICHHOIOROOI bridge$getShaderUniform(String var1) {
      return (RCOORCCHCORROOCRICIICHHOIOROOI)this.getUniform(var1);
   }

   public void bridge$bindSampler(String var1, CIORRIHHOHCOOOHRIIRORCORIIOIRH var2) {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR var3 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR)var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6) {
         this.setSampler$v1_16_1(var1, var3.lunar$getHandle());
      } else {
         this.setSampler$v1_16_5(var1, var3::lunar$getHandle);
      }
   }

   public int bridge$getProgram() {
      return this.programId;
   }

   public void bridge$apply() {
      this.apply();
   }

   public void bridge$clear() {
      this.clear();
   }
}
