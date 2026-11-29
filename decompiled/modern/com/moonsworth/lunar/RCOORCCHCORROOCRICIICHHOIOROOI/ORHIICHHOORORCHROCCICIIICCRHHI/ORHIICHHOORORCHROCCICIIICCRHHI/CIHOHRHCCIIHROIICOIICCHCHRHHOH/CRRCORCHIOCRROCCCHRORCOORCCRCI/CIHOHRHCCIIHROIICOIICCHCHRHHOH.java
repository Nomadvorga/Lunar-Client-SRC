package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.PipelineCache;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderSource;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.ShaderSource.CachedIncludeSource;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.shaderc.ShadercIncludeResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({ChunkSectionLayer.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Unique
   private static final String LUNAR_FAST_SUFFIX = "_lunar_fast";
   @Unique
   private static final String TEXTURE_SAMPLING_INCLUDE = "texture_sampling.glsl";
   @Unique
   @Nullable
   private RenderPipeline lunar$fastPipeline;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   @Nullable
   private RenderPipeline lunar$fastPipelineMultiDraw;

   @ModifyReturnValue(
      method = {"pipeline$v26_3"},
      at = {@At("RETURN")}
   )
   private RenderPipeline lunar$fastTerrainPipeline(RenderPipeline var1, @Local(argsOnly = true) boolean var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .HICIIIRICRHIRHIOROCIIRRROHCOIC()) {
         RenderPipeline var3 = var2 ? this.lunar$fastPipelineMultiDraw : this.lunar$fastPipeline;
         if (var3 != null) {
            return var3;
         } else {
            String var4 = lunar$getFragmentSource$v26_3(var1);
            if (var4 == null) {
               return var1;
            } else {
               var3 = this.lunar$createFastPipeline$v26_3(var1, var4);
               if (var2) {
                  this.lunar$fastPipelineMultiDraw = var3;
               } else {
                  this.lunar$fastPipeline = var3;
               }

               return var3;
            }
         }
      } else {
         return var1;
      }
   }

   @Unique
   @Nullable
   private static String lunar$getFragmentSource$v26_3(RenderPipeline var0) {
      PipelineCache var1 = RenderSystem.currentPipelineCache$v26_3;
      if (var1 == null) {
         return null;
      } else {
         ShaderSource var2 = var1.shaderSource;
         String var3 = var2.getShader((Identifier)var0.getShaders().get(ShaderType.FRAGMENT), ShaderType.FRAGMENT);
         CachedIncludeSource var4 = var2.getInclude(Identifier.withDefaultNamespace$v1_21_0("texture_sampling.glsl"));
         if (var3 != null && var4 != null) {
            ShadercIncludeResult var5 = ShadercIncludeResult.create(var4.includeResultPtr());
            String var6 = MemoryUtil.memUTF8(
               MemoryUtil.memGetAddress(var5.address() + (long)ShadercIncludeResult.CONTENT), Math.toIntExact(var5.content_length())
            );
            return var3.replace("#include <minecraft:texture_sampling.glsl>", var6);
         } else {
            return null;
         }
      }
   }

   @Unique
   private RenderPipeline lunar$createFastPipeline$v26_3(RenderPipeline var1, String var2) {
      Identifier var3 = var1.getLocation();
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
      return RenderPipeline.newInstance(
         var4,
         Map.of(ShaderType.VERTEX, (Identifier)var1.getShaders().get(ShaderType.VERTEX), ShaderType.FRAGMENT, var5),
         var1.getShaderDefines(),
         var1.getBindGroupLayouts(),
         var1.getColorTargetStates().toArray(ColorTargetState[]::new),
         var1.getDepthStencilState(),
         var1.getPolygonMode(),
         var1.isCull(),
         var1.getVertexFormatBindings().toArray(new VertexFormat[0]),
         var1.getPrimitiveTopology(),
         var1.pushConstantSize(),
         var1.getSortKey()
      );
   }
}
