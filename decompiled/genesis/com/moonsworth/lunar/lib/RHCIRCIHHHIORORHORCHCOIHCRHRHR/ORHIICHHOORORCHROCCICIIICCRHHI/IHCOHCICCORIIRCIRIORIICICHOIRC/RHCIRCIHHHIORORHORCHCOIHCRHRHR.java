package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.HashMap;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements Serializable {
   private static final long RCRCOCCOHOHCRRROIHCRHOOOCHHCRC = 1L;
   protected final HashMap<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI, Class<?>> IHIOHORCORCHHORCRCROOICORCHCHC = new HashMap<>();

   public <T> RHCIRCIHHHIORORHORCHCOIHCRHRHR OHOICORIHCIHIRCCHHCIRHIIICOOIH(Class<T> var1, Class<? extends T> var2) {
      if (var1 == var2) {
         throw new IllegalArgumentException("Cannot add mapping from class to itself");
      } else if (!var1.isAssignableFrom(var2)) {
         throw new IllegalArgumentException(
            "Cannot add mapping from class " + var1.getName() + " to " + var2.getName() + ", as latter is not a subtype of former"
         );
      } else if (!Modifier.isAbstract(var1.getModifiers())) {
         throw new IllegalArgumentException("Cannot add mapping from class " + var1.getName() + " since it is not abstract");
      } else {
         this.IHIOHORCORCHHORCRCROOICORCHCHC
            .put(
               new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1
               ),
               var2
            );
         return this;
      }
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      Class var3 = var2.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
      Class var4 = this.IHIOHORCORCHHORCRCROOICORCHCHC
         .get(
            new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var3
            )
         );
      return var4 == null ? null : var1.RHCCHRCRRCROOROIIHCCCIIHCIIIOH().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var4);
   }

   @Deprecated
   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      return null;
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var2
   ) {
      return null;
   }
}
