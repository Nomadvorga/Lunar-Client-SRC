package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.Option;

public abstract class OptionRow<T extends Option<?>> extends GuiComponent {
   protected T option;
   protected String title;

   public OptionRow(T var1, GuiComponent var2) {
      super(var2);
      this.option = (T)var1;
      this.title = var1.getName().toUpperCase().replace("", " ").trim();
   }

   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
   }

   @Override
   public abstract float getHeight();

   public abstract boolean usesHalfWidth();

   public void renderDescriptionTooltip(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3) {
      String var4 = this.option instanceof OCOIRIOIHHHOOIRICRIOCRORIIOROI
         ? ((OCOIRIOIHHHOOIRICRIOCRORIIOROI)this.option).RIRCIHCCROORCHCOCHOCOIROCRICHR().get()
         : this.option.getId();
      String var5 = var4 + "Description";
      String var6 = this.option.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var5, new Object[0]);
      if (!var6.equals(var5)) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var6);
      }
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, String var4) {
      var1.translate(0.0, 0.0, 100.0);
      boolean var5 = NativeScreenAndDraw.CORIOIOROCIHCHICOCHRROIOCCRICC();
      int[] var6 = null;
      if (var5) {
         var6 = NativeScreenAndDraw.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1);
      }

      List var7 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var4, 150.0);
      float var8 = var7.size() > 1 ? 150.0F : HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var4);
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2 + 8.0F, var3 + 6.0F, var8 + 10.0F, 8 * var7.size() + 5, 4.0F, -1275068416);
      int var9 = 0;

      for (String var11 : var7) {
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var11, var2 + 12.5F, var3 + 9.0F + var9 * 8, -1);
         var9++;
      }

      if (var1.OICOHIHIOROHRIRIIHCHOCOHHCCHOH()) {
         var1.ORORRCIRHORCOHRCRHOHRCHHCCCIRH().CIOOHROCRROCCORRIOOORORRCIRIOH();
      }

      if (var5) {
         NativeScreenAndDraw.CCIHRCIHIIRIRCCRORROORHRRRICCC(var6);
      }

      var1.translate(0.0, 0.0, -100.0);
   }

   public boolean containsTooltipPointer(float var1, float var2) {
      return this.containsPointer(var1, var2);
   }

   protected void resetOptionAndRefresh() {
      if (!this.option.isDefault()) {
         this.option.reset();
         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentScreen() instanceof CORCRIRHROCICICHRHCIRCIHRHCIIO var1) {
            var1.HOCOICHCHHHCIOHCIIIOOCCRHOHCCO().initGui();
         }
      }
   }

   @Generated
   public T getOption() {
      return this.option;
   }
}
