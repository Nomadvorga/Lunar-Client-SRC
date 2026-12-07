package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public class ModViewButton extends GuiComponent {
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IOHIOOCRROCIHOHCHCCCIOCOIHHRCI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-1593835521, -1);

   public ModViewButton(GuiComponent var1) {
      super(var1);
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      int var5 = this.IOHIOOCRROCIHOHCHCCCIOCOIHHRCI.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var4 && this.containsPointer(var2, var3)) & 0xFF000000 | 16777215;
      if (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
         .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
         .RCCCCOOIORCROIRIIHIIICCOORRICO()
         .CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/large-menu-24x24.png"), this.x + 1.0F, this.y + 1.0F, 12.0F, 12.0F, var5
         );
      } else {
         NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/compact-menu-24x24.png"), this.x + 1.0F, this.y + 1.0F, 12.0F, 12.0F, var5
         );
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
