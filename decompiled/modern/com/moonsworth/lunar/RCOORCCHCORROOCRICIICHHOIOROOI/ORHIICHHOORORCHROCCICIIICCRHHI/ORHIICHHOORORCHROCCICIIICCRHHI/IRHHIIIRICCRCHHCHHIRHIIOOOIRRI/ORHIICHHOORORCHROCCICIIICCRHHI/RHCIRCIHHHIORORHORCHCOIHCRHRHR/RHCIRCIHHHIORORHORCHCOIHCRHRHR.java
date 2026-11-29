package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.pipeline.ShaderSource;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.ShaderSource.CachedIncludeSource;
import com.mojang.renderpearl.backend.api.SpvModule;
import com.mojang.renderpearl.frontend.shaders.GlslCompiler;
import com.mojang.renderpearl.frontend.shaders.PipelineBuilder;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({PipelineBuilder.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private static final ShaderSource LUNAR_SHADER_INJECT = new ShaderSource() {
      @Nullable
      public String getShader(@Nonnull Identifier var1, @Nonnull ShaderType var2) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null
            ? null
            : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OHIHOIOCRIHOCIRIIIIHRIORIHOIRO()
               .HRRHIRHIICRICHHIORIORIORRRIHRC((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1);
      }

      @org.jspecify.annotations.Nullable
      public CachedIncludeSource getInclude(Identifier var1) {
         throw new CIHOHRHCCIIHROIICOIICCHCHRHHOH("LUNAR_SHADER_INJECT.getInclude() shouldn't be called");
      }

      public void close() {
         throw new CIHOHRHCCIIHROIICOIICCHCHRHHOH("LUNAR_SHADER_INJECT.close() shouldn't be called");
      }
   };

   @ModifyVariable(
      method = {"loadShaderSource"},
      at = {@At("HEAD")},
      argsOnly = true,
      name = {"shaderSource"}
   )
   private static ShaderSource lunar$injectCustomShader$v26_3(ShaderSource var0, @Local(argsOnly = true) Identifier var1) {
      return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHROOHRCHRHHHHROHIIOIRHCRROCR((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1) ? LUNAR_SHADER_INJECT : var0;
   }

   @WrapOperation(
      method = {"generateBackendCreateInfo"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/frontend/shaders/GlslCompiler;compileToSpv(Ljava/lang/String;Ljava/lang/String;Lcom/mojang/renderpearl/api/pipeline/ShaderType;Lnet/minecraft/client/renderer/ShaderDefines;Lcom/mojang/renderpearl/api/pipeline/ShaderSource;)Lcom/mojang/renderpearl/backend/api/SpvModule;"
      )}
   )
   private SpvModule lunar$trackMHudShaders(
      GlslCompiler var1, String var2, String var3, ShaderType var4, ShaderDefines var5, ShaderSource var6, Operation<SpvModule> var7
   ) {
      if (var4 == ShaderType.VERTEX
         && var2.equals(((Identifier)RenderPipelines.TEXT$v26_3.getShaders().get(ShaderType.VERTEX)).toString())
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OHIHOIOCRIHOCIRIIIIHRIORIHOIRO().RCRHIOCICOHCCORRHCRIHOCHCCCRHO(var3);
      }

      return (SpvModule)var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
   }
}
