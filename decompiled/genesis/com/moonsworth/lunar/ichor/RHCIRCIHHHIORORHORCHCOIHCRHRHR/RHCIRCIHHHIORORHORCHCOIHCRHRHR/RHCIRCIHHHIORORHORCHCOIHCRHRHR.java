package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.reflect.Method;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends RCOORCCHCORROOCRICIICHHOIOROOI<com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> {
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      Method var3
   ) {
      super(var1, var2, var3);
   }

   @Override
   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      ClassNode var2 = var1.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getDeclaringClass());
      boolean var3 = false;

      for (AnnotationNode var5 : var2.visibleAnnotations) {
         var3 |= this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.value(), var5.desc, new Object[]{var2, var5});
      }

      return var3;
   }
}
