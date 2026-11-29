package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.RecipeManager_v1_21_2.CachedCheck;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({CampfireBlockEntity.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public NonNullList<ItemStack> items;

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public boolean bridge$canTurbo() {
      for (ItemStack var2 : this.items) {
         if (!var2.isEmpty()) {
            return true;
         }
      }

      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Inject(
      method = {"cookTick$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;sendBlockUpdated(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V"
      )}
   )
   private static void lunar$onItemRemoved$v1_17(Level var0, BlockPos var1, BlockState var2, CampfireBlockEntity var3, CallbackInfo var4) {
      if (var0.isClientSide) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 39
   )
   @Inject(
      method = {"cookTick$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/level/ServerLevel;sendBlockUpdated(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V"
      )}
   )
   private static void lunar$onItemRemoved$v1_21_2(
      ServerLevel var0, BlockPos var1, BlockState var2, CampfireBlockEntity var3, CachedCheck<SingleRecipeInput, ?> var4, CallbackInfo var5
   ) {
      if (var0.isClientSide) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"cookTick$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/level/ServerLevel;sendBlockUpdated(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V"
      )}
   )
   private static void lunar$onItemRemoved$v26_3(
      ServerLevel var0,
      BlockPos var1,
      BlockState var2,
      CampfireBlockEntity var3,
      net.minecraft.world.item.crafting.RecipeManager_v26_3.CachedCheck<SingleRecipeInput, ?> var4,
      CallbackInfo var5
   ) {
      if (var0.isClientSide) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$stopTurbo();
      }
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
