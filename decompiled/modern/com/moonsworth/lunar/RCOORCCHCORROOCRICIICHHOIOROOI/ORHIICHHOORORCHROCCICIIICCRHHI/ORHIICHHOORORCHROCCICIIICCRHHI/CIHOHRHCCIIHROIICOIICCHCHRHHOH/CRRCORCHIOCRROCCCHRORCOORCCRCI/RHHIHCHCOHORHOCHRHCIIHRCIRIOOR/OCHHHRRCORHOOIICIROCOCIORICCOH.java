package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.lunarclient.apollo.module.limb.BodyPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.model.Model_v1_21_9;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.SubmitNodeStorage.ModelSubmit;
import net.minecraft.client.renderer.SubmitNodeStorage.TranslucentModelSubmit;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v1_21_9;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33,
   max = 38
)
@Mixin({ModelFeatureRenderer_v1_21_9.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Final
   @Shadow
   public PoseStack poseStack;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapMethod(
      method = {"renderModel$v1_21_9"}
   )
   private <S> void lunar$restoreModelVisibility$v1_21_9(
      ModelSubmit<S> var1, RenderType var2, VertexConsumer var3, OutlineBufferSource var4, BufferSource var5, Operation<Void> var6
   ) {
      if (var1.model instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var7
         )
       {
         com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI var13 = new com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI(
            var7
         );

         try {
            var6.call(new Object[]{var1, var2, var3, var4, var5});
         } catch (Throwable var12) {
            try {
               var13.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }

            throw var12;
         }

         var13.close();
      } else {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapMethod(
      method = {"renderModel$v1_21_11"}
   )
   private <S> void lunar$restoreModelVisibility$v1_21_11(
      ModelSubmit<S> var1,
      net.minecraft.client.renderer.rendertype.RenderType var2,
      VertexConsumer var3,
      OutlineBufferSource var4,
      BufferSource var5,
      Operation<Void> var6
   ) {
      if (var1.model instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var7
         )
       {
         com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI var13 = new com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI(
            var7
         );

         try {
            var6.call(new Object[]{var1, var2, var3, var4, var5});
         } catch (Throwable var12) {
            try {
               var13.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }

            throw var12;
         }

         var13.close();
      } else {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"renderModel$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/Model_v1_21_9;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
      )}
   )
   private <S> void lunar$handlePlayerBodyPartVisibility$v1_21_9(
      ModelSubmit<S> var1, RenderType var2, VertexConsumer var3, OutlineBufferSource var4, BufferSource var5, CallbackInfo var6
   ) {
      Model_v1_21_9 var7 = var1.model;
      if (var7 instanceof PlayerModel) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var7;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.state,
                     var8,
                     1.0F
                  )
            );
         if (var9 != null) {
            this.lunar$evalBone(var8.bridge$bipedHead(), BodyPart.HEAD, var9, false);
            this.lunar$evalBone(var8.bridge$bipedBody(), BodyPart.TORSO, var9, false);
            this.lunar$evalBone(var8.bridge$bipedRightArm(), BodyPart.RIGHT_ARM, var9, false);
            this.lunar$evalBone(var8.bridge$bipedLeftArm(), BodyPart.LEFT_ARM, var9, false);
            this.lunar$evalBone(var8.bridge$bipedRightLeg(), BodyPart.RIGHT_LEG, var9, false);
            this.lunar$evalBone(var8.bridge$bipedLeftLeg(), BodyPart.LEFT_LEG, var9, false);
            this.lunar$evalBone(var8.bridge$bipedHeadwear(), BodyPart.HEAD, var9, true);
            this.lunar$evalBone(var8.bridge$jacket(), BodyPart.TORSO, var9, true);
            this.lunar$evalBone(var8.bridge$rightSleeve(), BodyPart.RIGHT_ARM, var9, true);
            this.lunar$evalBone(var8.bridge$leftSleeve(), BodyPart.LEFT_ARM, var9, true);
            this.lunar$evalBone(var8.bridge$rightPants(), BodyPart.RIGHT_LEG, var9, true);
            this.lunar$evalBone(var8.bridge$leftPants(), BodyPart.LEFT_LEG, var9, true);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"renderModel$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/Model_v1_21_9;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
      )}
   )
   private <S> void lunar$handlePlayerBodyPartVisibility$v1_21_11(
      ModelSubmit<S> var1,
      net.minecraft.client.renderer.rendertype.RenderType var2,
      VertexConsumer var3,
      OutlineBufferSource var4,
      BufferSource var5,
      CallbackInfo var6
   ) {
      Model_v1_21_9 var7 = var1.model;
      if (var7 instanceof PlayerModel) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var7;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.state,
                     var8,
                     1.0F
                  )
            );
         if (var9 != null) {
            this.lunar$evalBone(var8.bridge$bipedHead(), BodyPart.HEAD, var9, false);
            this.lunar$evalBone(var8.bridge$bipedBody(), BodyPart.TORSO, var9, false);
            this.lunar$evalBone(var8.bridge$bipedRightArm(), BodyPart.RIGHT_ARM, var9, false);
            this.lunar$evalBone(var8.bridge$bipedLeftArm(), BodyPart.LEFT_ARM, var9, false);
            this.lunar$evalBone(var8.bridge$bipedRightLeg(), BodyPart.RIGHT_LEG, var9, false);
            this.lunar$evalBone(var8.bridge$bipedLeftLeg(), BodyPart.LEFT_LEG, var9, false);
            this.lunar$evalBone(var8.bridge$bipedHeadwear(), BodyPart.HEAD, var9, true);
            this.lunar$evalBone(var8.bridge$jacket(), BodyPart.TORSO, var9, true);
            this.lunar$evalBone(var8.bridge$rightSleeve(), BodyPart.RIGHT_ARM, var9, true);
            this.lunar$evalBone(var8.bridge$leftSleeve(), BodyPart.LEFT_ARM, var9, true);
            this.lunar$evalBone(var8.bridge$rightPants(), BodyPart.RIGHT_LEG, var9, true);
            this.lunar$evalBone(var8.bridge$leftPants(), BodyPart.LEFT_LEG, var9, true);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"render$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderModel(SubmitNodeCollection var1, BufferSource var2, OutlineBufferSource var3, BufferSource var4, CallbackInfo var5) {
      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var6
         )
       {
         for (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 : var6.lunar$getEmoteSubmissions()) {
            this.lunar$renderEmote(var8.CCICCRCCCCHIOROCHRIHRIHOCRIRCO(), var8.CCHIHRHIOIOCOCOIHHOCOORHIHCRRC(), var2, var3);
         }
      }

      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_OPAQUE,
            this.lunar$createDrainRenderContext(var2)
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"renderSolid$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderModel$v26_1(SubmitNodeCollection var1, BufferSource var2, OutlineBufferSource var3, BufferSource var4, CallbackInfo var5) {
      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var6
         )
       {
         for (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 : var6.lunar$getEmoteSubmissions()) {
            this.lunar$renderEmote(var8.CCICCRCCCCHIOROCHRIHRIHOCRIRCO(), var8.CCHIHRHIOIOCOCOIHHOCOORHIHCRRC(), var2, var3);
         }
      }

      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_OPAQUE,
            this.lunar$createDrainRenderContext(var2)
         );
   }

   @Unique
   private void lunar$renderEmote(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      Pose var2,
      MultiBufferSource var3,
      OutlineBufferSource var4
   ) {
      AvatarRenderState var5 = (AvatarRenderState)var1;
      Object var6;
      if (var5.outlineColor$v1_21_9 != 0) {
         var4.setColor$v1_21_9(var5.outlineColor$v1_21_9);
         var6 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var3,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4
         );
      } else {
         var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var3;
      }

      this.poseStack.pushPose();
      this.poseStack.last().set$v1_21_5(var2);
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC var7 = com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5,
         var5.x,
         var5.y,
         var5.z,
         var5.ageInTicks % 1.0F,
         var5.lightCoords$v1_21_9,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.poseStack,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var6,
         -1
      );
      if (!var7.isCancelled()) {
         this.poseStack.popPose();
      } else if (var7.RHCHRIRIHIIHHIRROOCCRHCOHIHCII() != null && var7.RHCHRIRIHIIHHIRROOCCRHCOHIHCII().IIOCROIIIHIOIRROORICOCIRRRHHIO() != null) {
         boolean var10000;
         label71: {
            if (var5.outlineColor$v1_21_9 != 0
               && var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var9
               && var9.lunar$isGlowWithDepth()) {
               var10000 = true;
               break label71;
            }

            var10000 = false;
         }

         boolean var8 = var10000;
         if (var8
            && var4 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var13
            )
          {
            var13.lunar$setDepthifyRenderTypesOnOutlineBufferSource(true);
         }

         for (com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var10 : var7.RHCHRIRIHIIHHIRROOCCRHCOHIHCII()
            .IIOCROIIIHIOIRROORICOCIRRRHHIO()) {
            HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var11 = null;
            if (!var10.RIHOHHOCHRCICOOICCOICCIRRCRICO().bridge$getPath().equalsIgnoreCase("empty")) {
               RROHRHCCHOHRRRCIOHHIICIRHRICCC var12 = var10.RIHOHHOCHRCICOOICCOICCIRRCRICO();
               if (var12.bridge$getDomain().equalsIgnoreCase("s_b")
                  && var12.bridge$getPath().contains("armor_")
                  && var12.bridge$getPath().contains("default.png")) {
                  continue;
               }

               var11 = var10.HCOOOCCOOROHCHHICCHCOCORHIOCRR().get(var10.RIHOHHOCHRCICOOICCOICCIRRCRICO());
            }

            boolean var10001;
            label61: {
               var17 = var10.CRIROHHROHRIIIOORRRRHRCRROHCOO();
               if (var6 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var16
                  && var16.isOutlineBufferSource()) {
                  var10001 = true;
                  break label61;
               }

               var10001 = false;
            }

            var17.accept(
               var10001,
               var11 == null
                  ? null
                  : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var6.bridge$getBuffer(
                        var11
                     )
                     .orElseThrow()
            );
         }

         if (var8
            && var4 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var15
            )
          {
            var15.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
         }

         this.poseStack.popPose();
      } else {
         this.poseStack.popPose();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"render$v1_21_9"},
      at = {@At("TAIL")}
   )
   private void lunar$renderLayers$v1_21_9(SubmitNodeCollection var1, BufferSource var2, OutlineBufferSource var3, BufferSource var4, CallbackInfo var5) {
      this.lunar$renderLayers$v1_21_9(var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"renderTranslucent$v26_1"},
      at = {@At("TAIL")}
   )
   private void lunar$renderLayers$v26_1(SubmitNodeCollection var1, BufferSource var2, OutlineBufferSource var3, BufferSource var4, CallbackInfo var5) {
      this.lunar$renderLayers$v1_21_9(var1, var2, var3);
   }

   @Unique
   private void lunar$renderLayers$v1_21_9(SubmitNodeCollection var1, BufferSource var2, OutlineBufferSource var3) {
      for (TranslucentModelSubmit var5 : var1.getModelSubmits$v1_21_9().translucentModelSubmits) {
         ModelSubmit var6 = var5.modelSubmit;
         this.lunar$renderLayers(
            var2,
            var3,
            var6.model(),
            var6.state(),
            var6.pose(),
            var6.lightCoords(),
            var6.outlineColor(),
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var6).lunar$isGlowWithDepth()
         );
      }

      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_TRANSLUCENT,
            this.lunar$createDrainRenderContext(var2)
         );
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.POST_RENDER);
   }

   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR lunar$createDrainRenderContext(
      BufferSource var1
   ) {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
               new PoseStack()
            )
         )
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
         )
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
   }

   @Unique
   private void lunar$renderLayers(
      MultiBufferSource var1, OutlineBufferSource var2, Model_v1_21_9<?> var3, Object var4, Pose var5, int var6, int var7, boolean var8
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var9 = null;
      boolean var10 = false;
      if (var3 instanceof PlayerModel) {
         var9 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var3;
      } else if (var3 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11
         )
       {
         var9 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var11.ORRIOORIOORCCCICHIIHOHHCICIHRR;
      }

      if (var9 != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var19 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .HRHRHOIHHCROROIOIRHOCRRIROCIRH(var19)) {
            this.poseStack.pushPose();
            this.poseStack.last().set$v1_21_5(var5);
            if (var8
               && var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var12
               )
             {
               var12.lunar$setDepthifyRenderTypesOnOutlineBufferSource(true);
            }

            for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .COCOCIHIROOCIOIIROROOHROHIHCOR()
               .CHIROCICRCRIRHHCICHHRCCOOHHRIH()) {
               for (int var15 = 0; var15 < var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19); var15++) {
                  if (!var10) {
                     var3.setupAnim(var4);
                     var10 = true;
                  }

                  var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19, var9, var15);
                  Optional var16 = var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19, var15);
                  if (!var16.isEmpty()) {
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var17;
                     if (var7 != 0) {
                        var2.setColor$v1_21_9(var7);
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var18 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1,
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2
                        );
                        var17 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var18)
                           .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                              (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.poseStack
                           )
                           .ORHIICHHOORORCHROCCICIIICCRHHI(var6)
                           .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                     } else {
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var22 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1;
                        var17 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var22)
                           .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                              (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.poseStack
                           )
                           .ORHIICHHOORORCHROCCICIIICCRHHI(var6)
                           .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                     }

                     this.poseStack.pushPose();
                     var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var17, var19, var9, var15);
                     this.poseStack.popPose();
                     var17.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
                  }
               }
            }

            if (var8
               && var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var21
               )
             {
               var21.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
            }

            this.poseStack.popPose();
         }
      }
   }

   @Inject(
      method = {"renderBatch$v1_21_11", "renderBatch$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void lunar$injectShaderCloakRender(
      BufferSource var1, OutlineBufferSource var2, Map<RenderType, List<ModelSubmit<?>>> var3, BufferSource var4, CallbackInfo var5
   ) {
      for (List var7 : var3.values()) {
         for (ModelSubmit var9 : var7) {
            if (var9.model instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10
               )
             {
               var10.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (AvatarRenderState)var9.state,
                  this.poseStack,
                  var9.pose,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1
               );
            }
         }
      }
   }

   @Unique
   private void lunar$evalBone(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      BodyPart var2,
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3,
      boolean var4
   ) {
      boolean var5 = var3.ROCIIRIHCHHCIOCHOHIROOOIHHHHIC().contains(var2) || var4 && var3.IHRIHHORHICHHRICHCOIOCIHCROHIR().contains(var2);
      if (var1 != null && var5) {
         var1.bridge$setVisible(false);
      }
   }
}
