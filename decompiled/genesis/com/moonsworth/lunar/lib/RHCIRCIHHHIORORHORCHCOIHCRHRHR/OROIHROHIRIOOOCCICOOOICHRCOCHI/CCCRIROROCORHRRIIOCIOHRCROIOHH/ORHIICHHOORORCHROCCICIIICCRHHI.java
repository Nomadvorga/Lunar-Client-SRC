package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.io.EOFException;
import java.io.InputStream;

public interface ORHIICHHOORORCHROCCICIIICCRHHI {
   boolean HRICRCHORIIHHHCHHHIHOIOHRIHORH();

   byte nextByte();

   void reset();

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ORHIICHHOORORCHROCCICIIICCRHHI {
      protected final InputStream HRRRRROHICHOOHHCHIOROCRCRIIIRI;
      protected final byte[] OIHROCOORHHRICOOICOCRICRRHOICH;
      protected final int OHIRRCOHRRCHOORHIHOCRRHOOCHCOI;
      protected int HRIRORIRICROORRCRIRORRCRCHOOCI;
      protected int HOHHIOCRROHCIHRICHHRHICORRORCC;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(InputStream var1, byte[] var2) {
         this.HRRRRROHICHOOHHCHIOROCRCRIIIRI = var1;
         this.OIHROCOORHHRICOOICOCRICRRHOICH = var2;
         this.OHIRRCOHRRCHOORHIHOCRRHOOCHCOI = 0;
         this.HOHHIOCRROHCIHRICHHRHICORRORCC = 0;
         this.HRIRORIRICROORRCRIRORRCRCHOOCI = 0;
      }

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(byte[] var1) {
         this(var1, 0, var1.length);
      }

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(byte[] var1, int var2, int var3) {
         this.HRRRRROHICHOOHHCHIOROCRCRIIIRI = null;
         this.OIHROCOORHHRICOOICOCRICRRHOICH = var1;
         this.HOHHIOCRROHCIHRICHHRHICORRORCC = var2;
         this.OHIRRCOHRRCHOORHIHOCRRHOOCHCOI = var2;
         this.HRIRORIRICROORRCRIRORRCRCHOOCI = var2 + var3;
      }

      @Override
      public boolean HRICRCHORIIHHHCHHHIHOIOHRIHORH() {
         if (this.HOHHIOCRROHCIHRICHHRHICORRORCC < this.HRIRORIRICROORRCRIRORRCRCHOOCI) {
            return true;
         } else if (this.HRRRRROHICHOOHHCHIOROCRCRIIIRI == null) {
            return false;
         } else {
            int var1 = this.OIHROCOORHHRICOOICOCRICRRHOICH.length - this.HOHHIOCRROHCIHRICHHRHICORRORCC;
            if (var1 < 1) {
               return false;
            } else {
               int var2 = this.HRRRRROHICHOOHHCHIOROCRCRIIIRI.read(this.OIHROCOORHHRICOOICOCRICRRHOICH, this.HOHHIOCRROHCIHRICHHRHICORRORCC, var1);
               if (var2 <= 0) {
                  return false;
               } else {
                  this.HRIRORIRICROORRCRIRORRCRCHOOCI += var2;
                  return true;
               }
            }
         }
      }

      @Override
      public byte nextByte() {
         if (this.HOHHIOCRROHCIHRICHHRHICORRORCC >= this.HRIRORIRICROORRCRIRORRCRCHOOCI && !this.HRICRCHORIIHHHCHHHIHOIOHRIHORH()) {
            throw new EOFException(
               "Failed auto-detect: could not read more than "
                  + this.HOHHIOCRROHCIHRICHHRHICORRORCC
                  + " bytes (max buffer size: "
                  + this.OIHROCOORHHRICOOICOCRICRRHOICH.length
                  + ")"
            );
         } else {
            return this.OIHROCOORHHRICOOICOCRICRRHOICH[this.HOHHIOCRROHCIHRICHHRHICORRORCC++];
         }
      }

      @Override
      public void reset() {
         this.HOHHIOCRROHCIHRICHHRHICORRORCC = this.OHIRRCOHRRCHOORHIHOCRRHOOCHCOI;
      }

      public OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, CIHOHRHCCIIHROIICOIICCHCHRHHOH var2) {
         return new OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.HRRRRROHICHOOHHCHIOROCRCRIIIRI,
            this.OIHROCOORHHRICOOICOCRICRRHOICH,
            this.OHIRRCOHRRCHOORHIHOCRRHOOCHCOI,
            this.HRIRORIRICROORRCRIRORRCRCHOOCI - this.OHIRRCOHRRCHOORHIHOCRRHOOCHCOI,
            var1,
            var2
         );
      }
   }
}
