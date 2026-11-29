package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.reflect.Method;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI
   extends RCOORCCHCORROOCRICIICHHOIOROOI<com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI> {
   public OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      Method var3
   ) {
      super(var1, var2, var3);
   }

   @Override
   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      byte[] var3 = var1.CHRCHOIOIOIHHCCHHRIOOIORHOHIHO(this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getDeclaringClass());
      byte[] var2;
      if (this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getParameterCount() == 1) {
         var2 = this.ORHIICHHOORORCHROCCICIIICCRHHI(null, null, new Object[]{var3});
      } else if (this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getParameterCount() == 2) {
         var2 = this.ORHIICHHOORORCHROCCICIIICCRHHI(null, null, new Object[]{var1.className(), var3});
      } else {
         var2 = this.ORHIICHHOORORCHROCCICIIICCRHHI(null, null, new Object[]{var1.className(), var3, var1.IOIICHOHORHOHCOROOCHCHORHIRIRI()});
      }

      if (var2 != null) {
         var1.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(var2);
         return true;
      } else {
         return false;
      }
   }
}
