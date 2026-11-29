package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.TheEndGatewayBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({TheEndGatewayBlockEntity.class})
public abstract class CIHCCCICCIHOORHHIIORCHICRIROCI
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public abstract boolean isSpawning();

   @Shadow
   public abstract boolean isCoolingDown();

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public boolean bridge$canTurbo() {
      return !this.isSpawning() && !this.isCoolingDown();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"triggerEvent"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/TheEndGatewayBlockEntity;teleportCooldown:I"
      )}
   )
   private void lunar$onCooldownStart$v1_17_0(int var1, int var2, CallbackInfoReturnable<Boolean> var3) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"beamAnimationTick$v1_17_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/TheEndGatewayBlockEntity;teleportCooldown:I",
         shift = Shift.AFTER
      )}
   )
   private static void lunar$onCooldownTick$v1_17_0(
      Level var0, BlockPos var1, BlockState var2, TheEndGatewayBlockEntity var3, CallbackInfo var4, @Share("cooldown") LocalBooleanRef var5
   ) {
      if (var3.teleportCooldown <= 0) {
         var5.set(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"beamAnimationTick$v1_17_0"},
      at = {@At("RETURN")}
   )
   private static void lunar$onTick(
      Level var0, BlockPos var1, BlockState var2, TheEndGatewayBlockEntity var3, CallbackInfo var4, @Share("cooldown") LocalBooleanRef var5
   ) {
      if (var0.isClientSide && (var3.age == 201L || var5.get())) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$triggerRebuild(true);
      }
   }
}
