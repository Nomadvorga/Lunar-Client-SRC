package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass_v1_21_5;
import com.mojang.blaze3d.systems.RenderPass_v26_1;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin(
   value = {RenderType.class},
   priority = 1001
)
public abstract class IOCOIHRIHHRHORIIHRHHRRHRRIIOOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH {
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$transparencyType;
   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HORHHICRICRIRORRRICCCOOHOHHIHI lunar$shaderUniforms;
   @Final
   @Shadow
   public String name;
   @Final
   @Shadow
   public RenderSetup state;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private int bridge$bufferSize;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   @Nullable
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$outputTarget;

   @Shadow
   public abstract VertexFormat format$v1_21_11();

   @Shadow
   public abstract Mode mode$v1_21_11();

   @Shadow
   public abstract int bufferSize$v1_21_11();

   @Shadow
   public abstract Optional<RenderType> outline();

   @Shadow
   public abstract RenderPipeline pipeline$v1_21_11();

   @Shadow
   public abstract com.mojang.renderpearl.api.pipeline.RenderPipeline pipeline$v26_3();

   @Shadow
   public abstract boolean isOutline();

   @Shadow
   public abstract PrimitiveTopology primitiveTopology$v26_2();

   @Shadow
   public abstract com.mojang.renderpearl.api.vertex.VertexFormat format$v26_3();

   @Shadow
   public abstract com.mojang.renderpearl.api.pipeline.PrimitiveTopology primitiveTopology$v26_3();

   public boolean bridge$sortOnUpload() {
      return this.state.sortOnUpload;
   }

