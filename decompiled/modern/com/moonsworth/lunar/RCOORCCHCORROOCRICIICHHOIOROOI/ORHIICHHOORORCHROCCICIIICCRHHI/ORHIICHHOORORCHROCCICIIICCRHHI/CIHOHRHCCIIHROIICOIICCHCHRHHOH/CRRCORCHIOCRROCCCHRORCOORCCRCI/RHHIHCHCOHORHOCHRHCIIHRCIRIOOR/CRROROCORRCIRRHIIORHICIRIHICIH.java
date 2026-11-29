package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.limb.BodyPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import net.minecraft.client.model.Model_v1_21_9;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.model.player.PlayerEarsModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2.Submit;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer.Group;
import net.minecraft.client.renderer.oit.OitStage;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({ModelFeatureRenderer_v26_2.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH extends RenderTypeFeatureRenderer<Submit<?>> {
   @Final
   @Shadow
   public PoseStack poseStack;
   @Unique
   private final com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$bufferSource = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      this
   );
   @Unique
   private final com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$outlineBufferSource = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      this
   );

   @WrapOperation(
      method = {"prepareModel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/Model_v1_21_9;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
      )}
   )
   private <S> void lunar$handlePlayerBodyPartVisibility$v26_2(
      Model_v1_21_9<S> var1, PoseStack var2, VertexConsumer var3, int var4, int var5, int var6, Operation<Void> var7, @Local(argsOnly = true) Submit<S> var8
   ) {
      if (!(var1 instanceof PlayerModel)) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var9 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var8.state,
                     var9,
                     1.0F
                  )
            );
         if (var10 != null && (!var10.ROCIIRIHCHHCIOCHOHIROOOIHHHHIC().isEmpty() || !var10.IHRIHHORHICHHRICHCOIOCIHCROHIR().isEmpty())) {
            ArrayList var11 = new ArrayList(12);

            try {
               this.lunar$hideBone$v26_2(var9.bridge$bipedHead(), BodyPart.HEAD, var10, false, var11);
               this.lunar$hideBone$v26_2(var9.bridge$bipedBody(), BodyPart.TORSO, var10, false, var11);
               this.lunar$hideBone$v26_2(var9.bridge$bipedRightArm(), BodyPart.RIGHT_ARM, var10, false, var11);
               this.lunar$hideBone$v26_2(var9.bridge$bipedLeftArm(), BodyPart.LEFT_ARM, var10, false, var11);
               this.lunar$hideBone$v26_2(var9.bridge$bipedRightLeg(), BodyPart.RIGHT_LEG, var10, false, var11);
               this.lunar$hideBone$v26_2(var9.bridge$bipedLeftLeg(), BodyPart.LEFT_LEG, var10, false, var11);
               this.lunar$hideBone$v26_2(var9.bridge$bipedHeadwear(), BodyPart.HEAD, var10, true, var11);
               this.lunar$hideBone$v26_2(var9.bridge$jacket(), BodyPart.TORSO, var10, true, var11);
               this.lunar$hideBone$v26_2(var9.bridge$rightSleeve(), BodyPart.RIGHT_ARM, var10, true, var11);
               this.lunar$hideBone$v26_2(var9.bridge$leftSleeve(), BodyPart.LEFT_ARM, var10, true, var11);
               this.lunar$hideBone$v26_2(var9.bridge$rightPants(), BodyPart.RIGHT_LEG, var10, true, var11);
               this.lunar$hideBone$v26_2(var9.bridge$leftPants(), BodyPart.LEFT_LEG, var10, true, var11);
               var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
            } finally {
               for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var16 : var11) {
                  var16.bridge$setVisible(true);
               }
            }
         } else {
            var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         }
      }
   }

   @Inject(
      method = {"buildGroup"},
      at = {@At("TAIL")}
   )
   private void lunar$renderLayers$v26_2(FeatureFrameContext var1, List<Submit<?>> var2, CallbackInfo var3) {
      this.lunar$renderLayers$v26_2(var2);
   }

   @Unique
   private void lunar$renderLayers$v26_2(List<Submit<?>> var1) {
      for (Submit var3 : var1) {
         if (var3.renderType().hasBlending$v26_1() || var3.renderType().isOutline()) {
            this.lunar$renderLayers(
               var3.model(),
               var3.state(),
               var3.pose(),
               var3.lightCoords(),
               var3.renderType().isOutline(),
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var3)
                  .lunar$isGlowWithDepth(),
               var3.tintedColor()
            );
         }
      }
   }

   @Unique
   private void lunar$renderLayers(Model_v1_21_9<?> var1, Object var2, Pose var3, int var4, boolean var5, boolean var6, int var7) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var8 = null;
      boolean var9 = false;
      boolean var10 = var1 instanceof PlayerCapeModel || var1 instanceof PlayerEarsModel;
      if (!(
            var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
         && !var10) {
         if (var1 instanceof PlayerModel) {
            var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1;
         } else if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11
            )
          {
            var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var11.ORRIOORIOORCCCICHIIHOHHCICIHRR;
         }
      }

      if (var8 != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var21 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .HRHRHOIHHCROROIOIRHOCRRIROCIRH(var21)) {
            this.poseStack.pushPose();
            this.poseStack.last().set$v1_21_5(var3);
            this.lunar$outlineBufferSource.CCHHRCCRICCCOIIIIHHROIIOCORORR(var5 && var6);

            for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .COCOCIHIROOCIOIIROROOHROHIHCOR()
               .CHIROCICRCRIRHHCICHHRCCOOHHRIH()) {
               for (int var15 = 0; var15 < var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var21); var15++) {
                  if (!var9) {
                     var1.setupAnim(var2);
                     var9 = true;
                  }

                  var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var21, var8, var15);
                  Optional var16 = var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var21, var15);
                  if (!var16.isEmpty()) {
                     RROHRHCCHOHRRRCIOHHIICIRHRICCC var18 = (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var16.get();
                     HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var17;
                     if (var18.bridge$getPath().endsWith(".json")) {
                        var17 = null;
                     } else {
                        var17 = var14.OOCOCHORHCRCROHCICCHIIRCHCOIIR(var18)
                           .orElse(
                              com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RRCHOCOCIROHRIRIRHCRROCRCHIORC
                                 .get(var18)
                           );
                     }

                     if (var5 && var17 != null && !var17.bridge$isOutline()) {
                        var17 = (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var17.bridge$getOutline().orElse(null);
                        if (var17 == null) {
                           continue;
                        }
                     }

                     Object var20 = var5 ? this.lunar$outlineBufferSource : this.lunar$bufferSource;
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var19 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                        .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var20
                        )
                        .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.poseStack
                        )
                        .ORHIICHHOORORCHROCCICIIICCRHHI(var4)
                        .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                     this.poseStack.pushPose();
                     var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19, var21, var8, var15, var5 ? var7 : -1);
                     this.poseStack.popPose();
                     var19.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
                  }
               }
            }

            this.lunar$outlineBufferSource.CCHHRCCRICCCOIIIIHHROIIOCORORR(false);
            this.poseStack.popPose();
         }
      }
   }

   @Unique
   private void lunar$hideBone$v26_2(
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      BodyPart var2,
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3,
      boolean var4,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH> var5
   ) {
      boolean var6 = var3.ROCIIRIHCHHCIOCHOHIROOOIHHHHIC().contains(var2) || var4 && var3.IHRIHHORHICHHRICHCOIOCIHCROHIR().contains(var2);
      if (var1 != null && var6 && var1.bridge$isVisible()) {
         var5.add(var1);
         var1.bridge$setVisible(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   public void executeGroup$v26_2(@Nonnull FeatureFrameContext var1, int var2, @Nonnull List<Submit<?>> var3, boolean var4) {
      super.executeGroup$v26_2(var1, var2, var3, var4);
      Group var5 = (Group)this.groups.get(var2);
      this.lunar$bufferSource.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5);
      this.lunar$outlineBufferSource.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public void executeGroup$v26_3(
      @Nonnull FeatureFrameContext var1, @Nullable OitStage var2, @NonNull RenderPass var3, int var4, @Nonnull List<Submit<?>> var5, boolean var6
   ) {
      Group var7 = (Group)this.groups.get(var4);
      if (var2 != null) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var1, var2, var3);
      } else {
         super.executeGroup$v26_3(var1, null, var3, var4, var5, var6);
      }

      this.lunar$bufferSource.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var2);
      this.lunar$outlineBufferSource.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var2);
   }
}
