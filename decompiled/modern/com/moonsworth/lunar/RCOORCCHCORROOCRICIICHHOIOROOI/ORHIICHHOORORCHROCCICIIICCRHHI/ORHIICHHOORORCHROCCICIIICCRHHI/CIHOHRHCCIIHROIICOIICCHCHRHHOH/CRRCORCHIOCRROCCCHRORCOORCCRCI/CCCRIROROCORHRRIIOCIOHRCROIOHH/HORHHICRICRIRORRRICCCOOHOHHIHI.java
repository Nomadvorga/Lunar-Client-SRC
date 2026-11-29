package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.lunarclient.apollo.module.nametag.NametagModule;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel_v1_21_2;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.RenderLayerParent_v1_21_2;
import net.minecraft.client.renderer.entity.layers.RenderLayer_v1_21_2;
import net.minecraft.client.renderer.entity.player.PlayerRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.scores.Team;
import net.minecraft.world.scores.Team.Visibility;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 32
)
@Mixin(
   value = {LivingEntityRenderer_v1_21_2.class},
   priority = 2000
)
public abstract class HORHHICRICRIRORRRICCCOOHOHHIHI<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel_v1_21_2<S>>
   extends EntityRenderer_v1_21_2<T, S>
   implements RenderLayerParent_v1_21_2<S, M> {
   @Final
   @Shadow
   public List<RenderLayer_v1_21_2<S, M>> layers;
   @Shadow
   public M model;

   @WrapOperation(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel_v1_21_2;renderToBuffer$v1_21_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
      )}
   )
   private void lunar$highlightHook(EntityModel_v1_21_2 var1, PoseStack var2, VertexConsumer var3, int var4, int var5, int var6, Operation<Void> var7, S var8) {
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      if (!var8.hasRedOverlay) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ICRHIHOHHOHHCOCHOICIOCCRIICIOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CCOIHOCCHCRIICICCORICRHHOCCORO();
         if (var9.isEnabled()
            && var8 instanceof AvatarRenderState var10
            && var9.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var10
            )) {
            this.model.renderToBuffer$v1_21_0(var2, var3, var4, var5, var9.RROORIOIRRROICIOHRHICIOIIROOIH().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F));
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
   private static void apollo$shouldFlipEntity(LivingEntity var0, CallbackInfoReturnable<Boolean> var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
         .ifPresent(
            var2 -> {
               com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH var3 = (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH)var2;
               if (var3.OOIORHOIHRHICOHHCCCRHHICRORRII(var0.id)) {
                  var1.setReturnValue(true);
               }
            }
         );
   }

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

   @Inject(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel_v1_21_2;setupAnim(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)V"
      )},
      cancellable = true
   )
   private void lunar$skipEntityModelRendering(
      S var1, PoseStack var2, MultiBufferSource var3, int var4, CallbackInfo var5, @Share("yRot") LocalFloatRef var6, @Share("xRot") LocalFloatRef var7
   ) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI
         )
       {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI = false;
         var5.cancel();

         for (RenderLayer_v1_21_2 var9 : this.layers) {
            if (var9 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH
               )
             {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH var10 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH)var9;
               if (var10.RHHOOIRHIIICCHORIIHHIRHOOORROH().HRRHIHCOICHIOHORICOCHIRIRRICOR()) {
                  var9.render(var2, var3, var4, var1, var6.get(), var7.get());
               }
            }
         }

         var2.popPose();
         super.render$v1_21_2(var1, var2, var3, var4);
      }
   }

   @Inject(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onPreRenderPlayer(S var1, PoseStack var2, MultiBufferSource var3, int var4, CallbackInfo var5) {
      if (this instanceof PlayerRenderer_v1_21_2
         && var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC var7 = com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var6,
            var1.x,
            var1.y,
            var1.z,
            var1.ageInTicks % 1.0F,
            var4,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var3,
            -1
         );
         if (var7.isCancelled()) {
            var5.cancel();
            if (var7.RHCHRIRIHIIHHIRROOCCRHCOHIHCII() != null && var7.RHCHRIRIHIIHHIRROOCCRHCOHIHCII().IIOCROIIIHIOIRROORICOCIRRRHHIO() != null) {
               var7.RHCHRIRIHIIHHIRROOCCRHCOHIHCII()
                  .IIOCROIIIHIOIRROORICOCIRRRHHIO()
                  .forEach(
                     var1x -> {
                        RenderType var2x = null;
                        if (!var1x.RIHOHHOCHRCICOOICCOICCIRRCRICO().bridge$getPath().equalsIgnoreCase("empty")) {
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var3x = var1x.RIHOHHOCHRCICOOICCOICCIRRCRICO();
                           if (var3x.bridge$getDomain().equalsIgnoreCase("s_b")
                              && var3x.bridge$getPath().contains("armor_")
                              && var3x.bridge$getPath().contains("default.png")) {
                              return;
                           }

                           var2x = (RenderType)var1x.HCOOOCCOOROHCHHICCHCOCORHIOCRR().get(var1x.RIHOHHOCHRCICOOICCOICCIRRCRICO());
                        }

                        var1x.CRIROHHROHRIIIOORRRRHRCRROHCOO()
                           .accept(
                              var3 instanceof OutlineBufferSource,
                              var2x == null
                                 ? null
                                 : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var3.getBuffer$v1_16_1(
                                    var2x
                                 )
                           );
                     }
                  );
            }
         }
      }
   }

   @Inject(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At("TAIL")}
   )
   private void lunar$onPostRenderPlayer(S var1, PoseStack var2, MultiBufferSource var3, int var4, CallbackInfo var5) {
      if (this instanceof LivingEntityRenderer_v1_21_2 var6
         && var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var7
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var7,
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var6.model,
                     1.0F
                  )
            );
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
}
