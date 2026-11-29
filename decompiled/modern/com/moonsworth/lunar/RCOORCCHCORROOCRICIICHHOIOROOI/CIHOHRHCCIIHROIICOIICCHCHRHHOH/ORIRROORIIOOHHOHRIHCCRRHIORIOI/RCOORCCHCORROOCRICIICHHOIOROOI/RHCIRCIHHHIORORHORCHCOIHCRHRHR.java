package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ConditionalEffect;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.TargetedConditionalEffect;
import net.minecraft.world.item.enchantment.effects.PlaySoundEffect;
import net.minecraft.world.item.enchantment.effects.AllOf.EntityEffects;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Enchantment.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public DataComponentMap effects$v1_21_0;

   @Shadow
   public abstract boolean canEnchant(ItemStack var1);

   public boolean bridge$canApply(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return this.canEnchant((ItemStack)var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   public boolean bridge$canApplyTogether(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      Holder var2 = Holder.direct((Enchantment)this);
      Holder var3 = Holder.direct((Enchantment)var1);
      return Enchantment.areCompatible$v1_21_0(var2, var3);
   }

   public boolean bridge$isProtection() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOCCHCHCHICHHCOORHRCOIRIOIORHR()
         .CRCOHCIICHOORHCHHOICCOORHHCOOO();
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 ? this.effects$v1_21_0.equals(((Enchantment)var1).effects$v1_21_0) : this == var1;
   }

   public boolean bridge$isEnchantment(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         Enchantment var2 = (Enchantment)var1;
         if (this.effects$v1_21_0.size() != var2.effects$v1_21_0.size()) {
            return false;
         } else {
            for (DataComponentType var4 : this.effects$v1_21_0.keySet()) {
               Object var5;
               Object var6;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
                  var5 = ((DataComponentGetter)this.effects$v1_21_0).get(var4);
                  var6 = ((DataComponentGetter)var2.effects$v1_21_0).get(var4);
               } else {
                  var5 = this.effects$v1_21_0.getOrDefault$v1_20_5(var4, null);
                  var6 = var2.effects$v1_21_0.getOrDefault$v1_20_5(var4, null);
               }

               if (var5 == null != (var6 == null)) {
                  return false;
               }

               if (var5 != null && !this.lunar$areEnchantmentComponentsEqual$v1_21_0(var5, var6)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return this == var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Unique
   private boolean lunar$areEnchantmentComponentsEqual$v1_21_0(Object var1, Object var2) {
      if (var1.getClass() == var2.getClass() || var1 instanceof List && var2 instanceof List) {
         if (var1 instanceof List var3 && var2 instanceof List var4) {
            if (var3.size() != var4.size()) {
               return false;
            }

            for (int var11 = 0; var11 < var3.size(); var11++) {
               Object var12 = var3.get(var11);
               Object var13 = var4.get(var11);
               if (!this.lunar$areEnchantmentComponentsEqual$v1_21_0(var12, var13)) {
                  return false;
               }
            }

            return true;
         }

         if (var1 instanceof ConditionalEffect var5 && var2 instanceof ConditionalEffect var6) {
            return this.lunar$areEnchantmentComponentsEqual$v1_21_0(var5.effect(), var6.effect());
         }

         if (var1 instanceof TargetedConditionalEffect var7 && var2 instanceof TargetedConditionalEffect var8) {
            return var7.affected == var8.affected
               && var7.enchanted == var8.enchanted
               && this.lunar$areEnchantmentComponentsEqual$v1_21_0(var7.effect(), var8.effect());
         }

         if (var1 instanceof EntityEffects var9 && var2 instanceof EntityEffects var10) {
            return this.lunar$areEnchantmentComponentsEqual$v1_21_0(var9.effects(), var10.effects());
         }

         return var1 instanceof PlaySoundEffect || var1.equals(var2);
      } else {
         return false;
      }
   }
}
