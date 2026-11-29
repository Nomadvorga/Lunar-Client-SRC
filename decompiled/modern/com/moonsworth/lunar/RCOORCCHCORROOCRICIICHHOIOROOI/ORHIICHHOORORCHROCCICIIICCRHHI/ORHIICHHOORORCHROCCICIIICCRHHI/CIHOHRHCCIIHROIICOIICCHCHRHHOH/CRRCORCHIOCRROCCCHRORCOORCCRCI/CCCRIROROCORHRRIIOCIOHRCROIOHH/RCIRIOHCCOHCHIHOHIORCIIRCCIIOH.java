package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.RenderStateShard.LineStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.SubmitNodeCollector.CustomGeometryRenderer;
import net.minecraft.client.renderer.entity.FishingHookRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.state.FishingHookRenderState;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({FishingHookRenderer_v1_21_2.class})
public class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Unique
   private static RenderType lunar$customLineType;
   @Unique
   private static float lunar$bobberAlpha = 1.0F;

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/projectile/FishingHook;Lnet/minecraft/client/renderer/entity/state/FishingHookRenderState;F)V"},
      at = {@At("RETURN")}
   )
   private void lunar$extractHookedIntoSelf$v1_21_2(FishingHook var1, FishingHookRenderState var2, float var3, CallbackInfo var4) {
      LocalPlayer var5 = Minecraft.getInstance().player;
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2)
         .lunar$setHookedIntoSelf(var5 != null && var1.getHookedIn() == var5);
   }

   @WrapOperation(
      method = {"vertex(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;IFIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(I)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyBobberColor$v1_21_2(VertexConsumer var0, int var1, Operation<VertexConsumer> var2) {
      int var3 = (int)((float)(var1 >> 24 & 0xFF) * lunar$bobberAlpha);
      return (VertexConsumer)var2.call(new Object[]{var0, var1 & 16777215 | var3 << 24});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_21_2(Lnet/minecraft/client/renderer/entity/state/FishingHookRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
         ordinal = 0
      )}
   )
   private VertexConsumer lunar$deferBobber$v1_21_2(
      MultiBufferSource var1,
      RenderType var2,
      Operation<VertexConsumer> var3,
      @Local(argsOnly = true) FishingHookRenderState var4,
      @Local(argsOnly = true) PoseStack var5,
      @Local(argsOnly = true) int var6
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC)FishingHookRenderer_v1_21_2.TEXTURE_LOCATION;
      lunar$bobberAlpha = lunar$getBobberAlpha(var4);
      if (lunar$bobberAlpha < 1.0F) {
         var2 = (RenderType)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HCOOROHOIIOIHHCIIHCICROROOOHRH(
            var7
         );
         if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HOIRRHIHICRCIRIHCCOCCRHHOOHRIH()
            )
          {
            float var8 = lunar$bobberAlpha;
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var9 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5)
               .bridge$last()
               .bridge$copy();
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var7, var9, var6, var8
            );
            lunar$bobberAlpha = 0.0F;
         }
      }

      return (VertexConsumer)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/FishingHookRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitCustomGeometry(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V",
         ordinal = 0
      )}
   )
   private void lunar$deferBobber$v1_21_9(
      SubmitNodeCollector var1,
      PoseStack var2,
      RenderType var3,
      CustomGeometryRenderer var4,
      Operation<Void> var5,
      @Local(argsOnly = true) FishingHookRenderState var6
   ) {
      float var7 = lunar$getBobberAlpha(var6);
      if (var7 >= 1.0F) {
         var5.call(new Object[]{var1, var2, var3, var4});
      } else if (!lunar$submitDeferredBobber$v1_21_9(var2, var4, var7)) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC)FishingHookRenderer_v1_21_2.TEXTURE_LOCATION;
         var5.call(
            new Object[]{
               var1,
               var2,
               (RenderType)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HCOOROHOIIOIHHCIIHCICROROOOHRH(
                  var8
               ),
               lunar$withBobberAlpha$v1_21_9(var4, var7)
            }
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/FishingHookRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", "submit$v26_1(Lnet/minecraft/client/renderer/entity/state/FishingHookRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitCustomGeometry(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V",
         ordinal = 0
      )}
   )
   private void lunar$deferBobber$v1_21_11(
      SubmitNodeCollector var1,
      PoseStack var2,
      net.minecraft.client.renderer.rendertype.RenderType var3,
      CustomGeometryRenderer var4,
      Operation<Void> var5,
      @Local(argsOnly = true) FishingHookRenderState var6
   ) {
      float var7 = lunar$getBobberAlpha(var6);
      if (var7 >= 1.0F) {
         var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC)FishingHookRenderer_v1_21_2.TEXTURE_LOCATION;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            var5.call(
               new Object[]{
                  var1,
                  var2,
                  (net.minecraft.client.renderer.rendertype.RenderType)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CCROCCCROHHCRHHHHROIHCHRCIRIII
                     .get(var8),
                  lunar$withBobberAlpha$v1_21_9(var4, var7)
               }
            );
         } else if (!lunar$submitDeferredBobber$v1_21_9(var2, var4, var7)) {
            var5.call(
               new Object[]{
                  var1,
                  var2,
                  (net.minecraft.client.renderer.rendertype.RenderType)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HCOOROHOIIOIHHCIIHCICROROOOHRH(
                     var8
                  ),
                  lunar$withBobberAlpha$v1_21_9(var4, var7)
               }
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   private static boolean lunar$submitDeferredBobber$v1_21_9(PoseStack var0, CustomGeometryRenderer var1, float var2) {
      if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HOIRRHIHICRCIRIHCCOCCRHHOOHRIH()
         )
       {
         return false;
      } else {
         Pose var3 = (Pose)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0)
            .bridge$last()
            .bridge$copy();
         CustomGeometryRenderer var4 = lunar$withBobberAlpha$v1_21_9(var1, var2);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC)FishingHookRenderer_v1_21_2.TEXTURE_LOCATION;
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var3x -> var4.render(
                     var3,
                     (VertexConsumer)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIRIRCIOOHOHICRRRICRHOORIRICRR(
                        var5
                     )
                  )
            );
         return true;
      }
   }

   @Unique
   private static float lunar$getBobberAlpha(FishingHookRenderState var0) {
      return ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0)
            .lunar$isHookedIntoSelf()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .ORRRICRRIHOIRCHCOCRRHOOHOICRCR()
         : 1.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   private static CustomGeometryRenderer lunar$withBobberAlpha$v1_21_9(CustomGeometryRenderer var0, float var1) {
      return var1 == 1.0F ? var0 : (var2, var3) -> {
         lunar$bobberAlpha = var1;
         var0.render(var2, var3);
         lunar$bobberAlpha = 1.0F;
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_21_2(Lnet/minecraft/client/renderer/entity/state/FishingHookRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
         ordinal = 1
      )}
   )
   private VertexConsumer lunar$modifyRenderType$v1_21_2(MultiBufferSource var1, RenderType var2, Operation<VertexConsumer> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var4.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         var2 = lunar$getCustomRenderType();
      }

      return (VertexConsumer)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/FishingHookRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitCustomGeometry(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V",
         ordinal = 1
      )}
   )
   private void lunar$modifyRenderType$v1_21_9(SubmitNodeCollector var1, PoseStack var2, RenderType var3, CustomGeometryRenderer var4, Operation<Void> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var6.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         var3 = lunar$getCustomRenderType();
      }

      var5.call(new Object[]{var1, var2, var3, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapOperation(
      method = {"stringVertex$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(I)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyLineColor(
      VertexConsumer var0, int var1, Operation<VertexConsumer> var2, @Local(argsOnly = true,ordinal = 3) float var3
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var4.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         var1 = var4.OCHHIROIOICRRCCOIIHRRIRICRCCRO(var3);
      }

      return (VertexConsumer)var2.call(new Object[]{var0, var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"stringVertex$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setLineWidth$v1_21_11(F)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyLineThickness(VertexConsumer var0, float var1, Operation<VertexConsumer> var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var3.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         var1 = var3.HOCIOHOCCCHCCCHRHIOOOHCCROOCCC();
      }

      return (VertexConsumer)var2.call(new Object[]{var0, var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"stringVertex$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(I)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyLineColor$v1_21_11(
      VertexConsumer var0, int var1, Operation<VertexConsumer> var2, @Local(argsOnly = true,ordinal = 3) float var3
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var4.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         var1 = var4.OCHHIROIOICRRCCOIIHRRIRICRCCRO(var3);
      }

      return (VertexConsumer)var2.call(new Object[]{var0, var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Unique
   private static RenderType lunar$getCustomRenderType() {
      if (lunar$customLineType == null) {
         LineStateShard var0 = new LineStateShard(OptionalDouble.empty()) {
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 26,
               max = 34
            )
            public void setupRenderState() {
               RenderSystem.lineWidth$v1_16_1(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
                     .HOCIOHOCCCHCCCHRHIOOOHCCROOCCC()
               );
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 26,
               max = 34
            )
            public void clearRenderState() {
               RenderSystem.lineWidth$v1_16_1(1.0F);
            }
         };
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 32) {
            lunar$customLineType = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
               "lunar_custom_hook_line",
               1536,
               RenderPipelines.LINES$v1_21_5,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CompositeState.builder()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.ITEM_ENTITY_TARGET)
                  .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 28) {
            lunar$customLineType = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
               "lunar_custom_hook_line",
               1536,
               RenderPipelines.LINE_STRIP$v1_21_5,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CompositeState.builder()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.ITEM_ENTITY_TARGET)
                  .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
            );
         } else {
            lunar$customLineType = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
               "lunar_custom_hook_line",
               DefaultVertexFormat.POSITION_COLOR_NORMAL$v1_17_0,
               Mode.LINE_STRIP$v1_17_0,
               1536,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CompositeState.builder()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.RENDERTYPE_LINES_SHADER$v1_17_0)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.TRANSLUCENT_TRANSPARENCY$v1_16_1)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.ITEM_ENTITY_TARGET)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.COLOR_DEPTH_WRITE$v1_16_1)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
                  .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
            );
         }
      }

      return lunar$customLineType;
   }
}
