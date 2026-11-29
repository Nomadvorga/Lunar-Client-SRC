package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.net.URL;

public abstract class IICORCHRCRCHRIRHCRRORIIRORCHCC implements IIHCRRRORCCHCOCRHOIHICRHROHRHO, Serializable {
   private static final long OROORIHRHHHCOHCIOCRIRHOIOORHRC = 2L;

   public abstract boolean HHRHIICOCIOCIHHIIORIIIRICIHOCH();

   public abstract boolean HHRRORIIRCOHICRHHOCHHCRHOORIHI();

   public abstract boolean CRIHCCCIOROIROROCHOIROHHHOORCR();

   public abstract Class<? extends ORHIICHHOORORCHROCCICIIICCRHHI> CCHHRIHRHCIRORRHHIOOICHHRICOHO();

   public abstract Class<? extends ORHIICHHOORORCHROCCICIIICCRHHI> IRIOCHIHIIICOROIORRHCOCOOIOHCO();

   public abstract boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1);

   public abstract String OHOOCOCRHCROHHIHCHROCRRHHCOCII();

   public abstract boolean ORHIICHHOORORCHROCCICIIICCRHHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1);

   public abstract boolean ORHIICHHOORORCHROCCICIIICCRHHI(CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1);

   public abstract int COICOOICCICHIHROHIRICROCROOIHR();

   public abstract int OIORCIOHHIRCCRIRHIOOHHIOCHRIOC();

   public abstract int HICOCHOCRCIRHHIIHOCIOIHOHROIOI();

   public abstract int RIOROHCRIIHHOHRRHRHHOICOHHIRRH();

   public abstract CIICOCHROOOORCCICIOIOHIOCCROHR ICOOICHIORRHHHRIRIRHHIHROCIICO();

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IHORCHICRROCRHOIHCOIRHCIHIHCII(byte[] var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IIHCRRRORCCHCOCRHOIHICRHROHRHO(byte[] var1, int var2, int var3);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CCCRIROROCORHRRIIOCIOHRCROIOHH(char[] var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RHCIRCIHHHIORORHORCHCOIHCRHRHR(char[] var1, int var2, int var3);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OROIHROHIRIOOOCCICOOOICHRCOCHI(DataInput var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IHORCHICRROCRHOIHCOIRHCIHIHCII(File var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI HOHIHIIOOCICCHCHRCOIRRHIHICOHO(InputStream var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OROIHROHIRIOOOCCICOOOICHRCOCHI(Reader var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IHRCICOIIICHHCRRHCIOOHIRHIHHOR(String var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OCHHHRRCORHOOIICIROCOCIORICCOH(URL var1);

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IRHOCROOIOOOOROIHORRORHRHIIOIR();

   public abstract IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CRRCIRHIROOHRIHCRIRICCROROIOCH();

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(DataOutput var1, RCOORCCHCORROOCRICIICHHOIOROOI var2);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(DataOutput var1);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(File var1, RCOORCCHCORROOCRICIICHHOIOROOI var2);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH ORIRROORIIOOHHOHRIHCCRRHIORIOI(OutputStream var1);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(OutputStream var1, RCOORCCHCORROOCRICIICHHOIOROOI var2);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(Writer var1);

   protected OutputStream OROIHROHIRIOOOCCICOOOICHRCOCHI(DataOutput var1) {
      return new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
         var1
      );
   }

   protected InputStream RORCHCRHRCIRHCHROIRCOCCICRHOIR(URL var1) {
      if ("file".equals(var1.getProtocol())) {
         String var2 = var1.getHost();
         if (var2 == null || var2.length() == 0) {
            String var3 = var1.getPath();
            if (var3.indexOf(37) < 0) {
               return new FileInputStream(var1.getPath());
            }
         }
      }

      return var1.openStream();
   }

   protected InputStream CCHCIRIHRCIORCCICROORRCCRORRCC(File var1) {
      return new FileInputStream(var1);
   }

   protected OutputStream HCIIOIIIRHRICOHCRICCRRHICHORRI(File var1) {
      return new FileOutputStream(var1);
   }

   protected void CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(byte[] var1, int var2, int var3) {
      if (var1 == null) {
         this.CRRIHRCIHHICCCIHCCOHOCICCOHRHR("Invalid `byte[]` argument: `null`");
      }

      int var4 = var1.length;
      int var5 = var2 + var3;
      int var6 = var2 | var3 | var5 | var4 - var5;
      if (var6 < 0) {
         this.CRRIHRCIHHICCCIHCCOHOCICCOHRHR(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `byte[]` of length %d", var2, var3, var4));
      }
   }

   protected void RCOORCCHCORROOCRICIICHHOIOROOI(char[] var1, int var2, int var3) {
      if (var1 == null) {
         this.CRRIHRCIHHICCCIHCCOHOCICCOHRHR("Invalid `char[]` argument: `null`");
      }

      int var4 = var1.length;
      int var5 = var2 + var3;
      int var6 = var2 | var3 | var5 | var4 - var5;
      if (var6 < 0) {
         this.CRRIHRCIHHICCCIHCCOHOCICCOHRHR(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `char[]` of length %d", var2, var3, var4));
      }
   }

   protected <T> T CRRIHRCIHHICCCIHCCOHOCICCOHRHR(String var1) {
      throw new IllegalArgumentException(var1);
   }
}
