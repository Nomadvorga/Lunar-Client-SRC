package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.Spliterator;
import java.util.TreeMap;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
public final class CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> extends CICCHHOOCIHHOIIORCICIIHCCHRHOI<K, V> implements NavigableMap<K, V> {
   private static final Comparator<Comparable> HIIRCHORCHHORHHHRHHIHORRRRCROR = RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI();
   private static final CRCHHCCCORHIHCICIIORCOORRRICCO<Comparable, Object> OHRCIIIIRCHIRRRCIORRCORCCOCIOC = new CRCHHCCCORHIHCICIIORCOORRRICCO<>(
      HOHCIIORCRCOOHROHHCICROHIIIHIR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI()),
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRIOHCOHCIOHCIHIOCCRCCHIROCOOR()
   );
   private final transient CIHIORCICOOCHOHOIRIICICOIRRRHI<K> OHROCRRIIROIOHCCHICRIOCCIOHHCH;
   private final transient CIIRCOCIRRROCRCICORRRIOCRRIRRC<V> OHCHOROICCRCICOIORCRCIHOROIOIR;
   private transient CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> ROIHCORRRHORHHHIHOHCIIHIRCORHC;
   private static final long RHCHORIRIIOHCHOICHOCIHRIOCHROC = 0L;

   public static <T, K, V> Collector<T, ?, CRCHHCCCORHIHCICIIORCOORRRICCO<K, V>> toImmutableSortedMap(
      Comparator<? super K> var0, Function<? super T, ? extends K> var1, Function<? super T, ? extends V> var2
   ) {
      return RROHRHCCHOHRRRCIOHHIICIRHRICCC.toImmutableSortedMap(var0, var1, var2);
   }

   public static <T, K, V> Collector<T, ?, CRCHHCCCORHIHCICIIORCOORRRICCO<K, V>> toImmutableSortedMap(
      Comparator<? super K> var0, Function<? super T, ? extends K> var1, Function<? super T, ? extends V> var2, BinaryOperator<V> var3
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
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var3
      );
      return Collectors.collectingAndThen(
         Collectors.toMap(var1, var2, var3, () -> new TreeMap(var0)), CRCHHCCCORHIHCICIIORCOORRRICCO::RHCIRCIHHHIORORHORCHCOIHCRHRHR
      );
   }

   static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> CIORRIHHOHCOOOHRIIRORCORIIOIRH(Comparator<? super K> var0) {
      return RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI().equals(var0)
         ? IROCRIROCOIOOHRCOCOHRIHICRIOHH()
         : new CRCHHCCCORHIHCICIIORCOORRRICCO<>(
            HOHCIIORCRCOOHROHHCICROHIIIHIR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var0), CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRIOHCOHCIOHCIHIOCCRCCHIROCOOR()
         );
   }

   public static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> IROCRIROCOIOOHRCOCOHRIHICRIOHH() {
      return (CRCHHCCCORHIHCICIIORCOORRRICCO<K, V>)OHRCIIIIRCHIRRRCIORRCORCCOCIOC;
   }

   public static <K extends Comparable<? super K>, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(K var0, V var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), (K)var0, (V)var1);
   }

   private static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Comparator<? super K> var0, K var1, V var2) {
      return new CRCHHCCCORHIHCICIIORCOORRRICCO<>(
         new CIHIORCICOOCHOHOIRIICICOIRRRHI<>(
            CIIRCOCIRRROCRCICORRRIOCRRIRRC.CIOHCRRCROROHOCHHRCHOHRCROIICO((K)var1),
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var0
            )
         ),
         CIIRCOCIRRROCRCICORRRIOCRRIRRC.CIOHCRRCROROHOCHHRCHOHRCROIICO((V)var2)
      );
   }

   public static <K extends Comparable<? super K>, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(K var0, V var1, K var2, V var3) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(entryOf(var0, var1), entryOf(var2, var3));
   }

   public static <K extends Comparable<? super K>, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      K var0, V var1, K var2, V var3, K var4, V var5
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5));
   }

   public static <K extends Comparable<? super K>, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7));
   }

   public static <K extends Comparable<? super K>, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7), entryOf(var8, var9));
   }

   private static <K extends Comparable<? super K>, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Entry<K, V>... var0) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI(), false, var0, var0.length);
   }

   public static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RIRRCOCOICORRICCOHICCIORRCHOCO(Map<? extends K, ? extends V> var0) {
      RIIRCHROICOICIIOHCRRRIRRROCORI var1 = (RIIRCHROICOICIIOHCRRRIRRROCORI)HIIRCHORCHHORHHHRHHIHORRRRCROR;
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1);
   }

   public static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<? extends K, ? extends V> var0, Comparator<? super K> var1) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var0,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         )
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      RIIRCHROICOICIIOHCRRRIRRROCORI var1 = (RIIRCHROICOICIIOHCRRRIRRROCORI)HIIRCHORCHHORHHHRHHIHORRRRCROR;
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Iterable<? extends Entry<? extends K, ? extends V>> var0, Comparator<? super K> var1
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         ),
         false,
         var0
      );
   }

   public static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(SortedMap<K, ? extends V> var0) {
      Comparator var1 = var0.comparator();
      if (var1 == null) {
         var1 = HIIRCHORCHHORHHHRHHIHORRRRCROR;
      }

      if (var0 instanceof CRCHHCCCORHIHCICIIORCOORRRICCO) {
         CRCHHCCCORHIHCICIIORCOORRRICCO var2 = (CRCHHCCCORHIHCICIIORCOORRRICCO)var0;
         if (!var2.isPartialView()) {
            return var2;
         }
      }

      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, true, var0.entrySet());
   }

   private static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(Map<? extends K, ? extends V> var0, Comparator<? super K> var1) {
      boolean var2 = false;
      if (var0 instanceof SortedMap) {
         SortedMap var3 = (SortedMap)var0;
         Comparator var4 = var3.comparator();
         var2 = var4 == null ? var1 == HIIRCHORCHHORHHHRHHIHORRRRCROR : var1.equals(var4);
      }

      if (var2 && var0 instanceof CRCHHCCCORHIHCICIIORCOORRRICCO) {
         CRCHHCCCORHIHCICIIORCOORRRICCO var5 = (CRCHHCCCORHIHCICIIORCOORRRICCO)var0;
         if (!var5.isPartialView()) {
            return var5;
         }
      }

      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var0.entrySet());
   }

   private static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Comparator<? super K> var0, boolean var1, Iterable<? extends Entry<? extends K, ? extends V>> var2
   ) {
      Entry[] var3 = OICRCCIHHCROIIIRRIOIIOOOHOHOIC.toArray(var2, IOIHCCIHOORHROHRCRIRIHCOIORCCH);
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var3, var3.length);
   }

   private static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final Comparator<? super K> var0, boolean var1, Entry<K, V>[] var2, int var3
   ) {
      switch (var3) {
         case 0:
            return CIORRIHHOHCOOOHRIIRORCORIIOIRH(var0);
         case 1:
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, (K)var2[0].getKey(), (V)var2[0].getValue());
         default:
            Object[] var4 = new Object[var3];
            Object[] var5 = new Object[var3];
            if (var1) {
               for (int var6 = 0; var6 < var3; var6++) {
                  Object var7 = var2[var6].getKey();
                  Object var8 = var2[var6].getValue();
                  IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var7, var8);
                  var4[var6] = var7;
                  var5[var6] = var8;
               }
            } else {
               Arrays.sort(var2, 0, var3, new Comparator<Entry<K, V>>() {
                  public int compare(Entry<K, V> var1, Entry<K, V> var2) {
                     return var0.compare(var1.getKey(), var2.getKey());
                  }
               });
               Object var10 = var2[0].getKey();
               var4[0] = var10;
               var5[0] = var2[0].getValue();
               IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var4[0], var5[0]);

               for (int var11 = 1; var11 < var3; var11++) {
                  Object var12 = var2[var11].getKey();
                  Object var9 = var2[var11].getValue();
                  IICORCHRCRCHRIRHCRRORIIRORCHCC.checkEntryNotNull(var12, var9);
                  var4[var11] = var12;
                  var5[var11] = var9;
                  checkNoConflict(var0.compare(var10, var12) != 0, "key", var2[var11 - 1], var2[var11]);
                  var10 = var12;
               }
            }

            return new CRCHHCCCORHIHCICIIORCOORRRICCO<>(
               new CIHIORCICOOCHOHOIRIICICOIRRRHI<>(new ICRIORROHOOHHHHIOCHRIHOIRCCCHH<>(var4), var0), new ICRIORROHOOHHHHIOCHRIHOIRCCCHH<>(var5)
            );
      }
   }

   public static <K extends Comparable<?>, V> CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> IIIROCHIRCOHHOHRHOHIIOOCHCOOHH() {
      return new CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI());
   }

   public static <K, V> CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> CIHCCCICCIHOORHHIIORCHICRIROCI(Comparator<K> var0) {
      return new CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var0);
   }

   public static <K extends Comparable<?>, V> CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> OIOHIIIOCOIRHIRRORIOOHCRIOOOOI() {
      return new CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(
         RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI().ROORHHOHIRRIOCOIRCORRRICIOROCH()
      );
   }

   CRCHHCCCORHIHCICIIORCOORRRICCO(CIHIORCICOOCHOHOIRIICICOIRRRHI<K> var1, CIIRCOCIRRROCRCICORRRIOCRRIRRC<V> var2) {
      this(var1, var2, null);
   }

   CRCHHCCCORHIHCICIIORCOORRRICCO(CIHIORCICOOCHOHOIRIICICOIRRRHI<K> var1, CIIRCOCIRRROCRCICORRRIOCRRIRRC<V> var2, CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> var3) {
      this.OHROCRRIIROIOHCCHICRIOCCIOHHCH = var1;
      this.OHCHOROICCRCICOIORCRCIHOROIOIR = var2;
      this.ROIHCORRRHORHHHIHOHCIIHIRCORHC = var3;
   }

   @Override
   public int size() {
      return this.OHCHOROICCRCICOIORCRCIHOROIOIR.size();
   }

   @Override
   public void forEach(BiConsumer<? super K, ? super V> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      CIIRCOCIRRROCRCICORRRIOCRRIRRC var2 = this.OHROCRRIIROIOHCCHICRIOCCIOHHCH.OIHHHCRIOOIRRCHCOCOORRIROIIRIC();

      for (int var3 = 0; var3 < this.size(); var3++) {
         var1.accept(var2.get(var3), this.OHCHOROICCRCICOIORCRCIHOROIOIR.get(var3));
      }
   }

   @Override
   public V get(@Nullable Object var1) {
      int var2 = this.OHROCRRIIROIOHCCHICRIOCCIOHHCH.indexOf(var1);
      return var2 == -1 ? null : this.OHCHOROICCRCICOIORCRCIHOROIOIR.get(var2);
   }

   @Override
   boolean isPartialView() {
      return this.OHROCRRIIROIOHCCHICRIOCCIOHHCH.isPartialView() || this.OHCHOROICCRCICOIORCRCIHOROIOIR.isPartialView();
   }

   @Override
   public RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> RIHHICCOOHIORIHCOHCHROOCORIOOR() {
      return super.RIHHICCOOHIORIHCOHCHROOCORIOOR();
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>> IOICOCCIRHHOCIHRHIOCIOCICRCCOH() {
      class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OCHHIROIOICRRCCOIIHRRIRICRCCRO<K, V> {
         @Override
         public HIIRRCRRCIICRRIRICCOHRROHIOICO<Entry<K, V>> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
            return this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().COCHRCIRHHRCROOORIHRCIRHRHHCIH();
         }

         @Override
         public Spliterator<Entry<K, V>> spliterator() {
            return this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().spliterator();
         }

         @Override
         public void forEach(Consumer<? super Entry<K, V>> var1) {
            this.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().forEach(var1);
         }

         @Override
         CIIRCOCIRRROCRCICORRRIOCRRIRRC<Entry<K, V>> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
            return new CIICORCRRHCIRHHCCRRHHHCOCIOOHC<Entry<K, V>>() {
               public Entry<K, V> get(int var1) {
                  return new SimpleImmutableEntry<>(
                     CRCHHCCCORHIHCICIIORCOORRRICCO.this.OHROCRRIIROIOHCCHICRIOCCIOHHCH.OIHHHCRIOOIRRCHCOCOORRIROIIRIC().get(var1),
                     CRCHHCCCORHIHCICIIORCOORRRICCO.this.OHCHOROICCRCICOIORCRCIHOROIOIR.get(var1)
                  );
               }

               @Override
               public Spliterator<Entry<K, V>> spliterator() {
                  return COCRRIIORICRHHIIIIORHRCHRIOCHR.indexed(this.size(), 1297, this::get);
               }

               @Override
               OCIOOCROCHIRCORROHHROCCIIOHOOI<Entry<K, V>> IRIICOHCIOHHIIRICHCOCIIIOOHOOC() {
                  return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this;
               }
            };
         }

         @Override
         IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, V> CCOCIHHRRHCOROCRCCRICOIOHCIHHI() {
            return CRCHHCCCORHIHCICIIORCOORRRICCO.this;
         }
      }

      return (RIHOIOIHIIHHORRORRIICOCHRCIIII<Entry<K, V>>)(this.isEmpty()
         ? RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI()
         : new RHCIRCIHHHIORORHORCHCOIHCRHRHR());
   }

   public HOHCIIORCRCOOHROHHCICROHIIIHIR<K> HCORRRCIIHCOOHCIHOHCCRCHCROCOR() {
      return this.OHROCRRIIROIOHCCHICRIOCCIOHHCH;
   }

   @Override
   RIHOIOIHIIHHORRORRIICOCHRCIIII<K> HHHORRRCCOHIOCCOHCOCIOOCIHRRRO() {
      throw new AssertionError("should never be called");
   }

   @Override
   public OCIOOCROCHIRCORROHHROCCIIOHOOI<V> RRHCCHCCIRRCOHOCICOHIHROCHCRIO() {
      return this.OHCHOROICCRCICOIORCRCIHOROIOIR;
   }

   @Override
   OCIOOCROCHIRCORROHHROCCIIOHOOI<V> CHIHHOCIHCCCRRHRHICRIROHHIIRHC() {
      throw new AssertionError("should never be called");
   }

   @Override
   public Comparator<? super K> comparator() {
      return this.HCORRRCIIHCOOHCIHOHCCRCHCROCOR().comparator();
   }

   @Override
   public K firstKey() {
      return this.HCORRRCIIHCOOHCIHOHCCRCHCROCOR().first();
   }

   @Override
   public K lastKey() {
      return this.HCORRRCIIHCOOHCIHOHCCRCHCROCOR().last();
   }

   private CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RRHROOCROHIROIORRIROHOORHRIROI(int var1, int var2) {
      if (var1 == 0 && var2 == this.size()) {
         return this;
      } else {
         return var1 == var2
            ? CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.comparator())
            : new CRCHHCCCORHIHCICIIORCOORRRICCO<>(
               this.OHROCRRIIROIOHCCHICRIOCCIOHHCH.ROOCIRHOHIOCIHIHHHORIIHOCIOROH(var1, var2),
               this.OHCHOROICCRCICOIORCRCIHOROIOIR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(var1, var2)
            );
      }
   }

   public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RRRROCIICIHHCCOHRCHCCOIHOHCHOH(K var1) {
      return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR((K)var1, false);
   }

   public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> RORCHCRHRCIRHCHROIRCOCCICRHOIR(K var1, boolean var2) {
      return this.RRHROOCROHIROIORRIROHOORHRIROI(
         0,
         this.OHROCRRIIROIOHCCHICRIOCCIOHHCH
            .headIndex(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  (K)var1
               ),
               var2
            )
      );
   }

   public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> HORHHICRICRIRORRRICCCOOHOHHIHI(K var1, K var2) {
      return this.ORHIICHHOORORCHROCCICIIICCRHHI((K)var1, true, (K)var2, false);
   }

   public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> ORHIICHHOORORCHROCCICIIICCRHHI(K var1, boolean var2, K var3, boolean var4) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var3
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         this.comparator().compare((K)var1, (K)var3) <= 0, "expected fromKey <= toKey but %s > %s", var1, var3
      );
      return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR((K)var3, var4).IHCOHCICCORIIRCIRIORIICICHOIRC((K)var1, var2);
   }

   public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> CCIROOOHIHOICOORHICRIORICOICIO(K var1) {
      return this.IHCOHCICCORIIRCIRIORIICICHOIRC((K)var1, true);
   }

   public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> IHCOHCICCORIIRCIRIORIICICHOIRC(K var1, boolean var2) {
      return this.RRHROOCROHIROIORRIROHOORHRIROI(
         this.OHROCRRIIROIOHCCHICRIOCCIOHHCH
            .tailIndex(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  (K)var1
               ),
               var2
            ),
         this.size()
      );
   }

   @Override
   public Entry<K, V> lowerEntry(K var1) {
      return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR((K)var1, false).lastEntry();
   }

   @Override
   public K lowerKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.lowerEntry((K)var1));
   }

   @Override
   public Entry<K, V> floorEntry(K var1) {
      return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR((K)var1, true).lastEntry();
   }

   @Override
   public K floorKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.floorEntry((K)var1));
   }

   @Override
   public Entry<K, V> ceilingEntry(K var1) {
      return this.IHCOHCICCORIIRCIRIORIICICHOIRC((K)var1, true).firstEntry();
   }

   @Override
   public K ceilingKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.ceilingEntry((K)var1));
   }

   @Override
   public Entry<K, V> higherEntry(K var1) {
      return this.IHCOHCICCORIIRCIRIORIICICHOIRC((K)var1, false).firstEntry();
   }

   @Override
   public K higherKey(K var1) {
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.keyOrNull(this.higherEntry((K)var1));
   }

   @Override
   public Entry<K, V> firstEntry() {
      return this.isEmpty() ? null : this.RIHHICCOOHIORIHCOHCHROOCORIOOR().OIHHHCRIOOIRRCHCOCOORRIROIIRIC().get(0);
   }

   @Override
   public Entry<K, V> lastEntry() {
      return this.isEmpty() ? null : this.RIHHICCOOHIORIHCOHCHROOCORIOOR().OIHHHCRIOOIRRCHCOCOORRIROIIRIC().get(this.size() - 1);
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final Entry<K, V> pollFirstEntry() {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public final Entry<K, V> pollLastEntry() {
      throw new UnsupportedOperationException();
   }

   public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> HRIOHIHOCRICRCCHHOHCOHCROROOOC() {
      CRCHHCCCORHIHCICIIORCOORRRICCO var1 = this.ROIHCORRRHORHHHIHOHCIIHIRCORHC;
      if (var1 == null) {
         return this.isEmpty()
            ? CIORRIHHOHCOOOHRIIRORCORIIOIRH(RIIRCHROICOICIIOHCRRRIRRROCORI.COCRRIIORICRHHIIIIORHRCHRIOCHR(this.comparator()).ROORHHOHIRRIOCOIRCORRRICIOROCH())
            : new CRCHHCCCORHIHCICIIORCOORRRICCO<>(
               (CIHIORCICOOCHOHOIRIICICOIRRRHI<K>)this.OHROCRRIIROIOHCCHICRIOCCIOHHCH.HOROIHRRHCRIOOOCRIHCRCCRCOCCIH(),
               this.OHCHOROICCRCICOIORCRCIHOROIOIR.COOHCRCICHCHCIORHCOOCHCCIOHOCC(),
               this
            );
      } else {
         return var1;
      }
   }

   public HOHCIIORCRCOOHROHHCICROHIIIHIR<K> HOCHHCCIHCIRRHIROHHIRRIICHRHCI() {
      return this.OHROCRRIIROIOHCCHICRIOCCIOHHCH;
   }

   public HOHCIIORCRCOOHROHHCICROHIIIHIR<K> OHRCOCRCCICOICROCORHRHRIOOIICR() {
      return this.OHROCRRIIROIOHCCHICRIOCCIOHHCH.HOROIHRRHCRIOOOCRIHCRCCRCOCCIH();
   }

   @Override
   Object writeReplace() {
      return new CRCHHCCCORHIHCICIIORCOORRRICCO.ORHIICHHOORORCHROCCICIIICCRHHI(this);
   }

   private static class ORHIICHHOORORCHROCCICIIICCRHHI extends IRHCOCCOCCIHRORORCRHOHHRIIOORO.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      private final Comparator<Object> CIHOIRROCHHOOOHHOHORHHHOROHIIH;
      private static final long OOHOOHRHICIROHRCCCHCIOIICHHIHR = 0L;

      ORHIICHHOORORCHROCCICIIICCRHHI(CRCHHCCCORHIHCICIIORCOORRRICCO<?, ?> var1) {
         super(var1);
         this.CIHOIRROCHHOOOHHOHORHHHOROHIIH = var1.comparator();
      }

      @Override
      Object readResolve() {
         CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = new CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(
            this.CIHOIRROCHHOOOHHOHORHHHOROHIIH
         );
         return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
      }
   }

   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> extends IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
      private final Comparator<? super K> OCCRRHOIICOCROCIICOHCHIHRCICII;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(Comparator<? super K> var1) {
         this.OCCRRHOIICOCROCIICOHCHIHRCICII = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @CanIgnoreReturnValue
      public CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> RROHRHCCHOHRRRCIOHHIICIRHRICCC(K var1, V var2) {
         super.CIORRIHHOHCOOOHRIIRORCORIIOIRH((K)var1, (V)var2);
         return this;
      }

      @CanIgnoreReturnValue
      public CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> IICORCHRCRCHRIRHCRRORIIRORCHCC(Entry<? extends K, ? extends V> var1) {
         super.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var1);
         return this;
      }

      @CanIgnoreReturnValue
      public CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> RIOIRIHCHROIIIOOROCHIHCCHIHIIC(Map<? extends K, ? extends V> var1) {
         super.IHHIHHCRHRRICOORHOOHRIHRHICRRH(var1);
         return this;
      }

      @CanIgnoreReturnValue
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      public CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> HIRHRIOROIICIHRHHHOOHOIOICCCOI(
         Iterable<? extends Entry<? extends K, ? extends V>> var1
      ) {
         super.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1);
         return this;
      }

      @Deprecated
      @CanIgnoreReturnValue
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      public CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> OHOICORIHCIHIRCCHHCIRHIIICOOIH(Comparator<? super V> var1) {
         throw new UnsupportedOperationException("Not available on ImmutableSortedMap.Builder");
      }

      CRCHHCCCORHIHCICIIORCOORRRICCO.OROIHROHIRIOOOCCICOOOICHRCOCHI<K, V> CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> var1
      ) {
         super.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
         return this;
      }

      public CRCHHCCCORHIHCICIIORCOORRRICCO<K, V> HHOIHICHIOOIRCHIRHOHOIIROHIOIH() {
         switch (this.size) {
            case 0:
               return CRCHHCCCORHIHCICIIORCOORRRICCO.CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.OCCRRHOIICOCROCIICOHCHIHRCICII);
            case 1:
               return CRCHHCCCORHIHCICIIORCOORRRICCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.OCCRRHOIICOCROCIICOHCHIHRCICII, this.entries[0].getKey(), this.entries[0].getValue()
               );
            default:
               return CRCHHCCCORHIHCICIIORCOORRRICCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OCCRRHOIICOCROCIICOHCHIHRCICII, false, this.entries, this.size);
         }
      }
   }
}
