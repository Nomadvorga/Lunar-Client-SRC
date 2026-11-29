package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public abstract class RCOORCCHCORROOCRICIICHHOIOROOI<Nectar extends Annotation> {
   protected final Nectar CICORCRIHHIOCHROOIHCCHCHCCHHOH;
   protected com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH OOOCOIHIORHCRCHCCIOOCIIRHCHIOR;
   protected final Method RROHRRCICRHOHIOOOIIOHIORIHROHH;

   public RCOORCCHCORROOCRICIICHHOIOROOI(Nectar var1, com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2, Method var3) {
      this.CICORCRIHHIOCHROOIHCCHCHCCHHOH = (Nectar)var1;
      this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR = var2;
      this.RROHRRCICRHOHIOOOIIOHIORIHROHH = var3;
   }

   public abstract boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1);

   protected boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, String var2, Object... var3) {
      if (var1 == null || com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIRRHOROOCROOOIRCRCOICIIORCOIH(var1).matcher(var2).matches()) {
         try {
            this.RROHRRCICRHOHIOOOIIOHIORIHROHH.invoke(this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI(), var3);
            return true;
         } catch (Exception var5) {
            System.err.println("Failed to apply " + this.getClass().getName() + " to " + var2);
            var5.printStackTrace();
         }
      }

      return false;
   }

   protected <T> T ORHIICHHOORORCHROCCICIIICCRHHI(String var1, String var2, Object... var3) {
      if (var1 == null || com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIRRHOROOCROOOIRCRCOICIIORCOIH(var1).matcher(var2).matches()) {
         try {
            return (T)this.RROHRRCICRHOHIOOOIIOHIORIHROHH.invoke(this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI(), var3);
         } catch (Exception var5) {
            System.err.println("Failed to apply " + this.getClass().getName() + " to " + var2);
            var5.printStackTrace();
         }
      }

      return null;
   }

   @Override
   public String toString() {
      return "@"
         + this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.getClass().getName()
         + "("
         + this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI().getClass().getName()
         + ","
         + this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getName()
         + ")";
   }

   public String getMethodName() {
      return this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getName();
   }
}
