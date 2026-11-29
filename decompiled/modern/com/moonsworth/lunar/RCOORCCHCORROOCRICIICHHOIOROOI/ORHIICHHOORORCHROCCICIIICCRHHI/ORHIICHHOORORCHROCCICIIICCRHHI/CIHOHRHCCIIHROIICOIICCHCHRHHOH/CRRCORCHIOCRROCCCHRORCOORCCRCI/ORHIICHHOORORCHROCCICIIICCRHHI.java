package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderType;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35,
   max = 39
)
@Mixin({ChunkSectionLayer.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Unique
   private static final String LUNAR_FAST_SUFFIX = "_lunar_fast";
   @Unique
   private RenderPipeline lunar$fastPipeline;

   @ModifyReturnValue(
      method = {"pipeline$v1_21_6"},
      at = {@At("RETURN")}
   )
   private RenderPipeline lunar$fastTerrainPipeline(RenderPipeline var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .HICIIIRICRHIRHIOROCIIRRROHCOIC()) {
         if (this.lunar$fastPipeline == null) {
            String var2 = Minecraft.getInstance().getShaderManager$v1_21_2().getShader$v1_21_5(var1.getFragmentShader$v1_21_5(), ShaderType.FRAGMENT);
            if (var2 == null) {
               return var1;
            }

            this.lunar$fastPipeline = this.lunar$createFastPipeline(var1, var2);
         }

         return this.lunar$fastPipeline;
      } else {
         return var1;
      }
   }

   @Unique
   private RenderPipeline lunar$createFastPipeline(RenderPipeline var1, String var2) {
      Identifier var3 = var1.getLocation$v1_21_5();
      Identifier var4 = Identifier.fromNamespaceAndPath$v1_21_0(var3.getNamespace(), var3.getPath() + "_lunar_fast");
      Identifier var5 = Identifier.fromNamespaceAndPath$v1_21_0("lunar-shaders", "lunar/shader-inject//fsh/faster-rgss");
      String var6 = var2.replace(
         "float blendFactor = smoothstep(transitionStart, transitionEnd, maxTexelSize);",
         "float blendFactor = smoothstep(transitionStart, transitionEnd, maxTexelSize);\n\nif (blendFactor <= 0.0) {\n    return sampleNearest(source, uv, pixelSize, du, dv, texelScreenSize);\n}\n"
      );
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OHIHOIOCRIHOCIRIIIIHRIORIHOIRO()
         .CCCRIROROCORHRRIIOCIOHRCROIOHH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC)var5, var6
         );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return RenderPipeline.newInstance$v26_2(
            var4,
            var1.getVertexShader$v1_21_5(),
            var5,
            var1.getShaderDefines$v1_21_5(),
            var1.getBindGroupLayouts$v26_2(),
            var1.getColorTargetStates$v26_2(),
            var1.getDepthStencilState$v26_1(),
            var1.getPolygonMode$v1_21_5(),
            var1.isCull$v1_21_5(),
            var1.getVertexFormatBindings$v26_2(),
            var1.getPrimitiveTopology$v26_2(),
            var1.getSortKey$v1_21_6()
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? RenderPipeline.newInstance$v26_1(
               var4,
               var1.getVertexShader$v1_21_5(),
               var5,
               var1.getShaderDefines$v1_21_5(),
               var1.getSamplers$v1_21_5(),
               var1.getUniforms$v1_21_5(),
               var1.getColorTargetState$v26_1(),
               var1.getDepthStencilState$v26_1(),
               var1.getPolygonMode$v1_21_5(),
               var1.isCull$v1_21_5(),
               var1.getVertexFormat$v1_21_5(),
               var1.getVertexFormatMode$v1_21_5(),
               var1.getSortKey$v1_21_6()
            )
            : RenderPipeline.newInstance$v1_21_6(
               var4,
               var1.getVertexShader$v1_21_5(),
               var5,
               var1.getShaderDefines$v1_21_5(),
               var1.getSamplers$v1_21_5(),
               var1.getUniforms$v1_21_5(),
               var1.getBlendFunction$v1_21_5(),
               var1.getDepthTestFunction$v1_21_5(),
               var1.getPolygonMode$v1_21_5(),
               var1.isCull$v1_21_5(),
               var1.isWriteColor$v1_21_5(),
               var1.isWriteAlpha$v1_21_5(),
               var1.isWriteDepth$v1_21_5(),
               var1.getColorLogic$v1_21_5(),
               var1.getVertexFormat$v1_21_5(),
               var1.getVertexFormatMode$v1_21_5(),
               var1.getDepthBiasScaleFactor$v1_21_5(),
               var1.getDepthBiasConstant$v1_21_5(),
               var1.getSortKey$v1_21_6()
            );
      }
   }
}
