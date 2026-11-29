package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class RORHIICOCCORRHOOCIHRHRCOCRHHOR<E> extends OCHHHRRCORHOOIICIROCOCIORICCOH<E> implements Serializable {
   private final transient ConcurrentMap<E, AtomicInteger> RCIHOIOROCOORRORIRIIROIORRHCHC;
   private static final long RHOHCIRRHOOOHHIHHHCCCIRRRCHRCR = 1L;

   public static <E> RORHIICOCCORRHOOCIHRHRCOCRHHOR<E> RORCORRRHRRCICCHCCRCHHHHORCRRH() {
      return new RORHIICOCCORRHOOCIHRHRCOCRHHOR<>(new ConcurrentHashMap<>());
   }

   public static <E> RORHIICOCCORRHOOCIHRHRCOCRHHOR<E> CRROROCORRCIRRHIIORHICIRIHICIH(Iterable<? extends E> var0) {
      RORHIICOCCORRHOOCIHRHRCOCRHHOR var1 = RORCORRRHRRCICCHCCRCHHHHORCRRH();
      OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(var1, var0);
      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <E> RORHIICOCCORRHOOCIHRHRCOCRHHOR<E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(ConcurrentMap<E, AtomicInteger> var0) {
      return new RORHIICOCCORRHOOCIHRHRCOCRHHOR<>(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   RORHIICOCCORRHOOCIHRHRCOCRHHOR(ConcurrentMap<E, AtomicInteger> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1.isEmpty(), "the backing map (%s) must be empty", var1
      );
      this.RCIHOIOROCOORRORIRIIROIORRHCHC = var1;
   }

   @Override
   public int count(@Nullable Object var1) {
      AtomicInteger var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.RCIHOIOROCOORRORIRIIROIORRHCHC, var1);
      return var2 == null ? 0 : var2.get();
   }

   @Override
   public int size() {
      long var1 = 0L;

      for (AtomicInteger var4 : this.RCIHOIOROCOORRORIRIIROIORRHCHC.values()) {
         var1 += (long)var4.get();
      }

      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.saturatedCast(
         var1
      );
   }

   @Override
   public Object[] toArray() {
      return this.snapshot().toArray();
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      return (T[])this.snapshot().toArray(var1);
   }

   private List<E> snapshot() {
      ArrayList var1 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayListWithExpectedSize(this.size());

      for (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 : this.entrySet()) {
         Object var4 = var3.getElement();

         for (int var5 = var3.getCount(); var5 > 0; var5--) {
            var1.add(var4);
         }
      }

      return var1;
   }

   @CanIgnoreReturnValue
   @Override
   public int add(E var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      if (var2 == 0) {
         return this.count(var1);
      } else {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkPositive(var2, "occurences");

         while (true) {
            AtomicInteger var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.RCIHOIOROCOORRORIRIIROIORRHCHC, var1);
            if (var3 == null) {
               var3 = this.RCIHOIOROCOORRORIRIIROIORRHCHC.putIfAbsent((E)var1, new AtomicInteger(var2));
               if (var3 == null) {
                  return 0;
               }
            }

            while (true) {
               int var4 = var3.get();
               if (var4 == 0) {
                  AtomicInteger var7 = new AtomicInteger(var2);
                  if (this.RCIHOIOROCOORRORIRIIROIORRHCHC.putIfAbsent((E)var1, var7) == null
                     || this.RCIHOIOROCOORRORIRIIROIORRHCHC.replace((E)var1, var3, var7)) {
                     return 0;
                  }
                  break;
               }

               try {
                  int var5 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.checkedAdd(
                     var4, var2
                  );
                  if (var3.compareAndSet(var4, var5)) {
                     return var4;
                  }
               } catch (ArithmeticException var6) {
                  throw new IllegalArgumentException("Overflow adding " + var2 + " occurrences to a count of " + var4);
               }
            }
         }
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int remove(@Nullable Object var1, int var2) {
      if (var2 == 0) {
         return this.count(var1);
      } else {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkPositive(var2, "occurences");
         AtomicInteger var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.RCIHOIOROCOORRORIRIIROIORRHCHC, var1);
         if (var3 == null) {
            return 0;
         } else {
            int var4;
            int var5;
            do {
               var4 = var3.get();
               if (var4 == 0) {
                  return 0;
               }

               var5 = Math.max(0, var4 - var2);
            } while (!var3.compareAndSet(var4, var5));

            if (var5 == 0) {
               this.RCIHOIOROCOORRORIRIIROIORRHCHC.remove(var1, var3);
            }

            return var4;
         }
      }
   }

   @CanIgnoreReturnValue
   public boolean removeExactly(@Nullable Object var1, int var2) {
      if (var2 == 0) {
         return true;
      } else {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkPositive(var2, "occurences");
         AtomicInteger var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.RCIHOIOROCOORRORIRIIROIORRHCHC, var1);
         if (var3 == null) {
            return false;
         } else {
            int var4;
            int var5;
            do {
               var4 = var3.get();
               if (var4 < var2) {
                  return false;
               }

               var5 = var4 - var2;
            } while (!var3.compareAndSet(var4, var5));

            if (var5 == 0) {
               this.RCIHOIOROCOORRORIRIIROIORRHCHC.remove(var1, var3);
            }

            return true;
         }
      }
   }

   @CanIgnoreReturnValue
   @Override
   public int setCount(E var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "count");

      label40:
      while (true) {
         AtomicInteger var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.RCIHOIOROCOORRORIRIIROIORRHCHC, var1);
         if (var3 == null) {
            if (var2 == 0) {
               return 0;
            }

            var3 = this.RCIHOIOROCOORRORIRIIROIORRHCHC.putIfAbsent((E)var1, new AtomicInteger(var2));
            if (var3 == null) {
               return 0;
            }
         }

         int var4;
         do {
            var4 = var3.get();
            if (var4 == 0) {
               if (var2 == 0) {
                  return 0;
               }

               AtomicInteger var5 = new AtomicInteger(var2);
               if (this.RCIHOIOROCOORRORIRIIROIORRHCHC.putIfAbsent((E)var1, var5) == null || this.RCIHOIOROCOORRORIRIIROIORRHCHC.replace((E)var1, var3, var5)) {
                  return 0;
               }
               continue label40;
            }
         } while (!var3.compareAndSet(var4, var2));

         if (var2 == 0) {
            this.RCIHOIOROCOORRORIRIIROIORRHCHC.remove(var1, var3);
         }

         return var4;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public boolean setCount(E var1, int var2, int var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "oldCount");
      IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var3, "newCount");
      AtomicInteger var4 = RRIOHIIROHIROCIHCICIIHRORCCRRC.safeGet(this.RCIHOIOROCOORRORIRIIROIORRHCHC, var1);
      if (var4 == null) {
         if (var2 != 0) {
            return false;
         } else {
            return var3 == 0 ? true : this.RCIHOIOROCOORRORIRIIROIORRHCHC.putIfAbsent((E)var1, new AtomicInteger(var3)) == null;
         }
      } else {
         int var5 = var4.get();
         if (var5 == var2) {
            if (var5 == 0) {
               if (var3 == 0) {
                  this.RCIHOIOROCOORRORIRIIROIORRHCHC.remove(var1, var4);
                  return true;
               }

               AtomicInteger var6 = new AtomicInteger(var3);
               return this.RCIHOIOROCOORRORIRIIROIORRHCHC.putIfAbsent((E)var1, var6) == null
                  || this.RCIHOIOROCOORRORIRIIROIORRHCHC.replace((E)var1, var4, var6);
            }

            if (var4.compareAndSet(var5, var3)) {
               if (var3 == 0) {
                  this.RCIHOIOROCOORRORIRIIROIORRHCHC.remove(var1, var4);
               }

               return true;
            }
         }

         return false;
      }
   }

   @Override
   Set<E> createElementSet() {
      final Set var1 = this.RCIHOIOROCOORRORIRIIROIORRHCHC.keySet();
      return new ICOHOOOOCRIRIHCIICICIRRCCROIHO<E>() {
         @Override
         protected Set<E> delegate() {
            return var1;
         }

         @Override
         public boolean contains(@Nullable Object var1x) {
            return var1x != null && HCCOHCHROCCHIOOHCORCHCOORICRIO.safeContains(var1, var1x);
         }

         @Override
         public boolean containsAll(Collection<?> var1x) {
            return this.standardContainsAll(var1x);
         }

         @Override
         public boolean remove(Object var1x) {
            return var1x != null && HCCOHCHROCCHIOOHCORCHCOORICRIO.safeRemove(var1, var1x);
         }

         @Override
         public boolean removeAll(Collection<?> var1x) {
            return this.standardRemoveAll(var1x);
         }
      };
   }

   @Override
   Iterator<E> elementIterator() {
      throw new AssertionError("should never be called");
   }

   @Deprecated
   @Override
   public Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> createEntrySet() {
      return new RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   @Override
   int distinctElements() {
      return this.RCIHOIOROCOORRORIRIIROIORRHCHC.size();
   }

   @Override
   public boolean isEmpty() {
      return this.RCIHOIOROCOORRORIRIIROIORRHCHC.isEmpty();
   }

   @Override
   Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> entryIterator() {
      final ORHIICHHOORORCHROCCICIIICCRHHI var1 = new ORHIICHHOORORCHROCCICIIICCRHHI<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>() {
         private final Iterator<Entry<E, AtomicInteger>> CCOIOCOCRIRHCRICCOORIIOOIRRROH = RORHIICOCCORRHOOCIHRHRCOCRHHOR.this.RCIHOIOROCOORRORIRIIROIORRHCHC
            .entrySet()
            .iterator();

         protected CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> IHIIRIRCCHOOCCRCICOIORCHOHCHHH() {
            while (this.CCOIOCOCRIRHCRICCOORIIOOIRRROH.hasNext()) {
               Entry var1 = this.CCOIOCOCRIRHCRICCOORIIOOIRRROH.next();
               int var2 = ((AtomicInteger)var1.getValue()).get();
               if (var2 != 0) {
                  return ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH((E)var1.getKey(), var2);
               }
            }

            return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
         }
      };
      return new CRCIIOHOIROCOOHIRIOHCCIOIIRRIC<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>>() {
         @Nullable
         private CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> OHOOOICRIRHOHHRCRRHHRHHIICRRCI;

         @Override
         protected Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> delegate() {
            return var1;
         }

         public CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E> CIOCHHHOCHCCRHOIICOOOHOHORCRHI() {
            this.OHOOOICRIRHOHHRCRRHHRHHIICRRCI = (CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>)super.next();
            return this.OHOOOICRIRHOHHRCRRHHRHHIICRRCI;
         }

         @Override
         public void remove() {
            IICORCHRCRCHRIRHCRRORIIRORCHCC.checkRemove(this.OHOOOICRIRHOHHRCRRHHRHHIICRRCI != null);
            RORHIICOCCORRHOOCIHRHRCOCRHHOR.this.setCount(this.OHOOOICRIRHOHHRCRRHHRHHIICRRCI.getElement(), 0);
            this.OHOOOICRIRHOHHRCRRHHRHHIICRRCI = null;
         }
      };
   }

   @Override
   public Iterator<E> iterator() {
      return ROCCCRCCICIHCICHCIROHOCCICCHCI.ORHIICHHOORORCHROCCICIIICCRHHI(this);
   }

   @Override
   public void clear() {
      this.RCIHOIOROCOORRORIRIIROIORRHCHC.clear();
   }

   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeObject(this.RCIHOIOROCOORRORIRIIROIORRHCHC);
   }

   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      ConcurrentMap var2 = (ConcurrentMap)var1.readObject();
      RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHORROHRRIIIHCHROHCOOHRIRCICCH.set(this, var2);
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      static final HCCHCHCCOHIICIORIRORRIRRHIHROH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<RORHIICOCCORRHOOCIHRHRCOCRHHOR> RHORROHRRIIIHCHROHCOOHRIRCICCH = HCCHCHCCOHIICIORIRORRIRRHIHROH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         RORHIICOCCORRHOOCIHRHRCOCRHHOR.class, "countMap"
      );
   }

   private class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OCHHHRRCORHOOIICIROCOCIORICCOH<E>.OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      RORHIICOCCORRHOOCIHRHRCOCRHHOR<E> HCRHCHRRICHCCOCRCRCHRIIHIIORIH() {
         return RORHIICOCCORRHOOCIHRHRCOCRHHOR.this;
      }

      @Override
      public Object[] toArray() {
         return this.snapshot().toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.snapshot().toArray(var1);
      }

      private List<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<E>> snapshot() {
         ArrayList var1 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayListWithExpectedSize(this.size());
         CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.addAll(var1, this.iterator());
         return var1;
      }
   }
}
