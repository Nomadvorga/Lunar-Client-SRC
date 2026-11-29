package com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private final Map<String, OROIHROHIRIOOOCCICOOOICHRCOCHI> ICOIIOCRHHHICCIHCOCRHIHCICIOCO;
   private final com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI RCCROHOCRROIORIROIOCCCOROHOHII;
   private final CCCRIROROCORHRRIIOCIOHRCROIOHH OIHROROOIOOHOIRCCIROHHIOCCRHOH;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      this.RCCROHOCRROIORIROIOCCCOROHOHII = var2;
      this.OIHROROOIOOHOIRCCIROHHIOCCRHOH = var1;
      this.ICOIIOCRHHHICCIHCOCRHIHCICIOCO = new ConcurrentHashMap<>();
   }

   @Override
   public OROIHROHIRIOOOCCICOOOICHRCOCHI provide(String var1) {
      if (var1 == null) {
         return null;
      } else if (var1.equals("java/lang/Object")) {
         return OROIHROHIRIOOOCCICOOOICHRCOCHI.RHIIROIOIRHIHIIIOCHHICCOORCCCC;
      } else {
         OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = this.ICOIIOCRHHHICCIHCOCRHIHCICIOCO.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            if (var1.startsWith("java.") || var1.startsWith("java/")) {
               try {
                  Class var26 = Class.forName(var1.replace("/", "."), false, this.getClass().getClassLoader());
                  OROIHROHIRIOOOCCICOOOICHRCOCHI var28 = var26.getSuperclass() == null ? null : this.provide(var26.getSuperclass().getName().replace(".", "/"));
                  List var29 = Arrays.stream(var26.getInterfaces()).map(var1x -> this.provide(var1x.getName().replace(".", "/"))).toList();
                  var2 = new OROIHROHIRIOOOCCICOOOICHRCOCHI(var1.replace(".", "/"), var28, var29);
                  this.ICOIIOCRHHHICCIHCOCRHIHCICIOCO.put(var1.replace(".", "/"), var2);
                  return var2;
               } catch (ClassNotFoundException var23) {
                  var23.printStackTrace();
               }
            }

            OCHHHRRCORHOOIICIROCOCIORICCOH var3 = this.RCCROHOCRROIORIROIOCCCOROHOHII.OCHIRIOROIORCIIRICCICORCRRRORR();
            String var4 = var1.replace('.', '/') + ".class";
            Set var5 = this.OIHROROOIOOHOIRCCIROHHIOCCRHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var3, var1);
            String var6 = this.OIHROROOIOOHOIRCCIROHHIOCCRHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(var3, var1);

            try {
               for (String var8 : var5) {
                  var4 = var8.replace('.', '/') + ".class";
                  InputStream var9 = this.RCCROHOCRROIORIROIOCCCOROHOHII.getResourceAsStream(var4);
                  if (var9 != null) {
                     OROIHROHIRIOOOCCICOOOICHRCOCHI var16;
                     try {
                        ClassReader var10 = new ClassReader(var9);
                        ClassNode var11 = new ClassNode();
                        var10.accept(var11, 7);
                        var9.close();
                        String var12 = var11.superName;
                        String var13 = null;
                        if (var12 != null) {
                           var13 = this.OIHROROOIOOHOIRCCIROHHIOCCRHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(var3, var12);
                        }

                        OROIHROHIRIOOOCCICOOOICHRCOCHI var14 = this.provide(var13);
                        List var15 = var11.interfaces
                           .stream()
                           .map(var2x -> this.OIHROROOIOOHOIRCCIROHHIOCCRHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(var3, var2x))
                           .map(this::provide)
                           .filter(Objects::nonNull)
                           .toList();
                        var2 = new OROIHROHIRIOOOCCICOOOICHRCOCHI(var6, var14, var15);
                        this.ICOIIOCRHHHICCIHCOCRHIHCICIOCO.put(var6, var2);
                        var16 = var2;
                     } finally {
                        var9.close();
                     }

                     return var16;
                  }
               }
            } catch (Exception var22) {
            }

            return null;
         }
      }
   }
}
