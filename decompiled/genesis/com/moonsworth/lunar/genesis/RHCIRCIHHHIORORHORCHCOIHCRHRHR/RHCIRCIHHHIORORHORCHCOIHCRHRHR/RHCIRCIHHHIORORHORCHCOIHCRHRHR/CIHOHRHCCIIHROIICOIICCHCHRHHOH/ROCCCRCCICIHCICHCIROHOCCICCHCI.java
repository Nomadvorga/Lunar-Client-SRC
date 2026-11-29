package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class ROCCCRCCICIHCICHCIROHOCCICCHCI {
   private ROCCCRCCICIHCICHCIROHOCCICCHCI() {
   }

   public static <T, E, M extends CICCCORRCIIORIRHIRRCORRRCOIHCC<E>> Collector<T, ?, M> toMultiset(
      Function<? super T, E> var0, ToIntFunction<? super T> var1, Supplier<M> var2
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      return (Collector<T, ?, M>)Collector.of(var2, (var2x, var3) -> var2x.add(var0.apply(var3), var1.applyAsInt(var3)), (var0x, var1x) -> {
         var0x.addAll(var1x);
         return var0x;
      });
   }

   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> var0) {
      return (CICCCORRCIIORIRHIRRCORRRCOIHCC<E>)(!(var0 instanceof ROCCCRCCICIHCICHCIROHOCCICCHCI.CRRCORCHIOCRROCCCHRORCOORCCRCI)
            && !(var0 instanceof IOOHCHICHCOIIOOIIHIOHIIIHCCCII)
         ? new ROCCCRCCICIHCICHCIROHOCCICCHCI.CRRCORCHIOCRROCCCHRORCOORCCRCI<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            )
         )
         : var0);
   }

   @Deprecated
   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(IOOHCHICHCOIIOOIIHIOHIIIHCCCII<E> var0) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> OORIRROCORORHCOOOOIRHHCHOHHICI<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(OORIRROCORORHCOOOOIRHHCHOHHICI<E> var0) {
      return new HIIOICRCCICCIHHCHIOIOCROHIRRRO<>(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         )
      );
   }

   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CIORRIHHOHCOOOHRIIRORCORIIOIRH(@Nullable E var0, int var1) {
      return new ROCCCRCCICIHCICHCIROHOCCICCHCI.RCOORCCHCORROOCRICIICHHOIOROOI<>((E)var0, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var1
   ) {
      if (var0 instanceof ROCCCRCCICIHCICHCIROHOCCICCHCI.CCCRIROROCORHRRIIOCIOHRCROIOHH) {
         ROCCCRCCICIHCICHCIROHOCCICCHCI.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = (ROCCCRCCICIHCICHCIROHOCCICCHCI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0;
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var3 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2.CIRRICOHIRIHICCRCRCHIIOCHHIHHC, var1
         );
         return new ROCCCRCCICIHCICHCIROHOCCICCHCI.CCCRIROROCORHRRIIOCIOHRCROIOHH<>(var2.HHHICIHHORRRHRCIIROIIRCCRCOIRI, var3);
      } else {
         return new ROCCCRCCICIHCICHCIROHOCCICCHCI.CCCRIROROCORHRRIIOCIOHRCROIOHH<>(var0, var1);
      }
   }

   static int inferDistinctElements(Iterable<?> var0) {
      return var0 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC ? ((CICCCORRCIIORIRHIRRCORRRCOIHCC)var0).elementSet().size() : 11;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC<E> ORHIICHHOORORCHROCCICIIICCRHHI(
      final CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> var0, final CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new ROCCCRCCICIHCICHCIROHOCCICCHCI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public boolean contains(@Nullable Object var1x) {
            return var0.contains(var1x) || var1.contains(var1x);
         }

         @Override
         public boolean isEmpty() {
            return var0.isEmpty() && var1.isEmpty();
         }

         @Override
         public int count(Object var1x) {
            return Math.max(var0.count(var1x), var1.count(var1x));
         }

         @Override
         Set<E> createElementSet() {
            return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.ORHIICHHOORORCHROCCICIIICCRHHI(var0.elementSet(), var1.elementSet());
         }

         @Override
         Iterator<E> elementIterator() {
            throw new AssertionError("should never be called");
         }

         @Override
         Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
            final Iterator var1x = var0.entrySet().iterator();
            final Iterator var2 = var1.entrySet().iterator();
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>(
               
            ) {
               protected CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> IHIIRIRCCHOOCCRCICOIORCHOHCHHH() {
                  if (var1x.hasNext()) {
                     CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1x.next();
                     Object var5 = var4.getElement();
                     int var3 = Math.max(var4.getCount(), var1.count(var5));
                     return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((E)var5, var3);
                  } else {
                     while (var2.hasNext()) {
                        CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1xx = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.next();
                        Object var2x = var1xx.getElement();
                        if (!var0.contains(var2x)) {
                           return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((E)var2x, var1xx.getCount());
                        }
                     }

                     return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
                  }
               }
            };
         }
      };
   }

   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      final CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0, final CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new ROCCCRCCICIHCICHCIROHOCCICCHCI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public int count(Object var1x) {
            int var2 = var0.count(var1x);
            return var2 == 0 ? 0 : Math.min(var2, var1.count(var1x));
         }

         @Override
         Set<E> createElementSet() {
            return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0.elementSet(), var1.elementSet());
         }

         @Override
         Iterator<E> elementIterator() {
            throw new AssertionError("should never be called");
         }

         @Override
         Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
            final Iterator var1x = var0.entrySet().iterator();
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>(
               
            ) {
               protected CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> IHIIRIRCCHOOCCRCICOIORCHOHCHHH() {
                  while (var1x.hasNext()) {
                     CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1xx = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1x.next();
                     Object var2 = var1xx.getElement();
                     int var3 = Math.min(var1xx.getCount(), var1.count(var2));
                     if (var3 > 0) {
                        return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((E)var2, var3);
                     }
                  }

                  return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
               }
            };
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC<E> CCCRIROROCORHRRIIOCIOHRCROIOHH(
      final CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> var0, final CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new ROCCCRCCICIHCICHCIROHOCCICCHCI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public boolean contains(@Nullable Object var1x) {
            return var0.contains(var1x) || var1.contains(var1x);
         }

         @Override
         public boolean isEmpty() {
            return var0.isEmpty() && var1.isEmpty();
         }

         @Override
         public int size() {
            return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.saturatedAdd(
               var0.size(), var1.size()
            );
         }

         @Override
         public int count(Object var1x) {
            return var0.count(var1x) + var1.count(var1x);
         }

         @Override
         Set<E> createElementSet() {
            return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.ORHIICHHOORORCHROCCICIIICCRHHI(var0.elementSet(), var1.elementSet());
         }

         @Override
         Iterator<E> elementIterator() {
            throw new AssertionError("should never be called");
         }

         @Override
         Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
            final Iterator var1x = var0.entrySet().iterator();
            final Iterator var2 = var1.entrySet().iterator();
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>(
               
            ) {
               protected CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> IHIIRIRCCHOOCCRCICOIORCHOHCHHH() {
                  if (var1x.hasNext()) {
                     CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1x.next();
                     Object var5 = var4.getElement();
                     int var3 = var4.getCount() + var1.count(var5);
                     return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((E)var5, var3);
                  } else {
                     while (var2.hasNext()) {
                        CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1xx = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.next();
                        Object var2x = var1xx.getElement();
                        if (!var0.contains(var2x)) {
                           return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((E)var2x, var1xx.getCount());
                        }
                     }

                     return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
                  }
               }
            };
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RCOORCCHCORROOCRICIICHHOIOROOI(
      final CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0, final CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new ROCCCRCCICIHCICHCIROHOCCICCHCI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public int count(@Nullable Object var1x) {
            int var2 = var0.count(var1x);
            return var2 == 0 ? 0 : Math.max(0, var2 - var1.count(var1x));
         }

         @Override
         public void clear() {
            throw new UnsupportedOperationException();
         }

         @Override
         Iterator<E> elementIterator() {
            final Iterator var1x = var0.entrySet().iterator();
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<E>(
               
            ) {
               @Override
               protected E computeNext() {
                  while (var1x.hasNext()) {
                     CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1xx = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1x.next();
                     Object var2 = var1xx.getElement();
                     if (var1xx.getCount() > var1.count(var2)) {
                        return (E)var2;
                     }
                  }

                  return (E)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
               }
            };
         }

         @Override
         Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
            final Iterator var1x = var0.entrySet().iterator();
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>(
               
            ) {
               protected CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> IHIIRIRCCHOOCCRCICOIORCHOHCHHH() {
                  while (var1x.hasNext()) {
                     CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1xx = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1x.next();
                     Object var2 = var1xx.getElement();
                     int var3 = var1xx.getCount() - var1.count(var2);
                     if (var3 > 0) {
                        return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((E)var2, var3);
                     }
                  }

                  return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
               }
            };
         }

         @Override
         int distinctElements() {
            return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.size(this.entryIterator());
         }
      };
   }

   @CanIgnoreReturnValue
   public static boolean RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0, CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );

      for (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 : var1.entrySet()) {
         int var4 = var0.count(var3.getElement());
         if (var4 < var3.getCount()) {
            return false;
         }
      }

      return true;
   }

   @CanIgnoreReturnValue
   public static boolean CRRCORCHIOCRROCCCHRORCOORCCRCI(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0, CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var1) {
      return OCHHHRRCORHOOIICIROCOCIORICCOH(var0, var1);
   }

   private static <E> boolean OCHHHRRCORHOOIICIROCOCIORICCOH(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0, CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Iterator var2 = var0.entrySet().iterator();
      boolean var3 = false;

      while (var2.hasNext()) {
         CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.next();
         int var5 = var1.count(var4.getElement());
         if (var5 == 0) {
            var2.remove();
            var3 = true;
         } else if (var5 < var4.getCount()) {
            var0.setCount(var4.getElement(), var5);
            var3 = true;
         }
      }

      return var3;
   }

   @CanIgnoreReturnValue
   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0, Iterable<?> var1) {
      if (var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC) {
         return CRROROCORRCIRRHIIORHICIRIHICIH(var0, (CICCCORRCIIORIRHIRRCORRRCOIHCC<?>)var1);
      } else {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         );
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         boolean var2 = false;

         for (Object var4 : var1) {
            var2 |= var0.remove(var4);
         }

         return var2;
      }
   }

   @CanIgnoreReturnValue
   public static boolean CRROROCORRCIRRHIIORHICIRIHICIH(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0, CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      boolean var2 = false;
      Iterator var3 = var0.entrySet().iterator();

      while (var3.hasNext()) {
         CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.next();
         int var5 = var1.count(var4.getElement());
         if (var5 >= var4.getCount()) {
            var3.remove();
            var2 = true;
         } else if (var5 > 0) {
            var0.remove(var4.getElement(), var5);
            var2 = true;
         }
      }

      return var2;
   }

   static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0, @Nullable Object var1) {
      if (var1 == var0) {
         return true;
      } else if (var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC) {
         CICCCORRCIIORIRHIRRCORRRCOIHCC var2 = (CICCCORRCIIORIRHIRRCORRRCOIHCC)var1;
         if (var0.size() == var2.size() && var0.entrySet().size() == var2.entrySet().size()) {
            for (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 : var2.entrySet()) {
               if (var0.count(var4.getElement()) != var4.getCount()) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static <E> boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0, Collection<? extends E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      if (var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC) {
         return RORCHCRHRCIRHCHROIRCOCCICRHOIR(var0, IHHIHHCRHRRICOORHOOHRIHRHICRRH(var1));
      } else {
         return var1.isEmpty() ? false : CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.addAll(var0, var1.iterator());
      }
   }

   private static <E> boolean RORCHCRHRCIRHCHROIRCOCCICRHOIR(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0, CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> var1) {
      if (var1.isEmpty()) {
         return false;
      } else {
         var1.forEachEntry(var0::add);
         return true;
      }
   }

   static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0, Collection<?> var1) {
      Object var2 = var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC ? ((CICCCORRCIIORIRHIRRCORRRCOIHCC)var1).elementSet() : var1;
      return var0.elementSet().removeAll((Collection<?>)var2);
   }

   static boolean ORHIICHHOORORCHROCCICIIICCRHHI(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0, Collection<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Object var2 = var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC ? ((CICCCORRCIIORIRHIRRCORRRCOIHCC)var1).elementSet() : var1;
      return var0.elementSet().retainAll((Collection<?>)var2);
   }

   static <E> int RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0, E var1, int var2) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "count");
      int var3 = var0.count(var1);
      int var4 = var2 - var3;
      if (var4 > 0) {
         var0.add(var1, var4);
      } else if (var4 < 0) {
         var0.remove(var1, -var4);
      }

      return var3;
   }

   static <E> boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0, E var1, int var2, int var3) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "oldCount");
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var3, "newCount");
      if (var0.count(var1) == var2) {
         var0.setCount(var1, var3);
         return true;
      } else {
         return false;
      }
   }

   static <E> Iterator<E> elementIterator(Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> var0) {
      return new IIHRORROCCCIOOHICIHRRROIIIOIOC<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>, E>(var0) {
         E OROIHROHIRIOOOCCICOOOICHRCOCHI(CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> var1) {
            return (E)var1.getElement();
         }
      };
   }

   static <E> Iterator<E> ORHIICHHOORORCHROCCICIIICCRHHI(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0) {
      return new ROCCCRCCICIHCICHCIROHOCCICCHCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<>(var0, var0.entrySet().iterator());
   }

   static <E> Spliterator<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0) {
      Spliterator var1 = var0.entrySet().spliterator();
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.flatMap(
         var1,
         var0x -> (Spliterator<E>)Collections.nCopies(var0x.getCount(), var0x.getElement()).spliterator(),
         64 | var1.characteristics() & 1296,
         (long)var0.size()
      );
   }

   static int CCCRIROROCORHRRIIOCIOHRCROIOHH(CICCCORRCIIORIRHIRRCORRRCOIHCC<?> var0) {
      long var1 = 0L;

      for (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 : var0.entrySet()) {
         var1 += (long)var4.getCount();
      }

      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(
         var1
      );
   }

   static <T> CICCCORRCIIORIRHIRRCORRRCOIHCC<T> IHHIHHCRHRRICOORHOOHRIHRHICRRH(Iterable<T> var0) {
      return (CICCCORRCIIORIRHIRRCORRRCOIHCC<T>)var0;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> IOOHCHICHCOIIOOIIHIOHIIIHCCCII<E> RCOORCCHCORROOCRICIICHHOIOROOI(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var0) {
      CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var1 = var0.entrySet()
         .toArray(new CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR[0]);
      Arrays.sort(var1, ROCCCRCCICIHCICHCIROHOCCICCHCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHOCHIHROCCRHRRCHCRROHORICRRIR);
      return IOOHCHICHCOIIOOIIHIOHIIIHCCCII.RROHRHCCHOHRRRCIOHHIICIRHRICCC(Arrays.asList(var1));
   }

   private static final class CCCRIROROCORHRRIIOCIOHRCROIOHH<E> extends ROCCCRCCICIHCICHCIROHOCCICCHCI.OCHHHRRCORHOOIICIROCOCIORICCOH<E> {
      final CICCCORRCIIORIRHIRRCORRRCOIHCC<E> HHHICIHHORRRHRCIIROIIRCCRCOIRI;
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> CIRRICOHIRIHICCRCRCHIIOCHHIHHC;

      CCCRIROROCORHRRIIOCIOHRCROIOHH(
         CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var2
      ) {
         this.HHHICIHHORRRHRCIIROIIRCCRCOIRI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.CIRRICOHIRIHICCRCRCHIIOCHHIHHC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.HHHICIHHORRRHRCIIROIIRCCRCOIRI.iterator(), this.CIRRICOHIRIHICCRCRCHIIOCHHIHHC
         );
      }

      @Override
      Set<E> createElementSet() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.HHHICIHHORRRHRCIIROIIRCCRCOIRI.elementSet(), this.CIRRICOHIRIHICCRCRCHIIOCHHIHHC
         );
      }

      @Override
      Iterator<E> elementIterator() {
         throw new AssertionError("should never be called");
      }

      @Override
      Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> createEntrySet() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.HHHICIHHORRRHRCIIROIIRCCRCOIRI.entrySet(),
            new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>(
               
            ) {
               public boolean ORHIICHHOORORCHROCCICIIICCRHHI(CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> var1) {
                  return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.CIRRICOHIRIHICCRCRCHIIOCHHIHHC.apply((E)var1.getElement());
               }
            }
         );
      }

      @Override
      Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
         throw new AssertionError("should never be called");
      }

      @Override
      public int count(@Nullable Object var1) {
         int var2 = this.HHHICIHHORRRHRCIIROIIRCCRCOIRI.count(var1);
         if (var2 > 0) {
            return this.CIRRICOHIRIHICCRCRCHIIOCHHIHHC.apply((E)var1) ? var2 : 0;
         } else {
            return 0;
         }
      }

      @Override
      public int add(@Nullable E var1, int var2) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            this.CIRRICOHIRIHICCRCRCHIIOCHHIHHC.apply((E)var1), "Element %s does not match predicate %s", var1, this.CIRRICOHIRIHICCRCRCHIIOCHHIHHC
         );
         return this.HHHICIHHORRRHRCIIROIIRCCRCOIRI.add((E)var1, var2);
      }

      @Override
      public int remove(@Nullable Object var1, int var2) {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "occurrences");
         if (var2 == 0) {
            return this.count(var1);
         } else {
            return this.contains(var1) ? this.HHHICIHHORRRHRCIIROIIRCCRCOIRI.remove(var1, var2) : 0;
         }
      }
   }

   abstract static class CIHOHRHCCIIHROIICOIICCHCHRHHOH<E>
      extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> {
      abstract CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RHHCHIORCRICHHROOCHCRIHOCIRCHH();

      @Override
      public boolean contains(@Nullable Object var1) {
         if (var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            if (var2.getCount() <= 0) {
               return false;
            } else {
               int var3 = this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().count(var2.getElement());
               return var3 == var2.getCount();
            }
         } else {
            return false;
         }
      }

      @Override
      public boolean remove(Object var1) {
         if (var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            Object var3 = var2.getElement();
            int var4 = var2.getCount();
            if (var4 != 0) {
               CICCCORRCIIORIRHIRRCORRRCOIHCC var5 = this.RHHCHIORCRICHHROOCHCRIHOCIRCHH();
               return var5.setCount(var3, var4, 0);
            }
         }

         return false;
      }

      @Override
      public void clear() {
         this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().clear();
      }
   }

   static class CRRCORCHIOCRROCCCHRORCOORCCRCI<E> extends RCOCICIRRIRHHCRHCIORHIROIOOCCI<E> implements Serializable {
      final CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> IICIRCIOHHCHHIRRHROOHRHOOIOOOI;
      @Nullable
      transient Set<E> elementSet;
      @Nullable
      transient Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entrySet;
      private static final long IHOOICRCHOOCOICRHRORICCRHHIHHR = 0L;

      CRRCORCHIOCRROCCCHRORCOORCCRCI(CICCCORRCIIORIRHIRRCORRRCOIHCC<? extends E> var1) {
         this.IICIRCIOHHCHHIRRHROOHRHOOIOOOI = var1;
      }

      @Override
      protected CICCCORRCIIORIRHIRRCORRRCOIHCC<E> HRCRCHOIOHIRCOHOIOCRORIROIICII() {
         return (CICCCORRCIIORIRHIRRCORRRCOIHCC<E>)this.IICIRCIOHHCHHIRRHROOHRHOOIOOOI;
      }

      Set<E> createElementSet() {
         return Collections.unmodifiableSet(this.IICIRCIOHHCHHIRRHROOHRHOOIOOOI.elementSet());
      }

      @Override
      public Set<E> elementSet() {
         Set var1 = this.elementSet;
         return var1 == null ? (this.elementSet = this.createElementSet()) : var1;
      }

      @Override
      public Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entrySet() {
         Set var1 = this.entrySet;
         return var1 == null ? (this.entrySet = Collections.unmodifiableSet(this.IICIRCIOHHCHHIRRHROOHRHOOIOOOI.entrySet())) : var1;
      }

      @Override
      public Iterator<E> iterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(this.IICIRCIOHHCHHIRRHROOHRHOOIOOOI.iterator());
      }

      @Override
      public boolean add(E var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public int add(E var1, int var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends E> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public int remove(Object var1, int var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void clear() {
         throw new UnsupportedOperationException();
      }

      @Override
      public int setCount(E var1, int var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean setCount(E var1, int var2, int var3) {
         throw new UnsupportedOperationException();
      }
   }

   private abstract static class OCHHHRRCORHOOIICIROCOCIORICCOH<E>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH<E> {
      private OCHHHRRCORHOOIICIROCOCIORICCOH() {
      }

      @Override
      public int size() {
         return ROCCCRCCICIHCICHCIROHOCCICCHCI.CCCRIROROCORHRRIIOCIOHRCROIOHH(this);
      }

      @Override
      public void clear() {
         this.elementSet().clear();
      }

      @Override
      public Iterator<E> iterator() {
         return ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI(this);
      }

      @Override
      int distinctElements() {
         return this.elementSet().size();
      }
   }

   abstract static class ORHIICHHOORORCHROCCICIIICCRHHI<E> extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<E> {
      abstract CICCCORRCIIORIRHIRRCORRRCOIHCC<E> RHHCHIORCRICHHROOCHCRIHOCIRCHH();

      @Override
      public void clear() {
         this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().clear();
      }

      @Override
      public boolean contains(Object var1) {
         return this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().contains(var1);
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().containsAll(var1);
      }

      @Override
      public boolean isEmpty() {
         return this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().isEmpty();
      }

      @Override
      public abstract Iterator<E> iterator();

      @Override
      public boolean remove(Object var1) {
         return this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().remove(var1, Integer.MAX_VALUE) > 0;
      }

      @Override
      public int size() {
         return this.RHHCHIORCRICHHROOCHCRIHOCIRCHH().entrySet().size();
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Comparator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<?>> {
      static final ROCCCRCCICIHCICHCIROHOCCICCHCI.OROIHROHIRIOOOCCICOOOICHRCOCHI RHOCHIHROCCRHRRCHCRROHORICRRIR = new ROCCCRCCICIHCICHCIROHOCCICCHCI.OROIHROHIRIOOOCCICOOOICHRCOCHI();

      public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<?> var1, CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<?> var2
      ) {
         return var2.getCount() - var1.getCount();
      }
   }

   static class RCOORCCHCORROOCRICIICHHOIOROOI<E> extends ROCCCRCCICIHCICHCIROHOCCICCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> implements Serializable {
      @Nullable
      private final E OIRRCHRIIOHHIHCRROHHOOIROIICCH;
      private final int IRHIHORCIHHHOCHRCHORRHIROIIOHI;
      private static final long RIHIIHHIIIHCOHIOHOHOCHRIHORCRC = 0L;

      RCOORCCHCORROOCRICIICHHOIOROOI(@Nullable E var1, int var2) {
         this.OIRRCHRIIOHHIHCRROHHOOIROIICCH = (E)var1;
         this.IRHIHORCIHHHOCHRCHORRHIROIIOHI = var2;
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "count");
      }

      @Nullable
      @Override
      public final E getElement() {
         return this.OIRRCHRIIOHHIHCRROHHOOIROIICCH;
      }

      @Override
      public final int getCount() {
         return this.IRHIHORCIHHHOCHRCHORRHIROIIOHI;
      }

      public ROCCCRCCICIHCICHCIROHOCCICCHCI.RCOORCCHCORROOCRICIICHHOIOROOI<E> ICOHOIRCOHCIIRRRHHOOIOIOCIHRHH() {
         return null;
      }
   }

   abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> implements CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> {
      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)) {
            return false;
         } else {
            CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return this.getCount() == var2.getCount()
               && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
                  this.getElement(), var2.getElement()
               );
         }
      }

      @Override
      public int hashCode() {
         Object var1 = this.getElement();
         return (var1 == null ? 0 : var1.hashCode()) ^ this.getCount();
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.getElement());
         int var2 = this.getCount();
         return var2 == 1 ? var1 : var1 + " x " + var2;
      }
   }

   static final class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<E> implements Iterator<E> {
      private final CICCCORRCIIORIRHIRRCORRRCOIHCC<E> OCRROCOHIRIRCHCCRCOCOICHHOCOCH;
      private final Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> HICIOCHOCHRRHHCCHHRRORORRHIOHO;
      @Nullable
      private CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> OICRHRROIICOIOOCHHIRRHHCOIHHIO;
      private int laterCount;
      private int totalCount;
      private boolean canRemove;

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CICCCORRCIIORIRHIRRCORRRCOIHCC<E> var1, Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> var2) {
         this.OCRROCOHIRIRCHCCRCOCOICHHOCOCH = var1;
         this.HICIOCHOCHRRHHCCHHRRORORRHIOHO = var2;
      }

      @Override
      public boolean hasNext() {
         return this.laterCount > 0 || this.HICIOCHOCHRRHHCCHHRRORORRHIOHO.hasNext();
      }

      @Override
      public E next() {
         if (!this.hasNext()) {
            throw new NoSuchElementException();
         } else {
            if (this.laterCount == 0) {
               this.OICRHRROIICOIOOCHHIRRHHCOIHHIO = this.HICIOCHOCHRRHHCCHHRRORORRHIOHO.next();
               this.totalCount = this.laterCount = this.OICRHRROIICOIOOCHHIRRHHCOIHHIO.getCount();
            }

            this.laterCount--;
            this.canRemove = true;
            return this.OICRHRROIICOIOOCHHIRRHHCOIHHIO.getElement();
         }
      }

      @Override
      public void remove() {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.canRemove);
         if (this.totalCount == 1) {
            this.HICIOCHOCHRRHHCCHHRRORORRHIOHO.remove();
         } else {
            this.OCRROCOHIRIRCHCCRCOCOICHHOCOCH.remove(this.OICRHRROIICOIOOCHHIRRHHCOIHHIO.getElement());
         }

         this.totalCount--;
         this.canRemove = false;
      }
   }
}
