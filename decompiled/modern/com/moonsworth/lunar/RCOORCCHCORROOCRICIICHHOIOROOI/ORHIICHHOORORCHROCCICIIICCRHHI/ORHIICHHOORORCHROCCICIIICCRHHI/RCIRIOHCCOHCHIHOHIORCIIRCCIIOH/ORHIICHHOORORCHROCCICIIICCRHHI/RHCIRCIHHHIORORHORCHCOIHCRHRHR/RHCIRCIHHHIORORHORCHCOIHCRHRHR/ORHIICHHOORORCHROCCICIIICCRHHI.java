package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BellBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BellBlockEntity.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public boolean shaking;

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public boolean bridge$canTurbo() {
      return !this.shaking;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"triggerEvent"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/BellBlockEntity;shaking:Z",
         shift = Shift.AFTER
      )}
   )
   private void lunar$onStartShaking$v1_17_0(int var1, int var2, CallbackInfoReturnable<Boolean> var3) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"tick$v1_17_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/BellBlockEntity;shaking:Z",
         shift = Shift.AFTER,
         ordinal = 1
      )}
   )
   private static void lunar$onStopShaking$v1_17_0(CallbackInfo var0, @Local(argsOnly = true) Level var1, @Local(argsOnly = true) BellBlockEntity var2) {
      if (var1.isClientSide) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2).bridge$triggerRebuild(true);
      }
   }
}
