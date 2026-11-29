package com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ichor.util.OCHHHRRCORHOOIICIROCOCIORICCOH;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

@OCHHHRRCORHOOIICIROCOCIORICCOH
public enum ORHIICHHOORORCHROCCICIIICCRHHI implements com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH, RCOORCCHCORROOCRICIICHHOIOROOI {
   FABRIC_LOADER("0.1.5", "0.20.1", new String[]{"net.fabricmc:fabric-loader"}) {
      @Override
      public void loadIchor(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
         var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR()
         );
      }
   },
   ADVENTURE(
      "0.0",
      "4.13.1",
      new String[]{
         "net.kyori:adventure-api",
         "net.kyori:adventure-text-serializer-gson",
         "net.kyori:adventure-text-serializer-legacy",
         "net.kyori:adventure-text-serializer-plain"
      }
   ) {
      @Override
      public void loadIchor(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      }
   };

   private final String transformerVersion;
   private final String recommendedVersion;
   private final String[] mavenIds;

   public String[] mavenIds(@Nullable String var1) {
      if (var1 == null) {
         var1 = this.recommendedVersion;
      }

      String[] var2 = new String[this.mavenIds.length];

      for (int var3 = 0; var3 < this.mavenIds.length; var3++) {
         var2[var3] = this.mavenIds[var3] + ":" + var1;
      }

      return var2;
   }

   public String[] rawMavenPrefixes() {
      return this.mavenIds;
   }

   @Override
   public boolean hasMixinRuntime() {
      return false;
   }

   @Override
   public boolean shouldUseParentAsMixinRuntime() {
      return false;
   }

   @Override
   public boolean shouldUseClassBytes() {
      return false;
   }

   @Generated
   private ORHIICHHOORORCHROCCICIIICCRHHI(String var3, String var4, String[] var5) {
      this.transformerVersion = var3;
      this.recommendedVersion = var4;
      this.mavenIds = var5;
   }

   @Generated
   public String getTransformerVersion() {
      return this.transformerVersion;
   }

   @Generated
   public String getRecommendedVersion() {
      return this.recommendedVersion;
   }
}
