package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.io.Flushable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   private static final Logger OICCOCOCOCCHCOOROHIIIHIHOIOHHO = Logger.getLogger(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class.getName());

   private RCIRIOHCCOHCHIHOHIORCIIRCCIIOH() {
   }

   public static void flush(Flushable var0, boolean var1) {
      try {
         var0.flush();
      } catch (IOException var3) {
         if (!var1) {
            throw var3;
         }

         OICCOCOCOCCHCOOROHIIIHIHOIOHHO.log(Level.WARNING, "IOException thrown while flushing Flushable.", (Throwable)var3);
      }
   }

   public static void flushQuietly(Flushable var0) {
      try {
         flush(var0, true);
      } catch (IOException var2) {
         OICCOCOCOCCHCOOROHIIIHIHOIOHHO.log(Level.SEVERE, "IOException should not have been thrown.", (Throwable)var2);
      }
   }
}
