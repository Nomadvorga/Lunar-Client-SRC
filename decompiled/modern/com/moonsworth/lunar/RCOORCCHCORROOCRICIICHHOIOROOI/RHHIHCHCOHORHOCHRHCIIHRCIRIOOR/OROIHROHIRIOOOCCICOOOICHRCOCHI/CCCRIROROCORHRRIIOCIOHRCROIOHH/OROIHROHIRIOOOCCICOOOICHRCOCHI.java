package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.buffers.BufferType;
import com.mojang.blaze3d.buffers.BufferUsage;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.CommandEncoder_v1_21_5;
import com.mojang.blaze3d.systems.CommandEncoder_v26_1;
import com.mojang.blaze3d.systems.GpuDevice_v1_21_5;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderPass_v1_21_5;
import com.mojang.blaze3d.systems.RenderPass_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.commands.RenderPassDescriptor;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.IndexType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.UniformDescription;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicUniforms.Transform;
import net.minecraft.client.renderer.RenderType.CompositeRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.PreparedRenderType.Texture;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureAndSampler;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29
)
public class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private AutoCloseable CCHOORCHIOIHRHORCRIRHCRHHROOHC;
   private AutoCloseable RHHRHOOICOIRIRIRCRHRRIRHICHOOO;
   private HHCOIIRRIHCRORHHOIOOCHHHCHCCRH RORCCHRHRHHOOOCHRHCOOIHCIRCCIR;
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OIOCRRCHHIIOOICRRCOCHOCCOHOIHC;
   private int ICOHIHICIRCHICCCOHRIIOIROOHORO;
   private boolean HICIHIIIIRIIIICCICOOCOCCIRCIOH = true;
   private boolean isInitialized = false;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(
      AutoCloseable var1,
      @Nullable AutoCloseable var2,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var3,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4,
      int var5
   ) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3, var4, var5);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      AutoCloseable var1,
      @Nullable AutoCloseable var2,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var3,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4,
      int var5
   ) {
      if (this.CCHOORCHIOIHRHORCRIRHCRHHROOHC != null) {
         try {
            this.CCHOORCHIOIHRHORCRIRHCRHHROOHC.close();
         } catch (Exception var8) {
            throw new RuntimeException(var8);
         }
      }

      this.CCHOORCHIOIHRHORCRIRHCRHHROOHC = var1;
      this.RORCCHRHRHHOOOCHRHCOOIHCIRCCIR = var3;
      this.ICOHIHICIRCHICCCOHRIIOIROOHORO = var5;
      if (this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO != null) {
         try {
            this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO.close();
         } catch (Exception var7) {
            throw new RuntimeException(var7);
         }
      }

      this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO = var2;
      this.OIOCRRCHHIIOOICRRCOCHOCCOHOIHC = var4;
      this.isInitialized = true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   private RenderPass_v26_1 RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderTarget var1) {
      GpuTextureView var2;
      if (!(
            var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
         && RenderSystem.outputColorTextureOverride$v1_21_6 != null) {
         var2 = RenderSystem.outputColorTextureOverride$v1_21_6;
      } else {
         var2 = var1.getColorTextureView$v1_21_6();
      }

      GpuTextureView var3;
      if (!(
            var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
         && RenderSystem.outputDepthTextureOverride$v1_21_6 != null) {
         var3 = RenderSystem.outputDepthTextureOverride$v1_21_6;
      } else {
         var3 = var1.useDepth$v1_16_1 ? var1.getDepthTextureView$v1_21_6() : null;
      }

      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? RenderSystem.getDevice$v26_1()
            .createCommandEncoder()
            .createRenderPass$v26_2(() -> "VertexBuffer#Draw", var2, Optional.empty(), var3, OptionalDouble.empty())
         : RenderSystem.getDevice$v26_1()
            .createCommandEncoder()
            .createRenderPass$v26_1(() -> "VertexBuffer#Draw", var2, OptionalInt.empty(), var3, OptionalDouble.empty());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private RenderPass RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderTarget var1, boolean var2) {
      com.mojang.renderpearl.api.textures.GpuTextureView var3 = var1.depthFormat$v26_3 != null ? var1.getDepthTextureView$v26_3() : null;
      if (!(
            var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
         && CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIORRRIIORRRIHCIIIHRIOCRRRCHHH != null) {
         var3 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIORRRIIORRRIHCIIIHRIOCRRRCHHH;
      }

      if (var2) {
         return RenderSystem.getDevice$v26_3()
            .createCommandEncoder()
            .createRenderPass(RenderPassDescriptor.builder(() -> "VertexBuffer#Draw").withDepthAttachment(var3).build());
      } else {
         com.mojang.renderpearl.api.textures.GpuTextureView var4 = var1.getColorTextureView$v26_3();
         if (!(
               var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
            )
            && CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROHIOHCOORORRIRHHOCIHCOHRCHO != null) {
            var4 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROHIOHCOORORRIRHHOCIHCOHRCHO;
         }

         return RenderSystem.getDevice$v26_3()
            .createCommandEncoder()
            .createRenderPass(() -> "VertexBuffer#Draw", var4, Optional.empty(), var3, OptionalDouble.empty());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   private RenderPass_v1_21_5 OROIHROHIRIOOOCCICOOOICHRCOCHI(RenderTarget var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         GpuTexture var5 = var1.getColorTexture$v1_21_5();
         GpuTexture var6 = var1.useDepth$v1_16_1 ? var1.getDepthTexture$v1_21_5() : null;
         return RenderSystem.getDevice$v1_21_5().createCommandEncoder().createRenderPass$v1_21_5(var5, OptionalInt.empty(), var6, OptionalDouble.empty());
      } else {
         GpuTextureView var2;
         if (!(
               var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
            )
            && RenderSystem.outputColorTextureOverride$v1_21_6 != null) {
            var2 = RenderSystem.outputColorTextureOverride$v1_21_6;
         } else {
            var2 = var1.getColorTextureView$v1_21_6();
         }

         GpuTextureView var3;
         if (!(
               var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
            )
            && RenderSystem.outputDepthTextureOverride$v1_21_6 != null) {
            var3 = RenderSystem.outputDepthTextureOverride$v1_21_6;
         } else {
            boolean var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? var1.depthFormat$v26_3 != null : var1.useDepth$v1_16_1;
            var3 = var4 ? var1.getDepthTextureView$v1_21_6() : null;
         }

         return RenderSystem.getDevice$v1_21_5()
            .createCommandEncoder()
            .createRenderPass$v1_21_6(() -> "VertexBuffer#Draw", var2, OptionalInt.empty(), var3, OptionalDouble.empty());
      }
   }

   public void bridge$draw(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2
   ) {
      if (!this.isInitialized) {
         throw new RuntimeException("Tried to draw uninitialized buffer!");
      } else {
         OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = this.ORORORHRIOCROHOOHOIOHHICOOOHIO();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = var2.bridge$getRenderPipeline();
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var6 = com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI(
               com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class
            )
            .map(var1x -> var1x.lunar$unwrapRenderType(var2))
            .orElse(var2);
         RenderTarget var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var4 = (RenderTarget)var6.bridge$getRenderTarget();
            if (var4 == null) {
               var4 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var4 = ((RenderType)var2).state.outputTarget$v1_21_11.getRenderTarget();
         } else if (var6 instanceof CompositeRenderType var7) {
            var4 = var7.state.outputState.getRenderTarget$v1_21_5();
         } else {
            var4 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
         }

         Object var26 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            RenderPipeline var8 = (RenderPipeline)var5;

            for (UniformDescription var10 : BindGroupLayout.flattenUniforms(var8.getBindGroupLayouts())) {
               if ("DynamicTransforms".equals(var10.name())) {
                  Vector4f var11 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                     .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
                  Vector3f var12 = new Vector3f();
                  var26 = RenderSystem.getDynamicUniforms$v26_3()
                     .writeTransform(
                        (Matrix4f)var1, var11 == null ? new Vector4f(1.0F) : var11, var12, ((RenderType)var2).state.textureTransform.createMatrix$v26_2()
                     );
                  break;
               }
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
            com.mojang.blaze3d.pipeline.RenderPipeline var27 = (com.mojang.blaze3d.pipeline.RenderPipeline)var5;

            for (com.mojang.blaze3d.pipeline.BindGroupLayout.UniformDescription var37 : com.mojang.blaze3d.pipeline.BindGroupLayout.flattenUniforms(
               var27.getBindGroupLayouts$v26_2()
            )) {
               if ("DynamicTransforms".equals(var37.name())) {
                  Vector4f var42 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                     .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
                  Vector3f var50 = new Vector3f();
                  var26 = RenderSystem.getDynamicUniforms$v1_21_6()
                     .writeTransform$v26_2(
                        (Matrix4f)var1, var42 == null ? new Vector4f(1.0F) : var42, var50, ((RenderType)var2).state.textureTransform.createMatrix$v26_2()
                     );
                  break;
               }
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            com.mojang.blaze3d.pipeline.RenderPipeline var28 = (com.mojang.blaze3d.pipeline.RenderPipeline)var5;

            for (com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription var38 : var28.getUniforms$v1_21_5()) {
               if ("DynamicTransforms".equals(var38.name())) {
                  Vector4f var43 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                     .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
                  Vector3f var51 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? new Vector3f() : RenderSystem.getModelOffset$v1_21_5();
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                     var26 = RenderSystem.getDynamicUniforms$v1_21_6()
                        .writeTransform$v1_21_11(
                           (Matrix4f)var1, var43 == null ? new Vector4f(1.0F) : var43, var51, ((RenderType)var2).state.textureTransform.getMatrix$v1_21_11()
                        );
                  } else {
                     var26 = RenderSystem.getDynamicUniforms$v1_21_6()
                        .writeTransform$v1_21_6(
                           (Matrix4f)var1,
                           var43 == null ? new Vector4f(1.0F) : var43,
                           var51,
                           RenderSystem.getTextureMatrix$v1_19_3(),
                           RenderSystem.getShaderLineWidth$v1_17_0()
                        );
                  }
                  break;
               }
            }
         }

         Object var29;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            Minecraft var32 = Minecraft.getInstance();
            var29 = ((RenderType)var2)
               .state
               .prepareTextures$v26_3(
                  var32.getTextureManager(),
                  RenderSystem.getSamplerCache$v1_21_11(),
                  var32.gameRenderer.overlayTexture().getTextureView$v26_3(),
                  var32.gameRenderer.lightmap$v26_3()
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
            Minecraft var33 = Minecraft.getInstance();
            var29 = ((RenderType)var2)
               .state
               .prepareTextures$v26_2(
                  var33.getTextureManager(),
                  RenderSystem.getSamplerCache$v1_21_11(),
                  var33.gameRenderer.overlayTexture().getTextureView$v1_21_11(),
                  var33.gameRenderer.lightmap$v26_1()
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var29 = ((RenderType)var2).state.getTextures$v1_21_11();
         } else {
            var29 = null;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            RenderPipeline var34 = (RenderPipeline)var5;
            RenderPass var39;
            boolean var44;
            if (((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_3()
                  .createCommandEncoder())
               .bridge$isInRenderPass()) {
               var39 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_3()
                     .createCommandEncoder())
                  .lunar$getActiveRenderPass();
               var44 = false;
            } else {
               var39 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var34.getColorTargetStates().isEmpty());
               var44 = true;
            }

            try {
               var39.setPipeline(RenderSystem.getCompiledPipeline$v26_3(var34));
               var39.setVertexBuffer(0, ((GpuBuffer)this.CCHOORCHIOIHRHORCRIRHCRHHROOHC).slice());
               ScissorState var52 = RenderSystem.scissorStateForRenderTypeDraws$v1_21_6;
               if (var52.enabled) {
                  var39.enableScissor(var52.x$v1_21_6(), var52.y$v1_21_6(), var52.width$v1_21_6(), var52.height$v1_21_6());
               }

               for (Texture var14 : (List)var29) {
                  var39.setUniform(var14.name(), var14.textureView$v26_3(), var14.sampler$v26_3());
               }

               var39.setIndexBuffer((GpuBuffer)var3.OIROIHRHRHRRROIOOOCHHIHCRRORIR(), (IndexType)var3.ROCCRCHOOHOHHICIICOIRHOOHROIHC());
               Matrix4fStack var59 = RenderSystem.getModelViewStack$v1_20_5();
               var59.pushMatrix();
               var59.set((Matrix4f)var1);
               RenderSystem.bindDefaultUniforms$v26_3(var39);
               if (var26 != null) {
                  var39.setUniform("DynamicTransforms", (GpuBufferSlice)var26);
               }

               var39.drawIndexed(this.ICOHIHICIRCHICCCOHRIIOIROOHORO, 1, 0, 0, 0);
               var59.popMatrix();
            } finally {
               if (var44) {
                  var39.close();
               }
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            com.mojang.blaze3d.pipeline.RenderPipeline var35 = (com.mojang.blaze3d.pipeline.RenderPipeline)var5;
            RenderPass_v26_1 var40 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4);

            try {
               var40.setPipeline(var35);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
                  var40.setVertexBuffer$v26_2(0, ((com.mojang.blaze3d.buffers.GpuBuffer)this.CCHOORCHIOIHRHORCRIRHCRHHROOHC).slice$v1_21_6());
               } else {
                  var40.setVertexBuffer$v26_1(0, (com.mojang.blaze3d.buffers.GpuBuffer)this.CCHOORCHIOIHRHORCRIRHCRHHROOHC);
               }

               ScissorState var45 = RenderSystem.scissorStateForRenderTypeDraws$v1_21_6;
               if (var45.enabled) {
                  var40.enableScissor(var45.x$v1_21_6(), var45.y$v1_21_6(), var45.width$v1_21_6(), var45.height$v1_21_6());
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
                  for (Texture var61 : (List)var29) {
                     var40.bindTexture(var61.name(), var61.textureView$v26_2(), var61.sampler$v26_2());
                  }
               } else {
                  for (Entry var60 : ((Map)var29).entrySet()) {
                     var40.bindTexture((String)var60.getKey(), ((TextureAndSampler)var60.getValue()).textureView, ((TextureAndSampler)var60.getValue()).sampler);
                  }
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  var40.setIndexBuffer$v26_2(
                     (com.mojang.blaze3d.buffers.GpuBuffer)var3.OIROIHRHRHRRROIOOOCHHIHCRRORIR(),
                     (com.mojang.blaze3d.IndexType)var3.ROCCRCHOOHOHHICIICOIRHOOHROIHC()
                  );
               } else {
                  var40.setIndexBuffer$v26_1(
                     (com.mojang.blaze3d.buffers.GpuBuffer)var3.OIROIHRHRHRRROIOOOCHHIHCRRORIR(),
                     (com.mojang.blaze3d.vertex.VertexFormat.IndexType)var3.ROCCRCHOOHOHHICIICOIRHOOHROIHC()
                  );
               }

               Matrix4fStack var55 = RenderSystem.getModelViewStack$v1_20_5();
               var55.pushMatrix();
               var55.set((Matrix4f)var1);
               RenderSystem.bindDefaultUniforms$v26_1(var40);
               if (var26 != null) {
                  var40.setUniform("DynamicTransforms", (com.mojang.blaze3d.buffers.GpuBufferSlice)var26);
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  var40.drawIndexed$v26_2(this.ICOHIHICIRCHICCCOHRIIOIROOHORO, 1, 0, 0, 0);
               } else {
                  var40.drawIndexed$v26_1(0, 0, this.ICOHIHICIRCHICCCOHRIIOIROOHORO, 0);
               }

               var55.popMatrix();
            } catch (Throwable var24) {
               if (var40 != null) {
                  try {
                     var40.close();
                  } catch (Throwable var22) {
                     var24.addSuppressed(var22);
                  }
               }

               throw var24;
            }

            if (var40 != null) {
               var40.close();
            }
         } else {
            com.mojang.blaze3d.pipeline.RenderPipeline var36 = (com.mojang.blaze3d.pipeline.RenderPipeline)var5;
            RenderPass_v1_21_5 var41 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var4);

            try {
               var41.setPipeline(var36);
               var41.setVertexBuffer(0, (com.mojang.blaze3d.buffers.GpuBuffer)this.CCHOORCHIOIHRHORCRIRHCRHHROOHC);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  ScissorState var46 = RenderSystem.scissorStateForRenderTypeDraws$v1_21_6;
                  if (var46.enabled) {
                     var41.enableScissor(var46.x$v1_21_6(), var46.y$v1_21_6(), var46.width$v1_21_6(), var46.height$v1_21_6());
                  }
               } else if (RenderSystem.SCISSOR_STATE$v1_21_5.enabled) {
                  var41.enableScissor$v1_21_5(RenderSystem.SCISSOR_STATE$v1_21_5);
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
                  for (Entry var58 : ((Map)var29).entrySet()) {
                     var41.bindTexture$v1_21_11(
                        (String)var58.getKey(), ((TextureAndSampler)var58.getValue()).textureView, ((TextureAndSampler)var58.getValue()).sampler
                     );
                  }
               } else {
                  for (int var47 = 0; var47 < 12; var47++) {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        GpuTextureView var56 = RenderSystem.getShaderTexture$v1_21_6(var47);
                        if (var56 != null) {
                           var41.bindSampler$v1_21_6("Sampler" + var47, var56);
                        }
                     } else {
                        GpuTexture var57 = RenderSystem.getShaderTexture$v1_21_5(var47);
                        if (var57 != null) {
                           var41.bindSampler$v1_21_5("Sampler" + var47, var57);
                        }
                     }
                  }
               }

               var41.setIndexBuffer(
                  (com.mojang.blaze3d.buffers.GpuBuffer)var3.OIROIHRHRHRRROIOOOCHHIHCRRORIR(),
                  (com.mojang.blaze3d.vertex.VertexFormat.IndexType)var3.ROCCRCHOOHOHHICIICOIRHOOHROIHC()
               );
               Matrix4fStack var49 = RenderSystem.getModelViewStack$v1_20_5();
               var49.pushMatrix();
               var49.set((Matrix4f)var1);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  RenderSystem.bindDefaultUniforms$v1_21_6(var41);
                  if (var26 != null) {
                     var41.setUniform$v1_21_6("DynamicTransforms", (com.mojang.blaze3d.buffers.GpuBufferSlice)var26);
                  }
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  var41.drawIndexed$v1_21_6(0, 0, this.ICOHIHICIRCHICCCOHRIIOIROOHORO, 1);
               } else {
                  var41.drawIndexed$v1_21_5(0, this.ICOHIHICIRCHICCCOHRIIOIROOHORO);
               }

               var49.popMatrix();
            } catch (Throwable var25) {
               if (var41 != null) {
                  try {
                     var41.close();
                  } catch (Throwable var21) {
                     var25.addSuppressed(var21);
                  }
               }

               throw var25;
            }

            if (var41 != null) {
               var41.close();
            }
         }
      }
   }

   private OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORORORHRIOCROHOOHOIOHHICOOOHIO() {
      if (this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            return new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.OIOCRRCHHIIOOICRRCOCHOCCOHOIHC)
            );
         } else {
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39
               ? new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(this.OIOCRRCHHIIOOICRRCOCHOCCOHOIHC)
               )
               : new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.OIOCRRCHHIIOOICRRCOCHOCCOHOIHC)
               );
         }
      } else {
         this.HICIHIIIIRIIIICCICOOCOCCIRCIOH = false;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            AutoStorageIndexBuffer var3 = RenderSystem.getSequentialBuffer$v26_3(
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(this.RORCCHRHRHHOOOCHRHCOOIHCIRCCIR.bridge$getVertexFormatMode())
            );
            return new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var3.getBuffer$v26_3(this.ICOHIHICIRCHICCCOHRIIOIROOHORO), var3.type$v26_3()
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
            AutoStorageIndexBuffer var2 = RenderSystem.getSequentialBuffer$v26_2(
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.RORCCHRHRHHOOOCHRHCOOIHCIRCCIR.bridge$getVertexFormatMode())
            );
            return new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2.getBuffer$v1_21_5(this.ICOHIHICIRCHICCCOHRIIOIROOHORO), var2.type$v26_2()
            );
         } else {
            AutoStorageIndexBuffer var1 = RenderSystem.getSequentialBuffer$v1_19_pre(
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RORCCHRHRHHOOOCHRHCOOIHCIRCCIR.bridge$getVertexFormatMode())
            );
            return new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1.getBuffer$v1_21_5(this.ICOHIHICIRCHICCCOHRIIOIROOHORO), var1.type$v1_17_0()
            );
         }
      }
   }

   public static void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var0,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1
   ) {
      if (!var1.isEmpty()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            ORHIICHHOORORCHROCCICIIICCRHHI(var0, var1);
         } else {
            CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0, var1);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private static void ORHIICHHOORORCHROCCICIIICCRHHI(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var0,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1
   ) {
      OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
               0
            ))
            .OIHORHIRIRCOROHIIOROIOCOICIRRH()
      );
      RenderPipeline var3 = (RenderPipeline)var0.bridge$getRenderPipeline();
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var4 = com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI(
            com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class
         )
         .map(var1x -> var1x.lunar$unwrapRenderType(var0))
         .orElse(var0);
      RenderSetup var5 = ((RenderType)var0).state;
      RenderTarget var6 = (RenderTarget)var4.bridge$getRenderTarget();
      if (var6 == null) {
         var6 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
      }

      GpuBufferSlice[] var7 = null;

      for (UniformDescription var9 : BindGroupLayout.flattenUniforms(var3.getBindGroupLayouts())) {
         if ("DynamicTransforms".equals(var9.name())) {
            var7 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var1);
            break;
         }
      }

      Minecraft var20 = Minecraft.getInstance();
      List var21 = var5.prepareTextures$v26_3(
         var20.getTextureManager(),
         RenderSystem.getSamplerCache$v1_21_11(),
         var20.gameRenderer.overlayTexture().getTextureView$v26_3(),
         var20.gameRenderer.lightmap$v26_3()
      );
      Matrix4fStack var10 = RenderSystem.getModelViewStack$v1_20_5();

      for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 : var1) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12.OIHORHIRIRCOROHIIOROIOCOICIRRH()).ORORORHRIOCROHOOHOIOHHICOOOHIO();
      }

      RenderPass var22;
      boolean var23;
      if (((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_3()
            .createCommandEncoder())
         .bridge$isInRenderPass()) {
         var22 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_3()
               .createCommandEncoder())
            .lunar$getActiveRenderPass();
         var23 = false;
      } else {
         var22 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var3.getColorTargetStates().isEmpty());
         var23 = true;
      }

      try {
         var22.setPipeline(RenderSystem.getCompiledPipeline$v26_3(var3));
         ScissorState var13 = RenderSystem.scissorStateForRenderTypeDraws$v1_21_6;
         if (var13.enabled) {
            var22.enableScissor(var13.x$v1_21_6(), var13.y$v1_21_6(), var13.width$v1_21_6(), var13.height$v1_21_6());
         }

         for (Texture var15 : var21) {
            var22.setUniform(var15.name(), var15.textureView$v26_3(), var15.sampler$v26_3());
         }

         RenderSystem.bindDefaultUniforms$v26_3(var22);

         for (int var24 = 0; var24 < var1.size(); var24++) {
            OROIHROHIRIOOOCCICOOOICHRCOCHI var25 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                     var24
                  ))
                  .OIHORHIRIRCOROHIIOROIOCOICIRRH()
            );
            OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var16 = var25.ORORORHRIOCROHOOHOIOHHICOOOHIO();
            var22.setVertexBuffer(0, ((GpuBuffer)var25.CCHOORCHIOIHRHORCRIRHCRHHROOHC).slice());
            var22.setIndexBuffer((GpuBuffer)var16.OIROIHRHRHRRROIOOOCHHIHCRRORIR(), (IndexType)var16.ROCCRCHOOHOHHICIICOIRHOOHROIHC());
            var10.pushMatrix();
            var10.set(
               (Matrix4f)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                     var24
                  ))
                  .OHICRIROCCIICCHCOOOCROORHHOCRI()
            );
            if (var7 != null) {
               var22.setUniform("DynamicTransforms", var7[var24]);
            }

            var22.drawIndexed(var25.ICOHIHICIRCHICCCOHRIIOIROOHORO, 1, 0, 0, 0);
            var10.popMatrix();
         }
      } finally {
         if (var23) {
            var22.close();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   private static void CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var0,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1
   ) {
      OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
               0
            ))
            .OIHORHIRIRCOROHIIOROIOCOICIRRH()
      );
      com.mojang.blaze3d.pipeline.RenderPipeline var3 = (com.mojang.blaze3d.pipeline.RenderPipeline)var0.bridge$getRenderPipeline();
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var4 = com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI(
            com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class
         )
         .map(var1x -> var1x.lunar$unwrapRenderType(var0))
         .orElse(var0);
      RenderTarget var5;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var5 = ((RenderType)var0).state.outputTarget$v1_21_11.getRenderTarget();
      } else if (var4 instanceof CompositeRenderType var6) {
         var5 = var6.state.outputState.getRenderTarget$v1_21_5();
      } else {
         var5 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
      }

      com.mojang.blaze3d.buffers.GpuBufferSlice[] var19 = null;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3)) {
         var19 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1);
      }

      Object var7;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         Minecraft var8 = Minecraft.getInstance();
         RenderSetup var9 = ((RenderType)var0).state;
         var7 = var9.prepareTextures$v26_2(
            var8.getTextureManager(),
            RenderSystem.getSamplerCache$v1_21_11(),
            var8.gameRenderer.overlayTexture().getTextureView$v1_21_11(),
            var8.gameRenderer.lightmap$v26_1()
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var7 = ((RenderType)var0).state.getTextures$v1_21_11();
      } else {
         var7 = null;
      }

      Matrix4fStack var20 = RenderSystem.getModelViewStack$v1_20_5();

      for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 : var1) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10.OIHORHIRIRCOROHIIOROIOCOICIRRH()).ORORORHRIOCROHOOHOIOHHICOOOHIO();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         RenderPass_v26_1 var22 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5);

         try {
            var22.setPipeline(var3);
            ScissorState var24 = RenderSystem.scissorStateForRenderTypeDraws$v1_21_6;
            if (var24.enabled) {
               var22.enableScissor(var24.x$v1_21_6(), var24.y$v1_21_6(), var24.width$v1_21_6(), var24.height$v1_21_6());
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
               for (Texture var35 : (List)var7) {
                  var22.bindTexture(var35.name(), var35.textureView$v26_2(), var35.sampler$v26_2());
               }
            } else {
               Map var11 = (Map)var7;

               for (Entry var13 : var11.entrySet()) {
                  TextureAndSampler var14 = (TextureAndSampler)var13.getValue();
                  var22.bindTexture((String)var13.getKey(), var14.textureView, var14.sampler);
               }
            }

            RenderSystem.bindDefaultUniforms$v26_1(var22);

            for (int var30 = 0; var30 < var1.size(); var30++) {
               OROIHROHIRIOOOCCICOOOICHRCOCHI var36 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                        var30
                     ))
                     .OIHORHIRIRCOROHIIOROIOCOICIRRH()
               );
               OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var39 = var36.ORORORHRIOCROHOOHOIOHHICOOOHIO();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
                  var22.setVertexBuffer$v26_2(0, ((com.mojang.blaze3d.buffers.GpuBuffer)var36.CCHOORCHIOIHRHORCRIRHCRHHROOHC).slice$v1_21_6());
                  var22.setIndexBuffer$v26_2(
                     (com.mojang.blaze3d.buffers.GpuBuffer)var39.OIROIHRHRHRRROIOOOCHHIHCRRORIR(),
                     (com.mojang.blaze3d.IndexType)var39.ROCCRCHOOHOHHICIICOIRHOOHROIHC()
                  );
               } else {
                  var22.setVertexBuffer$v26_1(0, (com.mojang.blaze3d.buffers.GpuBuffer)var36.CCHOORCHIOIHRHORCRIRHCRHHROOHC);
                  var22.setIndexBuffer$v26_1(
                     (com.mojang.blaze3d.buffers.GpuBuffer)var39.OIROIHRHRHRRROIOOOCHHIHCRRORIR(),
                     (com.mojang.blaze3d.vertex.VertexFormat.IndexType)var39.ROCCRCHOOHOHHICIICOIRHOOHROIHC()
                  );
               }

               var20.pushMatrix();
               var20.set(
                  (Matrix4f)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                        var30
                     ))
                     .OHICRIROCCIICCHCOOOCROORHHOCRI()
               );
               if (var19 != null) {
                  var22.setUniform("DynamicTransforms", var19[var30]);
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
                  var22.drawIndexed$v26_2(var36.ICOHIHICIRCHICCCOHRIIOIROOHORO, 1, 0, 0, 0);
               } else {
                  var22.drawIndexed$v26_1(0, 0, var36.ICOHIHICIRCHICCCOHRIIOIROOHORO, 0);
               }

               var20.popMatrix();
            }
         } catch (Throwable var17) {
            if (var22 != null) {
               try {
                  var22.close();
               } catch (Throwable var16) {
                  var17.addSuppressed(var16);
               }
            }

            throw var17;
         }

         if (var22 != null) {
            var22.close();
         }
      } else {
         RenderPass_v1_21_5 var23 = var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5);

         try {
            var23.setPipeline(var3);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               ScissorState var25 = RenderSystem.scissorStateForRenderTypeDraws$v1_21_6;
               if (var25.enabled) {
                  var23.enableScissor(var25.x$v1_21_6(), var25.y$v1_21_6(), var25.width$v1_21_6(), var25.height$v1_21_6());
               }
            } else if (RenderSystem.SCISSOR_STATE$v1_21_5.enabled) {
               var23.enableScissor$v1_21_5(RenderSystem.SCISSOR_STATE$v1_21_5);
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
               Map var27 = (Map)var7;

               for (Entry var37 : var27.entrySet()) {
                  TextureAndSampler var40 = (TextureAndSampler)var37.getValue();
                  var23.bindTexture$v1_21_11((String)var37.getKey(), var40.textureView, var40.sampler);
               }
            } else {
               for (int var26 = 0; var26 < 12; var26++) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                     GpuTextureView var31 = RenderSystem.getShaderTexture$v1_21_6(var26);
                     if (var31 != null) {
                        var23.bindSampler$v1_21_6("Sampler" + var26, var31);
                     }
                  } else {
                     GpuTexture var32 = RenderSystem.getShaderTexture$v1_21_5(var26);
                     if (var32 != null) {
                        var23.bindSampler$v1_21_5("Sampler" + var26, var32);
                     }
                  }
               }
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               RenderSystem.bindDefaultUniforms$v1_21_6(var23);
            }

            for (int var28 = 0; var28 < var1.size(); var28++) {
               OROIHROHIRIOOOCCICOOOICHRCOCHI var34 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                        var28
                     ))
                     .OIHORHIRIRCOROHIIOROIOCOICIRRH()
               );
               OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var38 = var34.ORORORHRIOCROHOOHOIOHHICOOOHIO();
               var23.setVertexBuffer(0, (com.mojang.blaze3d.buffers.GpuBuffer)var34.CCHOORCHIOIHRHORCRIRHCRHHROOHC);
               var23.setIndexBuffer(
                  (com.mojang.blaze3d.buffers.GpuBuffer)var38.OIROIHRHRHRRROIOOOCHHIHCRRORIR(),
                  (com.mojang.blaze3d.vertex.VertexFormat.IndexType)var38.ROCCRCHOOHOHHICIICOIRHOOHROIHC()
               );
               var20.pushMatrix();
               var20.set(
                  (Matrix4f)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                        var28
                     ))
                     .OHICRIROCCIICCHCOOOCROORHHOCRI()
               );
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var19 != null) {
                  var23.setUniform$v1_21_6("DynamicTransforms", var19[var28]);
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  var23.drawIndexed$v1_21_6(0, 0, var34.ICOHIHICIRCHICCCOHRIIOIROOHORO, 1);
               } else {
                  var23.drawIndexed$v1_21_5(0, var34.ICOHIHICIRCHICCCOHRIIOIROOHORO);
               }

               var20.popMatrix();
            }
         } catch (Throwable var18) {
            if (var23 != null) {
               try {
                  var23.close();
               } catch (Throwable var15) {
                  var18.addSuppressed(var15);
               }
            }

            throw var18;
         }

         if (var23 != null) {
            var23.close();
         }
      }
   }

   private static OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      if (var0 instanceof com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
         )
       {
         var0 = var1.CIIOIOHORHORRCIRCIRICRROIOHRHC();
      }

      return (OROIHROHIRIOOOCCICOOOICHRCOCHI)var0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   private static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.mojang.blaze3d.pipeline.RenderPipeline var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         for (com.mojang.blaze3d.pipeline.BindGroupLayout.UniformDescription var3 : com.mojang.blaze3d.pipeline.BindGroupLayout.flattenUniforms(
            var0.getBindGroupLayouts$v26_2()
         )) {
            if ("DynamicTransforms".equals(var3.name())) {
               return true;
            }
         }
      } else {
         for (com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription var5 : var0.getUniforms$v1_21_5()) {
            if ("DynamicTransforms".equals(var5.name())) {
               return true;
            }
         }
      }

      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   private static com.mojang.blaze3d.buffers.GpuBufferSlice[] CCCRIROROCORHRRIIOCIOHRCROIOHH(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var0,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1
   ) {
      Vector4f var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
      Vector4f var3 = var2 == null ? new Vector4f(1.0F) : var2;
      Vector3f var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? new Vector3f() : RenderSystem.getModelOffset$v1_21_5();
      Transform[] var5 = new Transform[var1.size()];
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         RenderType var6 = (RenderType)var0;
         Matrix4f var7;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
            var7 = var6.state.textureTransform.createMatrix$v26_2();
         } else {
            var7 = var6.state.textureTransform.getMatrix$v1_21_11();
         }

         for (int var8 = 0; var8 < var5.length; var8++) {
            var5[var8] = Transform.newInstance$v1_21_11(
               (Matrix4f)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                     var8
                  ))
                  .OHICRIROCCIICCHCOOOCROORHHOCRI(),
               var3,
               var4,
               var7
            );
         }
      } else {
         Matrix4f var9 = RenderSystem.getTextureMatrix$v1_19_3();
         float var10 = RenderSystem.getShaderLineWidth$v1_17_0();

         for (int var11 = 0; var11 < var5.length; var11++) {
            var5[var11] = Transform.newInstance$v1_21_6(
               (Matrix4f)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                     var11
                  ))
                  .OHICRIROCCIICCHCOOOCROORHHOCRI(),
               var3,
               var4,
               var9,
               var10
            );
         }
      }

      return RenderSystem.getDynamicUniforms$v1_21_6().writeTransforms(var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private static GpuBufferSlice[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RenderSetup var0,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1
   ) {
      Vector4f var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
      Vector4f var3 = var2 == null ? new Vector4f(1.0F) : var2;
      Vector3f var4 = new Vector3f();
      Matrix4f var5 = var0.textureTransform.createMatrix$v26_2();
      net.minecraft.client.renderer.DynamicGpuData.Transform[] var6 = new net.minecraft.client.renderer.DynamicGpuData.Transform[var1.size()];

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = net.minecraft.client.renderer.DynamicGpuData.Transform.newInstance(
            (Matrix4f)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
                  var7
               ))
               .OHICRIROCCIICCHCOOOCROORHHOCRI(),
            var3,
            var4,
            var5
         );
      }

      return RenderSystem.getDynamicUniforms$v26_3().writeTransforms(var6);
   }

   public ORHIICHHOORORCHROCCICIIICCRHHI bridge$getVertexFormat() {
      return this.RORCCHRHRHHOOOCHRHCOOIHCIRCCIR.bridge$getVertexFormat();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getVertexFormatMode() {
      return this.RORCCHRHRHHOOOCHRHCOOIHCIRCCIR.bridge$getVertexFormatMode();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getIndexType() {
      return this.OIOCRRCHHIIOOICRRCOCHOCCOHOIHC;
   }

   public void bridge$close() {
      try {
         this.CCHOORCHIOIHRHORCRIRHCRHHROOHC.close();
      } catch (Exception var3) {
         throw new RuntimeException(var3);
      }

      if (this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO != null && this.HICIHIIIIRIIIICCICOOCOCCIRCIOH) {
         try {
            this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO.close();
         } catch (Exception var2) {
            throw new RuntimeException(var2);
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getVertexBuffer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.CCHOORCHIOIHRHORCRIRHCRHHROOHC;
   }

   public void bridge$uploadWithBuffers(Object var1, ByteBuffer var2, ByteBuffer var3, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuBuffer var10 = null;
         GpuDevice var11 = RenderSystem.getDevice$v26_3();
         if (var3 != null) {
            var10 = var11.createBuffer(
               () -> "Recorded IBO",
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_INDEX
                  | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
               var3
            );
         }

         GpuBuffer var15 = var11.createBuffer(
            () -> "Recorded VBO",
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_VERTEX
               | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
            var2
         );
         DrawState var8 = ((MeshData)var1).drawState();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var15, var10, var4, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8.indexType$v26_3()), var8.indexCount()
         );
      } else {
         Object var5 = null;
         com.mojang.blaze3d.buffers.GpuBuffer var6 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            GpuDevice_v26_1 var7 = RenderSystem.getDevice$v26_1();
            if (var3 != null) {
               var6 = var7.createBuffer(
                  () -> "Recorded IBO",
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_INDEX
                     | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
                  var3
               );
            }

            var5 = var7.createBuffer(
               () -> "Recorded VBO",
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_VERTEX
                  | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
               var2
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            GpuDevice_v1_21_5 var12 = RenderSystem.getDevice$v1_21_5();
            if (var3 != null) {
               var6 = var12.createBuffer$v1_21_6(
                  () -> "Recorded IBO",
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_INDEX
                     | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
                  var3
               );
            }

            var5 = var12.createBuffer$v1_21_6(
               () -> "Recorded VBO",
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_VERTEX
                  | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
               var2
            );
         } else {
            GpuDevice_v1_21_5 var13 = RenderSystem.getDevice$v1_21_5();
            if (var3 != null) {
               var6 = var13.createBuffer$v1_21_5(() -> "Recorded IBO", BufferType.INDICES, BufferUsage.DYNAMIC_WRITE, var3);
            }

            var5 = var13.createBuffer$v1_21_5(() -> "Recorded VBO", BufferType.VERTICES, BufferUsage.DYNAMIC_WRITE, var2);
         }

         DrawState var14 = ((MeshData)var1).drawState();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (AutoCloseable)var5, var6, var4, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14.indexType$v26_2()), var14.indexCount()
            );
         } else {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (AutoCloseable)var5, var6, var4, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14.indexType$v1_21_0()), var14.indexCount()
            );
         }
      }
   }

   public void bridge$updateIndexBuffer(ByteBuffer var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         CommandEncoder var2 = RenderSystem.getDevice$v26_3().createCommandEncoder();
         var2.writeToBuffer(((GpuBuffer)this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO).slice(0L, (long)var1.remaining()), var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         CommandEncoder_v26_1 var3 = RenderSystem.getDevice$v26_1().createCommandEncoder();
         var3.writeToBuffer(((com.mojang.blaze3d.buffers.GpuBuffer)this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO).slice$v1_21_11(0L, (long)var1.remaining()), var1);
      } else {
         CommandEncoder_v1_21_5 var4 = RenderSystem.getDevice$v1_21_5().createCommandEncoder();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
            var4.writeToBuffer$v1_21_6(
               ((com.mojang.blaze3d.buffers.GpuBuffer)this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO).slice$v1_21_11(0L, (long)var1.remaining()), var1
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var4.writeToBuffer$v1_21_6(((com.mojang.blaze3d.buffers.GpuBuffer)this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO).slice$v1_21_6(0, var1.remaining()), var1);
         } else {
            var4.writeToBuffer$v1_21_5((com.mojang.blaze3d.buffers.GpuBuffer)this.RHHRHOOICOIRIRIRCRHRRIRHICHOOO, var1, 0);
         }
      }
   }

   private static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final Object OHOCOOCIHHIRCCIIORROHHHRCCHIHO;
      private final Object type;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, Object var2) {
         this.OHOCOOCIHHIRCCIIORROHHHRCCHIHO = var1;
         this.type = var2;
      }

      public Object OIROIHRHRHRRROIOOOCHHIHCRRORIR() {
         return this.OHOCOOCIHHIRCCIIORROHHHRCCHIHO;
      }

      public Object ROCCRCHOOHOHHICIICOIRHOOHROIHC() {
         return this.type;
      }
   }
}
