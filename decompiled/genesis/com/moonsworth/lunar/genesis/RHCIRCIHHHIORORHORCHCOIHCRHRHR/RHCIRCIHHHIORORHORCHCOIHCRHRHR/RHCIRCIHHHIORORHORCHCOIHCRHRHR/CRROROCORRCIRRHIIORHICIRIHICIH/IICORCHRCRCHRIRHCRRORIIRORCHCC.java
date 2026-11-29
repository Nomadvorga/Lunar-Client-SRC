package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.io.Reader;
import java.util.Iterator;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
class IICORCHRCRCHRIRHCRRORIIRORCHCC extends Reader {
   private final Iterator<? extends RORCHCRHRCIRHCHROIRCOCCICRHOIR> HCICOCHRHIHHRHRCIIRICORHOHCRII;
   @Nullable
   private Reader current;

   IICORCHRCRCHRIRHCRRORIIRORCHCC(Iterator<? extends RORCHCRHRCIRHCHROIRCOCCICRHOIR> var1) {
      this.HCICOCHRHIHHRHRCIIRICORHOHCRII = var1;
      this.advance();
   }

   private void advance() {
      this.close();
      if (this.HCICOCHRHIHHRHRCIIRICORHOHCRII.hasNext()) {
         this.current = this.HCICOCHRHIHHRHRCIIRICORHOHCRII.next().openStream();
      }
   }

   @Override
   public int read(@Nullable char[] var1, int var2, int var3) {
      if (this.current == null) {
         return -1;
      } else {
         int var4 = this.current.read(var1, var2, var3);
         if (var4 == -1) {
            this.advance();
            return this.read(var1, var2, var3);
         } else {
            return var4;
         }
      }
   }

   @Override
   public long skip(long var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 >= 0L, "n is negative"
      );
      if (var1 > 0L) {
         while (this.current != null) {
            long var3 = this.current.skip(var1);
            if (var3 > 0L) {
               return var3;
            }

            this.advance();
         }
      }

      return 0L;
   }

   @Override
   public boolean ready() {
      return this.current != null && this.current.ready();
   }

   @Override
   public void close() {
      if (this.current != null) {
         try {
            this.current.close();
         } finally {
            this.current = null;
         }
      }
   }
}
