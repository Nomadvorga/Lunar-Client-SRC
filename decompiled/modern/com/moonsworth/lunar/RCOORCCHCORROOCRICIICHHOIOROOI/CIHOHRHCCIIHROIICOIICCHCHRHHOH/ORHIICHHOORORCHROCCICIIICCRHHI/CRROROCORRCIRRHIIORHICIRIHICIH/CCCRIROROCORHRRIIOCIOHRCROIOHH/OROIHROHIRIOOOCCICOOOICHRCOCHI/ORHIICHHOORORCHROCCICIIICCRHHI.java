package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.lunarclient.apollo.module.limb.BodyPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.player.PlayerRenderer_v1_16_1;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({PlayerRenderer_v1_16_1.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   extends LivingEntityRenderer_v1_16_1<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @WrapMethod(
      method = {"render(Lnet/minecraft/client/player/AbstractClientPlayer;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"}
   )
   private void lunar$restoreModelVisibility$v1_16_5(
      AbstractClientPlayer var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6, Operation<Void> var7
   ) {
      com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI var8 = new com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI(
         this.bridge$getMainModel()
      );

      try {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } catch (Throwable var12) {
         try {
            var8.close();
         } catch (Throwable var11) {
            var12.addSuppressed(var11);
         }

         throw var12;
      }

      var8.close();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getMainModel() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)this.model;
   }

   @Inject(
      method = {"render(Lnet/minecraft/client/player/AbstractClientPlayer;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onPreRenderPlayer(AbstractClientPlayer var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6, CallbackInfo var7) {
      IHCOHCICCORIIRCIRIORIICICHOIRC var8 = IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var1,
         var1.getX(),
         var1.getY(),
         var1.getZ(),
         var3,
         var6,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4,
         (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5,
         -1
      );
      if (var8.isCancelled()) {
         var7.cancel();
         if (var8.RHCHRIRIHIIHHIRROOCCRHCOHIHCII() != null && var8.RHCHRIRIHIIHHIRROOCCRHCOHIHCII().IIOCROIIIHIOIRROORICOCIRRRHHIO() != null) {
            var8.RHCHRIRIHIIHHIRROOCCRHCOHIHCII()
               .IIOCROIIIHIOIRROORICOCIRRRHHIO()
               .forEach(
                  var1x -> {
                     RenderType var2x = null;
                     if (!var1x.RIHOHHOCHRCICOOICCOICCIRRCRICO().bridge$getPath().equalsIgnoreCase("empty")) {
                        RROHRHCCHOHRRRCIOHHIICIRHRICCC var3x = var1x.RIHOHHOCHRCICOOICCOICCIRRCRICO();
                        if (var3x.bridge$getDomain().equalsIgnoreCase("s_b")
                           && var3x.bridge$getPath().contains("armor_")
                           && var3x.bridge$getPath().contains("default.png")) {
                           return;
                        }

                        var2x = (RenderType)var1x.HCOOOCCOOROHCHHICCHCOCORHIOCRR().get(var1x.RIHOHHOCHRCICOOICCOICCIRRCRICO());
                     }

                     var1x.CRIROHHROHRIIIOORRRRHRCRROHCOO()
                        .accept(var5 instanceof OutlineBufferSource, var2x == null ? null : (RCOORCCHCORROOCRICIICHHOIOROOI)var5.getBuffer$v1_16_1(var2x));
                  }
               );
         }
      }
   }

   @Inject(
      method = {"render(Lnet/minecraft/client/player/AbstractClientPlayer;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/player/PlayerRenderer_v1_16_1;setModelProperties(Lnet/minecraft/client/player/AbstractClientPlayer;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$onPreRenderPlayerModel(
      AbstractClientPlayer var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6, CallbackInfo var7
   ) {
      if (var1 != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)this.model;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1,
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

   @Inject(
      method = {"render(Lnet/minecraft/client/player/AbstractClientPlayer;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At("TAIL")}
   )
   private void lunar$onPostRenderPlayer(AbstractClientPlayer var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6, CallbackInfo var7) {
      if (var1 != null) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1,
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)this.model,
                     1.0F
                  )
            );
      }
   }
}
