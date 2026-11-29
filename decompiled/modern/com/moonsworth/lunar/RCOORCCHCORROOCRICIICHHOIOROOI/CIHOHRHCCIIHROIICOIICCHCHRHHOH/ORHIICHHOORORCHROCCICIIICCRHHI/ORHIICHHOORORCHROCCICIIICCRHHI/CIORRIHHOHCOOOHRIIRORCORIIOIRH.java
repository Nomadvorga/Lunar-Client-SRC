package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Slot.class})
public abstract class CIORRIHHOHCOOOHRIIRORCORIIOIRH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public int index;
   @Final
   @Shadow
   public int x;
   @Final
   @Shadow
   public int y;
   @Final
   @Shadow
   public Container container;
   @Final
   @Shadow
   public int slot;

   @Shadow
   public abstract ItemStack getItem();

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getItemStack() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.getItem();
   }

   public int bridge$getIndex() {
      return this.index;
   }

   public int bridge$getNumber() {
      return this.slot;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getInventory() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.container;
   }

   public int bridge$getXDisplayPosition() {
      return this.x;
   }

   public int bridge$getYDisplayPosition() {
      return this.y;
   }
}
