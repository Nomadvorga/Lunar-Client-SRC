package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.BooleanOption;

public class ModEnabledButton extends GuiComponent {
   @Nullable
   private final BooleanOption HRHORHCROHOIRRRCOOIRICIIOCRRHI;
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOOOHOOIORRICIOHOOIRHIRCHOIOCC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-1356212614, -14035334);
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRORCHOIRRIOHORIOICCOIHCCIIOOR = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-1344396974, -2219694);
   private final String CIOCICCRHROOCICIICCRHHRHHIHHII;
   @Nullable
   private final Boolean ORCRCHICOHOHOCICCIIICHCHHORROH;
   @Nullable
   private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCOOOHCOOHRHOCIROOIHHRCIHCOCCR;

   public ModEnabledButton(GuiComponent var1, @Nullable BooleanOption var2, String var3, @Nullable Boolean var4, @Nullable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5) {
      super(var1);
      this.HRHORHCROHOIRRRCOOIRICIIOCRRHI = var2;
      this.CIOCICCRHROOCICIICCRHHRHHIHHII = var3;
      this.ORCRCHICOHOHOCICCIIICHCHHORROH = var4;
      this.CCOOOHCOOHRHOCIROOIHHRCIHCOCCR = var5;
      if (var2 != null) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3x, var4x) -> {
            if (var4 != null) {
               return false;
            }

            var2.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(!var2.CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
            return true;
         });
      }
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      if (this.containsPointer(var2, var3) && var4 && this.ORCRCHICOHOHOCICCIIICHCHHORROH != null) {
         String var5;
         if (this.CCOOOHCOOHRHOCIROOIHHRCIHCOCCR == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_OVERRIDE) {
            var5 = this.ORCRCHICOHOHOCICCIIICHCHHORROH ? "modpackAllowedModDescription" : "modpackDisallowedModDescription";
         } else {
            var5 = this.ORCRCHICOHOHOCICCIIICHCHHORROH ? "allowedModDescription" : "disallowedModDescription";
         }

         float var6 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var5, new Object[]{this.CIOCICCRHROOCICIICCRHHRHHIHHII}).toUpperCase())
            + 8.0F;
         float var7 = var2 + 12.5F;
         float var8 = var3 + 9.0F;
         var1.push();
         var1.OIIRHIIOIORCIRIOHCHIOOICRHRHIR();
         var1.translate(0.0, 0.0, 10.0);
         int[] var9 = NativeScreenAndDraw.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1);
         NativeScreenAndDraw.RRHICHRIRRRCORIIIOICHIOIROCCRO(
            var1, var7, var8, var6, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().getHeight() * 2 + 5, 5.0F, Integer.MIN_VALUE
         );
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
            .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
               var1,
               this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var5, new Object[]{this.CIOCICCRHROOCICIICCRHHRHHIHHII}).toUpperCase(),
               var7 + 4.0F,
               var8 + 2.0F,
               Integer.MAX_VALUE
            );
         NativeScreenAndDraw.CCIHRCIHIIRIRCCRORROORHRRRICCC(var9);
         var1.pop();
      }

      int var10 = this.ORCRCHICOHOHOCICCIIICHCHHORROH == null
         ? (
            this.HRHORHCROHOIRRRCOOIRICIIOCRRHI != null && this.HRHORHCROHOIRRRCOOIRICIIOCRRHI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
               ? this.IOOOHOOIORRICIOHOOIRHIRCHOIOCC.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var4 && this.containsPointer(var2, var3))
               : this.CRORCHOIRRIOHORIOICCOIHCCIIOOR.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var4 && this.containsPointer(var2, var3))
         )
         : -1346848584;
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y, this.width, this.height, 10.0F, var10, false, false, true, true);
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, this.x + 1.0F, this.y + 1.0F, this.width - 2.0F, this.height - 2.0F, 5.0F, 905969663, false, false, true, true
      );
      String var11 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            this.ORCRCHICOHOHOCICCIIICHCHHORROH == null
               ? (this.HRHORHCROHOIRRRCOOIRICIIOCRRHI != null && this.HRHORHCROHOIRRRCOOIRICIIOCRRHI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() ? "enabled" : "disabled")
               : "locked",
            new Object[0]
         )
         .toUpperCase(Locale.ROOT)
         .replace("", " ")
         .trim();
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var11, this.x + this.width / 2.0F, this.y + 6.0F, -1);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
