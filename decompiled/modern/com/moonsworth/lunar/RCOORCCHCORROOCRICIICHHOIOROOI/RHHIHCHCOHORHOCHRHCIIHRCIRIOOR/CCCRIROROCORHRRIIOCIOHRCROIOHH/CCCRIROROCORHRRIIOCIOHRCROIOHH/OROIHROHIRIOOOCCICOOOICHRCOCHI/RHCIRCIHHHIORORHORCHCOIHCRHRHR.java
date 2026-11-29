package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeStorage;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Nullable
   private static SubmitNodeStorage RCHOOOHHCIOCOIOOROHRIICORCHROO;

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable SubmitNodeStorage var0) {
      RCHOOOHHCIOCOIOOROHRIICORCHROO = var0;
   }

   public static SubmitNodeStorage ICORRHIHHCCRORORIROOORCOICOIOH() {
      SubmitNodeStorage var0 = RCHOOOHHCIOCOIOOROHRIICORCHROO;
      return var0 != null ? var0 : Minecraft.getInstance().levelRenderer.submitNodeStorage$v1_21_9;
   }

   @Generated
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
