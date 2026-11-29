package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.common.collect.UnmodifiableIterator;
import com.mojang.blaze3d.platform.GlStateManager.LogicOp;
import com.mojang.blaze3d.shaders.BlendMode;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.HORHHICRICRIRORRRICCCOOHOHHIHI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.CoreShaders;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.ShaderProgram;
import net.minecraft.client.renderer.RenderStateShard.AlphaStateShard;
import net.minecraft.client.renderer.RenderStateShard.DepthTestStateShard;
import net.minecraft.client.renderer.RenderStateShard.EmptyTextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.LayeringStateShard;
import net.minecraft.client.renderer.RenderStateShard.LightmapStateShard;
import net.minecraft.client.renderer.RenderStateShard.LineStateShard;
import net.minecraft.client.renderer.RenderStateShard.OutputStateShard;
import net.minecraft.client.renderer.RenderStateShard.OverlayStateShard;
import net.minecraft.client.renderer.RenderStateShard.ShaderStateShard;
import net.minecraft.client.renderer.RenderStateShard.TextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.TexturingStateShard;
import net.minecraft.client.renderer.RenderStateShard.TransparencyStateShard;
import net.minecraft.client.renderer.RenderStateShard.WriteMaskStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.RenderType.CompositeState.CompositeStateBuilder;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup.OutlineProperty;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import net.minecraft.util.TriState;
import org.jetbrains.annotations.Nullable;

