package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;
import java.lang.reflect.Method;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH extends RCOORCCHCORROOCRICIICHHOIOROOI<CRROROCORRCIRRHIIORHICIRIHICIH> {
   public CCCRIROROCORHRRIIOCIOHRCROIOHH(CRROROCORRCIRRHIIORHICIRIHICIH var1, com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2, Method var3) {
      super(var1, var2, var3);
   }

   @Override
   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      ClassNode var2 = var1.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getDeclaringClass());
      boolean var3 = false;

      for (MethodNode var5 : var2.methods) {
         var3 |= this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.value(), var5.name, new Object[]{var2, var5});
      }

      return var3;
   }
}
