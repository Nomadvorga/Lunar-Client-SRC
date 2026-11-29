package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.io.Serializable;

public abstract class OORCIIICCRCICIIOORRCHCROCRHCII<T> implements Serializable {
   public abstract Class<?> ROOIROOHRHOORRCHOIHRICRICCRRIO();

   public abstract boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(OORCIIICCRCICIIOORRCHCROCRHCII<?> var1);

   public boolean RCRRICHHROIOIHCOHCIOCOIOHOORRH() {
      return false;
   }

   public boolean RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(String var1, Object var2) {
      return false;
   }

   public abstract OORCIIICCRCICIIOORRCHCROCRHCII<T> CIHOCRHIICRCOCHOOCHIIIICCHOHHC(Class<?> var1);

   public abstract OORCIIICCRCICIIOORRCHCROCRHCII<T> CCHHRCIHCOHRRRRHCHRCCCROHICHIR(Object var1);

   public abstract OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR HIHRHICCIIOCRRHOCIICOIHHRRCIRR(Object var1);

   public abstract T CCRICORORHHCICOOOHOHCIORIOORHR(Object var1);

   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
      private static final long IRRRIIRCCOIOHROIHRRROROCCOIOCO = 1L;
      public final Class<?> ORHIHICOCCCORHHHRICCHHHORCRHHR;
      public final Class<?> CRRCHIHROCRRCHIORRROHROCOICIOI;
      public final Object CHRIRRHHHHCCCRHRIRCICCHRHORRRC;
      private final int IHIIORRIOIHHIHRHHIHORCOCOHOCII;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var1, Class<?> var2, Object var3) {
         if (var3 == null) {
            throw new IllegalArgumentException("Can not construct IdKey for null key");
         } else {
            this.ORHIHICOCCCORHHHRICCHHHORCRHHR = var1;
            this.CRRCHIHROCRRCHIORRROHROCOICIOI = var2;
            this.CHRIRRHHHHCCCRHRIRCICCHRHORRRC = var3;
            int var4 = var3.hashCode() + var1.getName().hashCode();
            if (var2 != null) {
               var4 ^= var2.getName().hashCode();
            }

            this.IHIIORRIOIHHIHRHHIHORCOCOHOCII = var4;
         }
      }

      @Override
      public int hashCode() {
         return this.IHIIORRIOIHHIHRHHIHORCOCOHOCII;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (var1.getClass() != this.getClass()) {
            return false;
         } else {
            OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return var2.CHRIRRHHHHCCCRHRIRCICCHRHORRRC.equals(this.CHRIRRHHHHCCCRHRIRCICCHRHORRRC)
               && var2.ORHIHICOCCCORHHHRICCHHHORCRHHR == this.ORHIHICOCCCORHHHRICCHHHORCRHHR
               && var2.CRRCHIHROCRRCHIORRROHROCOICIOI == this.CRRCHIHROCRRCHIORRROHROCOICIOI;
         }
      }

      @Override
      public String toString() {
         return String.format(
            "[ObjectId: key=%s, type=%s, scope=%s]",
            this.CHRIRRHHHHCCCRHRIRCICCHRHORRRC,
            this.ORHIHICOCCCORHHHRICCHHHORCRHHR == null ? "NONE" : this.ORHIHICOCCCORHHHRICCHHHORCRHHR.getName(),
            this.CRRCHIHROCRRCHIORRROHROCOICIOI == null ? "NONE" : this.CRRCHIHROCRRCHIORRROHROCOICIOI.getName()
         );
      }
   }
}
