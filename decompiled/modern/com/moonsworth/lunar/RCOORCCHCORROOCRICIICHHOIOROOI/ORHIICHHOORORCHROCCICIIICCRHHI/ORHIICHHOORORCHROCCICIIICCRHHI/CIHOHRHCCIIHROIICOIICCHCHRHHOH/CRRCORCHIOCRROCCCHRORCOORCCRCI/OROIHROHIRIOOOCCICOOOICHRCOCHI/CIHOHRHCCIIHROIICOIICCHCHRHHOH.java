package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.model.ChestModel;
import net.minecraft.client.model.Model_v1_21_9;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.ChestRenderer_v1_17_0;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState.ChestMaterialType;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v1_21_9.CrumblingOverlay;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import net.minecraft.world.level.block.entity.TrappedChestBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
@Mixin({ChestRenderer_v1_17_0.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH<T extends BlockEntity & LidBlockEntity> {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_17_0(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", "render$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/ChestRenderer_v1_17_0;render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/client/model/ChestModel;FII)V"
      )}
   )
   private void lunar$changeDungeonChestColor$v1_21_2(
      ChestRenderer_v1_17_0 var1, PoseStack var2, VertexConsumer var3, ChestModel var4, float var5, int var6, int var7, Operation<Void> var8, T var9
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (!var10.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      } else {
         var4.setupAnim(var5);
         Block var11 = null;
         if (var9 instanceof TrappedChestBlockEntity) {
            var11 = Blocks.TRAPPED_CHEST;
         } else if (var9 instanceof ChestBlockEntity) {
            var11 = Blocks.CHEST;
         }

         int var12 = var10.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var11
         );
         var4.renderToBuffer$v1_21_0(var2, var3, var6, var7, var12);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private void lunar$changeDungeonChestColor$v1_21_9(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      RenderType var5,
      int var6,
      int var7,
      int var8,
      TextureAtlasSprite var9,
      int var10,
      CrumblingOverlay var11,
      Operation<Void> var12,
      ChestRenderState var13
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (!var14.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
      } else {
         Block var15 = null;
         ChestMaterialType var16 = var13.material;
         if (var16 == ChestMaterialType.TRAPPED) {
            var15 = Blocks.TRAPPED_CHEST;
         } else if (var16 == ChestMaterialType.REGULAR) {
            var15 = Blocks.CHEST;
         }

         int var17 = var14.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var15
         );
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var17, var9, var10, var11});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private void lunar$changeDungeonChestColor$v1_21_11(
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
      ChestRenderState var13
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (!var14.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
      } else {
         Block var15 = null;
         ChestMaterialType var16 = var13.material;
         if (var16 == ChestMaterialType.TRAPPED) {
            var15 = Blocks.TRAPPED_CHEST;
         } else if (var16 == ChestMaterialType.REGULAR) {
            var15 = Blocks.CHEST;
         }

         int var17 = var14.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var15
         );
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var17, var9, var10, var11});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private void lunar$changeDungeonChestColor$v26_1(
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
      ChestRenderState var13
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (!var14.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
      } else {
         Block var15 = null;
         ChestMaterialType var16 = var13.material;
         if (var16 == ChestMaterialType.TRAPPED) {
            var15 = Blocks.TRAPPED_CHEST;
         } else if (var16 == ChestMaterialType.REGULAR) {
            var15 = Blocks.CHEST;
         }

         int var17 = var14.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var15
         );
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var17, var8, var9, var10, var11});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"
      )}
   )
   private void lunar$changeDungeonChestColor$v26_2(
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
      ChestRenderState var13
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (!var14.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
      } else {
         Block var15 = null;
         ChestMaterialType var16 = var13.material;
         if (var16 == ChestMaterialType.TRAPPED) {
            var15 = Blocks.TRAPPED_CHEST;
         } else if (var16 == ChestMaterialType.REGULAR) {
            var15 = Blocks.CHEST;
         }

         int var17 = var14.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var15
         );
         var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var17, var8, var9, var10, var11});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;IIILnet/minecraft/client/resources/model/sprite/SpriteId;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;I)V"
      )}
   )
   private void lunar$changeDungeonChestColor$v26_3(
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
      ChestRenderState var12
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .RCCRICHHRRCRIRHCHOCOICIIRCCIII();
      if (!var13.OCCHCHHIRHIRCHIRIOCHIHHHHHRCHR()) {
         var11.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
      } else {
         Block var14 = null;
         ChestMaterialType var15 = var12.material;
         if (var15 == ChestMaterialType.TRAPPED) {
            var14 = Blocks.TRAPPED_CHEST;
         } else if (var15 == ChestMaterialType.REGULAR) {
            var14 = Blocks.CHEST;
         }

         int var16 = var13.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var14
         );
         var11.call(new Object[]{var1, var2, var3, var4, var5, var6, var16, var8, var9, var10});
      }
   }
}
