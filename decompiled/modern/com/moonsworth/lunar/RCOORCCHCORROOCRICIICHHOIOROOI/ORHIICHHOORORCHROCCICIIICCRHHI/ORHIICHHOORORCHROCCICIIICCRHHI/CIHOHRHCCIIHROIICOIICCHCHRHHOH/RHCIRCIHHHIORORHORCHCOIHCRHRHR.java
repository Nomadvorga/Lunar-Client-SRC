package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.material.FogType;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Camera.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public float eyeHeight;
   @Shadow
   public Entity entity;
   @Shadow
   public float oldFovModifier$v26_1;
   @Shadow
   public float fovModifier$v26_1;
   @Final
   @Shadow
   public Minecraft minecraft$v26_1;
   @Unique
   private Pose lunar$lastPose;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyExpressionValue(
      method = {"setup"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getMaxZoom$v1_16_1(D)D",
         ordinal = 0
      )}
   )
   private double lunar$getMaxZoom$v1_16(double var1) {
      return lunar$getMaxZoom(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @ModifyExpressionValue(
      method = {"setup", "alignWithEntity$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getMaxZoom$v1_21_0(F)F",
         ordinal = 0
      )}
   )
   private float lunar$getMaxZoom$v1_21(float var1) {
      return (float)lunar$getMaxZoom((double)var1);
   }

   @Unique
   private static double lunar$getMaxZoom(double var0) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRHHIICHIHHRROHRRHCORCOHRCHCIO.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCIIHICHHIOCICHIIORHHIIRCHRHRC()
            .isActive()
         && !com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRHHIICHIHHRROHRRHCORCOHRCHCIO.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCIIHICHHIOCICHIIORHHIIRCHRHRC()
            .IHHICCCRIIIIROIOHIRICCIIOROORR()) {
         double var2 = 0.125;
         return var0
            * (
               var2
                  + (double)com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRHHIICHIHHRROHRRHCORCOHRCHCIO.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCIIHICHHIOCICHIIORHHIIRCHRHRC()
                        .IRHRROHHICCOORHICRICCIHRHHORCR()
                     * (1.0 - var2)
            );
      } else {
         return var0;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapOperation(
      method = {"setup$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setRotation(FF)V",
         ordinal = 0
      )}
   )
   private void lunar$freelookRotation$v1_16_1(Camera var1, float var2, float var3, Operation<Void> var4) {
      this.lunar$freelookRotation(var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @WrapOperation(
      method = {"setup$v1_16_1", "setup$v1_21_11", "alignWithEntity$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setRotation(FF)V",
         ordinal = 1
      )}
   )
   private void lunar$freelookRotation$v1_21_2(Camera var1, float var2, float var3, Operation<Void> var4) {
      this.lunar$freelookRotation(var1, var2, var3, var4);
   }

   @Unique
   private void lunar$freelookRotation(Camera var1, float var2, float var3, Operation<Void> var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().OIOORHHROCCORORIRICORRHCCOOCCC().isEnabled()
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().OIOORHHROCCORORIRICORRHCCOOCCC().isActive()) {
         var4.call(
            new Object[]{
               var1,
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .OIOORHHROCCORORIRICORRHCCOOCCC()
                  .RCOORCHIIOIIHRICIOROHRHHCCIHHC(),
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .OIOORHHROCCORORIRICORRHCCOOCCC()
                  .HROCHRIIRICIHOICHHCHRHHRIIICHO()
            }
         );
      } else {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @WrapOperation(
      method = {"setRotation"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Quaternionf;rotationYXZ(FFF)Lorg/joml/Quaternionf;"
      )}
   )
   private Quaternionf lunar$rewindCameraTiltAndShake$v1_19_3(Quaternionf var1, float var2, float var3, float var4, Operation<Quaternionf> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var6.CRROROCORRCIRRHIIORHICIRIHICIH(
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI::RIIROCOHHROOIHOHHRHCOOCRIOIIIC
      )) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = var6.CIRCRIROCCCOORROOHCCCOIOCOICII()
            .HCCRCIHCIORCOHIICRCOIHICOIICOR();
         float[] var8 = var7.CCOOCROHHORCIHIIROOORHOOCHCRIO();
         float var9 = var8[0] * (float) (Math.PI / 180.0);
         float var10 = -var8[1] * (float) (Math.PI / 180.0);
         var3 += var9;
         var2 += var10;
         if (!var7.RRIROCIRIIHICICIRIICCCRRHRORCH().isFixedToPlayer()) {
            float var11 = ((Double)((List)var7.CCRIOHORIHROOOCHCHHORIICIHIIIH().get()).get(5)).floatValue();
            var4 += -var11 * (float) (Math.PI / 180.0);
         }
      }

      return var1.rotationYXZ(var2, var3, var4);
   }

   @ModifyConstant(
      method = {"tick"},
      constant = {@Constant(
         floatValue = 0.5F
      )}
   )
   private float lunar$changeAnimationSpeed(float var1) {
      Pose var2 = this.entity.getPose();
      if (var2 == Pose.CROUCHING && this.lunar$lastPose == Pose.STANDING || var2 == Pose.STANDING && this.lunar$lastPose == Pose.CROUCHING) {
         float var3 = (Float)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .CCCOCRRHIHRIRIIHOCOCCRRIOORROI()
            .get();
         var1 *= var3;
      }

      this.lunar$lastPose = var2;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyVariable(
      method = {"calculateFov$v26_1"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 1
   )
   private float lunar$fovModifier$v26_1(float var1, @Local(argsOnly = true) float var2) {
      float var3 = (float)((Integer)this.minecraft$v26_1.options.fov$v1_19_pre().get()).intValue();
      return var1 * (this.lunar$fovModifier(var3, var2) / var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private float lunar$fovModifier(float var1, float var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1, var2, this.oldFovModifier$v26_1, this.fovModifier$v26_1
               )
         );
      return var3 != null ? var3.HOCHOHRRCROHRRHIIHIROOCIRCROOO() : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"calculateFov$v26_1", "calculateHudFov$v26_1"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$getZoomLevel$v1_21_2(float var1, CallbackInfoReturnable<Float> var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (Float)var2.getReturnValue(), var1, 0.0F, 0.0F
               )
         );
      if (var3 != null) {
         if (var3.isCancelled() || var3.HOCHOHRRCROHRRHIIHIROOCIRCROOO() != (Float)var2.getReturnValue()) {
            var2.setReturnValue(var3.HOCHOHRRCROHRRHIIHIROOCIRCROOO());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyExpressionValue(
      method = {"modifyFovBasedOnDeathOrFluid$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getFluidInCamera$v1_17_0()Lnet/minecraft/world/level/material/FogType;"
      )}
   )
   private FogType lunar$fluidFovModifier$v26_1(FogType var1) {
      if (var1 == FogType.WATER || var1 == FogType.LAVA) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI(
                     1.0F
                  )
            );
         if (var2 != null && var2.isCancelled()) {
            return FogType.NONE;
         }
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"calculateFov$v26_1", "calculateHudFov$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindFreeCamFOV(float var1, CallbackInfoReturnable<Float> var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.HCCRCIHCIORCOHIICRCOIHICOIICOR().RRIROCIRIIHICICIRIICCCRRHRORCH().isFixedToPlayer())) {
         float var3 = (float)((Integer)this.minecraft$v26_1.options.fov$v1_19_pre.get()).intValue();
         double var4 = (double)var3;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (float)var4, var1, this.oldFovModifier$v26_1, this.fovModifier$v26_1
                  )
            );
         if (var6 != null) {
            var3 = var6.HOCHOHRRCROHRRHIIHIROOCIRCROOO();
         }

         double var7 = (double)var3;
         var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     (float)var7, var1, 0.0F, 0.0F
                  )
            );
         if (var6 != null && (var6.isCancelled() || var6.HOCHOHRRCROHRRHIIHIROOCIRCROOO() != var3)) {
            var3 = var6.HOCHOHRRCROHRRHIIHIROOCIRCROOO();
         }

         var2.setReturnValue(var3);
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("RETURN")}
   )
   private void lunar$eyeHeight(CallbackInfo var1) {
      if (this.entity != null) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                     this.entity.eyeHeight, this.entity.getEyeHeight(Pose.STANDING) - this.entity.getEyeHeight(Pose.CROUCHING)
                  )
            );
         if (var2 != null && var2.isModified()) {
            this.eyeHeight = var2.getEyeHeight();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"extractRenderState$v26_1", "extractRenderState$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z"
      )}
   )
   private boolean lunar$rewindForceSpectatorCheck(LocalPlayer var1, Operation<Boolean> var2) {
      return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR() ? true : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"createProjectionMatrixForCulling$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Math;max(FF)F"
      )}
   )
   private float lunar$frustumImprovements(float var1, float var2, Operation<Float> var3) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.FRUSTUM_IMPROVEMENTS
               .isEnabled()
            && var1 > 0.0F
         ? var1
         : (Float)var3.call(new Object[]{var1, var2});
   }
}
