package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.vulkan.VulkanDevice;
import com.mojang.blaze3d.vulkan.VulkanDevice.ShaderCompilationKey;
import com.mojang.blaze3d.vulkan.glsl.GlslCompiler;
import com.mojang.blaze3d.vulkan.glsl.IntermediaryShaderModule;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
@Mixin({VulkanDevice.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"compileShader"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vulkan/glsl/GlslCompiler;createIntermediary(Ljava/lang/String;Ljava/lang/String;Lcom/mojang/blaze3d/shaders/ShaderType;)Lcom/mojang/blaze3d/vulkan/glsl/IntermediaryShaderModule;"
      )}
   )
   private IntermediaryShaderModule lunar$trackMHudShaders(
      GlslCompiler var1, String var2, String var3, ShaderType var4, Operation<IntermediaryShaderModule> var5, @Local ShaderCompilationKey var6
   ) {
      if (var6.type == ShaderType.VERTEX
         && var6.id.equals(RenderPipelines.TEXT$v1_21_5.vertexShader$v1_21_5)
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OHIHOIOCRIHOCIRIIIIHRIORIHOIRO().RCRHIOCICOHCCORRHCRIHOCHCCCRHO(var3);
      }

      return (IntermediaryShaderModule)var5.call(new Object[]{var1, var2, var3, var4});
   }
}
