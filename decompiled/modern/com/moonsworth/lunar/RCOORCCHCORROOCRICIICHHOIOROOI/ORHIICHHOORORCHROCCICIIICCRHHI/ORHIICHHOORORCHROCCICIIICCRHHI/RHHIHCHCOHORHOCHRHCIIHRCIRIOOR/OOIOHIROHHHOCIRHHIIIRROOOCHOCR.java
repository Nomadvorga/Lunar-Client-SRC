package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.limb.BodyPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import javax.annotation.Nullable;
import javax.vecmath.Matrix4f;
import net.minecraft.client.model.EntityModel_v1_21_2;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.RenderLayerParent_v1_21_2;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 32
)
@Mixin({LivingEntityRenderer_v1_21_2.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel_v1_21_2<S>>
   extends EntityRenderer_v1_21_2<T, S>
   implements RenderLayerParent_v1_21_2<S, M> {
   @Shadow
   public M model;

   @WrapMethod(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"}
   )
   private void lunar$restoreModelVisibility$v1_21_2(S var1, PoseStack var2, MultiBufferSource var3, int var4, Operation<Void> var5) {
      if (this.model instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var6
         )
       {
         com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI var12 = new com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.ORHIICHHOORORCHROCCICIIICCRHHI(
            var6
         );

         try {
            var5.call(new Object[]{var1, var2, var3, var4});
         } catch (Throwable var11) {
            try {
               var12.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }

            throw var11;
         }

         var12.close();
      } else {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @Shadow
   @Nullable
   public abstract RenderType getRenderType(S var1, boolean var2, boolean var3, boolean var4);

   @Inject(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel_v1_21_2;renderToBuffer$v1_21_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
      )},
      require = 1
   )
   private void lunar$captureModelMatrix(S var1, PoseStack var2, MultiBufferSource var3, int var4, CallbackInfo var5) {
      if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6
         && this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.class,
               () -> {
                  Matrix4f var4x = ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
                  return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH(
                     var6, var4x, var7.bridge$getMainModel(), (float)var4
                  );
               }
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         ordinal = 0
      )}
   )
   private void lunar$renderPlayerSubmits$v1_21_2(S var1, PoseStack var2, MultiBufferSource var3, int var4, CallbackInfo var5) {
      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var6
         && !var6.lunar$getRenderSubmits$v1_21_2().isEmpty()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var3
            )
            .ORHIICHHOORORCHROCCICIIICCRHHI(var4)
            .ORHIICHHOORORCHROCCICIIICCRHHI(var6.lunar$getPartialTick$v1_21_2())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();

         for (com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 : var6.lunar$getRenderSubmits$v1_21_2()) {
            var9.render(var7);
         }
      }
   }

   @Redirect(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer_v1_21_2;getRenderType(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;ZZZ)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$onRender(LivingEntityRenderer_v1_21_2 var1, S var2, boolean var3, boolean var4, boolean var5) {
      if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI var7 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI(
                     var6
                  )
            );
         if (var7 != null && var7.isCancelled()) {
            return null;
         }
      }

      return this.getRenderType((S)var2, var3, var4, var5);
   }

   @ModifyExpressionValue(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;isInvisibleToPlayer:Z",
         opcode = 180
      )}
   )
   private boolean lunar$translucentInvisiblePlayer$v1_21_2(boolean var1, @Local(argsOnly = true) LivingEntityRenderState var2) {
      if (var1
         && var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI(
                     var3
                  )
            );
         if (var4 != null && var4.IRIOCCHIHOHHHHIOHRRHHHHOHIICOI()) {
            return false;
         }
      }

      return var1;
   }

   @Inject(
      method = {"render(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel_v1_21_2;setupAnim(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$handlePlayerBodyPartVisibility(S var1, PoseStack var2, MultiBufferSource var3, int var4, CallbackInfo var5) {
      if (this.model instanceof PlayerModel var6) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var9 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)this.model;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1,
                     var9,
                     1.0F
                  )
            );
         if (var8 != null) {
            this.lunar$evalBone(var9.bridge$bipedHead(), BodyPart.HEAD, var8, false);
            this.lunar$evalBone(var9.bridge$bipedBody(), BodyPart.TORSO, var8, false);
            this.lunar$evalBone(var9.bridge$bipedRightArm(), BodyPart.RIGHT_ARM, var8, false);
            this.lunar$evalBone(var9.bridge$bipedLeftArm(), BodyPart.LEFT_ARM, var8, false);
            this.lunar$evalBone(var9.bridge$bipedRightLeg(), BodyPart.RIGHT_LEG, var8, false);
            this.lunar$evalBone(var9.bridge$bipedLeftLeg(), BodyPart.LEFT_LEG, var8, false);
            this.lunar$evalBone(var9.bridge$bipedHeadwear(), BodyPart.HEAD, var8, true);
            this.lunar$evalBone(var9.bridge$jacket(), BodyPart.TORSO, var8, true);
            this.lunar$evalBone(var9.bridge$rightSleeve(), BodyPart.RIGHT_ARM, var8, true);
            this.lunar$evalBone(var9.bridge$leftSleeve(), BodyPart.LEFT_ARM, var8, true);
            this.lunar$evalBone(var9.bridge$rightPants(), BodyPart.RIGHT_LEG, var8, true);
            this.lunar$evalBone(var9.bridge$leftPants(), BodyPart.LEFT_LEG, var8, true);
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
