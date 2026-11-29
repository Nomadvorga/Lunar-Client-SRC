package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

class IICORCHRCRCHRIRHCRRORIIRORCHCC<K, V> extends RROHRHCCHOHRRRCIOHHIICIRHRICCC<K, V> {
   @Nullable
   private transient volatile IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> COORIIIICCCCHHIIHHHIOCRHICRHHO;
   @Nullable
   private transient volatile IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> HIRHOOHIHCRIIHRIROIIRHCROIRRIR;

   IICORCHRCRCHRIRHCRRORIIRORCHCC(Map<K, V> var1) {
      super(var1);
   }

   @Override
   public V get(@Nullable Object var1) {
      Object var2 = this.getIfCached(var1);
      if (var2 != null) {
         return (V)var2;
      } else {
         var2 = this.HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(var1);
         if (var2 != null) {
            this.addToCache((K)var1, (V)var2);
         }

         return (V)var2;
      }
   }

   @Override
   protected V getIfCached(@Nullable Object var1) {
      Object var2 = super.getIfCached(var1);
      if (var2 != null) {
         return (V)var2;
      } else {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = this.COORIIIICCCCHHIIHHHIOCRHICRHHO;
         if (var3 != null && var3.HRRRRICCRHORHCHOCOIROCOHCRRROI == var1) {
            return var3.OHRHORRRIRIORCIRRCHORHCCCIHIRH;
         } else {
            var3 = this.HIRHOOHIHCRIIHRIROIIRHCROIRRIR;
            if (var3 != null && var3.HRRRRICCRHORHCHOCOIROCOHCRRROI == var1) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3);
               return var3.OHRHORRRIRIORCIRRCHORHCCCIHIRH;
            } else {
               return null;
            }
         }
      }
   }

   @Override
   protected void clearCache() {
      super.clearCache();
      this.COORIIIICCCCHHIIHHHIOCRHICRHHO = null;
      this.HIRHOOHIHCRIIHRIROIIRHCROIRRIR = null;
   }

   private void addToCache(K var1, V var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(new IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>((K)var1, (V)var2));
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> var1) {
      this.HIRHOOHIHCRIIHRIROIIRHCROIRRIR = this.COORIIIICCCCHHIIHHHIOCRHICRHHO;
      this.COORIIIICCCCHHIIHHHIOCRHICRHHO = var1;
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
      final K HRRRRICCRHORHCHOCOIROCOHCRRROI;
      final V OHRHORRRIRIORCIRRCHORHCCCIHIRH;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(K var1, V var2) {
         this.HRRRRICCRHORHCHOCOIROCOHCRRROI = (K)var1;
         this.OHRHORRRIRIORCIRRCHORHCCCIHIRH = (V)var2;
      }
   }
}
