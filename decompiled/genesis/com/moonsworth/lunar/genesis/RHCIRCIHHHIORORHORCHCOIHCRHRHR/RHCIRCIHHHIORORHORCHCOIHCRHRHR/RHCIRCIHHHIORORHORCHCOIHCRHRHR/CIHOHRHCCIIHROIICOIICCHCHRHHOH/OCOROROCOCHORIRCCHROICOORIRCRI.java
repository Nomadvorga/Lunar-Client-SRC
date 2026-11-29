package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.Spliterator;
import java.util.Spliterators;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true,
   emulated = true
)
final class OCOROROCOCHORIRCCHROICOORIRCRI<E> extends RIHOIOIHIIHHORRORRIICOCHRCIIII<E> {
   static final OCOROROCOCHORIRCCHROICOORIRCRI<Object> CRCCHROOHIRHOCCIOIRRIRCIOIIRHI = new OCOROROCOCHORIRCCHROICOORIRCRI<>(new Object[0], 0, null, 0);
   private final transient Object[] ROIHOICIOROIOROOHRCOIRHCRRROIC;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   final transient Object[] IRIIIOHHRCOIIRCRCRHCHOIOICRIRO;
   private final transient int RHRIOOCRIHRCRHHCRRIOHIHIOROIOR;
   private final transient int RRIIHROORRHHCHHOHCOHCHCRICHROI;

   OCOROROCOCHORIRCCHROICOORIRCRI(Object[] var1, int var2, Object[] var3, int var4) {
      this.ROIHOICIOROIOROOHRCOIRHCRRROIC = var1;
      this.IRIIIOHHRCOIIRCRCRHCHOIOICRIRO = var3;
      this.RHRIOOCRIHRCRHHCRRIOHIHIOROIOR = var4;
      this.RRIIHROORRHHCHHOHCOHCHCRICHROI = var2;
   }

   @Override
   public boolean contains(@Nullable Object var1) {
      Object[] var2 = this.IRIIIOHHRCOIIRCRCRHCHOIOICRIRO;
      if (var1 != null && var2 != null) {
         int var5 = CHIHCIRIIICHHOORIOHRCCCHIHIIOC.smearedHash(var1);

         while (true) {
            var5 &= this.RHRIOOCRIHRCRHHCRRIOHIHIOROIOR;
            Object var4 = var2[var5];
            if (var4 == null) {
               return false;
            }

            if (var4.equals(var1)) {
               return true;
            }

            var5++;
         }
      } else {
         return false;
      }
   }

   @Override
   public int size() {
      return this.ROIHOICIOROIOROOHRCOIRHCRRROIC.length;
   }

   @Override
   public HIIRRCRRCIICRRIRICCOHRROHIOICO<E> COCHRCIRHHRCROOORIHRCIRHRHHCIH() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.IIHCRRRORCCHCOCRHOIHICRHROHRHO((E[])this.ROIHOICIOROIOROOHRCOIRHCRRROIC);
   }

   @Override
   public Spliterator<E> spliterator() {
      return Spliterators.spliterator(this.ROIHOICIOROIOROOHRCOIRHCRRROIC, 1297);
   }

   @Override
   Object[] internalArray() {
      return this.ROIHOICIOROIOROOHRCOIRHCRRROIC;
   }

   @Override
   int internalArrayStart() {
      return 0;
   }

   @Override
   int internalArrayEnd() {
      return this.ROIHOICIOROIOROOHRCOIRHCRRROIC.length;
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      System.arraycopy(this.ROIHOICIOROIOROOHRCOIRHCRRROIC, 0, var1, var2, this.ROIHOICIOROIOROOHRCOIRHCRRROIC.length);
      return var2 + this.ROIHOICIOROIOROOHRCOIRHCRRROIC.length;
   }

   @Override
   CIIRCOCIRRROCRCICORRRIOCRRIRRC<E> IHOOOOOICOROHRRRRRIRRORIHCROOI() {
      return (CIIRCOCIRRROCRCICORRRIOCRRIRRC<E>)(this.IRIIIOHHRCOIIRCRCRHCHOIOICRIRO == null
         ? CIIRCOCIRRROCRCICORRRIOCRRIRRC.HRIOHCOHCIOHCIHIOCCRCCHIROCOOR()
         : new IIHRIRRICRCIHHCRCIIROIROROCHOI<>(this, this.ROIHOICIOROIOROOHRCOIRHCRRROIC));
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public int hashCode() {
      return this.RRIIHROORRHHCHHOHCOHCHCRICHROI;
   }

   @Override
   boolean isHashCodeFast() {
      return true;
   }
}
