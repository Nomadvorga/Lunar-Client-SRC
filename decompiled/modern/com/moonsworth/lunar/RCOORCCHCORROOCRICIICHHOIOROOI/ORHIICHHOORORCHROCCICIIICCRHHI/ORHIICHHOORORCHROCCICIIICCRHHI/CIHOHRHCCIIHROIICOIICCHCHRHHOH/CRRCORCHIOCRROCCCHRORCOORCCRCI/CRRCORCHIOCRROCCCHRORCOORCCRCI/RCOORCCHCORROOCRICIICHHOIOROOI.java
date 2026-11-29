package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.model.Model_v1_21_9;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v1_21_9.CrumblingOverlay;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponentMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
@Mixin({ShieldSpecialRenderer.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_21_4(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V",
         ordinal = 0
      )}
   )
   private void lunar$shieldHook$v1_21_5$0(
      ModelPart var1, PoseStack var2, VertexConsumer var3, int var4, int var5, Operation<Void> var6, @Local(argsOnly = true) DataComponentMap var7
   ) {
      int var8 = this.lunar$setupOwnedShieldColor$v1_21_5(-1, var7);
      if (var8 == -1) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         var1.render$v1_21_0(var2, var3, var4, var5, var8);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_21_4(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V",
         ordinal = 1
      )}
   )
   private void lunar$shieldHook$v1_21_5$1(
      ModelPart var1, PoseStack var2, VertexConsumer var3, int var4, int var5, Operation<Void> var6, @Local(argsOnly = true) DataComponentMap var7
   ) {
      int var8 = this.lunar$setupOwnedShieldColor$v1_21_5(-1, var7);
      if (var8 == -1) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         var1.render$v1_21_0(var2, var3, var4, var5, var8);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({28})
   @WrapOperation(
      method = {"render$v1_21_4(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V",
         ordinal = 0
      )}
   )
   private void lunar$shieldHook$v1_21_4$0(
      ModelPart var1, PoseStack var2, VertexConsumer var3, int var4, int var5, Operation<Void> var6, @Local(argsOnly = true) DataComponentMap var7
   ) {
      int var8 = this.lunar$setupOwnedShieldColor$v1_21_4(-1, var7);
      if (var8 == -1) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         var1.render$v1_21_0(var2, var3, var4, var5, var8);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({28})
   @WrapOperation(
      method = {"render$v1_21_4(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V",
         ordinal = 1
      )}
   )
   private void lunar$shieldHook$v1_21_4$1(
      ModelPart var1, PoseStack var2, VertexConsumer var3, int var4, int var5, Operation<Void> var6, @Local(argsOnly = true) DataComponentMap var7
   ) {
      int var8 = this.lunar$setupOwnedShieldColor$v1_21_4(-1, var7);
      if (var8 == -1) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         var1.render$v1_21_0(var2, var3, var4, var5, var8);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModelPart(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;IILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ZZILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;I)V",
         ordinal = 0
      )}
   )
   private void lunar$shieldHook$v1_21_9$0(
      SubmitNodeCollector var1,
      ModelPart var2,
      PoseStack var3,
      RenderType var4,
      int var5,
      int var6,
      TextureAtlasSprite var7,
      boolean var8,
      boolean var9,
      int var10,
      CrumblingOverlay var11,
      int var12,
      Operation<Void> var13,
      @Local(argsOnly = true) DataComponentMap var14
   ) {
      var13.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, this.lunar$setupOwnedShieldColor$v1_21_5(var10, var14), var11, var12});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModelPart(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ZZILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;I)V",
         ordinal = 0
      )}
   )
   private void lunar$shieldHook$v1_21_11$0(
      SubmitNodeCollector var1,
      ModelPart var2,
      PoseStack var3,
      net.minecraft.client.renderer.rendertype.RenderType var4,
      int var5,
      int var6,
      TextureAtlasSprite var7,
      boolean var8,
      boolean var9,
      int var10,
      CrumblingOverlay var11,
      int var12,
      Operation<Void> var13,
      @Local(argsOnly = true) DataComponentMap var14
   ) {
      var13.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, this.lunar$setupOwnedShieldColor$v1_21_5(var10, var14), var11, var12});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private void lunar$shieldHook$v26_1$0(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      int var5,
      int var6,
      int var7,
      SpriteId var8,
      SpriteGetter var9,
      int var10,
      CrumblingOverlay var11,
      Operation<Void> var12,
      @Local(argsOnly = true) DataComponentMap var13
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, this.lunar$setupOwnedShieldColor$v1_21_5(var7, var13), var8, var9, var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"
      )}
   )
   private void lunar$shieldHook$v26_2$0(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      int var5,
      int var6,
      int var7,
      SpriteId var8,
      SpriteGetter var9,
      int var10,
      net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2.CrumblingOverlay var11,
      Operation<Void> var12,
      @Local(argsOnly = true) DataComponentMap var13
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, this.lunar$setupOwnedShieldColor$v1_21_5(var7, var13), var8, var9, var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;I)V"
      )}
   )
   private void lunar$shieldHook$v26_3$0(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      int var5,
      int var6,
      int var7,
      SpriteId var8,
      SpriteGetter var9,
      int var10,
      Operation<Void> var11,
      @Local(argsOnly = true) DataComponentMap var12
   ) {
      var11.call(new Object[]{var1, var2, var3, var4, var5, var6, this.lunar$setupOwnedShieldColor$v1_21_5(var7, var12), var8, var9, var10});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModelPart(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;IILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ZZILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;I)V",
         ordinal = 1
      )}
   )
   private void lunar$shieldHook$v1_21_9$1(
      SubmitNodeCollector var1,
      ModelPart var2,
      PoseStack var3,
      RenderType var4,
      int var5,
      int var6,
      TextureAtlasSprite var7,
      boolean var8,
      boolean var9,
      int var10,
      CrumblingOverlay var11,
      int var12,
      Operation<Void> var13,
      @Local(argsOnly = true) DataComponentMap var14
   ) {
      var13.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, this.lunar$setupOwnedShieldColor$v1_21_5(var10, var14), var11, var12});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModelPart(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ZZILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;I)V",
         ordinal = 1
      )}
   )
   private void lunar$shieldHook$v1_21_11$1(
      SubmitNodeCollector var1,
      ModelPart var2,
      PoseStack var3,
      net.minecraft.client.renderer.rendertype.RenderType var4,
      int var5,
      int var6,
      TextureAtlasSprite var7,
      boolean var8,
      boolean var9,
      int var10,
      CrumblingOverlay var11,
      int var12,
      Operation<Void> var13,
      @Local(argsOnly = true) DataComponentMap var14
   ) {
      var13.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, this.lunar$setupOwnedShieldColor$v1_21_5(var10, var14), var11, var12});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private void lunar$shieldHook$v26_1$1(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      net.minecraft.client.renderer.rendertype.RenderType var5,
      int var6,
      int var7,
      int var8,
      TextureAtlasSprite var9,
      int var10,
      CrumblingOverlay var11,
      Operation<Void> var12,
      @Local(argsOnly = true) DataComponentMap var13
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, this.lunar$setupOwnedShieldColor$v1_21_5(var8, var13), var9, var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"
      )}
   )
   private void lunar$shieldHook$v26_2$1(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      int var5,
      int var6,
      int var7,
      SpriteId var8,
      SpriteGetter var9,
      int var10,
      net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2.CrumblingOverlay var11,
      Operation<Void> var12,
      @Local(argsOnly = true) DataComponentMap var13
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, this.lunar$setupOwnedShieldColor$v1_21_5(var7, var13), var8, var9, var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;I)V"
      )}
   )
   private void lunar$shieldHook$v26_3$1(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      int var5,
      int var6,
      int var7,
      SpriteId var8,
      SpriteGetter var9,
      int var10,
      Operation<Void> var11,
      @Local(argsOnly = true) DataComponentMap var12
   ) {
      var11.call(new Object[]{var1, var2, var3, var4, var5, var6, this.lunar$setupOwnedShieldColor$v1_21_5(var7, var12), var8, var9, var10});
   }

   @Inject(
      method = {"submit$v26_1(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V", "submit$v1_21_9(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V", "render$v1_21_4(Lnet/minecraft/core/component/DataComponentMap;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IIZ)V"},
      at = {@At("TAIL")}
   )
   private void lunar$shieldPost(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH()
         .HIIRRCRRCIICRRIRICCOHRROHIOICO(-1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Unique
   private int lunar$setupOwnedShieldColor$v1_21_5(int var1, DataComponentMap var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var4 = -1;
      if (var3.isEnabled()
         && (Boolean)var3.CCRHOIOROCCROOHRIHCIIOHORHIHRI().get()
         && var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var5
         && var5.getOwnerId() != null) {
         var4 = var3.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var5.getOwnerId());
      }

      var3.HIIRRCRRCIICRRIRICCOHRROHIOICO(var4);
      return var4 == -1 ? var1 : var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({28})
   @Unique
   private int lunar$setupOwnedShieldColor$v1_21_4(int var1, DataComponentMap var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var4 = -1;
      if (var3.isEnabled()
         && (Boolean)var3.CCRHOIOROCCROOHRIHCIIOHORHIHRI().get()
         && var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5
         && var5.getOwnerId() != null) {
         var4 = var3.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var5.getOwnerId());
      }

      var3.HIIRRCRRCIICRRIRICCOHRROHIOICO(var4);
      return var4 == -1 ? var1 : var4;
   }
}
