package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Function;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.RenderStateShard.EmptyTextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.TextureStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.client.resources.palette.PalettedTextureManager.Handle;
import net.minecraft.resources.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({EquipmentLayerRenderer.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private static final Function<Identifier, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH> lunar$armorCutoutNoCullWithHitColor$v1_17_0 = Util.memoize$v1_17_0(
      var0 -> {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            RenderSetup var5 = RenderSetupBuilder.newInstance$v26_3(
                  (RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRCOHCIICHOORHCHHOICCOORHHCOOO
               )
               .withTexture("Sampler0", var0)
               .useLightmap()
               .useOverlay()
               .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
               .createRenderSetup();
            return (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create("lunar_armor_cutout_no_cull_with_hit_color", var5);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            RenderSetup var4 = RenderSetupBuilder.newInstance$v1_21_11(
                  (com.mojang.blaze3d.pipeline.RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRCOHCIICHOORHCHHOICCOORHHCOOO
               )
               .withTexture("Sampler0", var0)
               .useLightmap()
               .useOverlay()
               .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
               .createRenderSetup();
            return (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create("lunar_armor_cutout_no_cull_with_hit_color", var4);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            TextureStateShard var3;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               var3 = new TextureStateShard(var0, false);
            } else {
               var3 = new TextureStateShard(var0, TriState.FALSE, false);
            }

            CompositeState var6 = RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR((EmptyTextureStateShard)var3)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.LIGHTMAP)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.OVERLAY)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(true);
            return (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
               "lunar_armor_cutout_no_cull_with_hit_color",
               1536,
               true,
               false,
               (com.mojang.blaze3d.pipeline.RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRCOHCIICHOORHCHHOICCOORHHCOOO,
               var6
            );
         } else {
            CompositeState var1 = RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CompositeState.builder())
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.RENDERTYPE_ENTITY_CUTOUT_NO_CULL_SHADER$v1_17_0)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR((EmptyTextureStateShard)(new TextureStateShard(var0, TriState.FALSE, false)))
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_TRANSPARENCY$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.LIGHTMAP)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.OVERLAY)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
               .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(true);
            VertexFormat var2;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               var2 = DefaultVertexFormat.ENTITY$v26_1;
            } else {
               var2 = DefaultVertexFormat.NEW_ENTITY$v1_16_1;
            }

            return (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
               "lunar_armor_cutout_no_cull_with_hit_color", var2, Mode.QUADS, 256, true, false, var1
            );
         }
      }
   );
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private static final Function<Identifier, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH> lunar$armorTrimWithHitColor$v26_3 = Util.memoize$v1_17_0(
      var0 -> {
         RenderSetup var1 = RenderSetupBuilder.newInstance$v26_3(
               (RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRCOHCIICHOORHCHHOICCOORHHCOOO
            )
            .withTexture("Sampler0", var0)
            .useLightmap()
            .useOverlay()
            .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
            .createRenderSetup();
         return (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create("lunar_armor_trim_with_hit_color", var1);
      }
   );
   @Unique
   private Function<RROHRHCCHOHRRRCIOHHIICIRHRICCC, RROHRHCCHOHRRRCIOHHIICIRHRICCC> lunar$replaceTexture;
   @Unique
   private int lunar$nextOverlayTexture = -1;

   public void bridge$setTextureReplacementFunction(Function<RROHRHCCHOHRRRCIOHHIICIRHRICCC, RROHRHCCHOHRRRCIOHHIICIRHRICCC> var1) {
      this.lunar$replaceTexture = var1;
   }

   public void bridge$setNextOverlayTexture(int var1) {
      this.lunar$nextOverlayTexture = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @ModifyArg(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private Identifier lunar$replaceTexture$v1_21_11(Identifier var1) {
      return this.lunar$replaceTexture != null ? (Identifier)this.lunar$replaceTexture.apply((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1) : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @ModifyArg(
      method = {"renderLayers$v1_21_2(Lnet/minecraft/world/item/equipment/EquipmentModel$LayerType;Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_4(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private Identifier lunar$replaceTexture$v1_21_2(Identifier var1) {
      return this.lunar$replaceTexture != null ? (Identifier)this.lunar$replaceTexture.apply((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1) : var1;
   }

   @Inject(
      method = {"renderLayers$v1_21_2(Lnet/minecraft/world/item/equipment/EquipmentModel$LayerType;Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_4(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At("RETURN")}
   )
   private void lunar$clearReplacementFunction$v1_21_2(CallbackInfo var1) {
      this.lunar$replaceTexture = null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @ModifyArg(
      method = {"renderLayers$v1_21_2(Lnet/minecraft/world/item/equipment/EquipmentModel$LayerType;Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_4(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/Model_v1_16_1;renderToBuffer$v1_21_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
      )},
      index = 3
   )
   private int lunar$modifyOverlayColor$v1_21_2(int var1) {
      return this.lunar$nextOverlayTexture != -1 ? this.lunar$nextOverlayTexture : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @ModifyArg(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel$v1_21_9(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )},
      index = 5
   )
   private int lunar$modifyOverlayColor$1_21_9(int var1) {
      return this.lunar$nextOverlayTexture != -1 ? this.lunar$nextOverlayTexture : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @ModifyArg(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel$v1_21_11(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )},
      index = 5
   )
   private int lunar$modifyOverlayColor$1_21_11(int var1) {
      return this.lunar$nextOverlayTexture != -1 ? this.lunar$nextOverlayTexture : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel$v26_2(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"
      )},
      index = 5
   )
   private int lunar$modifyOverlayColor$v26_2(int var1) {
      return this.lunar$nextOverlayTexture != -1 ? this.lunar$nextOverlayTexture : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyArg(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel$v26_3(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"
      )},
      index = 5
   )
   private int lunar$modifyOverlayColor$v26_3(int var1) {
      return this.lunar$nextOverlayTexture != -1 ? this.lunar$nextOverlayTexture : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   @ModifyExpressionValue(
      method = {"renderLayers$v1_21_2(Lnet/minecraft/world/item/equipment/EquipmentModel$LayerType;Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$cutoutNoCull$1_21_2(RenderType var1, @Local(ordinal = 2) Identifier var2) {
      return this.lunar$nextOverlayTexture != -1 ? (RenderType)lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(var2) : RenderType.armorCutoutNoCull(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 32
   )
   @ModifyExpressionValue(
      method = {"renderLayers$v1_21_4(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$cutoutNoCull$1_21_4(RenderType var1, @Local(ordinal = 1) Identifier var2) {
      return this.lunar$nextOverlayTexture != -1 ? (RenderType)lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(var2) : RenderType.armorCutoutNoCull(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @ModifyExpressionValue(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$cutoutNoCull$1_21_9(RenderType var1, @Local(ordinal = 1) Identifier var2) {
      return this.lunar$nextOverlayTexture != -1 ? (RenderType)lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(var2) : RenderType.armorCutoutNoCull(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @ModifyExpressionValue(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private net.minecraft.client.renderer.rendertype.RenderType lunar$cutoutNoCull$1_21_11(
      net.minecraft.client.renderer.rendertype.RenderType var1, @Local(ordinal = 1) Identifier var2
   ) {
      return this.lunar$nextOverlayTexture != -1
         ? (net.minecraft.client.renderer.rendertype.RenderType)lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(var2)
         : RenderTypes.armorCutoutNoCull(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @ModifyArg(
      method = {"renderLayers$v1_21_2(Lnet/minecraft/world/item/equipment/EquipmentModel$LayerType;Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_4(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/Model_v1_16_1;renderToBuffer$v1_21_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"
      )},
      index = 3
   )
   private int lunar$modifyTrimOverlayColor$v1_21_2(int var1) {
      return this.lunar$nextOverlayTexture != -1 ? this.lunar$nextOverlayTexture : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @ModifyExpressionValue(
      method = {"renderLayers$v1_21_2(Lnet/minecraft/world/item/equipment/EquipmentModel$LayerType;Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_4(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_16_1;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/resources/Identifier;)V", "renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet$v1_20_2(Z)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$trimRenderType$v1_21_2(RenderType var1) {
      if (this.lunar$nextOverlayTexture != -1 && var1 == Sheets.ARMOR_TRIMS_SHEET_TYPE$v1_19_4) {
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2 = lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(Sheets.ARMOR_TRIMS_SHEET$v1_19_4);
         if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH(
            var2
         )) {
            return (RenderType)var2;
         }
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39
   )
   @ModifyExpressionValue(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet$v1_21_11(Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private net.minecraft.client.renderer.rendertype.RenderType lunar$trimRenderType$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1) {
      return this.lunar$nextOverlayTexture != -1 && var1 == Sheets.ARMOR_TRIMS_SHEET_TYPE$v1_21_11
         ? (net.minecraft.client.renderer.rendertype.RenderType)lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(Sheets.ARMOR_TRIMS_SHEET$v1_19_4)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyExpressionValue(
      method = {"renderLayers$v1_21_9(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorTrim$v26_3(Lnet/minecraft/resources/Identifier;Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private net.minecraft.client.renderer.rendertype.RenderType lunar$trimRenderType$v26_3(
      net.minecraft.client.renderer.rendertype.RenderType var1, @Local Handle var2
   ) {
      if (this.lunar$nextOverlayTexture != -1) {
         Identifier var3 = var2.textureLocation();
         if (var1 == RenderTypes.armorTrim$v26_3(var3, false)) {
            return (net.minecraft.client.renderer.rendertype.RenderType)lunar$armorTrimWithHitColor$v26_3.apply(var3);
         }
      }

      return var1;
   }
}
