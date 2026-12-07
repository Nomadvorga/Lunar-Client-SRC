package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Set;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.AutoHotkeyOption;
import recovered.nativegui.options.KeybindOption;
import recovered.nativegui.options.ModifiedKeybindOption;
import recovered.nativegui.options.Option;

public abstract class LabelledInputRow<T extends Option<?>> extends OptionRow<T> {
   protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC OHRCOIRROHCOCCCROOCIIOHHCOCOHC;

   public LabelledInputRow(T var1, GuiComponent var2) {
      super((T)var1, var2);
   }

   public void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3) {
      if ((!(this.option instanceof KeybindOption) || !this.option.get().equals("NONE"))
         && (
            !(this.option instanceof ModifiedKeybindOption)
               || !((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)this.option.get()).ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().equals(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE)
         )
         && (
            !(this.option instanceof AutoHotkeyOption)
               || !((AutoHotkeyOption)this.option).HHORIOIIHOHICCCRCOOOROOHHROHOI().get().equals(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE)
         )) {
         Set var4;
         if (this.option instanceof COIRICIRIIORIRCORHOHICHOHHHRHO var5) {
            var4 = var5.HOIHHOOIHCIIIRCHRROCRCHCROIOIR();
         } else if (this.option instanceof AutoHotkeyOption var6) {
            var4 = var6.HHORIOIIHOHICCCRCOOOROOHHROHOI().HOIHHOOIHCIIIRCHRROCRCHCROIOIR();
         } else {
            var4 = null;
         }

         if (var4 != null && !var4.isEmpty()) {
            String var8 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
               "clashesWith",
               new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED + OCCCRIOCCCOCOHHROCOICRIIHCICIC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var4, this.option.getId())}
            );
            float var9 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI()
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var8);
            NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2 + 8.0F, var3 + 6.0F, var9 + 10.0F, 14.0F, 4.0F, -1879048192);
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI()
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var8, var2 + 12.5F, var3 + 9.0F, -1);
         }
      }
   }

   @Generated
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC IHICIRRHOCHHCHHHCIOIRIHRCRIIOI() {
      return this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC;
   }
}
