package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.mojang.blaze3d.shaders.CompiledShader;
import net.minecraft.client.renderer.CompiledShaderProgram;
import net.minecraft.client.renderer.ShaderManager_v1_21_2;
import net.minecraft.client.renderer.ShaderProgram;
import net.minecraft.client.renderer.ShaderProgramConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 39
)
@Mixin({ShaderManager_v1_21_2.class})
public interface HIRRCRHRCICRRCHRRIHROICHCCIRRH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Invoker("linkProgram$v1_21_2")
   static CompiledShaderProgram bridge$linkProgram$v1_21_2(ShaderProgram var0, ShaderProgramConfig var1, CompiledShader var2, CompiledShader var3) {
      throw new AssertionError();
   }
}