   public String bridge$getName() {
      return this.name;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getVertexFormatMode() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.primitiveTopology$v26_3()
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39
            ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.primitiveTopology$v26_2()
            )
            : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.mode$v1_21_11()
            );
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getVertexFormat() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.format$v26_3()
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.format$v1_21_11();
   }

   @NotNull
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getRenderPipeline() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.state
            .pipeline$v26_3
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.state
            .pipeline$v1_21_11;
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> bridge$getShaderUniforms() {
      if (this.lunar$shaderUniforms == null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.lunar$shaderUniforms = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HORHHICRICRIRORRRICCCOOHOHHIHI(
               this.bridge$getName(), this.pipeline$v26_3()
            );
         } else {
            this.lunar$shaderUniforms = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HORHHICRICRIRORRRICCCOOHOHHIHI(
               this.bridge$getName(), this.pipeline$v1_21_11()
            );
         }
      }

      return Optional.of(this.lunar$shaderUniforms);
   }

   public void bridge$setupVirtualShaderUniforms(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRHHIICHIHHRROHRRHCORCOHRCHCIO var1
   ) {
      if (this.lunar$shaderUniforms != null) {
         this.lunar$shaderUniforms.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      }
   }

   public int bridge$bufferSize() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return this.bridge$bufferSize > 0 ? this.bridge$bufferSize : 1536;
      } else {
         return this.bufferSize$v1_21_11();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public void bridge$bufferSize(int var1) {
      this.bridge$bufferSize = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public void bridge$setRenderTarget(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      this.bridge$outputTarget = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getRenderTarget() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)this.state
            .outputTarget$v1_21_11
            .getRenderTarget()
         : this.bridge$outputTarget;
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH> bridge$getOutline() {
      return this.outline();
   }

   public boolean bridge$isOutline() {
      return this.isOutline();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"draw$v1_21_11"},
      at = {@At(
         value = "INVOKE_ASSIGN",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v1_21_5;createRenderPass$v1_21_6(Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass_v1_21_5;"
      )}
   )
   private void lunar$setPipeline(MeshData var1, CallbackInfo var2, @Local RenderPass_v1_21_5 var3) {
      this.bridge$setupVirtualShaderUniforms(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRHHIICHIHHRROHRRHCORCOHRCHCIO)var3
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"draw$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass_v26_1;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"
      )}
   )
   private void lunar$setPipeline$v26_1(MeshData var1, CallbackInfo var2, @Local RenderPass_v26_1 var3) {
      this.bridge$setupVirtualShaderUniforms(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRHHIICHIHHRROHRRHCORCOHRCHCIO)var3
      );
   }

   @Inject(
      method = {"<init>(Ljava/lang/String;Lnet/minecraft/client/renderer/rendertype/RenderSetup;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$computeTransparencyType(String var1, RenderSetup var2, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         BlendFunction var10 = var2.pipeline$v26_3.getColorTargetStates().size() > 0
            ? (BlendFunction)((ColorTargetState)var2.pipeline$v26_3.getColorTargetStates().get(0)).blendFunction().orElse(null)
            : null;
         boolean var11 = var2.pipeline$v26_3.getDepthStencilState() != null && var2.pipeline$v26_3.getDepthStencilState().depthTest() == CompareOp.ALWAYS_PASS;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9;
         if ("water_mask".equals(var1) || "oit_water_mask".equals(var1) || var11) {
            var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.WATER_MASK;
         } else if ("lines".equals(var1)) {
            var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.LINES;
         } else if (var10 == null || "sunrise_sunset".equals(var1)) {
            var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OPAQUE;
            if ("armor_trim".equals(var1) || "armor_trim_decal".equals(var1) || "lunar_armor_trim_with_hit_color".equals(var1)) {
               var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OPAQUE_TRIM;
            } else if (var2.textures != null) {
               TextureBinding var12 = (TextureBinding)var2.textures.get("Sampler0");
               if (var12 != null && var12.location.getPath().endsWith("_overlay.png")) {
                  var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OPAQUE_DECAL;
               }
            }
         } else if (var10 != BlendFunction.GLINT && var10 != BlendFunction.OVERLAY) {
            var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.GENERAL_TRANSPARENT;
         } else {
            var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.DECAL;
         }

         this.lunar$transparencyType = var9;
      } else {
         com.mojang.blaze3d.pipeline.BlendFunction var5;
         boolean var6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            var5 = (com.mojang.blaze3d.pipeline.BlendFunction)var2.pipeline$v1_21_11.getBlendFunction$v1_21_5().orElse(null);
            var6 = var2.pipeline$v1_21_11.getDepthTestFunction$v1_21_5() == DepthTestFunction.NO_DEPTH_TEST;
         } else {
            var5 = (com.mojang.blaze3d.pipeline.BlendFunction)var2.pipeline$v1_21_11.getColorTargetState$v26_1().blendFunction().orElse(null);
            var6 = var2.pipeline$v1_21_11.getDepthStencilState$v26_1() != null
               && var2.pipeline$v1_21_11.getDepthStencilState$v26_1().depthTest() == com.mojang.blaze3d.platform.CompareOp.ALWAYS_PASS;
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4;
         if ("water_mask".equals(var1) || var6) {
            var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.WATER_MASK;
         } else if ("lines".equals(var1)) {
            var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.LINES;
         } else if (var5 == null || "sunrise_sunset".equals(var1)) {
            var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OPAQUE;
            if (var2.textures != null) {
               TextureBinding var7 = (TextureBinding)var2.textures.get("Sampler0");
               if (var7 != null) {
                  String var8 = var7.location.getPath();
                  if (var8.endsWith("_overlay.png")) {
                     var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OPAQUE_DECAL;
                  } else if (var8.endsWith("armor_trims.png")) {
                     var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OPAQUE_TRIM;
                  }
               }
            }
         } else if (var5 != com.mojang.blaze3d.pipeline.BlendFunction.GLINT && var5 != com.mojang.blaze3d.pipeline.BlendFunction.OVERLAY) {
            var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.GENERAL_TRANSPARENT;
         } else {
            var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.DECAL;
         }

         this.lunar$transparencyType = var4;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getTransparencyType() {
      return this.lunar$transparencyType;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyReturnValue(
      method = {"prepare$v26_2"},
      at = {@At("RETURN")}
   )
   private PreparedRenderType bridge$passShaderUniforms(PreparedRenderType var1) {
      if (this.lunar$shaderUniforms != null) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR)var1)
            .bridge$setShaderUniforms(this.lunar$shaderUniforms);
      }

      return var1;
   }
}
