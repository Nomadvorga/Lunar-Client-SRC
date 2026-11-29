package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

public final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private static final int RHHORCRIIHOIRHRRRRCCIOIHORRHCH = Math.max(32, Runtime.getRuntime().availableProcessors() * 4);
   private static final int ROCCCROHICORRIOCORRIHOOROOHOCC = 4194304;
   private static final ConcurrentLinkedQueue<Inflater> RIRCCRHIICICHORROORCCOOIHOORHR = new ConcurrentLinkedQueue<>();
   private static final AtomicInteger OIHHORIOOIRIHIIOIOOCHRHCHCOROI = new AtomicInteger();

   private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   static Inflater CORHRHCHCRIOCRIHHORRIRHCOHRRHC() {
      Inflater var0 = RIRCCRHIICICHORROORCCOOIHOORHR.poll();
      if (var0 != null) {
         OIHHORIOOIRIHIIOIOOCHRHCHCOROI.decrementAndGet();
         return var0;
      } else {
         return new Inflater(true);
      }
   }

   static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Inflater var0) {
      var0.reset();
      if (OIHHORIOOIRIHIIOIOOCHRHCHCOROI.incrementAndGet() <= RHHORCRIIHOIRHRRRRCCIOIHORRHCH) {
         RIRCCRHIICICHORROORCCOOIHOORHR.offer(var0);
      } else {
         OIHHORIOOIRIHIIOIOOCHRHCHCOROI.decrementAndGet();
         var0.end();
      }
   }

   public static InputStream RHCIRCIHHHIORORHORCHCOIHCRHRHR(byte[] var0, long var1, long var3, long var5) {
      if (var5 >= 0L && var5 <= 4194304L) {
         Inflater var7 = CORHRHCHCRIOCRIHHORRIRHCOHRRHC();

         try {
            var7.setInput(var0, (int)var1, (int)var3);
            byte[] var8 = new byte[(int)var5];
            int var18 = 0;

            int var10;
            do {
               var10 = var7.inflate(var8, var18, var8.length - var18);
               var18 += var10;
               if (var7.finished()) {
                  return new ByteArrayInputStream(var8, 0, var18);
               }

               if (var18 == var8.length) {
                  byte[] var19 = new byte[1];
                  if (var7.inflate(var19) != 0 || !var7.finished()) {
                     return null;
                  }

                  return new ByteArrayInputStream(var8);
               }
            } while (var10 != 0);

            return null;
         } catch (DataFormatException var16) {
            return null;
         } finally {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7);
         }
      } else {
         return null;
      }
   }

   public static InputStream CRROROCORRCIRRHIIORHICIRIHICIH(InputStream var0, int var1) {
      return new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, CORHRHCHCRIOCRIHHORRIRHCOHRRHC(), var1);
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends InflaterInputStream {
      private boolean OOCOICHROORCCRIRHOCHHHRCHCHHHC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(InputStream var1, Inflater var2, int var3) {
         super(var1, var2, var3);
      }

      @Override
      public void close() {
         try {
            super.close();
         } finally {
            if (!this.OOCOICHROORCCRIRHOCHHHRCHCHHHC) {
               this.OOCOICHROORCCRIRHOCHHHRCHCHHHC = true;
               OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.inf);
            }
         }
      }
   }
}
