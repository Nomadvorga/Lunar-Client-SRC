package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends RCOORCCHCORROOCRICIICHHOIOROOI {
   protected final Class<?> RCRIIRHRHOHCCCIOIHHCHHRRCOOHOI;
   protected final String CICCICHIOIIHCOCOCIICHCHOOOHOCH;
   protected final Collection<Object> OHCIRHCHCOROIOOCHIRIOOCHOHHHIH;
   protected transient String CRRIRCOHCRROOOIIHOCIHIORCRCRCI;
   private static final int RICHCOIHIRRRICOCRCRHORRCCHHHOI = 1000;

   protected RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, String var2, RORCHCRHRCIRHCHROIRCOCCICRHOIR var3, Class<?> var4, String var5, Collection<Object> var6
   ) {
      super(var1, var2, var3);
      this.RCRIIRHRHOHCCCIOIHHCHHRRCOOHOI = var4;
      this.CICCICHIOIIHCOCOCIICHCHOOOHOCH = var5;
      this.OHCIRHCHCOROIOOCHIRIOOCHOHHHIH = var6;
   }

   @Deprecated
   protected RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(String var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR var2, Class<?> var3, String var4, Collection<Object> var5) {
      this(null, var1, var2, var3, var4, var5);
   }

   @Override
   public String IIHRIHCOCOCIOCOIOCRHRRROICRCRC() {
      String var1 = this.CRRIRCOHCRROOOIIHOCIHIORCRCRCI;
      if (var1 == null && this.OHCIRHCHCOROIOOCHIRIOOCHOHHHIH != null) {
         StringBuilder var2 = new StringBuilder(100);
         int var3 = this.OHCIRHCHCOROIOOCHIRIOOCHOHHHIH.size();
         if (var3 == 1) {
            var2.append(" (one known property: \"");
            var2.append(String.valueOf(this.OHCIRHCHCOROIOOCHIRIOOCHOHHHIH.iterator().next()));
            var2.append('"');
         } else {
            var2.append(" (").append(var3).append(" known properties: ");
            Iterator var4 = this.OHCIRHCHCOROIOOCHIRIOOCHOHHHIH.iterator();

            while (var4.hasNext()) {
               var2.append('"');
               var2.append(String.valueOf(var4.next()));
               var2.append('"');
               if (var2.length() > 1000) {
                  var2.append(" [truncated]");
                  break;
               }

               if (var4.hasNext()) {
                  var2.append(", ");
               }
            }
         }

         var2.append("])");
         this.CRRIRCOHCRROOOIIHOCIHIORCRCRCI = var1 = var2.toString();
      }

      return var1;
   }

   public Class<?> IICHOOCHCCHHIHIRHOHHOHRRHIRHRC() {
      return this.RCRIIRHRHOHCCCIOIHHCHHRRCOOHOI;
   }

   public String RORHIIIOCHIIHHCOCORCRCCCHOCIRO() {
      return this.CICCICHIOIIHCOCOCIICHCHOOOHOCH;
   }

   public Collection<Object> OCHCOHHOIOOHHCHHIHICICICIIRIHR() {
      return this.OHCIRHCHCOROIOOCHIRIOOCHOHHHIH == null ? null : Collections.unmodifiableCollection(this.OHCIRHCHCOROIOOCHIRIOOCHOHHHIH);
   }
}
