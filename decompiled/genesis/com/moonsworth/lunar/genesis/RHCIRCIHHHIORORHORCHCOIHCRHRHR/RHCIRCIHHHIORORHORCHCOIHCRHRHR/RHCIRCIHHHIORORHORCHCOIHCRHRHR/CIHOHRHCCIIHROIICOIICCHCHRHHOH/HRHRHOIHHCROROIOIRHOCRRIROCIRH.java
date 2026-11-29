package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class HRHRHOIHHCROROIOIRHOCRRIROCIRH<R, C, V> extends CIHCCCICCIHOORHHIIORCHICRIROCI<R, C, V> implements Serializable {
   private final CIIRCOCIRRROCRCICORRRIOCRRIRRC<R> COHHRICOIHHHRHCHHHCRCRIRRIRHIO;
   private final CIIRCOCIRRROCRCICORRRIOCRRIRRC<C> IHOOHHIIOHIRCHROIHIIHHRCCRRCRC;
   private final IRHCOCCOCCIHRORORCRHOHHRIIOORO<R, Integer> IRCRIHHICHHRROOHCIOCOCIHHCOHCH;
   private final IRHCOCCOCCIHRORORCRHOHHRIIOORO<C, Integer> CICCCOCOHOCORICICRRRHOOHIOHCOC;
   private final V[][] RCOIRIRHOCHHOCHRRIIHRCHHHROHOR;
   private transient HRHRHOIHHCROROIOIRHOCRRIROCIRH<R, C, V>.ORHIICHHOORORCHROCCICIIICCRHHI OHCCRIRIOCHHCCROHICHIIRCRIIOHI;
   private transient HRHRHOIHHCROROIOIRHOCRRIROCIRH<R, C, V>.CCCRIROROCORHRRIIOCIOHRCROIOHH OCCCORIHCICIOROHROHIICCCHICHOC;
   private static final long HOIHHORICCOROOHORRHIIRIHRCIHOR = 0L;

   public static <R, C, V> HRHRHOIHHCROROIOIRHOCRRIROCIRH<R, C, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(Iterable<? extends R> var0, Iterable<? extends C> var1) {
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH<>(var0, var1);
   }

   public static <R, C, V> HRHRHOIHHCROROIOIRHOCRRIROCIRH<R, C, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(OOCCHCHCHICHHCOORHRCOIRIOIORHR<R, C, V> var0) {
      return var0 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH
         ? new HRHRHOIHHCROROIOIRHOCRRIROCIRH<>((HRHRHOIHHCROROIOIRHOCRRIROCIRH<R, C, V>)var0)
         : new HRHRHOIHHCROROIOIRHOCRRIROCIRH<>(var0);
   }

   private HRHRHOIHHCROROIOIRHOCRRIROCIRH(Iterable<? extends R> var1, Iterable<? extends C> var2) {
      this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO = CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH(var1);
      this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC = CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRHRHOIHHCROROIOIRHOCRRIROCIRH(var2);
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.isEmpty() == this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.isEmpty()
      );
      this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH = RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO);
      this.CICCCOCOHOCORICICRRRHOOHIOHCOC = RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC);
      Object[][] var3 = new Object[this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size()][this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size()];
      this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR = (V[][])var3;
      this.eraseAll();
   }

   private HRHRHOIHHCROROIOIRHOCRRIROCIRH(OOCCHCHCHICHHCOORHRCOIRIOIORHR<R, C, V> var1) {
      this(var1.rowKeySet(), var1.columnKeySet());
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   private HRHRHOIHHCROROIOIRHOCRRIROCIRH(HRHRHOIHHCROROIOIRHOCRRIROCIRH<R, C, V> var1) {
      this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO = var1.COHHRICOIHHHRHCHHHCRCRIRRIRHIO;
      this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC = var1.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC;
      this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH = var1.IRCRIHHICHHRROOHCIOCOCIHHCOHCH;
      this.CICCCOCOHOCORICICRRRHOOHIOHCOC = var1.CICCCOCOHOCORICICRRRHOOHIOHCOC;
      Object[][] var2 = new Object[this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size()][this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size()];
      this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR = (V[][])var2;

      for (int var3 = 0; var3 < this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size(); var3++) {
         System.arraycopy(var1.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR[var3], 0, var2[var3], 0, var1.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR[var3].length);
      }
   }

   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<R> CRRHOIRRORCOOCOIHCRICOHOHHIROI() {
      return this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO;
   }

   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<C> RHIOOORROOCCICCOOIIROORRHCCOII() {
      return this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC;
   }

   public V at(int var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
         var1, this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size()
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
         var2, this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size()
      );
      return this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR[var1][var2];
   }

   @CanIgnoreReturnValue
   public V set(int var1, int var2, @Nullable V var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
         var1, this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size()
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
         var2, this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size()
      );
      Object var4 = this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR[var1][var2];
      this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR[var1][var2] = (V)var3;
      return (V)var4;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public V[][] toArray(Class<V> var1) {
      Object[][] var2 = (Object[][])Array.newInstance(var1, this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size(), this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size());

      for (int var3 = 0; var3 < this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size(); var3++) {
         System.arraycopy(this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR[var3], 0, var2[var3], 0, this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR[var3].length);
      }

      return (V[][])var2;
   }

   @Deprecated
   @Override
   public void clear() {
      throw new UnsupportedOperationException();
   }

   public void eraseAll() {
      for (Object[] var4 : this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR) {
         Arrays.fill(var4, null);
      }
   }

   @Override
   public boolean contains(@Nullable Object var1, @Nullable Object var2) {
      return this.containsRow(var1) && this.containsColumn(var2);
   }

   @Override
   public boolean containsColumn(@Nullable Object var1) {
      return this.CICCCOCOHOCORICICRRRHOOHIOHCOC.containsKey(var1);
   }

   @Override
   public boolean containsRow(@Nullable Object var1) {
      return this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH.containsKey(var1);
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      for (Object[] var5 : this.RCOIRIRHOCHHOCHRRIIHRCHHHROHOR) {
         for (Object var9 : var5) {
            if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
               var1, var9
            )) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public V get(@Nullable Object var1, @Nullable Object var2) {
      Integer var3 = this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH.get(var1);
      Integer var4 = this.CICCCOCOHOCORICICRRRHOOHIOHCOC.get(var2);
      return var3 != null && var4 != null ? this.at(var3, var4) : null;
   }

   @Override
   public boolean isEmpty() {
      return this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.isEmpty() || this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.isEmpty();
   }

   @CanIgnoreReturnValue
   @Override
   public V put(R var1, C var2, @Nullable V var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      Integer var4 = this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH.get(var1);
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var4 != null, "Row %s not in %s", var1, this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO
      );
      Integer var5 = this.CICCCOCOHOCORICICRRRHOOHIOHCOC.get(var2);
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var5 != null, "Column %s not in %s", var2, this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC
      );
      return this.set(var4, var5, (V)var3);
   }

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCCHCHCHICHHCOORHRCOIRIOIORHR<? extends R, ? extends C, ? extends V> var1) {
      super.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Override
   public V remove(Object var1, Object var2) {
      throw new UnsupportedOperationException();
   }

   @CanIgnoreReturnValue
   public V erase(@Nullable Object var1, @Nullable Object var2) {
      Integer var3 = this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH.get(var1);
      Integer var4 = this.CICCCOCOHOCORICICRRRHOOHIOHCOC.get(var2);
      return var3 != null && var4 != null ? this.set(var3, var4, null) : null;
   }

   @Override
   public int size() {
      return this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.size() * this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size();
   }

   @Override
   public Set<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSet() {
      return super.cellSet();
   }

   @Override
   Iterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellIterator() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>>(
         this.size()
      ) {
         protected OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V> ORIIRROCOHHRHICOCCOHHHCIHIOHHI(int var1) {
            return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.OHCHIRHORIOICRORRCCIIHIROOHRCC(var1);
         }
      };
   }

   @Override
   Spliterator<OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>> cellSpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.indexed(this.size(), 273, this::OHCHIRHORIOICRORRCCIIHIROOHRCC);
   }

   private OOCCHCHCHICHHCOORHRCOIRIOIORHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V> OHCHIRHORIOICRORRCCIIHIROOHRCC(final int var1) {
      return new ICCIOCIRCHHIIHHHOHIOROOHHROOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, C, V>() {
         final int CRHHOHRRIHRICCIHOORCCROOHROCCR = var1 / HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size();
         final int CRCOHIRHRHCICRIIOOCOOHCIORCIHR = var1 % HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size();

         @Override
         public R getRowKey() {
            return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.COHHRICOIHHHRHCHHHCRCRIRRIRHIO.get(this.CRHHOHRRIHRICCIHOORCCROOHROCCR);
         }

         @Override
         public C getColumnKey() {
            return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.get(this.CRCOHIRHRHCICRIIOOCOOHCIORCIHR);
         }

         @Override
         public V getValue() {
            return (V)HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.at(this.CRHHOHRRIHRICCIHOORCCROOHROCCR, this.CRCOHIRHRHCICRIIOOCOOHCIORCIHR);
         }
      };
   }

   private V getValue(int var1) {
      int var2 = var1 / this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size();
      int var3 = var1 % this.IHOOHHIIOHIRCHROIHIIHHRCCRRCRC.size();
      return this.at(var2, var3);
   }

   @Override
   public Map<R, V> column(C var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Integer var2 = this.CICCCOCOHOCORICICRRRHOOHIOHCOC.get(var1);
      return (Map<R, V>)(var2 == null
         ? IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR()
         : new HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2));
   }

   public RIHOIOIHIIHHORRORRIICOCHRCIIII<C> CHCORCHCRHRORROCHHRRCCHROCCOOO() {
      return this.CICCCOCOHOCORICICRRRHOOHIOHCOC.CHCIHOOHOIHCIORRRHHCOOORCHHCOI();
   }

   @Override
   public Map<C, Map<R, V>> columnMap() {
      HRHRHOIHHCROROIOIRHOCRRIROCIRH.ORHIICHHOORORCHROCCICIIICCRHHI var1 = this.OHCCRIRIOCHHCCROHICHIIRCRIIOHI;
      return var1 == null ? (this.OHCCRIRIOCHHCCROHICHIIRCRIIOHI = new HRHRHOIHHCROROIOIRHOCRRIROCIRH.ORHIICHHOORORCHROCCICIIICCRHHI()) : var1;
   }

   @Override
   public Map<C, V> row(R var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Integer var2 = this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH.get(var1);
      return (Map<C, V>)(var2 == null
         ? IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR()
         : new HRHRHOIHHCROROIOIRHOCRRIROCIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2));
   }

   public RIHOIOIHIIHHORRORRIICOCHRCIIII<R> IHHCHIOCOCRORRCRIOCCOICICOOHOI() {
      return this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH.CHCIHOOHOIHCIORRRHHCOOORCHHCOI();
   }

   @Override
   public Map<R, Map<C, V>> rowMap() {
      HRHRHOIHHCROROIOIRHOCRRIROCIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = this.OCCCORIHCICIOROHROHIICCCHICHOC;
      return var1 == null ? (this.OCCCORIHCICIOROHROHIICCCHICHOC = new HRHRHOIHHCROROIOIRHOCRRIROCIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH()) : var1;
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   @Override
   Iterator<V> valuesIterator() {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI<V>(
         this.size()
      ) {
         @Override
         protected V get(int var1) {
            return (V)HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.getValue(var1);
         }
      };
   }

   @Override
   Spliterator<V> valuesSpliterator() {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.indexed(this.size(), 16, this::getValue);
   }

   private class CCCRIROROCORHRRIIOCIOHRCROIOHH extends HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, Map<C, V>> {
      private CCCRIROROCORHRRIIOCIOHRCROIOHH() {
         super(HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH);
      }

      @Override
      String getKeyRole() {
         return "Row";
      }

      Map<C, V> getValue(int var1) {
         return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
      }

      Map<C, V> setValue(int var1, Map<C, V> var2) {
         throw new UnsupportedOperationException();
      }

      public Map<C, V> put(R var1, Map<C, V> var2) {
         throw new UnsupportedOperationException();
      }
   }

   private class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<C, V> {
      final int IOICHCRRIOORRIOIHROCOCCRIRCOOH;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var2) {
         super(HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.CICCCOCOHOCORICICRRRHOOHIOHCOC);
         this.IOICHCRRIOORRIOIHROCOCCRIRCOOH = var2;
      }

      @Override
      String getKeyRole() {
         return "Column";
      }

      @Override
      V getValue(int var1) {
         return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.at(this.IOICHCRRIOORRIOIHROCOCCRIRCOOH, var1);
      }

      @Override
      V setValue(int var1, V var2) {
         return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.set(this.IOICHCRRIOORRIOIHROCOCCRIRCOOH, var1, (V)var2);
      }
   }

   private class ORHIICHHOORORCHROCCICIIICCRHHI extends HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<C, Map<R, V>> {
      private ORHIICHHOORORCHROCCICIIICCRHHI() {
         super(HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.CICCCOCOHOCORICICRRRHOOHIOHCOC);
      }

      @Override
      String getKeyRole() {
         return "Column";
      }

      Map<R, V> getValue(int var1) {
         return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
      }

      Map<R, V> setValue(int var1, Map<R, V> var2) {
         throw new UnsupportedOperationException();
      }

      public Map<R, V> put(C var1, Map<R, V> var2) {
         throw new UnsupportedOperationException();
      }
   }

   private class OROIHROHIRIOOOCCICOOOICHRCOCHI extends HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<R, V> {
      final int ROOCOHHCCCHIOCRIIROIRORIRRRIIO;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(int var2) {
         super(HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.IRCRIHHICHHRROOHCIOCOCIHHCOHCH);
         this.ROOCOHHCCCHIOCRIIROIRORIRRRIIO = var2;
      }

      @Override
      String getKeyRole() {
         return "Row";
      }

      @Override
      V getValue(int var1) {
         return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.at(var1, this.ROOCOHHCCCHIOCRIIROIRORIRRRIIO);
      }

      @Override
      V setValue(int var1, V var2) {
         return HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.set(var1, this.ROOCOHHCCCHIOCRIIROIRORIRRRIIO, (V)var2);
      }
   }

   private abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> extends RRIOHIIROHIROCIHCICIIHRORCCRRC.OOIOHIROHHHOCIRHHIIIRROOOCHOCR<K, V> {
      private final IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, Integer> CRCICHCHROOIROHRIOIIRCCCRIOCII;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHCOCCOCCIHRORORCRHOHHRIIOORO<K, Integer> var1) {
         this.CRCICHCHROOIROHRIOIIRCCCRIOCII = var1;
      }

      @Override
      public Set<K> keySet() {
         return this.CRCICHCHROOIROHRIOIIRCCCRIOCII.CHCIHOOHOIHCIORRRHHCOOORCHHCOI();
      }

      K getKey(int var1) {
         return this.CRCICHCHROOIROHRIOIIRCCCRIOCII.CHCIHOOHOIHCIORRRHHCOOORCHHCOI().OIHHHCRIOOIRRCHCOCOORRIROIIRIC().get(var1);
      }

      abstract String getKeyRole();

      @Nullable
      abstract V getValue(int var1);

      @Nullable
      abstract V setValue(int var1, V var2);

      @Override
      public int size() {
         return this.CRCICHCHROOIROHRIOIIRCCCRIOCII.size();
      }

      @Override
      public boolean isEmpty() {
         return this.CRCICHCHROOIROHRIOIIRCCCRIOCII.isEmpty();
      }

      Entry<K, V> getEntry(final int var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkElementIndex(
            var1, this.size()
         );
         return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V>() {
            @Override
            public K getKey() {
               return (K)RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.getKey(var1);
            }

            @Override
            public V getValue() {
               return (V)RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.getValue(var1);
            }

            @Override
            public V setValue(V var1x) {
               return (V)RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.setValue(var1, var1x);
            }
         };
      }

      @Override
      Iterator<Entry<K, V>> entryIterator() {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI<Entry<K, V>>(
            this.size()
         ) {
            protected Entry<K, V> get(int var1) {
               return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.getEntry(var1);
            }
         };
      }

      @Override
      Spliterator<Entry<K, V>> entrySpliterator() {
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.indexed(this.size(), 16, this::getEntry);
      }

      @Override
      public boolean containsKey(@Nullable Object var1) {
         return this.CRCICHCHROOIROHRIOIIRCCCRIOCII.containsKey(var1);
      }

      @Override
      public V get(@Nullable Object var1) {
         Integer var2 = this.CRCICHCHROOIROHRIOIIRCCCRIOCII.get(var1);
         return var2 == null ? null : this.getValue(var2);
      }

      @Override
      public V put(K var1, V var2) {
         Integer var3 = this.CRCICHCHROOIROHRIOIIRCCCRIOCII.get(var1);
         if (var3 == null) {
            throw new IllegalArgumentException(
               this.getKeyRole() + " " + var1 + " not in " + this.CRCICHCHROOIROHRIOIIRCCCRIOCII.CHCIHOOHOIHCIORRRHHCOOORCHHCOI()
            );
         } else {
            return this.setValue(var3, (V)var2);
         }
      }

      @Override
      public V remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void clear() {
         throw new UnsupportedOperationException();
      }
   }
}
