package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class CIHCCCICCIHOORHHIIORCHICRIROCI {
   private static final HashSet<String> OOHOCICROCHROCIOCCORHHHHOHHIHO = new HashSet<>();

   @Deprecated
   public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> CRRCORCHIOCRROCCCHRORCOORCCRCI(
      Class<?> var0, String var1
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, var0, var1);
   }

   public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var0, Class<?> var1, String var2
   ) {
      if (OOHOCICROCHROCIOCCORHHHHOHHIHO.contains(var2)) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCHOHHHIOCHHRCRCHIROIHIIHICRRH(var1);
         if (var3 != null) {
            return var3;
         }

         if (var1 == UUID.class) {
            return new OORCIIICCRCICIIOORRCHCROCRHCII();
         }

         if (var1 == StackTraceElement.class) {
            return HORHHICRICRIRORRRICCCOOHOHHIHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var0);
         }

         if (var1 == AtomicBoolean.class) {
            return new OROIHROHIRIOOOCCICOOOICHRCOCHI();
         }

         if (var1 == AtomicInteger.class) {
            return new ORHIICHHOORORCHROCCICIIICCRHHI();
         }

         if (var1 == AtomicLong.class) {
            return new CIHOHRHCCIIHROIICOIICCHCHRHHOH();
         }

         if (var1 == ByteBuffer.class) {
            return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
         }

         if (var1 == Void.class) {
            return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHHRCCCCCCRHOCRHHCOORIHOROORHR;
         }
      }

      return null;
   }

   public static boolean ROOCIRHOHIOCIHIHHHORIIHOCIOROH(Class<?> var0) {
      return OOHOCICROCHROCIOCCORHHHHOHHIHO.contains(var0.getName());
   }

   static {
      Class[] var0 = new Class[]{UUID.class, AtomicBoolean.class, AtomicInteger.class, AtomicLong.class, StackTraceElement.class, ByteBuffer.class, Void.class};

      for (Class var4 : var0) {
         OOHOCICROCHROCIOCCORHHHHOHHIHO.add(var4.getName());
      }

      for (Class var8 : CIORRIHHOHCOOOHRIIRORCORIIOIRH.types()) {
         OOHOCICROCHROCIOCCORHHHHOHHIHO.add(var8.getName());
      }
   }
}
