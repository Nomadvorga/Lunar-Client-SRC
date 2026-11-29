package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin({EntityHitboxDebugRenderer.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @WrapWithCondition(
      method = {"showHitboxes"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/gizmos/Gizmos;arrow(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Lnet/minecraft/gizmos/GizmoProperties;",
         ordinal = 0
      )}
   )
   private boolean lunar$hideLookVector(Vec3 var1, Vec3 var2, int var3, @Local(argsOnly = true) Entity var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      if (!var5.isEnabled()) {
         return true;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = var5.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
            (CIHOHRHCCIIHROIICOIICCHCHRHHOH)var4
         );
         return (Boolean)var6.OHHCCOCRRICRRCICRICOROCORRRHOI().get();
      }
   }

   @ModifyArg(
      method = {"showHitboxes"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/gizmos/Gizmos;cuboid(Lnet/minecraft/world/phys/AABB;Lnet/minecraft/gizmos/GizmoStyle;)Lnet/minecraft/gizmos/GizmoProperties;",
         ordinal = 0
      )},
      index = 1
   )
   private GizmoStyle lunar$modifyHitboxColor(GizmoStyle var1, @Local(argsOnly = true) Entity var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      if (!var3.isEnabled()) {
         return var1;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = var3.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
            (CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2
         );
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$setStroke(var4.CRORHCOICCROICICCIOHROHOCIROOR((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2).HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F));
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$setStrokeWidth((Float)var4.RIRCCROCOHOHROIIIHHIHOHIIROROO().get());
         return var1;
      }
   }

   @WrapWithCondition(
      method = {"showHitboxes"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/gizmos/Gizmos;cuboid(Lnet/minecraft/world/phys/AABB;Lnet/minecraft/gizmos/GizmoStyle;)Lnet/minecraft/gizmos/GizmoProperties;",
         ordinal = 2
      )}
   )
   private boolean lunar$hitEyeHitbox(AABB var1, GizmoStyle var2, @Local(argsOnly = true) Entity var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      if (!var4.isEnabled()) {
         return true;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = var4.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
            (CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3
         );
         return (Boolean)var5.OHHCCOCRRICRRCICRICOROCORRRHOI().get();
      }
   }

   @Inject(
      method = {"showHitboxes"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideHitbox(Entity var1, float var2, boolean var3, CallbackInfo var4) {
      if (ORHIICHHOORORCHROCCICIIICCRHHI.RICHHCCOIHCROHROICHORIRIIHHCOI) {
         var4.cancel();
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      if (var5.isEnabled()
         && !var5.CIORRIHHOHCOOOHRIIRORCORIIOIRH((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1).CRHHIICHIHHRROHRRHCORCOHRCHCIO((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1)) {
         var4.cancel();
      }

      if (var1 instanceof AbstractArrow var6
         && ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6)
            .bridge$isInGround$v1_21_2()
         && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .RRRIHRHHHRIOCHCCCHIRHRHHOHICIH()) {
         var4.cancel();
      }
   }
}
