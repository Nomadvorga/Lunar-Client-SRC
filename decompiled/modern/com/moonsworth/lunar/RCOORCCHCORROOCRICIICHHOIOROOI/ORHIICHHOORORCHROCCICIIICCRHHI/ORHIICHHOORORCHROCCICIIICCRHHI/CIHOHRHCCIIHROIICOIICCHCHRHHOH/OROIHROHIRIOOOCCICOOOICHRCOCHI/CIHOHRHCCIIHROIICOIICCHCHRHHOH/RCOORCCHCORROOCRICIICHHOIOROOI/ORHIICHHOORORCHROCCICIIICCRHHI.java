package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_1.EntryBase;
import net.minecraft.server.packs.repository.Pack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin({EntryBase.class, net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.EntryBase.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public Pack pack;

   @Shadow
   public abstract List<Pack> getSelfList();

   @Shadow
   public abstract void move(int var1);

   @Inject(
      method = {"canMoveUp"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$preventMovingUp(CallbackInfoReturnable<Boolean> var1) {
      if ((Boolean)var1.getReturnValue()) {
         int var2 = this.getSelfList().indexOf(this.pack);
         Pack var3 = this.getSelfList().get(var2 - 1);
         if (this.lunar$isLunarPack(var3)) {
            if (var2 < 2) {
               var1.setReturnValue(false);
               return;
            }

            var3 = this.getSelfList().get(var2 - 2);
            var1.setReturnValue(!var3.isFixedPosition());
         }
      }
   }

   @Inject(
      method = {"canMoveDown"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$preventMovingDown(CallbackInfoReturnable<Boolean> var1) {
      if ((Boolean)var1.getReturnValue()) {
         int var2 = this.getSelfList().indexOf(this.pack);
         Pack var3 = this.getSelfList().get(var2 + 1);
         if (this.lunar$isLunarPack(var3)) {
            if (var2 >= this.getSelfList().size() - 2) {
               var1.setReturnValue(false);
               return;
            }

            var3 = this.getSelfList().get(var2 + 2);
            var1.setReturnValue(!var3.isFixedPosition());
         }
      }
   }

   @Inject(
      method = {"move"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$moveTwice(int var1, CallbackInfo var2) {
      if (var1 <= 1 && var1 >= -1) {
         int var3 = this.getSelfList().indexOf(this.pack);
         Pack var4 = this.getSelfList().get(var3 + var1);
         if (this.lunar$isLunarPack(var4)) {
            this.move(var1 * 2);
            var2.cancel();
         }
      }
   }

   @Unique
   private boolean lunar$isLunarPack(Pack var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1
         )
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1
         );
   }
}
