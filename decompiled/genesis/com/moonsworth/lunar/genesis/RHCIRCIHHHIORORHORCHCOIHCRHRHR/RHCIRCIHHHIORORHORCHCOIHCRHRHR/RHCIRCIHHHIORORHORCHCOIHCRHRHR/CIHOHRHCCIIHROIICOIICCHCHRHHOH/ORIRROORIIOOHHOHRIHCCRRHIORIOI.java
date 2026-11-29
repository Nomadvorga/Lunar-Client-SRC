package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public interface ORIRROORIIOOHHOHRIHCCRRHIORIOI<K, V> extends Map<K, V> {
   @CanIgnoreReturnValue
   @Nullable
   @Override
   V put(@Nullable K var1, @Nullable V var2);

   @CanIgnoreReturnValue
   @Nullable
   V forcePut(@Nullable K var1, @Nullable V var2);

   @Override
   void putAll(Map<? extends K, ? extends V> var1);

   Set<V> values();

   ORIRROORIIOOHHOHRIHCCRRHIORIOI<V, K> OCOCCRIOOCOHOIRORIOCIIOHRIIOHO();
}
