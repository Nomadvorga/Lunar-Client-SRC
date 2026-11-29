package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.lunarclient.apollo.module.nametag.NametagModule;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.model.EntityModel_v1_21_9;
import net.minecraft.client.model.Model_v1_21_9;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_21_9;
import net.minecraft.client.renderer.entity.RenderLayerParent_v1_21_9;
import net.minecraft.client.renderer.entity.layers.RenderLayer_v1_21_9;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v1_21_9.CrumblingOverlay;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.scores.Team;
import net.minecraft.world.scores.Team.Visibility;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin(
   value = {LivingEntityRenderer_v1_21_9.class},
   priority = 2000
)
public abstract class RROHRHCCHOHRRRCIOHHIICIRHRICCC<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel_v1_21_9<S>>
   extends EntityRenderer_v1_21_2<T, S>
   implements RenderLayerParent_v1_21_9<S, M> {
   @Final
   @Shadow
   public List<RenderLayer_v1_21_9<S, M>> layers;
   @Shadow
   public M model;

   @Shadow
   @Nullable
   public abstract RenderType getRenderType$v1_21_9(S var1, boolean var2, boolean var3, boolean var4);

   @Shadow
   @Nullable
   public abstract net.minecraft.client.renderer.rendertype.RenderType getRenderType$v1_21_11(S var1, boolean var2, boolean var3, boolean var4);

   @Shadow
   public abstract float getWhiteOverlayProgress(S var1);

   @Shadow
   public abstract int getModelTint(S var1);

   @Shadow
   public abstract Identifier getTextureLocation(S var1);

   @Shadow
   private static float solveBodyRot(LivingEntity var0, float var1, float var2) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private void lunar$highlightHook(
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
      S var13
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
      if (!var13.hasRedOverlay) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ICRHIHOHHOHHCOCHOICIOCCRIICIOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CCOIHOCCHCRIICICCORICRHHOCCORO();
         if (var14.isEnabled()
            && var13 instanceof AvatarRenderState var15
            && var14.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var15
            )) {
            var12.call(
               new Object[]{
                  var1, var2, var3, var4, var5, var6, var7, var14.RROORIOIRRROICIOHRHICIOIIROOIH().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F), var9, var10, var11
               }
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", "submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private void lunar$highlightHook(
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
      S var13
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
      if (!var13.hasRedOverlay) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ICRHIHOHHOHHCOCHOICIOCCRIICIOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CCOIHOCCHCRIICICCORICRHHOCCORO();
         if (var14.isEnabled()
            && var13 instanceof AvatarRenderState var15
            && var14.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var15
            )) {
            var12.call(
               new Object[]{
                  var1, var2, var3, var4, var5, var6, var7, var14.RROORIOIRRROICIOHRHICIOIIROOIH().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F), var9, var10, var11
               }
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"
      )}
   )
   private void lunar$highlightHook$v26_2(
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
      net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2.CrumblingOverlay var11,
      Operation<Void> var12,
      S var13
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
      if (!var13.hasRedOverlay) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ICRHIHOHHOHHCOCHOICIOCCRIICIOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CCOIHOCCHCRIICICCORICRHHOCCORO();
         if (var14.isEnabled()
            && var13 instanceof AvatarRenderState var15
            && var14.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var15
            )) {
            var12.call(
               new Object[]{
                  var1, var2, var3, var4, var5, var6, var7, var14.RROORIOIRRROICIOHRHICIOIIROOIH().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F), var9, var10, var11
               }
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"
      )}
   )
   private void lunar$highlightHook$v26_3(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      net.minecraft.client.renderer.rendertype.RenderType var5,
      int var6,
      int var7,
      int var8,
      UvMapping var9,
      int var10,
      Operation<Void> var11,
      S var12
   ) {
      var11.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
      if (!var12.hasRedOverlay) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ICRHIHOHHOHHCOCHOICIOCCRIICIOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CCOIHOCCHCRIICICCORICRHHOCCORO();
         if (var13.isEnabled()
            && var12 instanceof AvatarRenderState var14
            && var13.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var14
            )) {
            var11.call(
               new Object[]{var1, var2, var3, var4, var5, var6, var7, var13.RROORIOIRRROICIOHRHICIOIIROOIH().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F), var9, var10}
            );
         }
      }
   }

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$shouldShowName(T var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RHRHHICROIOIICRIIIOOOORIOCHHCR()
         .IIHCRRRORCCHCOCRHOIHICRHROHRHO(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1
         )) {
         var4.setReturnValue(true);
      }
   }

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$onShouldShowName(T var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      if (Minecraft.getInstance().player == null) {
         var4.setReturnValue(false);
      }
   }

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$hiddenNametagOverride(T var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      if (var1 != null && var1 != OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RHRHHICROIOIICRIIIOOOORIOCHHCR().isEnabled()) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(NametagModule.class)
               .ifPresent(
                  var2x -> {
                     com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2x;
                     UUID var4x = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1)
                        .bridge$getUniqueID();
                     if (var3.CIHCCCICCIHOORHHIIORCHICRIROCI(var4x)) {
                        var4.setReturnValue(false);
                     }
                  }
               );
         }
      }
   }

   @WrapOperation(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/scores/Team;getNameTagVisibility()Lnet/minecraft/world/scores/Team$Visibility;"
      )}
   )
   private Visibility apollo$shownNametagOverride(Team var1, Operation<Visibility> var2, @Local(argsOnly = true) LivingEntity var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RHRHHICROIOIICRIIIOOOORIOCHHCR().isEnabled()) {
         UUID var4 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3)
            .bridge$getUniqueID();
         boolean var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(NametagModule.class)
            .map(
               var1x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1x)
                     .CIORRIHHOHCOOOHRIIRORCORIIOIRH(var4)
            )
            .orElse(false);
         if (var5) {
            return Visibility.ALWAYS;
         }
      }

      return (Visibility)var2.call(new Object[]{var1});
   }

   @ModifyVariable(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private double apollo$usePlayerLocationInstead(double var1, LivingEntity var3) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.OVERRIDE_NAMETAG_RENDER_DISTANCE))
         .map(var2 -> this.entityRenderDispatcher.camera.entity.position().distanceToSqr(var3.position()))
         .orElse(var1);
   }

   @ModifyConstant(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      constant = {@Constant(
         floatValue = 32.0F
      )}
   )
   private float apollo$shouldShowName$sneaking(float var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.OVERRIDE_NAMETAG_RENDER_DISTANCE))
         .map(
            var0 -> (float)((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIICOCHROOOORCCICIOIOHIOCCROHR)var0)
                     .OHIOROHHHRRIOOHOOROCROIOOROOHR()
                  / 2.0F
         )
         .orElse(var1);
   }

   @Inject(
      method = {"isEntityUpsideDown"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$shouldFlipEntity(LivingEntity var1, CallbackInfoReturnable<Boolean> var2) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
         .ifPresent(
            var2x -> {
               com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH var3 = (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH)var2x;
               if (var3.OOIORHOIHRHICOHHCCCRHHICRORRII(var1.id)) {
                  var2.setReturnValue(true);
               }
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V",
         ordinal = 0
      )}
   )
   private void lunar$captureValues$1(
      S var1, PoseStack var2, MultiBufferSource var3, int var4, CallbackInfo var5, @Share("yRot") LocalFloatRef var6, @Share("xRot") LocalFloatRef var7
   ) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI
         )
       {
         var6.set(var1.yRot);
         var7.set(var1.xRot);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapWithCondition(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private boolean lunar$skipEntityModelRendering(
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
      CrumblingOverlay var11
   ) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @WrapWithCondition(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", "submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private boolean lunar$skipEntityModelRendering(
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
      CrumblingOverlay var11
   ) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapWithCondition(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"
      )}
   )
   private boolean lunar$skipEntityModelRendering$v26_2(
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
      net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2.CrumblingOverlay var11
   ) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"
      )}
   )
   private boolean lunar$skipEntityModelRendering$v26_3(
      SubmitNodeCollector var1,
      Model_v1_21_9 var2,
      Object var3,
      PoseStack var4,
      net.minecraft.client.renderer.rendertype.RenderType var5,
      int var6,
      int var7,
      int var8,
      UvMapping var9,
      int var10
   ) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onPreRenderPlayer$v1_21_9(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      this.lunar$onPreRenderPlayer((S)var1, var2, var3, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onPreRenderPlayer$v26_1(
      S var1, PoseStack var2, SubmitNodeCollector var3, net.minecraft.client.renderer.state.level.CameraRenderState var4, CallbackInfo var5
   ) {
      this.lunar$onPreRenderPlayer((S)var1, var2, var3, var5);
   }

   @Unique
   private void lunar$onPreRenderPlayer(S var1, PoseStack var2, SubmitNodeCollector var3, CallbackInfo var4) {
      if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5
         )
       {
         if (!var5.bridge$isSpectator() && !var5.bridge$isInvisible()) {
            com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = (com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.bridge$getEmoteController();
            if (var6 != null && var6.RCOROIIHHIHICROHIRHRCRIHRRHIIH() != null) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  if (var3.order(0) instanceof SubmitNodeCollection var7) {
                     Pose var14 = var2.last().copy$v1_20_5();
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        var14, var5, false, -1
                     );
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                        var7.translucentModels$v26_3.submit(var9);
                     } else {
                        var7.translucentModels$v26_2.submit(var9);
                     }

                     if (var1.outlineColor$v1_21_9 != 0) {
                        var7.outline$v26_2
                           .submit(
                              new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 var14, var5, true, var1.outlineColor$v1_21_9
                              )
                           );
                     }
                  }
               } else if (var3.order(0) instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var12
                  )
                {
                  var12.lunar$getEmoteSubmissions()
                     .add(
                        new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           var2.last().copy$v1_20_5(), var5
                        )
                     );
               }

               var4.cancel();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
                  && com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CICHCHORCCIORCHRORICRHRHOOCCIH()
                  )
                {
                  com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = (com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5.bridge$getEmoteController();
                  if (var13 == null) {
                     return;
                  }

                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var16 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
                     )
                     .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                  float var17 = var13.HRICCRCHCIHRCICOORIOHCICRHCOOC.OCOICCHOIOIHCHIIHOOHHIOCHIROIH.scale * var1.scale;
                  float var10 = var5.bridge$getBodyRot();
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var11 = var16.HOCOHICHOHIORIOCHOCOHOIRIOIORR();
                  var11.bridge$pushPose();
                  var11.bridge$scale(var17, var17, var17);
                  var11.bridge$rotateDegrees(0.0F, 180.0F - (var10 - 180.0F), 0.0F);
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
                     .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
                     .HRHRHOIHHCROROIOIRHOCRRIROCIRH(var5)) {
                     com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.HHHIRROHOOORRHIRHRIIRIIRHHCCRH
                        .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var16, var5, null, 0.0F, var1.outlineColor$v1_21_9 != 0 ? var1.outlineColor$v1_21_9 : -1);
                  }

                  com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.IHOOOCRRCRICOHHICIIIIIHOORORHI
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var16, var5, null, var10, -1);
                  var11.bridge$popPose();
               }
            }
         }
      }
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$fastExtract$v1_21_9(T var1, S var2, float var3, CallbackInfo var4) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .RIHRRHIHOCROOIORRCCROCORRIOCIC()
         && !var5.lunar$staleState()
         && var5.lunar$getLastRenderState() == var2) {
         if (var2.leashStates$v1_21_6 == null) {
            if (var1 instanceof Leashable var6 && var6.getLeashHolder() != null) {
               return;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 34
               || var2.hitboxesRenderState$v1_21_5 == null
                  && var2.serverHitboxesRenderState$v1_21_5 == null
                  && !Minecraft.getInstance().debugEntries$v1_21_9.isCurrentlyEnabled(DebugScreenEntries.ENTITY_HITBOXES)) {
               super.extractRenderState(var1, var2, var3);
               float var9 = Mth.rotLerp(var3, var1.yHeadRotO, var1.yHeadRot);
               var2.bodyRot = solveBodyRot(var1, var9, var3);
               var2.yRot = Mth.wrapDegrees(var9 - var2.bodyRot);
               var2.xRot = var1.getXRot$v1_21_2(var3);
               if (var2.isUpsideDown) {
                  var2.xRot *= -1.0F;
                  var2.yRot *= -1.0F;
               }

               if (!var1.isPassenger() && var1.isAlive()) {
                  var2.walkAnimationPos = var1.walkAnimation$v1_19_4.position(var3);
                  var2.walkAnimationSpeed = var1.walkAnimation$v1_19_4.speed(var3);
               } else {
                  var2.walkAnimationPos = 0.0F;
                  var2.walkAnimationSpeed = 0.0F;
               }

               if (var1.getVehicle() instanceof LivingEntity var7) {
                  var2.wornHeadAnimationPos = var7.walkAnimation$v1_19_4.position(var3);
               } else {
                  var2.wornHeadAnimationPos = var2.walkAnimationPos;
               }

               var2.deathTime = var1.deathTime > 0 ? (float)var1.deathTime + var3 : 0.0F;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                  var2.ticksSinceKineticHitFeedback$v1_21_11 = var1.getTicksSinceLastKineticHitFeedback$v1_21_11(var3);
               }

               var4.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = {@At("RETURN")}
   )
   private void lunar$customEntityRenderStates(T var1, S var2, float var3, CallbackInfo var4) {
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2)
         .lunar$extractLivingEntity(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         ordinal = 0
      )}
   )
   private void lunar$submitPlayerRenders$v1_21_9(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      this.lunar$submitPlayerRenders$v1_21_9((S)var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         ordinal = 0
      )}
   )
   private void lunar$submitPlayerRenders$v26_1(
      S var1, PoseStack var2, SubmitNodeCollector var3, net.minecraft.client.renderer.state.level.CameraRenderState var4, CallbackInfo var5
   ) {
      this.lunar$submitPlayerRenders$v1_21_9((S)var1, var2, var3);
   }

   @Unique
   private void lunar$submitPlayerRenders$v1_21_9(S var1, PoseStack var2, SubmitNodeCollector var3) {
      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var4
         )
       {
         for (com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 : var4.lunar$getRenderSubmits$v1_21_2()) {
            int var10003;
            float var10004;
            boolean var10006;
            label17: {
               var10003 = var1.lightCoords$v1_21_9;
               var10004 = var4.lunar$getPartialTick$v1_21_2();
               if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var7
                  && var7.lunar$isGlowWithDepth()) {
                  var10006 = true;
                  break label17;
               }

               var10006 = false;
            }

            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var6, var2, var3, var10003, var10004, var1.outlineColor$v1_21_9, var10006
            );
            this.lunar$testSubmitHighlight((S)var1, var4, var6, var2, var3);
         }
      }
   }

   @Unique
   private void lunar$testSubmitHighlight(
      S var1,
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var2,
      com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3,
      PoseStack var4,
      SubmitNodeCollector var5
   ) {
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = var3.highlightEntry();
      if (var6 != null
         && var6.HCRHCIRHCOHHOOICCHHORHHCRHIHRO()
         && var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var7
         && var7.HCORIHRHCCCICRRHROHHIOCRHRICHO()
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHIHHIOIOCHHROCORCHCIIROOOCII
         )
       {
         this.lunar$flushFeatures();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var8 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4
            )
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .IHHCOROIHIRCROIHHCRIHOOCCCRHOR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var8,
               var6,
               () -> {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var3, var4, var5, var1.lightCoords$v1_21_9, var2.lunar$getPartialTick$v1_21_2(), 0, false
                  );
                  this.lunar$flushFeatures();
               }
            );
         return;
      }
   }

   @Unique
   private void lunar$flushFeatures() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ROIOORHHOCHOHROOHIRCCICHHHORIC();
      } else {
         FeatureRenderDispatcher var1 = Minecraft.getInstance().gameRenderer.featureRenderDispatcher$v1_21_9;
         var1.renderAllFeatures$v1_21_9();
         var1.bufferSource$v1_21_9.endBatch();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Inject(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$invisiblePlayerSubmit(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5, @Local RenderType var6) {
      if (var6 == null) {
         if (this.model instanceof PlayerModel var7) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .ORRIOORIOORCCCICHIIHOHHCICIHRR = var7;
            var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .renderType$v1_21_9(this.getTextureLocation((S)var1));
            int var12 = LivingEntityRenderer_v1_21_9.getOverlayCoords(var1, this.getWhiteOverlayProgress((S)var1));
            byte var9 = -1;
            int var10 = ARGB.multiply(var9, this.getModelTint((S)var1));
            var3.submitModel$v1_21_9(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH,
               var1,
               var2,
               var6,
               var1.lightCoords$v1_21_9,
               var12,
               var10,
               null,
               var1.outlineColor$v1_21_9,
               null
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Inject(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$invisiblePlayerSubmit$V1_21_11(
      S var1,
      PoseStack var2,
      SubmitNodeCollector var3,
      CameraRenderState var4,
      CallbackInfo var5,
      @Local net.minecraft.client.renderer.rendertype.RenderType var6
   ) {
      if (var6 == null) {
         if (this.model instanceof PlayerModel var7) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .ORRIOORIOORCCCICHIIHOHHCICIHRR = var7;
            var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .renderType$v1_21_11(this.getTextureLocation((S)var1));
            int var12 = LivingEntityRenderer_v1_21_9.getOverlayCoords(var1, this.getWhiteOverlayProgress((S)var1));
            byte var9 = -1;
            int var10 = ARGB.multiply(var9, this.getModelTint((S)var1));
            var3.submitModel$v1_21_11(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH,
               var1,
               var2,
               var6,
               var1.lightCoords$v1_21_9,
               var12,
               var10,
               null,
               var1.outlineColor$v1_21_9,
               null
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$invisiblePlayerSubmit(
      S var1,
      PoseStack var2,
      SubmitNodeCollector var3,
      net.minecraft.client.renderer.state.level.CameraRenderState var4,
      CallbackInfo var5,
      @Local net.minecraft.client.renderer.rendertype.RenderType var6
   ) {
      if (var6 == null) {
         if (this.model instanceof PlayerModel var7) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .ORRIOORIOORCCCICHIIHOHHCICIHRR = var7;
            var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .renderType$v1_21_11(this.getTextureLocation((S)var1));
            int var12 = LivingEntityRenderer_v1_21_9.getOverlayCoords(var1, this.getWhiteOverlayProgress((S)var1));
            byte var9 = -1;
            int var10 = ARGB.multiply(var9, this.getModelTint((S)var1));
            var3.submitModel$v1_21_11(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH,
               var1,
               var2,
               var6,
               var1.lightCoords$v1_21_9,
               var12,
               var10,
               null,
               var1.outlineColor$v1_21_9,
               null
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submit$v26_1(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$invisiblePlayerSubmit$v26_2(
      S var1,
      PoseStack var2,
      SubmitNodeCollector var3,
      net.minecraft.client.renderer.state.level.CameraRenderState var4,
      CallbackInfo var5,
      @Local net.minecraft.client.renderer.rendertype.RenderType var6
   ) {
      if (var6 == null) {
         if (this.model instanceof PlayerModel var7) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .ORRIOORIOORCCCICHIIHOHHCICIHRR = var7;
            var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH
               .renderType$v1_21_11(this.getTextureLocation((S)var1));
            int var12 = LivingEntityRenderer_v1_21_9.getOverlayCoords(var1, this.getWhiteOverlayProgress((S)var1));
            byte var9 = -1;
            int var10 = ARGB.multiply(var9, this.getModelTint((S)var1));
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               var3.submitModel$v26_3(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH,
                  var1,
                  var2,
                  var6,
                  var1.lightCoords$v1_21_9,
                  var12,
                  var10,
                  null,
                  var1.outlineColor$v1_21_9
               );
            } else {
               var3.submitModel$v26_2(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCHOHOORHCOIICOHCHROCHHHIRRH,
                  var1,
                  var2,
                  var6,
                  var1.lightCoords$v1_21_9,
                  var12,
                  var10,
                  null,
                  var1.outlineColor$v1_21_9,
                  null
               );
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;isHidden()Z"
      )}
   )
   private static boolean lunar$rewindForceNametagRenderingInFreecam$v26_2(Hud var0, Operation<Boolean> var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      return var2.CRROROCORRCIRRHIIORHICIRIHICIH(var0x -> !var0x.HCCRCIHCIORCOHIICRCOIHICOIICOR().RRIROCIRIIHICICIRIICCCRRHRORCH().isFixedToPlayer())
         ? false
         : (Boolean)var1.call(new Object[]{var0});
   }
}
