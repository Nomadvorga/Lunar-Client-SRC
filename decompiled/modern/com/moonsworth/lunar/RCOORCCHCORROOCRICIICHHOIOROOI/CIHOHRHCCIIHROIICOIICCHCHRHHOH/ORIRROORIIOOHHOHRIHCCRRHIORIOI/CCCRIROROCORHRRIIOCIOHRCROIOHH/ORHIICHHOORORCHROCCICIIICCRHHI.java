package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Inventory.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract ItemStack getItem(int var1);

   @Shadow
   public abstract void setItem(int var1, ItemStack var2);

   @Shadow
   public abstract Component getName();

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getStackInSlot(int var1) {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)this.getItem(var1);
   }

   public void bridge$setInventorySlotContents(int var1, IROORICIORORHHCIRCHOCRHIOOCHHR var2) {
      this.setItem(var1, (ItemStack)var2);
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getDisplayName() {
      return CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getName()
      );
   }

   public int bridge$getInventoryStackLimit() {
      return ((Container)this).getMaxStackSize();
   }
}
