package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
public class HCHOHHHIOCHHRCRCHIROIHIIHICRRH<K, V>
   extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI<K, V>
   implements IOOOCRCIIHOICIOORHRRICRHROICRC<K, V>,
   Serializable {
   @Nullable
   private transient HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI;
   @Nullable
   private transient HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> IHCCIIOROCOCICIIOCCOCHRRCHIIOH;
   private transient Map<K, HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V>> keyToKeyList;
   private transient int size;
   private transient int modCount;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final long ROOOHROROIHICRCCROICCRCOIIHCRR = 0L;

   public static <K, V> HCHOHHHIOCHHRCRCHIROIHIIHICRRH<K, V> IHCCOCCIHCIHICCIIRHOICIOOIRCRR() {
      return new HCHOHHHIOCHHRCRCHIROIHIIHICRRH<>();
   }

   public static <K, V> HCHOHHHIOCHHRCRCHIROIHIIHICRRH<K, V> RORICOHCIICHICHCOHRHIOOICOHIRI(int var0) {
      return new HCHOHHHIOCHHRCRCHIROIHIIHICRRH<>(var0);
   }

   public static <K, V> HCHOHHHIOCHHRCRCHIROIHIIHICRRH<K, V> RORCHCRHRCIRHCHROIRCOCCICRHOIR(RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var0) {
      return new HCHOHHHIOCHHRCRCHIROIHIIHICRRH<>(var0);
   }

   HCHOHHHIOCHHRCRCHIROIHIIHICRRH() {
      this(12);
   }

   private HCHOHHHIOCHHRCRCHIROIHIIHICRRH(int var1) {
      this.keyToKeyList = OCHCHIHOCCCCOHOCCCOHOIHICOCOCO.newHashMapWithExpectedSize(var1);
   }

   private HCHOHHHIOCHHRCRCHIROIHIIHICRRH(RORCOOOHCRRHORIHOOHOOCOCROICRO<? extends K, ? extends V> var1) {
      this(var1.keySet().size());
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @CanIgnoreReturnValue
   private HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      @Nullable K var1, @Nullable V var2, @Nullable HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> var3
   ) {
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI var4 = new HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<>(var1, var2);
      if (this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI == null) {
         this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI = this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH = var4;
         this.keyToKeyList.put((K)var1, new HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH<>(var4));
         this.modCount++;
      } else if (var3 == null) {
         this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = var4;
         var4.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH;
         this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH = var4;
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var5 = this.keyToKeyList.get(var1);
         if (var5 == null) {
            this.keyToKeyList.put((K)var1, new HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH<>(var4));
            this.modCount++;
         } else {
            var5.count++;
            HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI var6 = var5.IHCCIIOROCOCICIIOCCOCHRRCHIIOH;
            var6.CICIIOOOIIICOCHHHRCOOHRORCRCIO = var4;
            var4.CHCHRCRRHIICHROCHIOCCHOCRRRHCC = var6;
            var5.IHCCIIOROCOCICIIOCCOCHRRCHIIOH = var4;
         }
      } else {
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = this.keyToKeyList.get(var1);
         var7.count++;
         var4.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = var3.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
         var4.CHCHRCRRHIICHROCHIOCCHOCRRRHCC = var3.CHCHRCRRHIICHROCHIOCCHOCRRRHCC;
         var4.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = var3;
         var4.CICIIOOOIIICOCHHHRCOOHRORCRCIO = var3;
         if (var3.CHCHRCRRHIICHROCHIOCCHOCRRRHCC == null) {
            this.keyToKeyList.get(var1).OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI = var4;
         } else {
            var3.CHCHRCRRHIICHROCHIOCCHOCRRRHCC.CICIIOOOIIICOCHHHRCOOHRORCRCIO = var4;
         }

         if (var3.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC == null) {
            this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI = var4;
         } else {
            var3.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = var4;
         }

         var3.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = var4;
         var3.CHCHRCRRHIICHROCHIOCCHOCRRRHCC = var4;
      }

      this.size++;
      return var4;
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> var1) {
      if (var1.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC != null) {
         var1.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = var1.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
      } else {
         this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI = var1.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
      }

      if (var1.RHIHRHHRIIRICIHCIOCCIOHIHICHRC != null) {
         var1.RHIHRHHRIIRICIHCIOCCIOHIHICHRC.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = var1.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
      } else {
         this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH = var1.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
      }

      if (var1.CHCHRCRRHIICHROCHIOCCHOCRRRHCC == null && var1.CICIIOOOIIICOCHHHRCOOHRORCRCIO == null) {
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = this.keyToKeyList.remove(var1.OIHHCICHOORROIOCORHHCRROCCCIRI);
         var3.count = 0;
         this.modCount++;
      } else {
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = this.keyToKeyList.get(var1.OIHHCICHOORROIOCORHHCRROCCCIRI);
         var2.count--;
         if (var1.CHCHRCRRHIICHROCHIOCCHOCRRRHCC == null) {
            var2.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI = var1.CICIIOOOIIICOCHHHRCOOHRORCRCIO;
         } else {
            var1.CHCHRCRRHIICHROCHIOCCHOCRRRHCC.CICIIOOOIIICOCHHHRCOOHRORCRCIO = var1.CICIIOOOIIICOCHHHRCOOHRORCRCIO;
         }

         if (var1.CICIIOOOIIICOCHHHRCOOHRORCRCIO == null) {
            var2.IHCCIIOROCOCICIIOCCOCHRRCHIIOH = var1.CHCHRCRRHIICHROCHIOCCHOCRRRHCC;
         } else {
            var1.CICIIOOOIIICOCHHHRCOOHRORCRCIO.CHCHRCRRHIICHROCHIOCCHOCRRRHCC = var1.CHCHRCRRHIICHROCHIOCCHOCRRRHCC;
         }
      }

      this.size--;
   }

   private void removeAllNodes(@Nullable Object var1) {
      CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.clear(new HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1));
   }

   private static void checkElement(@Nullable Object var0) {
      if (var0 == null) {
         throw new NoSuchElementException();
      }
   }

   @Override
   public int size() {
      return this.size;
   }

   @Override
   public boolean isEmpty() {
      return this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI == null;
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.keyToKeyList.containsKey(var1);
   }

   @Override
   public boolean containsValue(@Nullable Object var1) {
      return this.values().contains(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean put(@Nullable K var1, @Nullable V var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((K)var1, (V)var2, null);
      return true;
   }

   @CanIgnoreReturnValue
   @Override
   public List<V> replaceValues(@Nullable K var1, Iterable<? extends V> var2) {
      List var3 = this.getCopy(var1);
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CRRCORCHIOCRROCCCHRORCOORCCRCI var4 = new HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1);
      Iterator var5 = var2.iterator();

      while (var4.hasNext() && var5.hasNext()) {
         var4.next();
         var4.set(var5.next());
      }

      while (var4.hasNext()) {
         var4.next();
         var4.remove();
      }

      while (var5.hasNext()) {
         var4.add(var5.next());
      }

      return var3;
   }

   private List<V> getCopy(@Nullable Object var1) {
      return Collections.unmodifiableList(RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList(new HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1)));
   }

   @CanIgnoreReturnValue
   @Override
   public List<V> removeAll(@Nullable Object var1) {
      List var2 = this.getCopy(var1);
      this.removeAllNodes(var1);
      return var2;
   }

   @Override
   public void clear() {
      this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI = null;
      this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH = null;
      this.keyToKeyList.clear();
      this.size = 0;
      this.modCount++;
   }

   @Override
   public List<V> get(@Nullable final K var1) {
      return new AbstractSequentialList<V>() {
         @Override
         public int size() {
            HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1x = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.keyToKeyList.get(var1);
            return var1x == null ? 0 : var1x.count;
         }

         @Override
         public ListIterator<V> listIterator(int var1x) {
            return HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.new CRRCORCHIOCRROCCCHRORCOORCCRCI(var1, var1x);
         }
      };
   }

   @Override
   Set<K> createKeySet() {
      class OROIHROHIRIOOOCCICOOOICHRCOCHI extends CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K> {
         @Override
         public int size() {
            return HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.keyToKeyList.size();
         }

         @Override
         public Iterator<K> iterator() {
            return HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.new CIHOHRHCCIIHROIICOIICCHCHRHHOH();
         }

         @Override
         public boolean contains(Object var1) {
            return HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.containsKey(var1);
         }

         @Override
         public boolean remove(Object var1) {
            return !HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.removeAll(var1).isEmpty();
         }
      }

      return new OROIHROHIRIOOOCCICOOOICHRCOCHI();
   }

   @Override
   CICCCORRCIIORIRHIRRCORRRCOIHCC<K> RHOCHIOIIOHCRIOIICIIROCOHRHHCC() {
      return new OCICCHRRRCCIIRIIORORCCCHIIRICI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<>(this);
   }

   public List<V> values() {
      return (List<V>)super.values();
   }

   List<V> createValues() {
      class ORHIICHHOORORCHROCCICIIICCRHHI extends AbstractSequentialList<V> {
         @Override
         public int size() {
            return HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.size;
         }

         @Override
         public ListIterator<V> listIterator(int var1) {
            final HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
               var1
            );
            return new RRCRRRIIORCCHCOHHCOCCORCCOIIIH<Entry<K, V>, V>(var2) {
               V transform(Entry<K, V> var1) {
                  return (V)var1.getValue();
               }

               @Override
               public void set(V var1) {
                  var2.setValue((V)var1);
               }
            };
         }
      }

      return new ORHIICHHOORORCHROCCICIIICCRHHI();
   }

   public List<Entry<K, V>> entries() {
      return (List<Entry<K, V>>)super.entries();
   }

   List<Entry<K, V>> createEntries() {
      class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends AbstractSequentialList<Entry<K, V>> {
         @Override
         public int size() {
            return HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.size;
         }

         @Override
         public ListIterator<Entry<K, V>> listIterator(int var1) {
            return HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
         }

         @Override
         public void forEach(Consumer<? super Entry<K, V>> var1) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            );

            for (HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI var2 = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI;
               var2 != null;
               var2 = var2.RHIHRHHRIIRICIHCIOCCIOHIHICHRC
            ) {
               var1.accept(var2);
            }
         }
      }

      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   @Override
   Iterator<Entry<K, V>> entryIterator() {
      throw new AssertionError("should never be called");
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return new OCICCHRRRCCIIRIIORORCCCHIIRICI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(this);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeInt(this.size());

      for (Entry var3 : this.entries()) {
         var1.writeObject(var3.getKey());
         var1.writeObject(var3.getValue());
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      this.keyToKeyList = RRIOHIIROHIROCIHCICIIHRORCCRRC.newLinkedHashMap();
      int var2 = var1.readInt();

      for (int var3 = 0; var3 < var2; var3++) {
         Object var4 = var1.readObject();
         Object var5 = var1.readObject();
         this.put((K)var4, (V)var5);
      }
   }

   private static class CCCRIROROCORHRRIIOCIOHRCROIOHH<K, V> {
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI;
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> IHCCIIOROCOCICIIOCCOCHRRCHIIOH;
      int count;

      CCCRIROROCORHRRIIOCIOHRCROIOHH(HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> var1) {
         this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI = var1;
         this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH = var1;
         var1.CHCHRCRRHIICHROCHIOCCHOCRRRHCC = null;
         var1.CICIIOOOIIICOCHHHRCOOHRORCRCIO = null;
         this.count = 1;
      }
   }

   private class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements Iterator<K> {
      final Set<K> OOCRHIOOHCCCCHCICOHHHOICOOHRII = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.newHashSetWithExpectedSize(
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.keySet().size()
      );
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> RHIHRHHRIIRICIHCIOCCIOHIHICHRC = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> OHRIIRROCORRCHRCIHIHHCHOOICIHI;
      int expectedModCount = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.modCount;

      private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      }

      private void checkForConcurrentModification() {
         if (HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
         }
      }

      @Override
      public boolean hasNext() {
         this.checkForConcurrentModification();
         return this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC != null;
      }

      @Override
      public K next() {
         this.checkForConcurrentModification();
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.checkElement(this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC);
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
         this.OOCRHIOOHCCCCHCICOHHHOICOOHRII.add(this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.OIHHCICHOORROIOCORHHCRROCCCIRI);

         do {
            this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
         } while (
            this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC != null
               && !this.OOCRHIOOHCCCCHCICOHHHOICOOHRII.add(this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC.OIHHCICHOORROIOCORHHCRROCCCIRI)
         );

         return this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.OIHHCICHOORROIOCORHHCRROCCCIRI;
      }

      @Override
      public void remove() {
         this.checkForConcurrentModification();
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.OHRIIRROCORRCHRCIHIHHCHOOICIHI != null);
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.removeAllNodes(this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.OIHHCICHOORROIOCORHHCRROCCCIRI);
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = null;
         this.expectedModCount = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.modCount;
      }
   }

   private class CRRCORCHIOCRROCCCHRORCOORCCRCI implements ListIterator<V> {
      @Nullable
      final Object OIIIIIRCRICCRHRHCIRHCOCCOIRICC;
      int nextIndex;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> OHRIIRROCORRCHRCIHIHHCHOOICIHI;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;

      CRRCORCHIOCRROCCCHRORCOORCCRCI(@Nullable Object var2) {
         this.OIIIIIRCRICCRHRHCIRHCOCCOIRICC = var2;
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.keyToKeyList.get(var2);
         this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = var3 == null ? null : var3.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI;
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI(@Nullable Object var2, int var3) {
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.keyToKeyList.get(var2);
         int var5 = var4 == null ? 0 : var4.count;
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
            var3, var5
         );
         if (var3 >= var5 / 2) {
            this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = var4 == null ? null : var4.IHCCIIOROCOCICIIOCCOCHRRCHIIOH;
            this.nextIndex = var5;

            while (var3++ < var5) {
               this.previous();
            }
         } else {
            this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = var4 == null ? null : var4.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI;

            while (var3-- > 0) {
               this.next();
            }
         }

         this.OIIIIIRCRICCRHRHCIRHCOCCOIRICC = var2;
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = null;
      }

      @Override
      public boolean hasNext() {
         return this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC != null;
      }

      @CanIgnoreReturnValue
      @Override
      public V next() {
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.checkElement(this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC);
         this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
         this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC.CICIIOOOIIICOCHHHRCOOHRORCRCIO;
         this.nextIndex++;
         return this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.value;
      }

      @Override
      public boolean hasPrevious() {
         return this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC != null;
      }

      @CanIgnoreReturnValue
      @Override
      public V previous() {
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.checkElement(this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC);
         this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
         this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC.CHCHRCRRHIICHROCHIOCCHOCRRRHCC;
         this.nextIndex--;
         return this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.value;
      }

      @Override
      public int nextIndex() {
         return this.nextIndex;
      }

      @Override
      public int previousIndex() {
         return this.nextIndex - 1;
      }

      @Override
      public void remove() {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.OHRIIRROCORRCHRCIHIHHCHOOICIHI != null);
         if (this.OHRIIRROCORRCHRCIHIHHCHOOICIHI != this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC) {
            this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.CHCHRCRRHIICHROCHIOCCHOCRRRHCC;
            this.nextIndex--;
         } else {
            this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.CICIIOOOIIICOCHHHRCOOHRORCRCIO;
         }

         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OHRIIRROCORRCHRCIHIHHCHOOICIHI);
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = null;
      }

      @Override
      public void set(V var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.OHRIIRROCORRCHRCIHIHHCHOOICIHI != null
         );
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.value = (V)var1;
      }

      @Override
      public void add(V var1) {
         this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (K)this.OIIIIIRCRICCRHRHCIRHCOCCOIRICC, (V)var1, this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC
         );
         this.nextIndex++;
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = null;
      }
   }

   private static final class RCOORCCHCORROOCRICIICHHOIOROOI<K, V>
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> {
      @Nullable
      final K OIHHCICHOORROIOCORHHCRROCCCIRI;
      @Nullable
      V value;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> CICIIOOOIIICOCHHHRCOOHRORCRCIO;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> CHCHRCRRHIICHROCHIOCCHOCRRRHCC;

      RCOORCCHCORROOCRICIICHHOIOROOI(@Nullable K var1, @Nullable V var2) {
         this.OIHHCICHOORROIOCORHHCRROCCCIRI = (K)var1;
         this.value = (V)var2;
      }

      @Override
      public K getKey() {
         return this.OIHHCICHOORROIOCORHHCRROCCCIRI;
      }

      @Override
      public V getValue() {
         return this.value;
      }

      @Override
      public V setValue(@Nullable V var1) {
         Object var2 = this.value;
         this.value = (V)var1;
         return (V)var2;
      }
   }

   private class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements ListIterator<Entry<K, V>> {
      int nextIndex;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> OHRIIRROCORRCHRCIHIHHCHOOICIHI;
      @Nullable
      HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
      int expectedModCount = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.modCount;

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int var2) {
         int var3 = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.size();
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndex(
            var2, var3
         );
         if (var2 >= var3 / 2) {
            this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.IHCCIIOROCOCICIIOCCOCHRRCHIIOH;
            this.nextIndex = var3;

            while (var2++ < var3) {
               this.CRICORHHHOIRRHOCRHOCHORHRIIOHR();
            }
         } else {
            this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.OOOCCHHIRRCCRHRRRIIOCOHRIOOHCI;

            while (var2-- > 0) {
               this.IHIRRICHOHHICCRICRORCCIRHIHICI();
            }
         }

         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = null;
      }

      private void checkForConcurrentModification() {
         if (HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
         }
      }

      @Override
      public boolean hasNext() {
         this.checkForConcurrentModification();
         return this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC != null;
      }

      @CanIgnoreReturnValue
      public HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> IHIRRICHOHHICCRICRORCCIRHIHICI() {
         this.checkForConcurrentModification();
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.checkElement(this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC);
         this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
         this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
         this.nextIndex++;
         return this.OHRIIRROCORRCHRCIHIHHCHOOICIHI;
      }

      @Override
      public void remove() {
         this.checkForConcurrentModification();
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.OHRIIRROCORRCHRCIHIHHCHOOICIHI != null);
         if (this.OHRIIRROCORRCHRCIHIHHCHOOICIHI != this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC) {
            this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
            this.nextIndex--;
         } else {
            this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.RHIHRHHRIIRICIHCIOCCIOHIHICHRC;
         }

         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OHRIIRROCORRCHRCIHIHHCHOOICIHI);
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = null;
         this.expectedModCount = HCHOHHHIOCHHRCRCHIROIHIIHICRRH.this.modCount;
      }

      @Override
      public boolean hasPrevious() {
         this.checkForConcurrentModification();
         return this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC != null;
      }

      @CanIgnoreReturnValue
      public HCHOHHHIOCHHRCRCHIROIHIIHICRRH.RCOORCCHCORROOCRICIICHHOIOROOI<K, V> CRICORHHHOIRRHOCRHOCHORHRIIOHR() {
         this.checkForConcurrentModification();
         HCHOHHHIOCHHRCRCHIROIHIIHICRRH.checkElement(this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC);
         this.RHIHRHHRIIRICIHCIOCCIOHIHICHRC = this.OHRIIRROCORRCHRCIHIHHCHOOICIHI = this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
         this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC = this.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC.ROCCOCHRRCCCCRRCCOOIHHIHHRCIRC;
         this.nextIndex--;
         return this.OHRIIRROCORRCHRCIHIHHCHOOICIHI;
      }

      @Override
      public int nextIndex() {
         return this.nextIndex;
      }

      @Override
      public int previousIndex() {
         return this.nextIndex - 1;
      }

      public void set(Entry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      public void add(Entry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      void setValue(V var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.OHRIIRROCORRCHRCIHIHHCHOOICIHI != null
         );
         this.OHRIIRROCORRCHRCIHIHHCHOOICIHI.value = (V)var1;
      }
   }
}
