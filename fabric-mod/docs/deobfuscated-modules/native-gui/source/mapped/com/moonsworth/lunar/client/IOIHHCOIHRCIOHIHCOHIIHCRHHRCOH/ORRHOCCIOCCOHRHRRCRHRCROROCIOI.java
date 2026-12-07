package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.util.function.BooleanSupplier;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;
import recovered.nativegui.options.EnumOption;
import recovered.nativegui.settings.GeneralOptions;

public class ORRHOCCIOCCOHRHRRCRHRCROROCIOI extends EnumOption<GeneralOptions.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
   public ORRHOCCIOCCOHRHRRCRHRCROROCIOI(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String var1, GeneralOptions.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2, BooleanSupplier var3) {
      super(var1, var2, var3);
   }

   public ORRHOCCIOCCOHRHRRCRHRCROROCIOI(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String var1, GeneralOptions.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2) {
      this(var1, var2, () -> false);
   }

   public Style HHCRHCCIRCHIROHHOOIIHOCCRICIIC() {
      ICOIIRIRRICCHHCCHRIHCHIROCOOHO var1 = this.get().getColor();
      return var1 == ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RESET ? Style.style(NamedTextColor.WHITE) : Style.style(var1.getAdventureColor());
   }
}
