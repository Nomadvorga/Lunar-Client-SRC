package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SyncedDataHolder;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.DataItem;
import net.minecraft.network.syncher.SynchedEntityData.DataValue;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SynchedEntityData.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public Entity entity$v1_16_1;
   @Final
   @Shadow
   public SyncedDataHolder entity$v1_20_5;

   @Shadow
   public abstract <T> void set(EntityDataAccessor<T> var1, T var2);

   public void bridge$updateObject(int var1, Object var2) {
      if (var1 == 10) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.set(Avatar.DATA_PLAYER_MODE_CUSTOMISATION, (Byte)var2);
         } else {
            this.set(Player.DATA_PLAYER_MODE_CUSTOMISATION$v1_16_1, (Byte)var2);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"assignValue$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/syncher/SynchedEntityData$DataItem;setValue(Ljava/lang/Object;)V"
      )}
   )
   private void lunar$setUnboundedHealth$v1_16_1(DataItem var1, DataItem var2, CallbackInfo var3) {
      if (var1.getAccessor().id == LivingEntity.DATA_HEALTH_ID.id) {
         if (var2.getValue() instanceof Number var4) {
            if (this.entity$v1_16_1 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var7) {
               var7.bridge$setUnboundedHealth(var4.floatValue());
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"assignValue$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/syncher/SynchedEntityData$DataItem;setValue(Ljava/lang/Object;)V"
      )}
   )
   private void lunar$setUnboundedHealth$v1_19_3(DataItem var1, DataValue var2, CallbackInfo var3) {
      if (var1.getAccessor().id == LivingEntity.DATA_HEALTH_ID.id) {
         if (var2.value() instanceof Number var4) {
            if ((OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? this.entity$v1_16_1 : this.entity$v1_20_5) instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6) {
               var6.bridge$setUnboundedHealth(var4.floatValue());
            }
         }
      }
   }
}
