package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;

import com.lunarclient.apollo.module.limb.ArmorPiece;
import com.lunarclient.apollo.module.limb.LimbModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Collection;
import java.util.Optional;
import net.minecraft.client.model.EntityModel_v1_21_9;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer_v1_21_9;
import net.minecraft.client.renderer.entity.layers.RenderLayer_v1_21_9;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.block.SkullBlock.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({CustomHeadLayer_v1_21_9.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH<S extends LivingEntityRenderState, M extends EntityModel_v1_21_9<S> & HeadedModel>
   extends RenderLayer_v1_21_9<S, M> {
   @Shadow
   public abstract RenderType resolveSkullRenderType$v1_21_9(LivingEntityRenderState var1, Type var2);

   @Shadow
   public abstract net.minecraft.client.renderer.rendertype.RenderType resolveSkullRenderType$v1_21_11(LivingEntityRenderState var1, Type var2);

   @Inject(
      method = {"submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;FF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onRender$HEAD(PoseStack var1, SubmitNodeCollector var2, int var3, S var4, float var5, float var6, CallbackInfo var7) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI() != null) {
         if (var4 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var8
            )
          {
            Optional var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(LimbModule.class);
            if (var9.isPresent()) {
               Collection var10 = (Collection)((OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var9.get()).RHRHROHCOHHOHRIHOOCIHHIOCCCCCR().get(var8.bridge$getUniqueID());
               if (var10 != null && var10.contains(ArmorPiece.HELMET)) {
                  var7.cancel();
                  return;
               }
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var4
               )) {
               var7.cancel();
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Redirect(
      method = {"submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/layers/CustomHeadLayer_v1_21_9;resolveSkullRenderType$v1_21_9(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lnet/minecraft/world/level/block/SkullBlock$Type;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$associateSkullBlock$v1_21_9(
      CustomHeadLayer_v1_21_9 var1,
      LivingEntityRenderState var2,
      Type var3,
      PoseStack var4,
      SubmitNodeCollector var5,
      int var6,
      LivingEntityRenderState var7,
      float var8,
      float var9
   ) {
      ResolvableProfile var10 = var7.wornHeadProfile$v1_21_4;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var7,
         var10 != null
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var10.partialProfile$v1_21_9()
            : null
      );
      return this.resolveSkullRenderType$v1_21_9(var7, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Redirect(
      method = {"submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/layers/CustomHeadLayer_v1_21_9;resolveSkullRenderType$v1_21_11(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lnet/minecraft/world/level/block/SkullBlock$Type;)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private net.minecraft.client.renderer.rendertype.RenderType lunar$associateSkullBlock$v1_21_11(
      CustomHeadLayer_v1_21_9 var1,
      LivingEntityRenderState var2,
      Type var3,
      PoseStack var4,
      SubmitNodeCollector var5,
      int var6,
      LivingEntityRenderState var7,
      float var8,
      float var9
   ) {
      ResolvableProfile var10 = var7.wornHeadProfile$v1_21_4;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var7,
         var10 != null
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var10.partialProfile$v1_21_9()
            : null
      );
      return this.resolveSkullRenderType$v1_21_11(var7, var3);
   }
}
