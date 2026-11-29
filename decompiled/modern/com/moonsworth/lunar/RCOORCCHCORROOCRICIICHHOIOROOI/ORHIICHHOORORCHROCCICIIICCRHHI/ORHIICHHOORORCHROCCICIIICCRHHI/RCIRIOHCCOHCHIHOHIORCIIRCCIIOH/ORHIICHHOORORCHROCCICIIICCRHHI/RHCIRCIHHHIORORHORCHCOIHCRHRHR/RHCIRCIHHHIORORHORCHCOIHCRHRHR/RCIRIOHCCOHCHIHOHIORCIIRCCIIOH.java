package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 22
)
@Mixin({VaultBlockEntity.class})
public abstract class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   public boolean lunar$supportsTurbo() {
      return true;
   }

   public float bridge$minimumTurboDistance() {
      return 4096.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Inject(
      method = {"loadAdditional$v1_20_5"},
      at = {@At("RETURN")}
   )
   private void lunar$onPacketUpdate$v1_21_5(CompoundTag var1, Provider var2, CallbackInfo var3) {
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
