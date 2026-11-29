package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH extends Entity {
   @Shadow
   public ItemStack useItem;

   public CCCRIROROCORHRRIIOCIOHRCROIOHH(EntityType<?> var1, Level var2) {
      super(var1, var2);
   }

   @Shadow
   public abstract float getHealth();

   @ModifyArg(
      method = {"setHealth"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/syncher/SynchedEntityData;set(Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V"
      )},
      index = 1
   )
   private Object lunar$updateEntityHealthEvent(Object var1) {
      if (this.level.isClientSide) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$submit(
               () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        CRHHIICHIHHRROHRRHCORCOHRCHCIO.class,
                        () -> new CRHHIICHIHHRROHRRHCORCOHRCHCIO(
                              (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this,
                              this.getHealth(),
                              (Float)var1
                           )
                     )
            );
      }

      return var1;
   }

   @Inject(
      method = {"completeUsingItem"},
      at = {@At("HEAD")}
   )
   private void lunar$finishUsingItemEvent(CallbackInfo var1) {
      if (this.level.isClientSide
         && this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI
         )
       {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this,
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.useItem
                  )
            );
      }
   }

   @Inject(
      method = {"tickEffects"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/syncher/SynchedEntityData;get(Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;",
         ordinal = 0
      )},
      cancellable = true
   )
   private void lunar$cancelLocalPlayerParticles(CallbackInfo var1) {
      if (this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getThirdPersonView() == 0
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IRICIHOORCHCCCIIROOHHHCCCHHIHR()
            .HROHRORRIOCHRROHOOHOROHHHRIOCC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @WrapOperation(
      method = {"handleEntityEvent"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;hurt$v1_16_1(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
      )}
   )
   private boolean lunar$postReceiveDamage(LivingEntity var1, DamageSource var2, float var3, Operation<Boolean> var4) {
      boolean var5 = (Boolean)var4.call(new Object[]{var1, var2, var3});
      if (this instanceof AbstractClientPlayer) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this,
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OCHHHRRCORHOOIICIROCOCIORICCOH)var2
                  )
            );
      }

      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this, 0.0F
               )
         );
      return var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 15
   )
   @Inject(
      method = {"animateHurt$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onHurtAnimation$v1_16_1(CallbackInfo var1) {
      if (this.level.isClientSide) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this, 0.0F
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Inject(
      method = {"animateHurt$v1_19_4"},
      at = {@At("RETURN")}
   )
   private void lunar$onHurtAnimation$v1_19_4(float var1, CallbackInfo var2) {
      if (this.level.isClientSide) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this, var1
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 39
   )
   @Inject(
      method = {"swing$v1_16_1(Lnet/minecraft/world/InteractionHand;Z)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/entity/LivingEntity;swingingArm$v1_16_1:Lnet/minecraft/world/InteractionHand;",
         opcode = 181
      )}
   )
   private void lunar$onStartSwinging$v1_16_1(InteractionHand var1, boolean var2, CallbackInfo var3) {
      if (this.level.isClientSide) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this).bridge$stopTurbo(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"swing$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;level$v1_20_0()Lnet/minecraft/world/level/Level;"
      )}
   )
   private void lunar$onStartSwinging$v26_3(CallbackInfoReturnable<Boolean> var1) {
      if (this.level.isClientSide) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this).bridge$stopTurbo(null);
      }
   }
}
