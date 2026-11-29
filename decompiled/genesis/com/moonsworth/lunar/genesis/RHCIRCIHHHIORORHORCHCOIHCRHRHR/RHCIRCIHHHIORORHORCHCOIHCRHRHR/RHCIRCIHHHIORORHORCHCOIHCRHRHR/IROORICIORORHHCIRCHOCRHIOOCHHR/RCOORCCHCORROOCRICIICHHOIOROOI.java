package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHRIIOHRRICCRRCRHHRHCHHHRRCIIH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICIRIHIHICHRCICCCHORCIHCORROO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ICOHOOOOCRIRIHCIICICIRRCCROIHO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OHIIIROCRIRROCICORRCCHHHCCHCIR;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRIOHIIROHIROCIHCICIIHRORCCRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public final class RCOORCCHCORROOCRICIICHHOIOROOI<B>
   extends OHIIIROCRIRROCICORRCCHHHCCHCIR<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends B>, B>
   implements IHCOHCICCORIIRCIRIORIICICHOIRC<B> {
   private final Map<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends B>, B> HOHOHOIRROOROHRCCCHCRCOIHCCRCI = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMap();

   @Nullable
   @Override
   public <T extends B> T getInstance(Class<T> var1) {
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var1));
   }

   @Nullable
   @Override
   public <T extends B> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> var1) {
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1.CRICCCCIHRRCCOIIHHCHORRHOOOHCR());
   }

   @CanIgnoreReturnValue
   @Nullable
   @Override
   public <T extends B> T putInstance(Class<T> var1, @Nullable T var2) {
      return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var1), (T)var2);
   }

   @CanIgnoreReturnValue
   @Nullable
   @Override
   public <T extends B> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> var1, @Nullable T var2) {
      return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.CRICCCCIHRRCCOIIHHCHORRHOOOHCR(), (T)var2);
   }

   @Deprecated
   @CanIgnoreReturnValue
   public B OROIHROHIRIOOOCCICOOOICHRCOCHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends B> var1, B var2) {
      throw new UnsupportedOperationException("Please use putInstance() instead.");
   }

   @Deprecated
   @Override
   public void putAll(Map<? extends IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends B>, ? extends B> var1) {
      throw new UnsupportedOperationException("Please use putInstance() instead.");
   }

   @Override
   public Set<Entry<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends B>, B>> entrySet() {
      return RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.transformEntries(super.entrySet());
   }

   @Override
   protected Map<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends B>, B> delegate() {
      return this.HOHOHOIRROOROHRCCCHCRCOIHCCRCI;
   }

   @Nullable
   private <T extends B> T CIHOHRHCCIIHROIICOIICCHCHRHHOH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> var1, @Nullable T var2) {
      return (T)this.HOHOHOIRROOROHRCCCHCRCOIHCCRCI.put(var1, (B)var2);
   }

   @Nullable
   private <T extends B> T OROIHROHIRIOOOCCICOOOICHRCOCHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> var1) {
      return (T)this.HOHOHOIRROOROHRCCCHCRCOIHCCRCI.get(var1);
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> extends CICIRIHIHICHRCICCCHORCIHCORROO<K, V> {
      private final Entry<K, V> RCIHIOIOICIRRIHCHCIHCOIOIIRRHI;

      static <K, V> Set<Entry<K, V>> transformEntries(final Set<Entry<K, V>> var0) {
         return new ICOHOOOOCRIRIHCIICICIRRCCROIHO<Entry<K, V>>() {
            @Override
            protected Set<Entry<K, V>> delegate() {
               return var0;
            }

            @Override
            public Iterator<Entry<K, V>> iterator() {
               return RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.transformEntries(super.iterator());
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

      private static <K, V> Iterator<Entry<K, V>> transformEntries(Iterator<Entry<K, V>> var0) {
         return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Entry<K, V>, Entry<K, V>>() {
            public Entry<K, V> apply(Entry<K, V> var1) {
               return new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var1);
            }
         });
      }

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Entry<K, V> var1) {
         this.RCIHIOIOICIRRIHCHCIHCOIOIIRRHI = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      protected Entry<K, V> delegate() {
         return this.RCIHIOIOICIRRIHCHCIHCOIOIIRRHI;
      }

      @Override
      public V setValue(V var1) {
         throw new UnsupportedOperationException();
      }
   }
}
