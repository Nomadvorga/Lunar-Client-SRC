package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import java.util.Arrays;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends CRORHCOICCROICICCIOHROHOCIROOR {
   private static final long RRCOCHHCOCOOCOHHRHHRHCHOHOIORI = 2L;
   static final CIHOHRHCCIIHROIICOIICCHCHRHHOH IICHIOOIHCCHRCROHHRIOCHOHRRRIR = new CIHOHRHCCIIHROIICOIICCHCHRHHOH(new byte[0]);
   protected final byte[] _data;

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(byte[] var1) {
      this._data = var1;
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(byte[] var1, int var2, int var3) {
      if (var2 == 0 && var3 == var1.length) {
         this._data = var1;
      } else {
         this._data = new byte[var3];
         System.arraycopy(var1, var2, this._data, 0, var3);
      }
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH RCRHCHOORIOOIHHCIIIROHIOIOOCCO(byte[] var0) {
      if (var0 == null) {
         return null;
      } else {
         return var0.length == 0 ? IICHIOOIHCCHRCROHHRIOCHOHRRRIR : new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0);
      }
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH IROIOHIOOCRRCROHIRIOHIRRRRHCRI(byte[] var0, int var1, int var2) {
      if (var0 == null) {
         return null;
      } else {
         return var2 == 0 ? IICHIOOIHCCHRCROHHRIOCHOHRRRIR : new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0, var1, var2);
      }
   }

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR HCRRORRCROCOOCOHHIOROHCCORIOOI() {
      return IROORICIORORHHCIRCHOCRHIOOCHHR.BINARY;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI RRRRIRHCCOCCHCORRRHHHIICHOOIHH() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_EMBEDDED_OBJECT;
   }

   @Override
   public byte[] HRORHIOICIHHOICROHHOHOOIHRHCIH() {
      return this._data;
   }

   @Override
   public String OHROOIOCIIHHIORORCOHRIRCIOOCII() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIOHRRCROIRIOORRHCIICHHHCOCHCR()
         .ORHIICHHOORORCHROCCICIIICCRHHI(this._data, false);
   }

   @Override
   public final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.HRIIOIIIRCHHCIIRCOHHHRCROOHCOH().OCRIRCRCCOOOIHOHCHHOCOIIIIIROR(), this._data, 0, this._data.length);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return !(var1 instanceof CIHOHRHCCIIHROIICOIICCHCHRHHOH) ? false : Arrays.equals(((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1)._data, this._data);
      }
   }

   @Override
   public int hashCode() {
      return this._data == null ? -1 : this._data.length;
   }
}
