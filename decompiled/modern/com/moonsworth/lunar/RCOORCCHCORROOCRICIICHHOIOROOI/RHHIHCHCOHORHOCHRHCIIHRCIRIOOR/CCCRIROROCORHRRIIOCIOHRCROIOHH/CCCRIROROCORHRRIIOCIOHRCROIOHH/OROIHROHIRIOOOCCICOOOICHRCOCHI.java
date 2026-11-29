package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.rendertype.OutputTarget;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
public final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends OutputTarget {
   private final RenderTarget HHRCORHHOOORHOHRCIOCOOCIHHCHRR;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(RenderTarget var1) {
      super("Lunar captured output", () -> var1);
      this.HHRCORHHOOORHOHRCIOCOOCIHHCHRR = var1;
   }

   public RenderTarget getRenderTarget() {
      return this.HHRCORHHOOORHOHRCIOCOOCIHHCHRR;
   }
}
