package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity.WobbleStyle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 16
)
@Mixin({DecoratedPotBlockEntity.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   @Shadow
   public long wobbleStartedAtTick$v1_20_3;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   @Shadow
   public WobbleStyle lastWobbleStyle$v1_20_3;

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public boolean bridge$canTurbo() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20 && this.lastWobbleStyle$v1_20_3 != null) {
         long var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? this.getLevel().getGameTime$v1_21_11() : this.getLevel().getGameTime$v1_16_1();
         float var3 = (float)(var1 - this.wobbleStartedAtTick$v1_20_3) / (float)this.lastWobbleStyle$v1_20_3.duration;
         return var3 < 0.0F || var3 > 1.0F;
      } else {
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   @Inject(
      method = {"triggerEvent$v1_20_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/DecoratedPotBlockEntity;lastWobbleStyle$v1_20_3:Lnet/minecraft/world/level/block/entity/DecoratedPotBlockEntity$WobbleStyle;",
         shift = Shift.AFTER
      )}
   )
   private void lunar$onWobble$1_20_3(int var1, int var2, CallbackInfoReturnable<Boolean> var3) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$setTurbo(false);
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII()
            .CRHHOCCICHCIOOHROCCIRCHHCRHRRR();
         if (var4 != null) {
            COCRRIIORICRHHIIIIORHRCHRIOCHR var5 = (COCRRIIORICRHHIIIIORHRCHRIOCHR)SectionPos.of(this.worldPosition);
            var4.CCCRIROROCORHRRIIOCIOHRCROIOHH(var5, true);
            var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR((long)this.lastWobbleStyle$v1_20_3.duration, var5);
         }
      }
   }
}
