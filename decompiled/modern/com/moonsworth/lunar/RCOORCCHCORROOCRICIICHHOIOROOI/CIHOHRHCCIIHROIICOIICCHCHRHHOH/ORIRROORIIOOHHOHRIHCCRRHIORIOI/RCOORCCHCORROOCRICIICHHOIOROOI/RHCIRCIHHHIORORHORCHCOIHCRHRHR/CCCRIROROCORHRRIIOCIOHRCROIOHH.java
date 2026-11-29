package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.ItemContainerContents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 22
)
@Mixin({ItemContainerContents.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Final
   @Shadow
   public NonNullList<ItemStack> items$v1_20_5;
   @Final
   @Shadow
   public List<Optional<ItemStackTemplate>> items$v26_1;

   public List<IROORICIORORHHCIRCHOCRHIOOCHHR> bridge$items() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
         ? this.items$v26_1
            .stream()
            .map(var0 -> var0.<IROORICIORORHHCIRCHOCRHIOOCHHR>map(var0x -> (IROORICIORORHHCIRCHOCRHIOOCHHR)var0x.create()).orElse(null))
            .toList()
         : (List)this.items$v1_20_5;
   }
}
