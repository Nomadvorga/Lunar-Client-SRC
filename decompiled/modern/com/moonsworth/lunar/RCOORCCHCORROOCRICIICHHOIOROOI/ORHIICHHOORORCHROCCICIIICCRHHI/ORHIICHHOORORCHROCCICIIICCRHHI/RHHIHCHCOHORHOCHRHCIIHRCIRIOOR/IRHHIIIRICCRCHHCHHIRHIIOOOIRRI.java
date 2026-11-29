package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public abstract class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 35
   )
   @Inject(
      method = {"lungeForwardMaybe$v1_21_11"},
      at = {@At("HEAD")}
   )
   private void lunar$predictLungeSaturationOnLunge$v1_21_11(CallbackInfo var1) {
      if (this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2
         )
       {
         this.lunar$predictLungeSaturation$v1_21_11(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"postPiercingAttack$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$predictLungeSaturationOnPiercingAttack$v26_1(CallbackInfo var1) {
      if (this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2
         && (var2.bridge$getPlayerCapabilities().bridge$isCreativeMode() || var2.bridge$getFoodStats().bridge$getFoodLevel() >= 7.0F)) {
         this.lunar$predictLungeSaturation$v1_21_11(var2);
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private void lunar$predictLungeSaturation$v1_21_11(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      if (!var1.bridge$isRiding() && !var1.bridge$isElytraFlying() && !var1.bridge$isInWater()) {
         if (!var1.bridge$getPlayerCapabilities().bridge$isInvulnerable()) {
            int var2 = var1.bridge$getHeldItem()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOCCHCHCHICHHCOORHRCOIRIOIORHR()
                     .RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH()
               );
            if (var2 > 0) {
               FoodData var3 = ((LocalPlayer)var1).getFoodData();
               var3.exhaustionLevel = 0.0F;
               var3.addExhaustion((float)var2 * 4.0F + 0.001F);

               while (var3.exhaustionLevel > 4.0F) {
                  var3.exhaustionLevel -= 4.0F;
                  var3.saturationLevel = Math.max(var3.saturationLevel - 1.0F, 0.0F);
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"handleDamageEvent$v1_19_4"},
      at = {@At("HEAD")}
   )
   private void lunar$stopAnimatingOnDamage(DamageSource var1, CallbackInfo var2) {
      if (this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var3
         )
       {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OORCIIHOORHHCIHHHHCRCIRHOHOCOO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @WrapWithCondition(
      method = {"travel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;calculateEntityAnimation$v1_16_1(Lnet/minecraft/world/entity/LivingEntity;Z)V"
      )}
   )
   @Dynamic
   private boolean lunar$rewindDisableLimbCalculation$v1_16_1(LivingEntity var1, LivingEntity var2, boolean var3) {
      return this != OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @WrapWithCondition(
      method = {"travel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;calculateEntityAnimation$v1_19_4(Z)V"
      )}
   )
   @Dynamic
   private boolean lunar$rewindDisableLimbCalculation$v1_19_4(LivingEntity var1, boolean var2) {
      return this != OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @WrapWithCondition(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;calculateEntityAnimation$v1_19_4(Z)V"
      )}
   )
   private boolean lunar$rewindDisableLimbCalculation$v1_21_2(LivingEntity var1, boolean var2) {
      return this != OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @Inject(
      method = {"pushEntities"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindSkipUpdate$pushEntities(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L)) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindPreventUselessUpdate$armorStand(CallbackInfo var1) {
      LivingEntity var3 = (LivingEntity)this;
      if (var3 instanceof ArmorStand var2 && var2.isInvisible()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L)) {
            var1.cancel();
         }

         return;
      }
   }

   @Inject(
      method = {"getCurrentSwingDuration$v1_16_1", "getModifiedSwingDuration$v26_3"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$swingSpeedHook(CallbackInfoReturnable<Integer> var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRHRIOROIICIHRHHHOOHOIOICCCOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
         .RIHHHOORHORRCIOHCIRHOHORHIORRO();
      if (var2.isEnabled()) {
         var1.setReturnValue((int)((float)var1.getReturnValueI() * var2.CHIOOHOIHHIHICICRCRORRCICRCCOO()));
      }
   }

   @WrapOperation(
      method = {"getCurrentSwingDuration$v1_16_1", "getModifiedSwingDuration$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/effect/MobEffectUtil;hasDigSpeed(Lnet/minecraft/world/entity/LivingEntity;)Z"
      )}
   )
   private boolean lunar$ignoreHasteHook(LivingEntity var1, Operation<Boolean> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .HIOOOICROROIIIHHIHIOHHRCOIIRRC()
         ? false
         : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @WrapOperation(
      method = {"getCurrentSwingDuration$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect$v1_16_1(Lnet/minecraft/world/effect/MobEffect;)Z"
      )}
   )
   private boolean lunar$ignoreMiningFatigueHook$v1_16_1(LivingEntity var1, MobEffect var2, Operation<Boolean> var3) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .COHROOIOOIHHCIHOIOIHCCRIOHRRIH()
         ? false
         : (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @WrapOperation(
      method = {"getCurrentSwingDuration$v1_16_1", "getModifiedSwingDuration$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect$v1_20_5(Lnet/minecraft/core/Holder;)Z"
      )}
   )
   private boolean lunar$ignoreMiningFatigueHook$1_20_5(LivingEntity var1, Holder var2, Operation<Boolean> var3) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .COHROOIOOIHHCIHOIOIHCCRIOHRRIH()
         ? false
         : (Boolean)var3.call(new Object[]{var1, var2});
   }
}
