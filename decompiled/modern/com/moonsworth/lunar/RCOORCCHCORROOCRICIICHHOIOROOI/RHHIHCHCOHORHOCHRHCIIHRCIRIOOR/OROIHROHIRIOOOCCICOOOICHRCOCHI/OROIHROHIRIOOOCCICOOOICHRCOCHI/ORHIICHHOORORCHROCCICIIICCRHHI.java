package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.shaders.ProgramManager;
import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import java.util.function.IntSupplier;
import lombok.Generated;
import net.minecraft.client.renderer.EffectInstance;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 7
)
public class ORHIICHHOORORCHROCCICIIICCRHHI extends CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI {
   private EffectInstance CCCHCHRCIRRORHOOIHOCCRHHOIIOOH = null;

   public ORHIICHHOORORCHROCCICIIICCRHHI() {
      super("lunar_legacy_shader");
      this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this::setup, this::clear);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(EffectInstance var1) {
      this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH = var1;
   }

   private void setup() {
      if (this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH != null) {
         ProgramManager.glUseProgram(this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.programId);
         EffectInstance.lastProgramId = this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.programId;

         for (int var1 = 0; var1 < this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerLocations.size(); var1++) {
            String var2 = (String)this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerNames.get(var1);
            IntSupplier var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7
               ? (IntSupplier)this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerMap$v1_16_5.get(var2)
               : (IntSupplier)this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerMap$v1_16_1.get(var2);
            if (var3 != null) {
               RenderSystem.activeTexture$v1_16_1(33984 + var1);
               RenderSystem.enableTexture$v1_16_1();
               int var4 = var3.getAsInt();
               if (var4 != -1) {
                  RenderSystem.bindTexture$v1_16_1(var4);
                  Uniform.uploadInteger((Integer)this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerLocations.get(var1), var1);
               }
            }
         }

         for (Uniform var6 : this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.uniforms) {
            var6.upload();
         }
      }
   }

   private void clear() {
      if (this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH != null) {
         ProgramManager.glUseProgram(0);
         EffectInstance.lastProgramId = -1;

         for (int var1 = this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerLocations.size() - 1; var1 >= 0; var1--) {
            Map var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7
               ? this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerMap$v1_16_5
               : this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerMap$v1_16_1;
            if (var2.get(this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH.samplerNames.get(var1)) != null) {
               GlStateManager._activeTexture(33984 + var1);
               GlStateManager._disableTexture$v1_16_1();
               GlStateManager._bindTexture(0);
            }
         }

         GlStateManager._activeTexture(33984);
         GlStateManager._enableTexture$v1_16_1();
      }
   }

   @Generated
   public EffectInstance RCHCHHHOIOOHHOOOIHOIRCOOORRCRC() {
      return this.CCCHCHRCIRRORHOOIHOCCRHHOIIOOH;
   }
}
