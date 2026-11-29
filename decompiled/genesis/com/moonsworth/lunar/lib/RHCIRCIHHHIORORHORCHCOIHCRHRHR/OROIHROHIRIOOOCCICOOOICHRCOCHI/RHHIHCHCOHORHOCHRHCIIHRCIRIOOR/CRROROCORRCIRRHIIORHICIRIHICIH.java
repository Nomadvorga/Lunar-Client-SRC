package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import java.io.DataInput;
import java.io.EOFException;
import java.io.OutputStream;
import java.io.Writer;
import java.util.Arrays;

public class CRROROCORRCIRRHIIORHICIRIHICIH
   extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private static final int OOOOROOHOHCRCCCROCHCORICIIROIR = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_TRAILING_COMMA
      .getMask();
   private static final int IHCOOICRRIORIOCHICCIRIICICIRRO = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_NUMERIC_LEADING_ZEROS
      .getMask();
   private static final int HHRRIRIICHRRHOROOORORHHRICOOOC = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_NON_NUMERIC_NUMBERS
      .getMask();
   private static final int ROIRROHCIIHHCRCHIOIHRHOIIRHOCR = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_MISSING_VALUES
      .getMask();
   private static final int CIOIIIIRORRROOHIRIRRRCRHROCHOH = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_SINGLE_QUOTES
      .getMask();
   private static final int ROOHIROHHCCRRCROIIRHHHCRCHCORO = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_UNQUOTED_FIELD_NAMES
      .getMask();
   private static final int RHHOHHOROCCCICROCRORHICOHIHOOI = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_COMMENTS
      .getMask();
   private static final int CHRICIHIOIOORCRHROCORCRHOIOHHI = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_YAML_COMMENTS
      .getMask();
   private static final int[] OCIOIHRIIOORICIOOCRIOHIIIIOCOR = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.OCIHIHHOOOHOHOCRIHCCRRHHOIRIRI();
   protected static final int[] HOHOCIICRCHCICOCHIIORHORHRRIIR = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.OORCORCCIOICORCRIHRRIHICCRHICH();
   protected RCIRIOHCCOHCHIHOHIORCIIRCCIIOH OHRHRCCIHRCIHHHOIOHCRIHROOICIR;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RRIHRIHOIIORIICCCCOCRHHIIOROHO;
   protected int[] HRIIIICIOOOIHCIICHRROIOOIRCHRO = new int[16];
   protected boolean OHOOCIOHOORHROROHOIHRRRRHOOIRR;
   private int CORIROCIHCCOCIOHRRORHHOHRRHHIC;
   protected DataInput OOHIIRCIIHORCIHHORHHHHOOIIIICI;
   protected int RORCHIRIHOOCIOOIIRIHRCHORIIOHO = -1;

   public CRROROCORRCIRRHIIORHICIRIHICIH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      int var2,
      DataInput var3,
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var4,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5,
      int var6
   ) {
      super(var1, var2);
      this.OHRHRCCIHRCIHHHOIOHCRIHROOICIR = var4;
      this.RRIHRIHOIIORIICCCCOCRHHIIOROHO = var5;
      this.OOHIIRCIIHORCIHHORHHHHOOIIIICI = var3;
      this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = var6;
   }

   @Override
   public RCIRIOHCCOHCHIHOHIORCIIRCCIIOH RIRCHCOICHHIRCOIOHHOHROOOCOOCO() {
      return this.OHRHRCCIHRCIHHHOIOHCRIHROOICIR;
   }

   @Override
   public void ORHIICHHOORORCHROCCICIIICCRHHI(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var1) {
      this.OHRHRCCIHRCIHHHOIOHCRIHROOICIR = var1;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH<ORIRROORIIOOHHOHRIHCCRRHIORIOI> ICICRORCHROCHOIIHOIOIRCCCCRROC() {
      return OOOHOHHICCOOROOICHIOCIIIRRIIRH;
   }

   @Override
   public int CRHHIICHIHHRROHRRHCORCOHRCHCIO(OutputStream var1) {
      return 0;
   }

   @Override
   public Object OOHCOOIOOROOOCRCRHIHRRHHRIORCO() {
      return this.OOHIIRCIIHORCIHHORHHHHOOIIIICI;
   }

   @Override
   protected void RRCOOICRICHIHCIHIIROHIHIIHHROR() {
   }

   @Override
   protected void IRIOCOHORCIIOCCRHIICICHOIHCHCH() {
      super.IRIOCOHORCIIOCCRHIICICHOIHCHCH();
      this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.release();
   }

   @Override
   public String getText() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
         if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
            this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
            return this.HHHCIRRICICCOOCCHRHIHOICRIIHII();
         } else {
            return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
         }
      } else {
         return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH);
      }
   }

   @Override
   public int CIHOHRHCCIIHROIICOIICCHCHRHHOH(Writer var1) {
      CIHCCCICCIHOORHHIIORCHICRIROCI var2 = this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
      if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
         if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
            this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
            this.IHICIOIHHIRICRORIOOIIHHCHCHRII();
         }

         return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
      } else if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         String var4 = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.RHROCHHCRIIOHCOIOICHICOIHOIHOO();
         var1.write(var4);
         return var4.length();
      } else if (var2 != null) {
         if (var2.isNumeric()) {
            return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
         } else {
            char[] var3 = var2.asCharArray();
            var1.write(var3);
            return var3.length;
         }
      } else {
         return 0;
      }
   }

   @Override
   public String getValueAsString() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
         if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
            this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
            return this.HHHCIRRICICCOOCCHRHIHOICRIIHII();
         } else {
            return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
         }
      } else {
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME
            ? this.RHROCHHCRIIOHCOIOICHICOIHOIHOO()
            : super.IROOOIOIOIRCICCOOCCOOROHCOIIOH(null);
      }
   }

   @Override
   public String IROOOIOIOIRCICCOOCCOOROHCOIIOH(String var1) {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
         if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
            this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
            return this.HHHCIRRICICCOOCCHRHIHOICRIIHII();
         } else {
            return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
         }
      } else {
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME
            ? this.RHROCHHCRIIOHCOIOICHICOIHOIHOO()
            : super.IROOOIOIOIRCICCOOCCOOROHCOIIOH(var1);
      }
   }

   @Override
   public int CRCIIRRHHIHIROICOCICORCHCHCOIH() {
      CIHCCCICCIHOORHHIIORCHICRIROCI var1 = this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
      if (var1 != CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT && var1 != CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT) {
         return super.HOOOHHIHRHOIRIRCOCCRIOIHRRHOHC(0);
      } else {
         if ((this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 1) == 0) {
            if (this.IIOOIIROCIIHCRCIICOCIIHORCOCCO == 0) {
               return this.RRRIRROIIOIIICHIOHOHRIRRHOORCR();
            }

            if ((this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 1) == 0) {
               this.ORHHOIIOROOCOHCCHORROIOOHHCHIR();
            }
         }

         return this.IIOHCHHHICORRHOHOOHICIRCORCROH;
      }
   }

   @Override
   public int HOOOHHIHRHOIRIRCOCCRIOIHRRHOHC(int var1) {
      CIHCCCICCIHOORHHIIORCHICRIROCI var2 = this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
      if (var2 != CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT && var2 != CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT) {
         return super.HOOOHHIHRHOIRIRCOCCRIOIHRRHOHC(var1);
      } else {
         if ((this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 1) == 0) {
            if (this.IIOOIIROCIIHCRCIICOCIIHORCOCCO == 0) {
               return this.RRRIRROIIOIIICHIOHOHRIRRHOORCR();
            }

            if ((this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 1) == 0) {
               this.ORHHOIIOROOCOHCCHORROIOOHHCHIR();
            }
         }

         return this.IIOHCHHHICORRHOHOOHICIRCORCROH;
      }
   }

   protected final String CIHOHRHCCIIHROIICOIICCHCHRHHOH(CIHCCCICCIHOORHHIIORCHICRIROCI var1) {
      if (var1 == null) {
         return null;
      } else {
         switch (var1.id()) {
            case 5:
               return this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.RHROCHHCRIIOHCOIOICHICOIHOIHOO();
            case 6:
            case 7:
            case 8:
               return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
            default:
               return var1.asString();
         }
      }
   }

   @Override
   public char[] CHHRORCRORICCIIRCCCIIRIRHOOOHC() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != null) {
         switch (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH.id()) {
            case 5:
               if (!this.RCIOCRCCHHRHOCHCHOIHIRCHORICHI) {
                  String var1 = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.RHROCHHCRIIOHCOIOICHICOIHOIHOO();
                  int var2 = var1.length();
                  if (this.HHOICCHIHHRORHHCICHCIRHIHRCOOO == null) {
                     this.HHOICCHIHHRORHHCICHCIRHIHRCOOO = this.RRRRIOCCICOOOOIICCROOCCIHHCIRR.ICHOCRHICHICHCROIRCIHIIIOIIOCC(var2);
                  } else if (this.HHOICCHIHHRORHHCICHCIRHIHRCOOO.length < var2) {
                     this.HHOICCHIHHRORHHCICHCIRHIHRCOOO = new char[var2];
                  }

                  var1.getChars(0, var2, this.HHOICCHIHHRORHHCICHCIRHIHRCOOO, 0);
                  this.RCIOCRCCHHRHOCHCHOIHIRCHORICHI = true;
               }

               return this.HHOICCHIHHRORHHCICHCIRHIHRCOOO;
            case 6:
               if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
                  this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
                  this.IHICIOIHHIRICRORIOOIIHHCHCHRII();
               }
            case 7:
            case 8:
               return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OOORIIRCCROHHRHHOHCICCCOHIOROC();
            default:
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH.asCharArray();
         }
      } else {
         return null;
      }
   }

   @Override
   public int IICHIHOHRCIRRORHOOOCCCHORIHHCO() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
         if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
            this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
            this.IHICIOIHHIRICRORIOOIIHHCHCHRII();
         }

         return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.size();
      } else if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         return this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.RHROCHHCRIIOHCOIOICHICOIHOIHOO().length();
      } else if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != null) {
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH.isNumeric()
            ? this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.size()
            : this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH.asCharArray().length;
      } else {
         return 0;
      }
   }

   @Override
   public int RHCCHHCOCCCIIHOICOCHHCOIOOHHHC() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != null) {
         switch (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH.id()) {
            case 5:
               return 0;
            case 6:
               if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
                  this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
                  this.IHICIOIHHIRICRORIOOIIHHCHCHRII();
               }
            case 7:
            case 8:
               return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHCCHHCOCCCIIHOICOCHHCOIOOHHHC();
         }
      }

      return 0;
   }

   @Override
   public byte[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING
         && (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_EMBEDDED_OBJECT || this.OCORHHRHCICHCHHOOROICRRRHCIORC == null)) {
         this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO(
            "Current token (" + this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary"
         );
      }

      if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
         try {
            this.OCORHHRHCICHCHHOOROICRRRHCIORC = this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
         } catch (IllegalArgumentException var3) {
            throw this.CIIHCHHHCCOIHIROIOCHIRRCHHHOOI("Failed to decode VALUE_STRING as base64 (" + var1 + "): " + var3.getMessage());
         }

         this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
      } else if (this.OCORHHRHCICHCHHOOROICRRRHCIORC == null) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = this.RCOHHICCHCIIIOOCHOHCRROIHIOICH();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getText(), var2, var1);
         this.OCORHHRHCICHCHHOOROICRRRHCIORC = var2.toByteArray();
      }

      return this.OCORHHRHCICHCHHOOROICRRRHCIORC;
   }

   @Override
   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, OutputStream var2
   ) {
      if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR && this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
         byte[] var8 = this.RRRRIOCCICOOOOIICCROOCCIHHCIRR.CRCIHOIRICHOHORHHRHCCOOOOHRHRC();

         int var4;
         try {
            var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var8);
         } finally {
            this.RRRRIOCCICOOOOIICCROOCCIHHCIRR.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(var8);
         }

         return var4;
      } else {
         byte[] var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
         var2.write(var3);
         return var3.length;
      }
   }

   protected int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      OutputStream var2,
      byte[] var3
   ) {
      int var4 = 0;
      int var5 = var3.length - 3;
      int var6 = 0;

      while (true) {
         int var7 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var7 > 32) {
            int var20;
            int var22;
            label89: {
               label90: {
                  var20 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var7);
                  if (var20 < 0) {
                     if (var7 == 34) {
                        break label90;
                     }

                     var20 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var7, 0);
                     if (var20 < 0) {
                        continue;
                     }
                  }

                  if (var4 > var5) {
                     var6 += var4;
                     var2.write(var3, 0, var4);
                     var4 = 0;
                  }

                  var7 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                  var20 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var7);
                  if (var20 < 0) {
                     var20 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var7, 1);
                  }

                  var22 = var20 << 6 | var20;
                  var7 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                  var20 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var7);
                  if (var20 < 0) {
                     if (var20 != -2) {
                        if (var7 == 34) {
                           var22 >>= 4;
                           var3[var4++] = (byte)var22;
                           if (var1.OHOHHCIHCCRRHCRCOIOIHIROIHOOCH()) {
                              this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
                           }
                           break label90;
                        }

                        var20 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var7, 2);
                     }

                     if (var20 == -2) {
                        var7 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                        if (var1.HHHHOHROIIRHIHCRCRICCHHRCIHIIH(var7) || var7 == 92 && this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var7, 3) == -2) {
                           var22 >>= 4;
                           var3[var4++] = (byte)var22;
                           continue;
                        }

                        throw this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var7, 3, "expected padding character '" + var1.IOOHIOICOOIORORCHROIOOICIIRHIR() + "'");
                     }
                  }

                  var22 = var22 << 6 | var20;
                  var7 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                  var20 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var7);
                  if (var20 >= 0) {
                     break label89;
                  }

                  if (var20 != -2) {
                     if (var7 == 34) {
                        var22 >>= 2;
                        var3[var4++] = (byte)(var22 >> 8);
                        var3[var4++] = (byte)var22;
                        if (var1.OHOHHCIHCCRRHCRCOIOIHIROIHOOCH()) {
                           this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
                        }
                        break label90;
                     }

                     var20 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var7, 3);
                  }

                  if (var20 == -2) {
                     var22 >>= 2;
                     var3[var4++] = (byte)(var22 >> 8);
                     var3[var4++] = (byte)var22;
                     continue;
                  }
                  break label89;
               }

               this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
               if (var4 > 0) {
                  var6 += var4;
                  var2.write(var3, 0, var4);
               }

               return var6;
            }

            var22 = var22 << 6 | var20;
            var3[var4++] = (byte)(var22 >> 16);
            var3[var4++] = (byte)(var22 >> 8);
            var3[var4++] = (byte)var22;
         }
      }
   }

   @Override
   public CIHCCCICCIHOORHHIIORCHICRIROCI CIORRCRHCOIROOIOICICROIHHICHIO() {
      if (this.OIIHOHHRCIHHORHRROHRCIRHROHICO) {
         return null;
      } else if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         return this.HROIOOCRIIORCRRHCCORHRRRORIIHC();
      } else {
         this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 0;
         if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
            this.OCIROCCHCRRIICHRIIRCOHCHHCIHOH();
         }

         int var1 = this.IHIHOCRHHIRHOCCCRHHOICICCOICIO();
         if (var1 < 0) {
            this.close();
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = null;
         } else {
            this.OCORHHRHCICHCHHOOROICRRRHCIORC = null;
            this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI = this.IOCHIOORIRRICIOHOHHIOHOOHHHORH;
            if (var1 != 93 && var1 != 125) {
               if (this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IOOIRHCORCRROCCOCCOCRIHHRHHHIH()) {
                  if (var1 != 44) {
                     this.IHCOHCICCORIIRCIRIORIICICHOIRC(
                        var1, "was expecting comma to separate " + this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.ORCCHHRHIOOHICHCRHIIOCHIRIIHOO() + " entries"
                     );
                  }

                  var1 = this.IRCCHOHORIRIIRIIHCIOHRICIOHRCO();
                  if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & OOOOROOHOHCRCCCROCHCORICIIROIR) != 0 && (var1 == 93 || var1 == 125)) {
                     this.ORHIHOOIOROOICIOIOCCICOHRIRIIC(var1);
                     return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
                  }
               }

               if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OIIHOHOICHCOCCRHIHHIHRRIRRHRRH()) {
                  return this.ROOCRHHHRRCOHCORIOHIRCOIICHRCI(var1);
               } else {
                  String var2 = this.HIRORORCHRROCHICHHOHHOICIRIRCC(var1);
                  this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.CHROIRCIRICRRRRCCOCRCORHCHCIHH(var2);
                  this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME;
                  var1 = this.HRRCCRHHOIHCIIIIIOOOIRHOCRRCRC();
                  if (var1 == 34) {
                     this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = true;
                     this.ORHICHORROIIHOROHIICCHRHIOCIRO = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
                     return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
                  } else {
                     CIHCCCICCIHOORHHIIORCHICRIROCI var3;
                     switch (var1) {
                        case 43:
                           if (this.ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
                              var3 = this.IHHIOOHRRCIRIIHRIRCORIRRHHIHII();
                           } else {
                              var3 = this.IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(var1);
                           }
                           break;
                        case 45:
                           var3 = this.CRCOCCRHIOIHCOHIHCROICHCOIIRRH();
                           break;
                        case 46:
                           var3 = this.IIHCRRRORCCHCOCRHOIHICRHROHRHO(false, false);
                           break;
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                           var3 = this.CRRHIOHOICCCCOOCIOICOCHOIOCHRI(var1);
                           break;
                        case 91:
                           var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY;
                           break;
                        case 102:
                           this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("false", 1);
                           var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE;
                           break;
                        case 110:
                           this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("null", 1);
                           var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL;
                           break;
                        case 116:
                           this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("true", 1);
                           var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE;
                           break;
                        case 123:
                           var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT;
                           break;
                        default:
                           var3 = this.IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(var1);
                     }

                     this.ORHICHORROIIHOROHIICCHRHIOCIRO = var3;
                     return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
                  }
               }
            } else {
               this.ORHIHOOIOROOICIOIOCCICOHRIRIIC(var1);
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
            }
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI ROOCRHHHRRCOHCORIOHIRCOIICHRCI(int var1) {
      if (var1 == 34) {
         this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = true;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
      } else {
         switch (var1) {
            case 43:
               if (this.ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
                  return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = this.IHHIOOHRRCIRIIHRIRCORIRRHHIHII();
               }

               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = this.IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(var1);
            case 45:
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = this.CRCOCCRHIOIHCOHIHCROICHCOIIRRH();
            case 46:
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = this.IIHCRRRORCCHCOCRHOIHICRHROHRHO(false, false);
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = this.CRRHIOHOICCCCOOCIOICOCHOIOCHRI(var1);
            case 91:
               this.IIHHCRCCHOIORICCOIICCRHOHCHRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY;
            case 102:
               this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("false", 1);
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE;
            case 110:
               this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("null", 1);
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL;
            case 116:
               this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("true", 1);
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE;
            case 123:
               this.RROOCIICCCCRRCROHRRIIIOHIOIRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT;
            default:
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = this.IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(var1);
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI HROIOOCRIIORCRRHCCORHRRRORIIHC() {
      this.RCIOCRCCHHRHOCHCHOIHIRCHORICHI = false;
      CIHCCCICCIHOORHHIIORCHICRIROCI var1 = this.ORHICHORROIIHOROHIICCHRHIOCIRO;
      this.ORHICHORROIIHOROHIICCHRHIOCIRO = null;
      if (var1 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
         this.IIHHCRCCHOIORICCOIICCRHOHCHRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
      } else if (var1 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT) {
         this.RROOCIICCCCRRCROHRRIIIOHIOIRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
      }

      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = var1;
   }

   @Override
   public void IOIROIHHIRRCCORCCORCRHOORIHHHO() {
      if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
         this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
         this.IHICIOIHHIRICRORIOOIIHHCHCHRII();
      }
   }

   @Override
   public String OIOOICHCICHOICIRCROCIRCRHHIHCO() {
      this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 0;
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         this.HROIOOCRIIORCRRHCCORHRRRORIIHC();
         return null;
      } else {
         if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
            this.OCIROCCHCRRIICHRIIRCOHCHHCIHOH();
         }

         int var1 = this.IRCCHOHORIRIIRIIHCIOHRICIOHRCO();
         this.OCORHHRHCICHCHHOOROICRRRHCIORC = null;
         this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI = this.IOCHIOORIRRICIOHOHHIOHOOHHHORH;
         if (var1 != 93 && var1 != 125) {
            if (this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IOOIRHCORCRROCCOCCOCRIHHRHHHIH()) {
               if (var1 != 44) {
                  this.IHCOHCICCORIIRCIRIORIICICHOIRC(
                     var1, "was expecting comma to separate " + this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.ORCCHHRHIOOHICHCRHIIOCHIRIIHOO() + " entries"
                  );
               }

               var1 = this.IRCCHOHORIRIIRIIHCIOHRICIOHRCO();
               if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & OOOOROOHOHCRCCCROCHCORICIIROIR) != 0 && (var1 == 93 || var1 == 125)) {
                  this.ORHIHOOIOROOICIOIOCCICOHRIRIIC(var1);
                  return null;
               }
            }

            if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OIIHOHOICHCOCCRHIHHIHRRIRRHRRH()) {
               this.ROOCRHHHRRCOHCORIOHIRCOIICHRCI(var1);
               return null;
            } else {
               String var2 = this.HIRORORCHRROCHICHHOHHOICIRIRCC(var1);
               this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.CHROIRCIRICRRRRCCOCRCORHCHCIHH(var2);
               this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME;
               var1 = this.HRRCCRHHOIHCIIIIIOOOIRHOCRRCRC();
               if (var1 == 34) {
                  this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = true;
                  this.ORHICHORROIIHOROHIICCHRHIOCIRO = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
                  return var2;
               } else {
                  CIHCCCICCIHOORHHIIORCHICRIROCI var3;
                  switch (var1) {
                     case 43:
                        if (this.ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
                           var3 = this.IHHIOOHRRCIRIIHRIRCORIRRHHIHII();
                        } else {
                           var3 = this.IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(var1);
                        }
                        break;
                     case 45:
                        var3 = this.CRCOCCRHIOIHCOHIHCROICHCOIIRRH();
                        break;
                     case 46:
                        var3 = this.IIHCRRRORCCHCOCRHOIHICRHROHRHO(false, false);
                     case 48:
                     case 49:
                     case 50:
                     case 51:
                     case 52:
                     case 53:
                     case 54:
                     case 55:
                     case 56:
                     case 57:
                        var3 = this.CRRHIOHOICCCCOOCIOICOCHOIOCHRI(var1);
                        break;
                     case 91:
                        var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY;
                        break;
                     case 102:
                        this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("false", 1);
                        var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE;
                        break;
                     case 110:
                        this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("null", 1);
                        var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL;
                        break;
                     case 116:
                        this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("true", 1);
                        var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE;
                        break;
                     case 123:
                        var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT;
                        break;
                     default:
                        var3 = this.IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(var1);
                  }

                  this.ORHICHORROIIHOROHIICCHRHIOCIRO = var3;
                  return var2;
               }
            }
         } else {
            this.ORHIHOOIOROOICIOIOCCICOHRIRIIC(var1);
            return null;
         }
      }
   }

   @Override
   public String CHCCCOOCHOIRHRHRRHOORROOICRRIR() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         this.RCIOCRCCHHRHOCHCHOIHIRCHORICHI = false;
         CIHCCCICCIHOORHHIIORCHICRIROCI var1 = this.ORHICHORROIIHOROHIICCHRHIOCIRO;
         this.ORHICHORROIIHOROHIICCHRHIOCIRO = null;
         this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = var1;
         if (var1 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
            if (this.OHOOCIOHOORHROROHOIHRRRRHOOIRR) {
               this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
               return this.HHHCIRRICICCOOCCHRHIHOICRIIHII();
            } else {
               return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
            }
         } else {
            if (var1 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
               this.IIHHCRCCHOIORICCOIICCRHOHCHRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            } else if (var1 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT) {
               this.RROOCIICCCCRRCROHRRIIIOHIOIRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            }

            return null;
         }
      } else {
         return this.CIORRCRHCOIROOIOICICROIHHICHIO() == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING ? this.getText() : null;
      }
   }

   @Override
   public int HCIHHOHOIHIRRROCCCOORCICICHCRO(int var1) {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         this.RCIOCRCCHHRHOCHCHOIHIRCHORICHI = false;
         CIHCCCICCIHOORHHIIORCHICRIROCI var2 = this.ORHICHORROIIHOROHIICCHRHIOCIRO;
         this.ORHICHORROIIHOROHIICCHRHIOCIRO = null;
         this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = var2;
         if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT) {
            return this.CCRRIIHHHCIIHIRORRHCOCOCIOOHOC();
         } else {
            if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
               this.IIHHCRCCHOIORICCOIICCRHOHCHRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            } else if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT) {
               this.RROOCIICCCCRRCROHRRIIIOHIOIRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            }

            return var1;
         }
      } else {
         return this.CIORRCRHCOIROOIOICICROIHHICHIO() == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT ? this.CCRRIIHHHCIIHIRORRHCOCOCIOOHOC() : var1;
      }
   }

   @Override
   public long HCCHCHCCOHIICIORIRORRIRRHIHROH(long var1) {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         this.RCIOCRCCHHRHOCHCHOIHIRCHORICHI = false;
         CIHCCCICCIHOORHHIIORCHICRIROCI var3 = this.ORHICHORROIIHOROHIICCHRHIOCIRO;
         this.ORHICHORROIIHOROHIICCHRHIOCIRO = null;
         this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = var3;
         if (var3 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT) {
            return this.getLongValue();
         } else {
            if (var3 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
               this.IIHHCRCCHOIORICCOIICCRHOHCHRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            } else if (var3 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT) {
               this.RROOCIICCCCRRCROHRRIIIOHIOIRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            }

            return var1;
         }
      } else {
         return this.CIORRCRHCOIROOIOICICROIHHICHIO() == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT ? this.getLongValue() : var1;
      }
   }

   @Override
   public Boolean RRHHOCIIROROHIRRCROHOIRHOOOIHH() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         this.RCIOCRCCHHRHOCHCHOIHIRCHORICHI = false;
         CIHCCCICCIHOORHHIIORCHICRIROCI var2 = this.ORHICHORROIIHOROHIICCHRHIOCIRO;
         this.ORHICHORROIIHOROHIICCHRHIOCIRO = null;
         this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = var2;
         if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE) {
            return Boolean.TRUE;
         } else if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE) {
            return Boolean.FALSE;
         } else {
            if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
               this.IIHHCRCCHOIORICCOIICCRHOHCHRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            } else if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT) {
               this.RROOCIICCCCRRCROHRRIIIOHIOIRRR(this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, this.CCCHCHCRCROICOHIHOCIHOIRCIHHRI);
            }

            return null;
         }
      } else {
         CIHCCCICCIHOORHHIIORCHICRIROCI var1 = this.CIORRCRHCOIROOIOICICROIHHICHIO();
         if (var1 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE) {
            return Boolean.TRUE;
         } else {
            return var1 == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE ? Boolean.FALSE : null;
         }
      }
   }

   @Deprecated
   protected final CIHCCCICCIHOORHHIIORCHICRIROCI CHCCRRRHHHIIRCCOCIOIROOIHRRHIR() {
      return this.IIHCRRRORCCHCOCRHOIHICRHROHRHO(false, false);
   }

   protected final CIHCCCICCIHOORHHIIORCHICRIROCI IIHCRRRORCCHCOCRHOIHICRHROHRHO(boolean var1, boolean var2) {
      if (!this.ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) {
         return this.IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(46);
      } else {
         char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
         int var4 = 0;
         if (var1) {
            var3[var4++] = '-';
         }

         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4, 46, var1, 0);
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CRRHIOHOICCCCOOCIOICOCHOIOCHRI(int var1) {
      char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int var3;
      if (var1 == 48) {
         var1 = this.RHRIRCOIRCOOCORRRCIHRHIIIHICOC();
         if (var1 <= 57 && var1 >= 48) {
            var3 = 0;
         } else {
            if (var1 == 120 || var1 == 88) {
               return this.HRHRHOIHHCROROIOIRHOCRRIROCIRH(var1, false);
            }

            var2[0] = '0';
            var3 = 1;
         }
      } else {
         var2[0] = (char)var1;
         var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         var3 = 1;
      }

      int var4;
      for (var4 = var3; var1 <= 57 && var1 >= 48; var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte()) {
         var4++;
         if (var3 >= var2.length) {
            var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var3 = 0;
         }

         var2[var3++] = (char)var1;
      }

      if (var1 != 46 && var1 != 101 && var1 != 69) {
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
         if (this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IIHHOROIRORHHRCHHOIOIIIHHCRIRI()) {
            this.IORHHORIHIHIRRIHRHRIIOOROORRCO();
         } else {
            this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = var1;
         }

         return this.RCOORCCHCORROOCRICIICHHOIOROOI(false, var4);
      } else {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3, var1, false, var4);
      }
   }

   protected final CIHCCCICCIHOORHHIIORCHICRIROCI IHHIOOHRRCIRIIHRIRCORIRRHHIHII() {
      return this.IIIHCHORHIICIRRIRCICCHCIORIRIO(false);
   }

   protected final CIHCCCICCIHOORHHIIORCHICRIROCI CRCOCCRHIOIHCOHIHCROICHCOIIRRH() {
      return this.IIIHCHORHIICIRRIRCICCHCIORIRIO(true);
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI IIIHCHORHIICIRRIRCICCHCIORIRIO(boolean var1) {
      char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int var3 = 0;
      if (var1) {
         var2[var3++] = '-';
      }

      int var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      var2[var3++] = (char)var4;
      if (var4 <= 48) {
         if (var4 != 48) {
            if (var4 == 46) {
               return this.IIHCRRRORCCHCOCRHOIHICRHROHRHO(var1, true);
            }

            return this.ORHIICHHOORORCHROCCICIIICCRHHI(var4, var1, true);
         }

         var4 = this.RHRIRCOIRCOOCORRRCIHRHIIIHICOC();
      } else {
         if (var4 > 57) {
            return this.ORHIICHHOORORCHROCCICIIICCRHHI(var4, var1, true);
         }

         var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      }

      int var5;
      for (var5 = 1; var4 <= 57 && var4 >= 48; var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte()) {
         var5++;
         if (var3 >= var2.length) {
            var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var3 = 0;
         }

         var2[var3++] = (char)var4;
      }

      if (var4 != 46 && var4 != 101 && var4 != 69) {
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
         this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = var4;
         if (this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IIHHOROIRORHHRCHHOIOIIIHHCRIRI()) {
            this.IORHHORIHIHIRRIHRHRIIOOROORRCO();
         }

         return this.RCOORCCHCORROOCRICIICHHOIOROOI(var1, var5);
      } else {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3, var4, var1, var5);
      }
   }

   private final int RHRIRCOIRCOOCORRRCIHRHIIIHICOC() {
      int var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if (var1 >= 48 && var1 <= 57) {
         if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & IHCOOICRRIORIOCHICCIRIICICIRRO) == 0) {
            this.IIICHRROHRRRRCRRCIHIHHIRROHORO("Leading zeroes not allowed");
         }

         while (var1 == 48) {
            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         }

         return var1;
      } else {
         return var1;
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI RHCIRCIHHHIORORHORCHCOIHCRHRHR(char[] var1, int var2, int var3, boolean var4, int var5) {
      int var6 = 0;
      if (var3 == 46) {
         if (var2 >= var1.length) {
            var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var2 = 0;
         }

         var1[var2++] = (char)var3;

         while (true) {
            var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if (var3 < 48 || var3 > 57) {
               if (var6 == 0 && !this.ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) {
                  this.CRROROCORRCIRRHIIORHICIRIHICIH(var3, "Decimal point not followed by a digit");
               }
               break;
            }

            var6++;
            if (var2 >= var1.length) {
               var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
               var2 = 0;
            }

            var1[var2++] = (char)var3;
         }
      }

      int var7 = 0;
      if (var3 == 101 || var3 == 69) {
         if (var2 >= var1.length) {
            var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var2 = 0;
         }

         var1[var2++] = (char)var3;
         var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var3 == 45 || var3 == 43) {
            if (var2 >= var1.length) {
               var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
               var2 = 0;
            }

            var1[var2++] = (char)var3;
            var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         }

         while (var3 <= 57 && var3 >= 48) {
            var7++;
            if (var2 >= var1.length) {
               var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
               var2 = 0;
            }

            var1[var2++] = (char)var3;
            var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         }

         if (var7 == 0) {
            this.CRROROCORRCIRRHIIORHICIRIHICIH(var3, "Exponent indicator not followed by a digit");
         }
      }

      this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = var3;
      if (this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IIHHOROIRORHHRCHHOIOIIIHHCRIRI()) {
         this.IORHHORIHIHIRRIHRHRIIOOROORRCO();
      }

      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var5, var6, var7);
   }

   private final void IORHHORIHIHIRRIHRHRIIOOROORRCO() {
      int var1 = this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO;
      if (var1 > 32) {
         this.OHHCCHICCCRCROCORCRHHROCCOOHRI(var1);
      } else {
         this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = -1;
         if (var1 == 13 || var1 == 10) {
            this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
         }
      }
   }

   protected final String HIRORORCHRROCHICHHOHHOICIRIRCC(int var1) {
      if (var1 != 34) {
         return this.ICIIRIHRIHHCIOCHORCRCHIOCCHORH(var1);
      } else {
         int[] var2 = HOHOCIICRCHCICOCHIIORHORHRRIIR;
         int var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var2[var3] == 0) {
            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if (var2[var1] == 0) {
               var3 = var3 << 8 | var1;
               var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               if (var2[var1] == 0) {
                  var3 = var3 << 8 | var1;
                  var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                  if (var2[var1] == 0) {
                     var3 = var3 << 8 | var1;
                     var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                     if (var2[var1] == 0) {
                        this.CORIROCIHCCOCIOHRRORHHOHRRHHIC = var3;
                        return this.OHRIOHIRHOHRHOHOHRHCHHRROHHRIR(var1);
                     } else {
                        return var1 == 34 ? this.ROIOIHCIRICCCROIORHRCHCROHCIHR(var3, 4) : this.CCHCIRIHRCIORCCICROORRCCRORRCC(var3, var1, 4);
                     }
                  } else {
                     return var1 == 34 ? this.ROIOIHCIRICCCROIORHRCHCROHCIHR(var3, 3) : this.CCHCIRIHRCIORCCICROORRCCRORRCC(var3, var1, 3);
                  }
               } else {
                  return var1 == 34 ? this.ROIOIHCIRICCCROIORHRCHCROHCIHR(var3, 2) : this.CCHCIRIHRCIORCCICROORRCCRORRCC(var3, var1, 2);
               }
            } else {
               return var1 == 34 ? this.ROIOIHCIRICCCROIORHRCHCROHCIHR(var3, 1) : this.CCHCIRIHRCIORCCICROORRCCRORRCC(var3, var1, 1);
            }
         } else {
            return var3 == 34 ? "" : this.CCHCIRIHRCIORCCICROORRCCRORRCC(0, var3, 0);
         }
      }
   }

   private final String OHRIOHIRHOHRHOHOHRHCHHRROHHRIR(int var1) {
      int[] var2 = HOHOCIICRCHCICOCHIIORHORHRRIIR;
      int var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if (var2[var3] != 0) {
         return var3 == 34
            ? this.HCIIOIIIRHRICOHCRICCRRHICHORRI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, 1)
            : this.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, var3, 1);
      } else {
         var1 = var1 << 8 | var3;
         var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var2[var3] != 0) {
            return var3 == 34
               ? this.HCIIOIIIRHRICOHCRICCRRHICHORRI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, 2)
               : this.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, var3, 2);
         } else {
            var1 = var1 << 8 | var3;
            var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if (var2[var3] != 0) {
               return var3 == 34
                  ? this.HCIIOIIIRHRICOHCRICCRRHICHORRI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, 3)
                  : this.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, var3, 3);
            } else {
               var1 = var1 << 8 | var3;
               var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               if (var2[var3] != 0) {
                  return var3 == 34
                     ? this.HCIIOIIIRHRICOHCRICCRRHICHORRI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, 4)
                     : this.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var1, var3, 4);
               } else {
                  return this.IROOHRICRICIIIIIRHOHCRRRICHORO(var3, var1);
               }
            }
         }
      }
   }

   private final String IROOHRICRICIIIIIRHOHCRRRICHORO(int var1, int var2) {
      int[] var3 = HOHOCIICRCHCICOCHIIORHORHRRIIR;
      int var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if (var3[var4] != 0) {
         return var4 == 34
            ? this.HIRHRIOROIICIHRHHHOOHOIOICCCOI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, 1)
            : this.CRRCORCHIOCRROCCCHRORCOORCCRCI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, var4, 1);
      } else {
         var1 = var1 << 8 | var4;
         var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var3[var4] != 0) {
            return var4 == 34
               ? this.HIRHRIOROIICIHRHHHOOHOIOICCCOI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, 2)
               : this.CRRCORCHIOCRROCCCHRORCOORCCRCI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, var4, 2);
         } else {
            var1 = var1 << 8 | var4;
            var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if (var3[var4] != 0) {
               return var4 == 34
                  ? this.HIRHRIOROIICIHRHHHOOHOIOICCCOI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, 3)
                  : this.CRRCORCHIOCRROCCCHRORCOORCCRCI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, var4, 3);
            } else {
               var1 = var1 << 8 | var4;
               var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               if (var3[var4] != 0) {
                  return var4 == 34
                     ? this.HIRHRIOROIICIHRHHHOOHOIOICCCOI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, 4)
                     : this.CRRCORCHIOCRROCCCHRORCOORCCRCI(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, var1, var4, 4);
               } else {
                  return this.OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(var4, var2, var1);
               }
            }
         }
      }
   }

   private final String OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(int var1, int var2, int var3) {
      this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[0] = this.CORIROCIHCCOCIOHRRORHHOHRRHHIC;
      this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[1] = var2;
      this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[2] = var3;
      int[] var4 = HOHOCIICRCHCICOCHIIORHORHRRIIR;
      int var5 = 3;

      while (true) {
         int var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var4[var6] != 0) {
            return var6 == 34
               ? this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, 1)
               : this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, var6, 1);
         }

         var1 = var1 << 8 | var6;
         var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var4[var6] != 0) {
            if (var6 == 34) {
               return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, 2);
            }

            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, var6, 2);
         }

         var1 = var1 << 8 | var6;
         var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var4[var6] != 0) {
            if (var6 == 34) {
               return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, 3);
            }

            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, var6, 3);
         }

         var1 = var1 << 8 | var6;
         var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var4[var6] != 0) {
            if (var6 == 34) {
               return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, 4);
            }

            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5, var1, var6, 4);
         }

         if (var5 >= this.HRIIIICIOOOIHCIICHRROIOOIRCHRO.length) {
            this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = ORHIICHHOORORCHROCCICIIICCRHHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, var5);
         }

         this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[var5++] = var1;
         var1 = var6;
      }
   }

   private final String CCHCIRIHRCIORCCICROORRCCRORRCC(int var1, int var2, int var3) {
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, 0, var1, var2, var3);
   }

   private final String CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(int var1, int var2, int var3, int var4) {
      this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[0] = var1;
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, 1, var2, var3, var4);
   }

   private final String CRRCORCHIOCRROCCCHRORCOORCCRCI(int var1, int var2, int var3, int var4, int var5) {
      this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[0] = var1;
      this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[1] = var2;
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, 2, var3, var4, var5);
   }

   protected final String OROIHROHIRIOOOCCICOOOICHRCOCHI(int[] var1, int var2, int var3, int var4, int var5) {
      int[] var6 = HOHOCIICRCHCICOCHIIORHORHRRIIR;

      while (true) {
         if (var6[var4] != 0) {
            if (var4 == 34) {
               if (var5 > 0) {
                  if (var2 >= var1.length) {
                     this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var1 = ORHIICHHOORORCHROCCICIIICCRHHI(var1, var1.length);
                  }

                  var1[var2++] = HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(var3, var5);
               }

               String var7 = this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2);
               if (var7 == null) {
                  var7 = this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, var2, var5);
               }

               return var7;
            }

            if (var4 != 92) {
               this.OCHHHRRCORHOOIICIROCOCIORICCOH(var4, "name");
            } else {
               var4 = this.IOCCRIOOIHIRROCHCOOHCROOOCOIHR();
            }

            if (var4 > 127) {
               if (var5 >= 4) {
                  if (var2 >= var1.length) {
                     this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var1 = ORHIICHHOORORCHROCCICIIICCRHHI(var1, var1.length);
                  }

                  var1[var2++] = var3;
                  var3 = 0;
                  var5 = 0;
               }

               if (var4 < 2048) {
                  var3 = var3 << 8 | 192 | var4 >> 6;
                  var5++;
               } else {
                  var3 = var3 << 8 | 224 | var4 >> 12;
                  if (++var5 >= 4) {
                     if (var2 >= var1.length) {
                        this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var1 = ORHIICHHOORORCHROCCICIIICCRHHI(var1, var1.length);
                     }

                     var1[var2++] = var3;
                     var3 = 0;
                     var5 = 0;
                  }

                  var3 = var3 << 8 | 128 | var4 >> 6 & 63;
                  var5++;
               }

               var4 = 128 | var4 & 63;
            }
         }

         if (var5 < 4) {
            var5++;
            var3 = var3 << 8 | var4;
         } else {
            if (var2 >= var1.length) {
               this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var1 = ORHIICHHOORORCHROCCICIIICCRHHI(var1, var1.length);
            }

            var1[var2++] = var3;
            var3 = var4;
            var5 = 1;
         }

         var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      }
   }

   protected String ICIIRIHRIHHCIOCHORCRCHIOCCHORH(int var1) {
      if (var1 == 39 && (this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & CIOIIIIRORRROOHIRIRRRCRHROCHOH) != 0) {
         return this.RIIHRRHHHOOCRIIIHRICCCOOIRORCH();
      } else {
         if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & ROOHIROHHCCRRCROIIRHHHCRCHCORO) == 0) {
            char var2 = (char)this.HHRHCRHRHORCIRHCCICORORCHICHOR(var1);
            this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2, "was expecting double-quote to start field name");
         }

         int[] var8 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CRHHCICIOOHICHRCIHOROOHCHHOOIR();
         if (var8[var1] != 0) {
            this.IHCOHCICCORIIRCIRIORIICICHOIRC(
               var1, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name"
            );
         }

         int[] var3 = this.HRIIIICIOOOIHCIICHRROIOOIRCHRO;
         int var4 = 0;
         int var5 = 0;
         int var6 = 0;

         do {
            if (var6 < 4) {
               var6++;
               var5 = var5 << 8 | var1;
            } else {
               if (var4 >= var3.length) {
                  this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var3 = ORHIICHHOORORCHROCCICIIICCRHHI(var3, var3.length);
               }

               var3[var4++] = var5;
               var5 = var1;
               var6 = 1;
            }

            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         } while (var8[var1] == 0);

         this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = var1;
         if (var6 > 0) {
            if (var4 >= var3.length) {
               this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var3 = ORHIICHHOORORCHROCCICIIICCRHHI(var3, var3.length);
            }

            var3[var4++] = var5;
         }

         String var7 = this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var3, var4);
         if (var7 == null) {
            var7 = this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var3, var4, var6);
         }

         return var7;
      }
   }

   protected String RIIHRRHHHOOCRIIIHRICCCOOIRORCH() {
      int var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if (var1 == 39) {
         return "";
      } else {
         int[] var2 = this.HRIIIICIOOOIHCIICHRROIOOIRCHRO;
         int var3 = 0;
         int var4 = 0;
         int var5 = 0;

         for (int[] var6 = HOHOCIICRCHCICOCHIIORHORHRRIIR; var1 != 39; var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte()) {
            if (var1 != 34 && var6[var1] != 0) {
               if (var1 != 92) {
                  this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1, "name");
               } else {
                  var1 = this.IOCCRIOOIHIRROCHCOOHCROOOCOIHR();
               }

               if (var1 > 127) {
                  if (var5 >= 4) {
                     if (var3 >= var2.length) {
                        this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var2 = ORHIICHHOORORCHROCCICIIICCRHHI(var2, var2.length);
                     }

                     var2[var3++] = var4;
                     var4 = 0;
                     var5 = 0;
                  }

                  if (var1 < 2048) {
                     var4 = var4 << 8 | 192 | var1 >> 6;
                     var5++;
                  } else {
                     var4 = var4 << 8 | 224 | var1 >> 12;
                     if (++var5 >= 4) {
                        if (var3 >= var2.length) {
                           this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var2 = ORHIICHHOORORCHROCCICIIICCRHHI(var2, var2.length);
                        }

                        var2[var3++] = var4;
                        var4 = 0;
                        var5 = 0;
                     }

                     var4 = var4 << 8 | 128 | var1 >> 6 & 63;
                     var5++;
                  }

                  var1 = 128 | var1 & 63;
               }
            }

            if (var5 < 4) {
               var5++;
               var4 = var4 << 8 | var1;
            } else {
               if (var3 >= var2.length) {
                  this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var2 = ORHIICHHOORORCHROCCICIIICCRHHI(var2, var2.length);
               }

               var2[var3++] = var4;
               var4 = var1;
               var5 = 1;
            }
         }

         if (var5 > 0) {
            if (var3 >= var2.length) {
               this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var2 = ORHIICHHOORORCHROCCICIIICCRHHI(var2, var2.length);
            }

            var2[var3++] = HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(var4, var5);
         }

         String var7 = this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var3);
         if (var7 == null) {
            var7 = this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2, var3, var5);
         }

         return var7;
      }
   }

   private final String ROIOIHCIRICCCROIORHRCHCROHCIHR(int var1, int var2) {
      var1 = HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(var1, var2);
      String var3 = this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.IORCORORHROIIOCICRROCORRIHROHO(var1);
      if (var3 != null) {
         return var3;
      } else {
         this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[0] = var1;
         return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, 1, var2);
      }
   }

   private final String HCIIOIIIRHRICOHCRICCRRHICHORRI(int var1, int var2, int var3) {
      var2 = HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(var2, var3);
      String var4 = this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.ROIOIHCIRICCCROIORHRCHCROHCIHR(var1, var2);
      if (var4 != null) {
         return var4;
      } else {
         this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[0] = var1;
         this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[1] = var2;
         return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, 2, var3);
      }
   }

   private final String HIRHRIOROIICIHRHHHOOHOIOICCCOI(int var1, int var2, int var3, int var4) {
      var3 = HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(var3, var4);
      String var5 = this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.HCIIOIIIRHRICOHCRICCRRHICHORRI(var1, var2, var3);
      if (var5 != null) {
         return var5;
      } else {
         int[] var6 = this.HRIIIICIOOOIHCIICHRROIOOIRCHRO;
         var6[0] = var1;
         var6[1] = var2;
         var6[2] = HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(var3, var4);
         return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var6, 3, var4);
      }
   }

   private final String OROIHROHIRIOOOCCICOOOICHRCOCHI(int[] var1, int var2, int var3, int var4) {
      if (var2 >= var1.length) {
         this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var1 = ORHIICHHOORORCHROCCICIIICCRHHI(var1, var1.length);
      }

      var1[var2++] = HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(var3, var4);
      String var5 = this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2);
      return var5 == null ? this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, var2, var4) : var5;
   }

   private final String CCCRIROROCORHRRIIOCIOHRCROIOHH(int[] var1, int var2, int var3) {
      int var4 = (var2 << 2) - 4 + var3;
      int var5;
      if (var3 < 4) {
         var5 = var1[var2 - 1];
         var1[var2 - 1] = var5 << (4 - var3 << 3);
      } else {
         var5 = 0;
      }

      char[] var6 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int var7 = 0;
      int var8 = 0;

      while (var8 < var4) {
         int var9 = var1[var8 >> 2];
         int var10 = var8 & 3;
         var9 = var9 >> (3 - var10 << 3) & 0xFF;
         var8++;
         if (var9 > 127) {
            byte var11;
            if ((var9 & 224) == 192) {
               var9 &= 31;
               var11 = 1;
            } else if ((var9 & 240) == 224) {
               var9 &= 15;
               var11 = 2;
            } else if ((var9 & 248) == 240) {
               var9 &= 7;
               var11 = 3;
            } else {
               this.CROOIHRCOOHCIHRHROROCCROORIICO(var9);
               var9 = 1;
               var11 = 1;
            }

            if (var8 + var11 > var4) {
               this.ORHIICHHOORORCHROCCICIIICCRHHI(" in field name", CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME);
            }

            int var12 = var1[var8 >> 2];
            var10 = var8 & 3;
            var12 >>= 3 - var10 << 3;
            var8++;
            if ((var12 & 192) != 128) {
               this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var12);
            }

            var9 = var9 << 6 | var12 & 63;
            if (var11 > 1) {
               var12 = var1[var8 >> 2];
               var10 = var8 & 3;
               var12 >>= 3 - var10 << 3;
               var8++;
               if ((var12 & 192) != 128) {
                  this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var12);
               }

               var9 = var9 << 6 | var12 & 63;
               if (var11 > 2) {
                  var12 = var1[var8 >> 2];
                  var10 = var8 & 3;
                  var12 >>= 3 - var10 << 3;
                  var8++;
                  if ((var12 & 192) != 128) {
                     this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var12 & 0xFF);
                  }

                  var9 = var9 << 6 | var12 & 63;
               }
            }

            if (var11 > 2) {
               var9 -= 65536;
               if (var7 >= var6.length) {
                  var6 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
               }

               var6[var7++] = (char)(55296 + (var9 >> 10));
               var9 = 56320 | var9 & 1023;
            }
         }

         if (var7 >= var6.length) {
            var6 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
         }

         var6[var7++] = (char)var9;
      }

      String var13 = new String(var6, 0, var7);
      if (var3 < 4) {
         var1[var2 - 1] = var5;
      }

      return this.RRIHRIHOIIORIICCCCOCRHHIIOROHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13, var1, var2);
   }

   @Override
   protected void IHICIOIHHIRICRORIOOIIHHCHCHRII() {
      int var1 = 0;
      char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int[] var3 = OCIOIHRIIOORICIOOCRIOHIIIIOCOR;
      int var4 = var2.length;

      do {
         int var5 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var3[var5] != 0) {
            if (var5 == 34) {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var1);
               return;
            } else {
               this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2, var1, var5);
               return;
            }
         }

         var2[var1++] = (char)var5;
      } while (var1 < var4);

      this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2, var1, this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte());
   }

   private String HHHCIRRICICCOOCCHRHIHOICRIIHII() {
      int var1 = 0;
      char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int[] var3 = OCIOIHRIIOORICIOOCRIOHIIIIOCOR;
      int var4 = var2.length;

      do {
         int var5 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var3[var5] != 0) {
            if (var5 == 34) {
               return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRIIRICCIHRIIRCIROIICOIRHHRIIC(var1);
            } else {
               this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2, var1, var5);
               return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
            }
         }

         var2[var1++] = (char)var5;
      } while (var1 < var4);

      this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2, var1, this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte());
      return this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
   }

   private final void IHCOHCICCORIIRCIRIORIICICHOIRC(char[] var1, int var2, int var3) {
      int[] var4 = OCIOIHRIIOORICIOOCRIOHIIIIOCOR;
      int var5 = var1.length;

      while (true) {
         while (var4[var3] != 0) {
            if (var3 == 34) {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
               return;
            }

            switch (var4[var3]) {
               case 1:
                  var3 = this.IOCCRIOOIHIRROCHCOOHCROOOCOIHR();
                  break;
               case 2:
                  var3 = this.CCCOIICHRIIIOOCCRIOOOCOCROHHCC(var3);
                  break;
               case 3:
                  var3 = this.OOOOHOHOOCORRRRHORHIICOIICRCRC(var3);
                  break;
               case 4:
                  var3 = this.IROCHHHIHOHRCIRRIIROIRIRICRORO(var3);
                  if (var2 >= var1.length) {
                     var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                     var2 = 0;
                     var5 = var1.length;
                  }

                  var1[var2++] = (char)(55296 | var3 >> 10);
                  var3 = 56320 | var3 & 1023;
                  break;
               default:
                  if (var3 < 32) {
                     this.OCHHHRRCORHOOIICIROCOCIORICCOH(var3, "string value");
                  } else {
                     this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var3);
                  }
            }

            if (var2 >= var1.length) {
               var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
               var2 = 0;
               var5 = var1.length;
            }

            var1[var2++] = (char)var3;
            var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         }

         if (var2 >= var5) {
            var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var2 = 0;
            var5 = var1.length;
         }

         var1[var2++] = (char)var3;
         var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      }
   }

   protected void OCIROCCHCRRIICHRIIRCOHCHHCIHOH() {
      this.OHOOCIOHOORHROROHOIHRRRRHOOIRR = false;
      int[] var1 = OCIOIHRIIOORICIOOCRIOHIIIIOCOR;

      while (true) {
         int var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var1[var2] != 0) {
            if (var2 == 34) {
               return;
            }

            switch (var1[var2]) {
               case 1:
                  this.IOCCRIOOIHIRROCHCOOHCROOOCOIHR();
                  break;
               case 2:
                  this.HHRHRRIOOCIRIIHOIICOHHCCRRORIC();
                  break;
               case 3:
                  this.IRIICCCOIIORCRIIOCIORRHOIHHCOR();
                  break;
               case 4:
                  this.IRHOOIRICIROIHRCCIRHOOIHRORRHO();
                  break;
               default:
                  if (var2 < 32) {
                     this.OCHHHRRCORHOOIICIROCOCIORICCOH(var2, "string value");
                  } else {
                     this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var2);
                  }
            }
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI IIOCCRCCCIHRHRRHOOIRIIIRRHCIIC(int var1) {
      switch (var1) {
         case 43:
            return this.ORHIICHHOORORCHROCCICIIICCRHHI(this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte(), false, true);
         case 73:
            this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("Infinity", 1);
            if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & HHRRIRIICHRRHOROOORORHHRICOOOC) != 0) {
               return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR("Infinity", Double.POSITIVE_INFINITY);
            }

            this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Non-standard token 'Infinity': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
            break;
         case 78:
            this.IHHIHHCRHRRICOORHOOHRIHRHICRRH("NaN", 1);
            if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & HHRRIRIICHRRHOROOORORHHRICOOOC) != 0) {
               return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR("NaN", Double.NaN);
            }

            this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Non-standard token 'NaN': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
            break;
         case 93:
            if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OOHOOORCHCRRCIHCOCHCCROROHIICH()) {
               break;
            }
         case 44:
            if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IIHHOROIRORHHRCHHOIOIIIHHCRIRI()
               && (this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & ROIRROHCIIHHCRCHIOIHRHOIIRHOCR) != 0) {
               this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = var1;
               return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL;
            }
         case 125:
            this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1, "expected a value");
         case 39:
            if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & CIOIIIIRORRROOHIRIRRRCRHROCHOH) != 0) {
               return this.OOCRIHRIIOCHRCROHICOIIHCCCHOIR();
            }
      }

      if (Character.isJavaIdentifierStart(var1)) {
         this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, "" + (char)var1, this.HIHIOORHORCIIOCCCHHIRIIICIOIHH());
      }

      this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1, "expected a valid value " + this.IOCIIHRCRRORIROHIICIROIOOROICH());
      return null;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OOCRIHRIIOCHRCROHICOIIHCCCHOIR() {
      int var1 = 0;
      int var2 = 0;
      char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int[] var4 = OCIOIHRIIOORICIOOCRIOHIIIIOCOR;

      while (true) {
         int var5 = var3.length;
         if (var2 >= var3.length) {
            var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var2 = 0;
            var5 = var3.length;
         }

         do {
            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if (var1 == 39) {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
               return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
            }

            if (var4[var1] != 0 && var1 != 34) {
               switch (var4[var1]) {
                  case 1:
                     var1 = this.IOCCRIOOIHIRROCHCOOHCROOOCOIHR();
                     break;
                  case 2:
                     var1 = this.CCCOIICHRIIIOOCCRIOOOCOCROHHCC(var1);
                     break;
                  case 3:
                     var1 = this.OOOOHOHOOCORRRRHORHIICOIICRCRC(var1);
                     break;
                  case 4:
                     var1 = this.IROCHHHIHOHRCIRRIIROIRIRICRORO(var1);
                     var3[var2++] = (char)(55296 | var1 >> 10);
                     if (var2 >= var3.length) {
                        var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                        var2 = 0;
                     }

                     var1 = 56320 | var1 & 1023;
                     break;
                  default:
                     if (var1 < 32) {
                        this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1, "string value");
                     }

                     this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var1);
               }

               if (var2 >= var3.length) {
                  var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                  var2 = 0;
               }

               var3[var2++] = (char)var1;
               break;
            }

            var3[var2++] = (char)var1;
         } while (var2 >= var5);
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI HRHRHOIHHCROROIOIRHOCRRIROCIRH(int var1, boolean var2) {
      return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2, false);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ORHIICHHOORORCHROCCICIIICCRHHI(int var1, boolean var2, boolean var3) {
      while (true) {
         String var5;
         label52: {
            if (var1 == 73) {
               var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               if (var1 == 78) {
                  var5 = var2 ? "-INF" : "+INF";
                  break label52;
               }

               if (var1 == 110) {
                  var5 = var2 ? "-Infinity" : "+Infinity";
                  break label52;
               }
            }

            if (!this.ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature()) && var3 && !var2) {
               this.CRROROCORRCIRRHIIORHICIRIHICIH(
                  43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow"
               );
            }

            var5 = var2 ? "expected digit (0-9) to follow minus sign, for valid numeric value" : "expected digit (0-9) for valid numeric value";
            this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, var5);
            return null;
         }

         this.IHHIHHCRHRRICOORHOOHRIHRHICRRH(var5, 3);
         if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & HHRRIRIICHRRHOROOORORHHRICOOOC) != 0) {
            return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var5, var2 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
         }

         this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Non-standard token '" + var5 + "': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
      }
   }

   protected final void IHHIHHCRHRRICOORHOOHRIHRHICRRH(String var1, int var2) {
      int var3 = var1.length();

      do {
         int var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var4 != var1.charAt(var2)) {
            this.IROORICIORORHHCIRCHOCRHIOOCHHR(var4, var1.substring(0, var2));
         }
      } while (++var2 < var3);

      int var5 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if (var5 >= 48 && var5 != 93 && var5 != 125) {
         this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1, var2, var5);
      }

      this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = var5;
   }

   private final void CRRCORCHIOCRROCCCHRORCOORCCRCI(String var1, int var2, int var3) {
      char var4 = (char)this.HHRHCRHRHORCIRHCCICORORCHICHOR(var3);
      if (Character.isJavaIdentifierPart(var4)) {
         this.IROORICIORORHHCIRCHOCRHIOOCHHR(var4, var1.substring(0, var2));
      }
   }

   private final int IRCCHOHORIRIIRIIHCIOHRICIOHRCO() {
      int var1 = this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO;
      if (var1 < 0) {
         var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      } else {
         this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = -1;
      }

      for (; var1 <= 32; var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte()) {
         if (var1 == 13 || var1 == 10) {
            this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
         }
      }

      return var1 != 47 && var1 != 35 ? var1 : this.COHCOCHRHOHCRIOOIRCHOOIHICHCCI(var1);
   }

   private final int IHIHOCRHHIRHOCCCRHHOICICCOICIO() {
      int var1 = this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO;
      if (var1 < 0) {
         try {
            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         } catch (EOFException var4) {
            return this.IHIOHRORCOCIORIROOHOOCHOICRCRO();
         }
      } else {
         this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = -1;
      }

      while (var1 <= 32) {
         if (var1 == 13 || var1 == 10) {
            this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
         }

         try {
            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         } catch (EOFException var3) {
            return this.IHIOHRORCOCIORIROOHOOCHOICRCRO();
         }
      }

      return var1 != 47 && var1 != 35 ? var1 : this.COHCOCHRHOHCRIOOIRCHOOIHICHCCI(var1);
   }

   private final int COHCOCHRHOHCRIOOIRCHOOIHICHCCI(int var1) {
      while (true) {
         if (var1 > 32) {
            if (var1 == 47) {
               this.RCHRCCRRHCCCCHIICIRCICRRHOOORR();
            } else {
               if (var1 != 35) {
                  return var1;
               }

               if (!this.HOHCROIRICHOOHRHIHIRICOROIOOOC()) {
                  return var1;
               }
            }
         } else if (var1 == 13 || var1 == 10) {
            this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
         }

         var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      }
   }

   private final int HRRCCRHHOIHCIIIIIOOOIRHOCRRCRC() {
      int var1 = this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO;
      if (var1 < 0) {
         var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      } else {
         this.RORCHIRIHOOCIOOIIRIHRCHORIIOHO = -1;
      }

      if (var1 == 58) {
         var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if (var1 > 32) {
            return var1 != 47 && var1 != 35 ? var1 : this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, true);
         } else {
            if (var1 == 32 || var1 == 9) {
               var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               if (var1 > 32) {
                  if (var1 != 47 && var1 != 35) {
                     return var1;
                  }

                  return this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, true);
               }
            }

            return this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, true);
         }
      } else {
         if (var1 == 32 || var1 == 9) {
            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         }

         if (var1 == 58) {
            var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if (var1 > 32) {
               return var1 != 47 && var1 != 35 ? var1 : this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, true);
            } else {
               if (var1 == 32 || var1 == 9) {
                  var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                  if (var1 > 32) {
                     if (var1 != 47 && var1 != 35) {
                        return var1;
                     }

                     return this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, true);
                  }
               }

               return this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, true);
            }
         } else {
            return this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, false);
         }
      }
   }

   private final int IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(int var1, boolean var2) {
      while (true) {
         if (var1 > 32) {
            if (var1 == 47) {
               this.RCHRCCRRHCCCCHIICIRCICRRHOOORR();
            } else if (var1 != 35 || !this.HOHCROIRICHOOHRHIHIRICOROIOOOC()) {
               if (var2) {
                  return var1;
               }

               if (var1 != 58) {
                  this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1, "was expecting a colon to separate field name and value");
               }

               var2 = true;
            }
         } else if (var1 == 13 || var1 == 10) {
            this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
         }

         var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      }
   }

   private final void RCHRCCRRHCCCCHIICIRCICRRHOOORR() {
      if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & RHHOHHOROCCCICROCRORHICOHIHOOI) == 0) {
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(
            47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)"
         );
      }

      int var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if (var1 == 47) {
         this.ORHHOHOICHHHRHHIIHRRRCOCRCIOIC();
      } else if (var1 == 42) {
         this.IOCHOROROIOHHRHCROCHOCRRIHCHOH();
      } else {
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1, "was expecting either '*' or '/' for a comment");
      }
   }

   private final void IOCHOROROIOHHRHCROCHOCRRIHCHOH() {
      int[] var1 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RCICRCRIHOHHOOIRHIHCOROCHIRHHI();
      int var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();

      while (true) {
         int var3 = var1[var2];
         if (var3 != 0) {
            switch (var3) {
               case 2:
                  this.HHRHRRIOOCIRIIHOIICOHHCCRRORIC();
                  break;
               case 3:
                  this.IRIICCCOIIORCRIIOCIORRHOIHHCOR();
                  break;
               case 4:
                  this.IRHOOIRICIROIHRCCIRHOOIHRORRHO();
                  break;
               case 10:
               case 13:
                  this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
                  break;
               case 42:
                  var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
                  if (var2 == 47) {
                     return;
                  }
                  continue;
               default:
                  this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var2);
            }
         }

         var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      }
   }

   private final boolean HOHCROIRICHOOHRHIHIRICOROIOOOC() {
      if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & CHRICIHIOIOORCRHROCORCRHOIOHHI) == 0) {
         return false;
      } else {
         this.ORHHOHOICHHHRHHIIHRRRCOCRCIOIC();
         return true;
      }
   }

   private final void ORHHOHOICHHHRHHIIHRRRCOCRCIOIC() {
      int[] var1 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RCICRCRIHOHHOOIRHIHCOROCHIRHHI();

      while (true) {
         int var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         int var3 = var1[var2];
         if (var3 != 0) {
            switch (var3) {
               case 2:
                  this.HHRHRRIOOCIRIIHOIICOHHCCRRORIC();
                  break;
               case 3:
                  this.IRIICCCOIIORCRIIOCIORRHOIHHCOR();
                  break;
               case 4:
                  this.IRHOOIRICIROIHRCCIRHOOIHRORRHO();
                  break;
               case 10:
               case 13:
                  this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
                  return;
               case 42:
                  break;
               default:
                  if (var3 < 0) {
                     this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var2);
                  }
            }
         }
      }
   }

   @Override
   protected char IOCCRIOOIHIRROCHCOOHCROOOCOIHR() {
      int var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      switch (var1) {
         case 34:
         case 47:
         case 92:
            return (char)var1;
         case 98:
            return '\b';
         case 102:
            return '\f';
         case 110:
            return '\n';
         case 114:
            return '\r';
         case 116:
            return '\t';
         case 117:
            int var2 = 0;

            for (int var3 = 0; var3 < 4; var3++) {
               int var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               int var5 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIRIOOCHCORCOCRIORROCIICICRCRC(
                  var4
               );
               if (var5 < 0) {
                  this.IHCOHCICCORIIRCIRIORIICICHOIRC(var4, "expected a hex-digit for character escape sequence");
               }

               var2 = var2 << 4 | var5;
            }

            return (char)var2;
         default:
            return this.RROHRHCCHOHRRRCIOHHIICIRHRICCC((char)this.HHRHCRHRHORCIRHCCICORORCHICHOR(var1));
      }
   }

   protected int HHRHCRHRHORCIRHCCICORORCHICHOR(int var1) {
      int var2 = var1 & 0xFF;
      if (var2 > 127) {
         byte var3;
         if ((var2 & 224) == 192) {
            var2 &= 31;
            var3 = 1;
         } else if ((var2 & 240) == 224) {
            var2 &= 15;
            var3 = 2;
         } else if ((var2 & 248) == 240) {
            var2 &= 7;
            var3 = 3;
         } else {
            this.CROOIHRCOOHCIHRHROROCCROORIICO(var2 & 0xFF);
            var3 = 1;
         }

         int var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         if ((var4 & 192) != 128) {
            this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var4 & 0xFF);
         }

         var2 = var2 << 6 | var4 & 63;
         if (var3 > 1) {
            var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if ((var4 & 192) != 128) {
               this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var4 & 0xFF);
            }

            var2 = var2 << 6 | var4 & 63;
            if (var3 > 2) {
               var4 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               if ((var4 & 192) != 128) {
                  this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var4 & 0xFF);
               }

               var2 = var2 << 6 | var4 & 63;
            }
         }
      }

      return var2;
   }

   private final int CCCOIICHRIIIOOCCRIOOOCOCROHHCC(int var1) {
      int var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var2 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var2 & 0xFF);
      }

      return (var1 & 31) << 6 | var2 & 63;
   }

   private final int OOOOHOHOOCORRRRHORHIICOIICRCRC(int var1) {
      var1 &= 15;
      int var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var2 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var2 & 0xFF);
      }

      int var3 = var1 << 6 | var2 & 63;
      var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var2 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var2 & 0xFF);
      }

      return var3 << 6 | var2 & 63;
   }

   private final int IROCHHHIHOHRCIRRIIROIRIRICRORO(int var1) {
      int var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var2 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var2 & 0xFF);
      }

      var1 = (var1 & 7) << 6 | var2 & 63;
      var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var2 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var2 & 0xFF);
      }

      var1 = var1 << 6 | var2 & 63;
      var2 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var2 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var2 & 0xFF);
      }

      return (var1 << 6 | var2 & 63) - 65536;
   }

   private final void HHRHRRIOOCIRIIHOIICOHHCCRRORIC() {
      int var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var1 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var1 & 0xFF);
      }
   }

   private final void IRIICCCOIIORCRIIOCIORRHOIHHCOR() {
      int var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var1 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var1 & 0xFF);
      }

      var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var1 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var1 & 0xFF);
      }
   }

   private final void IRHOOIRICIROIHRCCIRHOOIHRORRHO() {
      int var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var1 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var1 & 0xFF);
      }

      var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var1 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var1 & 0xFF);
      }

      var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      if ((var1 & 192) != 128) {
         this.RICIHOIOIRHCIICHROORRHHIOHRCHR(var1 & 0xFF);
      }
   }

   protected void IROORICIORORHHCIRCHOCRHIOOCHHR(int var1, String var2) {
      this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2, this.HIHIOORHORCIIOCCCHHIRIIICIOIHH());
   }

   protected void OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder(var2);

      while (true) {
         char var5 = (char)this.HHRHCRHRHORCIRHCCICORORCHICHOR(var1);
         if (!Character.isJavaIdentifierPart(var5)) {
            this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Unrecognized token '" + var4.toString() + "': was expecting " + var3);
            return;
         }

         var4.append(var5);
         var1 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
      }
   }

   protected void RRIHOIRCHIIHIOOCCOHROIOOORHOOH(int var1) {
      if (var1 < 32) {
         this.ROHICRHRCOROHCICROCIHCICCICRCR(var1);
      }

      this.CROOIHRCOOHCIHRHROROCCROORIICO(var1);
   }

   protected void CROOIHRCOOHCIHRHROROCCROORIICO(int var1) {
      this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Invalid UTF-8 start byte 0x" + Integer.toHexString(var1));
   }

   private void RICIHOIOIRHCIICHROORRHHIOHRCHR(int var1) {
      this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Invalid UTF-8 middle byte 0x" + Integer.toHexString(var1));
   }

   private static int[] ORHIICHHOORORCHROCCICIIICCRHHI(int[] var0, int var1) {
      return var0 == null ? new int[var1] : Arrays.copyOf(var0, var0.length + var1);
   }

   protected final byte[] CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = this.RCOHHICCHCIIIOOCHOHCRROIHIOICH();

      while (true) {
         int var4;
         while (true) {
            int var3 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
            if (var3 > 32) {
               var4 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var3);
               if (var4 >= 0) {
                  break;
               }

               if (var3 == 34) {
                  return var2.toByteArray();
               }

               var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3, 0);
               if (var4 >= 0) {
                  break;
               }
            }
         }

         int var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         var4 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var6);
         if (var4 < 0) {
            var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var6, 1);
         }

         int var13 = var4 << 6 | var4;
         var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         var4 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var6);
         if (var4 < 0) {
            if (var4 != -2) {
               if (var6 == 34) {
                  var13 >>= 4;
                  var2.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var13);
                  if (var1.OHOHHCIHCCRRHCRCOIOIHIROIHOOCH()) {
                     this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
                  }

                  return var2.toByteArray();
               }

               var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var6, 2);
            }

            if (var4 == -2) {
               var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
               if (!var1.HHHHOHROIIRHIHCRCRICCHHRCIHIIH(var6) && (var6 != 92 || this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var6, 3) != -2)) {
                  throw this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var6, 3, "expected padding character '" + var1.IOOHIOICOOIORORCHROIOOICIIRHIR() + "'");
               }

               var13 >>= 4;
               var2.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var13);
               continue;
            }
         }

         var13 = var13 << 6 | var4;
         var6 = this.OOHIIRCIIHORCIHHORHHHHOOIIIICI.readUnsignedByte();
         var4 = var1.OOOROIOHCCIHHIRCHHIHCROHRHOOOR(var6);
         if (var4 < 0) {
            if (var4 != -2) {
               if (var6 == 34) {
                  var13 >>= 2;
                  var2.RIOHOHIHHICIRROHRRHRHCRIIOCRIO(var13);
                  if (var1.OHOHHCIHCCRRHCRCOIOIHIROIHOOCH()) {
                     this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
                  }

                  return var2.toByteArray();
               }

               var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var6, 3);
            }

            if (var4 == -2) {
               var13 >>= 2;
               var2.RIOHOHIHHICIRROHRRHRHCRIIOCRIO(var13);
               continue;
            }
         }

         var13 = var13 << 6 | var4;
         var2.ICOIOHCOIOHCROHIICROOOIOROIOHR(var13);
      }
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR CRHOCOICOIIRIHOCIROIOCHORHROOI() {
      return new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         this.OCOIHRORHCICIOHIICOOOORRCCHIIH(), -1L, -1L, this.OROHHIRCHRCCRHHHHHCHRCOHHOIHCI, -1
      );
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR OHHOHOCCCIIORIOHICIHRROCCOCRRR() {
      byte var1 = -1;
      return new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         this.OCOIHRORHCICIOHIICOOOORRCCHIIH(), -1L, -1L, this.IOCHIOORIRRICIOHOHHIOHOOHHHORH, -1
      );
   }

   private void ORHIHOOIOROOICIOIOCCICOHRIRIIC(int var1) {
      if (var1 == 93) {
         if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OOHOOORCHCRRCIHCOCHCCROROHIICH()) {
            this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, '}');
         }

         this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IHHCCIIOHRHHRORICORHHOCIHOOHOC();
         this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.END_ARRAY;
      }

      if (var1 == 125) {
         if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OIIHOHOICHCOCCRHIHHIHRRIRRHRRH()) {
            this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, ']');
         }

         this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IHHCCIIOHRHHRORICORHHOCIHOOHOC();
         this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.END_OBJECT;
      }
   }

   private static final int HCRCCCRIIIOHIHOCHIOHOCRHRHHIHO(int var0, int var1) {
      return var1 == 4 ? var0 : var0 | -1 << (var1 << 3);
   }
}
