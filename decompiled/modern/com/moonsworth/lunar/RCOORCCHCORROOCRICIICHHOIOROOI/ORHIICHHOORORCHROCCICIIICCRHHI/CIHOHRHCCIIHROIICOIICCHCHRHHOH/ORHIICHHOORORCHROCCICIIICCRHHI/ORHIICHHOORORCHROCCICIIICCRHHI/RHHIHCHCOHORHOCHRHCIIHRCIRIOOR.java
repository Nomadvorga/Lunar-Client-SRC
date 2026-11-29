package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.google.common.collect.UnmodifiableIterator;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.SheetedDecalTextureGenerator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.blaze3d.vertex.VertexFormatElement.Type;
import com.mojang.blaze3d.vertex.VertexFormatElement.Usage;
import com.mojang.blaze3d.vertex.VertexMultiConsumer.Double;
import com.mojang.math.MatrixUtil;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SpriteCoordinateExpander;
import net.minecraft.client.renderer.OutlineBufferSource.EntityOutlineGenerator;
import net.minecraft.client.renderer.RenderStateShard.EmptyTextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.LayeringStateShard;
import net.minecraft.client.renderer.RenderStateShard.LightmapStateShard;
import net.minecraft.client.renderer.RenderStateShard.LineStateShard;
import net.minecraft.client.renderer.RenderStateShard.OverlayStateShard;
import net.minecraft.client.renderer.RenderStateShard.TexturingStateShard;
import net.minecraft.client.renderer.RenderType.CompositeRenderType;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 39
)
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   private static final String[] OHHCHOROHHOOOHOIRHCIIRHOOCHHOC = new String[]{
      "core/glint.vsh",
      "core/glint.fsh",
      "include/light.glsl",
      "include/fog.glsl",
      "include/dynamictransforms.glsl",
      "include/projection.glsl",
      "include/globals.glsl"
   };
   private static boolean RROHICCHHHORCOOHHHROCCIOICIHIH;

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ItemDisplayContext var0) {
      return var0 == ItemDisplayContext.GUI
            && com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.GUI_ITEM_GLINT
               .isEnabled()
            && RROHICCHHHORCOOHHHROCCIOICIHIH
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
            || com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO()
               )
               == -1
         : false;
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ResourceManager var0) {
      ResourceProvider var1 = (ResourceProvider)var0;
      RROHICCHHHORCOOHHHROCCIOICIHIH = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, OHHCHOROHHOOOHOIRHCIIRHOOCHHOC)
         && (
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
               ? RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, "core/item.vsh", "core/item.fsh", "include/sample_lightmap.glsl")
               : RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1,
                  "core/entity.vsh",
                  "core/entity.fsh",
                  "core/rendertype_item_entity_translucent_cull.vsh",
                  "core/rendertype_item_entity_translucent_cull.fsh"
               )
         );
   }

   private static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ResourceProvider var0, String... var1) {
      for (String var5 : var1) {
         Resource_v1_19_pre var6 = (Resource_v1_19_pre)var0.getResource$v1_19_pre(Identifier.withDefaultNamespace$v1_21_0("shaders/" + var5)).orElse(null);
         if (var6 == null || !"vanilla".equals(var6.sourcePackId())) {
            return false;
         }
      }

      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   public static RenderType RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderType var0, boolean var1) {
      return (var1
            ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHORRCHIOIHRIOIRHIRHHCHCCOIHRC
            : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RRRHOCOICOIRCRRCORHIRROCCHICCH)
         .computeIfAbsent(var0, var1x -> OROIHROHIRIOOOCCICOOOICHRCOCHI(var1x, var1));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public static net.minecraft.client.renderer.rendertype.RenderType RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      net.minecraft.client.renderer.rendertype.RenderType var0, boolean var1
   ) {
      return (var1
            ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIOCOHHCHOCIRHHCRIOCOOCICOORHR
            : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ROCRROIHCOHOOROCHRCCHHIROCRRCC)
         .computeIfAbsent(var0, var1x -> OROIHROHIRIOOOCCICOOOICHRCOCHI(var1x, var1));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   public static VertexConsumer RHCIRCIHHHIORORHORCHCOIHCRHRHR(MultiBufferSource var0, RenderType var1, Pose var2, List<BakedQuad> var3) {
      IIHRORROCCCIOOHICIHRRROIIIOIOC(var3);
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.getBuffer$v1_16_1(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, true)), var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   public static void IIHRORROCCCIOOHICIHRRROIIIOIOC(List<BakedQuad> var0) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCIRROOCRRCOOOHIHHHHCRCCICHROI()
         .ifPresent(
            var1 -> {
               for (BakedQuad var3 : var0) {
                  if (var3.sprite$v1_21_5() != null) {
                     var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH)var3.sprite$v1_21_5()
                     );
                  }
               }
            }
         );
   }

   public static VertexConsumer RHCIRCIHHHIORORHORCHCOIHCRHRHR(VertexConsumer var0, Pose var1) {
      return (VertexConsumer)(new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public static VertexConsumer RHCIRCIHHHIORORHORCHCOIHCRHRHR(VertexConsumer var0, Pose var1, net.minecraft.client.resources.model.geometry.BakedQuad var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCIRROOCRRCOOOHIHHHHCRCCICHROI()
         .ifPresent(
            var1x -> var1x.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH)var2.materialInfo()
                     .sprite()
               )
         );
      Pose var3 = var1.copy$v1_20_5();
      MatrixUtil.mulComponentWise(var3.pose$v1_19_3(), 0.5F);
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static RenderType OROIHROHIRIOOOCCICOOOICHRCOCHI(RenderType var0, boolean var1) {
      CompositeRenderType var2 = (CompositeRenderType)var0;
      CompositeState var3 = var2.state;
      RenderPipeline var4 = var2.renderPipeline$v1_21_5;
      String var5 = "lunar_item_glint_"
         + (var1 ? "special_" : "standard_")
         + (
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RRRHOCOICOIRCRRCORHIRROCCHICCH.size()
               + RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHORRCHIOIHRIOIRHIRHHCHCCOIHRC.size()
         );
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            CompositeState.builder()
         )
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(new EmptyTextureStateShard(() -> {
            var3.textureState$v1_17_0.setupState.run();
            AbstractTexture var1x = Minecraft.getInstance().getTextureManager().getTexture(ItemRenderer.ENCHANTED_GLINT_ITEM$v1_19_4);
            var1x.setUseMipmaps$v1_21_6(false);
            RenderSystem.setShaderTexture$v1_21_6(3, var1x.getTextureView$v1_21_6());
         }, var3.textureState$v1_17_0.clearState))
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.outputState)
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new TexturingStateShard(
               "lunar_item_glint", RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::HHIIHOCCHCRHCCOIOICICHRCRHCHIO, RenderSystem::resetTextureMatrix$v1_17_0
            )
         );
      UnmodifiableIterator var7 = var3.states.iterator();

      while (var7.hasNext()) {
         RenderStateShard var8 = (RenderStateShard)var7.next();
         if (var8 instanceof LightmapStateShard var9) {
            var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9);
         } else if (var8 instanceof OverlayStateShard var10) {
            var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10);
         } else if (var8 instanceof LayeringStateShard var11) {
            var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11);
         } else if (var8 instanceof LineStateShard var12) {
            var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12);
         }
      }

      return IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
         var5,
         var0.bufferSize,
         var0.affectsCrumbling,
         var0.sortOnUpload,
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, var1, true),
         var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.outlineProperty)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private static net.minecraft.client.renderer.rendertype.RenderType OROIHROHIRIOOOCCICOOOICHRCOCHI(
      net.minecraft.client.renderer.rendertype.RenderType var0, boolean var1
   ) {
      RenderSetup var2 = var0.state;
      String var3 = "lunar_item_glint_"
         + (var1 ? "special_" : "standard_")
         + (
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ROCRROIHCOHOOROCHRCCHHIROCRRCC.size()
               + RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIOCOHHCHOCIRHHCRIOCOOCICOORHR.size()
         );
      RenderSetupBuilder var4 = RenderSetup.builder$v1_21_11(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.pipeline$v1_21_11, var3, var1, var2.useOverlay))
         .setLayeringTransform(var2.layeringTransform)
         .setOutputTarget$v1_21_11(var2.outputTarget$v1_21_11)
         .setTextureTransform(TextureTransform.GLINT_TEXTURING)
         .setOutline(var2.outlineProperty);
      var4.textures.putAll(var2.textures);
      var4.withTexture("GlintSampler", Identifier.withDefaultNamespace$v1_21_0("textures/misc/enchanted_glint_item.png"));
      if (var2.useLightmap) {
         var4.useLightmap();
      }

      if (var2.useOverlay) {
         var4.useOverlay();
      }

      if (var2.affectsCrumbling) {
         var4.affectsCrumbling();
      }

      if (var2.sortOnUpload) {
         var4.sortOnUpload();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         var4.bufferSize$v1_21_11(var2.bufferSize$v1_21_11);
      }

      return COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(var3, var4.createRenderSetup());
   }

   public static String IOOORHOIORICROICCHOHIRCROCHIOO() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? "core/lunar_gui_item_glint_v26_1" : "core/lunar_gui_item_glint_v1_21_6";
   }

   public static RenderPipeline RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderPipeline var0, String var1, boolean var2, boolean var3) {
      Builder var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.MATRICES_FOG_LIGHT_DIR_SNIPPET$v1_21_6})
         : RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.MATRICES_FOG_LIGHT_DIR_SNIPPET$v1_21_6, RenderPipelines.GLOBALS_SNIPPET$v1_21_6});
      var4.withLocation(Identifier.fromNamespaceAndPath$v1_21_0("lunar", "pipeline/" + var1))
         .withVertexShader(IOOORHOIORICROICCHOHIRCROCHIOO())
         .withFragmentShader("core/lunar_gui_item_glint_v1_21_6")
         .withCull(var0.cull$v1_21_5)
         .withPolygonMode(var0.polygonMode$v1_21_5);
      VertexFormat var5 = var2
         ? (
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
               ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ICCCCRCOIOROOOCROORCCRCCROCOCR
               : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RORHOICCHCOOICICORHRCRHCCOROHO
         )
         : (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? DefaultVertexFormat.ENTITY$v26_1 : DefaultVertexFormat.NEW_ENTITY$v1_16_1);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         com.mojang.blaze3d.pipeline.BindGroupLayout.Builder var6 = BindGroupLayout.builder().withSampler("Sampler0");
         if (var3) {
            var6.withSampler("Sampler1");
         }

         var4.withBindGroupLayout$v26_2(var6.withSampler("Sampler2").withSampler("GlintSampler").build())
            .withVertexBinding$v26_2(0, var5)
            .withPrimitiveTopology$v26_2(PrimitiveTopology.QUADS);

         for (int var7 = 0; var7 < var0.colorTargetStates$v26_2.length; var7++) {
            var4.withColorTargetState$v26_2(var7, var0.colorTargetStates$v26_2[var7]);
         }
      } else {
         var4.withSampler$v1_21_5("Sampler0");
         if (var3) {
            var4.withSampler$v1_21_5("Sampler1");
         }

         var4.withSampler$v1_21_5("Sampler2")
            .withSampler$v1_21_5(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35 ? "Sampler3" : "GlintSampler")
            .withVertexFormat$v1_21_5(var5, Mode.QUADS);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            var4.withColorTargetState$v26_1(var0.colorTargetState$v26_1);
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         var4.withDepthStencilState$v26_1(var0.depthStencilState$v26_1);
      } else {
         var4.withDepthTestFunction$v1_21_5(var0.depthTestFunction$v1_21_5)
            .withDepthWrite$v1_21_5(var0.writeDepth$v1_21_5)
            .withColorWrite$v1_21_5(var0.writeColor$v1_21_5, var0.writeAlpha$v1_21_5)
            .withColorLogic$v1_21_5(var0.colorLogic$v1_21_5)
            .withDepthBias$v1_21_5(var0.depthBiasScaleFactor$v1_21_5, var0.depthBiasConstant$v1_21_5);
         var0.blendFunction$v1_21_5.ifPresent(var4::withBlend$v1_21_5);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35) {
         var4.withShaderDefine("GLINT_LEGACY_SAMPLER");
      }

      if (!var3) {
         var4.withShaderDefine("GLINT_NO_OVERLAY");
      }

      if (var2) {
         var4.withShaderDefine("GLINT_SPECIAL");
      }

      return var4.build();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   private static void HHIIHOCCHCRHCCOIOICICHRCRHCHIO() {
      GpuTextureView var0 = RenderSystem.getShaderTexture$v1_21_6(0);
      Vector4f var1 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
      Vector4f var2 = var1 == null ? new Vector4f(1.0F) : new Vector4f(var1);

      try {
         RenderStateShard.GLINT_TEXTURING.setupState.run();
         GpuTextureView var3 = RenderSystem.getShaderTexture$v1_21_6(0);
         if (var3 != var0) {
            RenderSystem.setShaderTexture$v1_21_6(3, var3);
         }
      } finally {
         RenderSystem.setShaderTexture$v1_21_6(0, var0);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .OCHHHRRCORHOOIICIROCOCIORICCOH(var2.x, var2.y, var2.z, var2.w);
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(VertexConsumer var0, float var1, float var2) {
      if (var0 instanceof BufferBuilder var4) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            VertexFormatElement var13 = var4.format$v1_16_1.getElement$v26_2("UV3");
            if (var13 != null) {
               long var15 = var4.vertexPointer$v1_21_0 + (long)var13.offset$v26_2();
               MemoryUtil.memPutFloat(var15, var1);
               MemoryUtil.memPutFloat(var15 + 4L, var2);
            }

            return;
         }

         int var9 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CHCRROOCRICRCHIRIIHIRRIHHHCRRR.mask$v1_21_0();
         if ((var4.elementsToFill$v1_21_0 & var9) != 0) {
            var4.elementsToFill$v1_21_0 &= ~var9;
            long var10 = var4.vertexPointer$v1_21_0
               + (long)var4.offsetsByElement$v1_21_0[RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CHCRROOCRICRCHIRIIHIRRIHHHCRRR.id$v1_21_0()];
            MemoryUtil.memPutFloat(var10, var1);
            MemoryUtil.memPutFloat(var10 + 4L, var2);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39 && var0 instanceof Double var5) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5.first, var1, var2);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5.second, var1, var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39
         && var0 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6
         )
       {
         for (VertexConsumer var12 : var6.lunar$getDelegates$v1_21_6()) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, var1, var2);
         }
      } else if (var0 instanceof SpriteCoordinateExpander var7) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7.delegate, var1, var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39 && var0 instanceof EntityOutlineGenerator var8) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8.delegate, var1, var2);
      } else {
         if (!(var0 instanceof SheetedDecalTextureGenerator var3)) {
            throw new IllegalArgumentException("Unsupported item glint vertex consumer: " + var0.getClass());
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.delegate, var1, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39
   )
   private static class CCCRIROROCORHRRIIOCIOHRCROIOHH {
      private static final Map<net.minecraft.client.renderer.rendertype.RenderType, net.minecraft.client.renderer.rendertype.RenderType> ROCRROIHCOHOOROCHRCCHHIROCRRCC = new IdentityHashMap<>();
      private static final Map<net.minecraft.client.renderer.rendertype.RenderType, net.minecraft.client.renderer.rendertype.RenderType> HIOCOHHCHOCIRHHCRIOCOOCICOORHR = new IdentityHashMap<>();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   private static class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      private static final VertexFormat ICCCCRCOIOROOOCROORCCRCCROCOCR = VertexFormat.builder$v26_2(0)
         .addAttribute$v26_2("Position", DefaultVertexFormat.POSITION_FORMAT$v26_2)
         .addAttribute$v26_2("Color", DefaultVertexFormat.COLOR_FORMAT$v26_2)
         .addAttribute$v26_2("UV0", DefaultVertexFormat.UV0_FORMAT$v26_2)
         .addAttribute$v26_2("UV1", DefaultVertexFormat.UV1_FORMAT$v26_2)
         .addAttribute$v26_2("UV2", DefaultVertexFormat.UV2_FORMAT$v26_2)
         .addAttribute$v26_2("Normal", DefaultVertexFormat.NORMAL_FORMAT$v26_2)
         .addAttribute$v26_2("UV3", GpuFormat.RG32_FLOAT)
         .build();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   private static class ORHIICHHOORORCHROCCICIIICCRHHI {
      private static final VertexFormatElement CHCRROOCRICRCHIRIIHIRRIHHHCRRR = CROIRIOOOCRHRIRORCICIRRHIRIORI();
      private static final VertexFormat RORHOICCHCOOICICORHRCRHCCOROHO = VertexFormat.builder$v1_21_0()
         .add$v1_21_0("Position", VertexFormatElement.POSITION$v1_21_0)
         .add$v1_21_0("Color", VertexFormatElement.COLOR$v1_21_0)
         .add$v1_21_0("UV0", VertexFormatElement.UV0$v1_21_0)
         .add$v1_21_0("UV1", VertexFormatElement.UV1$v1_21_0)
         .add$v1_21_0("UV2", VertexFormatElement.UV2$v1_21_0)
         .add$v1_21_0("Normal", VertexFormatElement.NORMAL$v1_21_0)
         .padding$v1_21_0(1)
         .add$v1_21_0("UV3", CHCRROOCRICRCHIRIIHIRRIHHHCRRR)
         .build();

      private static VertexFormatElement CROIRIOOOCRHRIRORCICIRRHIRIORI() {
         for (int var0 = 0; var0 < 32; var0++) {
            if (VertexFormatElement.byId$v1_21_0(var0) == null) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  return VertexFormatElement.register$v26_1(var0, 3, Type.FLOAT, false, 2);
               }

               return VertexFormatElement.register$v1_21_0(var0, 3, Type.FLOAT, Usage.UV, 2);
            }
         }

         throw new IllegalStateException("No free vertex element for item glint UVs");
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @com.moonsworth.lunar.ichor.util.OCHHHRRCORHOOIICIROCOCIORICCOH
   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends SheetedDecalTextureGenerator {
      private OROIHROHIRIOOOCCICOOOICHRCOCHI(VertexConsumer var1, Pose var2) {
         super(var1, var2, 0.0078125F);
      }

      public boolean canUseIntrinsics() {
         return false;
      }

      public VertexConsumer setColor$v1_21_0(int var1, int var2, int var3, int var4) {
         this.delegate.setColor$v1_21_0(var1, var2, var3, var4);
         return (VertexConsumer)this;
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 35
      )
      public VertexConsumer setColor$v1_21_11(int var1) {
         this.delegate.setColor$v1_21_0(var1);
         return (VertexConsumer)this;
      }

      public VertexConsumer setUv$v1_21_0(float var1, float var2) {
         this.delegate.setUv$v1_21_0(var1, var2);
         return (VertexConsumer)this;
      }

      public VertexConsumer setNormal$v1_21_0(float var1, float var2, float var3) {
         Vector3f var4 = this.normalInversePose$v1_19_3.transform(var1, var2, var3, this.normal$v1_21_0);
         Direction var5 = Direction.getApproximateNearest$v1_21_2(var4.x, var4.y, var4.z);
         Vector3f var6 = this.cameraInversePose$v1_19_3.transformPosition(this.x, this.y, this.z, this.worldPos$v1_21_0);
         var6.rotateY((float) Math.PI).rotateX((float) (-Math.PI / 2)).rotate(var5.getRotation$v1_19_3());
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.delegate, -var6.x * this.textureScale$v1_19_3, -var6.y * this.textureScale$v1_19_3);
         this.delegate.setNormal$v1_21_0(var1, var2, var3);
         return (VertexConsumer)this;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private static final Map<RenderType, RenderType> RRRHOCOICOIRCRRCORHIRROCCHICCH = new IdentityHashMap<>();
      private static final Map<RenderType, RenderType> OHORRCHIOIHRIOIRHIRHHCHCCOIHRC = new IdentityHashMap<>();
   }
}
