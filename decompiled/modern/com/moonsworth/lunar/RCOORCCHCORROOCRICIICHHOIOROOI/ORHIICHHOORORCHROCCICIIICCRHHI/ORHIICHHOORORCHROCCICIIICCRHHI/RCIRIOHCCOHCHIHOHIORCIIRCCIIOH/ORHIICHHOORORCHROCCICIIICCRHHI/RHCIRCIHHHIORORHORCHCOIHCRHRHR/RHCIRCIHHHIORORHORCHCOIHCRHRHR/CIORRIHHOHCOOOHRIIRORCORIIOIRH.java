package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SpawnerBlockEntity.class})
public abstract class CIORRIHHOHCOOOHRIIRORCORIIOIRH
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public BaseSpawner spawner;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public boolean lunar$supportsTurbo() {
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public boolean bridge$canTurbo() {
      return this.spawner.oSpin == this.spawner.spin;
   }

   public float bridge$minimumTurboDistance() {
      int var1 = this.spawner.requiredPlayerRange;
      return (float)(var1 * var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 21
   )
   @Inject(
      method = {"load$v1_17_0"},
      at = {@At("RETURN")}
   )
   private void lunar$onPacketUpdate$v1_17_0(CompoundTag var1, CallbackInfo var2) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$triggerRebuild(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 29
   )
   @Inject(
      method = {"loadAdditional$v1_20_5"},
      at = {@At("RETURN")}
   )
   private void lunar$onPacketUpdate$v1_20_5(CompoundTag var1, Provider var2, CallbackInfo var3) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$triggerRebuild(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"loadAdditional$v1_21_6"},
      at = {@At("RETURN")}
   )
   private void lunar$onPacketUpdate$v1_21_6(ValueInput var1, CallbackInfo var2) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$triggerRebuild(false);
      }
   }
}
