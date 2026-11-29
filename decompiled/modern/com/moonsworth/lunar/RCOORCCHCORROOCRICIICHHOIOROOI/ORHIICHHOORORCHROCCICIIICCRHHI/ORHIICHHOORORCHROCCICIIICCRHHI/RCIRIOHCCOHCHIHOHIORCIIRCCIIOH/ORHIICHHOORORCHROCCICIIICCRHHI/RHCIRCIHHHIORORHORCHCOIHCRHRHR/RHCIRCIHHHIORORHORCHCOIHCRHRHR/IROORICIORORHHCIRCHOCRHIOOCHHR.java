package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
@Mixin({SignBlockEntity.class})
public abstract class IROORICIORORHHCIRCHOCRHIOOCHHR
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public Component[] messages$v1_16_1;
   @Shadow
   public SignText frontText$v1_20_0;
   @Shadow
   public SignText backText$v1_20_0;
   @Unique
   private boolean lunar$hasAnimatedText;

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public boolean bridge$canTurbo() {
      return !this.lunar$hasAnimatedText;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   @Inject(
      method = {"setMessage$v1_17_0"},
      at = {@At("RETURN")}
   )
   private void lunar$rebuildOnTextChange$v1_17_0(CallbackInfo var1) {
      this.lunar$onUpdate();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   @Inject(
      method = {"updateSignText$v1_20_0", "updateSignText$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;sendBlockUpdated(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V"
      )}
   )
   private void lunar$rebuildOnTextChange$v1_20_0(CallbackInfo var1) {
      this.lunar$onUpdate();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 21
   )
   @Inject(
      method = {"load$v1_17_0"},
      at = {@At("RETURN")}
   )
   private void lunar$rebuildOnTextChange$v1_17_0(CompoundTag var1, CallbackInfo var2) {
      this.lunar$onUpdate();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 29
   )
   @Inject(
      method = {"loadAdditional$v1_20_5"},
      at = {@At("RETURN")}
   )
   private void lunar$rebuildOnTextChange$v1_20_5(CompoundTag var1, Provider var2, CallbackInfo var3) {
      this.lunar$onUpdate();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"loadAdditional$v1_21_6"},
      at = {@At("RETURN")}
   )
   private void lunar$rebuildOnTextChange$v1_21_6(ValueInput var1, CallbackInfo var2) {
      this.lunar$onUpdate();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"markUpdated$v1_17_0"},
      at = {@At("HEAD")}
   )
   private void lunar$rebuildOnUpdate$v1_17_0(CallbackInfo var1) {
      this.lunar$onUpdate();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private void lunar$onUpdate() {
      if (this.level != null && this.level.isClientSide) {
         boolean var1 = false;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
            for (Component var17 : this.messages$v1_16_1) {
               if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var17
               )) {
                  var1 = true;
                  break;
               }
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39) {
            for (Component var5 : this.frontText$v1_20_0.messages$v1_20_0) {
               if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var5
               )) {
                  var1 = true;
                  break;
               }
            }

            if (!var1) {
               for (Component var16 : this.backText$v1_20_0.messages$v1_20_0) {
                  if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var16
                  )) {
                     var1 = true;
                     break;
                  }
               }
            }
         } else {
            for (Component var3 : this.frontText$v1_20_0.messages$v26_3) {
               if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var3
               )) {
                  var1 = true;
                  break;
               }
            }

            if (!var1) {
               for (Component var10 : this.backText$v1_20_0.messages$v26_3) {
                  if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var10
                  )) {
                     var1 = true;
                     break;
                  }
               }
            }
         }

         this.lunar$hasAnimatedText = var1;
         this.bridge$triggerRebuild(true);
      }
   }
}
