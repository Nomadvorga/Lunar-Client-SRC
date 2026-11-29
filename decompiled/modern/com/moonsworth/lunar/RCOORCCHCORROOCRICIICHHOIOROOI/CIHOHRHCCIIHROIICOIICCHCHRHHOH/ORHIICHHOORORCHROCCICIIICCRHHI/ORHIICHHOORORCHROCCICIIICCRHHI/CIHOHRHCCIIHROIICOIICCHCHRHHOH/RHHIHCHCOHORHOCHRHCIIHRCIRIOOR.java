package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.client.gui.screens.inventory.BookViewScreen.BookAccess_v1_16_1;
import net.minecraft.client.gui.screens.inventory.BookViewScreen.BookAccess_v1_20_5;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({BookViewScreen.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @Shadow
   public int currentPage;
   @Shadow
   public BookAccess_v1_20_5 bookAccess$v1_20_5;
   @Shadow
   public BookAccess_v1_16_1 bookAccess$v1_16_1;

   @Shadow
   public abstract int getNumPages();

   public int bridge$getCurrentPage() {
      return this.currentPage;
   }

   public String bridge$getPageContents(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return this.bookAccess$v1_20_5.getPage$v1_21_6(var1).getString();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
            ? this.bookAccess$v1_20_5.getPage$v1_20_5(var1).getString()
            : this.bookAccess$v1_16_1.getPage(var1).getString();
      }
   }

   public int bridge$getPageCount() {
      return this.getNumPages();
   }
}
