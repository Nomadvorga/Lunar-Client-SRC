package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.resources.metadata.animation.AnimationFrame;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({AnimationMetadataSection.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public int frameHeight$v1_16_1;
   @Shadow
   @Final
   public int frameWidth$v1_16_1;
   @Shadow
   @Final
   public int defaultFrameTime;
   @Shadow
   @Final
   public List<AnimationFrame> frames$v1_16_1;
   @Final
   @Shadow
   public Optional<List<AnimationFrame>> frames$v1_21_4;
   @Final
   @Shadow
   public Optional<Integer> frameWidth$v1_21_4;
   @Final
   @Shadow
   public Optional<Integer> frameHeight$v1_21_4;

   @Shadow
   public abstract int getFrameTime$v1_16_1(int var1);

   public int bridge$getFrameHeight() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28 ? this.frameHeight$v1_21_4.orElse(0) : this.frameHeight$v1_16_1;
   }

   public int bridge$getFrameWidth() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28 ? this.frameWidth$v1_21_4.orElse(0) : this.frameWidth$v1_16_1;
   }

   public int bridge$getFrameCount() {
      List var1 = this.bridge$getFrames();
      return var1 == null ? 0 : var1.size();
   }

   public int bridge$getFrameTime() {
      return this.defaultFrameTime;
   }

   public int bridge$getFrameTimeSingle(int var1) {
      List var2 = this.bridge$getFrames();
      if (var2 == null) {
         return 0;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         AnimationFrame var4 = (AnimationFrame)var2.get(var1);
         return var4.timeOr$v1_21_4(this.defaultFrameTime);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         AnimationFrame var3 = (AnimationFrame)var2.get(var1);
         return var3.getTime$v1_17_0(this.defaultFrameTime);
      } else {
         return this.getFrameTime$v1_16_1(var1);
      }
   }

   public boolean bridge$hasTime(int var1) {
      List var2 = this.bridge$getFrames();
      if (var2 == null) {
         return false;
      } else {
         AnimationFrame var3 = (AnimationFrame)var2.get(var1);
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28 ? var3.time$v1_21_4.isEmpty() : var3.time$v1_16_1 != -1;
      }
   }

   @Unique
   @Nullable
   private List<AnimationFrame> bridge$getFrames() {
      List var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         if (this.frames$v1_21_4.isEmpty()) {
            return null;
         }

         var1 = this.frames$v1_21_4.get();
      } else {
         var1 = this.frames$v1_16_1;
      }

      return var1;
   }

   public int bridge$getFrameIndex(int var1) {
      List var2 = this.bridge$getFrames();
      return var2 == null ? 0 : ((AnimationFrame)var2.get(var1)).index;
   }
}
