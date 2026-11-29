package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HRHRHOIHHCROROIOIRHOCRRIROCIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin.Model;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.CommonLevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess_v1_18_1;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({EntityRenderDispatcher.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public Camera camera;
   @Final
   @Shadow
   public Map<Object, PlayerRenderer_v1_21_2> playerRenderers$v1_16_1;
   @Shadow
   public Map<String, EntityRenderer_v1_16_1<Player>> playerRenderers$v1_17_0;
   @Shadow
   public Map<Model, EntityRenderer_v1_16_1<Player>> playerRenderers$v1_20_2;
   @Shadow
   public Map<Model, EntityRenderer_v1_21_2<Player, ?>> playerRenderers$v1_21_2;
   @Mutable
   @Final
   @Shadow
   public TextureManager textureManager;
   @Mutable
   @Final
   @Shadow
   public Options options;
   @Shadow
   public boolean shouldRenderShadow$v1_16_1;
   @Shadow
   public boolean renderHitBoxes$v1_16_1;
   @Shadow
   public Map<PlayerModelType, AvatarRenderer<? extends AbstractClientPlayer>> playerRenderers$v1_21_9;
   @Unique
   private final List<Runnable> bridge$onPlayerRenderersReloaded = new ArrayList<>();

   @Shadow
   public abstract void prepare$v1_16_1(Level var1, Camera var2, Entity var3);

   @Shadow
   public abstract <T extends Entity> void render$v1_16_1(
      T var1, double var2, double var4, double var6, float var8, float var9, PoseStack var10, MultiBufferSource var11, int var12
   );

   @Shadow
   public abstract void setRenderHitBoxes$v1_16_1(boolean var1);

   @Shadow
   public abstract <T extends Entity> EntityRenderer_v1_21_2<? super T, ?> getRenderer$v1_21_2(T var1);

   @Shadow
   public abstract <T extends Entity> EntityRenderer_v1_16_1<? super T> getRenderer$v1_16_1(T var1);

   @Shadow
   public abstract <E extends Entity> int getPackedLightCoords(E var1, float var2);

   @Shadow
   public abstract void render$v1_21_2(Entity var1, double var2, double var4, double var6, float var8, PoseStack var9, MultiBufferSource var10, int var11);

   @Shadow
   public abstract void prepare$v1_21_9(Camera var1, Entity var2);

   @Shadow
   public abstract void submit$v1_21_9(
      EntityRenderState var1, CameraRenderState var2, double var3, double var5, double var7, PoseStack var9, SubmitNodeCollector var10
   );

   @Shadow
   public abstract void submit$v26_1(
      EntityRenderState var1,
      net.minecraft.client.renderer.state.level.CameraRenderState var2,
      double var3,
      double var5,
      double var7,
      PoseStack var9,
      SubmitNodeCollector var10
   );

   @Shadow
   private static void renderBlockShadow$v1_16_1(
      Pose var0, VertexConsumer var1, LevelReader var2, BlockPos var3, double var4, double var6, double var8, float var10, float var11
   ) {
   }

   @Shadow
   private static void renderBlockShadow$v1_20_0(
      Pose var0,
      VertexConsumer var1,
      ChunkAccess_v1_18_1 var2,
      LevelReader var3,
      BlockPos var4,
      double var5,
      double var7,
      double var9,
      float var11,
      float var12
   ) {
   }

   public double bridge$renderPosX() {
      return this.camera.position.x;
   }

   public double bridge$renderPosY() {
      return this.camera.position.y;
   }

   public double bridge$renderPosZ() {
      return this.camera.position.z;
   }

   public double bridge$playerViewX() {
      return (double)this.camera.xRot;
   }

   public double bridge$playerViewY() {
      return (double)this.camera.yRot;
   }

   public Map<String, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getSkinMap() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         Map var5 = this.playerRenderers$v1_21_9;
         HashMap var6 = new HashMap();

         for (Entry var8 : var5.entrySet()) {
            var6.put(
               ((PlayerModelType)var8.getKey()).legacyServicesId,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.getValue()
            );
         }

         return var6;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 19) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? this.playerRenderers$v1_17_0 : this.playerRenderers$v1_16_1;
      } else {
         Map var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            var1 = this.playerRenderers$v1_21_2;
         } else {
            var1 = this.playerRenderers$v1_20_2;
         }

         HashMap var2 = new HashMap(var1.size());

         for (Entry var4 : var1.entrySet()) {
            var2.put(
               ((Model)var4.getKey()).id(),
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.getValue()
            );
         }

         return var2;
      }
   }

   public void bridge$setTextureManager(HRHRHOIHHCROROIOIRHOCRRIROCIRH var1) {
      this.textureManager = (TextureManager)var1;
   }

   public void bridge$setLivingEntity(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1) {
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$defaultPlayerRenderer() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.playerRenderers$v1_21_9
            .get(PlayerModelType.WIDE);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.playerRenderers$v1_21_2
            .get(Model.WIDE);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.playerRenderers$v1_20_2
            .get(Model.WIDE);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.playerRenderers$v1_17_0
               .get("default")
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.playerRenderers$v1_16_1
               .get("default");
      }
   }

   public void bridge$setOptions(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      this.options = (Options)var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public void bridge$setRenderShadow(boolean var1) {
      this.shouldRenderShadow$v1_16_1 = var1;
   }

   public void bridge$setPlayerViewY(float var1) {
      this.camera.yRot = var1;
   }

   public void bridge$renderEntityWithPosYaw(
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      double var3,
      double var5,
      double var7,
      float var9,
      float var10,
      int var11
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var12 = this.bridge$getRenderer(
         var2
      );
      if (var12 != null && this.camera != null) {
         PoseStack var13;
         if (var1 != null) {
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR var14 = var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO();
            var13 = (PoseStack)var14.HOCOHICHOHIORIOCHOCOHOIRIOIORR();
         } else {
            var13 = new PoseStack();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            EntityRenderState var19 = ((EntityRenderer_v1_21_2)var12).createRenderState((Entity)var2, var10);
            Minecraft var22 = Minecraft.getInstance();
            net.minecraft.client.renderer.state.level.CameraRenderState var24 = new net.minecraft.client.renderer.state.level.CameraRenderState();
            this.submit$v26_1(var19, var24, var3, var5, var7, var13, var22.levelRenderer.submitNodeStorage$v1_21_9);
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ROIOORHHOCHOHROOHIRCCICHHHORIC();
         } else {
            BufferSource var18;
            if (var1 != null) {
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR var15 = var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO();
               var18 = var15.CCRIIOCIROOCIOOORCOHIOORHRHHCC()
                  .orElse(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)Minecraft.getInstance()
                        .renderBuffers$v1_16_1()
                        .bufferSource$v1_16_1()
                  );
            } else {
               var18 = Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1();
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               EntityRenderState var20 = ((EntityRenderer_v1_21_2)var12).createRenderState((Entity)var2, var10);
               FeatureRenderDispatcher var16 = Minecraft.getInstance().gameRenderer.getFeatureRenderDispatcher$v1_21_9();
               net.minecraft.client.renderer.state.level.CameraRenderState var17 = new net.minecraft.client.renderer.state.level.CameraRenderState();
               this.submit$v26_1(var20, var17, var3, var5, var7, var13, var16.getSubmitNodeStorage$v1_21_9());
               var16.renderAllFeatures$v1_21_9();
               var16.bufferSource$v1_21_9.endBatch();
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               EntityRenderState var21 = ((EntityRenderer_v1_21_2)var12).createRenderState((Entity)var2, var10);
               FeatureRenderDispatcher var23 = Minecraft.getInstance().gameRenderer.getFeatureRenderDispatcher$v1_21_9();
               CameraRenderState var25 = new CameraRenderState();
               this.submit$v1_21_9(var21, var25, var3, var5, var7, var13, var23.getSubmitNodeStorage$v1_21_9());
               var23.renderAllFeatures$v1_21_9();
               var23.bufferSource$v1_21_9.endBatch();
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               ((RCOORCCHCORROOCRICIICHHOIOROOI)var12).bridge$setReusedState$v1_21_2(((EntityRenderer_v1_21_2)var12).createRenderState((Entity)var2, var10));
               this.render$v1_21_2((Entity)var2, var3, var5, var7, var10, var13, var18, var11);
               var18.endBatch();
            } else {
               this.render$v1_16_1((Entity)var2, var3, var5, var7, var9, var10, var13, var18, var11);
               var18.endBatch();
            }
         }
      }
   }

   public void bridge$renderShadow(
      @NotNull com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var2,
      double var3,
      double var5,
      double var7,
      float var9,
      double var10,
      double var12
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         List var14 = this.lunar$extractShadow((Level)var2, var3, var5, var7, var9, var10, var12);
         if (!var14.isEmpty()) {
            Minecraft.getInstance()
               .levelRenderer
               .submitNodeStorage$v1_21_9
               .submitShadow((PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(), var9, var14);
         }
      } else {
         if (!this.shouldRenderShadow$v1_16_1) {
            return;
         }

         if (var9 > 0.0F) {
            float var16 = (float)((1.0 - var10 / 256.0) * var12);
            if (var16 > 0.0F) {
               BufferSource var15 = var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO()
                  .CCRIIOCIROOCIOOORCOHIOORHRHHCC()
                  .orElse(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)Minecraft.getInstance()
                        .renderBuffers$v1_16_1()
                        .bufferSource$v1_16_1()
                  );
               this.lunar$renderShadow(
                  (PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(), var15, var3, var5, var7, var16, (LevelReader)var2, var9
               );
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
                  var15.endBatch();
               }
            }
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private List<ShadowPiece> lunar$extractShadow(Level var1, double var2, double var4, double var6, float var8, double var9, double var11) {
      if (var8 > 0.0F) {
         float var13 = (float)((1.0 - var9 / 256.0) * var11);
         if (var13 > 0.0F) {
            ArrayList var14 = new ArrayList();
            int var15 = Mth.floor(var2 - (double)var8);
            int var16 = Mth.floor(var2 + (double)var8);
            int var17 = Mth.floor(var6 - (double)var8);
            int var18 = Mth.floor(var6 + (double)var8);
            float var19 = Math.min(var13 / 0.5F - 1.0F, var8);
            int var20 = Mth.floor(var4 - (double)var19);
            int var21 = Mth.floor(var4);
            MutableBlockPos var22 = new MutableBlockPos();

            for (int var23 = var17; var23 <= var18; var23++) {
               for (int var24 = var15; var24 <= var16; var24++) {
                  var22.set(var24, 0, var23);
                  LevelChunk var25 = var1.getChunkAt(var22);

                  for (int var26 = var20; var26 <= var21; var26++) {
                     var22.setY$v1_17_0(var26);
                     this.lunar$extractShadowPiece(var2, var4, var6, var1, var13, var22, var25, var14);
                  }
               }
            }

            return var14;
         }
      }

      return List.of();
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private void lunar$extractShadowPiece(
      double var1, double var3, double var5, Level var7, float var8, MutableBlockPos var9, LevelChunk var10, List<ShadowPiece> var11
   ) {
      float var12 = var8 - (float)(var3 - (double)var9.getY()) * 0.5F;
      BlockPos var13 = var9.below();
      BlockState var14 = var10.getBlockState(var13);
      if (var14.getRenderShape() != RenderShape.INVISIBLE) {
         int var15 = ((CommonLevelAccessor)var7).getMaxLocalRawBrightness(var9);
         if (var15 > 3 && var14.isCollisionShapeFullBlock((BlockGetter)var10, var13)) {
            VoxelShape var16 = var14.getShape((BlockGetter)var10, var13);
            if (!var16.isEmpty()) {
               float var17;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  var17 = Lightmap.getBrightness(var7.dimensionType(), var15);
               } else {
                  var17 = LightTexture.getBrightness$v1_19_pre(var7.dimensionType(), var15);
               }

               float var18 = Mth.clamp(var12 * 0.5F * var17, 0.0F, 1.0F);
               float var19 = (float)((double)var9.getX() - var1);
               float var20 = (float)((double)var9.getY() - var3);
               float var21 = (float)((double)var9.getZ() - var5);
               var11.add(new ShadowPiece(var19, var20, var21, var16, var18));
            }
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private void lunar$renderShadow(PoseStack var1, MultiBufferSource var2, double var3, double var5, double var7, float var9, LevelReader var10, float var11) {
      float var12 = Math.min(var9 / 0.5F, var11);
      int var13 = Mth.floor(var3 - (double)var11);
      int var14 = Mth.floor(var3 + (double)var11);
      int var15 = Mth.floor(var5 - (double)var12);
      int var16 = Mth.floor(var5);
      int var17 = Mth.floor(var7 - (double)var11);
      int var18 = Mth.floor(var7 + (double)var11);
      Pose var19 = var1.last();
      VertexConsumer var20 = var2.getBuffer$v1_16_1(EntityRenderDispatcher.SHADOW_RENDER_TYPE$v1_16_1);
      MutableBlockPos var21 = new MutableBlockPos();

      for (int var22 = var17; var22 <= var18; var22++) {
         for (int var23 = var13; var23 <= var14; var23++) {
            var21.set(var23, 0, var22);
            ChunkAccess_v1_18_1 var24;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
               var24 = var10.getChunk$v1_18_1(var21);
            } else {
               var24 = null;
            }

            for (int var25 = var15; var25 <= var16; var25++) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
                  var21.setY$v1_17_0(var25);
               } else {
                  var21.setY$v1_16_1(var25);
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                  float var26 = var9 - (float)(var5 - (double)var21.getY()) * 0.5F;
                  renderBlockShadow$v1_20_0(var19, var20, var24, var10, var21, var3, var5, var7, var11, var26);
               } else {
                  renderBlockShadow$v1_16_1(var19, var20, var10, var21, var3, var5, var7, var11, var9);
               }
            }
         }
      }
   }

   public double bridge$viewerPosX() {
      return this.camera.position.x;
   }

   public double bridge$viewerPosY() {
      return this.camera.position.y;
   }

   public double bridge$viewerPosZ() {
      return this.camera.position.z;
   }

   public void bridge$setDebugBoundingBox(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         DebugScreenEntryList var3 = Minecraft.getInstance().debugEntries$v1_21_9;
         if (var1) {
            if (var3.getStatus(DebugScreenEntries.ENTITY_HITBOXES) != DebugScreenEntryStatus.ALWAYS_ON) {
               var3.setStatus(DebugScreenEntries.ENTITY_HITBOXES, DebugScreenEntryStatus.ALWAYS_ON);
            }
         } else if (var3.getStatus(DebugScreenEntries.ENTITY_HITBOXES) != DebugScreenEntryStatus.NEVER) {
            var3.setStatus(DebugScreenEntries.ENTITY_HITBOXES, DebugScreenEntryStatus.NEVER);
         }
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            DebugScreenEntryList var2 = Minecraft.getInstance().debugEntries$v1_21_9;
            if (var1) {
               if (!var2.isCurrentlyEnabled(DebugScreenEntries.ENTITY_HITBOXES)) {
                  var2.getCurrentlyEnabled().add(DebugScreenEntries.ENTITY_HITBOXES);
               }
            } else if (var2.isCurrentlyEnabled(DebugScreenEntries.ENTITY_HITBOXES)) {
               var2.getCurrentlyEnabled().remove(DebugScreenEntries.ENTITY_HITBOXES);
            }
         } else {
            this.setRenderHitBoxes$v1_16_1(var1);
         }
      }
   }

   public boolean bridge$showDebugBoundingBox() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? Minecraft.getInstance().debugEntries$v1_21_9.isCurrentlyEnabled(DebugScreenEntries.ENTITY_HITBOXES)
         : this.renderHitBoxes$v1_16_1;
   }

   public void bridge$onPlayerRenderersReloaded(Runnable var1) {
      var1.run();
      this.bridge$onPlayerRenderersReloaded.add(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"onResourceManagerReload$v1_17_0"},
      at = {@At("RETURN")}
   )
   private void bridge$onResourceManagerReload(ResourceManager var1, CallbackInfo var2) {
      this.bridge$onPlayerRenderersReloaded.forEach(Runnable::run);
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getCamera() {
      return Optional.ofNullable((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.camera);
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getCameraPos() {
      if (this.camera == null) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI() == null
            ? (COIIHHICRRRHRRCHHOIIORHHICIOOO)(new Vec3(0.0, 0.0, 0.0))
            : OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getEyePosition();
      } else {
         return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.camera.position;
      }
   }

   public void bridge$prepare(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      Entity var3 = (Entity)var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.prepare$v1_21_9(new Camera(), var3);
      } else {
         this.prepare$v1_16_1((ClientLevel)var1, new Camera(), var3);
      }
   }

   public int bridge$getPackedLightCoords(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, float var2
   ) {
      return this.getPackedLightCoords((Entity)var1, var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getRenderer(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getRenderer$v1_21_2(
            (Entity)var1
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getRenderer$v1_16_1(
            (Entity)var1
         );
   }

   public void bridge$render(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      double var2,
      double var4,
      double var6,
      float var8,
      float var9,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var10,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var11,
      int var12
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var13 = this.bridge$getRenderer(
            var1
         );
         if (var13 == null || this.camera == null) {
            return;
         }

         EntityRenderState var14 = ((EntityRenderer_v1_21_2)var13).createRenderState((Entity)var1, var9);
         net.minecraft.client.renderer.state.level.CameraRenderState var15 = new net.minecraft.client.renderer.state.level.CameraRenderState();
         SubmitNodeStorage var16 = new SubmitNodeStorage();
         this.submit$v26_1(var14, var15, var2, var4, var6, (PoseStack)var10, var16);
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var11, var16
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var26 = this.bridge$getRenderer(
            var1
         );
         if (var26 == null || this.camera == null) {
            return;
         }

         EntityRenderState var27 = ((EntityRenderer_v1_21_2)var26).createRenderState((Entity)var1, var9);
         FeatureRenderDispatcher var28 = Minecraft.getInstance().gameRenderer.getFeatureRenderDispatcher$v1_21_9();
         BufferSource var29 = var28.bufferSource$v1_21_9;
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var28)
            .bridge$setBufferSource$v1_21_9(var11 instanceof BufferSource var17 ? var17 : var29);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            try {
               CameraRenderState var30 = new CameraRenderState();
               this.submit$v1_21_9(var27, var30, var2, var4, var6, (PoseStack)var10, var28.getSubmitNodeStorage$v1_21_9());
               var28.renderAllFeatures$v1_21_9();
               var28.bufferSource$v1_21_9.endBatch();
            } finally {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var28)
                  .bridge$setBufferSource$v1_21_9(var29);
            }
         } else {
            try {
               net.minecraft.client.renderer.state.level.CameraRenderState var31 = new net.minecraft.client.renderer.state.level.CameraRenderState();
               this.submit$v26_1(var27, var31, var2, var4, var6, (PoseStack)var10, var28.getSubmitNodeStorage$v1_21_9());
               var28.renderAllFeatures$v1_21_9();
               var28.bufferSource$v1_21_9.endBatch();
            } finally {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var28)
                  .bridge$setBufferSource$v1_21_9(var29);
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.render$v1_21_2((Entity)var1, var2, var4, var6, var9, (PoseStack)var10, (MultiBufferSource)var11, var12);
      } else {
         this.render$v1_16_1((Entity)var1, var2, var4, var6, var8, var9, (PoseStack)var10, (MultiBufferSource)var11, var12);
      }
   }
}
