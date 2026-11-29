package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.resources.metadata.animation.AnimationFrame;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({AnimationFrame.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public int time$v1_16_1;
   @Final
   @Shadow
   public int index;
   @Final
   @Shadow
   public Optional<Integer> time$v1_21_4;

   @Shadow
   public abstract int timeOr$v1_21_4(int var1);

   public boolean bridge$hasNoTime() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28 ? this.time$v1_21_4.isEmpty() : this.time$v1_16_1 == -1;
   }

   public int bridge$getFrameTime() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28 ? this.timeOr$v1_21_4(0) : this.time$v1_16_1;
   }

   public int bridge$getFrameIndex() {
      return this.index;
   }
}
