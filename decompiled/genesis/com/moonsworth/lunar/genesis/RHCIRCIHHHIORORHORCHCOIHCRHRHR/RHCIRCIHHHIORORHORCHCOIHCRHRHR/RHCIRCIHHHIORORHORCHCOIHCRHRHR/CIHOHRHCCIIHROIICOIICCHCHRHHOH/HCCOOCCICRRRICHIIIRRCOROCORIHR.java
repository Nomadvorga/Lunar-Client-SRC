package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
class HCCOOCCICRRRICHIIIRRCOROCORIHR<K, V> extends CRRCORCHIOCRROCCCHRORCOORCCRCI<K, V> implements IHORCHICRROCRHOIHCOIRHCIHIHCII<K, V> {
   final RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> HCCCCHCOIHHORCCIIIRCHOROIOCOCR;
   final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> ROCIRICCHRCOHRHOHHHOHICCOHCIRO;

   HCCOOCCICRRRICHIIIRRCOROCORIHR(
      RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> var1,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> var2
   ) {
      this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.ROCIRICCHRCOHRHOHHHOHICCOHCIRO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
   }

   @Override
   public RORCOOOHCRRHORIHOOHOOCOCROICRO<K, V> CCHRHRCHCOHHROOIOOROCRIHHIOCCH() {
      return this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR;
   }

   @Override
   public com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, V>> COICHHIHCCHIRICOCIIHCCCOIICHRC() {
      return this.ROCIRICCHRCOHRHOHHHOHICCOHCIRO;
   }

   @Override
   public int size() {
      return this.entries().size();
   }

