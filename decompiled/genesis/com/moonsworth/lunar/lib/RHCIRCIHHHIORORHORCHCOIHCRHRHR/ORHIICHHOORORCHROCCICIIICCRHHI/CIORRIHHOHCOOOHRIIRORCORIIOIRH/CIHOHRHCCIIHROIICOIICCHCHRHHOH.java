package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH<T> implements Iterable<T>, Iterator<T> {
   private final T[] RCOROIROCCCIOICHRIOCCOCIRROHRC;
   private int _index;

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(T[] var1) {
      this.RCOROIROCCCIOICHRIOCCOCIRROHRC = (T[])var1;
      this._index = 0;
   }

   @Override
   public boolean hasNext() {
      return this._index < this.RCOROIROCCCIOICHRIOCCOCIRROHRC.length;
   }

   @Override
   public T next() {
      if (this._index >= this.RCOROIROCCCIOICHRIOCCOCIRROHRC.length) {
         throw new NoSuchElementException();
      } else {
         return this.RCOROIROCCCIOICHRIOCCOCIRROHRC[this._index++];
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public Iterator<T> iterator() {
      return this;
   }
}
