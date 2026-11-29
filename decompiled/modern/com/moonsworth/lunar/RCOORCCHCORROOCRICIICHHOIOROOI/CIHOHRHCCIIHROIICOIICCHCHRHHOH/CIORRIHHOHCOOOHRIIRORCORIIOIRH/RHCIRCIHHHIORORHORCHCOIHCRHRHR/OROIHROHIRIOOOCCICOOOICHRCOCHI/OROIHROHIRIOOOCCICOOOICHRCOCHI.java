package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PolygonMode;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.UniformDescription;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({Snippet.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   @Final
   public Map<ShaderType, Identifier> shaders;
   @Final
   @Shadow
   public Optional<ShaderDefines> shaderDefines;
   @Final
   @Shadow
   public Optional<PolygonMode> polygonMode;
   @Final
   @Shadow
   public Optional<Boolean> cull;
   @Final
   @Shadow
   public Optional<DepthStencilState> depthStencilState;
   @Final
   @Shadow
   public VertexFormat[] vertexFormatPerBuffer;
   @Final
   @Shadow
   public Optional<PrimitiveTopology> vertexFormatMode;
   @Final
   @Shadow
   public ColorTargetState[] colorTargetStates;

   @Shadow
   public abstract Optional<List<BindGroupLayout>> bindGroupLayouts();

   @Nullable
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$vertexShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.shaders.get(ShaderType.VERTEX);
   }

   @Nullable
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$fragmentShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.shaders.get(ShaderType.FRAGMENT);
   }

   @Nullable
   public ORHIICHHOORORCHROCCICIIICCRHHI bridge$shaderDefines() {
      return (ORHIICHHOORORCHROCCICIIICCRHHI)this.shaderDefines.orElse(null);
   }

   @Nullable
   public List<String> bridge$samplers() {
      return this.bindGroupLayouts()
         .map(
            var0 -> var0.stream()
                  .flatMap(var0x -> var0x.uniforms().stream())
                  .filter(var0x -> var0x.type() == UniformType.COMBINED_IMAGE_SAMPLER)
                  .<String>map(UniformDescription::name)
                  .toList()
         )
         .orElse(null);
   }

   @Nullable
   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$uniforms() {
      return this.bindGroupLayouts()
         .map(
            var0 -> var0.stream()
                  .flatMap(var0x -> var0x.uniforms().stream())
                  .filter(var0x -> var0x.type() != UniformType.COMBINED_IMAGE_SAMPLER)
                  .map(
                     var0x -> new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                           var0x.name(), RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0x.type())
                        )
                  )
                  .toList()
         )
         .orElse(null);
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$blendFunction() {
      ColorTargetState var1 = this.colorTargetStates[0];
      return var1 == null ? null : var1.blendFunction().map(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR).orElse(null);
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$depthTestFunction() {
      return this.depthStencilState
         .<CompareOp>map(DepthStencilState::depthTest)
         .map(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR)
         .orElse(null);
   }

   @Nullable
   public CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$polygonMode() {
      return this.polygonMode.<CIHOHRHCCIIHROIICOIICCHCHRHHOH>map(var0 -> {
         return switch (var0) {
            case FILL -> CIHOHRHCCIIHROIICOIICCHCHRHHOH.GL_FILL;
            case WIREFRAME -> CIHOHRHCCIIHROIICOIICCHCHRHHOH.GL_LINE;
            default -> throw new IncompatibleClassChangeError();
         };
      }).orElse(null);
   }

   @Nullable
   public Boolean bridge$cull() {
      return this.cull.orElse(null);
   }

   @Nullable
   public Boolean bridge$writeColor() {
      ColorTargetState var1 = this.colorTargetStates[0];
      return var1 == null ? null : var1.writeRed() || var1.writeGreen() || var1.writeBlue();
   }

   @Nullable
   public Boolean bridge$writeAlpha() {
      ColorTargetState var1 = this.colorTargetStates[0];
      return var1 == null ? null : var1.writeAlpha();
   }

   @Nullable
   public Boolean bridge$writeDepth() {
      return this.depthStencilState.<Boolean>map(DepthStencilState::writeDepth).orElse(null);
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$vertexFormat() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.vertexFormatPerBuffer[0];
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$vertexFormatMode() {
      return this.vertexFormatMode
         .<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI>map(
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
         .orElse(null);
   }
}
