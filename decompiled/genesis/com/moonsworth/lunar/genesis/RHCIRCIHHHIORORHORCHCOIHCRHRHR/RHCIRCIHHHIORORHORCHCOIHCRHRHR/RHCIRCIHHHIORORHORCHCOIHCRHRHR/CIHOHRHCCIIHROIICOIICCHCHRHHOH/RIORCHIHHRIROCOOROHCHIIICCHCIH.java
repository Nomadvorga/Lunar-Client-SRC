package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.Map.Entry;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class RIORCHIHHRIROCOOROHCHIIICCHCIH<B>
   extends OHIIIROCRIRROCICORRCCHHHCCHCIR<Class<? extends B>, B>
   implements HORHHICRICRIRORRRICCCOOHOHHIHI<B>,
   Serializable {
   private final Map<Class<? extends B>, B> HHOORCOCIROHCIOORHRHRCHRIHOHHO;

   public static <B> RIORCHIHHRIROCOOROHCHIIICCHCIH<B> HICHCHHOOCOROIIRCOOHRCROCHCHII() {
      return new RIORCHIHHRIROCOOROHCHIIICCHCIH<>(new HashMap<>());
   }

   public static <B> RIORCHIHHRIROCOOROHCHIIICCHCIH<B> OIICHOCICCIICIIOIHCCORIRCCRCHO(Map<Class<? extends B>, B> var0) {
      return new RIORCHIHHRIROCOOROHCHIIICCHCIH<>(var0);
   }

   private RIORCHIHHRIROCOOROHCHIIICCHCIH(Map<Class<? extends B>, B> var1) {
      this.HHOORCOCIROHCIOORHRHRCHRIHOHHO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   @Override
   protected Map<Class<? extends B>, B> delegate() {
      return this.HHOORCOCIROHCIOORHRHRCHRIHOHHO;
   }

   private static <B> Entry<Class<? extends B>, B> checkedEntry(final Entry<Class<? extends B>, B> var0) {
      return new CICIRIHIHICHRCICCCHORCIHCORROO<Class<? extends B>, B>() {
         @Override
         protected Entry<Class<? extends B>, B> delegate() {
            return var0;
         }

         @Override
         public B setValue(B var1) {
            return super.setValue(RIORCHIHHRIROCOOROHCHIIICCHCIH.cast((Class<B>)this.getKey(), var1));
         }
      };
   }

   @Override
   public Set<Entry<Class<? extends B>, B>> entrySet() {
      return new ICOHOOOOCRIRIHCIICICIRRCCROIHO<Entry<Class<? extends B>, B>>() {
         @Override
         protected Set<Entry<Class<? extends B>, B>> delegate() {
            return RIORCHIHHRIROCOOROHCHIIICCHCIH.this.delegate().entrySet();
         }

         @Override
         public Spliterator<Entry<Class<? extends B>, B>> spliterator() {
            return COCRRIIORICRHHIIIIORHRCHRIOCHR.map(
               this.delegate().spliterator(), var0 -> RIORCHIHHRIROCOOROHCHIIICCHCIH.checkedEntry((Entry<Class<? extends B>, B>)var0)
            );
         }

         @Override
         public Iterator<Entry<Class<? extends B>, B>> iterator() {
            return new IIHRORROCCCIOOHICIHRRROIIIOIOC<Entry<Class<? extends B>, B>, Entry<Class<? extends B>, B>>(this.delegate().iterator()) {
               Entry<Class<? extends B>, B> transform(Entry<Class<? extends B>, B> var1) {
                  return RIORCHIHHRIROCOOROHCHIIICCHCIH.checkedEntry(var1);
               }
            };
         }

         @Override
         public Object[] toArray() {
            return this.standardToArray();
         }

         @Override
         public <T> T[] toArray(T[] var1) {
            return (T[])this.standardToArray((T[])var1);
         }
      };
   }

   @CanIgnoreReturnValue
   public B put(Class<? extends B> var1, B var2) {
      return super.put(var1, cast(var1, var2));
   }

   @Override
   public void putAll(Map<? extends Class<? extends B>, ? extends B> var1) {
      LinkedHashMap var2 = new LinkedHashMap(var1);

      for (Entry var4 : var2.entrySet()) {
         cast((Class)var4.getKey(), var4.getValue());
      }

      super.putAll(var2);
   }

   @CanIgnoreReturnValue
   @Override
   public <T extends B> T putInstance(Class<T> var1, T var2) {
      return cast(var1, this.put(var1, (B)var2));
   }

   @Override
   public <T extends B> T getInstance(Class<T> var1) {
      return cast(var1, this.get(var1));
   }

   @CanIgnoreReturnValue
   private static <B, T extends B> T cast(Class<T> var0, B var1) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.<T>wrap(
            var0
         )
         .cast(var1);
   }

   private Object writeReplace() {
      return new RIORCHIHHRIROCOOROHCHIIICCHCIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(this.delegate());
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<B> implements Serializable {
      private final Map<Class<? extends B>, B> RCICRORCIOOHHRCCHOCCHROCOCHHOO;
      private static final long ORHCICIIIOROCIHCRHICIHIIRRCCRR = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<Class<? extends B>, B> var1) {
         this.RCICRORCIOOHHRCCHOCCHROCOCHHOO = var1;
      }

      Object readResolve() {
         return RIORCHIHHRIROCOOROHCHIIICCHCIH.OIICHOCICCIICIIOIHCCORIRCCRCHO(this.RCICRORCIOOHHRCCHOCCHROCOCHHOO);
      }
   }
}
