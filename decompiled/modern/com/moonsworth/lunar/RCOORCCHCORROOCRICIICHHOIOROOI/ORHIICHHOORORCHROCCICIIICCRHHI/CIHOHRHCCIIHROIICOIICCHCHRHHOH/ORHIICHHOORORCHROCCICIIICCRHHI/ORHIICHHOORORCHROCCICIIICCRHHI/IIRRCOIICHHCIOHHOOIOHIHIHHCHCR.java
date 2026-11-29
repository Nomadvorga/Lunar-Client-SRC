package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public final class IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   private static final String RIRIRHIROHCRCHCHHRHIOOCRRIRCHR = "net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry";
   private static final String CHHRRCHCRROOIIRRCHOHOOHIHHOIRI = "net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement";
   private static final Map<String, String> HRORRORICROHIHCCRIRHHCCHOOHCIH = Map.of("xaerominimap", "xaerohud:hud", "xaerominimapfair", "xaerohud:hud");
   private static final List<Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH>> IORHOCOCHOORIRCRHHCHCOIIOCOROC = new ArrayList<>();
   private static boolean OCRIHHICCOORHHRHIHOOHIOIICRIHC;

   private IIRRCOIICHHCIOHHOOIOHIHIHHCHCR() {
   }

   static void install() {
      if (!OCRIHHICCOORHHRHIHOOHIOIICRIHC) {
         OCRIHHICCOORHHRHIHOOHIOIICRIHC = true;
         LinkedHashSet var0 = new LinkedHashSet();
         HRORRORICROHIHCCRIRHHCCHOOHCIH.forEach((var1x, var2x) -> {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHCRIRHIIROOROIORCORIIOIHOIRIH(var1x)) {
               var0.add(var2x);
            }
         });
         if (!var0.isEmpty()) {
            try {
               Class var1 = Class.forName("net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement");
               Method var2 = null;

               for (Method var6 : Class.forName("net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry").getMethods()) {
                  if (var6.getName().equals("replaceElement") && var6.getParameterCount() == 2) {
                     var2 = var6;
                  }
               }

               if (var2 == null) {
                  return;
               }

               for (String var10 : var0) {
                  Function var11 = var1x -> CRRCORCHIOCRROCCCHRORCOORCCRCI(var1, var1x);

                  try {
                     String[] var12 = var10.split(":", 2);
                     var2.invoke(null, RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI(var12[0], var12[1]), var11);
                  } catch (InvocationTargetException var7) {
                     com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.warn(
                        "Failed to leave hud element " + var10 + " out of the hud cache", var7.getCause()
                     );
                  }
               }
            } catch (ReflectiveOperationException var8) {
               com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.warn(
                  "Failed to find Fabric's hud element registry", var8
               );
            }
         }
      }
   }

   private static Object CRRCORCHIOCRROCCCHRORCOORCCRCI(Class<?> var0, Object var1) {
      return Proxy.newProxyInstance(var0.getClassLoader(), new Class[]{var0}, (var1x, var2, var3) -> {
         if (var2.getDeclaringClass() == Object.class) {
            String var6 = var2.getName();

            return switch (var6) {
               case "equals" -> var1x == var3[0];
               case "hashCode" -> System.identityHashCode(var1x);
               default -> "UncachedHudElement[" + var1 + "]";
            };
         } else if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
            Object var4 = var3[1];
            IORHOCOCHOORIRCRHHCHCOIIOCOROC.add(var3x -> invoke(var2, var1, var3x, var4));
            return null;
         } else {
            return invoke(var2, var1, var3);
         }
      });
   }

   private static Object invoke(Method var0, Object var1, Object... var2) {
      try {
         return var0.invoke(var1, var2);
      } catch (InvocationTargetException var6) {
         if (var6.getCause() instanceof RuntimeException var8) {
            throw var8;
         } else if (var6.getCause() instanceof Error var4) {
            throw var4;
         } else {
            throw new RuntimeException(var6.getCause());
         }
      } catch (IllegalAccessException var7) {
         throw new RuntimeException(var7);
      }
   }

   static void clear() {
      IORHOCOCHOORIRCRHHCHCOIIOCOROC.clear();
   }

   static void CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var0
   ) {
      for (Consumer var2 : IORHOCOCHOORIRCRHHCHCOIIOCOROC) {
         var2.accept(var0);
      }
   }
}
