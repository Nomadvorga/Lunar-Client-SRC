package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.LogicOp;
import com.mojang.blaze3d.platform.PolygonMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin({Snippet.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public Optional<Identifier> vertexShader;
   @Final
   @Shadow
   public Optional<Identifier> fragmentShader;
   @Final
   @Shadow
   public Optional<ShaderDefines> shaderDefines;
   @Final
   @Shadow
   public Optional<List<String>> samplers$v1_21_5;
   @Final
   @Shadow
   public Optional<List<UniformDescription>> uniforms$v1_21_5;
   @Final
   @Shadow
   public Optional<BlendFunction> blendFunction$v1_21_5;
   @Final
   @Shadow
   public Optional<DepthTestFunction> depthTestFunction$v1_21_5;
   @Final
   @Shadow
   public Optional<PolygonMode> polygonMode;
   @Final
   @Shadow
   public Optional<Boolean> cull;
   @Final
   @Shadow
   public Optional<Boolean> writeColor$v1_21_5;
   @Final
   @Shadow
   public Optional<Boolean> writeAlpha$v1_21_5;
   @Final
   @Shadow
   public Optional<Boolean> writeDepth$v1_21_5;
   @Final
   @Shadow
   public Optional<LogicOp> colorLogic$v1_21_5;
   @Final
   @Shadow
   public Optional<VertexFormat> vertexFormat$v1_21_5;
   @Final
   @Shadow
   public Optional<Mode> vertexFormatMode$v1_21_5;
   @Final
   @Shadow
   public Optional<ColorTargetState> colorTargetState$v26_1;
   @Final
   @Shadow
   public Optional<DepthStencilState> depthStencilState$v26_1;
   @Shadow
   public VertexFormat[] vertexFormatPerBuffer$v26_2;
   @Shadow
   public Optional<PrimitiveTopology> vertexFormatMode$v26_2;
   @Shadow
   public ColorTargetState[] colorTargetStates$v26_2;

   @Shadow
   public abstract Optional<List<BindGroupLayout>> bindGroupLayouts$v26_2();

   @Nullable
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$vertexShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.vertexShader.orElse(null);
   }

   @Nullable
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$fragmentShader() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.fragmentShader.orElse(null);
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$shaderDefines() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)this.shaderDefines
         .orElse(null);
   }

   @Nullable
   public List<String> bridge$samplers() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? this.bindGroupLayouts$v26_2().map(var0 -> var0.stream().flatMap(var0x -> var0x.getSamplers().stream()).toList()).orElse(null)
         : this.samplers$v1_21_5.orElse(null);
   }

   @Nullable
   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$uniforms() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return this.bindGroupLayouts$v26_2()
            .map(
               var0 -> var0.stream()
                     .flatMap(var0x -> var0x.getUniforms().stream())
                     .map(
                        var0x -> new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                              var0x.name(), RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0x.type())
                           )
                     )
                     .toList()
            )
            .orElse(null);
      } else if (!this.uniforms$v1_21_5.isPresent()) {
         return null;
      } else {
         List var1 = this.uniforms$v1_21_5.get();
         ArrayList var2 = new ArrayList(var1.size());

         for (UniformDescription var4 : var1) {
            var2.add(
               new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var4.name(), RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.type())
               )
            );
         }

         return var2;
      }
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$blendFunction() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         ColorTargetState var1 = this.colorTargetStates$v26_2[0];
         return var1 == null ? null : var1.blendFunction().map(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR).orElse(null);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? this.colorTargetState$v26_1
               .<BlendFunction>flatMap(ColorTargetState::blendFunction)
               .map(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR)
               .orElse(null)
            : this.blendFunction$v1_21_5
               .<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR>map(
                  RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR
               )
               .orElse(null);
      }
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$depthTestFunction() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
         ? this.depthTestFunction$v1_21_5
            .<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI>map(
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR
            )
            .orElse(null)
         : this.depthStencilState$v26_1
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
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? this.colorTargetState$v26_1.<Boolean>map(var0 -> var0.writeRed() || var0.writeGreen() || var0.writeBlue()).orElse(null)
            : this.writeColor$v1_21_5.orElse(null);
      } else {
         ColorTargetState var1 = this.colorTargetStates$v26_2[0];
         return var1 == null ? null : var1.writeRed() || var1.writeGreen() || var1.writeBlue();
      }
   }

   @Nullable
   public Boolean bridge$writeAlpha() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         ColorTargetState var1 = this.colorTargetStates$v26_2[0];
         return var1 == null ? null : var1.writeAlpha();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? this.colorTargetState$v26_1.<Boolean>map(ColorTargetState::writeAlpha).orElse(null)
            : this.writeAlpha$v1_21_5.orElse(null);
      }
   }

   @Nullable
   public Boolean bridge$writeDepth() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
         ? this.writeDepth$v1_21_5.orElse(null)
         : this.depthStencilState$v26_1.<Boolean>map(DepthStencilState::writeDepth).orElse(null);
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$vertexFormat() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.vertexFormatPerBuffer$v26_2[0]
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.vertexFormat$v1_21_5
            .orElse(null);
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$vertexFormatMode() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? this.vertexFormatMode$v26_2
            .<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI>map(
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR
            )
            .orElse(null)
         : this.vertexFormatMode$v1_21_5
            .<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI>map(
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::RHCIRCIHHHIORORHORCHCOIHCRHRHR
            )
            .orElse(null);
   }
}
