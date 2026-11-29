package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ChestMenu.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends AbstractContainerMenu
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public Container container;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable MenuType<?> var1, int var2) {
      super(var1, var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getLowerInventory() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.container;
   }
}
