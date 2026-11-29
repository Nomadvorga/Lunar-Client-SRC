package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC;
import java.lang.reflect.Method;

public final class CRRCORCHIOCRROCCCHRORCOORCCRCI extends RCOORCCHCORROOCRICIICHHOIOROOI<IHCOHCICCORIIRCIRIORIICICHOIRC> {
   public CRRCORCHIOCRROCCCHRORCOORCCRCI(IHCOHCICCORIIRCIRIORIICICHOIRC var1, com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2, Method var3) {
      super(var1, var2, var3);
   }

   @Override
   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      throw new IllegalStateException("Tried to handle resource as class, shouldn't happen.");
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.value(), var1.RRRIHRCOCIRIICOHHOIOROIRHOCRCO(), var1);
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1, String var2, com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      if (var3 != null
         && this.RROHRRCICRHOHIOOOIIOHIORIHROHH != null
         && com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIRRHOROOCROOOIRCRCOICIIORCOIH(var1).matcher(var2).matches()) {
         try {
            this.RROHRRCICRHOHIOOOIIOHIORIHROHH.invoke(this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI(), var3);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }
   }
}
