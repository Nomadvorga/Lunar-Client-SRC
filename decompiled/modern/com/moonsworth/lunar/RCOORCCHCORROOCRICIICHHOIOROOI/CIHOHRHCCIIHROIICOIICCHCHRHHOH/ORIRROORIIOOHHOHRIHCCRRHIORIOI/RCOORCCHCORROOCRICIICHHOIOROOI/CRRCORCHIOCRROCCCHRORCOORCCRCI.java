package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.mojang.datafixers.util.Pair;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.FoodProperties.PossibleEffect;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({FoodProperties.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public boolean canAlwaysEat;

   @Shadow
   public abstract int getNutrition$v1_16_1();

   @Shadow
   public abstract int nutrition$v1_20_5();

   @Shadow
   public abstract float saturation$v1_20_5();

   @Shadow
   public abstract List<Pair<MobEffectInstance, Float>> getEffects$v1_16_1();

   @Shadow
   public abstract float getSaturationModifier$v1_16_1();

   @Shadow
   public abstract List<PossibleEffect> effects$v1_20_5();

   public int bridge$getHealing(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? this.nutrition$v1_20_5() : this.getNutrition$v1_16_1();
   }

   public float bridge$getSaturation(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? this.saturation$v1_20_5()
         : (float)this.getNutrition$v1_16_1() * this.getSaturationModifier$v1_16_1() * 2.0F;
   }

   public boolean bridge$canEatWhenFull() {
      return this.canAlwaysEat;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   public boolean bridge$givesBadEffect() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         for (PossibleEffect var2 : this.effects$v1_20_5()) {
            if (((MobEffect)var2.effect.effect$v1_20_5.value()).category == MobEffectCategory.HARMFUL) {
               return true;
            }
         }
      } else {
         for (Pair var5 : this.getEffects$v1_16_1()) {
            MobEffectInstance var3 = (MobEffectInstance)var5.getFirst();
            if (var3 != null && var3.effect$v1_16_1.category == MobEffectCategory.HARMFUL) {
               return true;
            }
         }
      }

      return false;
   }
}
