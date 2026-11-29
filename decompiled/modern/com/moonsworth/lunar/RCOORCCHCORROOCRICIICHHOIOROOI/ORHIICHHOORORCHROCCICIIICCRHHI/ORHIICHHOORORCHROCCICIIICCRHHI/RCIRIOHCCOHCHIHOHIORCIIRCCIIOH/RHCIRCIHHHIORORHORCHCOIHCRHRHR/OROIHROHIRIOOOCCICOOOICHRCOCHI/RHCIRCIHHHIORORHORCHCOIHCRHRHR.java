package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.core.BlockPos;
import net.minecraft.core.TypedInstance;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({FishingHook.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11
   )
   @ModifyConstant(
      method = {"tick"},
      constant = {@Constant(
         floatValue = 0.0F,
         ordinal = 0
      )}
   )
   private float lunar$fixLavaBobber$v1_18_2(float var1, @Share("fluidState") LocalRef<FluidState> var2) {
      ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC();
      if (var3.isEnabled() && (Boolean)var3.HIHRROOHIIICCHRHRIOICCHCIRHOOI().get() && IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OOROHIIIORROIIROIRICOIOIHRRHRR()) {
         FishingHook var4 = (FishingHook)this;
         BlockPos var5 = var4.blockPosition();
         FluidState var6 = var4.level.getFluidState(var5);
         var2.set(var6);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            if (((TypedInstance)var6).is(FluidTags.LAVA$v1_18_2)) {
               return var6.getHeight((BlockGetter)var4.level, var5);
            }
         } else if (var6.is$v1_18_2(FluidTags.LAVA$v1_18_2)) {
            return var6.getHeight((BlockGetter)var4.level, var5);
         }

         return 0.0F;
      } else {
         return 0.0F;
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11
   )
   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/projectile/FishingHook;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V"
      )}
   )
   private void lunar$fixLavaBobberMotion$v1_18_2(CallbackInfo var1, @Share("fluidState") LocalRef<FluidState> var2) {
      ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC();
      if (var3.isEnabled() && (Boolean)var3.HIHRROOHIIICCHRHRIOICCHCIRHOOI().get() && IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OOROHIIIORROIIROIRICOIOIHRRHRR()) {
         FluidState var4 = (FluidState)var2.get();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            if (((TypedInstance)var4).is(FluidTags.LAVA$v1_18_2)) {
               FishingHook var5 = (FishingHook)this;
               Vec3 var6 = var5.getDeltaMovement().add(0.0, 0.03, 0.0);
               var5.setDeltaMovement(var6);
            }
         } else if (var4.is$v1_18_2(FluidTags.LAVA$v1_18_2)) {
            FishingHook var7 = (FishingHook)this;
            Vec3 var8 = var7.getDeltaMovement().add(0.0, 0.03, 0.0);
            var7.setDeltaMovement(var8);
         }
      }
   }
}
