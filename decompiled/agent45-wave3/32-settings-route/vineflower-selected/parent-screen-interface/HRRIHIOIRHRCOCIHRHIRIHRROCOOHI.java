package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public interface HRRIHIOIRHRCOCIHRHIRIHRROCOOHI extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
   default boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> var1) {
      boolean var2 = var1.isInstance(this);
      if (this instanceof CORCRIRHROCICICHRHCIRCIHRHCIIO) {
         var2 |= var1.isInstance(((CORCRIRHROCICICHRHCIRCIHRHCIIO)this).HOCOICHCHHHCIOHCIIIOOCCRHOHCCO());
      }

      return var2;
   }

   void bridge$drawScreen(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, int var2, int var3, float var4);

   void bridge$setWorldAndResolution(int var1, int var2);

   void bridge$updateScreen();

   int bridge$getWidth();

   int bridge$getHeight();

   void bridge$mouseClicked(int var1, int var2, int var3);

   void bridge$mouseReleased(int var1, int var2, int var3);

   void bridge$mouseClickMove(int var1, int var2, int var3, long var4, double var6, double var8);

   boolean bridge$isShiftKeyDown();

   boolean bridge$isCtrlKeyDown();

   void bridge$mouseScrolled(int var1, int var2, double var3, double var5);

   void bridge$keyTyped(char var1, int var2, int var3);

   @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min = 6)
   default void bridge$keyReleased(int var1, int var2) {
   }

   @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min = 6)
   default void bridge$charTyped(char var1, int var2) {
   }

   boolean bridge$hasTextFieldFocused();

   boolean bridge$allowUserInput();

   void bridge$setAllowUserInput(boolean var1);

   @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min = 22)
   default void bridge$setPanorama(HHHIHHHCCHIORIOORIHOICHOORCOOR var1) {
   }
}