public class CRRCORCHIOCRROCCCHRORCOORCCRCI
   extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 28
   )
   private static Map<RROHRHCCHOHRRRCIOHHIICIRHRICCC, ShaderStateShard> ROHHHORIRRCCCIIOHHCORICIOORHIO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private static Map<RROHRHCCHOHRRRCIOHHIICIRHRICCC, EffectInstance> CCORCCICIOHHHHHIIIROIIRCRCHRCC;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Nullable
   protected com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH CORRICOCOOHIOIRHIICIICOHIIOHCO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Nullable
   protected com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RCIHOIICRCICHIIRHOOCIOOIHCIIHO;

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.CORRICOCOOHIOIRHIICIICOHIIOHCO = var1;
      }

      return this;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.RCIHOIICRCICHIIRHOOCIOOIHCIIHO = var1;
      }

      return this;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      String var2,
      int var3,
      boolean var4,
      boolean var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var6
   ) {
      RenderSetupBuilder var7;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var7 = RenderSetupBuilder.newInstance$v26_3((RenderPipeline)var1);
      } else {
         var7 = RenderSetupBuilder.newInstance$v1_21_11((com.mojang.blaze3d.pipeline.RenderPipeline)var1);
      }

      if (this.RHHOIHOCRIOHHOHRCHHCCRRORHOIOR != null
         && this.RHHOIHOCRIOHHOHRCHHCCRRORHOIOR
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.LIGHTMAP
         )
       {
         var7.useLightmap();
      }

      if (this.HIRRHHOHROICROCROORROOCHOICICH != null
         && this.HIRRHHOHROICROCROORROOCHOICICH
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OVERLAY
         )
       {
         var7.useOverlay();
      }

      if (this.HHHHOHROIIRHIHCRCRICCHHRCIHIIH != null) {
         switch (this.HHHHOHROIIRHIHCRCRICCHHRCIHIIH) {
            case VIEW_OFFSET_Z_LAYERING:
               var7.setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING);
               break;
            case VIEW_OFFSET_Z_LAYERING_FORWARD:
               var7.setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING_FORWARD);
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39) {
         if (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HCIOOIIIICOOIHRHHHRRRCIHCHIOOI()) {
            switch (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HOIOCROOIIRRHCOCOOOIIRHORCCHIC()) {
               case MAIN_TARGET:
                  var7.setOutputTarget$v1_21_11(OutputTarget.MAIN_TARGET);
                  break;
               case OUTLINE_TARGET:
                  var7.setOutputTarget$v1_21_11(OutputTarget.OUTLINE_TARGET);
                  break;
               case WEATHER_TARGET:
                  var7.setOutputTarget$v1_21_11(OutputTarget.WEATHER_TARGET);
                  break;
               case ITEM_ENTITY_TARGET:
                  var7.setOutputTarget$v1_21_11(OutputTarget.ITEM_ENTITY_TARGET);
                  break;
               default:
                  throw new RuntimeException("Lacking support for output state: " + this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HOIOCROOIIRRHCOCOOOIIRHORCCHIC().name());
            }
         } else if (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.CIHHOCOCORRHROOROIHORIHOOICIOH()) {
            var7.setOutputTarget$v1_21_11((OutputTarget)this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.CHOOCRCHHCHICOIICCIIRHHCOICRHH());
         }
      } else if (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HCIOOIIIICOOIHRHHHRRRCIHCHIOOI()) {
         switch (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HOIOCROOIIRRHCOCOOOIIRHORCCHIC()) {
            case WEATHER_TARGET:
               var7.setOitPipelines$v26_3(RenderPipelines.OIT_LIGHTNING$v26_3);
         }
      }

      if (this.RRHHIRRCRHCOCHORCHHRIRORHHOCRR != null) {
         switch (this.RRHHIRRCRHCOCHORCHHRIRORHHOCRR) {
            case GLINT_TEXTURING:
               var7.setTextureTransform(TextureTransform.GLINT_TEXTURING);
               break;
            case ENTITY_GLINT_TEXTURING:
               var7.setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING);
               break;
            case ARMOR_ENTITY_GLINT_TEXTURING:
               var7.setTextureTransform(TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING);
         }
      }

      if (this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI != null) {
         if (this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.IIHHRCOICRHRIIIRRHHCOHRHRIRCCI()) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
               var7.withTexture$v1_21_11("Sampler0", TextureAtlas.LOCATION_BLOCKS, RenderTypes.MOVING_BLOCK_SAMPLER$v1_21_11);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               var7.withTexture$v26_3(
                  "Sampler0",
                  TextureAtlas.LOCATION_BLOCKS,
                  () -> RenderSystem.getSamplerCache$v1_21_11()
                        .getSampler$v26_3(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.NEAREST, true)
               );
            } else {
               var7.withTexture$v1_21_11(
                  "Sampler0",
                  TextureAtlas.LOCATION_BLOCKS,
                  () -> RenderSystem.getSamplerCache$v1_21_11()
                        .getSampler$v1_21_11(
                           com.mojang.blaze3d.textures.AddressMode.CLAMP_TO_EDGE,
                           com.mojang.blaze3d.textures.AddressMode.CLAMP_TO_EDGE,
                           com.mojang.blaze3d.textures.FilterMode.LINEAR,
                           com.mojang.blaze3d.textures.FilterMode.NEAREST,
                           true
                        )
               );
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var7.withTexture$v26_3(
               "Sampler0",
               (Identifier)this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.RRIOROOHRHCICHHOORCIHRIOORORIC(),
               () -> RenderSystem.getSamplerCache$v1_21_11()
                     .getSampler$v26_3(
                        AddressMode.CLAMP_TO_EDGE,
                        AddressMode.CLAMP_TO_EDGE,
                        this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.CHHHORHOHCHIICCOROICIRIOCHOIRR() ? FilterMode.LINEAR : FilterMode.NEAREST,
                        this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.CHHHORHOHCHIICCOROICIRIOCHOIRR() ? FilterMode.LINEAR : FilterMode.NEAREST,
                        this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.IOIHCRHOOROHICCIHCIHIICCHCRCIR()
                     )
            );
         } else {
            var7.withTexture$v1_21_11(
               "Sampler0",
               (Identifier)this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.RRIOROOHRHCICHHOORCIHRIOORORIC(),
               () -> RenderSystem.getSamplerCache$v1_21_11()
                     .getSampler$v1_21_11(
                        com.mojang.blaze3d.textures.AddressMode.CLAMP_TO_EDGE,
                        com.mojang.blaze3d.textures.AddressMode.CLAMP_TO_EDGE,
                        this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.CHHHORHOHCHIICCOROICIRIOCHOIRR()
                           ? com.mojang.blaze3d.textures.FilterMode.LINEAR
                           : com.mojang.blaze3d.textures.FilterMode.NEAREST,
                        this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.CHHHORHOHCHIICCOROICIRIOCHOIRR()
                           ? com.mojang.blaze3d.textures.FilterMode.LINEAR
                           : com.mojang.blaze3d.textures.FilterMode.NEAREST,
                        this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.IOIHCRHOOROHICCIHCIHIICCHCRCIR()
                     )
            );
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         var7.bufferSize$v1_21_11(var3);
      }

      if (var4) {
         var7.affectsCrumbling();
      }

      if (var5) {
         var7.sortOnUpload();
      }

      if (var6 != null) {
         switch (var6) {
            case NONE:
               var7.setOutline(OutlineProperty.NONE);
               break;
            case IS_OUTLINE:
               var7.setOutline(OutlineProperty.IS_OUTLINE);
               break;
            case AFFECTS_OUTLINE:
               var7.setOutline(OutlineProperty.AFFECTS_OUTLINE);
         }
      }

      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
         var2, var7.createRenderSetup()
      );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         var8.bridge$bufferSize(var3);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 40) {
         return var8;
      } else if (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HCIOOIIIICOOIHRHHHRRRCIHCHIOOI()) {
         switch (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HOIOCROOIIRRHCOCOOOIIRHORCCHIC()) {
            case MAIN_TARGET:
               var8.bridge$setRenderTarget(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
                     .gameRenderer
                     .mainRenderTarget$v26_2()
               );
               return var8;
            case OUTLINE_TARGET:
               var8.bridge$setRenderTarget(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
                     .levelRenderer
                     .targets$v1_21_2
                     .entityOutline
               );
               return var8;
            case WEATHER_TARGET:
            case ITEM_ENTITY_TARGET:
               return var8;
            default:
               throw new RuntimeException("Lacking support for output state: " + this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.HOIOCROOIIRRHCOCOOOIIRHORCCHIC().name());
         }
      } else {
         if (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.CIHHOCOCORRHROOROIHORIHOOICIOH()) {
            var8.bridge$setRenderTarget(this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.CHOOCRCHHCHICOIICCIIRHHCOICRHH().bridge$getRenderTarget());
         }

         return var8;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      String var2,
      int var3,
      boolean var4,
      boolean var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var6
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2, var3, var4, var5, var6);
      } else {
         CompositeStateBuilder var7 = CompositeState.builder();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH var8 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var7;
         if (this.RHHOIHOCRIOHHOHRCHHCCRRORHOIOR != null) {
            var8.bridge$setLightmapState(OROIHROHIRIOOOCCICOOOICHRCOCHI(this.RHHOIHOCRIOHHOHRCHHCCRRORHOIOR));
         }

         if (this.HIRRHHOHROICROCROORROOCHOICICH != null) {
            var8.bridge$setOverlayState(OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HIRRHHOHROICROCROORROOCHOICICH));
         }

         if (this.HHHHOHROIIRHIHCRCRICCHHRCIHIIH != null) {
            var8.bridge$setLayeringState(OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HHHHOHROIIRHIHCRCRICCHHRCIHIIH));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
            float var9 = var1.bridge$getDepthBiasScaleFactor();
            float var10 = var1.bridge$getDepthBiasConstant();
            if (var9 != 0.0F || var10 != 0.0F) {
               var8.bridge$setLayeringState(OOIORHOIHRHICOHHCCCRHHICRORRII(var9, var10));
            }
         }

         if (this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR.hasValue()) {
            var8.bridge$setOutputState(RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOOROIOHCCIHHIRCHHIHCROHRHOOOR));
         }

         if (this.RRHHIRRCRHCOCHORCHHRIRORHHOCRR != null) {
            var8.bridge$setTexturingState(OROIHROHIRIOOOCCICOOOICHRCOCHI(this.RRHHIRRCRHCOCHORCHHRIRORHHOCRR));
         }

         if (this.RCHRIHHCOHORRHROIOIOCOIRIIRORH != null) {
            var8.bridge$setLineState(OROIHROHIRIOOOCCICOOOICHRCOCHI(this.RCHRIHHCOHORRHROIOIOCOIRIIRORH));
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29 && var1.bridge$depthTestFunction() != null) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var20 = var1.bridge$depthTestFunction();

            DepthTestStateShard var24 = switch (var20) {
               case LESS_DEPTH_TEST -> new DepthTestStateShard("<", var20.getGlId());
               case EQUAL_DEPTH_TEST -> RenderStateShard.EQUAL_DEPTH_TEST$v1_16_1;
               case LEQUAL_DEPTH_TEST -> RenderStateShard.LEQUAL_DEPTH_TEST$v1_16_1;
               case GREATER_DEPTH_TEST -> new DepthTestStateShard(">", var20.getGlId());
               case NO_DEPTH_TEST -> RenderStateShard.NO_DEPTH_TEST$v1_16_1;
               case NEVER_DEPTH_TEST -> new DepthTestStateShard("never", var20.getGlId());
               case NOTEQUAL_DEPTH_TEST -> new DepthTestStateShard("!=", var20.getGlId());
               case GEQUAL_DEPTH_TEST -> new DepthTestStateShard(">=", var20.getGlId());
               default -> throw new IncompatibleClassChangeError();
            };
            var7.setDepthTestState$v1_16_1(var24);
         }

         if (this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI != null) {
            if (this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.IIHHRCOICRHRIIIRRHHCOHRHRIRCCI()) {
               TextureStateShard var21 = this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.IOIHCRHOOROHICCIHCIHIICCHCRCIR()
                  ? RenderStateShard.BLOCK_SHEET_MIPPED
                  : RenderStateShard.BLOCK_SHEET;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
                  var8.bridge$setTextureState$v1_17_0(var21);
               } else {
                  var7.setTextureState$v1_16_1(var21);
               }
            } else if (this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI.RRIOROOHRHCICHHOORCIHRIOORORIC() == null) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
                  var7.setTextureState$v1_16_1(RenderStateShard.NO_TEXTURE$v1_16_1);
               }
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
               var8.bridge$setTextureState$v1_17_0((EmptyTextureStateShard)OROIHROHIRIOOOCCICOOOICHRCOCHI(this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI));
            } else {
               var7.setTextureState$v1_16_1((TextureStateShard)OROIHROHIRIOOOCCICOOOICHRCOCHI(this.IHIIHHIRCRRORIOIOOOHHCOOOIOHCI));
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            com.mojang.blaze3d.pipeline.RenderPipeline var23 = (com.mojang.blaze3d.pipeline.RenderPipeline)var1;
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
               var2, var3, var4, var5, var23, var8.bridge$createCompositeState(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6))
            );
         } else {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var22 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var25 = var22.ICOIOHCIOHIIOIOCRIHORRHICRIOOO();
            if (var22.ORIROROCOIRRIIHHCOCICCHRHORCIH() != null) {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = var22.ORIROROCOIRRIIHHCOCICCHRHORCIH();
               if (var22.ORIROROCOIRRIIHHCOCICCHRHORCIH()
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOHIIOCRIHCIHHOOHOIRHHRCCHOHIH
                  )
                {
                  var7.setTransparencyState$v1_16_1(RenderStateShard.GLINT_TRANSPARENCY$v1_16_1);
               } else {
                  var7.setTransparencyState$v1_16_1(
                     new TransparencyStateShard(
                        "healthy_herb_and_spice_blend",
                        () -> {
                           RenderSystem.enableBlend$v1_16_1();
                           RenderSystem.blendFuncSeparate$v1_16_1(
                              var11.OORRICCORHIIIRHHRHIIHCOORRIOHI().getGlId(),
                              var11.RCHIOHOOCOICOCIIHOIRCRIHIOHICC().getGlId(),
                              var11.OHOICRCHCHRCHHRROHIHRHRIHOOCHR().getGlId(),
                              var11.ORIHRROICROHRORCCIHHHOROCIHRRC().getGlId()
                           );
                        },
                        () -> {
                           RenderSystem.disableBlend$v1_16_1();
                           RenderSystem.defaultBlendFunc$v1_16_1();
                        }
                     )
                  );
               }
            }

            if (var22.ICOCOOIIIHORIORIOHHHIRRICORRRR() != null) {
               var7.setCullState$v1_16_1(var22.ICOCOOIIIHORIORIOHHHIRRICORRRR() ? RenderStateShard.CULL$v1_16_1 : RenderStateShard.NO_CULL$v1_16_1);
            }

            boolean var26 = var22.ORCIRHHHRCORIIIROICCOHCOHIRHCC() != null ? var22.ORCIRHHHRCORIIIROICCOHCOHIRHCC() : true;
            boolean var12 = var22.ORCIRIHCCIOHIIIICHIOCRHCROORRC() != null ? var22.ORCIRIHCCIOHIIIICHIOCRHCROORRC() : true;
            boolean var13 = var22.OHCOCCHOOOHOHHICCHORCHIIRICIHO() != null ? var22.OHCOCCHOOOHOHHICCHORCHIIRICIHO() : true;
            if (!var26 || !var12 || !var13) {
               if (var12 == var13 && (var12 || var26)) {
                  if (var12) {
                     if (var26) {
                        var7.setWriteMaskState$v1_16_1(RenderStateShard.COLOR_DEPTH_WRITE$v1_16_1);
                     } else {
                        var7.setWriteMaskState$v1_16_1(RenderStateShard.COLOR_WRITE$v1_16_1);
                     }
                  } else {
                     var7.setWriteMaskState$v1_16_1(RenderStateShard.DEPTH_WRITE$v1_16_1);
                  }
               } else {
                  var7.setWriteMaskState$v1_16_1(new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, var13, var26));
               }
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
               if (this.CORRICOCOOHIOIRHIICIICOHIIOHCO
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.FLAT
                  )
                {
                  var7.setShadeModelState$v1_16_1(RenderStateShard.FLAT_SHADE$v1_16_1);
               } else if (this.CORRICOCOOHIOIRHIICIICOHIIOHCO
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.SMOOTH
                  )
                {
                  var7.setShadeModelState$v1_16_1(RenderStateShard.SMOOTH_SHADE$v1_16_1);
               }

               if (this.RCIHOIICRCICHIIRHOOCIOOIHCIIHO
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DIFFUSE_LIGHTING
                  )
                {
                  var7.setDiffuseLightingState$v1_16_1(RenderStateShard.DIFFUSE_LIGHTING$v1_16_1);
               } else if (this.RCIHOIICRCICHIIRHOOCIOOIHCIIHO
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DEFAULT
                  )
                {
                  var7.setDiffuseLightingState$v1_16_1(RenderStateShard.NO_DIFFUSE_LIGHTING$v1_16_1);
               }

               if (var25 != null && var25.bridge$values().containsKey("ALPHA_CUTOUT")) {
                  String var28 = (String)var25.bridge$values().get("ALPHA_CUTOUT");
                  float var30 = Float.parseFloat(var28);
                  if (var30 == 0.5F) {
                     var7.setAlphaState$v1_16_1(RenderStateShard.MIDWAY_ALPHA$v1_16_1);
                  } else if (var30 == 0.0F) {
                     var7.setAlphaState$v1_16_1(RenderStateShard.NO_ALPHA$v1_16_1);
                  } else if (var30 == 0.003921569F) {
                     var7.setAlphaState$v1_16_1(RenderStateShard.DEFAULT_ALPHA$v1_16_1);
                  } else {
                     var7.setAlphaState$v1_16_1(new AlphaStateShard(var30));
                  }
               }

               CompositeState var29 = var8.bridge$createCompositeState(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6));
               EffectInstance var31 = null;
               if (var22.OROORRHCIRIRIOCHIOCHRIICHHRHHH() != null) {
                  if (CCORCCICIOHHHHHIIIROIIRCRCHRCC == null) {
                     CCORCCICIOHHHHHIIIROIIRCRCHRCC = new HashMap<>();
                  }

                  var31 = CCORCCICIOHHHHHIIIROIIRCRCHRCC.computeIfAbsent(var22.OROORRHCIRIRIOCHIOCHRIICHHRHHH(), var0 -> {
                     String var1x = var0.bridge$getDomain() + "/" + var0.bridge$getPath();
                     return EffectInstance.newInstance$v1_16_1(Minecraft.getInstance().resourceManager$v1_16_1, var1x);
                  });
               }

               UnmodifiableIterator var32 = var29.states.iterator();

               while (var32.hasNext()) {
                  RenderStateShard var33 = (RenderStateShard)var32.next();
                  if (var33 instanceof CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI) {
                     CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI var18 = (CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI)var33;
                     if (var31 != null
                        && var18 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var19
                        )
                      {
                        var19.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var31);
                     }
                  }
               }

               return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderType.create$v1_16_1(
                  var2, (VertexFormat)var22.OHOCOIOHCIRROORHOCOCOHROHIIICR(), var22.IROIIICRICHOHHIRCIHCOOICOHCCOH().ordinal(), var3, var4, var5, var29
               );
            } else {
               if (ROHHHORIRRCCCIIOHHCORICIOORHIO == null) {
                  ROHHHORIRRCCCIIOHHCORICIOORHIO = new HashMap<>();
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                  ShaderStateShard var14 = ROHHHORIRRCCCIIOHHCORICIOORHIO.get(var22.getLocation());
                  if (var14 == null) {
                     var14 = new ShaderStateShard(() -> (ShaderInstance)var1.ROROOOIROORHIHORORIICOHCOOCOCC().get());
                     ROHHHORIRRCCCIIOHHCORICIOORHIO.put(var22.getLocation(), var14);
                  }

                  var7.setShaderState$v1_17_0(var14);
               } else {
                  var7.setShaderState$v1_17_0(
                     ROHHHORIRRCCCIIOHHCORICIOORHIO.computeIfAbsent(
                        var22.getLocation(),
                        var1x -> {
                           ShaderProgram var2x = new ShaderProgram(
                              (Identifier)var1x,
                              (VertexFormat)var22.OHOCOIOHCIRROORHOCOCOHROHIIICR(),
                              var22.bridge$shaderDefines() == null ? ShaderDefines.builder().build() : (ShaderDefines)var22.bridge$shaderDefines()
                           );
                           CoreShaders.PROGRAMS.add(var2x);
                           return new ShaderStateShard(var2x);
                        }
                     )
                  );
               }

               CompositeState var27 = var8.bridge$createCompositeState(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6));
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
                  UnmodifiableIterator var15 = var27.states.iterator();

                  while (var15.hasNext()) {
                     RenderStateShard var16 = (RenderStateShard)var15.next();
                     if (var16 instanceof CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI) {
                        CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI var17 = (CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI)var16;
                        if (var17.name.equals("cancel_shader_blend")) {
                           var17.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                              CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRIHIHCHROCCIRRCCHRIRRRHRIRHCC.setupState,
                              CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRIHIHCHROCCIRRCCHRIRRRHRIRHCC.clearState
                           );
                        }
                     }
                  }
               }

               return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
                  var2,
                  (VertexFormat)var22.OHOCOIOHCIRROORHOCOCOHROHIIICR(),
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var22.IROIIICRICHOHHIRCIHCOOICOHCCOH()
                  ),
                  var3,
                  var4,
                  var5,
                  var27
               );
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   public static void RRCOCROORICHRHIIIORCIRCHHCCCHR(RROHRHCCHOHRRRCIOHHIICIRHRICCC var0) {
      CCORCCICIOHHHHHIIIROIIRCRCHRCC.remove(var0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static LightmapStateShard OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var0
   ) {
      return var0
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.LIGHTMAP
         ? RenderStateShard.LIGHTMAP
         : RenderStateShard.NO_LIGHTMAP;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static OverlayStateShard OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI var0
   ) {
      return var0
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OVERLAY
         ? RenderStateShard.OVERLAY
         : RenderStateShard.NO_OVERLAY;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static LayeringStateShard OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      return switch (var0) {
         case VIEW_OFFSET_Z_LAYERING -> RenderStateShard.VIEW_OFFSET_Z_LAYERING;
         case VIEW_OFFSET_Z_LAYERING_FORWARD -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? RenderStateShard.VIEW_OFFSET_Z_LAYERING_FORWARD$v1_21_2
         : RenderStateShard.VIEW_OFFSET_Z_LAYERING;
         case NO_LAYERING -> RenderStateShard.NO_LAYERING;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   private static LayeringStateShard OOIORHOIHRHICOHHCCCRHHICRORRII(float var0, float var1) {
      return new LayeringStateShard(
         "lunar_polygon_offset",
         () -> {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC();
            var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1);
            var2.OOHCCIHCOHROHIOICICHCICRIOHRIO();
         },
         () -> {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var0x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC();
            var0x.OROIHROHIRIOOOCCICOOOICHRCOCHI(0.0F, 0.0F);
            var0x.HRCHCICRCROOIORCOCHIRCOOCOHCOR();
         }
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static OutputStateShard RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0
   ) {
      if (var0.CIHHOCOCORRHROOROIHORIHOOICIOH()) {
         return (OutputStateShard)var0.CHOOCRCHHCHICOIICCIIRHHCOICRHH();
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI var1 = var0.HOIOCROOIIRRHCOCOOOIIRHORCCHIC();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            return switch (var1) {
               case MAIN_TARGET -> RenderStateShard.MAIN_TARGET;
               case OUTLINE_TARGET -> RenderStateShard.OUTLINE_TARGET;
               case WEATHER_TARGET -> RenderStateShard.WEATHER_TARGET;
               case ITEM_ENTITY_TARGET -> RenderStateShard.ITEM_ENTITY_TARGET;
               default -> throw new RuntimeException("Lacking support for output state: " + var1.name());
            };
         } else {
            return switch (var1) {
               case MAIN_TARGET -> RenderStateShard.MAIN_TARGET;
               case OUTLINE_TARGET -> RenderStateShard.OUTLINE_TARGET;
               case WEATHER_TARGET -> RenderStateShard.WEATHER_TARGET;
               case ITEM_ENTITY_TARGET -> RenderStateShard.ITEM_ENTITY_TARGET;
               case TRANSLUCENT_TARGET -> RenderStateShard.TRANSLUCENT_TARGET$v1_16_1;
               case PARTICLES_TARGET -> RenderStateShard.PARTICLES_TARGET$v1_16_1;
               default -> throw new IncompatibleClassChangeError();
            };
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static TexturingStateShard OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0
   ) {
      return switch (var0) {
         case GLINT_TEXTURING -> RenderStateShard.GLINT_TEXTURING;
         case ENTITY_GLINT_TEXTURING -> RenderStateShard.ENTITY_GLINT_TEXTURING;
         case ARMOR_ENTITY_GLINT_TEXTURING -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? RenderStateShard.ARMOR_ENTITY_GLINT_TEXTURING$v1_21_5
         : RenderStateShard.ENTITY_GLINT_TEXTURING;
         default -> RenderStateShard.DEFAULT_TEXTURING;
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static LineStateShard OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var0
   ) {
      return var0.isDefault() ? RenderStateShard.DEFAULT_LINE : new LineStateShard(OptionalDouble.of((double)var0.ROIOCHOROHCHRORHCOIHOCIHCIIHHH()));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static Object OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH var0
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         Identifier var1 = (Identifier)var0.RRIOROOHRHCICHHOORCIHRIOORORIC();
         TextureStateShard var2 = TextureStateShard.newInstance$v1_21_6(var1, var0.IOIHCRHOOROHICCIHCIHIICCHCRCIR());
         return !var0.CHHHORHOHCHIICCOROICIRIOCHOIRR() ? var2 : new EmptyTextureStateShard(() -> {
            var2.setupState.run();
            Minecraft.getInstance().getTextureManager().getTexture(var1).setFilter$v1_16_1(true, var0.IOIHCRHOOROHICCIHCIHIICCHCRCIR());
         }, var2.clearState);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
            ? new TextureStateShard(
               (Identifier)var0.RRIOROOHRHCICHHOORCIHRIOORORIC(),
               var0.CHHHORHOHCHIICCOROICIRIOCHOIRR() ? TriState.TRUE : TriState.FALSE,
               var0.IOIHCRHOOROHICCIHCIHIICCHCRCIR()
            )
            : new TextureStateShard(
               (Identifier)var0.RRIOROOHRHCICHHOORCIHRIOORORIC(), var0.CHHHORHOHCHIICCOROICIRIOCHOIRR(), var0.IOIHCRHOOROHICCIHCIHIICCHCRCIR()
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static net.minecraft.client.renderer.RenderType.OutlineProperty RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var0
   ) {
      return switch (var0) {
         case NONE -> net.minecraft.client.renderer.RenderType.OutlineProperty.NONE;
         case IS_OUTLINE -> net.minecraft.client.renderer.RenderType.OutlineProperty.IS_OUTLINE;
         case AFFECTS_OUTLINE -> net.minecraft.client.renderer.RenderType.OutlineProperty.AFFECTS_OUTLINE;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   public static class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends RenderStateShard {
      public CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1, LogicOp var2) {
         super(var1, () -> {
            RenderSystem.enableColorLogicOp$v1_16_1();
            RenderSystem.logicOp$v1_16_1(var2);
         }, () -> RenderSystem.disableColorLogicOp$v1_16_1());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   public static class ORHIICHHOORORCHROCCICIIICCRHHI extends RenderStateShard {
      public ORHIICHHOORORCHROCCICIIICCRHHI(String var1) {
         super(var1, () -> {
         }, () -> {
         });
      }

      public void CIHOHRHCCIIHROIICOIICCHCHRHHOH(Runnable var1, Runnable var2) {
         ((HORHHICRICRIRORRRICCCOOHOHHIHI)this).bridge$setSetupState(var1);
         ((HORHHICRICRIRORRRICCCOOHOHHIHI)this).bridge$setClearState(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 23
   )
   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RenderStateShard {
      public static final CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI HRIHIHCHROCCIRRCCHRIRRRHRIRHCC = new CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      private static BlendMode OCOCIHCHCIRHICCIOOCOIRIOICCOCI;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         super(
            "cancel_shader_blend",
            () -> {
               ShaderInstance var0 = RenderSystem.getShader$v1_17_0();
               if (var0 != null && BlendMode.lastApplied != null) {
                  OCOCIHCHCIRHICCIOOCOIRIOICCOCI = var0.blend$v1_17_0;
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0)
                     .bridge$setBlend$v1_17_0(BlendMode.lastApplied);
               }
            },
            () -> {
               ShaderInstance var0 = RenderSystem.getShader$v1_17_0();
               if (var0 != null && OCOCIHCHCIRHICCIOOCOIRIOICCOCI != null) {
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0)
                     .bridge$setBlend$v1_17_0(OCOCIHCHCIRHICCIOOCOIRIOICCOCI);
                  OCOCIHCHCIRHICCIOOCOIRIOICCOCI = null;
               } else {
                  OCOCIHCHCIRHICCIOOCOIRIOICCOCI = null;
               }
            }
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends WriteMaskStateShard {
      private final boolean ICCIRRROICORIRRIHHOIHIHCOOHIIC;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(WriteMaskStateShard var1, boolean var2) {
         this(var1.writeColor, var1.writeDepth, var2);
      }

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean var1, boolean var2, boolean var3) {
         super(var1, var2);
         this.ICCIRRROICORIRRIHHOIHIHCOOHIIC = var3;
         ((HORHHICRICRIRORRRICCCOOHOHHIHI)this).bridge$setSetupState(() -> {
            if (!var2) {
               RenderSystem.depthMask$v1_16_1(false);
            }

            if (!var1 || !var3) {
               RenderSystem.colorMask$v1_16_1(var1, var1, var1, var3);
            }
         });
         ((HORHHICRICRIRORRRICCCOOHOHHIHI)this).bridge$setClearState(() -> {
            if (!var2) {
               RenderSystem.depthMask$v1_16_1(true);
            }

            if (!var1 || !var3) {
               RenderSystem.colorMask$v1_16_1(true, true, true, true);
            }
         });
      }

      public String toString() {
         return this.name + "[writeColor=" + this.writeColor + ", writeDepth=" + this.writeDepth + ", writeAlpha=" + this.ICCIRRROICORIRRIHHOIHIHCOOHIIC + "]";
      }
   }
}
