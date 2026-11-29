package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.AbstractChestedHorse;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({AbstractHorse.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends Animal
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public float bridge$getJumpHeight() {
      double var1 = this.bridge$getJumpHeightRaw();
      return (float)(-0.1817584952 * var1 * var1 * var1 + 3.689713992 * var1 * var1 + 2.128599134 * var1 - 0.343930367);
   }

   public double bridge$getJumpHeightRaw() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? this.getAttributeBaseValue$v1_19_3(Attributes.JUMP_STRENGTH$v1_20_5)
         : this.getAttributeBaseValue$v1_16_1(Attributes.JUMP_STRENGTH$v1_16_1);
   }

   public float bridge$getSpeed() {
      return (float)(this.bridge$getSpeedRaw() * 42.16);
   }

   public double bridge$getSpeedRaw() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? this.getAttributeBaseValue$v1_19_3(Attributes.MOVEMENT_SPEED$v1_20_5)
         : this.getAttributeBaseValue$v1_16_1(Attributes.MOVEMENT_SPEED$v1_16_1);
   }

   public boolean bridge$hasChest() {
      return this instanceof AbstractChestedHorse var1 ? var1.hasChest() : false;
   }
}
