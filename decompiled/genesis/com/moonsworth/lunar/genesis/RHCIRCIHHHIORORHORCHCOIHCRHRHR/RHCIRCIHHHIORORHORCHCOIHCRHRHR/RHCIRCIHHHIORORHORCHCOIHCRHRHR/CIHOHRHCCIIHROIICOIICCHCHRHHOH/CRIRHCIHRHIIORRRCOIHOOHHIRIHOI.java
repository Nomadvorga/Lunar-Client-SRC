package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Stream;
import java.util.stream.Collector.Characteristics;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class CRIRHCIHRHIIORRRCOIHOOHHIRIHOI {
   private CRIRHCIHRHIIORRRCOIHOOHHIRIHOI() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E extends Enum<E>> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(E var0, E... var1) {
      return OOROCIROCCRCIRIRCIRCOHRIORHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumSet.of((E)var0, (E[])var1));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = true
   )
   public static <E extends Enum<E>> RIHOIOIHIIHHORRORRIICOCHRCIIII<E> RIRRCOCOICORRICCOHICCIORRCHOCO(Iterable<E> var0) {
      if (var0 instanceof OOROCIROCCRCIRIRCIRCOHRIORHOOI) {
         return (OOROCIROCCRCIRIRCIRCOHRIORHOOI)var0;
      } else if (var0 instanceof Collection) {
         Collection var3 = (Collection)var0;
         return var3.isEmpty()
            ? RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI()
            : OOROCIROCCRCIRIRCIRCOHRIORHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumSet.copyOf(var3));
      } else {
         Iterator var1 = var0.iterator();
         if (var1.hasNext()) {
            EnumSet var2 = EnumSet.of((E)var1.next());
            CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.addAll(var2, var1);
            return OOROCIROCCRCIRIRCIRCOHRIORHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
         } else {
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         }
      }
   }

   public static <E extends Enum<E>> Collector<E, ?, RIHOIOIHIIHHORRORRIICOCHRCIIII<E>> toImmutableEnumSet() {
      return (Collector<E, ?, RIHOIOIHIIHHORRORRIICOCHRCIIII<E>>)CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROOOHRIHIRRHCHROHIOHHRORICIHI;
   }

   public static <E extends Enum<E>> EnumSet<E> newEnumSet(Iterable<E> var0, Class<E> var1) {
      EnumSet var2 = EnumSet.noneOf(var1);
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var2, var0);
      return var2;
   }

   public static <E> HashSet<E> newHashSet() {
      return new HashSet<>();
   }

   public static <E> HashSet<E> newHashSet(E... var0) {
      HashSet var1 = newHashSetWithExpectedSize(var0.length);
      Collections.addAll(var1, (E[])var0);
      return var1;
   }

   public static <E> HashSet<E> newHashSet(Iterable<? extends E> var0) {
      return var0 instanceof Collection ? new HashSet<>(HCCOHCHROCCHIOOHCORCHCOORICRIO.cast(var0)) : newHashSet(var0.iterator());
   }

   public static <E> HashSet<E> newHashSet(Iterator<? extends E> var0) {
      HashSet var1 = newHashSet();
      CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.addAll(var1, var0);
      return var1;
   }

   public static <E> HashSet<E> newHashSetWithExpectedSize(int var0) {
      return new HashSet<>(RRIOHIIROHIROCIHCICIIHRORCCRRC.capacity(var0));
   }

   public static <E> Set<E> newConcurrentHashSet() {
      return Collections.newSetFromMap(new ConcurrentHashMap<>());
   }

   public static <E> Set<E> newConcurrentHashSet(Iterable<? extends E> var0) {
      Set var1 = newConcurrentHashSet();
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var1, var0);
      return var1;
   }

   public static <E> LinkedHashSet<E> newLinkedHashSet() {
      return new LinkedHashSet<>();
   }

   public static <E> LinkedHashSet<E> newLinkedHashSet(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new LinkedHashSet<>(HCCOHCHROCCHIOOHCORCHCOORICRIO.cast(var0));
      } else {
         LinkedHashSet var1 = newLinkedHashSet();
         OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var1, var0);
         return var1;
      }
   }

   public static <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(int var0) {
      return new LinkedHashSet<>(RRIOHIIROHIROCIHCICIIHRORCCRRC.capacity(var0));
   }

   public static <E extends Comparable> TreeSet<E> newTreeSet() {
      return new TreeSet<>();
   }

   public static <E extends Comparable> TreeSet<E> newTreeSet(Iterable<? extends E> var0) {
      TreeSet var1 = newTreeSet();
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var1, var0);
      return var1;
   }

   public static <E> TreeSet<E> newTreeSet(Comparator<? super E> var0) {
      return new TreeSet<>(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var0
         )
      );
   }

   public static <E> Set<E> newIdentityHashSet() {
      return Collections.newSetFromMap(RRIOHIIROHIROCIHCICIIHRORCCRRC.newIdentityHashMap());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet() {
      return new CopyOnWriteArraySet<>();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet(Iterable<? extends E> var0) {
      Object var1 = var0 instanceof Collection ? HCCOHCHROCCHIOOHCORCHCOORICRIO.cast(var0) : RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(var0);
      return new CopyOnWriteArraySet<>((Collection<? extends E>)var1);
   }

   public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> var0) {
      if (var0 instanceof EnumSet) {
         return EnumSet.complementOf((EnumSet<E>)var0);
      } else {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            !var0.isEmpty(), "collection is empty; use the other version of this method"
         );
         Class var1 = ((Enum)var0.iterator().next()).getDeclaringClass();
         return makeComplementByHand(var0, var1);
      }
   }

   public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> var0, Class<E> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return var0 instanceof EnumSet ? EnumSet.complementOf((EnumSet<E>)var0) : makeComplementByHand(var0, var1);
   }

   private static <E extends Enum<E>> EnumSet<E> makeComplementByHand(Collection<E> var0, Class<E> var1) {
      EnumSet var2 = EnumSet.allOf(var1);
      var2.removeAll(var0);
      return var2;
   }

   @Deprecated
   public static <E> Set<E> newSetFromMap(Map<E, Boolean> var0) {
      return Collections.newSetFromMap(var0);
   }

   public static <E> CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E> ORHIICHHOORORCHROCCICIIICCRHHI(
      final Set<? extends E> var0, final Set<? extends E> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0, "set1"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "set2"
      );
      return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public int size() {
            int var1x = var0.size();

            for (Object var3 : var1) {
               if (!var0.contains(var3)) {
                  var1x++;
               }
            }

            return var1x;
         }

         @Override
         public boolean isEmpty() {
            return var0.isEmpty() && var1.isEmpty();
         }

         @Override
         public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<E>(
               
            ) {
               final Iterator<? extends E> CHOOORRHCICIORORRICRIHOCOICOII = var0.iterator();
               final Iterator<? extends E> CROCHHRICHCRRCRIRROROIIOOCRHIC = var1.iterator();

               @Override
               protected E computeNext() {
                  if (this.CHOOORRHCICIORORRICRIHOCOICOII.hasNext()) {
                     return (E)this.CHOOORRHCICIORORRICRIHOCOICOII.next();
                  } else {
                     while (this.CROCHHRICHCRRCRIRROROIIOOCRHIC.hasNext()) {
                        Object var1x = this.CROCHHRICHCRRCRIRROROIIOOCRHIC.next();
                        if (!var0.contains(var1x)) {
                           return (E)var1x;
                        }
                     }

                     return (E)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
                  }
               }
            };
         }

         @Override
         public Stream<E> stream() {
            return Stream.concat(var0.stream(), var1.stream().filter(var1xx -> !var0.contains(var1xx)));
         }

         @Override
         public Stream<E> parallelStream() {
            return (Stream<E>)this.stream().parallel();
         }

         @Override
         public boolean contains(Object var1x) {
            return var0.contains(var1x) || var1.contains(var1x);
         }

         @Override
         public <S extends Set<E>> S copyInto(S var1x) {
            var1x.addAll(var0);
            var1x.addAll(var1);
            return (S)var1x;
         }

         @Override
         public RIHOIOIHIIHHORRORRIICOCHRCIIII<E> OHCIHICIRRIOCCRHOROCROCOCCHCCR() {
            return new RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>()
               .OOCOCHORHCRCROHCICCHIIRCHCOIIR(var0)
               .OOCOCHORHCRCROHCICCHIIRCHCOIIR(var1)
               .CORHICORIHHCOIHCIIIHCCICHHCIRC();
         }
      };
   }

   public static <E> CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(final Set<E> var0, final Set<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0, "set1"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "set2"
      );
      return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<E>(
               
            ) {
               final Iterator<E> OCCCCRHIOHCRCRIRHRHRRCCHOHCICI = var0.iterator();

               @Override
               protected E computeNext() {
                  while (this.OCCCCRHIOHCRCRIRHRHRRCCHOHCICI.hasNext()) {
                     Object var1x = this.OCCCCRHIOHCRCRIRHRHRRCCHOHCICI.next();
                     if (var1.contains(var1x)) {
                        return (E)var1x;
                     }
                  }

                  return (E)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
               }
            };
         }

         @Override
         public Stream<E> stream() {
            return var0.stream().filter(var1::contains);
         }

         @Override
         public Stream<E> parallelStream() {
            return var0.parallelStream().filter(var1::contains);
         }

         @Override
         public int size() {
            int var1x = 0;

            for (Object var3 : var0) {
               if (var1.contains(var3)) {
                  var1x++;
               }
            }

            return var1x;
         }

         @Override
         public boolean isEmpty() {
            return Collections.disjoint(var1, var0);
         }

         @Override
         public boolean contains(Object var1x) {
            return var0.contains(var1x) && var1.contains(var1x);
         }

         @Override
         public boolean containsAll(Collection<?> var1x) {
            return var0.containsAll(var1x) && var1.containsAll(var1x);
         }
      };
   }

   public static <E> CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E> CCCRIROROCORHRRIIOCIOHRCROIOHH(final Set<E> var0, final Set<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0, "set1"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "set2"
      );
      return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<E>(
               
            ) {
               final Iterator<E> HRHCIIRHOICORCHOIRRHRCHCOCCOIH = var0.iterator();

               @Override
               protected E computeNext() {
                  while (this.HRHCIIRHOICORCHOIRRHRCHCOCCOIH.hasNext()) {
                     Object var1x = this.HRHCIIRHOICORCHOIRRHRCHCOCCOIH.next();
                     if (!var1.contains(var1x)) {
                        return (E)var1x;
                     }
                  }

                  return (E)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
               }
            };
         }

         @Override
         public Stream<E> stream() {
            return var0.stream().filter(var1xx -> !var1.contains(var1xx));
         }

         @Override
         public Stream<E> parallelStream() {
            return var0.parallelStream().filter(var1xx -> !var1.contains(var1xx));
         }

         @Override
         public int size() {
            int var1x = 0;

            for (Object var3 : var0) {
               if (!var1.contains(var3)) {
                  var1x++;
               }
            }

            return var1x;
         }

         @Override
         public boolean isEmpty() {
            return var1.containsAll(var0);
         }

         @Override
         public boolean contains(Object var1x) {
            return var0.contains(var1x) && !var1.contains(var1x);
         }
      };
   }

   public static <E> CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E> RCOORCCHCORROOCRICIICHHOIOROOI(
      final Set<? extends E> var0, final Set<? extends E> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0, "set1"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "set2"
      );
      return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH<E>() {
         @Override
         public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
            final Iterator var1x = var0.iterator();
            final Iterator var2 = var1.iterator();
            return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<E>(
               
            ) {
               @Override
               public E computeNext() {
                  while (var1x.hasNext()) {
                     Object var2x = var1x.next();
                     if (!var1.contains(var2x)) {
                        return (E)var2x;
                     }
                  }

                  while (var2.hasNext()) {
                     Object var1xx = var2.next();
                     if (!var0.contains(var1xx)) {
                        return (E)var1xx;
                     }
                  }

                  return (E)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
               }
            };
         }

         @Override
         public int size() {
            int var1x = 0;

            for (Object var3 : var0) {
               if (!var1.contains(var3)) {
                  var1x++;
               }
            }

            for (Object var5 : var1) {
               if (!var0.contains(var5)) {
                  var1x++;
               }
            }

            return var1x;
         }

         @Override
         public boolean isEmpty() {
            return var0.equals(var1);
         }

         @Override
         public boolean contains(Object var1x) {
            return var0.contains(var1x) ^ var1.contains(var1x);
         }
      };
   }

   public static <E> Set<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Set<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var1
   ) {
      if (var0 instanceof SortedSet) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR((SortedSet<E>)var0, var1);
      } else if (var0 instanceof CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH) {
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = (CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0;
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var3 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, var1
         );
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH<>((Set<E>)var2.RROOCHHORHIHRHRICCIIIIRHRHHOOI, var3);
      } else {
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            )
         );
      }
   }

   public static <E> SortedSet<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      SortedSet<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var1
   ) {
      if (var0 instanceof CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH) {
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = (CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0;
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var3 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, var1
         );
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RCOORCCHCORROOCRICIICHHOIOROOI<>((SortedSet<E>)var2.RROOCHHORHIHRHRICCIIIIRHRHHOOI, var3);
      } else {
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RCOORCCHCORROOCRICIICHHOIOROOI<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            )
         );
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> NavigableSet<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      NavigableSet<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var1
   ) {
      if (var0 instanceof CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH) {
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = (CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0;
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO var3 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, var1
         );
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>((NavigableSet<E>)var2.RROOCHHORHIHRHRICCIIIIRHRHHOOI, var3);
      } else {
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ),
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            )
         );
      }
   }

   public static <B> Set<List<B>> cartesianProduct(List<? extends Set<? extends B>> var0) {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.create(var0);
   }

   @SafeVarargs
   public static <B> Set<List<B>> cartesianProduct(Set<? extends B>... var0) {
      return cartesianProduct(Arrays.asList(var0));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      serializable = false
   )
   public static <E> Set<Set<E>> powerSet(Set<E> var0) {
      return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CRRCORCHIOCRROCCCHRORCOORCCRCI<>(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> Set<Set<E>> combinations(Set<E> var0, final int var1) {
      final IRHCOCCOCCIHRORORCRHOHHRIIOORO var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var0);
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var1, "size");
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 <= var2.size(), "size (%s) must be <= set.size() (%s)", var1, var2.size()
      );
      if (var1 == 0) {
         return RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC(RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI());
      } else {
         return (Set<Set<E>>)(var1 == var2.size()
            ? RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC(var2.CHCIHOOHOIHCIORRRHHCOOORCHHCOI())
            : new AbstractSet<Set<E>>() {
               @Override
               public boolean contains(@Nullable Object var1x) {
                  if (!(var1x instanceof Set)) {
                     return false;
                  } else {
                     Set var2x = (Set)var1x;
                     return var2x.size() == var1 && var2.CHCIHOOHOIHCIORRRHHCOOORCHHCOI().containsAll(var2x);
                  }
               }

               @Override
               public Iterator<Set<E>> iterator() {
                  return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<Set<E>>(
                     
                  ) {
                     final BitSet RICHHRCORCIIRROICCOCCORHIROCHI = new BitSet(var2.size());

                     protected Set<E> computeNext() {
                        if (this.RICHHRCORCIIRROICCOCCORHIROCHI.isEmpty()) {
                           this.RICHHRCORCIIRROICCOCCORHIROCHI.set(0, var1);
                        } else {
                           int var1x = this.RICHHRCORCIIRROICCOCCORHIROCHI.nextSetBit(0);
                           int var2x = this.RICHHRCORCIIRROICCOCCORHIROCHI.nextClearBit(var1x);
                           if (var2x == var2.size()) {
                              return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
                           }

                           this.RICHHRCORCIIRROICCOCCORHIROCHI.set(0, var2x - var1x - 1);
                           this.RICHHRCORCIIRROICCOCCORHIROCHI.clear(var2x - var1x - 1, var2x);
                           this.RICHHRCORCIIRROICCOCCORHIROCHI.set(var2x);
                        }

                        final BitSet var3 = (BitSet)this.RICHHRCORCIIRROICCOCCORHIROCHI.clone();
                        return new AbstractSet<E>() {
                           @Override
                           public boolean contains(@Nullable Object var1x) {
                              Integer var2x = (Integer)var2.get(var1x);
                              return var2x != null && var3.get(var2x);
                           }

                           @Override
                           public Iterator<E> iterator() {
                              return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<E>(
                                 
                              ) {
                                 int i = -1;

                                 @Override
                                 protected E computeNext() {
                                    this.i = var3.nextSetBit(this.i + 1);
                                    return (E)(this.i == -1
                                       ? this.CRCROHRCORCCHIIORHCRIIRRRRCOCC()
                                       : var2.CHCIHOOHOIHCIORRRHHCOOORCHHCOI().OIHHHCRIOOIRRCHCOCOORRIROIIRIC().get(this.i));
                                 }
                              };
                           }

                           @Override
                           public int size() {
                              return var1;
                           }
                        };
                     }
                  };
               }

               @Override
               public int size() {
                  return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.binomial(
                     var2.size(), var1
                  );
               }

               @Override
               public String toString() {
                  return "Sets.combinations(" + var2.CHCIHOOHOIHCIORRRHHCOOORCHHCOI() + ", " + var1 + ")";
               }
            });
      }
   }

   static int hashCodeImpl(Set<?> var0) {
      int var1 = 0;

      for (Object var3 : var0) {
         var1 += var3 != null ? var3.hashCode() : 0;
         var1 = ~(~var1);
      }

      return var1;
   }

   static boolean equalsImpl(Set<?> var0, @Nullable Object var1) {
      if (var0 == var1) {
         return true;
      } else if (var1 instanceof Set) {
         Set var2 = (Set)var1;

         try {
            return var0.size() == var2.size() && var0.containsAll(var2);
         } catch (ClassCastException | NullPointerException var4) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static <E> NavigableSet<E> unmodifiableNavigableSet(NavigableSet<E> var0) {
      return (NavigableSet<E>)(!(var0 instanceof OCIOOCROCHIRCORROHHROCCIIOHOOI)
            && !(var0 instanceof CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR)
         ? new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<>(var0)
         : var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> NavigableSet<E> synchronizedNavigableSet(NavigableSet<E> var0) {
      return CCHRIRHIHICCROIHCIROCHHHIIOOOO.navigableSet(var0);
   }

   static boolean removeAllImpl(Set<?> var0, Iterator<?> var1) {
      boolean var2 = false;

      while (var1.hasNext()) {
         var2 |= var0.remove(var1.next());
      }

      return var2;
   }

   static boolean removeAllImpl(Set<?> var0, Collection<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      if (var1 instanceof CICCCORRCIIORIRHIRRCORRRCOIHCC) {
         var1 = ((CICCCORRCIIORIRHIRRCORRRCOIHCC)var1).elementSet();
      }

      return var1 instanceof Set && var1.size() > var0.size()
         ? CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.removeAll(var0.iterator(), (Collection<?>)var1)
         : removeAllImpl(var0, var1.iterator());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <K extends Comparable<? super K>> NavigableSet<K> RHCIRCIHHHIORORHORCHCOIHCRHRHR(NavigableSet<K> var0, IROOHRICRICIIIIIRHOHCRRRICHORO<K> var1) {
      if (var0.comparator() != null
         && var0.comparator() != RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI()
         && var1.hasLowerBound()
         && var1.hasUpperBound()) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var0.comparator().compare(var1.lowerEndpoint(), var1.upperEndpoint()) <= 0,
            "set is using a custom comparator which is inconsistent with the natural ordering."
         );
      }

      if (var1.hasLowerBound() && var1.hasUpperBound()) {
         return (NavigableSet<K>)var0.subSet(
            var1.lowerEndpoint(),
            var1.RCCRICCIOCIOHORORORHHHIIHRRRHO() == CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED,
            var1.upperEndpoint(),
            var1.CORCCIRRICIOIRROIICOCROHROHORR() == CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED
         );
      } else if (var1.hasLowerBound()) {
         return (NavigableSet<K>)var0.tailSet(var1.lowerEndpoint(), var1.RCCRICCIOCIOHORORORHHHIIHRRRHO() == CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED);
      } else {
         return (NavigableSet<K>)(var1.hasUpperBound()
            ? var0.headSet(var1.upperEndpoint(), var1.CORCCIRRICIOIRROIICOCROHROHORR() == CIICOCHROOOORCCICIOIOHIOCCROHR.CLOSED)
            : com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            ));
      }
   }

   private static class CCCRIROROCORHRRIIOCIOHRCROIOHH<E> extends HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> implements Set<E> {
      CCCRIROROCORHRRIIOCIOHRCROIOHH(
         Set<E> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var2
      ) {
         super(var1, var2);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.equalsImpl(this, var1);
      }

      @Override
      public int hashCode() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.hashCodeImpl(this);
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static class CIHOHRHCCIIHROIICOIICCHCHRHHOH<E> extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RCOORCCHCORROOCRICIICHHOIOROOI<E> implements NavigableSet<E> {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         NavigableSet<E> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var2
      ) {
         super(var1, var2);
      }

      NavigableSet<E> unfiltered() {
         return (NavigableSet<E>)this.RROOCHHORHIHRHRICCIIIIRHRHHOOI;
      }

      @Nullable
      @Override
      public E lower(E var1) {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.unfiltered().headSet((E)var1, false).descendingIterator(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, null
         );
      }

      @Nullable
      @Override
      public E floor(E var1) {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.unfiltered().headSet((E)var1, true).descendingIterator(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, null
         );
      }

      @Override
      public E ceiling(E var1) {
         return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.unfiltered().tailSet((E)var1, true), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, null
         );
      }

      @Override
      public E higher(E var1) {
         return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.unfiltered().tailSet((E)var1, false), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR, null
         );
      }

      @Override
      public E pollFirst() {
         return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.unfiltered(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public E pollLast() {
         return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.unfiltered().descendingSet(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public NavigableSet<E> descendingSet() {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.unfiltered().descendingSet(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public Iterator<E> descendingIterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.unfiltered().descendingIterator(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public E last() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.unfiltered().descendingIterator(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.unfiltered().subSet((E)var1, var2, (E)var3, var4), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR
         );
      }

      @Override
      public NavigableSet<E> headSet(E var1, boolean var2) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.unfiltered().headSet((E)var1, var2), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }

      @Override
      public NavigableSet<E> tailSet(E var1, boolean var2) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.unfiltered().tailSet((E)var1, var2), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR);
      }
   }

   private static final class CRRCORCHIOCRROCCCHRORCOORCCRCI<E> extends AbstractSet<Set<E>> {
      final IRHCOCCOCCIHRORORCRHOHHRIIOORO<E, Integer> CIHIOHOHIRHOCOICIOIHCOOIHOIHIH;

      CRRCORCHIOCRROCCCHRORCOORCCRCI(Set<E> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var1.size() <= 30, "Too many elements to create power set: %s > 30", var1.size()
         );
         this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH = RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var1);
      }

      @Override
      public int size() {
         return 1 << this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH.size();
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public Iterator<Set<E>> iterator() {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI<Set<E>>(
            this.size()
         ) {
            protected Set<E> get(int var1) {
               return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CRROROCORRCIRRHIIORHICIRIHICIH<>(
                  CRRCORCHIOCRROCCCHRORCOORCCRCI.this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH, var1
               );
            }
         };
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         if (var1 instanceof Set) {
            Set var2 = (Set)var1;
            return this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH.CHCIHOOHOIHCIORRRHHCOOORCHHCOI().containsAll(var2);
         } else {
            return false;
         }
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CRRCORCHIOCRROCCCHRORCOORCCRCI) {
            CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2 = (CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CRRCORCHIOCRROCCCHRORCOORCCRCI)var1;
            return this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH.equals(var2.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH);
         } else {
            return super.equals(var1);
         }
      }

      @Override
      public int hashCode() {
         return this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH.CHCIHOOHOIHCIORRRHHCOOORCHHCOI().hashCode() << this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH.size() - 1;
      }

      @Override
      public String toString() {
         return "powerSet(" + this.CIHIOHOHIRHOCOICIOIHCOOIHOIHIH + ")";
      }
   }

   private static final class CRROROCORRCIRRHIIORHICIRIHICIH<E> extends AbstractSet<E> {
      private final IRHCOCCOCCIHRORORCRHOHHRIIOORO<E, Integer> OCHHRIRIRCCHHIRHRIRHOICHIRRCCO;
      private final int HCCRHOIHHICCOHOIHRCHOCIROOOICO;

      CRROROCORRCIRRHIIORHICIRIHICIH(IRHCOCCOCCIHRORORCRHOHHRIIOORO<E, Integer> var1, int var2) {
         this.OCHHRIRIRCCHHIRHRIRHOICHIRRCCO = var1;
         this.HCCRHOIHHICCOHOIHRCHOCIROOOICO = var2;
      }

      @Override
      public Iterator<E> iterator() {
         return new HIIRRCRRCIICRRIRICCOHRROHIOICO<E>() {
            final CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> HOOICRCCCRORICRICCOIHRCIHCHOCC = CRROROCORRCIRRHIIORHICIRIHICIH.this.OCHHRIRIRCCHHIRHRIRHOICHIRRCCO
               .CHCIHOOHOIHCIORRRHHCOOORCHHCOI()
               .OIHHHCRIOOIRRCHCOCOORRIROIIRIC();
            int remainingSetBits = CRROROCORRCIRRHIIORHICIRIHICIH.this.HCCRHOIHHICCOHOIHRCHOCIROOOICO;

            @Override
            public boolean hasNext() {
               return this.remainingSetBits != 0;
            }

            @Override
            public E next() {
               int var1 = Integer.numberOfTrailingZeros(this.remainingSetBits);
               if (var1 == 32) {
                  throw new NoSuchElementException();
               } else {
                  this.remainingSetBits &= ~(1 << var1);
                  return this.HOOICRCCCRORICRICCOIHRCIHCHOCC.get(var1);
               }
            }
         };
      }

      @Override
      public int size() {
         return Integer.bitCount(this.HCCRHOIHHICCOHOIHRCHOCIROOOICO);
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         Integer var2 = this.OCHHRIRIRCCHHIRHRIRHOICHIRRCCO.get(var1);
         return var2 != null && (this.HCCRHOIHHICCOHOIHRCHOCIROOOICO & 1 << var2) != 0;
      }
   }

   public abstract static class OCHHHRRCORHOOIICIROCOCIORICCOH<E> extends AbstractSet<E> {
      private OCHHHRRCORHOOIICIROCOCIORICCOH() {
      }

      public RIHOIOIHIIHHORRORRIICOCHRCIIII<E> OHCIHICIRRIOCCRHOROCROCOCCHCCR() {
         return RIHOIOIHIIHHORRORRIICOCHRCIIII.IICORCHRCRCHRIRHCRRORIIRORCHCC(this);
      }

      @CanIgnoreReturnValue
      public <S extends Set<E>> S copyInto(S var1) {
         var1.addAll(this);
         return (S)var1;
      }

      @Deprecated
      @CanIgnoreReturnValue
      @Override
      public final boolean add(E var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @CanIgnoreReturnValue
      @Override
      public final boolean remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @CanIgnoreReturnValue
      @Override
      public final boolean addAll(Collection<? extends E> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @CanIgnoreReturnValue
      @Override
      public final boolean removeAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @CanIgnoreReturnValue
      @Override
      public final boolean removeIf(Predicate<? super E> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @CanIgnoreReturnValue
      @Override
      public final boolean retainAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @Override
      public final void clear() {
         throw new UnsupportedOperationException();
      }

      public abstract HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static class ORHIICHHOORORCHROCCICIIICCRHHI<E> extends CCOCOHOCHICRCRIIHROCRCHROICICH<E> {
      private final NavigableSet<E> ORRIRRCIIORRICRHHROIOCCRORRHHI;

      ORHIICHHOORORCHROCCICIIICCRHHI(NavigableSet<E> var1) {
         this.ORRIRRCIIORRICRHHROIOCCRORRHHI = var1;
      }

      @Override
      protected NavigableSet<E> delegate() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI;
      }

      @Override
      public E lower(E var1) {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.higher((E)var1);
      }

      @Override
      public E floor(E var1) {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.ceiling((E)var1);
      }

      @Override
      public E ceiling(E var1) {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.floor((E)var1);
      }

      @Override
      public E higher(E var1) {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.lower((E)var1);
      }

      @Override
      public E pollFirst() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.pollLast();
      }

      @Override
      public E pollLast() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.pollFirst();
      }

      @Override
      public NavigableSet<E> descendingSet() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI;
      }

      @Override
      public Iterator<E> descendingIterator() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.iterator();
      }

      @Override
      public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.subSet((E)var3, var4, (E)var1, var2).descendingSet();
      }

      @Override
      public SortedSet<E> subSet(E var1, E var2) {
         return this.standardSubSet((E)var1, (E)var2);
      }

      @Override
      public NavigableSet<E> headSet(E var1, boolean var2) {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.tailSet((E)var1, var2).descendingSet();
      }

      @Override
      public SortedSet<E> headSet(E var1) {
         return this.standardHeadSet((E)var1);
      }

      @Override
      public NavigableSet<E> tailSet(E var1, boolean var2) {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.headSet((E)var1, var2).descendingSet();
      }

      @Override
      public SortedSet<E> tailSet(E var1) {
         return this.standardTailSet((E)var1);
      }

      @Override
      public Comparator<? super E> comparator() {
         Comparator var1 = this.ORRIRRCIIORRICRHHROIOCCRORRHHI.comparator();
         return var1 == null
            ? RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI().ROORHHOHIRRIOCOIRCORRRICIOROCH()
            : CRORHCOICCROICICCIOHROHOCIROOR(var1);
      }

      private static <T> RIIRCHROICOICIIOHCRRRIRRROCORI<T> CRORHCOICCROICICCIOHROHOCIROOR(Comparator<T> var0) {
         return RIIRCHROICOICIIOHCRRRIRRROCORI.COCRRIIORICRHHIIIIORHRCHRIOCHR(var0).ROORHHOHIRRIOCOIRCORRRICIOROCH();
      }

      @Override
      public E first() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.last();
      }

      @Override
      public E last() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.first();
      }

      @Override
      public Iterator<E> iterator() {
         return this.ORRIRRCIIORRICRHHROIOCCRORRHHI.descendingIterator();
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray(var1);
      }

      @Override
      public String toString() {
         return this.standardToString();
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<E> extends IOIRHRCORCORHCHIIIOOCHIRICCCRC<List<E>> implements Set<List<E>> {
      private final transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<RIHOIOIHIIHHORRORRIICOCHRCIIII<E>> COHIRHHIHHOIORHCICHROICOOCIHCI;
      private final transient CRORHCOICCROICICCIOHROHOCIROOR<E> CRCOROOHHIHCHOOIOCOOOOOIIIOORC;

      static <E> Set<List<E>> create(List<? extends Set<? extends E>> var0) {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = new CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.size());

         for (Set var3 : var0) {
            RIHOIOIHIIHHORRORRIICOCHRCIIII var4 = RIHOIOIHIIHHORRORRIICOCHRCIIII.IICORCHRCRCHRIRHCRRORIIRORCHCC(var3);
            if (var4.isEmpty()) {
               return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
            }

            var1.RHCRORHHHHHOOICIOORORRHCIHOCII(var4);
         }

         final CIIRCOCIRRROCRCICORRRIOCRRIRRC var5 = var1.IRICRCRCICCCCCROOCOOCOHRIORHRC();
         CIIRCOCIRRROCRCICORRRIOCRRIRRC var6 = new CIIRCOCIRRROCRCICORRRIOCRRIRRC<List<E>>() {
            @Override
            public int size() {
               return var5.size();
            }

            public List<E> get(int var1) {
               return ((RIHOIOIHIIHHORRORRIICOCHRCIIII)var5.get(var1)).OIHHHCRIOOIRRCHCOCOORRIROIIRIC();
            }

            @Override
            boolean isPartialView() {
               return true;
            }
         };
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var5, new CRORHCOICCROICICCIOHROHOCIROOR<>(var6));
      }

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(CIIRCOCIRRROCRCICORRRIOCRRIRRC<RIHOIOIHIIHHORRORRIICOCHRCIIII<E>> var1, CRORHCOICCROICICCIOHROHOCIROOR<E> var2) {
         this.COHIRHHIHHOIORHCICHROICOOCIHCI = var1;
         this.CRCOROOHHIHCHOOIOCOOOOOIIIOORC = var2;
      }

      @Override
      protected Collection<List<E>> delegate() {
         return this.CRCOROOHHIHCHOOIOCOOOOOIIIOORC;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OROIHROHIRIOOOCCICOOOICHRCOCHI) {
            CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
            return this.COHIRHHIHHOIORHCICHROICOOCIHCI.equals(var2.COHIRHHIHHOIORHCICHROICOOCIHCI);
         } else {
            return super.equals(var1);
         }
      }

      @Override
      public int hashCode() {
         int var1 = this.size() - 1;

         for (int var2 = 0; var2 < this.COHIRHHIHHOIORHCICHROICOOCIHCI.size(); var2++) {
            var1 *= 31;
            var1 = ~(~var1);
         }

         int var6 = 1;
         HIIRRCRRCIICRRIRICCOHRROHIOICO var3 = this.COHIRHHIHHOIORHCICHROICOOCIHCI.COCHRCIRHHRCROOORIHRCIRHRHHCIH();

         while (var3.hasNext()) {
            Set var4 = (Set)var3.next();
            var6 = 31 * var6 + this.size() / var4.size() * var4.hashCode();
            var6 = ~(~var6);
         }

         var6 += var1;
         return ~(~var6);
      }
   }

   private static class RCOORCCHCORROOCRICIICHHOIOROOI<E> extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH<E> implements SortedSet<E> {
      RCOORCCHCORROOCRICIICHHOIOROOI(
         SortedSet<E> var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var2
      ) {
         super(var1, var2);
      }

      @Override
      public Comparator<? super E> comparator() {
         return ((SortedSet)this.RROOCHHORHIHRHRICCIIIIRHRHHOOI).comparator();
      }

      @Override
      public SortedSet<E> subSet(E var1, E var2) {
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RCOORCCHCORROOCRICIICHHOIOROOI<>(
            ((SortedSet)this.RROOCHHORHIHRHRICCIIIIRHRHHOOI).subSet((E)var1, (E)var2), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR
         );
      }

      @Override
      public SortedSet<E> headSet(E var1) {
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RCOORCCHCORROOCRICIICHHOIOROOI<>(
            ((SortedSet)this.RROOCHHORHIHRHRICCIIIIRHRHHOOI).headSet((E)var1), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR
         );
      }

      @Override
      public SortedSet<E> tailSet(E var1) {
         return new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RCOORCCHCORROOCRICIICHHOIOROOI<>(
            ((SortedSet)this.RROOCHHORHIHRHRICCIIIIRHRHHOOI).tailSet((E)var1), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR
         );
      }

      @Override
      public E first() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.RROOCHHORHIHRHRICCIIIIRHRHHOOI.iterator(), this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR
         );
      }

      @Override
      public E last() {
         SortedSet var1 = (SortedSet)this.RROOCHHORHIHRHRICCIIIIRHRHHOOI;

         while (true) {
            Object var2 = var1.last();
            if (this.IRHOOOCORCIHOCCCOCOOHOHRROIHRR.apply((E)var2)) {
               return (E)var2;
            }

            var1 = var1.headSet(var2);
         }
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<E extends Enum<E>> {
      static final Collector<Enum<?>, ?, RIHOIOIHIIHHORRORRIICOCHRCIIII<? extends Enum<?>>> OROOOHRIHIRRHCHROHIOHHRORICIHI = Collector.of(
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR::new,
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR::add,
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR::RHCIRCIHHHIORORHORCHCOIHCRHRHR,
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR::RRCRCIHCCRHIORHRHROOIRIHIIORRC,
         Characteristics.UNORDERED
      );
      @Nullable
      private EnumSet<E> set;

      void add(E var1) {
         if (this.set == null) {
            this.set = EnumSet.of((E)var1);
         } else {
            this.set.add((E)var1);
         }
      }

      CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> var1
      ) {
         if (this.set == null) {
            return var1;
         } else if (var1.set == null) {
            return this;
         } else {
            this.set.addAll(var1.set);
            return this;
         }
      }

      RIHOIOIHIIHHORRORRIICOCHRCIIII<E> RRCRCIHCCRHIORHRHROOIRIHIIORRC() {
         return this.set == null
            ? RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI()
            : OOROCIROCCRCIRIRCIRCOHRIORHOOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.set);
      }
   }

   abstract static class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<E> extends AbstractSet<E> {
      @Override
      public boolean removeAll(Collection<?> var1) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.removeAllImpl(this, var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return super.retainAll(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            )
         );
      }
   }

   static final class RORCHCRHRCIRHCHROIRCOCCICRHOIR<E> extends OHOIRHHIIHOICOHCOCICHIOHICCCOH<E> implements Serializable, NavigableSet<E> {
      private final NavigableSet<E> HCCRIOIIRRRCCICROIORROIHOIIOHH;
      private final SortedSet<E> CICHOHRROROHIHCHRHIRHHHCCHHORR;
      @Nullable
      private transient CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<E> CIOHHRRHHHICHIOCCIIHIIHROOIIOH;
      private static final long RRCIHIHCCCRIHOCRIRHHHOIHIIIHCC = 0L;

      RORCHCRHRCIRHCHROIRCOCCICRHOIR(NavigableSet<E> var1) {
         this.HCCRIOIIRRRCCICROIORROIHOIIOHH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.CICHOHRROROHIHCHRHIRHHHCCHHORR = Collections.unmodifiableSortedSet(var1);
      }

      @Override
      protected SortedSet<E> delegate() {
         return this.CICHOHRROROHIHCHRHIRHHHCCHHORR;
      }

      @Override
      public boolean removeIf(Predicate<? super E> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public Stream<E> stream() {
         return this.HCCRIOIIRRRCCICROIORROIHOIIOHH.stream();
      }

      @Override
      public Stream<E> parallelStream() {
         return this.HCCRIOIIRRRCCICROIORROIHOIIOHH.parallelStream();
      }

      @Override
      public void forEach(Consumer<? super E> var1) {
         this.HCCRIOIIRRRCCICROIORROIHOIIOHH.forEach(var1);
      }

      @Override
      public E lower(E var1) {
         return this.HCCRIOIIRRRCCICROIORROIHOIIOHH.lower((E)var1);
      }

      @Override
      public E floor(E var1) {
         return this.HCCRIOIIRRRCCICROIORROIHOIIOHH.floor((E)var1);
      }

      @Override
      public E ceiling(E var1) {
         return this.HCCRIOIIRRRCCICROIORROIHOIIOHH.ceiling((E)var1);
      }

      @Override
      public E higher(E var1) {
         return this.HCCRIOIIRRRCCICROIORROIHOIIOHH.higher((E)var1);
      }

      @Override
      public E pollFirst() {
         throw new UnsupportedOperationException();
      }

      @Override
      public E pollLast() {
         throw new UnsupportedOperationException();
      }

      @Override
      public NavigableSet<E> descendingSet() {
         CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var1 = this.CIOHHRRHHHICHIOCCIIHIIHROOIIOH;
         if (var1 == null) {
            var1 = this.CIOHHRRHHHICHIOCCIIHIIHROOIIOH = new CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<>(
               this.HCCRIOIIRRRCCICROIORROIHOIIOHH.descendingSet()
            );
            var1.CIOHHRRHHHICHIOCCIIHIIHROOIIOH = this;
         }

         return var1;
      }

      @Override
      public Iterator<E> descendingIterator() {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(this.HCCRIOIIRRRCCICROIORROIHOIIOHH.descendingIterator());
      }

      @Override
      public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.unmodifiableNavigableSet(this.HCCRIOIIRRRCCICROIORROIHOIIOHH.subSet((E)var1, var2, (E)var3, var4));
      }

      @Override
      public NavigableSet<E> headSet(E var1, boolean var2) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.unmodifiableNavigableSet(this.HCCRIOIIRRRCCICROIORROIHOIIOHH.headSet((E)var1, var2));
      }

      @Override
      public NavigableSet<E> tailSet(E var1, boolean var2) {
         return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.unmodifiableNavigableSet(this.HCCRIOIIRRRCCICROIORROIHOIIOHH.tailSet((E)var1, var2));
      }
   }
}
