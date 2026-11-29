package com.moonsworth.lunar.genesis;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import lombok.Generated;

public final class ORHIICHHOORORCHROCCICIIICCRHHI {
   public static final String OCCOHOHHCCCOIIORRIORHCCRRHHICI;
   public static final String HHCOIHHHCCRHOOOOCCRHROIIIOOCII;
   public static final String OHCIIIROHRCCCCHCRHOIIRCIIRCCIO;
   public static final boolean OCOCCHCHOHHHIHHHRIOHHRIICIROOI;
   public static final String HCOCRCIIHHICIOIRCCHOIIOOHICCRO;
   public static final String HIRCRORCHOOIRCCHIHHHOROOICIRHR;
   public static final String ROICIRHIRHHIHOCOROCCRHRIIIHOIC;
   public static final String IROCIOHORCHCHCIHRCIICOOROOOROR;

   static {
      ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var0 = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.values();
      HashMap var1 = new HashMap();
      InputStream var2 = Genesis.class.getClassLoader().getResourceAsStream("lunarBuildData.txt");
      if (var2 != null) {
         try {
            InputStream var3 = var2;

            try {
               String[] var4 = new String(var2.readAllBytes()).split("\n");

               for (String var8 : var4) {
                  var8 = var8.trim();
                  int var9 = var8.indexOf(61);
                  if (var9 != -1) {
                     String var10 = var8.substring(0, var9);
                     String var11 = var8.substring(var9 + 1);

                     for (ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var15 : var0) {
                        if (var15.getId().equals(var10)) {
                           var1.put(var15, var11);
                           break;
                        }
                     }
                  }
               }
            } catch (Throwable var17) {
               if (var2 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var16) {
                     var17.addSuppressed(var16);
                  }
               }

               throw var17;
            }

            if (var2 != null) {
               var2.close();
            }
         } catch (IOException var18) {
            throw new RuntimeException("Couldn't find lunarBuildData.txt??", var18);
         }

         for (ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var22 : var0) {
            if (!var1.containsKey(var22)) {
               throw new RuntimeException("\"" + var22.getId() + "\" couldn't be found in lunarBuildData.txt");
            }
         }

         OCCOHOHHCCCOIIORRIORHCCRRHHICI = (String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.BRANCH);
         HHCOIHHHCCRHOOOOCCRHROIIIOOCII = (String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.GIT_HASH);
         OHCIIIROHRCCCCHCRHOIIRCIIRCCIO = (String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FULL_GIT_HASH);
         OCOCCHCHOHHHIHHHRIOHHRIICIROOI = Boolean.parseBoolean((String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PRODUCTION));
         HCOCRCIIHHICIOIRCCHOIIOOHICCRO = (String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PROGUARD_UUID);
         HIRCRORCHOOIRCCHIHHHOROOICIRHR = (String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LUNAR_VERSION);
         ROICIRHIRHHIHOCOROCCRHRIIIHOIC = (String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.UI_BRANCH);
         IROCIOHORCHCHCIHRCIICOOROOOROR = (String)var1.get(ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.UI_GIT_HASH);
      } else {
         Genesis.LOGGER.warn("Couldn't find stream for lunarBuildData.txt??");
         OCCOHOHHCCCOIIORRIORHCCRRHHICI = "unknown";
         HHCOIHHHCCRHOOOOCCRHROIIIOOCII = "unknown";
         OHCIIIROHRCCCCHCRHOIIRCIIRCCIO = "unknown";
         OCOCCHCHOHHHIHHHRIOHHRIICIROOI = false;
         HCOCRCIIHHICIOIRCCHOIIOOHICCRO = "unknown";
         HIRCRORCHOOIRCCHIHHHOROOICIRHR = "unknown";
         ROICIRHIRHHIHOCOROCCRHRIIIHOIC = "unknown";
         IROCIOHORCHCHCIHRCIICOOROOOROR = "unknown";
      }
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      BRANCH("gitBranch"),
      GIT_HASH("gitHash"),
      FULL_GIT_HASH("fullGitHash"),
      PRODUCTION("production"),
      PROGUARD_UUID("proguardUuid"),
      LUNAR_VERSION("lunarVersion"),
      UI_BRANCH("uiBranch"),
      UI_GIT_HASH("uiGitHash");

      private final String id;

      @Generated
      public String getId() {
         return this.id;
      }

      @Generated
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var3) {
         this.id = var3;
      }
   }
}
