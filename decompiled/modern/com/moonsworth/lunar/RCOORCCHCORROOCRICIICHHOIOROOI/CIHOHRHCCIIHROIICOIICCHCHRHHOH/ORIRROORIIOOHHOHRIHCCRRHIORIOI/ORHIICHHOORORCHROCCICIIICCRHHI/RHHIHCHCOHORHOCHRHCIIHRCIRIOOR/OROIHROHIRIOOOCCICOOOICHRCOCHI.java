package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Inventory.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public NonNullList<ItemStack> items;
   @Final
   @Shadow
   public NonNullList<ItemStack> armor$v1_16_1;
   @Final
   @Shadow
   public NonNullList<ItemStack> offhand$v1_16_1;
   @Final
   @Shadow
   public EntityEquipment equipment$v1_21_5;
   @Shadow
   public int selected;

   public int bridge$getSelectedSlot() {
      return this.selected;
   }

   public List<IROORICIORORHHCIRCHOCRHIOOCHHR> bridge$getMainInventory() {
      return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         this.items
      );
   }

   public List<IROORICIORORHHCIRCHOCRHIOOCHHR> bridge$getArmorInventory() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            List.of(
               this.equipment$v1_21_5.get(EquipmentSlot.HEAD),
               this.equipment$v1_21_5.get(EquipmentSlot.CHEST),
               this.equipment$v1_21_5.get(EquipmentSlot.LEGS),
               this.equipment$v1_21_5.get(EquipmentSlot.FEET)
            )
         )
         : new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.armor$v1_16_1
         );
   }

   public List<IROORICIORORHHCIRCHOCRHIOOCHHR> bridge$getOffhandInventory() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            List.of(this.equipment$v1_21_5.get(EquipmentSlot.OFFHAND))
         )
         : new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.offhand$v1_16_1
         );
   }

   public void bridge$setOffhandItem(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.equipment$v1_21_5.set(EquipmentSlot.OFFHAND, (ItemStack)var1);
      } else {
         this.offhand$v1_16_1.set(0, (ItemStack)var1);
      }
   }
}