   private boolean satisfies(K var1, V var2) {
      return this.ROCIRICCHRCOHRHOHHHOHICCOHCIRO.apply(RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var1, (V)var2));
   }

   static <E> Collection<E> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Collection<E> var0,
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super E> var1
   ) {
      return (Collection<E>)(var0 instanceof Set
         ? CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR((Set<E>)var0, var1)
         : HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1));
   }

   @Override
   public boolean containsKey(@Nullable Object var1) {
      return this.asMap().get(var1) != null;
   }

   @Override
   public Collection<V> removeAll(@Nullable Object var1) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIICOCHROOOORCCICIOIOHIOCCROHR.firstNonNull(
         this.asMap().remove(var1), this.unmodifiableEmptyCollection()
      );
   }

   Collection<V> unmodifiableEmptyCollection() {
      return (Collection<V>)(this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR instanceof RHCRHIRRCHRHCHHRIIRICOCOIIOCOO ? Collections.emptySet() : Collections.emptyList());
   }

   @Override
   public void clear() {
      this.entries().clear();
   }

   @Override
   public Collection<V> get(K var1) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(
         this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR.get((K)var1), new HCCOOCCICRRRICHIIIRRCOROCORIHR.ORHIICHHOORORCHROCCICIIICCRHHI(var1)
      );
   }

   @Override
   Collection<Entry<K, V>> createEntries() {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR.entries(), this.ROCIRICCHRCOHRHOHHHOHICCOHCIRO);
   }

   @Override
   Collection<V> createValues() {
      return new OOOIOHHCHOHCIROHHHOCRIIHHCCCRR<>(this);
   }

   @Override
   Iterator<Entry<K, V>> entryIterator() {
      throw new AssertionError("should never be called");
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return new HCCOOCCICRRRICHIIIRRCOROCORIHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   @Override
   Set<K> createKeySet() {
      return this.asMap().keySet();
   }

   boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super Entry<K, Collection<V>>> var1
   ) {
      Iterator var2 = this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR.asMap().entrySet().iterator();
      boolean var3 = false;

      while (var2.hasNext()) {
         Entry var4 = (Entry)var2.next();
         Object var5 = var4.getKey();
         Collection var6 = OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (Collection<V>)var4.getValue(), new HCCOOCCICRRRICHIIIRRCOROCORIHR.ORHIICHHOORORCHROCCICIIICCRHHI(var5)
         );
         if (!var6.isEmpty() && var1.apply(RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry(var5, var6))) {
            if (var6.size() == ((Collection)var4.getValue()).size()) {
               var2.remove();
            } else {
               var6.clear();
            }

            var3 = true;
         }
      }

      return var3;
   }

   @Override
   CICCCORRCIIORIRHIRRCORRRCOIHCC<K> RHOCHIOIIOHCRIOIICIIROCOHRHHCC() {
      return new HCCOOCCICRRRICHIIIRRCOROCORIHR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
   }

   final class ORHIICHHOORORCHROCCICIIICCRHHI
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<V> {
      private final K OIOHOCOICRRHIRHORCRCHCROOOIROC;

      ORHIICHHOORORCHROCCICIIICCRHHI(K var2) {
         this.OIOHOCOICRRHIRHORCRCHCROOOIROC = (K)var2;
      }

      @Override
      public boolean apply(@Nullable V var1) {
         return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.satisfies(this.OIOHOCOICRRHIRHORCRCHCROOOIROC, (V)var1);
      }
   }

   class OROIHROHIRIOOOCCICOOOICHRCOCHI extends OCICCHRRRCCIIRIIORORCCCHIIRICI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, V> {
      OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         super(HCCOOCCICRRRICHIIIRRCOROCORIHR.this);
      }

      @Override
      public int remove(@Nullable Object var1, int var2) {
         IICORCHRCRCHRIRHCRRORIIRORCHCC.checkNonnegative(var2, "occurrences");
         if (var2 == 0) {
            return this.count(var1);
         } else {
            Collection var3 = HCCOOCCICRRRICHIIIRRCOROCORIHR.this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR.asMap().get(var1);
            if (var3 == null) {
               return 0;
            } else {
               Object var4 = var1;
               int var5 = 0;
               Iterator var6 = var3.iterator();

               while (var6.hasNext()) {
                  Object var7 = var6.next();
                  if (HCCOOCCICRRRICHIIIRRCOROCORIHR.this.satisfies((K)var4, (V)var7)) {
                     if (++var5 <= var2) {
                        var6.remove();
                     }
                  }
               }

               return var5;
            }
         }
      }

      @Override
      public Set<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K>> entrySet() {
         return new ROCCCRCCICIHCICHCIROHOCCICCHCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<K>() {
            @Override
            CICCCORRCIIORIRHIRRCORRRCOIHCC<K> RHHCHIORCRICHHROOCHCRIHOCIRCHH() {
               return OROIHROHIRIOOOCCICOOOICHRCOCHI.this;
            }

            @Override
            public Iterator<CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K>> iterator() {
               return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.entryIterator();
            }

            @Override
            public int size() {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.keySet().size();
            }

            private boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(
               final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<? super CICCCORRCIIORIRHIRRCORRRCOIHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K>> var1
            ) {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<Entry<K, Collection<V>>>(
                     
                  ) {
                     public boolean apply(Entry<K, Collection<V>> var1x) {
                        return var1.apply(ROCCCRCCICIHCICHCIROHOCCICCHCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var1x.getKey(), ((Collection)var1x.getValue()).size()));
                     }
                  }
               );
            }

            @Override
            public boolean removeAll(Collection<?> var1) {
               return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var1
                  )
               );
            }

            @Override
            public boolean retainAll(Collection<?> var1) {
               return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                        var1
                     )
                  )
               );
            }
         };
      }
   }

   class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<K, Collection<V>> {
      @Override
      public boolean containsKey(@Nullable Object var1) {
         return this.get(var1) != null;
      }

      @Override
      public void clear() {
         HCCOOCCICRRRICHIIIRRCOROCORIHR.this.clear();
      }

      public Collection<V> get(@Nullable Object var1) {
         Collection var2 = HCCOOCCICRRRICHIIIRRCOROCORIHR.this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR.asMap().get(var1);
         if (var2 == null) {
            return null;
         } else {
            var2 = HCCOOCCICRRRICHIIIRRCOROCORIHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var2, HCCOOCCICRRRICHIIIRRCOROCORIHR.this.new ORHIICHHOORORCHROCCICIIICCRHHI(var1)
            );
            return var2.isEmpty() ? null : var2;
         }
      }

      public Collection<V> remove(@Nullable Object var1) {
         Collection var2 = HCCOOCCICRRRICHIIIRRCOROCORIHR.this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR.asMap().get(var1);
         if (var2 == null) {
            return null;
         } else {
            Object var3 = var1;
            ArrayList var4 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList();
            Iterator var5 = var2.iterator();

            while (var5.hasNext()) {
               Object var6 = var5.next();
               if (HCCOOCCICRRRICHIIIRRCOROCORIHR.this.satisfies((K)var3, (V)var6)) {
                  var5.remove();
                  var4.add(var6);
               }
            }

            if (var4.isEmpty()) {
               return null;
            } else {
               return (Collection<V>)(HCCOOCCICRRRICHIIIRRCOROCORIHR.this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR instanceof RHCRHIRRCHRHCHHRIIRICOCOIIOCOO
                  ? Collections.unmodifiableSet(CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.newLinkedHashSet(var4))
                  : Collections.unmodifiableList(var4));
            }
         }
      }

      @Override
      Set<K> createKeySet() {
         class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.CIORRIHHOHCOOOHRIIRORCORIIOIRH<K, Collection<V>> {
            OROIHROHIRIOOOCCICOOOICHRCOCHI() {
               super(RHCIRCIHHHIORORHORCHCOIHCRHRHR.this);
            }

            @Override
            public boolean removeAll(Collection<?> var1) {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                        var1
                     )
                  )
               );
            }

            @Override
            public boolean retainAll(Collection<?> var1) {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  RRIOHIIROHIROCIHCICIIHRORCCRRC.CRROROCORRCIRRHIIORHICIRIHICIH(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                           var1
                        )
                     )
                  )
               );
            }

            @Override
            public boolean remove(@Nullable Object var1) {
               return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.remove(var1) != null;
            }
         }

         return new OROIHROHIRIOOOCCICOOOICHRCOCHI();
      }

      @Override
      Set<Entry<K, Collection<V>>> createEntrySet() {
         class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RRIOHIIROHIROCIHCICIIHRORCCRRC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<K, Collection<V>> {
            @Override
            Map<K, Collection<V>> map() {
               return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this;
            }

            @Override
            public Iterator<Entry<K, Collection<V>>> iterator() {
               return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<Entry<K, Collection<V>>>(
                  
               ) {
                  final Iterator<Entry<K, Collection<V>>> OHHCRIRCCIRCROHOCIRRORRHOHCICH = HCCOOCCICRRRICHIIIRRCOROCORIHR.this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR
                     .asMap()
                     .entrySet()
                     .iterator();

                  protected Entry<K, Collection<V>> computeNext() {
                     while (this.OHHCRIRCCIRCROHOCIRRORRHOHCICH.hasNext()) {
                        Entry var1 = this.OHHCRIRCCIRCROHOCIRRORRHOHCICH.next();
                        Object var2 = var1.getKey();
                        Collection var3 = HCCOOCCICRRRICHIIIRRCOROCORIHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           (Collection<V>)var1.getValue(), HCCOOCCICRRRICHIIIRRCOROCORIHR.this.new ORHIICHHOORORCHROCCICIIICCRHHI(var2)
                        );
                        if (!var3.isEmpty()) {
                           return RRIOHIIROHIROCIHCICIIHRORCCRRC.immutableEntry((K)var2, var3);
                        }
                     }

                     return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
                  }
               };
            }

            @Override
            public boolean removeAll(Collection<?> var1) {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var1
                  )
               );
            }

            @Override
            public boolean retainAll(Collection<?> var1) {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                        var1
                     )
                  )
               );
            }

            @Override
            public int size() {
               return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.size(this.iterator());
            }
         }

         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      @Override
      Collection<Collection<V>> createValues() {
         class ORHIICHHOORORCHROCCICIIICCRHHI extends RRIOHIIROHIROCIHCICIIHRORCCRRC.HCCOHCHROCCHIOOHCORCHCOORICRIO<K, Collection<V>> {
            ORHIICHHOORORCHROCCICIIICCRHHI() {
               super(RHCIRCIHHHIORORHORCHCOIHCRHRHR.this);
            }

            @Override
            public boolean remove(@Nullable Object var1) {
               if (var1 instanceof Collection) {
                  Collection var2 = (Collection)var1;
                  Iterator var3 = HCCOOCCICRRRICHIIIRRCOROCORIHR.this.HCCCCHCOIHHORCCIIIRCHOROIOCOCR.asMap().entrySet().iterator();

                  while (var3.hasNext()) {
                     Entry var4 = (Entry)var3.next();
                     Object var5 = var4.getKey();
                     Collection var6 = HCCOOCCICRRRICHIIIRRCOROCORIHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (Collection<V>)var4.getValue(), HCCOOCCICRRRICHIIIRRCOROCORIHR.this.new ORHIICHHOORORCHROCCICIIICCRHHI(var5)
                     );
                     if (!var6.isEmpty() && var2.equals(var6)) {
                        if (var6.size() == ((Collection)var4.getValue()).size()) {
                           var3.remove();
                        } else {
                           var6.clear();
                        }

                        return true;
                     }
                  }
               }

               return false;
            }

            @Override
            public boolean removeAll(Collection<?> var1) {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                        var1
                     )
                  )
               );
            }

            @Override
            public boolean retainAll(Collection<?> var1) {
               return HCCOOCCICRRRICHIIIRRCOROCORIHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  RRIOHIIROHIROCIHCICIIHRORCCRRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                     com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                           var1
                        )
                     )
                  )
               );
            }
         }

         return new ORHIICHHOORORCHROCCICIIICCRHHI();
      }
   }
}
