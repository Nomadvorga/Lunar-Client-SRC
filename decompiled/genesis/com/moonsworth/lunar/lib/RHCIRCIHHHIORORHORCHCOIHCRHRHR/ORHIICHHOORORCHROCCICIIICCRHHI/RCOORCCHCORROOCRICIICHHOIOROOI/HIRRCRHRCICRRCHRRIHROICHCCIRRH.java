package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;

public class HIRRCRHRCICRRCHRRIHROICHCCIRRH extends CRROROCORRCIRRHIIORHICIRIHICIH implements Serializable {
   private static final long ICIIORRICCRIHROCOCOORHHICOOROR = 1L;
   protected final Class<?> OHCOHIICHHHIHIIORICOCIIIROHCOH;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OHRHRORHCRCCCHHHCICRIHIORIHOOH;
   protected final String HCROOHHCCHROCHROOIHOCIHOROCCHC;

   public HIRRCRHRCICRRCHRRIHROICHCCIRRH(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var1,
      Class<?> var2,
      String var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4
   ) {
      super(var1, null);
      this.OHCOHIICHHHIHIIORICOCIIIROHCOH = var2;
      this.OHRHRORHCRCCCHHHCICRIHIORIHOOH = var4;
      this.HCROOHHCCHROCHROOIHOCIHOROCCHC = var3;
   }

   @Override
   public OROIHROHIRIOOOCCICOOOICHRCOCHI OROIHROHIRIOOOCCICOOOICHRCOCHI(OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      return this;
   }

   public Field IOOIHCCIRCCIICIHIRHIRRROIRCHOO() {
      return null;
   }

   @Override
   public int getModifiers() {
      return 0;
   }

   @Override
   public String getName() {
      return this.HCROOHHCCHROCHROOIHOCIHOROCCHC;
   }

   @Override
   public Class<?> getRawType() {
      return this.OHRHRORHCRCCCHHHCICRIHIORIHOOH.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getType() {
      return this.OHRHRORHCRCCCHHHCICRIHIORIHOOH;
   }

   @Override
   public Class<?> getDeclaringClass() {
      return this.OHCOHIICHHHIHIIORICOCIIIROHCOH;
   }

   @Override
   public Member RCHROOCIORIHIOCCHOHHCCRIHHHOOC() {
      return null;
   }

   @Override
   public void HOHIHIIOOCICCHCHRCOIRRHIHICOHO(Object var1, Object var2) {
      throw new IllegalArgumentException("Cannot set virtual property '" + this.HCROOHHCCHROCHROOIHOCIHOROCCHC + "'");
   }

   @Override
   public Object getValue(Object var1) {
      throw new IllegalArgumentException("Cannot get virtual property '" + this.HCROOHHCCHROCHROOIHOCIHOROCCHC + "'");
   }

   public int getAnnotationCount() {
      return 0;
   }

   @Override
   public int hashCode() {
      return this.HCROOHHCCHROCHROOIHOCIHOROCCHC.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         var1, this.getClass()
      )) {
         return false;
      } else {
         HIRRCRHRCICRRCHRRIHROICHCCIRRH var2 = (HIRRCRHRCICRRCHRRIHROICHCCIRRH)var1;
         return var2.OHCOHIICHHHIHIIORICOCIIIROHCOH == this.OHCOHIICHHHIHIIORICOCIIIROHCOH
            && var2.HCROOHHCCHROCHROOIHOCIHOROCCHC.equals(this.HCROOHHCCHROCHROOIHOCIHOROCCHC);
      }
   }

   @Override
   public String toString() {
      return "[virtual " + this.getFullName() + "]";
   }
}
