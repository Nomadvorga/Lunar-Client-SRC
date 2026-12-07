package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.util.IICICHCOORCHOCOHHHRIICIRCOOROC;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO extends OHICCRROROHOORIOHHOIHIHHIRCOHC {
   protected List<GuiComponent> CCCICCRHORIRCCORRRCIHCIOIICOII = Collections.synchronizedList(this.ORRRHRHIOORIRIOHCIIOCOHHOICRIH());
   protected HHIICHROIRHHCIRCIIOCOOHICCRIOC RORRHCHHHRHRORRRCOORIRRCOCIHIC;

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(GuiComponent var1) {
      super(var1);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2, var3) -> {
            for (GuiComponent var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if (var5.containsPointer(var1x, var2) && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var1x, var2) && var5.dispatchPrimaryInput(var1x, var2, var3)) {
                  NativeScreenAndDraw.COIIRORIOORICRRHCHOIHICHOIHOOR();
                  return true;
               }
            }

            if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null
               && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.containsPointer(var1x, var2)
               && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var1x, var2)
               && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.dispatchPrimaryInput(var1x, var2, var3)) {
               NativeScreenAndDraw.COIIRORIOORICRRHCHOIHICHOIHOOR();
               return true;
            } else {
               return true;
            }
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         (var1x, var2, var3) -> {
            if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null && !this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.containsPointer(var1x, var2)) {
               this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = null;
            }

            for (GuiComponent var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if ((!var5.containsPointer(var1x, var2) || !this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var1x, var2))
                  && var5.dispatchSecondaryInput(var1x, var2, var3)) {
                  return true;
               }
            }

            return false;
         }
      );
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC var1) {
      this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = var1;
   }

   protected abstract List<GuiComponent> ORRRHRHIOORIRIOHCIIOCOHHOICRIH();

   @Override
   protected void RCORHCHCCORHIOICHIHCOOHHHOOHHH(float var1, float var2) {
      if (this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.get()) {
         if (!com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)) {
            this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.set(false);
            return;
         }

         float var3 = var1 - this.OROHHOOCIHIROIRIICIHOHOROIHRIH.x;
         float var4 = var2 - this.OROHHOOCIHIROIRIICIHOHOROIHRIH.y;
         IICICHCOORCHOCOHHHRIICIRCOOROC var5 = NativeScreenAndDraw.IROICCOROICCRCOCCOHHHRORCHRIRR();
         if (var3 >= var5.CIOHIIOHHRHCRIRIRROCORHCOOCOCR() - this.width / 2.0F) {
            var3 = (float)var5.CIOHIIOHHRHCRIRIRROCORHCOOCOCR() - this.width / 2.0F;
         } else if (var3 <= -this.width / 2.0F) {
            var3 = -this.width / 2.0F;
         }

         if (var4 >= var5.OOHIROHRCRCHIHCIHCRRCIRHCHHRII() - this.height / 2.0F) {
            var4 = (float)var5.OOHIROHRCRCHIHCIHCRRCIRHCHHRII() - this.height / 2.0F;
         } else if (var4 <= -this.height / 2.0F) {
            var4 = -this.height / 2.0F;
         }

         float var6 = this.x - var3;
         float var7 = this.y - var4;
         this.setBounds(var3, var4, this.width, this.height);

         for (GuiComponent var9 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
            var9.setBounds(var9.getX() - var6, var9.getY() - var7, var9.getWidth(), var9.getHeight());
         }
      }
   }

   @Override
   public void update() {
      for (GuiComponent var2 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var2.update();
      }
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      for (GuiComponent var6 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var6.renderComponent(var1, var2, var3, var4 && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var2, var3));
      }

      if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null) {
         this.RORRHCHHHRHRORRRCOORIRRCOCIHIC
            .renderComponent(var1, var2, var3, var4 && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var2, var3));
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      for (GuiComponent var4 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var4.onTypedKey(var1, var2);
      }
   }

   @Override
   public boolean onMouseWheel(int var1) {
      if (super.onMouseWheel(var1)) {
         return true;
      }

      for (GuiComponent var3 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var3.onMouseWheel(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void close() {
      for (GuiComponent var2 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var2.close();
      }
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GuiComponent var1, float var2, float var3, GuiComponent... var4) {
      List var5 = Arrays.asList(var4);
      if (var1 == this.RORRHCHHHRHRORRRCOORIRRCOCIHIC) {
         return true;
      }

      boolean var6 = true;

      for (int var7 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.size() - 1; var7 >= 0; var7--) {
         GuiComponent var8 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.get(var7);
         if (var8 == var1) {
            break;
         }

         if (!var5.contains(var8)) {
            if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.containsPointer(var2, var3)) {
               var6 = false;
               break;
            }

            if (var8.containsPointer(var2, var3)) {
               var6 = false;
               break;
            }
         }
      }

      return var6;
   }

   @Generated
   public List<GuiComponent> OHCOCCHIHOHHICHOOIICIOHRCHOHIH() {
      return this.CCCICCRHORIRCCORRRCIHCIOIICOII;
   }

   @Generated
   public HHIICHROIRHHCIRCIIOCOOHICCRIOC CRCOCIIORHIRRRHICRIOOICHHHORHI() {
      return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC;
   }
}
