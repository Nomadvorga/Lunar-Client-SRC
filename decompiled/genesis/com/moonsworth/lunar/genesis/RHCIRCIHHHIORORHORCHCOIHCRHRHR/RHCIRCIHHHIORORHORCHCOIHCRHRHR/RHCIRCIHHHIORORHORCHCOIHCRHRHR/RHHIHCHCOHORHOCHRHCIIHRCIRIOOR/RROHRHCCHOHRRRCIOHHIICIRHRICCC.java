package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIRRCRRCIICRRIRICCOHRROHIOICO;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

class RROHRHCCHOHRRRCIOHHIICIRHRICCC<K, V> {
   private final Map<K, V> HOOHCIRHRHIIHOHRRIOORCIRRIIHHC;
   @Nullable
   private transient volatile Entry<K, V> cacheEntry;

   RROHRHCCHOHRRRCIOHHIICIRHRICCC(Map<K, V> var1) {
      this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   @CanIgnoreReturnValue
   public final V HICIOHHOROCHOCRHOHCCHHOCCIHOHO(@Nullable K var1, @Nullable V var2) {
      this.clearCache();
      return this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC.put((K)var1, (V)var2);
   }

   @CanIgnoreReturnValue
   public final V IIHRIRRICRCIHHCRCIIROIROROCHOI(@Nullable Object var1) {
      this.clearCache();
      return this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC.remove(var1);
   }

   public final void RHOOHRIOOICRORIIHOCHHOCOCHCOII() {
      this.clearCache();
      this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC.clear();
   }

   public V get(@Nullable Object var1) {
      Object var2 = this.getIfCached(var1);
      return (V)(var2 != null ? var2 : this.HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(var1));
   }

   public final V HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(@Nullable Object var1) {
      return this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC.get(var1);
   }

   public final boolean ICRIORROHOOHHHHIOCHRIHOIRCCCHH(@Nullable Object var1) {
      return this.getIfCached(var1) != null || this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC.containsKey(var1);
   }

   public final Set<K> RCIRCIOROOIOIOHCOICIIROOIIHORH() {
      return new AbstractSet<K>() {
         public HIIRRCRRCIICRRIRICCOHRROHIOICO<K> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
            final Iterator var1 = RROHRHCCHOHRRRCIOHHIICIRHRICCC.this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC.entrySet().iterator();
            return new HIIRRCRRCIICRRIRICCOHRROHIOICO<K>() {
               @Override
               public boolean hasNext() {
                  return var1.hasNext();
               }

               @Override
               public K next() {
                  Entry var1x = (Entry)var1.next();
                  RROHRHCCHOHRRRCIOHHIICIRHRICCC.this.cacheEntry = var1x;
                  return (K)var1x.getKey();
               }
            };
         }

         @Override
         public int size() {
            return RROHRHCCHOHRRRCIOHHIICIRHRICCC.this.HOOHCIRHRHIIHOHRRIOORCIRRIIHHC.size();
         }

         @Override
         public boolean contains(@Nullable Object var1) {
            return RROHRHCCHOHRRRCIOHHIICIRHRICCC.this.ICRIORROHOOHHHHIOCHRIHOIRCCCHH(var1);
         }
      };
   }

   protected V getIfCached(@Nullable Object var1) {
      Entry var2 = this.cacheEntry;
      return (V)(var2 != null && var2.getKey() == var1 ? var2.getValue() : null);
   }

   protected void clearCache() {
      this.cacheEntry = null;
   }
}
