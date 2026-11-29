package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
   private static final long HRHIRHCCRICRCOICORRHORRCRRRCII = 1L;
   private static final Set<String> OIHROICRICHCIOOHIROHHCOIICIHHO = new HashSet<>(
      Arrays.asList(
         "false",
         "False",
         "FALSE",
         "n",
         "N",
         "no",
         "No",
         "NO",
         "null",
         "Null",
         "NULL",
         "on",
         "On",
         "ON",
         "off",
         "Off",
         "OFF",
         "true",
         "True",
         "TRUE",
         "y",
         "Y",
         "yes",
         "Yes",
         "YES"
      )
   );

   public abstract boolean HIOHRIHOHIRCIOOCOHCCHORHROOCIH(String var1);

   public abstract boolean RIIRCCRICHRHCHCRCHIRCOCRCHOHIO(String var1);

   protected boolean CHRCHCICCRHRIROOIROOIOOCHROCCO(String var1) {
      return var1.length() == 0 ? true : this.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1.charAt(0), var1);
   }

   protected boolean OHOICORIHCIHIRCCHHCIRHIIICOOIH(int var1, String var2) {
      switch (var1) {
         case 70:
         case 78:
         case 79:
         case 84:
         case 89:
         case 102:
         case 110:
         case 111:
         case 116:
         case 121:
            return OIHROICRICHCIOOHIROHHCOIICIHHO.contains(var2);
         case 126:
            return true;
         default:
            return false;
      }
   }

   protected boolean RRRRHRHIRCCHRHHICRIHIORCCORRRI(String var1) {
      return var1.length() > 0 ? this.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1.charAt(0), var1) : false;
   }

   protected boolean HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(int var1, String var2) {
      switch (var1) {
         case 43:
         case 45:
         case 46:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 57:
            return true;
         case 44:
         case 47:
         default:
            return false;
      }
   }

   protected boolean OCOHORRIRROOCCCIRHCOCICIOCIIOI(String var1) {
      int var2 = var1.length();

      for (int var3 = 0; var3 < var2; var3++) {
         switch (var1.charAt(var3)) {
            case '#':
               if (var3 > 0) {
                  char var5 = var1.charAt(var3 - 1);
                  if (' ' == var5 || '\t' == var5) {
                     return true;
                  }
               }
               break;
            case ',':
            case '[':
            case ']':
            case '{':
            case '}':
               return true;
            case ':':
               if (var3 < var2 - 1) {
                  char var4 = var1.charAt(var3 + 1);
                  if (' ' == var4 || '\t' == var4) {
                     return true;
                  }
               }
         }
      }

      return false;
   }

   protected boolean OCHIRIRRCOICIOICOORRRRRIRCRIOI(String var1) {
      int var2 = var1.length();

      for (int var3 = 0; var3 < var2; var3++) {
         char var4 = var1.charAt(var3);
         if (var4 < ' ') {
            return true;
         }
      }

      return false;
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      implements Serializable {
      private static final long CIHIOHRICIICHCIOROOOICCHICHRRO = 1L;
      private static final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CHIORIIORIOOHCCCORIIROIOICCOII = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();

      public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HOCHRRROHCIIOROOIHHRHIRCHCORCR() {
         return CHIORIIORIOOHCCCORIIROIOICCOII;
      }

      @Override
      public boolean HIOHRIHOHIRCIOOCOHCCHORHROOCIH(String var1) {
         return this.CHRCHCICCRHRIROOIROOIOOCHROCCO(var1) || this.RRRRHRHIRCCHRHHICRIHIORCCORRRI(var1) || this.OCHIRIRRCOICIOICOORRRRRIRCRIOI(var1);
      }

      @Override
      public boolean RIIRCCRICHRHCHCRCHIRCOCRCHOHIO(String var1) {
         return this.CHRCHCICCRHRIROOIROOIOOCHROCCO(var1) || this.OCOHORRIRROOCCCIRHCOCICIOCIIOI(var1);
      }
   }
}
