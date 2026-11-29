package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Collection;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class ICOHOOOOCRIRIHCIICICIRRCCROIHO<E> extends IOIRHRCORCORHCHIIIOOCHIRICCCRC<E> implements Set<E> {
   protected ICOHOOOOCRIRIHCIICICIRRCCROIHO() {
   }

   protected abstract Set<E> delegate();

   @Override
   public boolean equals(@Nullable Object var1) {
      return var1 == this || this.delegate().equals(var1);
   }

   @Override
   public int hashCode() {
      return this.delegate().hashCode();
   }

   @Override
   protected boolean standardRemoveAll(Collection<?> var1) {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.removeAllImpl(
         this,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         )
      );
   }

   protected boolean standardEquals(@Nullable Object var1) {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.equalsImpl(this, var1);
   }

   protected int standardHashCode() {
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.hashCodeImpl(this);
   }
}
