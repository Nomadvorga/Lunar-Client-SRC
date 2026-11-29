package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 14
)
@Mixin({SignEditScreen.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   @Shadow
   public int line$v1_16_1;
   @Final
   @Shadow
   public SignBlockEntity sign$v1_16_1;

   public int bridge$getEditLine() {
      return this.line$v1_16_1;
   }

   public String bridge$getLine(int var1) {
      return this.sign$v1_16_1.messages$v1_16_1[var1].getString();
   }
}
