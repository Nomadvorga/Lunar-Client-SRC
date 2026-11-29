package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Inventory.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public Player player;

   @Inject(
      method = {"removeItem(II)Lnet/minecraft/world/item/ItemStack;"},
      at = {@At("RETURN")}
   )
   private void lunar$afterItemRemoved(int var1, int var2, CallbackInfoReturnable<ItemStack> var3) {
      if (this.player.level.isClientSide) {
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI.class, CRRCORCHIOCRROCCCHRORCOORCCRCI::new);
      }
   }

   @Inject(
      method = {"removeItemNoUpdate(I)Lnet/minecraft/world/item/ItemStack;"},
      at = {@At(
         value = "RETURN",
         ordinal = 0
      )}
   )
   private void lunar$afterItemRemoved(int var1, CallbackInfoReturnable<ItemStack> var2) {
      if (this.player.level.isClientSide) {
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI.class, CRRCORCHIOCRROCCCHRORCOORCCRCI::new);
      }
   }

   @Inject(
      method = {"setItem(ILnet/minecraft/world/item/ItemStack;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/core/NonNullList;set(ILjava/lang/Object;)Ljava/lang/Object;",
         shift = Shift.AFTER
      )}
   )
   private void lunar$afterItemAdded(int var1, ItemStack var2, CallbackInfo var3) {
      if (this.player.level.isClientSide) {
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI.class, CRRCORCHIOCRROCCCHRORCOORCCRCI::new);
      }
   }

   @Inject(
      method = {"dropAll"},
      at = {@At("RETURN")}
   )
   private void lunar$afterDropAll(CallbackInfo var1) {
      if (this.player.level.isClientSide) {
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI.class, CRRCORCHIOCRROCCCHRORCOORCCRCI::new);
      }
   }

   @Inject(
      method = {"clearContent"},
      at = {@At("TAIL")}
   )
   private void lunar$afterClearContent(CallbackInfo var1) {
      if (this.player.level.isClientSide) {
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI.class, CRRCORCHIOCRROCCCHRORCOORCCRCI::new);
      }
   }
}
