package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Closeable;
import java.io.Flushable;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public abstract class CRROROCORRCIRRHIIORHICIRIHICIH implements IIHCRRRORCCHCOCRHOIHICRHROHRHO, Closeable, Flushable {
   protected static final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH<CRORHCOICCROICICCIOHROHOCIROOR> RCICRCCIOCROCOROHCOIIRRRIIIRHI = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CRORHCOICCROICICCIOHROHOCIROOR.values()
   );
   protected static final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH<CRORHCOICCROICICCIOHROHOCIROOR> CIHCHIIHIIHIRRCRICCRRICIICCIOH = RCICRCCIOCROCOROHCOIIRRRIIIRHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CRORHCOICCROICICCIOHROHOCIROOR.CAN_WRITE_FORMATTED_NUMBERS
   );
   protected static final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH<CRORHCOICCROICICCIOHROHOCIROOR> ORROHIHOICHHIOOCHRCOHRRIICIOCR = RCICRCCIOCROCOROHCOIIRRRIIIRHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CRORHCOICCROICICCIOHROHOCIROOR.CAN_WRITE_BINARY_NATIVELY
   );
   protected HRHRHOIHHCROROIOIRHOCRRIROCIRH HRCRCHCOIOHHRCCHRCIOROORCROHCC;

   protected CRROROCORRCIRRHIIORHICIRIHICIH() {
   }

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH OROIHROHIRIOOOCCICOOOICHRCOCHI(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var1);

   public abstract RCIRIOHCCOHCHIHOHIORCIIRCCIIOH RIRCHCOICHHIRCOIOHHOHROOOCOOCO();

   @Override
   public abstract IOCOIHRIHHRHORIIHRHHRRHRRIIOOI version();

   public abstract CIORRIHHOHCOOOHRIIRORCORIIOIRH ICRIRRRHOCHIOIIHROCRIHHIHRCCIC();

   public Object IOCORHRRCCCRRHRIHCHOHRIIROHRHH() {
      return null;
   }

   public Object OHCCRHOCHOHCOHOIRCROHOIIIRCCHC() {
      return this.IHIIROOCRIICCHIICIOHHRCORCCIIH();
   }

   public void ICCIOCIRCHHIIHHHOHIOROOHHROOHO(Object var1) {
      this.OOHIHCORCHOOIHOOHOOHICIHORIRRC(var1);
   }

   public Object IHIIROOCRIICCHIICIOHHRCORCCIIH() {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var1 = this.ICRIRRRHOCHIOIIHROCRIHHIHRCCIC();
      return var1 == null ? null : var1.IHIIROOCRIICCHIICIOHHRCORCCIIH();
   }

   public void OOHIHCORCHOOIHOOHOOHICIHORIRRC(Object var1) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var2 = this.ICRIRRRHOCHIOIIHROCRIHHIHRCCIC();
      if (var2 != null) {
         var2.OOHIHCORCHOOIHOOHOOHICIHORIRRC(var1);
      }
   }

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH CIHOHRHCCIIHROIICOIICCHCHRHHOH(CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH CCCRIROROCORHRRIIOCIOHRCROIOHH(CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1);

   public final CRROROCORRCIRRHIIORHICIRIHICIH OROIHROHIRIOOOCCICOOOICHRCOCHI(CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, boolean var2) {
      if (var2) {
         this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
      } else {
         this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
      }

      return this;
   }

   public abstract boolean ORHIICHHOORORCHROCCICIIICCRHHI(CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1);

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(HORHHICRICRIRORRRICCCOOHOHHIHI var1) {
      return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1.mappedFeature());
   }

   public abstract int OORCCIICORRICROOHRRORCCIOHRCIO();

   @Deprecated
   public abstract CRROROCORRCIRRHIIORHICIRIHICIH HCRHOHRRRROIHOCHHROHOORCOCOORR(int var1);

   public CRROROCORRCIRRHIIORHICIRIHICIH ORIHRCRHRRIOHOCICRICOCCRIROCCI(int var1, int var2) {
      int var3 = this.OORCCIICORRICROOHRRORCCIOHRCIO();
      int var4 = var3 & ~var2 | var1 & var2;
      return this.HCRHOHRRRROIHOCHHROHOORCOCOORR(var4);
   }

   public int IHHORCIOOOCHCRHIOOIICIHRCHOOOC() {
      return 0;
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH OCICCHRRRCCIIRIIORORCCCHIIRICI(int var1, int var2) {
      return this;
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      throw new UnsupportedOperationException(
         String.format("Generator of type %s does not support schema of type '%s'", this.getClass().getName(), var1.ICRHIHOHHOHHCOCHOICIOCCRIICIOO())
      );
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH RRCHHOHRCRICIRROCRHCHRCRRHRCII() {
      return null;
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(HRHRHOIHHCROROIOIRHOCRRIROCIRH var1) {
      this.HRCRCHCOIOHHRCCHRCIOROORCROHCC = var1;
      return this;
   }

   public HRHRHOIHHCROROIOIRHOCRRIROCIRH OOOCIHHOIORCORCROCHOCHRCIIIHCR() {
      return this.HRCRCHCOIOHHRCCHRCIOROORCROHCC;
   }

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH RHHRCIHHROHOOHROIIICIHRHCHORHH();

   public CRROROCORRCIRRHIIORHICIRIHICIH HCRIOOIIRIHORRRCHCOOIIRRIIHCCI(int var1) {
      return this;
   }

   public int RHCIHRIHCCHHCRIRRIOORCRHIRCCIH() {
      return 0;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH CHHOIORCRHRCOCHOCRHOCHOCOIIOII() {
      return null;
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      return this;
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH OROIHROHIRIOOOCCICOOOICHRCOCHI(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1) {
      throw new UnsupportedOperationException();
   }

   public int CHOROOHIRRICCIOHHOOICCOROHIRIR() {
      return -1;
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      return false;
   }

   public boolean CICCRROHIRROHOHRHHIHHRIRICICCO() {
      return false;
   }

   public boolean COCIOOHHHIHIHCHHICIROCCCORHOII() {
      return false;
   }

   public boolean CCICIHHOIHOOIHIRCIOOOIHOCIICHC() {
      return false;
   }

   public boolean HCCRCCIOIRHICROOROORCRRHIOOCCO() {
      return true;
   }

   public boolean OOCRHORHRIICCHOCCRIICIIOROCHIO() {
      return false;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH<CRORHCOICCROICICCIOHROHOCIROOR> HCRICCOCOOCOCICOIOIOROHRICRRCO() {
      return RCICRCCIOCROCOROHCOIIRRRIIIRHI;
   }

   public abstract void CICOICRCROOHHCHOHRHCOICRORRHRC();

   @Deprecated
   public void IIRHRRRHRHCOCROCHHICHHCRRCHIRH(int var1) {
      this.CICOICRCROOHHCHOHRHCOICRORRHRC();
   }

   public void IIHRORROCCCIOOHICIHRRROIIIOIOC(Object var1) {
      this.CICOICRCROOHHCHOHRHCOICRORRHRC();
      this.OOHIHCORCHOOIHOOHOOHICIHORIRRC(var1);
   }

   public void HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(Object var1, int var2) {
      this.IIRHRRRHRHCOCROCHHICHHCRRCHIRH(var2);
      this.OOHIHCORCHOOIHOOHOOHICIHORIRRC(var1);
   }

   public abstract void HHHOIHORCIOORIHIHIHRIHICCRHOOC();

   public abstract void OIORRHOOICHORRCRIHRIICHIRCHHOI();

   public void RRCRRRIIORCCHCOHHCOCCORCCOIIIH(Object var1) {
      this.OIORRHOOICHORRCRIHRIICHIRCHHOI();
      this.OOHIHCORCHOOIHOOHOOHICIHORIRRC(var1);
   }

   public void RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(Object var1, int var2) {
      this.RRCRRRIIORCCHCOHHCOCCORCCOIIIH(var1);
   }

   public abstract void HCROCHORHRIROCCHIHCCOIROCRRHRI();

   public abstract void HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(String var1);

   public abstract void ORHIICHHOORORCHROCCICIIICCRHHI(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1);

   public void IRROCCCCIRRCRCIHRRCOIOHCCOHHIH(long var1) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(Long.toString(var1));
   }

   public void CIHOHRHCCIIHROIICOIICCHCHRHHOH(int[] var1, int var2, int var3) {
      if (var1 == null) {
         throw new IllegalArgumentException("null array");
      } else {
         this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var1.length, var2, var3);
         this.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1, var3);
         int var4 = var2;

         for (int var5 = var2 + var3; var4 < var5; var4++) {
            this.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var1[var4]);
         }

         this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(long[] var1, int var2, int var3) {
      if (var1 == null) {
         throw new IllegalArgumentException("null array");
      } else {
         this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var1.length, var2, var3);
         this.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1, var3);
         int var4 = var2;

         for (int var5 = var2 + var3; var4 < var5; var4++) {
            this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var1[var4]);
         }

         this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(double[] var1, int var2, int var3) {
      if (var1 == null) {
         throw new IllegalArgumentException("null array");
      } else {
         this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var1.length, var2, var3);
         this.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1, var3);
         int var4 = var2;

         for (int var5 = var2 + var3; var4 < var5; var4++) {
            this.RRHROOCROHIROIORRIROHOORHRIROI(var1[var4]);
         }

         this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String[] var1, int var2, int var3) {
      if (var1 == null) {
         throw new IllegalArgumentException("null array");
      } else {
         this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var1.length, var2, var3);
         this.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1, var3);
         int var4 = var2;

         for (int var5 = var2 + var3; var4 < var5; var4++) {
            this.writeString(var1[var4]);
         }

         this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
      }
   }

   public abstract void writeString(String var1);

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Reader var1, int var2) {
      this.ICHHCCIOCIRORIIRHIHICRCHOOCOHH();
   }

   public abstract void OROIHROHIRIOOOCCICOOOICHRCOCHI(char[] var1, int var2, int var3);

   public abstract void CIHOHRHCCIIHROIICOIICCHCHRHHOH(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1);

   public abstract void OOCOCHORHCRCROHCICCHIIRCHCOIIR(byte[] var1, int var2, int var3);

   public abstract void HIRRCRHRCICRRCHRRIHROICHCCIRRH(byte[] var1, int var2, int var3);

   public abstract void HOORRORHHOIORHCHCHICROHIOHCICH(String var1);

   public abstract void CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1, int var2, int var3);

   public abstract void ORHIICHHOORORCHROCCICIIICCRHHI(char[] var1, int var2, int var3);

   public abstract void HORHHICRICRIRORRRICCCOOHOHHIHI(char var1);

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1) {
      this.HOORRORHHOIORHCHCHICROHIOHCICH(var1.getValue());
   }

   public abstract void HIOCOIOORHCCOHOHCRHHOOICRCOIIC(String var1);

   public abstract void CCCRIROROCORHRRIIOCIOHRCROIOHH(String var1, int var2, int var3);

   public abstract void CIHOHRHCCIIHROIICOIICCHCHRHHOH(char[] var1, int var2, int var3);

   public void RCOORCCHCORROOCRICIICHHOIOROOI(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1) {
      this.HIOCOIOORHCCOHOHCRHHOOICRCOIIC(var1.getValue());
   }

   public abstract void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      byte[] var2,
      int var3,
      int var4
   );

   public void HICIOHHOROCHOCRHOHCCHHOCCIHOHO(byte[] var1, int var2, int var3) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI.IIOHRRCROIRIOORRHCIICHHHCOCHCR(), var1, var2, var3);
   }

   public void CCHCIRIHRCIORCCICROORRCCRORRCC(byte[] var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI.IIOHRRCROIRIOORRHCIICHHHCOCHCR(), var1, 0, var1.length);
   }

   public int OCHHHRRCORHOOIICIROCOCIORICCOH(InputStream var1, int var2) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI.IIOHRRCROIRIOORRHCIICHHHCOCHCR(), var1, var2);
   }

   public abstract int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, InputStream var2, int var3
   );

   public void RCOORCCHCORROOCRICIICHHOIOROOI(short var1) {
      this.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var1);
   }

   public abstract void ICIIIOCRORRCCHICCICOIIOHHHIIHR(int var1);

   public abstract void RHRCOIOIHCOCRCIORROCCOCRIRHCIH(long var1);

   public abstract void ORHIICHHOORORCHROCCICIIICCRHHI(BigInteger var1);

   public abstract void RRHROOCROHIROIORRIROHOORHRIROI(double var1);

   public abstract void ROOOOIRORIROCOHRHROOCCICIORCCO(float var1);

   public abstract void CIHCCCICCIHOORHHIIORCHICRIROCI(BigDecimal var1);

   public abstract void RHHCHHRCRICCICHHRRRIIORCRICCIH(String var1);

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(char[] var1, int var2, int var3) {
      this.RHHCHHRCRICCICHHRRRIIORCRICCIH(new String(var1, var2, var3));
   }

   public abstract void writeBoolean(boolean var1);

   public abstract void RCOCCIORRRRCOIOCRCRRIHHIHHCRHO();

   public void HIHORHCOOHICHOIOORCRCIRRRRHIOI(Object var1) {
      if (var1 == null) {
         this.RCOCCIORRRRCOIOCRCRRIHHIHHCRHO();
      } else if (var1 instanceof byte[]) {
         this.CCHCIRIHRCIORCCICROORRCCRORRCC((byte[])var1);
      } else {
         throw new OCHHHRRCORHOOIICIROCOCIORICCOH("No native support for writing embedded objects of type " + var1.getClass().getName(), this);
      }
   }

   public void HOOIOIORCICCRRCIOCCRCIROIIHCIC(Object var1) {
      throw new OCHHHRRCORHOOIICIROCOCIORICCOH("No native support for writing Object Ids", this);
   }

   public void ROOOOIRORIROCOHRHROOCCICIORCCO(Object var1) {
      throw new OCHHHRRCORHOOIICIROCOCIORICCOH("No native support for writing Object Ids", this);
   }

   public void RHCOIROOROIIIORIOOIRRRRRHCIIHH(Object var1) {
      throw new OCHHHRRCORHOOIICIROCOCIORICCOH("No native support for writing Type Ids", this);
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      Object var2 = var1.HRHOORHRIICCCRRCICHCICICICORIO;
      CIHCCCICCIHOORHHIIORCHICRIROCI var3 = var1.HCRCRRICHCCCIIHOCHIIROIHIHOHHO;
      if (this.COCIOOHHHIHIHCHHICIROCCCORHOII()) {
         var1.ROHHCCOROHHOCHROOIIROCRCHCIHRC = false;
         this.RHCOIROOROIIIORIOOIRRRRRHCIIHH(var2);
      } else {
         String var4 = var2 instanceof String ? (String)var2 : String.valueOf(var2);
         var1.ROHHCCOROHHOCHROOIIROCRCHCIHRC = true;
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = var1.OCIIIRICRROORHHROROHOHCCCHROCH;
         if (var3 != CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT && var5.requiresObjectContext()) {
            var5 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WRAPPER_ARRAY;
            var1.OCIIIRICRROORHHROROHOHCCCHROCH = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WRAPPER_ARRAY;
         }

         switch (var5) {
            case PARENT_PROPERTY:
            case PAYLOAD_PROPERTY:
               break;
            case METADATA_PROPERTY:
               this.RRCRRRIIORCCHCOHHCOCCORCCOIIIH(var1.RCIIICHRHROOCIOOHRCHOHCORRCORH);
               this.HOORCHHCRHIOHIRRIOORICOCCHIORC(var1.HCHHCIRCRRCOOHRHHCOCOICCICRHHI, var4);
               return var1;
            case WRAPPER_OBJECT:
               this.OIORRHOOICHORRCRIHRIICHIRCHHOI();
               this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var4);
               break;
            case WRAPPER_ARRAY:
            default:
               this.CICOICRCROOHHCHOHRHCOICRORRHRC();
               this.writeString(var4);
         }
      }

      if (var3 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT) {
         this.RRCRRRIIORCCHCOHHCOCCORCCOIIIH(var1.RCIIICHRHROOCIOOHRCHOHCORRCORH);
      } else if (var3 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
         this.CICOICRCROOHHCHOHRHCOICRORRHRC();
      }

      return var1;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      CIHCCCICCIHOORHHIIORCHICRIROCI var2 = var1.HCRCRRICHCCCIIHOCHIIROIHIHOHHO;
      if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT) {
         this.HCROCHORHRIROCCHIHCCOIROCRRHRI();
      } else if (var2 == CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
         this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
      }

      if (var1.ROHHCCOROHHOCHROOIIROCRCHCIHRC) {
         switch (var1.OCIIIRICRROORHHROROHOHCCCHROCH) {
            case PARENT_PROPERTY:
               Object var3 = var1.HRHOORHRIICCCRRCICHCICICICORIO;
               String var4 = var3 instanceof String ? (String)var3 : String.valueOf(var3);
               this.HOORCHHCRHIOHIRRIOORICOCCHIORC(var1.HCHHCIRCRRCOOHRHHCOCOICCICRHHI, var4);
            case PAYLOAD_PROPERTY:
            case METADATA_PROPERTY:
               break;
            case WRAPPER_OBJECT:
            default:
               this.HCROCHORHRIROCCHIHCCOIROCRRHRI();
               break;
            case WRAPPER_ARRAY:
               this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
         }
      }

      return var1;
   }

   public void OOOCRHICIIHOIOOHRIHORRICHRHORO(Object var1) {
      this.CROROCOICOOORCOOCROCCIOHICORHC(var1);
   }

   public abstract void CROROCOICOOORCOOCROCCIOHICORHC(Object var1);

   public abstract void RHCIRCIHHHIORORHORCHCOIHCRHRHR(HCCOHCHROCCHIOOHCORCHCOORICRIO var1);

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(String var1, byte[] var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.CCHCIRIHRCIORCCICROORRCCRORRCC(var2);
   }

   public void CICRCCRIICCIIOHIIOHOCRRIHCOCHI(String var1, boolean var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.writeBoolean(var2);
   }

   public void ICCOIRHROIHHCCOORHOHHCOORIOOOC(String var1) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.RCOCCIORRRRCOIOCRCRRIHHIHHCRHO();
   }

   public void HOORCHHCRHIOHIRRIOORICOCCHIORC(String var1, String var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.writeString(var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, short var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.RCOORCCHCORROOCRICIICHHOIOROOI(var2);
   }

   public void RORHIICOCCORRHOOCIHRHRCOCRHHOR(String var1, int var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var2);
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(String var1, long var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, BigInteger var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.ORHIICHHOORORCHROCCICIIICCRHHI(var2);
   }

   public void CRRCORCHIOCRROCCCHRORCOORCCRCI(String var1, float var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.ROOOOIRORIROCOHRHROOCCICIORCCO(var2);
   }

   public void CRROROCORRCIRRHIIORHICIRIHICIH(String var1, double var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.RRHROOCROHIROIORRIROHOORHRIROI(var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, BigDecimal var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.CIHCCCICCIHOORHHIIORCHICRIROCI(var2);
   }

   public void ICORRHRHIIHCRROOIROHOIIHRHIRIO(String var1) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.CICOICRCROOHHCHOHRHCOICRORRHRC();
   }

   public void HRICOCIHICIOCHCRROORCIICROHRRO(String var1) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.OIORRHOOICHORRCRIHRIICHIRCHHOI();
   }

   public void HRHRHOIHHCROROIOIRHOCRRIROCIRH(String var1, Object var2) {
      this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, var2);
   }

   public void IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(String var1, Object var2) {
      this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1);
      this.CROROCOICOOORCOOCROCCIOHICORHC(var2);
   }

   public void ICCRRROORHIIRICCRHHHHRCOIRICCC(String var1) {
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      CIHCCCICCIHOORHHIIORCHICRIROCI var2 = var1.ROCIOHRCICHCCRROOCHHHHCHIOIIOI();
      int var3 = var2 == null ? -1 : var2.id();
      switch (var3) {
         case -1:
            this.ICOCHRRCCROHHHOCCOHCCCOHOHHRIC("No current event to copy");
            break;
         case 0:
         default:
            throw new IllegalStateException("Internal error: unknown current token, " + var2);
         case 1:
            this.OIORRHOOICHORRCRIHRIICHIRCHHOI();
            break;
         case 2:
            this.HCROCHORHRIROCCHIHCCOIROCRRHRI();
            break;
         case 3:
            this.CICOICRCROOHHCHOHRHCOICRORRHRC();
            break;
         case 4:
            this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
            break;
         case 5:
            this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1.RHROCHHCRIIOHCOIOICHICOIHOIHOO());
            break;
         case 6:
            this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1);
            break;
         case 7:
            this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
            break;
         case 8:
            this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
            break;
         case 9:
            this.writeBoolean(true);
            break;
         case 10:
            this.writeBoolean(false);
            break;
         case 11:
            this.RCOCCIORRRRCOIOCRCRRIHHIHHCRHO();
            break;
         case 12:
            this.CROROCOICOOORCOOCROCCIOHICORHC(var1.CCHIIOHHIIHRIOIIHRRCOCOROHIHRH());
      }
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      CIHCCCICCIHOORHHIIORCHICRIROCI var2 = var1.ROCIOHRCICHCCRROOCHHHHCHIOIIOI();
      int var3 = var2 == null ? -1 : var2.id();
      switch (var3) {
         case -1:
            this.ICOCHRRCCROHHHOCCOHCCCOHOHHRIC("No current event to copy");
            break;
         case 0:
         default:
            throw new IllegalStateException("Internal error: unknown current token, " + var2);
         case 1:
            this.OIORRHOOICHORRCRIHRIICHIRCHHOI();
            break;
         case 2:
            this.HCROCHORHRIROCCHIHCCOIROCRRHRI();
            break;
         case 3:
            this.CICOICRCROOHHCHOHRHCOICRORRHRC();
            break;
         case 4:
            this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
            break;
         case 5:
            this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1.RHROCHHCRIIOHCOIOICHICOIHOIHOO());
            break;
         case 6:
            this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1);
            break;
         case 7:
            this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
            break;
         case 8:
            this.RCOORCCHCORROOCRICIICHHOIOROOI(var1);
            break;
         case 9:
            this.writeBoolean(true);
            break;
         case 10:
            this.writeBoolean(false);
            break;
         case 11:
            this.RCOCCIORRRRCOIOCRCRRIHHIHHCRHO();
            break;
         case 12:
            this.CROROCOICOOORCOOCROCCIOHICORHC(var1.CCHIIOHHIIHRIOIIHRRCOCOROHIHRH());
      }
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      CIHCCCICCIHOORHHIIORCHICRIROCI var2 = var1.ROCIOHRCICHCCRROOCHHHHCHIOIIOI();
      int var3 = var2 == null ? -1 : var2.id();
      if (var3 == 5) {
         this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1.RHROCHHCRIIOHCOIOICHICOIHOIHOO());
         var2 = var1.CIORRCRHCOIROOIOICICROIHHICHIO();
         var3 = var2 == null ? -1 : var2.id();
      }

      switch (var3) {
         case 1:
            this.OIORRHOOICHORRCRIHRIICHIRCHHOI();
            this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
            return;
         case 3:
            this.CICOICRCROOHHCHOHRHCOICRORRHRC();
            this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
            return;
         default:
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      }
   }

   protected void CIHOHRHCCIIHROIICOIICCHCHRHHOH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      int var2 = 1;

      CIHCCCICCIHOORHHIIORCHICRIROCI var3;
      while ((var3 = var1.CIORRCRHCOIROOIOICICROIHHICHIO()) != null) {
         switch (var3.id()) {
            case 1:
               this.OIORRHOOICHORRCRIHRIICHIRCHHOI();
               var2++;
               break;
            case 2:
               this.HCROCHORHRIROCCHIHCCOIROCRRHRI();
               if (--var2 == 0) {
                  return;
               }
               break;
            case 3:
               this.CICOICRCROOHHCHOHRHCOICRORRHRC();
               var2++;
               break;
            case 4:
               this.HHHOIHORCIOORIHIHIHRIHICCRHOOC();
               if (--var2 == 0) {
                  return;
               }
               break;
            case 5:
               this.HCCHOIIRIHCOHCIHOHOOCCIHHICIRI(var1.RHROCHHCRIIOHCOIOICHICOIHOIHOO());
               break;
            case 6:
               this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1);
               break;
            case 7:
               this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
               break;
            case 8:
               this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
               break;
            case 9:
               this.writeBoolean(true);
               break;
            case 10:
               this.writeBoolean(false);
               break;
            case 11:
               this.RCOCCIORRRRCOIOCRCRRIHHIHHCRHO();
               break;
            case 12:
               this.CROROCOICOOORCOOCROCCIOHICORHC(var1.CCHIIOHHIIHRIOIIHRRCOCOROHIHRH());
               break;
            default:
               throw new IllegalStateException("Internal error: unknown current token, " + var3);
         }
      }
   }

   protected void CCCRIROROCORHRRIIOCIOHRCROIOHH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var1.RRROIOICIORCCICOORCCIOCOROICRR();
      if (var2 == IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.BIG_DECIMAL) {
         this.CIHCCCICCIHOORHHIIORCHICRIROCI(var1.RRCICOROCCORIROHOHHCHHHCOHHCHR());
      } else if (var2 == IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.FLOAT) {
         this.ROOOOIRORIROCOHRHROOCCICIORCCO(var1.HICIROIHHOCRRHCOOORRRHIHOHICRC());
      } else {
         this.RRHROOCROHIROIORRIROHOORHRIROI(var1.getDoubleValue());
      }
   }

   protected void RCOORCCHCORROOCRICIICHHOIOROOI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      Number var2 = var1.ROHORIRCHHICIRHRRCCIOOOCIRIHHO();
      if (var2 instanceof BigDecimal) {
         this.CIHCCCICCIHOORHHIIORCHICRIROCI((BigDecimal)var2);
      } else if (var2 instanceof Double) {
         this.RRHROOCROHIROIORRIROHOORHRIROI(var2.doubleValue());
      } else {
         this.ROOOOIRORIROCOHRHROOCCICIORCCO(var2.floatValue());
      }
   }

   protected void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var1.RRROIOICIORCCICOORCCIOCOROICRR();
      if (var2 == IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.INT) {
         this.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var1.CCRRIIHHHCIIHIRORRHCOCOCIOOHOC());
      } else if (var2 == IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.LONG) {
         this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var1.getLongValue());
      } else {
         this.ORHIICHHOORORCHROCCICIIICCRHHI(var1.CCHHCORHICICCHHRHHIOHIRRORIOIH());
      }
   }

   protected void CRRCORCHIOCRROCCCHRORCOORCCRCI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      if (var1.ROOROOCIHIIHRICHOOHCCROOHIHIHC()) {
         this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var1.CHHRORCRORICCIIRCCCIIRIRHOOOHC(), var1.RHCCHHCOCCCIIHOICOCHHCOIOOHHHC(), var1.IICHIHOHRCIRRORHOOOCCCHORIHHCO()
         );
      } else {
         this.writeString(var1.getText());
      }
   }

   @Override
   public abstract void flush();

   public abstract boolean isClosed();

   @Override
   public abstract void close();

   protected void ICOCHRRCCROHHHOCCOHCCCOHOHHRIC(String var1) {
      throw new OCHHHRRCORHOOIICIROCOCIORICCOH(var1, this);
   }

   protected final void HCCCIOIRHROHCIRHHIOCHHHHCOIHHO() {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RIRROCOHHRHRCIHOHHRORROIIROCOH();
   }

   protected void ICHHCCIOCIRORIIRHIHICRCHOOCOHH() {
      throw new UnsupportedOperationException("Operation not supported by generator of type " + this.getClass().getName());
   }

   protected final void ICIRHCHCHORORCROCRHROHHCHHOCHR(int var1, int var2, int var3) {
      if (var2 < 0 || var2 + var3 > var1) {
         throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", var2, var3, var1));
      }
   }

   protected void HIIRRCRRCIICRRIRICCOHRROHIOICO(Object var1) {
      if (var1 == null) {
         this.RCOCCIORRRRCOIOCRCRRIHHIHHCRHO();
      } else if (var1 instanceof String) {
         this.writeString((String)var1);
      } else {
         if (var1 instanceof Number) {
            Number var2 = (Number)var1;
            if (var2 instanceof Integer) {
               this.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var2.intValue());
               return;
            }

            if (var2 instanceof Long) {
               this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var2.longValue());
               return;
            }

            if (var2 instanceof Double) {
               this.RRHROOCROHIROIORRIROHOORHRIROI(var2.doubleValue());
               return;
            }

            if (var2 instanceof Float) {
               this.ROOOOIRORIROCOHRHROOCCICIORCCO(var2.floatValue());
               return;
            }

            if (var2 instanceof Short) {
               this.RCOORCCHCORROOCRICIICHHOIOROOI(var2.shortValue());
               return;
            }

            if (var2 instanceof Byte) {
               this.RCOORCCHCORROOCRICIICHHOIOROOI((short)var2.byteValue());
               return;
            }

            if (var2 instanceof BigInteger) {
               this.ORHIICHHOORORCHROCCICIIICCRHHI((BigInteger)var2);
               return;
            }

            if (var2 instanceof BigDecimal) {
               this.CIHCCCICCIHOORHHIIORCHICRIROCI((BigDecimal)var2);
               return;
            }

            if (var2 instanceof AtomicInteger) {
               this.ICIIIOCRORRCCHICCICOIIOHHHIIHR(((AtomicInteger)var2).get());
               return;
            }

            if (var2 instanceof AtomicLong) {
               this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(((AtomicLong)var2).get());
               return;
            }
         } else {
            if (var1 instanceof byte[]) {
               this.CCHCIRIHRCIORCCICROORRCCRORRCC((byte[])var1);
               return;
            }

            if (var1 instanceof Boolean) {
               this.writeBoolean((Boolean)var1);
               return;
            }

            if (var1 instanceof AtomicBoolean) {
               this.writeBoolean(((AtomicBoolean)var1).get());
               return;
            }
         }

         throw new IllegalStateException(
            "No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + var1.getClass().getName() + ")"
         );
      }
   }

   public static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      AUTO_CLOSE_TARGET(true),
      AUTO_CLOSE_JSON_CONTENT(true),
      FLUSH_PASSED_TO_STREAM(true),
      @Deprecated
      QUOTE_FIELD_NAMES(true),
      @Deprecated
      QUOTE_NON_NUMERIC_NUMBERS(true),
      @Deprecated
      ESCAPE_NON_ASCII(false),
      @Deprecated
      WRITE_NUMBERS_AS_STRINGS(false),
      WRITE_BIGDECIMAL_AS_PLAIN(false),
      STRICT_DUPLICATE_DETECTION(false),
      IGNORE_UNKNOWN(false),
      @Deprecated
      USE_FAST_DOUBLE_WRITER(false),
      @Deprecated
      WRITE_HEX_UPPER_CASE(true);

      private final boolean _defaultState;
      private final int _mask;

      public static int collectDefaults() {
         int var0 = 0;

         for (CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 : values()) {
            if (var4.enabledByDefault()) {
               var0 |= var4.getMask();
            }
         }

         return var0;
      }

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean var3) {
         this._defaultState = var3;
         this._mask = 1 << this.ordinal();
      }

      public boolean enabledByDefault() {
         return this._defaultState;
      }

      public boolean enabledIn(int var1) {
         return (var1 & this._mask) != 0;
      }

      public int getMask() {
         return this._mask;
      }
   }
}
