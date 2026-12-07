package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.util.List;
import java.util.Locale;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public class ModSortButton extends GuiComponent {
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COIRIHCOHCOROHIRRIHRRCICICRCIH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-1593835521, -1);

   public ModSortButton(GuiComponent var1) {
      super(var1);
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      String var5 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
         .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
         .CCHIHIOCIROHIICCCCHIIIHHHOHCIO()
         .get()
         .name()
         .toLowerCase(Locale.ROOT);
      HHHIHHHCCHIORIOORIHOICHOORCOOR var6 = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/sort_icons/" + var5 + ".png");
      int var7 = this.COIRIHCOHCOROHIRRIHRRCICICRCIH.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var4 && this.containsPointer(var2, var3)) & 0xFF000000 | 16777215;
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var6, this.x + 1.0F, this.y + 1.0F, 12.0F, 12.0F, var7);
      if (this.containsPointer(var2, var3)) {
         String var8 = var5 + "Description";
         String var9 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var8, new Object[0]);
         if (!var9.equals(var8)) {
            var1.translate(0.0, 0.0, 100.0);
            List var10 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var9, 150.0);
            float var11 = var10.size() > 1 ? 150.0F : HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var9);
            NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2 + 8.0F, var3 + 6.0F, var11 + 10.0F, 8 * var10.size() + 5, 4.0F, -1879048192);
            int var12 = 0;

            for (String var14 : var10) {
               HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI()
                  .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var14, var2 + 12.5F, var3 + 9.0F + var12 * 8, -1);
               var12++;
            }

            var1.translate(0.0, 0.0, -100.0);
         }
      }
   }

   @Override
   public String getLanguagePath() {
      return super.getLanguagePath() + ".sortModes";
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
