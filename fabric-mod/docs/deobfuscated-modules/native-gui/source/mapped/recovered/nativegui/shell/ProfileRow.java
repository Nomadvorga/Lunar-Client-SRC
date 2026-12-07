package recovered.nativegui.shell;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public class ProfileRow extends GuiComponent {
   private String text;
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRIOROHIHCCORROHCRHHHCIRIOHHOC;
   private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHROCOCOCCRRCOIORRIROOCIIHHIOH = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      0, 1157627904
   );
   private int color = -1;
   private boolean active;
   private HHHIHHHCCHIORIOORIHOICHOORCOOR CCIIRHOCCHOOCIIHIIORHIORCIRCRO = null;

   public ProfileRow(GuiComponent var1, String var2, int var3) {
      this(var1, var2, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI(), var3);
   }

   public ProfileRow(GuiComponent var1, String var2) {
      this(var1, var2, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI(), -1);
   }

   public ProfileRow(GuiComponent var1, String var2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3, int var4) {
      super(var1);
      this.text = var2;
      this.IRIOROHIHCCORROHCRHHHCIRIOHHOC = var3;
      this.color = var4;
   }

   public void setText(String var1) {
      this.text = var1;
   }

   @Override
   public void update() {
   }

   @Override
   public void close() {
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      boolean var5 = var4 && this.containsPointer(var2, var3);
      String var6 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.text, new Object[0]);
      if (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null) {
         NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1,
            this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO,
            this.x + 1.0F,
            this.y + 1.0F,
            12.0F,
            12.0F,
            ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(
               1.0F,
               1.0F,
               1.0F,
               0.65F
                  + 0.35F
                     * ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(this.HHROCOCOCCRRCOIORRIROOCIIHHIOH.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var5))
            )
         );
      } else {
         NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, this.x, this.y, this.width, this.height, this.HHROCOCOCCRRCOIORRIROOCIIHHIOH.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(this.active || var5)
         );
         float var7 = this.IRIOROHIHCCORROHCRHHHCIRIOHHOC.getHeight();
         float var8 = this.x + 5.0F;
         if (this.color != -1) {
            NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, var8 + 3.0F, this.y + this.height / 2.0F + 0.5F, 2.0, this.color | 0xFF000000);
            var8 += 10.0F;
         }

         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
            .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var6, var8, this.y + this.height / 2.0F - var7, 536870912);
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
            .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var6, var8 - 1.0F, this.y + this.height / 2.0F - var7 - 1.0F, -538778910);
      }

      if (var5) {
         float var9 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var6);
         NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2 + 8.0F, var3 + 6.0F, var9 + 10.0F, 14.0F, 4.0F, -1879048192);
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var6, var2 + 12.5F, var3 + 9.0F, -1);
      }
   }

   public String getText() {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.text, new Object[0]);
   }

   @Generated
   public void setActive(boolean var1) {
      this.active = var1;
   }

   @Generated
   public void COCRHOOHOCCIIRORRHHCRCHOHHCHCI(HHHIHHHCCHIORIOORIHOICHOORCOOR var1) {
      this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = var1;
   }
}
