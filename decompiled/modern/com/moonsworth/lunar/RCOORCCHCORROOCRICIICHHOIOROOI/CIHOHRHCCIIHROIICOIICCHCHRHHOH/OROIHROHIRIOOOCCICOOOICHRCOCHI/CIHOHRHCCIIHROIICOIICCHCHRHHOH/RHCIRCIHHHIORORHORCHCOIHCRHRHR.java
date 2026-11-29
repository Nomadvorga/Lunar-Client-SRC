package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.opengl.GlDevice;
import com.mojang.blaze3d.opengl.GlDevice.ShaderCompilationKey;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.PolygonMode;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.GpuDeviceBackend;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.blaze3d.vulkan.VulkanDevice;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin({RenderPipeline.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public Identifier vertexShader$v1_21_5;
   @Final
   @Shadow
   public Identifier fragmentShader$v1_21_5;
   @Final
   @Shadow
   public ShaderDefines shaderDefines$v1_21_5;
   @Final
   @Shadow
   public List<String> samplers$v1_21_5;
   @Final
   @Shadow
   public List<UniformDescription> uniforms$v1_21_5;
   @Final
   @Shadow
   public Optional<BlendFunction> blendFunction$v1_21_5;
   @Final
   @Shadow
   public DepthTestFunction depthTestFunction$v1_21_5;
   @Final
   @Shadow
   public PolygonMode polygonMode$v1_21_5;
   @Final
   @Shadow
   public boolean cull$v1_21_5;
   @Final
   @Shadow
   public boolean writeColor$v1_21_5;
   @Final
   @Shadow
   public boolean writeAlpha$v1_21_5;
   @Final
   @Shadow
   public boolean writeDepth$v1_21_5;
   @Final
   @Shadow
   public VertexFormat vertexFormat$v1_21_5;
   @Final
   @Shadow
   public Mode vertexFormatMode$v1_21_5;
   @Final
   @Shadow
   public Identifier location$v1_21_5;
   @Final
   @Shadow
   public float depthBiasScaleFactor$v1_21_5;
   @Final
   @Shadow
   public float depthBiasConstant$v1_21_5;
   @Final
   @Shadow
   public ColorTargetState colorTargetState$v26_1;
   @Final
   @Shadow
   public DepthStencilState depthStencilState$v26_1;
   @Final
   @Shadow
   public ColorTargetState[] colorTargetStates$v26_2;
   @Final
   @Shadow
   public VertexFormat[] vertexFormatPerBuffer$v26_2;
   @Final
   @Shadow
   public PrimitiveTopology primitiveTopology$v26_2;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> lunar$lunarUniforms;

   @Final
   @Shadow
   public abstract Identifier getLocation$v1_21_5();

   @Shadow
   public abstract List<BindGroupLayout> getBindGroupLayouts$v26_2();

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$location() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.location$v1_21_5;
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$vertexShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.vertexShader$v1_21_5;
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$fragmentShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.fragmentShader$v1_21_5;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$shaderDefines() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)this.shaderDefines$v1_21_5;
   }

   public List<String> bridge$samplers() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? this.getBindGroupLayouts$v26_2().stream().flatMap(var0 -> var0.getSamplers().stream()).toList()
         : this.samplers$v1_21_5;
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$uniforms() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? this.getBindGroupLayouts$v26_2()
            .stream()
            .flatMap(var0 -> var0.getUniforms().stream())
            .map(
               var0 -> new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var0.name(), RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.type())
                  )
            )
            .toList()
         : this.uniforms$v1_21_5
            .stream()
            .map(
               var0 -> new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var0.name(), RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.type())
                  )
            )
            .toList();
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$blendFunction() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         ColorTargetState var1 = this.colorTargetStates$v26_2[0];
         return var1 == null ? null : var1.blendFunction().map(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR).orElse(null);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? this.colorTargetState$v26_1.blendFunction().map(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR).orElse(null)
            : this.blendFunction$v1_21_5
               .<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR>map(
                  RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR
               )
               .orElse(null);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$depthTestFunction() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
         ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.depthTestFunction$v1_21_5)
         : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.bridge$getDepthStencilState$v26_1().depthTest());
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$polygonMode() {
      return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.polygonMode$v1_21_5);
   }

   public boolean bridge$cull() {
      return this.cull$v1_21_5;
   }

   public boolean bridge$writeColor() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         ColorTargetState var1 = this.colorTargetStates$v26_2[0];
         return var1 != null && (var1.writeRed() || var1.writeGreen() || var1.writeBlue());
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
            ? this.writeColor$v1_21_5
            : this.colorTargetState$v26_1.writeRed() || this.colorTargetState$v26_1.writeGreen() || this.colorTargetState$v26_1.writeBlue();
      }
   }

   public boolean bridge$writeAlpha() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? this.colorTargetState$v26_1.writeAlpha() : this.writeAlpha$v1_21_5;
      } else {
         ColorTargetState var1 = this.colorTargetStates$v26_2[0];
         return var1 != null && var1.writeAlpha();
      }
   }

   public boolean bridge$writeDepth() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35 ? this.writeDepth$v1_21_5 : this.bridge$getDepthStencilState$v26_1().writeDepth();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$vertexFormat() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.vertexFormatPerBuffer$v26_2[0]
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.vertexFormat$v1_21_5;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$vertexFormatMode() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.primitiveTopology$v26_2)
         : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.vertexFormatMode$v1_21_5);
   }

   public float bridge$getDepthBiasScaleFactor() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
         ? this.depthBiasScaleFactor$v1_21_5
         : this.bridge$getDepthStencilState$v26_1().depthBiasScaleFactor();
   }

   public float bridge$getDepthBiasConstant() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35 ? this.depthBiasConstant$v1_21_5 : this.bridge$getDepthStencilState$v26_1().depthBiasConstant();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private DepthStencilState bridge$getDepthStencilState$v26_1() {
      return this.depthStencilState$v26_1 != null ? this.depthStencilState$v26_1 : DepthStencilState.DEFAULT;
   }

   public void bridge$cleanup() {
      RenderPipelines.PIPELINES_BY_LOCATION$v1_21_5.remove(this.getLocation$v1_21_5());
      RenderPipeline var1 = (RenderPipeline)this;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         GpuDeviceBackend var2 = RenderSystem.getDevice$v26_1().backend;
         if (var2 instanceof GlDevice var3) {
            var3.pipelineCache.remove(var1);
         } else if (var2 instanceof VulkanDevice var4) {
            var4.pipelineCache.remove(var1);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (RenderSystem.getDevice$v26_1().backend instanceof GlDevice var5) {
            var5.pipelineCache.remove(var1);
         }
      } else if (RenderSystem.getDevice$v1_21_5() instanceof GlDevice var6) {
         var6.pipelineCache.remove(var1);
      }
   }

   public void bridge$cleanShaders() {
      ShaderCompilationKey var1 = ShaderCompilationKey.newInstance(this.vertexShader$v1_21_5, ShaderType.VERTEX, this.shaderDefines$v1_21_5);
      ShaderCompilationKey var2 = ShaderCompilationKey.newInstance(this.fragmentShader$v1_21_5, ShaderType.FRAGMENT, this.shaderDefines$v1_21_5);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         GpuDeviceBackend var3 = RenderSystem.getDevice$v26_1().backend;
         if (var3 instanceof GlDevice var4) {
            var4.shaderCache.remove(var1);
            var4.shaderCache.remove(var2);
         } else if (var3 instanceof VulkanDevice var5) {
            var5.shaderCache.remove(var1);
            var5.shaderCache.remove(var2);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (RenderSystem.getDevice$v26_1().backend instanceof GlDevice var6) {
            var6.shaderCache.remove(var1);
            var6.shaderCache.remove(var2);
         }
      } else if (RenderSystem.getDevice$v1_21_5() instanceof GlDevice var7) {
         var7.shaderCache.remove(var1);
         var7.shaderCache.remove(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$setLunarUniforms(
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> var1
   ) {
      this.lunar$lunarUniforms = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$getLunarUniforms() {
      return this.lunar$lunarUniforms;
   }
}
