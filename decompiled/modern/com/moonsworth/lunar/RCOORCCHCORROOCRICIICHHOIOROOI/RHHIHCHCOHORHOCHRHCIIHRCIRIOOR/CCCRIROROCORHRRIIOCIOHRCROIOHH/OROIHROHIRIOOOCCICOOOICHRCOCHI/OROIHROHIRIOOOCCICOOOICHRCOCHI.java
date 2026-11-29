package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw.Layer;

@FunctionalInterface
public interface OROIHROHIRIOOOCCICOOOICHRCOCHI extends Layer {
   void consume(GuiGraphics var1, float var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   default void render$v1_20_5(GuiGraphics var1, float var2) {
      this.consume(var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   default void render$v1_21_0(GuiGraphics var1, DeltaTracker var2) {
      this.consume(var1, var2.getGameTimeDeltaTicks());
   }
}
