package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.util.function.Consumer;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.BooleanOption;

public class BooleanToggleRow extends OptionRow<BooleanOption> {
   private final HRIIORRRCCIIHRRIOHOHHIHROCIOHI RCHICIHIOHRCIIIHRHHCROOOORHRCC;
   private final boolean HCRCIOHHHHCCCCCIICRHOROHCOHCIR;
   private final Consumer<BooleanOption> OHICHRCORHOHHCIHHIHHRRCRIROHIH;

   public BooleanToggleRow(BooleanOption var1, GuiComponent var2) {
      this(var1, var2, null);
   }

   public BooleanToggleRow(BooleanOption var1, GuiComponent var2, Consumer<BooleanOption> var3) {
      super(var1, var2);
      this.OHICHRCORHOHHCIHHIHHRRCRIROHIH = var3;
      this.HCRCIOHHHHCCCCCIICRHOROHCOHCIR = var1.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC();
      this.RCHICIHIOHRCIIIHRHHCROOOORHRCC = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(100L);
      this.RCHICIHIOHRCIIIHRHHCROOOORHRCC.start();
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this::HHOROIOROHOCRHCRCCCHORRCIORIRI);
   }

   protected boolean HHOROIOROHOCRHCRCCCHORRCIORIRI(float var1, float var2, int var3) {
      this.RCHICIHIOHRCIIIHRHHCROOOORHRCC.start();
      this.option.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(!this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
      if (this.OHICHRCORHOHHCIHHIHHRRCRIROHIH != null) {
         this.OHICHRCORHOHHCIHHIHHRRCRIROHIH.accept(this.option);
      }

      return true;
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 14.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return this.HCRCIOHHHHCCCCCIICRHOROHCOHCIR;
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x + 36.0F, this.y + 1.5F, -4079426);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.x, this.y + 2.0F, 30.0F, 10.0F, 5.0F, var4 && this.containsPointer(var2, var3) ? 1088611042 : 551740130, true, true, true, true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + 1.0F, this.y + 3.0F, 28.0F, 8.0F, 2.5F, 905969663, true, true, true, true);
      float var5 = 10.0F;
      float var6 = this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
         ? this.RCHICIHIOHRCIIIHRHHCROOOORHRCC.RRCCOOCROOIICIIHROCRHCOHHCCOIR()
         : 1.0F - this.RCHICIHIOHRCIIIHRHHCROOOORHRCC.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.x + var5 * var6,
         this.y + 2.0F,
         20.0F,
         10.0F,
         5.0F,
         this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() ? -1356212614 : -1344396974,
         true,
         true,
         true,
         true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + 1.0F + var5 * var6, this.y + 3.0F, 18.0F, 8.0F, 2.5F, 905969663, true, true, true, true);
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
            var1,
            this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() ? "on" : "off", new Object[0]),
            this.x + var5 * var6 + 10.0F,
            this.y + 3.0F,
            -1
         );
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
