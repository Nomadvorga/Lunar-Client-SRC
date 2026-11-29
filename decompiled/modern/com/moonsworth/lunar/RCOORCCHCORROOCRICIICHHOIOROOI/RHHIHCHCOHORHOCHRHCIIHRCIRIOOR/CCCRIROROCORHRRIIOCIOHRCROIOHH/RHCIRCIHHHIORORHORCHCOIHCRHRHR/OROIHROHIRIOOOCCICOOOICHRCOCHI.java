package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI extends LivingEntity {
   public OROIHROHIRIOOOCCICOOOICHRCOCHI(Level var1) {
      super(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? EntityTypes.BAT : EntityType.BAT$v1_16_1, var1);
      this.setInvisible(true);
      this.noPhysics = true;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.setPermanentlyInvulnerable$v26_3(true);
      } else {
         this.setInvulnerable$v1_16_1(true);
      }

      this.setNoGravity(true);
      this.eyeHeight = 1.62F;
   }

   public Iterable<ItemStack> getArmorSlots$v1_16_1() {
      return List.of();
   }

   public ItemStack getItemBySlot(EquipmentSlot var1) {
      return ItemStack.EMPTY;
   }

   public void setItemSlot(EquipmentSlot var1, ItemStack var2) {
   }

   public HumanoidArm getMainArm() {
      return HumanoidArm.RIGHT;
   }
}
