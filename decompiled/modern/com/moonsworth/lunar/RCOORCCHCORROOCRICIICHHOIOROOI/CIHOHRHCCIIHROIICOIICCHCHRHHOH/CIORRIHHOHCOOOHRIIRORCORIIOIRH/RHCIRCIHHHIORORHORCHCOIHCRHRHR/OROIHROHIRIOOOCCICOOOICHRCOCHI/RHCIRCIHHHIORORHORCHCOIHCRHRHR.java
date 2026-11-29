package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.pipeline.PipelineCache;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PolygonMode;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.UniformDescription;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({RenderPipeline.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public Map<ShaderType, Identifier> shaders;
   @Final
   @Shadow
   public ShaderDefines shaderDefines;
   @Final
   @Shadow
   public PolygonMode polygonMode;
   @Final
   @Shadow
   public boolean cull;
   @Final
   @Shadow
   public Identifier location;
   @Final
   @Shadow
   public DepthStencilState depthStencilState;
   @Final
   @Shadow
   public List<ColorTargetState> colorTargetStates;
   @Final
   @Shadow
   public List<VertexFormat> vertexFormatPerBuffer;
   @Final
   @Shadow
   public PrimitiveTopology primitiveTopology;
   @Unique
   public List<ORHIICHHOORORCHROCCICIIICCRHHI> lunar$lunarUniforms;

   @Final
   @Shadow
   public abstract Identifier getLocation();

   @Shadow
   public abstract List<BindGroupLayout> getBindGroupLayouts();

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$location() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.location;
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$vertexShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.shaders.get(ShaderType.VERTEX);
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$fragmentShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.shaders.get(ShaderType.FRAGMENT);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$shaderDefines() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)this.shaderDefines;
   }

   public List<String> bridge$samplers() {
      return this.getBindGroupLayouts()
         .stream()
         .flatMap(var0 -> var0.uniforms().stream())
         .filter(var0 -> var0.type == UniformType.COMBINED_IMAGE_SAMPLER)
         .<String>map(UniformDescription::name)
         .toList();
   }

   public List<ORHIICHHOORORCHROCCICIIICCRHHI> bridge$uniforms() {
      return this.getBindGroupLayouts()
         .stream()
         .flatMap(var0 -> var0.uniforms().stream())
         .filter(var0 -> var0.type != UniformType.COMBINED_IMAGE_SAMPLER)
         .map(var0 -> new ORHIICHHOORORCHROCCICIIICCRHHI(var0.name(), RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.type())))
         .toList();
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$blendFunction() {
      ColorTargetState var1 = this.colorTargetStates.get(0);
      return var1 == null ? null : var1.blendFunction().map(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR).orElse(null);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$depthTestFunction() {
      return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.bridge$getDepthStencilState$v26_1().depthTest());
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$polygonMode() {
      return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.polygonMode);
   }

   public boolean bridge$cull() {
      return this.cull;
   }

   public boolean bridge$writeColor() {
      ColorTargetState var1 = this.colorTargetStates.get(0);
      return var1 != null && (var1.writeRed() || var1.writeGreen() || var1.writeBlue());
   }

   public boolean bridge$writeAlpha() {
      ColorTargetState var1 = this.colorTargetStates.get(0);
      return var1 != null && var1.writeAlpha();
   }

   public boolean bridge$writeDepth() {
      return this.bridge$getDepthStencilState$v26_1().writeDepth();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$vertexFormat() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.vertexFormatPerBuffer
         .get(0);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$vertexFormatMode() {
      return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.primitiveTopology);
   }

   public float bridge$getDepthBiasScaleFactor() {
      return this.bridge$getDepthStencilState$v26_1().depthBiasScaleFactor();
   }

   public float bridge$getDepthBiasConstant() {
      return this.bridge$getDepthStencilState$v26_1().depthBiasConstant();
   }

   @Unique
   private DepthStencilState bridge$getDepthStencilState$v26_1() {
      return this.depthStencilState != null ? this.depthStencilState : DepthStencilState.DEFAULT;
   }

   public void bridge$cleanup() {
      RenderPipelines.PIPELINES_BY_LOCATION$v26_3.remove(this.getLocation());
      RenderPipeline var1 = (RenderPipeline)this;
      PipelineCache var2 = RenderSystem.currentPipelineCache$v26_3;
      if (var2 != null) {
         var2.cache.remove(var1);
      }

      var2 = RenderSystem.fallbackPipelineCache$v26_3;
      if (var2 != null) {
         var2.cache.remove(var1);
      }
   }

   public void bridge$cleanShaders() {
   }

   public void bridge$setLunarUniforms(List<ORHIICHHOORORCHROCCICIIICCRHHI> var1) {
      this.lunar$lunarUniforms = var1;
   }

   public List<ORHIICHHOORORCHROCCICIIICCRHHI> bridge$getLunarUniforms() {
      return this.lunar$lunarUniforms;
   }
}
