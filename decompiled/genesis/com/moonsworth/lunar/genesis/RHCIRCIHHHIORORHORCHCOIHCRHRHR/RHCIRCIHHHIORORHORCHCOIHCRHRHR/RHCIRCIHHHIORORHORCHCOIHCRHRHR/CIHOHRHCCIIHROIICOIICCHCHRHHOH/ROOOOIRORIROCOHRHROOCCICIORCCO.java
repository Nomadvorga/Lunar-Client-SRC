package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.ObjIntConsumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class ROOOOIRORIROCOHRHROOCCICIORCCO<E> extends OOIOHIROHHHOCIRHHIIIRROOOCHOCR<E> implements Serializable {
   private final transient ROOOOIRORIROCOHRHROOCCICIORCCO.ORHIICHHOORORCHROCCICIIICCRHHI<ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>> CCOCHRIROIIOCRHIRHCIHIOHCIRHHH;
   private final transient ICRCIICHCHRORCHIHHCRCCICRIIOII<E> IRCORORHIIOCRICCRHHRHHOIOCCIRC;
   private final transient ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> HRRHCHIRRRCIRCHCHCCHIIROCOCROH;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final long OIRHIHCHCCOORHIIICOOHOCCHHIHHC = 1L;

   public static <E extends Comparable> ROOOOIRORIROCOHRHROOCCICIORCCO<E> IIOIHIRHRRRHHHROOIHCOICICROCHH() {
      return new ROOOOIRORIROCOHRHROOCCICIORCCO<>(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI());
   }

   public static <E> ROOOOIRORIROCOHRHROOCCICIORCCO<E> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(@Nullable Comparator<? super E> var0) {
      return var0 == null
         ? new ROOOOIRORIROCOHRHROOCCICIORCCO<>(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI())
         : new ROOOOIRORIROCOHRHROOCCICIORCCO<>(var0);
   }

   public static <E extends Comparable> ROOOOIRORIROCOHRHROOCCICIORCCO<E> RIOIRIHCHROIIIOOROCHIHCCHIHIIC(Iterable<? extends E> var0) {
      ROOOOIRORIROCOHRHROOCCICIORCCO var1 = IIOIHIRHRRRHHHROOIHCOICICROCHH();
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var1, var0);
      return var1;
   }

   ROOOOIRORIROCOHRHROOCCICIORCCO(
      ROOOOIRORIROCOHRHROOCCICIORCCO.ORHIICHHOORORCHROCCICIIICCRHHI<ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>> var1,
      ICRCIICHCHRORCHIHHCRCCICRIIOII<E> var2,
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> var3
   ) {
      super(var2.comparator());
      this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH = var1;
      this.IRCORORHIIOCRICCRHHRHHOIOCCIRC = var2;
      this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH = var3;
   }

   ROOOOIRORIROCOHRHROOCCICIORCCO(Comparator<? super E> var1) {
      super(var1);
      this.IRCORORHIIOCRICCRHHRHHOIOCCIRC = ICRCIICHCHRORCHIHHCRCCICRIIOII.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
      this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH = new ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(null, 1);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH, this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH);
      this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH = new ROOOOIRORIROCOHRHROOCCICIORCCO.ORHIICHHOORORCHROCCICIIICCRHHI<>();
   }

   private long RHCIRCIHHHIORORHORCHCOIHCRHRHR(ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
      long var3 = var1.treeAggregate(var2);
      if (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.hasLowerBound()) {
         var3 -= this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      }

      if (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.hasUpperBound()) {
         var3 -= this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2);
      }

      return var3;
   }

   private long RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, @Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> var2
   ) {
      if (var2 == null) {
         return 0L;
      } else {
         int var3 = this.comparator().compare(this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.getLowerEndpoint(), var2.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var3 < 0) {
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2.ICCCIOHHROIOIIHIIRICOCIHHHOOOC);
         } else if (var3 == 0) {
            switch (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.OROORRIOIIHOIHRCCRIRORCORRCHHI()) {
               case OPEN:
                  return (long)var1.nodeAggregate(var2) + var1.treeAggregate(var2.ICCCIOHHROIOIIHIIRICOCIHHHOOOC);
               case CLOSED:
                  return var1.treeAggregate(var2.ICCCIOHHROIOIIHIIRICOCIHHHOOOC);
               default:
                  throw new AssertionError();
            }
         } else {
            return var1.treeAggregate(var2.ICCCIOHHROIOIIHIIRICOCIHHHOOOC)
               + (long)var1.nodeAggregate(var2)
               + this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2.OIHORCHHHICOCHIOCHCHHCCOOICCII);
         }
      }
   }

   private long OROIHROHIRIOOOCCICOOOICHRCOCHI(
      ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, @Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> var2
   ) {
      if (var2 == null) {
         return 0L;
      } else {
         int var3 = this.comparator().compare(this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.getUpperEndpoint(), var2.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var3 > 0) {
            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2.OIHORCHHHICOCHIOCHCHHCCOOICCII);
         } else if (var3 == 0) {
            switch (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.OHHOHOOHCCIOCORIIROCIRRCIROOIH()) {
               case OPEN:
                  return (long)var1.nodeAggregate(var2) + var1.treeAggregate(var2.OIHORCHHHICOCHIOCHCHHCCOOICCII);
               case CLOSED:
                  return var1.treeAggregate(var2.OIHORCHHHICOCHIOCHCHHCCOOICCII);
               default:
                  throw new AssertionError();
            }
         } else {
            return var1.treeAggregate(var2.OIHORCHHHICOCHIOCHCHHCCOOICCII)
               + (long)var1.nodeAggregate(var2)
               + this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2.ICCCIOHHROIOIIHIIRICOCIHHHOOOC);
         }
      }
   }

   @Override
   public int size() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SIZE)
      );
   }

   @Override
   int distinctElements() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DISTINCT)
      );
   }

   static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var0) {
      return var0 == null ? 0 : var0.distinctElements;
   }

   @Override
   public int count(@Nullable Object var1) {
      try {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
         return this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.contains((E)var1) && var3 != null ? var3.count(this.comparator(), var1) : 0;
      } catch (NullPointerException | ClassCastException var4) {
         return 0;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int add(@Nullable E var1, int var2) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "occurrences");
      if (var2 == 0) {
         return this.count(var1);
      } else {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.contains((E)var1)
         );
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
         if (var3 == null) {
            this.comparator().compare(var1, var1);
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = new ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var1, var2);
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH, var6, this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH);
            this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.checkAndSet(var3, var6);
            return 0;
         } else {
            int[] var4 = new int[1];
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.comparator(), var1, var2, var4);
            this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.checkAndSet(var3, var5);
            return var4[0];
         }
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int remove(@Nullable Object var1, int var2) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "occurrences");
      if (var2 == 0) {
         return this.count(var1);
      } else {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
         int[] var4 = new int[1];

         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var5;
         try {
            if (!this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.contains((E)var1) || var3 == null) {
               return 0;
            }

            var5 = var3.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.comparator(), var1, var2, var4);
         } catch (NullPointerException | ClassCastException var7) {
            return 0;
         }

         this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.checkAndSet(var3, var5);
         return var4[0];
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int setCount(@Nullable E var1, int var2) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "count");
      if (!this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.contains((E)var1)) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 == 0
         );
         return 0;
      } else {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
         if (var3 == null) {
            if (var2 > 0) {
               this.add((E)var1, var2);
            }

            return 0;
         } else {
            int[] var4 = new int[1];
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = var3.ORHIICHHOORORCHROCCICIIICCRHHI(this.comparator(), var1, var2, var4);
            this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.checkAndSet(var3, var5);
            return var4[0];
         }
      }
   }

   @CanIgnoreReturnValue
   @Override
   public boolean setCount(@Nullable E var1, int var2, int var3) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var3, "newCount");
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "oldCount");
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.contains((E)var1)
      );
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
      if (var4 == null) {
         if (var2 == 0) {
            if (var3 > 0) {
               this.add((E)var1, var3);
            }

            return true;
         } else {
            return false;
         }
      } else {
         int[] var5 = new int[1];
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.comparator(), var1, var2, var3, var5);
         this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.checkAndSet(var4, var6);
         return var5[0] == var2;
      }
   }

   @Override
   public void clear() {
      if (!this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.hasLowerBound() && !this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.hasUpperBound()) {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH.CHRHOCCCICCCORRHOROOCHRCCHHRRR;

         while (var1 != this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var1.CHRHOCCCICCCORRHOROOCHRCCHHRRR;
            var1.elemCount = 0;
            var1.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = null;
            var1.OIHORCHHHICOCHIOCHCHHCCOOICCII = null;
            var1.OHHIHOCHIIHCCIRIROORICOHRRORCO = null;
            var1.CHRHOCCCICCCORRHOROOCHRCCHHRRR = null;
            var1 = var2;
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH, this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH);
         this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.clear();
      } else {
         CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(this.entryIterator());
      }
   }

   private CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      final ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> var1
   ) {
      return new ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>() {
         @Override
         public E getElement() {
            return (E)var1.getElement();
         }

         @Override
         public int getCount() {
            int var1x = var1.getCount();
            return var1x == 0 ? ROOOOIRORIROCOHRHROOCCICIORCCO.this.count(this.getElement()) : var1x;
         }
      };
   }

   @Nullable
   private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> OCROCHRCCOROIRCIHIOHCOORCIIRCI() {
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
      if (var1 == null) {
         return null;
      } else {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var2;
         if (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.hasLowerBound()) {
            Object var3 = this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.getLowerEndpoint();
            var2 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get().RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.comparator(), (E)var3);
            if (var2 == null) {
               return null;
            }

            if (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.OROORRIOIIHOIHRCCRIRORCORRCHHI() == CIICOCHROOOORCCICIOIOHIOCCROHR.OPEN
               && this.comparator().compare(var3, var2.getElement()) == 0) {
               var2 = var2.CHRHOCCCICCCORRHOROOCHRCCHHRRR;
            }
         } else {
            var2 = this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH.CHRHOCCCICCCORRHOROOCHRCCHHRRR;
         }

         return var2 != this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH && this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.contains((E)var2.getElement()) ? var2 : null;
      }
   }

   @Nullable
   private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> IRROIHOIICHOHCIRHIROHOHHCCORCR() {
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get();
      if (var1 == null) {
         return null;
      } else {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var2;
         if (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.hasUpperBound()) {
            Object var3 = this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.getUpperEndpoint();
            var2 = this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH.get().OROIHROHIRIOOOCCICOOOICHRCOCHI(this.comparator(), (E)var3);
            if (var2 == null) {
               return null;
            }

            if (this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.OHHOHOOHCCIOCORIIROCIRRCIROOIH() == CIICOCHROOOORCCICIOIOHIOCCROHR.OPEN
               && this.comparator().compare(var3, var2.getElement()) == 0) {
               var2 = var2.OHHIHOCHIIHCCIRIROORICOHRRORCO;
            }
         } else {
            var2 = this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH.OHHIHOCHIIHCCIRIROORICOHRRORCO;
         }

         return var2 != this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH && this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.contains((E)var2.getElement()) ? var2 : null;
      }
   }

   @Override
   Iterator<E> elementIterator() {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.elementIterator(this.entryIterator());
   }

   @Override
   Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
      return new Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>() {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> IHROIRRCIRCRRORORIHRORORCRCHCI = ROOOOIRORIROCOHRHROOCCICIORCCO.this.OCROCHRCCOROIRCIHIOHCOORCIIRCI();
         @Nullable
         CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CCRHHHHHCHICICOIIIRCIIHOIRHOOH;

         @Override
         public boolean hasNext() {
            if (this.IHROIRRCIRCRRORORIHRORORCRCHCI == null) {
               return false;
            } else if (ROOOOIRORIROCOHRHROOCCICIORCCO.this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.tooHigh(this.IHROIRRCIRCRRORORIHRORORCRCHCI.getElement())) {
               this.IHROIRRCIRCRRORORIHRORORCRCHCI = null;
               return false;
            } else {
               return true;
            }
         }

         public CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CIOCHHHOCHCCRHOIICOOOHOHORCRHI() {
            if (!this.hasNext()) {
               throw new NoSuchElementException();
            } else {
               CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = ROOOOIRORIROCOHRHROOCCICIORCCO.this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  this.IHROIRRCIRCRRORORIHRORORCRCHCI
               );
               this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH = var1;
               if (this.IHROIRRCIRCRRORORIHRORORCRCHCI.CHRHOCCCICCCORRHOROOCHRCCHHRRR == ROOOOIRORIROCOHRHROOCCICIORCCO.this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH) {
                  this.IHROIRRCIRCRRORORIHRORORCRCHCI = null;
               } else {
                  this.IHROIRRCIRCRRORORIHRORORCRCHCI = this.IHROIRRCIRCRRORORIHRORORCRCHCI.CHRHOCCCICCCORRHOROOCHRCCHHRRR;
               }

               return var1;
            }
         }

         @Override
         public void remove() {
            IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH != null);
            ROOOOIRORIROCOHRHROOCCICIORCCO.this.setCount(this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH.getElement(), 0);
            this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH = null;
         }
      };
   }

   @Override
   Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> descendingEntryIterator() {
      return new Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>() {
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> IHROIRRCIRCRRORORIHRORORCRCHCI = ROOOOIRORIROCOHRHROOCCICIORCCO.this.IRROIHOIICHOHCIRHIROHOHHCCORCR();
         CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CCRHHHHHCHICICOIIIRCIIHOIRHOOH = null;

         @Override
         public boolean hasNext() {
            if (this.IHROIRRCIRCRRORORIHRORORCRCHCI == null) {
               return false;
            } else if (ROOOOIRORIROCOHRHROOCCICIORCCO.this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.tooLow(this.IHROIRRCIRCRRORORIHRORORCRCHCI.getElement())) {
               this.IHROIRRCIRCRRORORIHRORORCRCHCI = null;
               return false;
            } else {
               return true;
            }
         }

         public CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CIOCHHHOCHCCRHOIICOOOHOHORCRHI() {
            if (!this.hasNext()) {
               throw new NoSuchElementException();
            } else {
               CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = ROOOOIRORIROCOHRHROOCCICIORCCO.this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  this.IHROIRRCIRCRRORORIHRORORCRCHCI
               );
               this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH = var1;
               if (this.IHROIRRCIRCRRORORIHRORORCRCHCI.OHHIHOCHIIHCCIRIROORICOHRRORCO == ROOOOIRORIROCOHRHROOCCICIORCCO.this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH) {
                  this.IHROIRRCIRCRRORORIHRORORCRCHCI = null;
               } else {
                  this.IHROIRRCIRCRRORORIHRORORCRCHCI = this.IHROIRRCIRCRRORORIHRORORCRCHCI.OHHIHOCHIIHCCIRIROORICOHRRORCO;
               }

               return var1;
            }
         }

         @Override
         public void remove() {
            IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH != null);
            ROOOOIRORIROCOHRHROOCCICIORCCO.this.setCount(this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH.getElement(), 0);
            this.CCRHHHHHCHICICOIIIRCIIHOIRHOOH = null;
         }
      };
   }

   @Override
   public void forEachEntry(ObjIntConsumer<? super E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );

      for (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = this.OCROCHRCCOROIRCIHIOHCOORCIIRCI();
         var2 != this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH && var2 != null && !this.IRCORORHIIOCRICCRHHRHHOIOCCIRC.tooHigh((E)var2.getElement());
         var2 = var2.CHRHOCCCICCCORRHOROOCHRCCHHRRR
      ) {
         var1.accept(var2.getElement(), var2.getCount());
      }
   }

   @Override
   public Iterator<E> iterator() {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI(this);
   }

   @Override
   public OORIRROCORORHCOOOOIRHHCHOHHICI<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(@Nullable E var1, CIICOCHROOOORCCICIOIOHIOCCROHR var2) {
      return new ROOOOIRORIROCOHRHROOCCICIORCCO<>(
         this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH,
         this.IRCORORHIIOCRICCRHHRHHOIOCCIRC
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICRCIICHCHRORCHIHHCRCCICRIIOII.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.comparator(), (E)var1, var2)),
         this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH
      );
   }

   @Override
   public OORIRROCORORHCOOOOIRHHCHOHHICI<E> ORHIICHHOORORCHROCCICIIICCRHHI(@Nullable E var1, CIICOCHROOOORCCICIOIOHIOCCROHR var2) {
      return new ROOOOIRORIROCOHRHROOCCICIORCCO<>(
         this.CCOCHRIROIIOCRHIRHCIHIOHCIRHHH,
         this.IRCORORHIIOCRICCRHHRHHOIOCCIRC
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICRCIICHCHRORCHIHHCRCCICRIIOII.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.comparator(), (E)var1, var2)),
         this.HRRHCHIRRRCIRCHCHCCHIIROCOCROH
      );
   }

   private static <T> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var0, ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var1
   ) {
      var0.CHRHOCCCICCCORRHOROOCHRCCHHRRR = var1;
      var1.OHHIHOCHIIHCCIRIROORICOHRRORCO = var0;
   }

   private static <T> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var0,
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var1,
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var2
   ) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeObject(this.elementSet().comparator());
      HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      Comparator var2 = (Comparator)var1.readObject();
      HCCHCHCCOHIICIORIRORRIRRHIHROH.CCCRIROROCORHRRIIOCIOHRCROIOHH(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.class, "comparator").set(this, var2);
      HCCHCHCCOHIICIORIRORRIRRHIHROH.CCCRIROROCORHRRIIOCIOHRCROIOHH(ROOOOIRORIROCOHRHROOCCICIORCCO.class, "range")
         .set(this, ICRCIICHCHRORCHIHHCRCCICRIIOII.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2));
      HCCHCHCCOHIICIORIRORRIRRHIHROH.CCCRIROROCORHRRIIOCIOHRCROIOHH(ROOOOIRORIROCOHRHROOCCICIORCCO.class, "rootReference")
         .set(this, new ROOOOIRORIROCOHRHROOCCICIORCCO.ORHIICHHOORORCHROCCICIIICCRHHI());
      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = new ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI(null, 1);
      HCCHCHCCOHIICIORIRORRIRRHIHROH.CCCRIROROCORHRRIIOCIOHRCROIOHH(ROOOOIRORIROCOHRHROOCCICIORCCO.class, "header").set(this, var3);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var3);
      HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI<T> {
      @Nullable
      private T value;

      private ORHIICHHOORORCHROCCICIIICCRHHI() {
      }

      @Nullable
      public T get() {
         return this.value;
      }

      public void checkAndSet(@Nullable T var1, T var2) {
         if (this.value != var1) {
            throw new ConcurrentModificationException();
         } else {
            this.value = (T)var2;
         }
      }

      void clear() {
         this.value = null;
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<E> {
      @Nullable
      private final E OHORIOCIHCCCHIOHIHROCIOOORCIIC;
      private int elemCount;
      private int distinctElements;
      private long totalCount;
      private int height;
      @Nullable
      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
      @Nullable
      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> OIHORCHHHICOCHIOCHCHHCCOOICCII;
      @Nullable
      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> OHHIHOCHIIHCCIRIROORICOHRRORCO;
      @Nullable
      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> CHRHOCCCICCCORRHOROOCHRCCHHRRR;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(@Nullable E var1, int var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 > 0
         );
         this.OHORIOCIHCCCHIOHIHROCIOOORCIIC = (E)var1;
         this.elemCount = var2;
         this.totalCount = (long)var2;
         this.distinctElements = 1;
         this.height = 1;
         this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = null;
         this.OIHORCHHHICOCHIOCHCHHCCOOICCII = null;
      }

      public int count(Comparator<? super E> var1, E var2) {
         int var3 = var1.compare(var2, this.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var3 < 0) {
            return this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC == null ? 0 : this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.count(var1, (E)var2);
         } else if (var3 > 0) {
            return this.OIHORCHHHICOCHIOCHCHHCCOOICCII == null ? 0 : this.OIHORCHHHICOCHIOCHCHHCCOOICCII.count(var1, (E)var2);
         } else {
            return this.elemCount;
         }
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> CIHCCCICCIHOORHHIIORCHICRIROCI(E var1, int var2) {
         this.OIHORCHHHICOCHIOCHCHHCCOOICCII = new ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>((E)var1, var2);
         ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, this.OIHORCHHHICOCHIOCHCHHCCOOICCII, this.CHRHOCCCICCCORRHOROOCHRCCHHRRR);
         this.height = Math.max(2, this.height);
         this.distinctElements++;
         this.totalCount += (long)var2;
         return this;
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> OHOICORIHCIHIRCCHHCIRHIIICOOIH(E var1, int var2) {
         this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = new ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>((E)var1, var2);
         ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OHHIHOCHIIHCCIRIROORICOHRRORCO, this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC, this);
         this.height = Math.max(2, this.height);
         this.distinctElements++;
         this.totalCount += (long)var2;
         return this;
      }

      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Comparator<? super E> var1, @Nullable E var2, int var3, int[] var4
      ) {
         int var5 = var1.compare(var2, this.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var5 < 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
            if (var9 == null) {
               var4[0] = 0;
               return this.OHOICORIHCIHIRCCHHCIRHIIICOOIH((E)var2, var3);
            } else {
               int var10 = var9.height;
               this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var2, var3, var4
               );
               if (var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount += (long)var3;
               return this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.height == var10 ? this : this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else if (var5 > 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
            if (var8 == null) {
               var4[0] = 0;
               return this.CIHCCCICCIHOORHHIIORCHICRIROCI((E)var2, var3);
            } else {
               int var7 = var8.height;
               this.OIHORCHHHICOCHIOCHCHHCCOOICCII = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var2, var3, var4
               );
               if (var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount += (long)var3;
               return this.OIHORCHHHICOCHIOCHCHHCCOOICCII.height == var7 ? this : this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else {
            var4[0] = this.elemCount;
            long var6 = (long)this.elemCount + (long)var3;
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               var6 <= 2147483647L
            );
            this.elemCount += var3;
            this.totalCount += (long)var3;
            return this;
         }
      }

      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(
         Comparator<? super E> var1, @Nullable E var2, int var3, int[] var4
      ) {
         int var5 = var1.compare(var2, this.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var5 < 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
            if (var7 == null) {
               var4[0] = 0;
               return this;
            } else {
               this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var7.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1, var2, var3, var4
               );
               if (var4[0] > 0) {
                  if (var3 >= var4[0]) {
                     this.distinctElements--;
                     this.totalCount = this.totalCount - (long)var4[0];
                  } else {
                     this.totalCount -= (long)var3;
                  }
               }

               return var4[0] == 0 ? this : this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else if (var5 > 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
            if (var6 == null) {
               var4[0] = 0;
               return this;
            } else {
               this.OIHORCHHHICOCHIOCHCHHCCOOICCII = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var6.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1, var2, var3, var4
               );
               if (var4[0] > 0) {
                  if (var3 >= var4[0]) {
                     this.distinctElements--;
                     this.totalCount = this.totalCount - (long)var4[0];
                  } else {
                     this.totalCount -= (long)var3;
                  }
               }

               return this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else {
            var4[0] = this.elemCount;
            if (var3 >= this.elemCount) {
               return this.HOCOHIHIORRCOORIOIOCCHRHOOOOIO();
            } else {
               this.elemCount -= var3;
               this.totalCount -= (long)var3;
               return this;
            }
         }
      }

      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> ORHIICHHOORORCHROCCICIIICCRHHI(
         Comparator<? super E> var1, @Nullable E var2, int var3, int[] var4
      ) {
         int var5 = var1.compare(var2, this.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var5 < 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
            if (var7 == null) {
               var4[0] = 0;
               return var3 > 0 ? this.OHOICORIHCIHIRCCHHCIRHIIICOOIH((E)var2, var3) : this;
            } else {
               this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var7.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var1, var2, var3, var4
               );
               if (var3 == 0 && var4[0] != 0) {
                  this.distinctElements--;
               } else if (var3 > 0 && var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount = this.totalCount + (long)(var3 - var4[0]);
               return this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else if (var5 > 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
            if (var6 == null) {
               var4[0] = 0;
               return var3 > 0 ? this.CIHCCCICCIHOORHHIIORCHICRIROCI((E)var2, var3) : this;
            } else {
               this.OIHORCHHHICOCHIOCHCHHCCOOICCII = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var6.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var1, var2, var3, var4
               );
               if (var3 == 0 && var4[0] != 0) {
                  this.distinctElements--;
               } else if (var3 > 0 && var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount = this.totalCount + (long)(var3 - var4[0]);
               return this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else {
            var4[0] = this.elemCount;
            if (var3 == 0) {
               return this.HOCOHIHIORRCOORIOIOCCHRHOOOOIO();
            } else {
               this.totalCount = this.totalCount + (long)(var3 - this.elemCount);
               this.elemCount = var3;
               return this;
            }
         }
      }

      ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Comparator<? super E> var1, @Nullable E var2, int var3, int var4, int[] var5
      ) {
         int var6 = var1.compare(var2, this.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var6 < 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
            if (var8 == null) {
               var5[0] = 0;
               return var3 == 0 && var4 > 0 ? this.OHOICORIHCIHIRCCHHCIRHIIICOOIH((E)var2, var4) : this;
            } else {
               this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var2, var3, var4, var5
               );
               if (var5[0] == var3) {
                  if (var4 == 0 && var5[0] != 0) {
                     this.distinctElements--;
                  } else if (var4 > 0 && var5[0] == 0) {
                     this.distinctElements++;
                  }

                  this.totalCount = this.totalCount + (long)(var4 - var5[0]);
               }

               return this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else if (var6 > 0) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
            if (var7 == null) {
               var5[0] = 0;
               return var3 == 0 && var4 > 0 ? this.CIHCCCICCIHOORHHIIORCHICRIROCI((E)var2, var4) : this;
            } else {
               this.OIHORCHHHICOCHIOCHCHHCCOOICCII = (ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E>)var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, var2, var3, var4, var5
               );
               if (var5[0] == var3) {
                  if (var4 == 0 && var5[0] != 0) {
                     this.distinctElements--;
                  } else if (var4 > 0 && var5[0] == 0) {
                     this.distinctElements++;
                  }

                  this.totalCount = this.totalCount + (long)(var4 - var5[0]);
               }

               return this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
            }
         } else {
            var5[0] = this.elemCount;
            if (var3 == this.elemCount) {
               if (var4 == 0) {
                  return this.HOCOHIHIORRCOORIOIOCCHRHOOOOIO();
               }

               this.totalCount = this.totalCount + (long)(var4 - this.elemCount);
               this.elemCount = var4;
            }

            return this;
         }
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> HOCOHIHIORRCOORIOIOCCHRHOOOOIO() {
         int var1 = this.elemCount;
         this.elemCount = 0;
         ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OHHIHOCHIIHCCIRIROORICOHRRORCO, this.CHRHOCCCICCCORRHOROOCHRCCHHRRR);
         if (this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC == null) {
            return this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
         } else if (this.OIHORCHHHICOCHIOCHCHHCCOOICCII == null) {
            return this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
         } else if (this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.height >= this.OIHORCHHHICOCHIOCHCHHCCOOICCII.height) {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.OHHIHOCHIIHCCIRIROORICOHRRORCO;
            var3.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var3);
            var3.OIHORCHHHICOCHIOCHCHHCCOOICCII = this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
            var3.distinctElements = this.distinctElements - 1;
            var3.totalCount = this.totalCount - (long)var1;
            return var3.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
         } else {
            ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = this.CHRHOCCCICCCORRHOROOCHRCCHHRRR;
            var2.OIHORCHHHICOCHIOCHCHHCCOOICCII = this.OIHORCHHHICOCHIOCHCHHCCOOICCII.ORHIICHHOORORCHROCCICIIICCRHHI(var2);
            var2.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
            var2.distinctElements = this.distinctElements - 1;
            var2.totalCount = this.totalCount - (long)var1;
            return var2.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
         }
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> ORHIICHHOORORCHROCCICIIICCRHHI(
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> var1
      ) {
         if (this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC == null) {
            return this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
         } else {
            this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
            this.distinctElements--;
            this.totalCount = this.totalCount - (long)var1.elemCount;
            return this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
         }
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> var1
      ) {
         if (this.OIHORCHHHICOCHIOCHCHHCCOOICCII == null) {
            return this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
         } else {
            this.OIHORCHHHICOCHIOCHCHHCCOOICCII = this.OIHORCHHHICOCHIOCHCHHCCOOICCII.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
            this.distinctElements--;
            this.totalCount = this.totalCount - (long)var1.elemCount;
            return this.CRCORRROOCHCHRRHIHCOCHHRCIIRHC();
         }
      }

      private void recomputeMultiset() {
         this.distinctElements = 1
            + ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC)
            + ROOOOIRORIROCOHRHROOCCICIORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OIHORCHHHICOCHIOCHCHHCCOOICCII);
         this.totalCount = (long)this.elemCount
            + CCCRIROROCORHRRIIOCIOHRCROIOHH(this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC)
            + CCCRIROROCORHRRIIOCIOHRCROIOHH(this.OIHORCHHHICOCHIOCHCHHCCOOICCII);
      }

      private void recomputeHeight() {
         this.height = 1
            + Math.max(RCOORCCHCORROOCRICIICHHOIOROOI(this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC), RCOORCCHCORROOCRICIICHHOIOROOI(this.OIHORCHHHICOCHIOCHCHHCCOOICCII));
      }

      private void recompute() {
         this.recomputeMultiset();
         this.recomputeHeight();
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> CRCORRROOCHCHRRHIHCOCHHRCIIRHC() {
         switch (this.balanceFactor()) {
            case -2:
               if (this.OIHORCHHHICOCHIOCHCHHCCOOICCII.balanceFactor() > 0) {
                  this.OIHORCHHHICOCHIOCHCHHCCOOICCII = this.OIHORCHHHICOCHIOCHCHHCCOOICCII.CROICIOHRCRCIRRHIRHCHOCOCHCOHC();
               }

               return this.CRIHHOOHCCICCRIHIIOOHRHHICOIRC();
            case 2:
               if (this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.balanceFactor() < 0) {
                  this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.CRIHHOOHCCICCRIHIIOOHRHHICOIRC();
               }

               return this.CROICIOHRCRCIRRHIRHCHOCOCHCOHC();
            default:
               this.recomputeHeight();
               return this;
         }
      }

      private int balanceFactor() {
         return RCOORCCHCORROOCRICIICHHOIOROOI(this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC) - RCOORCCHCORROOCRICIICHHOIOROOI(this.OIHORCHHHICOCHIOCHCHHCCOOICCII);
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> CRIHHOOHCCICCRIHIIOOHRHHICOIRC() {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.OIHORCHHHICOCHIOCHCHHCCOOICCII != null
         );
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = this.OIHORCHHHICOCHIOCHCHHCCOOICCII;
         this.OIHORCHHHICOCHIOCHCHHCCOOICCII = var1.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
         var1.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = this;
         var1.totalCount = this.totalCount;
         var1.distinctElements = this.distinctElements;
         this.recompute();
         var1.recomputeHeight();
         return var1;
      }

      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> CROICIOHRCRCIRRHIRHCHOCOCHCOHC() {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC != null
         );
         ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC;
         this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC = var1.OIHORCHHHICOCHIOCHCHHCCOOICCII;
         var1.OIHORCHHHICOCHIOCHCHHCCOOICCII = this;
         var1.totalCount = this.totalCount;
         var1.distinctElements = this.distinctElements;
         this.recompute();
         var1.recomputeHeight();
         return var1;
      }

      private static long CCCRIROROCORHRRIIOCIOHRCROIOHH(@Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var0) {
         return var0 == null ? 0L : var0.totalCount;
      }

      private static int RCOORCCHCORROOCRICIICHHOIOROOI(@Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var0) {
         return var0 == null ? 0 : var0.height;
      }

      @Nullable
      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Comparator<? super E> var1, E var2) {
         int var3 = var1.compare(var2, this.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var3 < 0) {
            return this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC == null
               ? this
               : com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIICOCHROOOORCCICIOIOHIOCCROHR.firstNonNull(
                  this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, (E)var2), this
               );
         } else if (var3 == 0) {
            return this;
         } else {
            return this.OIHORCHHHICOCHIOCHCHHCCOOICCII == null ? null : this.OIHORCHHHICOCHIOCHCHHCCOOICCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, (E)var2);
         }
      }

      @Nullable
      private ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(Comparator<? super E> var1, E var2) {
         int var3 = var1.compare(var2, this.OHORIOCIHCCCHIOHIHROCIOOORCIIC);
         if (var3 > 0) {
            return this.OIHORCHHHICOCHIOCHCHHCCOOICCII == null
               ? this
               : com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIICOCHROOOORCCICIOIOHIOCCROHR.firstNonNull(
                  this.OIHORCHHHICOCHIOCHCHHCCOOICCII.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, (E)var2), this
               );
         } else if (var3 == 0) {
            return this;
         } else {
            return this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC == null ? null : this.ICCCIOHHROIOIIHIIRICOCIHHHOOOC.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, (E)var2);
         }
      }

      E getElement() {
         return this.OHORIOCIHCCCHIOHIHROCIOOORCIIC;
      }

      int getCount() {
         return this.elemCount;
      }

      @Override
      public String toString() {
         return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.getElement(), this.getCount()).toString();
      }
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      SIZE {
         @Override
         int nodeAggregate(ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var1) {
            return var1.elemCount;
         }

         @Override
         long treeAggregate(@Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var1) {
            return var1 == null ? 0L : var1.totalCount;
         }
      },
      DISTINCT {
         @Override
         int nodeAggregate(ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var1) {
            return 1;
         }

         @Override
         long treeAggregate(@Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var1) {
            return var1 == null ? 0L : (long)var1.distinctElements;
         }
      };

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      abstract int nodeAggregate(ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var1);

      abstract long treeAggregate(@Nullable ROOOOIRORIROCOHRHROOCCICIORCCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<?> var1);
   }
}
