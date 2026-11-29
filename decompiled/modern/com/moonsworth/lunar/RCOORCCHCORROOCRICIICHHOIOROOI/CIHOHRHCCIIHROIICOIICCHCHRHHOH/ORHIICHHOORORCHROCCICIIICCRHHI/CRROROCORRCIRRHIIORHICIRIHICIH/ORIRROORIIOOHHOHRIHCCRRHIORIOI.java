package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import java.util.SortedMap;
import java.util.function.Consumer;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.RenderStateShard.EmptyTextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.ShaderStateShard;
import net.minecraft.client.renderer.RenderStateShard.TextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.TexturingStateShard;
import net.minecraft.client.renderer.RenderStateShard.TransparencyStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer_v1_21_9;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer_v26_2;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({RenderBuffers.class})
public abstract class ORIRROORIIOOHHOHRIHCCRRHIORIOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC {
   @Final
   @Shadow
   public SortedMap<RenderType, BufferBuilder> fixedBuffers$v1_16_1;
   @Mutable
   @Final
   @Shadow
   public BufferSource bufferSource$v1_16_1;
   @Mutable
   @Final
   @Shadow
   public OutlineBufferSource outlineBufferSource$v1_16_1;
   @Unique
   private int lunar$glintColor = -1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH SPRITE_TYPE$v1_17;
   @Unique
   private static final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH BLOCK_OVERLAY;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Unique
   private static RenderType SPRITE_TYPE_COLOR$v1_16;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Unique
   private static RenderType SPRITE_TYPE$v1_16;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH lunar$shinyPotsType;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH lunar$shinyPotsTypeSquare;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH lunar$itemGlintType;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR lunar$bufferSource;

   @Shadow
   public abstract BufferSource bufferSource$v1_16_1();

