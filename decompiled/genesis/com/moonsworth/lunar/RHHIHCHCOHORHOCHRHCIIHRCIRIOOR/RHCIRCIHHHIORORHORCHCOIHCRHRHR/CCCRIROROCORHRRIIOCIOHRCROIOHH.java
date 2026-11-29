package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.Collection;

public record CCCRIROROCORHRRIIOCIOHRCROIOHH() {
   private final String CHRCHICIIOIOOOCHROHIRCCCIHIOHH;
   private final String ICIHRIOOCIRHRRCIROOHRORCHHCCCO;
   public static final String CHIHIRCRHIOICHHIRCCCHCCCOIOOIH = "mcVer";
   public static final String COOOHROIHOOORCHCHIIHICHRCRHIII = "mcId";
   public static final String ROIIHHIOHOHCHICHICCROCRRRIRHIH = "mcpVer";
   public static final String ICHICCIOIRIICRCOIROICRIOHHCOHC = "parchmentVer";
   public static final String OHHCRIOOOHHCOOHOCIOCRHOROOHCRI = "parchmentMcVer";
   public static final String CHOCIROOHCIHCIRRHOCIHOOOOHOICO = "legacy";

   public CCCRIROROCORHRRIIOCIOHRCROIOHH(String var1, String var2) {
      this.CHRCHICIIOIOOOCHROHIRCCCIHIOHH = var1;
      this.ICIHRIOOCIRHRRCIROOHRORCHHCCCO = var2;
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var0
   ) {
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH("mcVer", var0.getId());
   }

   public String key() {
      return this.CHRCHICIIOIOOOCHROHIRCCCIHIOHH;
   }

   public String value() {
      return this.ICIHRIOOCIRHRRCIROOHRORCHHCCCO;
   }

   public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      Collection<CCCRIROROCORHRRIIOCIOHRCROIOHH> IRICCHRIICICOHOHCRIHIRROHCCHHR();

      default String OICHHRHIICIIIRIRHRHCIRRCHHOCOI(String var1) {
         if (var1 != null && !var1.isEmpty()) {
            for (CCCRIROROCORHRRIIOCIOHRCROIOHH var3 : this.IRICCHRIICICOHOHCRIHIRROHCCHHR()) {
               String var4 = var3.value();
               if (var4 == null) {
                  var4 = "null";
               }

               var1 = var1.replace("${" + var3.key() + "}", var4);
            }

            return var1;
         } else {
            return var1;
         }
      }
   }
}
