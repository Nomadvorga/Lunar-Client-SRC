package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotMock;
import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public abstract class CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> extends IIRRCOIICHHCIOHHOOIOHIHIHHCHCR<K, V> implements Serializable {
   final transient IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, ? extends OCIOOCROCHIRCORROHHROCCIIOHOOI<V>> CORIICHICCICRRHIHOIICIHCIIRIIO;
   final transient int CCIHIIHOIOOHIIICHOICCOIIRORHOC;
   private static final long IHCRIOORRCHICOOHIHRHCOORCHOHCO = 0L;

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> IIHORORRCOHICRRCHHIOCCIIROIOOI() {
      return CCORRCCHRRIICROHOOHOICHRHCHRCI.HOOHOHHICCCHHIICCCCCORIOOROROI();
   }

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(K var0, V var1) {
      return CCORRCCHRRIICROHOOHOICHRHCHRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH((K)var0, (V)var1);
   }

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> CCCRIROROCORHRRIIOCIOHRCROIOHH(K var0, V var1, K var2, V var3) {
      return CCORRCCHRRIICROHOOHOICHRHCHRCI.ORHIICHHOORORCHROCCICIIICCRHHI((K)var0, (V)var1, (K)var2, (V)var3);
   }

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> CCCRIROROCORHRRIIOCIOHRCROIOHH(K var0, V var1, K var2, V var3, K var4, V var5) {
      return CCORRCCHRRIICROHOOHOICHRHCHRCI.ORHIICHHOORORCHROCCICIIICCRHHI((K)var0, (V)var1, (K)var2, (V)var3, (K)var4, (V)var5);
   }

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> CCCRIROROCORHRRIIOCIOHRCROIOHH(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      return CCORRCCHRRIICROHOOHOICHRHCHRCI.ORHIICHHOORORCHROCCICIIICCRHHI((K)var0, (V)var1, (K)var2, (V)var3, (K)var4, (V)var5, (K)var6, (V)var7);
   }

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> CCCRIROROCORHRRIIOCIOHRCROIOHH(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9
   ) {
      return CCORRCCHRRIICROHOOHOICHRHCHRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
         (K)var0, (V)var1, (K)var2, (V)var3, (K)var4, (V)var5, (K)var6, (V)var7, (K)var8, (V)var9
      );
   }

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> HRHIIIIHHOIOCCIORHHHHIIORCOOIC() {
      return new CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>();
   }

   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var0) {
      if (var0 instanceof CRRIOOIOHICROIIHOROHOCRIRHRRHC) {
         CRRIOOIOHICROIIHOROHOCRIRHRRHC var1 = (CRRIOOIOHICROIIHOROHOCRIRHRRHC)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      }

      return CCORRCCHRRIICROHOOHOICHRHCHRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <K, V> CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> RROHRHCCHOHRRRCIOHHIICIRHRICCC(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      return CCORRCCHRRIICROHOOHOICHRHCHRCI.CIICOCHROOOORCCICIOIOHIOCCROHR(var0);
   }

   CRRIOOIOHICROIIHOROHOCRIRHRRHC(IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, ? extends OCIOOCROCHIRCORROHHROCCIIOHOOI<V>> var1, int var2) {
      this.CORIICHICCICRRHIHOIICIHCIIRIIO = var1;
      this.CCIHIIHOIOOHIIICHOICCOIIRORHOC = var2;
   }

   @Deprecated
   @CanIgnoreReturnValue
   public OCIOOCROCHIRCORROHHROCCIIOHOOI<V> HHRCRRIRHRIHRCIICHHIOIRCRHORHI(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   public OCIOOCROCHIRCORROHHROCCIIOHOOI<V> OROIHROHIRIOOOCCICOOOICHRCOCHI(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public void clear() {
      throw new UnsupportedOperationException();
   }

   public abstract OCIOOCROCHIRCORROHHROCCIIOHOOI<V> HIRROIOHCHRHCRIHOOOHRRCIICOICR(K var1);

   public abstract CRRIOOIOHICROIIHOROHOCRIRHRRHC<V, K> ICOCCIRCCHCIHOOHOOCHIHIORRHCIH();

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public boolean put(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public boolean putAll(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public boolean remove(Object var1, Object var2) {
      throw new UnsupportedOperationException();
   }

   boolean isPartialView() {
      return this.CORIICHICCICRRHIHOIICIHCIIRIIO.isPartialView();
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.CORIICHICCICRRHIHOIICIHCIIRIIO.containsKey(var1);
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return var1 != null && super.containsValue(var1);
   }

   @Override
   public int size() {
      return this.CCIHIIHOIOOHIIICHOICCOIIRORHOC;
   }

   public RIHOIOIHIIHHORRORRIICOCHRCIIII<K> CHCIHOOHOIHCIORRRHHCOOORCHHCOI() {
      return this.CORIICHICCICRRHIHOIICIHCIIRIIO.CHCIHOOHOIHCIORRRHHCOOORCHHCOI();
   }

   @Override
   Set<K> createKeySet() {
      throw new AssertionError("unreachable");
   }

   public IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, Collection<V>> HCRCHHHOHCCCRRCIHIICHIRRCCRCCH() {
      return (IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, Collection<V>>)this.CORIICHICCICRRHIHOIICIHCIIRIIO;
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      throw new AssertionError("should never be called");
   }

   public OCIOOCROCHIRCORROHHROCCIIOHOOI<Entry<K, V>> RRIIRCCCICROCRORHIIORCIORCHRIH() {
      return (OCIOOCROCHIRCORROHHROCCIIOHOOI<Entry<K, V>>)super.entries();
   }

   OCIOOCROCHIRCORROHHROCCIIOHOOI<Entry<K, V>> IRROIOICOHOHRCIIROCOIOOOOOOCHH() {
      return new CRRIOOIOHICROIIHOROHOCRIRHRRHC.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(this);
   }

   HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>> OCRHIRRHCIOCCIHRHHCIHCROCICOHC() {
      return new HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>>() {
         final Iterator<? extends Entry<K, ? extends OCIOOCROCHIRCORROHHROCCIIOHOOI<V>>> OOOOIHICICCIICOCRRCOCIOOOICRHO = CRRIOOIOHICROIIHOROHOCRIRHRRHC.this.CORIICHICCICRRHIHOIICIHCIIRIIO
            .RIHHICCOOHIORIHCOHCHROOCORIOOR()
            .COCHRCIRHHRCROOORIHRCIRHRHHCIH();
         K currentKey = (K)null;
         Iterator<V> valueItr = CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.HIHHRIOIIHCRRRCOIOCHHIRCHCIOCI();

         @Override
         public boolean hasNext() {
            return this.valueItr.hasNext() || this.OOOOIHICICCIICOCRRCOCIOOOICRHO.hasNext();
         }

         public Entry<K, V> next() {
            if (!this.valueItr.hasNext()) {
               Entry var1 = this.OOOOIHICICCIICOCRRCOCIOOOICRHO.next();
               this.currentKey = (K)var1.getKey();
               this.valueItr = ((OCIOOCROCHIRCORROHHROCCIIOHOOI)var1.getValue()).COCHRCIRHHRCROOORIHRCIRHRHHCIH();
            }

            return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(this.currentKey, this.valueItr.next());
         }
      };
   }

   @Override
   Spliterator<Entry<K, V>> entrySpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.flatMap(this.HCRCHHHOHCCCRRCIHIICHIRRCCRCCH().RIHHICCOOHIORIHCOHCHROOCORIOOR().spliterator(), var0 -> {
         Object var1 = var0.getKey();
         Collection var2 = var0.getValue();
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(var2.spliterator(), var1x -> RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var1, (V)var1x));
      }, 64 | (this instanceof RHCRHIRRCHRHCHHRIIRICOCOIIOCOO ? 1 : 0), (long)this.size());
   }

   @Override
   public void forEach(BiConsumer<? super K, ? super V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.HCRCHHHOHCCCRRCIHIICHIRRCCRCCH().forEach((var1x, var2) -> var2.forEach(var2x -> var1.accept(var1x, var2x)));
   }

   public IOOHCHICHCOIIOOIIHIOHIIIHCCCII<K> HHCOCRHCHRROHIRHHHOCRRIRIIHIOH() {
      return (IOOHCHICHCOIIOOIIHIOHIIIHCCCII<K>)super.OCIRRCOHHIRRCCIROHRIHCRCICHIII();
   }

   IOOHCHICHCOIIOOIIHIOHIIIHCCCII<K> CRCIIIOCRHCHRCOOROCRROHRIIOCOO() {
      return new CRRIOOIOHICROIIHOROHOCRIRHRRHC.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   public OCIOOCROCHIRCORROHHROCCIIOHOOI<V> RRHCCHCCIRRCOHOCICOHIHROCHCRIO() {
      return (OCIOOCROCHIRCORROHHROCCIIOHOOI<V>)super.values();
   }

   OCIOOCROCHIRCORROHHROCCIIOHOOI<V> CHIHHOCIHCCCRRHRHICRIROHHIIRHC() {
      return new CRRIOOIOHICROIIHOROHOCRIRHRRHC.RCOORCCHCORROOCRICIICHHOIOROOI<>(this);
   }

   HIIRRCRRCIICRRIRICCOHRROHIOICO<V> RIRIOCORIRHRRIIHICRRCCOOIRCHIO() {
      return new HIIRRCRRCIICRRIRICCOHRROHIOICO<V>() {
         Iterator<? extends OCIOOCROCHIRCORROHHROCCIIOHOOI<V>> valueCollectionItr = CRRIOOIOHICROIIHOROHOCRIRHRRHC.this.CORIICHICCICRRHIHOIICIHCIIRIIO
            .RRHCCHCCIRRCOHOCICOHIHROCHCRIO()
            .COCHRCIRHHRCROOORIHRCIRHRHHCIH();
         Iterator<V> valueItr = CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.HIHHRIOIIHCRRRCOIOCHHIRCHCIOCI();

         @Override
         public boolean hasNext() {
            return this.valueItr.hasNext() || this.valueCollectionItr.hasNext();
         }

         @Override
         public V next() {
            if (!this.valueItr.hasNext()) {
               this.valueItr = this.valueCollectionItr.next().COCHRCIRHHRCROOORIHRCIRHRHHCIH();
            }

            return this.valueItr.next();
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final class CCCRIROROCORHRRIIOCIOHRCROIOHH implements Serializable {
      final CRRIOOIOHICROIIHOROHOCRIRHRRHC<?, ?> IHOHOIOCROCHIROHHORCRROORRCRRO;

      CCCRIROROCORHRRIIOCIOHRCROIOHH(CRRIOOIOHICROIIHOROHOCRIRHRRHC<?, ?> var1) {
         this.IHOHOIOCROCHIROHHORCRROORRCRRO = var1;
      }

      Object readResolve() {
         return this.IHOHOIOCROCHIROHHORCRROORRCRRO.HHCOCRHCHRROHIRHHHOCRRIRIIHIOH();
      }
   }

   class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends IOOHCHICHCOIIOOIIHIOHIIIHCCCII<K> {
      @Override
      public boolean contains(@Nullable Object var1) {
         return CRRIOOIOHICROIIHOROHOCRIRHRRHC.this.containsKey(var1);
      }

      @Override
      public int count(@Nullable Object var1) {
         Collection var2 = CRRIOOIOHICROIIHOROHOCRIRHRRHC.this.CORIICHICCICRRHIHOIICIHCIIRIIO.get(var1);
         return var2 == null ? 0 : var2.size();
      }

      @Override
      public RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HICHHHRCCORHRHIRRCIOCRRHRIROHH() {
         return CRRIOOIOHICROIIHOROHOCRIRHRRHC.this.CHCIHOOHOIHCIORRRHHCOOORCHHCOI();
      }

      @Override
      public int size() {
         return CRRIOOIOHICROIIHOROHOCRIRHRRHC.this.size();
      }

      @Override
      CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K> IICOIRIHRICIICRCCOIIROCCHRHOCC(int var1) {
         Entry var2 = CRRIOOIOHICROIIHOROHOCRIRHRRHC.this.CORIICHICCICRRHIHOIICIHCIIRIIO
            .RIHHICCOOHIORIHCOHCHROOCORIOOR()
            .OIHHHCRIOOIRRCHCOCOORRIROIIRIC()
            .get(var1);
         return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((K)var2.getKey(), ((Collection)var2.getValue()).size());
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      @Override
      Object writeReplace() {
         return new CRRIOOIOHICROIIHOROHOCRIRHRRHC.CCCRIROROCORHRRIIOCIOHRCROIOHH(CRRIOOIOHICROIIHOROHOCRIRHRRHC.this);
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static class ORHIICHHOORORCHROCCICIIICCRHHI {
      static final HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<CRRIOOIOHICROIIHOROHOCRIRHRRHC> IHIICRRHCHCIRIICIRCIHCRIROHCCC = HCCHCHCCOHIICIORIRORRIRRHIHROH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         CRRIOOIOHICROIIHOROHOCRIRHRRHC.class, "map"
      );
      static final HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<CRRIOOIOHICROIIHOROHOCRIRHRRHC> HRICCHOHHRIOROOHHIOCIIRORICHRR = HCCHCHCCOHIICIORIRORRIRRHIHROH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         CRRIOOIOHICROIIHOROHOCRIRHRRHC.class, "size"
      );
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> extends OCIOOCROCHIRCORROHHROCCIIOHOOI<Entry<K, V>> {
      @Weak
      final CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> HCRIRHCICCCIROOOHHOIRRROIIOOOR;
      private static final long CROHOCHCCOCHOHRIOOOICCIOIHHHHC = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> var1) {
         this.HCRIRHCICCCIROOOHHOIRRROIIOOOR = var1;
      }

      @Override
      public HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
         return this.HCRIRHCICCCIROOOHHOIRRROIIOOOR.OCRHIRRHCIOCCIHRHHCIHCROCICOHC();
      }

      @Override
      boolean isPartialView() {
         return this.HCRIRHCICCCIROOOHHOIRRROIIOOOR.isPartialView();
      }

      @Override
      public int size() {
         return this.HCRIRHCICCCIROOOHHOIRRROIIOOOR.size();
      }

      @Override
      public boolean contains(Object var1) {
         if (var1 instanceof Entry) {
            Entry var2 = (Entry)var1;
            return this.HCRIRHCICCCIROOOHHOIRRROIIOOOR.containsEntry(var2.getKey(), var2.getValue());
         } else {
            return false;
         }
      }
   }

   private static final class RCOORCCHCORROOCRICIICHHOIOROOI<K, V> extends OCIOOCROCHIRCORROHHROCCIIOHOOI<V> {
      @Weak
      private final transient CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> IIIHROCHROOHHOHHIRCOCHIIOHRCCH;
      private static final long ROCIIIRCRRHHIRRCHHOIRCICHCOIHC = 0L;

      RCOORCCHCORROOCRICIICHHOIOROOI(CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> var1) {
         this.IIIHROCHROOHHOHHIRCOCHIIOHRCCH = var1;
      }

      @Override
      public boolean contains(@Nullable Object var1) {
         return this.IIIHROCHROOHHOHHIRCOCHIIOHRCCH.containsValue(var1);
      }

      @Override
      public HIIRRCRRCIICRRIRICCOHRROHIOICO<V> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
         return this.IIIHROCHROOHHOHHIRCOCHIIOHRCCH.RIRIOCORIRHRRIIHICRRCCOOIRCHIO();
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      @Override
      int copyIntoArray(Object[] var1, int var2) {
         HIIRRCRRCIICRRIRICCOHRROHIOICO var3 = this.IIIHROCHROOHHOHHIRCOCHIIOHRCCH
            .CORIICHICCICRRHIHOIICIHCIIRIIO
            .RRHCCHCCIRRCOHOCICOHIHROCHCRIO()
            .COCHRCIRHHRCROOORIHRCIRHRHHCIH();

         while (var3.hasNext()) {
            OCIOOCROCHIRCORROHHROCCIIOHOOI var4 = (OCIOOCROCHIRCORROHHROCCIIOHOOI)var3.next();
            var2 = var4.copyIntoArray(var1, var2);
         }

         return var2;
      }

      @Override
      public int size() {
         return this.IIIHROCHROOHHOHHIRCOCHIIOHRCCH.size();
      }

      @Override
      boolean isPartialView() {
         return true;
      }
   }

   @DoNotMock
   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
      Map<K, Collection<V>> builderMap = OCHCHIHOCCCCOHOCCCOHOIHICOCOCO.preservesInsertionOrderOnPutsMap();
      @Nullable
      Comparator<? super K> keyComparator;
      @Nullable
      Comparator<? super V> valueComparator;

      Collection<V> newMutableValueCollection() {
         return new ArrayList<>();
      }

      @CanIgnoreReturnValue
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(K var1, V var2) {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var1, var2);
         Collection var3 = this.builderMap.get(var1);
         if (var3 == null) {
            this.builderMap.put((K)var1, var3 = this.newMutableValueCollection());
         }

         var3.add(var2);
         return this;
      }

      @CanIgnoreReturnValue
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> HORHHICRICRIRORRRICCCOOHOHHIHI(Entry<? extends K, ? extends V> var1) {
         return this.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH((K)var1.getKey(), (V)var1.getValue());
      }

      @CanIgnoreReturnValue
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> CRORHCOICCROICICCIOHROHOCIROOR(
         Iterable<? extends Entry<? extends K, ? extends V>> var1
      ) {
         for (Entry var3 : var1) {
            this.HORHHICRICRIRORRRICCCOOHOHHIHI(var3);
         }

         return this;
      }

      @CanIgnoreReturnValue
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> CIHOHRHCCIIHROIICOIICCHCHRHHOH(K var1, Iterable<? extends V> var2) {
         if (var1 == null) {
            throw new NullPointerException("null key in entry: null=" + OICRCCIHHCROIIIRRIOIIOOOHOHOIC.toString(var2));
         } else {
            Collection var3 = this.builderMap.get(var1);
            if (var3 != null) {
               for (Object var8 : var2) {
                  IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var1, var8);
                  var3.add(var8);
               }

               return this;
            } else {
               Iterator var4 = var2.iterator();
               if (!var4.hasNext()) {
                  return this;
               } else {
                  var3 = this.newMutableValueCollection();

                  while (var4.hasNext()) {
                     Object var5 = var4.next();
                     IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var1, var5);
                     var3.add(var5);
                  }

                  this.builderMap.put((K)var1, var3);
                  return this;
               }
            }
         }
      }

      @CanIgnoreReturnValue
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> CRRCORCHIOCRROCCCHRORCOORCCRCI(K var1, V... var2) {
         return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH((K)var1, Arrays.asList((V[])var2));
      }

      @CanIgnoreReturnValue
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> RCOORCCHCORROOCRICIICHHOIOROOI(
         RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var1
      ) {
         for (Entry var3 : var1.asMap().entrySet()) {
            this.CIHOHRHCCIIHROIICOIICCHCHRHHOH((K)var3.getKey(), (Iterable<? extends V>)var3.getValue());
         }

         return this;
      }

      @CanIgnoreReturnValue
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> RORCHCRHRCIRHCHROIRCOCCICRHOIR(Comparator<? super K> var1) {
         this.keyComparator = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this;
      }

      @CanIgnoreReturnValue
      public CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> CRROROCORRCIRRHIIORHICIRIHICIH(Comparator<? super V> var1) {
         this.valueComparator = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this;
      }

      @CanIgnoreReturnValue
      CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
         CRRIOOIOHICROIIHOROHOCRIRHRRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> var1
      ) {
         for (Entry var3 : var1.builderMap.entrySet()) {
            this.CIHOHRHCCIIHROIICOIICCHCHRHHOH((K)var3.getKey(), (Iterable<? extends V>)var3.getValue());
         }

         return this;
      }

      public CRRIOOIOHICROIIHOROHOCRIRHRRHC<K, V> HHHIIRHOHHICRRCRIOORHRCCHOOHHR() {
         Object var1 = this.builderMap.entrySet();
         if (this.keyComparator != null) {
            var1 = RIIRCHROICOICIIOHCRRRIRRROCORI.COCRRIIORICRHHIIIIORHRCHRIOCHR(this.keyComparator)
               .RIICIRCCCIOHHCCHIHIRCCHOCHOHCO()
               .OCHHHRRCORHOOIICIROCOCIORICCOH((Iterable)var1);
         }

         return CCORRCCHRRIICROHOOHOICHRHCHRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (Collection<? extends Entry<? extends K, ? extends Collection<? extends V>>>)var1, this.valueComparator
         );
      }
   }
}
