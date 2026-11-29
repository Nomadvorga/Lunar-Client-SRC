package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.lunarclient.apollo.module.nametag.NametagModule;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel_v1_16_1;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.RenderLayerParent_v1_16_1;
import net.minecraft.client.renderer.entity.layers.RenderLayer_v1_16_1;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.Team;
import net.minecraft.world.scores.Team.Visibility;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin(
   value = {LivingEntityRenderer_v1_16_1.class},
   priority = 2000
)
public abstract class CRORHCOICCROICICCIOHROHOCIROOR<T extends LivingEntity, M extends EntityModel_v1_16_1<T>>
   extends EntityRenderer_v1_16_1<T>
   implements RenderLayerParent_v1_16_1<T, M> {
   @Shadow
   public List<RenderLayer_v1_16_1<T, M>> layers;
   @Shadow
   public M model;

   @Shadow
   public abstract float getWhiteOverlayProgress(T var1, float var2);

   @Shadow
   public abstract boolean isBodyVisible(T var1);

   @Shadow
   @Nullable
   public abstract RenderType getRenderType(T var1, boolean var2, boolean var3, boolean var4);

   @Inject(
      method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;isSpectator()Z",
         shift = Shift.BEFORE
      )}
   )
   private void lunar$highlightHook(
      T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6, CallbackInfo var7, @Share("ghost") LocalBooleanRef var8
   ) {
      if (var1.hurtTime <= 0 && var1.deathTime <= 0) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ICRHIHOHHOHHCOCHOICIOCCRIICIOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CCOIHOCCHCRIICICCORICRHHOCCORO();
         if (var9.isEnabled()
            && var1 instanceof Player var10
            && var9.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var10
            )) {
            int var11 = var9.RROORIOIRRROICIOHRHICIOIIROOIH().IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(0.0F);
            boolean var12 = this.isBodyVisible((T)var1);
            boolean var13 = !var12 && (var8.get() || !var1.isInvisibleTo(Minecraft.getInstance().player));
            RenderType var14 = this.getRenderType((T)var1, var12, var13, Minecraft.getInstance().shouldEntityAppearGlowing(var1));
            VertexConsumer var15 = var5.getBuffer$v1_16_1(var14);
            int var16 = OverlayTexture.pack(OverlayTexture.u(this.getWhiteOverlayProgress((T)var1, var3)), OverlayTexture.v(false));
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
               this.model.renderToBuffer$v1_21_0(var4, var15, var6, var16, var13 ? 16777215 : var11);
            } else {
               this.model
                  .renderToBuffer$v1_16_1(
                     var4,
                     var15,
                     var6,
                     var16,
                     com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var11),
                     com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var11),
                     com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var11),
                     var13 ? 0.0F : com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(var11)
                  );
            }
         }
      }
   }

   @ModifyExpressionValue(
      method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;isInvisibleTo(Lnet/minecraft/world/entity/player/Player;)Z"
      )}
   )
   private boolean lunar$translucentInvisiblePlayer$v1_16_5(boolean var1, @Local(argsOnly = true) LivingEntity var2, @Share("ghost") LocalBooleanRef var3) {
      if (var1
         && var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var4
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI var5 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI(
                     var4
                  )
            );
         if (var5 != null && var5.IRIOCCHIHOHHHHIOHRRHHHHOHIICOI()) {
            var3.set(true);
            return false;
         }
      }

      return var1;
   }

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$shouldShowName(LivingEntity var1, CallbackInfoReturnable<Boolean> var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RHRHHICROIOIICRIIIOOOORIOCHHCR()
         .IIHCRRRORCCHCOCRHOIHICRHROHRHO(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1
         )) {
         var2.setReturnValue(true);
      }
   }

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$onShouldShowName(T var1, CallbackInfoReturnable<Boolean> var2) {
      if (Minecraft.getInstance().player == null) {
         var2.setReturnValue(false);
      }
   }

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$hiddenNametagOverride(T var1, CallbackInfoReturnable<Boolean> var2) {
      if (var1 != null && var1 != OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RHRHHICROIOIICRIIIOOOORIOCHHCR().isEnabled()) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(NametagModule.class)
               .ifPresent(
                  var2x -> {
                     com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2x;
                     UUID var4 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1)
                        .bridge$getUniqueID();
                     if (var3.CIHCCCICCIHOORHHIIORCHICRIROCI(var4)) {
                        var2.setReturnValue(false);
                     }
                  }
               );
         }
      }
   }

   @WrapOperation(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z"},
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

   @Redirect(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;distanceToSqr(Lnet/minecraft/world/entity/Entity;)D"
      )}
   )
   private double apollo$usePlayerLocationInstead(EntityRenderDispatcher var1, Entity var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.OVERRIDE_NAMETAG_RENDER_DISTANCE))
         .map(var2x -> var1.camera.entity.position().distanceToSqr(var2.position()))
         .orElseGet(() -> var1.distanceToSqr(var2));
   }

   @ModifyConstant(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z"},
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

   @ModifyConstant(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z"},
      constant = {@Constant(
         floatValue = 64.0F
      )}
   )
   private float apollo$shouldShowName$standing(float var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.OVERRIDE_NAMETAG_RENDER_DISTANCE))
         .map(
            var0 -> (float)((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIICOCHROOOORCCICIOIOHIOCCROHR)var0)
                  .OHIOROHHHRRIOOHOOROCROIOOROOHR()
         )
         .orElse(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Inject(
      method = {"isEntityUpsideDown$v1_18_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void apollo$shouldFlipEntity(LivingEntity var0, CallbackInfoReturnable<Boolean> var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
         .ifPresent(
            var2 -> {
               com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH var3 = (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH)var2;
               if (var3.CRROROCORRCIRRHIIORHICIRIHICIH(var0.getUUID())) {
                  var1.setReturnValue(true);
               }
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"setupRotations$v1_16_1"},
      at = {@At("TAIL")}
   )
   public void apollo$setupRotations(T var1, PoseStack var2, float var3, float var4, float var5, CallbackInfo var6) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
         .ifPresent(
            var2x -> {
               com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH var3x = (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH)var2x;
               if (var3x.CRROROCORRCIRRHIIORHICIRIHICIH(var1.getUUID())) {
                  var2.translate(0.0, (double)(var1.getBbHeight() + 0.1F), 0.0);
                  var2.mulPose$v1_16_1(Vector3f.ZP.rotationDegrees(180.0F));
               }
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @WrapWithCondition(
      method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel_v1_16_1;prepareMobModel(Lnet/minecraft/world/entity/Entity;FFF)V"
      )}
   )
   private boolean lunar$captureValues$1(
      M var1, Entity var2, float var3, float var4, float var5, @Share("limbSwing") LocalFloatRef var6, @Share("limbSwingAmount") LocalFloatRef var7
   ) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI
         )
       {
         var6.set(var3);
         var7.set(var4);
         return false;
      } else {
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @WrapWithCondition(
      method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel_v1_16_1;setupAnim(Lnet/minecraft/world/entity/Entity;FFFFF)V"
      )}
   )
   private boolean lunar$captureValues$2(
      M var1,
      Entity var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      @Share("bobbing") LocalFloatRef var8,
      @Share("rotation") LocalFloatRef var9,
      @Share("$$11") LocalFloatRef var10
   ) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI
         )
       {
         var8.set(var5);
         var9.set(var6);
         var10.set(var7);
         return false;
      } else {
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel_v1_16_1;setupAnim(Lnet/minecraft/world/entity/Entity;FFFFF)V"
      )},
      cancellable = true
   )
   private void lunar$skipEntityModelRendering(
      T var1,
      float var2,
      float var3,
      PoseStack var4,
      MultiBufferSource var5,
      int var6,
      CallbackInfo var7,
      @Share("limbSwing") LocalFloatRef var8,
      @Share("limbSwingAmount") LocalFloatRef var9,
      @Share("bobbing") LocalFloatRef var10,
      @Share("rotation") LocalFloatRef var11,
      @Share("$$11") LocalFloatRef var12
   ) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI
         )
       {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI = false;
         var7.cancel();

         for (RenderLayer_v1_16_1 var14 : this.layers) {
            if (var14 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI
               )
             {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI var15 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI)var14;
               if (var15.RHHOOIRHIIICCHORIIHHIRHOOORROH().HRRHIHCOICHIOHORICOCHIRIRRICOR()) {
                  var14.render(var4, var5, var6, var1, var8.get(), var9.get(), var3, var10.get(), var11.get(), var12.get());
               }
            }
         }

         var4.popPose();
         super.render(var1, var2, var3, var4, var5, var6);
      }
   }

   @Inject(
      method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer_v1_16_1;scale(Lnet/minecraft/world/entity/LivingEntity;Lcom/mojang/blaze3d/vertex/PoseStack;F)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$changeEntityScale(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6, CallbackInfo var7) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1, 1.0F
               )
         );
      if (var8 != null) {
         float var9 = var8.getScale();
         var4.scale(var9, var9, var9);
      }
   }
}
