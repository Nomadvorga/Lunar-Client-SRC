package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
final class IRCOHIIOICOHHIRICHIOIICCCIHIRO {
   private IRCOHIIOICOHHIRICHIOIICCCIHIRO() {
   }

   public static <E extends Comparable> int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      List<? extends E> var0,
      E var1,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), var2, var3);
   }

   public static <E, K extends Comparable> int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      List<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super E, K> var1,
      @Nullable K var2,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), var3, var4);
   }

   public static <E, K> int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      List<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super E, K> var1,
      @Nullable K var2,
      Comparator<? super K> var3,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.OROIHROHIRIOOOCCICOOOICHRCOCHI var4,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(RRRROCIICIHHCCOHRCHCCOIHOHCHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1), var2, var3, var4, var5);
   }

   public static <E> int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      List<? extends E> var0,
      @Nullable E var1,
      Comparator<? super E> var2,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3,
      IRCOHIIOICOHHIRICHIOIICCCIHIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var3
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var4
      );
      if (!(var0 instanceof RandomAccess)) {
         var0 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList((Iterable<? extends E>)var0);
      }

      int var5 = 0;
      int var6 = var0.size() - 1;

      while (var5 <= var6) {
         int var7 = var5 + var6 >>> 1;
         int var8 = var2.compare(var1, var0.get(var7));
         if (var8 < 0) {
            var6 = var7 - 1;
         } else {
            if (var8 <= 0) {
               return var5 + var3.resultIndex(var2, var1, var0.subList(var5, var6 + 1), var7 - var5);
            }

            var5 = var7 + 1;
         }
      }

      return var4.resultIndex(var5);
   }

   static enum OROIHROHIRIOOOCCICOOOICHRCOCHI {
      ANY_PRESENT {
         @Override
         <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
            return var4;
         }
      },
      LAST_PRESENT {
         @Override
         <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
            int var5 = var4;
            int var6 = var3.size() - 1;

            while (var5 < var6) {
               int var7 = var5 + var6 + 1 >>> 1;
               int var8 = var1.compare(var3.get(var7), var2);
               if (var8 > 0) {
                  var6 = var7 - 1;
               } else {
                  var5 = var7;
               }
            }

            return var5;
         }
      },
      FIRST_PRESENT {
         @Override
         <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
            int var5 = 0;
            int var6 = var4;

            while (var5 < var6) {
               int var7 = var5 + var6 >>> 1;
               int var8 = var1.compare(var3.get(var7), var2);
               if (var8 < 0) {
                  var5 = var7 + 1;
               } else {
                  var6 = var7;
               }
            }

            return var5;
         }
      },
      FIRST_AFTER {
         @Override
         public <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
            return LAST_PRESENT.resultIndex(var1, var2, var3, var4) + 1;
         }
      },
      LAST_BEFORE {
         @Override
         public <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
            return FIRST_PRESENT.resultIndex(var1, var2, var3, var4) - 1;
         }
      };

      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      abstract <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4);
   }

   static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      NEXT_LOWER {
         @Override
         int resultIndex(int var1) {
            return var1 - 1;
         }
      },
      NEXT_HIGHER {
         @Override
         public int resultIndex(int var1) {
            return var1;
         }
      },
      INVERTED_INSERTION_INDEX {
         @Override
         public int resultIndex(int var1) {
            return ~var1;
         }
      };

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      abstract int resultIndex(int var1);
   }
}
