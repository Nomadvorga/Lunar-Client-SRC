package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.renderer.fog.FogData;
import org.joml.Vector4f;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public static FogData CHCHHCHROHRCRICRRRHCCHHROROHII = new FogData();
   public static Vector4f HHRCOCOHCCIOCRIIIHCRICCCROCHOR = new Vector4f(1.0F);

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(FogData var0) {
      CHCHHCHROHRCRICRRRHCCHHROROHII.environmentalStart = var0.environmentalStart;
      CHCHHCHROHRCRICRRRHCCHHROROHII.environmentalEnd = var0.environmentalEnd;
      CHCHHCHROHRCRICRRRHCCHHROROHII.renderDistanceStart = var0.renderDistanceStart;
      CHCHHCHROHRCRICRRRHCCHHROROHII.renderDistanceEnd = var0.renderDistanceEnd;
      CHCHHCHROHRCRICRRRHCCHHROROHII.skyEnd = var0.skyEnd;
      CHCHHCHROHRCRICRRRHCCHHROROHII.cloudEnd = var0.cloudEnd;
   }

   public static void CIHOHRHCCIIHROIICOIICCHCHRHHOH(Vector4f var0) {
      HHRCOCOHCCIOCRIIIHCRICCCROCHOR.set(var0);
   }
}
