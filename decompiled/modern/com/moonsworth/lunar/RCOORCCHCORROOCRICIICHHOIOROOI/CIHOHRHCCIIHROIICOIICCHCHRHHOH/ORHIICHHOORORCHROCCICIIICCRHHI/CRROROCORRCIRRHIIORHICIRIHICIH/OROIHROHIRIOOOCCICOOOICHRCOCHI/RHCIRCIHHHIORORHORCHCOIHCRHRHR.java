package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer_v1_17_0;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer_v1_21_9;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v1_21_9.CrumblingOverlay;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BlockEntityRenderDispatcher.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public Map<BlockEntityType<?>, BlockEntityRenderer_v1_17_0<?>> renderers$v1_17_0;
   @Shadow
   public Camera camera$v1_16_1;
   @Shadow
   public Vec3 cameraPos$v1_21_9;
   @Shadow
   public Map<BlockEntityType<?>, BlockEntityRenderer_v1_21_9<?, ?>> renderers$v1_21_9;

   @Shadow
   public static void tryRender$v1_16_1(BlockEntity var0, Runnable var1) {
   }

   @Shadow
   public static <T extends BlockEntity> void setupAndRender$v1_17_0(
      BlockEntityRenderer_v1_17_0<T> var0, T var1, float var2, PoseStack var3, MultiBufferSource var4
   ) {
   }

   @Shadow
   public static <T extends BlockEntity> void setupAndRender$v1_21_5(
      BlockEntityRenderer_v1_17_0<T> var0, BlockEntity var1, float var2, PoseStack var3, MultiBufferSource var4, Vec3 var5
   ) {
   }

   @Shadow
   public abstract <E extends BlockEntity, S extends BlockEntityRenderState> BlockEntityRenderer_v1_21_9<E, S> getRenderer$v1_21_9(BlockEntity var1);

   @Shadow
   public abstract void submit$v1_21_9(BlockEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4);

   @Shadow
   public abstract void submit$v26_1(
      BlockEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, net.minecraft.client.renderer.state.level.CameraRenderState var4
   );

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBlockEntityRenderer(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32 && this.renderers$v1_17_0 == null) {
         return null;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 && this.renderers$v1_21_9 == null) {
         return null;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getRenderer$v1_21_9(
               (BlockEntity)var1
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.renderers$v1_17_0
               .get(((BlockEntity)var1).getType());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void bridge$render(
      @NotNull com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      float var3,
      CCCRIROROCORHRRIIOCIOHRCROIOHH var4,
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
         this.lunar$render((BlockEntityRenderer_v1_17_0)var1, (BlockEntity)var2, var3, var4, var5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         BlockEntityRenderer_v1_21_9 var6 = (BlockEntityRenderer_v1_21_9)var1;
         BlockEntity var7 = (BlockEntity)var2;
         if (var6 == null || !var7.hasLevel() || !var7.getType().isValid$v1_17_0(var7.getBlockState())) {
            return;
         }

         BlockEntityRenderState var8 = var6.createRenderState();
         var6.extractRenderState$v1_21_9(var7, var8, var3, this.cameraPos$v1_21_9, null);
         FeatureRenderDispatcher var9 = Minecraft.getInstance().gameRenderer.getFeatureRenderDispatcher$v1_21_9();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9;
         BufferSource var11 = var9.bufferSource$v1_21_9;
         SubmitNodeStorage var12 = var9.getSubmitNodeStorage$v1_21_9();
         var10.bridge$setBufferSource$v1_21_9(var5 instanceof BufferSource var13 ? var13 : var11);
         var10.bridge$setSubmitNodeStorage$v1_21_9(SubmitNodeStorage.newInstance());

         try {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
               this.submit$v1_21_9(var8, (PoseStack)var4, var9.getSubmitNodeStorage$v1_21_9(), new CameraRenderState());
            } else {
               this.submit$v26_1(var8, (PoseStack)var4, var9.getSubmitNodeStorage$v1_21_9(), new net.minecraft.client.renderer.state.level.CameraRenderState());
            }

            var9.renderAllFeatures$v1_21_9();
            var9.bufferSource$v1_21_9.endBatch();
         } finally {
            var10.bridge$setBufferSource$v1_21_9(var11);
            var10.bridge$setSubmitNodeStorage$v1_21_9(var12);
         }
      } else {
         BlockEntityRenderer_v1_21_9 var17 = (BlockEntityRenderer_v1_21_9)var1;
         BlockEntity var18 = (BlockEntity)var2;
         if (var17 == null || !var18.hasLevel() || !var18.getType().isValid$v1_17_0(var18.getBlockState())) {
            return;
         }

         BlockEntityRenderState var19 = var17.createRenderState();
         var17.extractRenderState$v26_2(var18, var19, var3, this.cameraPos$v1_21_9, null);
         SubmitNodeStorage var20 = new SubmitNodeStorage();
         this.submit$v26_1(var19, (PoseStack)var4, var20, new net.minecraft.client.renderer.state.level.CameraRenderState());
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var5, var20
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 32
   )
   @Unique
   private <R extends BlockEntityRenderer_v1_17_0<T>, T extends BlockEntity> void lunar$render(
      R var1, T var2, float var3, CCCRIROROCORHRRIIOCIOHRCROIOHH var4, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5
   ) {
      if (var1 != null && var2.hasLevel() && var2.getType().isValid$v1_17_0(var2.getBlockState())) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 27) {
            tryRender$v1_16_1(var2, () -> setupAndRender$v1_17_0(var1, var2, var3, (PoseStack)var4, (MultiBufferSource)var5));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 28) {
            setupAndRender$v1_17_0(var1, var2, var3, (PoseStack)var4, (MultiBufferSource)var5);
         } else {
            setupAndRender$v1_21_5(var1, var2, var3, (PoseStack)var4, (MultiBufferSource)var5, this.camera$v1_16_1.getPosition$v1_16_1());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 32
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <E extends BlockEntity> void lunar$dontRenderBlockEntity(E var1, float var2, PoseStack var3, MultiBufferSource var4, CallbackInfo var5) {
      if (this.lunar$skipVanillaRender((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1)
         )
       {
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @Inject(
      method = {"tryExtractRenderState$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <E extends BlockEntity> void lunar$dontRenderBlockEntity$v1_21_9(
      E var1, float var2, CrumblingOverlay var3, CallbackInfoReturnable<BlockEntityRenderState> var4
   ) {
      if (this.lunar$skipVanillaRender((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1)
         )
       {
         var4.setReturnValue(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"tryExtractRenderState$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <E extends BlockEntity> void lunar$dontRenderBlockEntity$v26_2(
      E var1,
      float var2,
      net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2.CrumblingOverlay var3,
      boolean var4,
      CallbackInfoReturnable<BlockEntityRenderState> var5
   ) {
      if (this.lunar$skipVanillaRender((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1)
         )
       {
         var5.setReturnValue(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private boolean lunar$skipVanillaRender(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      if (!var1.lunar$supportsTurbo()) {
         return false;
      } else {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = var2.CRHHOCCICHCIOOHROCCIRCHHCRHRRR();
         boolean var4 = var3 != null;
         if (var4) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = this.bridge$getBlockEntityRenderer(
               var1
            );
            if (var5 == null || var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var1)) {
               var4 = false;
            }
         }

         if (var1.bridge$isTurbo()) {
            if (var4) {
               return true;
            }

            var1.bridge$stopTurbo();
         } else if (var4 && var1.bridge$canTurbo()) {
            float var7 = var1.bridge$minimumTurboDistance();
            if (var7 != 0.0F) {
               COIIHHICRRRHRRCHHOIIORHHICIOOO var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.HORORIHCHCRCICRHOHHCOOORRCOCCC().bridge$getCameraPos();
               if (var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var1) < (double)var7) {
                  return false;
               }
            }

            var1.bridge$triggerRebuild(false);
         }

         return false;
      }
   }
}
