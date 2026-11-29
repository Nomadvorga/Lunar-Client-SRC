package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.reflect.Method;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   extends RCOORCCHCORROOCRICIICHHOIOROOI<com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> {
   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      Method var3
   ) {
      super(var1, var2, var3);
   }

   @Override
   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      ClassNode var2 = var1.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getDeclaringClass());
      boolean var3 = false;

      for (FieldNode var5 : var2.fields) {
         var3 |= this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.value(), var5.name, new Object[]{var2, var5});
      }

      return var3;
   }
}