   @Unique
   private void lunar$createGlintRenderTypes() {
      Identifier var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         var1 = ItemFeatureRenderer_v26_2.ENCHANTED_GLINT_ITEM;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         var1 = ItemFeatureRenderer_v1_21_9.ENCHANTED_GLINT_ITEM$v26_1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         var1 = ItemRenderer.ENCHANTED_GLINT_ITEM$v1_19_4;
      } else {
         var1 = ItemRenderer.ENCHANT_GLINT_LOCATION$v1_16_1;
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         Builder var2 = RenderPipeline.builder(new Snippet[0])
            .withLocation("pipeline/glint")
            .withVertexShader("core/glint")
            .withFragmentShader("core/glint")
            .withBindGroupLayout(BindGroupLayouts.PROJECTION$v26_3)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS$v26_3)
            .withBindGroupLayout(BindGroupLayouts.FOG$v26_3)
            .withBindGroupLayout(BindGroupLayouts.GLOBALS$v26_3)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0$v26_3)
            .withCull(false)
            .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX$v26_3)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
            .withColorTargetState(new ColorTargetState(new BlendFunction(BlendFactor.SRC_COLOR, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE)));
         RenderPipeline var3 = var2.build();
         this.lunar$shinyPotsType = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
            "shinyPots",
            RenderSetupBuilder.newInstance$v26_3(RenderPipelines.GLINT$v26_3)
               .withTexture("Sampler0", var1)
               .setTextureTransform(TextureTransform.GLINT_TEXTURING)
               .createRenderSetup()
         );
         Consumer var4 = var1x -> {
            switch (var1x) {
               case SETUP:
                  if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                        .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                        .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                        .IORHIRHROOCROHCRIIIHIHOOOHRCRR()
                        .get()
                     && this.lunar$glintColor != -1) {
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                        .OCHHHRRCORHOOIICIROCOCIORICCOH(
                           com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(this.lunar$glintColor),
                           com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(this.lunar$glintColor),
                           com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(this.lunar$glintColor),
                           0.101960786F
                        );
                  } else {
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                        .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 0.101960786F);
                  }
                  break;
               case CLEAR:
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                     .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
            }
         };
         if (this.lunar$shinyPotsType instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5
            )
          {
            var5.lunar$appendTask(var4);
         }

         this.lunar$shinyPotsTypeSquare = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
            "shinyPotsSquare",
            RenderSetupBuilder.newInstance$v26_3(var3).withTexture("Sampler0", var1).setTextureTransform(TextureTransform.GLINT_TEXTURING).createRenderSetup()
         );
         if (this.lunar$shinyPotsTypeSquare instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var14
            )
          {
            var14.lunar$appendTask(var4);
         }

         this.lunar$itemGlintType = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
            "lunarItemGlint",
            RenderSetupBuilder.newInstance$v26_3(RenderPipelines.GLINT$v26_3)
               .withTexture("Sampler0", var1)
               .setTextureTransform(TextureTransform.GLINT_TEXTURING)
               .createRenderSetup()
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         com.mojang.blaze3d.pipeline.RenderPipeline.Builder var7;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var7 = com.mojang.blaze3d.pipeline.RenderPipeline.builder$v1_21_5(new com.mojang.blaze3d.pipeline.RenderPipeline.Snippet[0])
               .withLocation("pipeline/glint")
               .withVertexShader("core/glint")
               .withFragmentShader("core/glint")
               .withBindGroupLayout$v26_2(BindGroupLayouts.PROJECTION$v26_2)
               .withBindGroupLayout$v26_2(BindGroupLayouts.DYNAMIC_TRANSFORMS$v26_2)
               .withBindGroupLayout$v26_2(BindGroupLayouts.FOG$v26_2)
               .withBindGroupLayout$v26_2(BindGroupLayouts.GLOBALS$v26_2)
               .withBindGroupLayout$v26_2(BindGroupLayouts.SAMPLER0$v26_2)
               .withCull(false)
               .withVertexBinding$v26_2(0, DefaultVertexFormat.POSITION_TEX$v1_16_1)
               .withPrimitiveTopology$v26_2(com.mojang.blaze3d.PrimitiveTopology.QUADS)
               .withDepthStencilState$v26_1(new com.mojang.blaze3d.pipeline.DepthStencilState(com.mojang.blaze3d.platform.CompareOp.ALWAYS_PASS, false))
               .withColorTargetState$v26_1(
                  new com.mojang.blaze3d.pipeline.ColorTargetState(
                     new com.mojang.blaze3d.pipeline.BlendFunction(
                        com.mojang.blaze3d.platform.BlendFactor.SRC_COLOR,
                        com.mojang.blaze3d.platform.BlendFactor.ONE,
                        com.mojang.blaze3d.platform.BlendFactor.ONE,
                        com.mojang.blaze3d.platform.BlendFactor.ONE
                     )
                  )
               );
         } else {
            var7 = com.mojang.blaze3d.pipeline.RenderPipeline.builder$v1_21_5(
                  new com.mojang.blaze3d.pipeline.RenderPipeline.Snippet[]{
                     RenderPipelines.MATRICES_PROJECTION_SNIPPET$v1_21_6, RenderPipelines.FOG_SNIPPET$v1_21_5, RenderPipelines.GLOBALS_SNIPPET$v1_21_6
                  }
               )
               .withLocation("pipeline/glint")
               .withVertexShader("core/glint")
               .withFragmentShader("core/glint")
               .withSampler$v1_21_5("Sampler0")
               .withCull(false)
               .withVertexFormat$v1_21_5(DefaultVertexFormat.POSITION_TEX$v1_16_1, Mode.QUADS);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
               var7 = var7.withDepthWrite$v1_21_5(false)
                  .withDepthTestFunction$v1_21_5(DepthTestFunction.NO_DEPTH_TEST)
                  .withBlend$v1_21_5(new com.mojang.blaze3d.pipeline.BlendFunction(SourceFactor.SRC_COLOR, DestFactor.ONE, SourceFactor.ONE, DestFactor.ONE));
            } else {
               var7 = var7.withDepthStencilState$v26_1(
                     new com.mojang.blaze3d.pipeline.DepthStencilState(com.mojang.blaze3d.platform.CompareOp.ALWAYS_PASS, false)
                  )
                  .withColorTargetState$v26_1(
                     new com.mojang.blaze3d.pipeline.ColorTargetState(
                        new com.mojang.blaze3d.pipeline.BlendFunction(SourceFactor.SRC_COLOR, DestFactor.ONE, SourceFactor.ONE, DestFactor.ONE)
                     )
                  );
            }
         }

         com.mojang.blaze3d.pipeline.RenderPipeline var10 = var7.build();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            this.lunar$shinyPotsType = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
               "shinyPots",
               RenderSetupBuilder.newInstance$v1_21_11(RenderPipelines.GLINT$v1_21_5)
                  .withTexture("Sampler0", var1)
                  .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                  .createRenderSetup()
            );
            Consumer var12 = var1x -> {
               switch (var1x) {
                  case SETUP:
                     if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                           .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                           .IORHIRHROOCROHCRIIIHIHOOOHRCRR()
                           .get()
                        && this.lunar$glintColor != -1) {
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                           .OCHHHRRCORHOOIICIROCOCIORICCOH(
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(this.lunar$glintColor),
                              0.101960786F
                           );
                     } else {
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                           .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 0.101960786F);
                     }
                     break;
                  case CLEAR:
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                        .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
               }
            };
            if (this.lunar$shinyPotsType instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var15
               )
             {
               var15.lunar$appendTask(var12);
            }

            this.lunar$shinyPotsTypeSquare = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
               "shinyPotsSquare",
               RenderSetupBuilder.newInstance$v1_21_11(var10)
                  .withTexture("Sampler0", var1)
                  .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                  .createRenderSetup()
            );
            if (this.lunar$shinyPotsTypeSquare instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var16
               )
             {
               var16.lunar$appendTask(var12);
            }
         } else {
            CompositeState var13 = RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR((EmptyTextureStateShard)TextureStateShard.newInstance$v1_21_6(var1, true))
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  new TexturingStateShard(
                     "glint_texturing",
                     () -> {
                        HORHHICRICRIRORRRICCCOOHOHHIHI.bridge$setupGlintTexturing(8.0F);
                        if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                              .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                              .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                              .IORHIRHROOCROHCRIIIHIHOOOHRCRR()
                              .get()
                           && this.lunar$glintColor != -1) {
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                              .OCHHHRRCORHOOIICIROCOCIORICCOH(
                                 com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(this.lunar$glintColor),
                                 com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(this.lunar$glintColor),
                                 com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(this.lunar$glintColor),
                                 0.101960786F
                              );
                        } else {
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                              .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 0.101960786F);
                        }
                     },
                     () -> {
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                           .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderSystem.resetTextureMatrix$v1_17_0();
                     }
                  )
               )
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false);
            this.lunar$shinyPotsType = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
               "shinyPots", 256, RenderPipelines.GLINT$v1_21_5, var13
            );
            this.lunar$shinyPotsTypeSquare = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
               "shinyPotsSquare", 256, var10, var13
            );
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         com.mojang.blaze3d.pipeline.RenderPipeline var9 = com.mojang.blaze3d.pipeline.RenderPipeline.builder$v1_21_5(
               new com.mojang.blaze3d.pipeline.RenderPipeline.Snippet[]{
                  RenderPipelines.MATRICES_COLOR_SNIPPET$v1_21_5, RenderPipelines.FOG_NO_COLOR_SNIPPET$v1_21_5
               }
            )
            .withLocation("pipeline/glint")
            .withVertexShader("core/glint")
            .withFragmentShader("core/glint")
            .withSampler$v1_21_5("Sampler0")
            .withUniform$v1_21_5("TextureMat", UniformType.MATRIX4X4$v1_21_5)
            .withUniform$v1_21_5("GlintAlpha", UniformType.FLOAT$v1_21_5)
            .withDepthWrite$v1_21_5(false)
            .withCull(false)
            .withDepthTestFunction$v1_21_5(DepthTestFunction.NO_DEPTH_TEST)
            .withBlend$v1_21_5(com.mojang.blaze3d.pipeline.BlendFunction.GLINT)
            .withVertexFormat$v1_21_5(DefaultVertexFormat.POSITION_TEX$v1_16_1, Mode.QUADS)
            .build();
         CompositeState var11 = RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR((EmptyTextureStateShard)TextureStateShard.newInstance$v1_21_2(var1, TriState.TRUE, false))
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               new TexturingStateShard(
                  "glint_texturing",
                  () -> {
                     HORHHICRICRIRORRRICCCOOHOHHIHI.bridge$setupGlintTexturing(8.0F);
                     if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                           .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                           .IORHIRHROOCROHCRIIIHIHOOOHRCRR()
                           .get()
                        && this.lunar$glintColor != -1) {
                        RenderSystem.setShaderColor$v1_17_0(
                           com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(this.lunar$glintColor),
                           com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(this.lunar$glintColor),
                           com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(this.lunar$glintColor),
                           com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(this.lunar$glintColor)
                        );
                     }
                  },
                  () -> {
                     RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
                     RenderSystem.resetTextureMatrix$v1_17_0();
                  }
               )
            )
            .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false);
         this.lunar$shinyPotsType = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
            "shinyPots", 256, RenderPipelines.GLINT$v1_21_5, var11
         );
         this.lunar$shinyPotsTypeSquare = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
            "shinyPotsSquare", 256, var9, var11
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.lunar$shinyPotsType = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
            "shinyPots",
            DefaultVertexFormat.POSITION_TEX$v1_16_1,
            Mode.QUADS,
            256,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24
                     ? RenderStateShard.RENDERTYPE_GLINT_SHADER$v1_17_0
                     : RenderStateShard.RENDERTYPE_GLINT_DIRECT_SHADER$v1_17_0
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (EmptyTextureStateShard)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
                     ? new TextureStateShard(var1, TriState.TRUE, false)
                     : new TextureStateShard(var1, true, false))
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.COLOR_WRITE$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  TransparencyStateShard.newInstance(
                     "glint_transparency",
                     () -> {
                        RenderSystem.enableBlend$v1_16_1();
                        RenderSystem.blendFunc$v1_16_1(
                           com.mojang.blaze3d.platform.GlStateManager.SourceFactor.SRC_COLOR, com.mojang.blaze3d.platform.GlStateManager.DestFactor.ONE
                        );
                        if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                              .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                              .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                              .IORHIRHROOCROHCRIIIHIHOOOHRCRR()
                              .get()
                           && this.lunar$glintColor != -1) {
                           RenderSystem.setShaderColor$v1_17_0(
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(this.lunar$glintColor)
                           );
                        }

                        if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                           .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                           .RRIHOHIIOROOHRCRCCCRHRROOOCHCC()) {
                           RenderSystem.enableDepthTest$v1_16_1();
                           RenderSystem.depthFunc$v1_16_1(514);
                        }
                     },
                     () -> {
                        RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderSystem.disableBlend$v1_16_1();
                        RenderSystem.defaultBlendFunc$v1_16_1();
                        if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                           .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                           .RRIHOHIIOROOHRCRCCCRHRROOOCHCC()) {
                           RenderSystem.disableDepthTest$v1_16_1();
                           RenderSystem.depthFunc$v1_16_1(515);
                        }
                     }
                  )
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.GLINT_TEXTURING)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_DEPTH_TEST$v1_16_1)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
      } else {
         this.lunar$shinyPotsType = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderType.create$v1_16_1(
            "shinyPots",
            DefaultVertexFormat.POSITION_TEX$v1_16_1,
            7,
            256,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(new TextureStateShard(var1, true, false))
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.COLOR_WRITE$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  new TransparencyStateShard(
                     "glint_transparency",
                     () -> {
                        RenderSystem.enableBlend$v1_16_1();
                        RenderSystem.blendFunc$v1_16_1(768, 1);
                        if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                           .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                           .RRIHOHIIOROOHRCRCCCRHRROOOCHCC()) {
                           RenderSystem.enableDepthTest$v1_16_1();
                           RenderSystem.depthFunc$v1_16_1(514);
                        }
                     },
                     () -> {
                        RenderSystem.disableBlend$v1_16_1();
                        RenderSystem.defaultBlendFunc$v1_16_1();
                        if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                           .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                           .RRIHOHIIOROOHRCRCCCRHRROOOCHCC()) {
                           RenderSystem.disableDepthTest$v1_16_1();
                           RenderSystem.depthFunc$v1_16_1(515);
                        }
                     }
                  )
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  new TexturingStateShard(
                     "glint_texturing",
                     () -> {
                        RenderSystem.matrixMode$v1_16_1(5890);
                        RenderSystem.pushMatrix$v1_16_1();
                        RenderSystem.loadIdentity$v1_16_1();
                        float var1x = (float)Util.getMillis() * 8.0F;
                        RenderSystem.translatef$v1_16_1(-(var1x % 110000.0F / 110000.0F), var1x % 30000.0F / 30000.0F, 0.0F);
                        RenderSystem.rotatef$v1_16_1(10.0F, 0.0F, 0.0F, 1.0F);
                        RenderSystem.scalef$v1_16_1(8.0F, 8.0F, 8.0F);
                        RenderSystem.matrixMode$v1_16_1(5888);
                        if ((Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                              .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                              .HRCCORRROIIIRCCRCCIICIOIIIHRII()
                              .IORHIRHROOCROHCRIIIHIHOOOHRCRR()
                              .get()
                           && this.lunar$glintColor != -1) {
                           RenderSystem.color4f$v1_16_1(
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(this.lunar$glintColor),
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(this.lunar$glintColor)
                           );
                        }
                     },
                     () -> {
                        RenderSystem.color4f$v1_16_1(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderSystem.matrixMode$v1_16_1(5890);
                        RenderSystem.popMatrix$v1_16_1();
                        RenderSystem.matrixMode$v1_16_1(5888);
                     }
                  )
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_DEPTH_TEST$v1_16_1)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 19
   )
   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   public void bridge$injectRenderTypes$v1_16(CallbackInfo var1) {
      this.bridge$injectRenderTypes(this.fixedBuffers$v1_16_1);
      this.bufferSource$v1_16_1 = MultiBufferSource.immediateWithBuffers$v1_16_1(this.fixedBuffers$v1_16_1, BufferBuilder.newInstance$v1_16_1(256));
      this.outlineBufferSource$v1_16_1 = new OutlineBufferSource(this.bufferSource$v1_16_1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20,
      max = 25
   )
   @Inject(
      method = {"lambda$new$1$v1_16_1", "lambda$new$0$v1_21_2"},
      at = {@At(
         target = "Lnet/minecraft/client/renderer/RenderType;waterMask()Lnet/minecraft/client/renderer/RenderType;",
         value = "INVOKE",
         shift = Shift.AFTER
      )}
   )
   private void bridge$injectRenderTypes$v1_20_3(Object2ObjectLinkedOpenHashMap<RenderType, Object> var1, CallbackInfo var2) {
      this.bridge$injectRenderTypes(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @Inject(
      method = {"lambda$new$0$v1_21_2"},
      at = {@At(
         target = "Lnet/minecraft/client/renderer/RenderType;waterMask()Lnet/minecraft/client/renderer/RenderType;",
         value = "INVOKE",
         shift = Shift.AFTER
      )}
   )
   private void bridge$injectRenderTypes$v1_21_2(Object2ObjectLinkedOpenHashMap<RenderType, Object> var1, CallbackInfo var2) {
      this.bridge$injectRenderTypes(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @Inject(
      method = {"lambda$new$0$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;waterMask()Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private void bridge$injectRenderTypes$v1_21_11(Object2ObjectLinkedOpenHashMap var1, CallbackInfo var2) {
      this.bridge$injectRenderTypes(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"<init>(I)V"},
      at = {@At("TAIL")}
   )
   private void bridge$injectRenderTypes$v26_2(int var1, CallbackInfo var2) {
      this.lunar$createGlintRenderTypes();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void bridge$injectRenderTypes(SortedMap var1) {
      this.lunar$createGlintRenderTypes();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var1.put(
            (net.minecraft.client.renderer.rendertype.RenderType)this.lunar$shinyPotsType,
            new ByteBufferBuilder(((net.minecraft.client.renderer.rendertype.RenderType)this.lunar$shinyPotsType).bufferSize$v1_21_11())
         );
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            var1.put(
               (net.minecraft.client.renderer.rendertype.RenderType)this.lunar$shinyPotsTypeSquare,
               new ByteBufferBuilder(((net.minecraft.client.renderer.rendertype.RenderType)this.lunar$shinyPotsTypeSquare).bufferSize$v1_21_11())
            );
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         var1.put((RenderType)this.lunar$shinyPotsType, new ByteBufferBuilder(((RenderType)this.lunar$shinyPotsType).bufferSize()));
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            var1.put((RenderType)this.lunar$shinyPotsTypeSquare, new ByteBufferBuilder(((RenderType)this.lunar$shinyPotsTypeSquare).bufferSize()));
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
            var1.put(EntityRenderDispatcher.SHADOW_RENDER_TYPE$v1_16_1, new ByteBufferBuilder(EntityRenderDispatcher.SHADOW_RENDER_TYPE$v1_16_1.bufferSize()));
         }
      } else {
         var1.put((RenderType)this.lunar$shinyPotsType, BufferBuilder.newInstance$v1_16_1(((RenderType)this.lunar$shinyPotsType).bufferSize()));
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var1.put((RenderType)SPRITE_TYPE$v1_17, BufferBuilder.newInstance$v1_16_1(((RenderType)SPRITE_TYPE$v1_17).bufferSize()));
            var1.put((RenderType)BLOCK_OVERLAY, BufferBuilder.newInstance$v1_16_1(((RenderType)BLOCK_OVERLAY).bufferSize()));
            var1.put(
               EntityRenderDispatcher.SHADOW_RENDER_TYPE$v1_16_1,
               BufferBuilder.newInstance$v1_16_1(EntityRenderDispatcher.SHADOW_RENDER_TYPE$v1_16_1.bufferSize())
            );
         } else {
            var1.put(SPRITE_TYPE$v1_16, BufferBuilder.newInstance$v1_16_1(SPRITE_TYPE$v1_16.bufferSize()));
            var1.put(SPRITE_TYPE_COLOR$v1_16, BufferBuilder.newInstance$v1_16_1(SPRITE_TYPE_COLOR$v1_16.bufferSize()));
            var1.put((RenderType)BLOCK_OVERLAY, BufferBuilder.newInstance$v1_16_1(((RenderType)BLOCK_OVERLAY).bufferSize()));
            var1.put(
               EntityRenderDispatcher.SHADOW_RENDER_TYPE$v1_16_1,
               BufferBuilder.newInstance$v1_16_1(EntityRenderDispatcher.SHADOW_RENDER_TYPE$v1_16_1.bufferSize())
            );
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH bridge$getShinyPotion(
      int var1
   ) {
      this.lunar$glintColor = var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         boolean var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HRCCORRROIIIRCCRCCIICIOIIIHRII()
            .RRIHOHIIOROOHRCRCCCRHRROOOCHCC();
         return var2 ? this.lunar$shinyPotsTypeSquare : this.lunar$shinyPotsType;
      } else {
         return this.lunar$shinyPotsType;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH bridge$getItemGlint() {
      return this.lunar$itemGlintType;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH bridge$getSpriteItemType(
      boolean var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (!var1) {
            throw new IllegalArgumentException("Only colored sprites are supported");
         } else {
            return SPRITE_TYPE$v1_17;
         }
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)(
            var1 ? SPRITE_TYPE_COLOR$v1_16 : SPRITE_TYPE$v1_16
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH bridge$getGuiTextured(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         throw new UnsupportedOperationException();
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderType.guiTextured$v1_21_2(
            (Identifier)var1
         );
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$bufferSource() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         if (this.lunar$bufferSource == null) {
            this.lunar$bufferSource = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
               0, false
            );
         }

         return this.lunar$bufferSource;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.bufferSource$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"close$v26_2"},
      at = {@At("TAIL")}
   )
   private void bridge$close$head(CallbackInfo var1) {
      if (this.lunar$bufferSource != null) {
         this.lunar$bufferSource.close();
      }
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         BLOCK_OVERLAY = null;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         SPRITE_TYPE$v1_17 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
            "itemSprite",
            256,
            RenderPipelines.GUI_TEXTURED$v1_21_5,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (EmptyTextureStateShard)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
                     ? TextureStateShard.newInstance$v1_21_6(TextureAtlas.LOCATION_BLOCKS, false)
                     : TextureStateShard.newInstance$v1_21_2(TextureAtlas.LOCATION_BLOCKS, TriState.FALSE, false))
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_LIGHTMAP)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
         BLOCK_OVERLAY = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
            "block_overlay",
            256,
            RenderPipelines.SECONDARY_BLOCK_OUTLINE$v1_21_5,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         ShaderStateShard var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24
            ? RenderStateShard.POSITION_TEX_SHADER$v1_17_0
            : RenderStateShard.POSITION_COLOR_TEX_SHADER$v1_17_0;
         SPRITE_TYPE$v1_17 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
            "itemSprite",
            DefaultVertexFormat.POSITION_TEX_COLOR$v1_16_1,
            Mode.QUADS,
            256,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (EmptyTextureStateShard)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
                     ? new TextureStateShard(TextureAtlas.LOCATION_BLOCKS, TriState.FALSE, false)
                     : new TextureStateShard(TextureAtlas.LOCATION_BLOCKS, false, false))
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_TRANSPARENCY$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_LIGHTMAP)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
         BLOCK_OVERLAY = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
            "block_overlay",
            DefaultVertexFormat.POSITION_COLOR$v1_16_1,
            Mode.QUADS,
            256,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.COLOR_WRITE$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.LEQUAL_DEPTH_TEST$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.POSITION_COLOR_SHADER$v1_17_0)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  new TransparencyStateShard(
                     "block_overlay_transparency",
                     () -> {
                        RenderSystem.enableBlend$v1_16_1();
                        RenderSystem.blendFuncSeparate$v1_16_1(
                           com.mojang.blaze3d.platform.GlStateManager.SourceFactor.SRC_ALPHA,
                           com.mojang.blaze3d.platform.GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
                           com.mojang.blaze3d.platform.GlStateManager.SourceFactor.ONE,
                           com.mojang.blaze3d.platform.GlStateManager.DestFactor.ZERO
                        );
                     },
                     () -> {
                        RenderSystem.disableBlend$v1_16_1();
                        RenderSystem.defaultBlendFunc$v1_16_1();
                     }
                  )
               )
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
      } else {
         VertexFormat var2 = new VertexFormat(
            ImmutableList.builder()
               .add(
                  new VertexFormatElement[]{
                     DefaultVertexFormat.ELEMENT_POSITION$v1_16_1,
                     DefaultVertexFormat.ELEMENT_UV0$v1_16_1,
                     DefaultVertexFormat.ELEMENT_COLOR$v1_16_1,
                     DefaultVertexFormat.ELEMENT_NORMAL$v1_16_1
                  }
               )
               .build()
         );
         VertexFormat var1 = new VertexFormat(
            ImmutableList.builder()
               .add(
                  new VertexFormatElement[]{
                     DefaultVertexFormat.ELEMENT_POSITION$v1_16_1, DefaultVertexFormat.ELEMENT_UV0$v1_16_1, DefaultVertexFormat.ELEMENT_NORMAL$v1_16_1
                  }
               )
               .build()
         );
         SPRITE_TYPE_COLOR$v1_16 = RenderType.create$v1_16_1(
            "itemSpriteColor",
            var2,
            7,
            256,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(TextureStateShard.newInstance$v1_16_1(TextureAtlas.LOCATION_BLOCKS, false, false))
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.DEFAULT_ALPHA$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_DIFFUSE_LIGHTING$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_TRANSPARENCY$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_LIGHTMAP)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
         SPRITE_TYPE$v1_16 = RenderType.create$v1_16_1(
            "itemSprite",
            var1,
            7,
            256,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(TextureStateShard.newInstance$v1_16_1(TextureAtlas.LOCATION_BLOCKS, false, false))
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.DEFAULT_ALPHA$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_DIFFUSE_LIGHTING$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_TRANSPARENCY$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_LIGHTMAP)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
         BLOCK_OVERLAY = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderType.create$v1_16_1(
            "block_overlay",
            DefaultVertexFormat.POSITION_COLOR$v1_16_1,
            7,
            256,
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.COLOR_WRITE$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.LEQUAL_DEPTH_TEST$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  new TransparencyStateShard(
                     "block_overlay_transparency",
                     () -> {
                        RenderSystem.enableBlend$v1_16_1();
                        RenderSystem.blendFuncSeparate$v1_16_1(
                           com.mojang.blaze3d.platform.GlStateManager.SourceFactor.SRC_ALPHA,
                           com.mojang.blaze3d.platform.GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
                           com.mojang.blaze3d.platform.GlStateManager.SourceFactor.ONE,
                           com.mojang.blaze3d.platform.GlStateManager.DestFactor.ZERO
                        );
                     },
                     () -> {
                        RenderSystem.disableBlend$v1_16_1();
                        RenderSystem.defaultBlendFunc$v1_16_1();
                     }
                  )
               )
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
         );
      }
   }
}
