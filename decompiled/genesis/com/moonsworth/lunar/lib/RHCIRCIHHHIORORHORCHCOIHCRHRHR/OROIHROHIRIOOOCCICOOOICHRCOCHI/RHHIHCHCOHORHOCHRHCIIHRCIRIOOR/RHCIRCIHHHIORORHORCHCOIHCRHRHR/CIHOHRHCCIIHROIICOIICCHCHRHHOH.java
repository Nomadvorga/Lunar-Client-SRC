package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends ORHIICHHOORORCHROCCICIIICCRHHI {
   private static final int IHRCICCOCOIIORHIOOCIORIOCOICII = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_TRAILING_COMMA.getMask();
   private static final int OICIIROIIOOIIHHROCIHRCOOIHRCCR = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_NUMERIC_LEADING_ZEROS
      .getMask();
   private static final int RHRHIOHCHOOHCCCICIRRIORICRROIR = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_MISSING_VALUES.getMask();
   private static final int OOCHIOCRORCIOOIHIHCCCRRHIIRIIR = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_SINGLE_QUOTES.getMask();
   private static final int CHCCHCCIRHIHROHCICHIIRHICORHHH = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_UNQUOTED_FIELD_NAMES.getMask();
   private static final int IOCRCOIICORHCROCCIROIRICHHHHII = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_COMMENTS.getMask();
   private static final int RIRRIIOROHHOOCIOHIICHRCOROHIOR = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALLOW_YAML_COMMENTS.getMask();
   private static final int[] HRHIHOOROCCCICHOORCHIRIICHIIRC = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.OCIHIHHOOOHOHOCRIHCCRRHHOIRIRI();
   protected static final int[] HOORHHRORIHIIHRIIIIRIIORRIIHIR = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.OORCORCCIOICORCRIHRRIHICCRHICH();
   protected int OHHIRRHIHHROOIHHHORRIOHRHHRHHH;

   protected CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      int var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      super(var1, var2, var3);
   }

   public final boolean CORROIIRCHOHROIHRHCHOHCCIOCHIR() {
      return this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH && !this.OHHRRHOHIIRHOCIHCOCCOIIRHCRRII;
   }

   public void CCCRCCRIHHCOIHOICIRHIHIHOHRHRC() {
      this.OHHRRHOHIIRHOCIHCOCCOIIRHCRRII = true;
   }

   @Override
   protected char IOCCRIOOIHIRROCHCOOHCROOOCOIHR() {
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RIRROCOHHRHRCIHOHHRORROIIROCOH();
      return ' ';
   }

   @Override
   public CIHCCCICCIHOORHHIIORCHICRIROCI CIORRCRHCOIROOIOICICROIHHICHIO() {
      if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         if (this.OIIHOHHRCIHHORHRROHRCIRHROHICO) {
            return null;
         } else if (this.OHHRRHOHIIRHOCIHCOCCOIIRHCRRII) {
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE
               ? this.OCCRCROHOOIICCHOOOHIIIRIOCHIIR()
               : this.CHOIRHHICCCCHIICCHHRHROCIRIHIR();
         } else {
            return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         }
      } else if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE) {
         return this.ORICICOCRCCIRRHORHHOCCRORHIOIH();
      } else {
         this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 0;
         this.HCHCOIHCIIOIOOCOHHHHORIICCRICO = this.RIRCCOOOOORRHICORHROCHOIHHRCRO + (long)this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
         this.OCORHHRHCICHCHHOOROICRRRHCIORC = null;
         int var1 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         switch (this.CCOIIRORRHCHOIRCOCCICOHCIHOCIO) {
            case 0:
               return this.CRCOHRIHOCHOOCIHOIHIIIOIIIOICH(var1);
            case 1:
               return this.IRRRIRIICOHIROIOIRROHRHICCOCHO(var1);
            case 2:
               return this.IRROIICROIHRCOIOCICIHOCIOCRORO(var1);
            case 3:
               return this.COOIHIHHHIHOIHORRRRIICHIHOHRCI(var1);
            case 4:
               return this.HIHCOHHIOCOCIRCIHHCCIROHRROIIC(var1);
            case 5:
               return this.IRRRIRIICOHIROIOIRROHRHICCOCHO(var1);
            case 6:
               return this.IRIRRRROCCICIRROIICCIIORRROIRH(var1);
            default:
               HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RIRROCOHHRHRCIHOHHRORROIIROCOH();
               return null;
         }
      }
   }

   protected abstract byte RICRIHIOHOOHORHRRIOIOCCHHCCIOC();

   protected abstract int OHHIORRRHICRICOOHOHHHHRHOOICOH();

   protected abstract byte IHORCHCIIOCOCIHCOCICORORROIIRC(int var1);

   protected final CIHCCCICCIHOORHHIIORCHICRIROCI ORICICOCRCCIRRHORHHOCCRORHIOIH() {
      switch (this.HOHIIRCCROHOIRHRIOCOOROIROICCH) {
         case 1:
            return this.OOROIRHIRIRCCHOIORRIIHCHOCCHIO(this.RCCCCCIRHIROHHCHCCORHIOIIHCIII);
         case 2:
         case 3:
         case 6:
         case 11:
         case 20:
         case 21:
         case 27:
         case 28:
         case 29:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 46:
         case 47:
         case 48:
         case 49:
         default:
            HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RIRROCOHHRHRCIHOHHRORROIIROCOH();
            return null;
         case 4:
            return this.IRROIICROIHRCOIOCICIHOCIOCRORO(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 5:
            return this.COOIHIHHHIHOIHORRRRIICHIHOHRCI(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 7:
            return this.CRIRHRHCOICCOHCOHORIRRIHRHIIHO(
               this.OHCICHHHRCHIOCCORHCORRHICOCOOH, this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, this.IOROICICHOORRIHRHHICCIOHHIOIRC
            );
         case 8:
            return this.OIHIOCIRIORIIICRHRIRHCIHHOIOII();
         case 9:
            return this.HHHROCCOCHRHCRIIHCCICIHIOCIIHR(
               this.OHCICHHHRCHIOCCORHCORRHICOCOOH, this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, this.IOROICICHOORRIHRHHICCIOHHIOIRC
            );
         case 10:
            return this.HHROIIORHHIIOIOIRCRRROCRHCHICH(
               this.OHCICHHHRCHIOCCORHCORRHICOCOOH, this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, this.IOROICICHOORRIHRHHICCIOHHIOIRC
            );
         case 12:
            return this.IRRRIRIICOHIROIOIRROHRHICCOCHO(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 13:
            return this.IRIRRRROCCICIRROIICCIIORRROIRH(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 14:
            return this.HIHCOHHIOCOCIRCIHHCCIROHRROIIC(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 15:
            return this.HIHIHHOOOHRCOROCCCRRCRIOIIIRRH(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 16:
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR("null", this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL);
         case 17:
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR("true", this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE);
         case 18:
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR("false", this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE);
         case 19:
            return this.RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(this.CIOCCCHOROOHRIOOOIRIIOOIRHRIIO, this.RCCCCCIRHIROHHCHCCORHIOIIHCIII);
         case 22:
            return this.OIIRICORICCIOOIHOCIOIOIOOCIRRH(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 23:
            return this.CROOORIRHCCIRROCHOOHHHCHIIOOCO(this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 24:
            return this.ROHCRIHCIHOOIHCOCRCROOIHORROOR();
         case 25:
            return this.CRIHRRHRCOCRHOIOCCHICHCIIIIIHC();
         case 26:
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCIORIHIRRICCCRHORIHRCICOHIIIH(), this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO()
            );
         case 30:
            return this.ORCOHHOCRIORHIOHCHOHCHRHOCCIHI();
         case 31:
            return this.OCHHHRRCORHOOIICIROCOCIORICCOH(true, this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 32:
            return this.OCHHHRRCORHOOIICIROCOCIORICCOH(false, this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         case 40:
            return this.RRROOIIIRHOHCRHCRCCHOIOHOIICHI();
         case 41:
            int var1 = this.HCCHCHCCOHIICIORIRORRIRRHIHROH(this.OORCCCOHCIRHIRIORIHOORCOHHCOCR, this.IROOCORRROCROORRRCCROCOHHOOCRI);
            if (var1 < 0) {
               return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            } else {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)var1);
               if (this.CHHOHCHIIHRICICIRCICRIOOIHIHHO == 45) {
                  return this.ICHHHRCIIHOHIRORHHCIOCOIOCIOCR();
               }

               return this.RRROOIIIRHOHCRHCRCCHOIOHOIICHI();
            }
         case 42:
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI
               .append((char)this.RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC()));
            if (this.CHHOHCHIIHRICICIRCICRIOOIHIHHO == 45) {
               return this.ICHHHRCIIHOHIRORHHCIOCOIOCIOCR();
            }

            return this.RRROOIIIRHOHCRHCRCCHOIOHOIICHI();
         case 43:
            if (!this.CRCIIOHOIROCOOHIRIOHCCIOIIRRIC(
               this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, this.IOROICICHOORRIHRHHICCIOHHIOIRC, this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC()
            )) {
               return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            } else {
               if (this.CHHOHCHIIHRICICIRCICRIOOIHIHHO == 45) {
                  return this.ICHHHRCIIHOHIRORHHCIOCOIOCIOCR();
               }

               return this.RRROOIIIRHOHCRHCRCCHOIOHOIICHI();
            }
         case 44:
            if (!this.CIHOCRHIICRCOCHOOCHIIIICCHOHHC(
               this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, this.IOROICICHOORRIHRHHICCIOHHIOIRC, this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC()
            )) {
               return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            } else {
               if (this.CHHOHCHIIHRICICIRCICRIOOIHIHHO == 45) {
                  return this.ICHHHRCIIHOHIRORHHCIOCOIOCIOCR();
               }

               return this.RRROOIIIRHOHCRHCRCCHOIOHOIICHI();
            }
         case 45:
            return this.ICHHHRCIIHOHIRORHHCIOCOIOCIOCR();
         case 50:
            return this.COCRIIOCHRIRRIIICOCHCHCICCHRIH();
         case 51:
            return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(this.RCCCCCIRHIROHHCHCCORHIOIIHCIII);
         case 52:
            return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, true);
         case 53:
            return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, false);
         case 54:
            return this.RHCCRICCICIHIHRIRIROCHOICHIIRR(this.RCCCCCIRHIROHHCHCCORHIOIIHCIII);
         case 55:
            return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(this.RCCCCCIRHIROHHCHCCORHIOIIHCIII);
      }
   }

   protected final CIHCCCICCIHOORHHIIORCHICRIROCI OCCRCROHOOIICCHOOOHIIIRIOCHIIR() {
      CIHCCCICCIHOORHHIIORCHICRIROCI var1 = this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
      switch (this.HOHIIRCCROHOIRHRIOCOOROIROICCH) {
         case 3:
            return this.CHOIRHHICCCCHIICCHHRHROCIRIHIR();
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 20:
         case 21:
         case 22:
         case 23:
         case 27:
         case 28:
         case 29:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 51:
         default:
            this.ORHIICHHOORORCHROCCICIIICCRHHI(
               ": was expecting rest of token (internal state: " + this.HOHIIRCCROHOIRHRIOCOOROIROICCH + ")", this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH
            );
            return var1;
         case 12:
            return this.CHOIRHHICCCCHIICCHHRHROCIRIHIR();
         case 16:
            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI("null", this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL);
         case 17:
            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI("true", this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE);
         case 18:
            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI("false", this.RCCCCCIRHIROHHCHCCORHIOIIHCIII, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE);
         case 19:
            return this.IRROCCCCIRRCRCIHRRCOIOHCCOHHIH(this.CIOCCCHOROOHRIOOOIRIIOOIRHRIIO, this.RCCCCCIRHIROHHCHCCORHIOIIHCIII);
         case 24:
         case 25:
            return this.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(0, "0");
         case 26:
            int var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO();
            if (this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO) {
               var2--;
            }

            this.HHIOHIRICICRCHOOICROIRIHIICOIH = var2;
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT);
         case 30:
            this.OROHCORRRRROHOCIHHOHOICIIHRRHO = 0;
         case 32:
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT);
         case 31:
            this.ORHIICHHOORORCHROCCICIIICCRHHI(": was expecting fraction after exponent marker", CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT);
         case 52:
         case 53:
            this.ORHIICHHOORORCHROCCICIIICCRHHI(": was expecting closing '*/' for comment", CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE);
         case 54:
         case 55:
            return this.CHOIRHHICCCCHIICCHHRHROCIRIHIR();
         case 50:
            return this.IRIHOHOCCHIIIOHRCCOIIIHCIIHOHO();
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI CRCOHRIHOCHOOCIHOIHIIIOIIIOICH(int var1) {
      var1 &= 255;
      if (var1 == 239 && this.HOHIIRCCROHOIRHRIOCOOROIROICCH != 1) {
         return this.OOROIRHIRIRCCHOIORRIIHCHOCCHIO(1);
      } else {
         while (var1 <= 32) {
            if (var1 != 32) {
               if (var1 == 10) {
                  this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
                  this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
               } else if (var1 == 13) {
                  this.HHRHRIIRCOOHCHICOIHHCHCCHHHOIH++;
                  this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
               } else if (var1 != 9) {
                  this.ROHICRHRCOROHCICROCIHCICCICRCR(var1);
               }
            }

            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 3;
               if (this.OIIHOHHRCIHHORHRROHRCIRHROHICO) {
                  return null;
               }

               if (this.OHHRRHOHIIRHOCIHCOCCOIIRHCRRII) {
                  return this.CHOIRHHICCCCHIICCHHRHROCIRIHIR();
               }

               return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            }

            var1 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         }

         return this.IRRRIRIICOHIROIOIRROHRHICCOCHO(var1);
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI OOROIRHIRIRCCHOIORRIIHCHOCCHIO(int var1) {
      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var2 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         switch (var1) {
            case 1:
               if (var2 != 187) {
                  this.CIICOCHROOOORCCICIOIOHIOCCROHR("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", Integer.valueOf(var2));
               }
               break;
            case 2:
               if (var2 != 191) {
                  this.CIICOCHROOOORCCICIOIOHIOCCROHR(
                     "Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", Integer.valueOf(var2)
                  );
               }
               break;
            case 3:
               this.RIRCCOOOOORRHICORHROCHOIHHRCRO -= 3L;
               return this.CRCOHRIHOCHOOCIHOIHIIIOIIIOICH(var2);
         }

         var1++;
      }

      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 1;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI IRROIICROIHRCOIOCICIHOCIOCRORO(int var1) {
      if (var1 <= 32) {
         var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
         if (var1 <= 0) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 4;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
         }
      }

      this.RIRCCHHOHCCRCHRICHHIHRRHIRHOHH();
      if (var1 != 34) {
         return var1 == 125 ? this.IIIOOHOHOIHHHIHRCHOHCHRHORCHIO() : this.IIIIRRIIORRORCIHHRICRHHCRIHIRI(var1);
      } else {
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO + 13 <= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            String var2 = this.RHHCHRCICIRRHRICRHOIRIHCCIRHHC();
            if (var2 != null) {
               return this.RIIIICIOIHHCIROROHCHRIORIIOHRR(var2);
            }
         }

         return this.CRIRHRHCOICCOHCOHORIRRIHRHIIHO(0, 0, 0);
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI COOIHIHHHIHOIHORRRRIICHIHOHRCI(int var1) {
      if (var1 <= 32) {
         var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
         if (var1 <= 0) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 5;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
         }
      }

      if (var1 != 44) {
         if (var1 == 125) {
            return this.IIIOOHOHOIHHHIHRCHOHCHRHORCHIO();
         }

         if (var1 == 35) {
            return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(5);
         }

         if (var1 == 47) {
            return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(5);
         }

         this.IHCOHCICCORIIRCIRIORIICICHOIRC(
            var1, "was expecting comma to separate " + this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.ORCCHHRHIOOHICHCRHIIOCHIRIIHOO() + " entries"
         );
      }

      int var2 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      if (var2 >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 4;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2);
         this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2 + 1;
         if (var1 <= 32) {
            var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
            if (var1 <= 0) {
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 4;
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
            }
         }

         this.RIRCCHHOHCCRCHRICHHIHRRHIRHOHH();
         if (var1 != 34) {
            return var1 == 125 && (this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & IHRCICCOCOIIORHIOOCIORIOCOICII) != 0
               ? this.IIIOOHOHOIHHHIHRCHOHCHRHORCHIO()
               : this.IIIIRRIIORRORCIHHRICRHHCRIHIRI(var1);
         } else {
            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO + 13 <= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               String var3 = this.RHHCHRCICIRRHRICRHOIRIHCCIRHHC();
               if (var3 != null) {
                  return this.RIIIICIOIHHCIROROHCHRIORIIOHRR(var3);
               }
            }

            return this.CRIRHRHCOICCOHCOHORIRRIHRHIIHO(0, 0, 0);
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI IRRRIRIICOHIROIOIRROHRHICCOCHO(int var1) {
      if (var1 <= 32) {
         var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
         if (var1 <= 0) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 12;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
         }
      }

      this.RIRCCHHOHCCRCHRICHHIHRRHIRHOHH();
      this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IOOIRHCORCRROCCOCCOCRIHHRHHHIH();
      if (var1 == 34) {
         return this.IRHRRCHHRRICCHHIRHHHOORCCRCCHI();
      } else {
         switch (var1) {
            case 35:
               return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(12);
            case 43:
               return this.OROHIIOCCRCORCHIICIROIHHCRIIHC();
            case 45:
               return this.HHOCOCOICOOCRROOOCROICCOOICROI();
            case 46:
               if (this.ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS
                     .mappedFeature()
               )) {
                  return this.CIRCOIRCCIRHHHRCCOCIIHIRCCIHHC();
               }
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 44:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 92:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 124:
            default:
               return this.CRRCORCHIOCRROCCCHRORCOORCCRCI(false, var1);
            case 47:
               return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(12);
            case 48:
               return this.HOIHRCIIORCCHICIOHICCRIHHHCHOC();
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
               return this.RRHCOHHHIHHIIRIICOOOCIHCOIHCRI(var1);
            case 91:
               return this.IHHCIIHCHIICHRCIIHIRIHRIIHRHRR();
            case 93:
               return this.CHIIROOHOOHORROOIRIHHHOICOICHR();
            case 102:
               return this.ORCOROOCCRIHHHRRCIICOOOHIIOHOC();
            case 110:
               return this.OOOOCIRHRCROIHCHCHRIOICHHROHHI();
            case 116:
               return this.ROOCHCCCIIICHIIHRCIIIHROHRRROC();
            case 123:
               return this.CRCRRCCOICIRCROORRIOHHRCCCHOCH();
            case 125:
               return this.IIIOOHOHOIHHHIHRCHOHCHRHORCHIO();
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI IRIRRRROCCICIRROIICCIIORRROIRH(int var1) {
      if (var1 <= 32) {
         var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
         if (var1 <= 0) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 13;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
         }
      }

      if (var1 != 44) {
         if (var1 == 93) {
            return this.CHIIROOHOOHORROOIRIHHHOICOICHR();
         }

         if (var1 == 125) {
            return this.IIIOOHOHOIHHHIHRCHOHCHRHORCHIO();
         }

         if (var1 == 47) {
            return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(13);
         }

         if (var1 == 35) {
            return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(13);
         }

         this.IHCOHCICCORIIRCIRIORIICICHOIRC(
            var1, "was expecting comma to separate " + this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.ORCCHHRHIOOHICHCRHIIOCHIRIIHOO() + " entries"
         );
      }

      this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IOOIRHCORCRROCCOCCOCRIHHRHHHIH();
      int var2 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      if (var2 >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 15;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2);
         this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2 + 1;
         if (var1 <= 32) {
            var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
            if (var1 <= 0) {
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 15;
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
            }
         }

         this.RIRCCHHOHCCRCHRICHHIHRRHIRHOHH();
         if (var1 == 34) {
            return this.IRHRRCHHRRICCHHIRHHHOORCCRCCHI();
         } else {
            switch (var1) {
               case 35:
                  return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(15);
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 41:
               case 42:
               case 44:
               case 46:
               case 58:
               case 59:
               case 60:
               case 61:
               case 62:
               case 63:
               case 64:
               case 65:
               case 66:
               case 67:
               case 68:
               case 69:
               case 70:
               case 71:
               case 72:
               case 73:
               case 74:
               case 75:
               case 76:
               case 77:
               case 78:
               case 79:
               case 80:
               case 81:
               case 82:
               case 83:
               case 84:
               case 85:
               case 86:
               case 87:
               case 88:
               case 89:
               case 90:
               case 92:
               case 94:
               case 95:
               case 96:
               case 97:
               case 98:
               case 99:
               case 100:
               case 101:
               case 103:
               case 104:
               case 105:
               case 106:
               case 107:
               case 108:
               case 109:
               case 111:
               case 112:
               case 113:
               case 114:
               case 115:
               case 117:
               case 118:
               case 119:
               case 120:
               case 121:
               case 122:
               case 124:
               default:
                  break;
               case 43:
                  return this.OROHIIOCCRCORCHIICIROIHHCRIIHC();
               case 45:
                  return this.HHOCOCOICOOCRROOOCROICCOOICROI();
               case 47:
                  return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(15);
               case 48:
                  return this.HOIHRCIIORCCHICIOHICCRIHHHCHOC();
               case 49:
               case 50:
               case 51:
               case 52:
               case 53:
               case 54:
               case 55:
               case 56:
               case 57:
                  return this.RRHCOHHHIHHIIRIICOOOCIHCOIHCRI(var1);
               case 91:
                  return this.IHHCIIHCHIICHRCIIHIRIHRIIHRHRR();
               case 93:
                  if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & IHRCICCOCOIIORHIOOCIORIOCOICII) != 0) {
                     return this.CHIIROOHOOHORROOIRIHHHOICOICHR();
                  }
                  break;
               case 102:
                  return this.ORCOROOCCRIHHHRRCIICOOOHIIOHOC();
               case 110:
                  return this.OOOOCIRHRCROIHCHCHRIOICHHROHHI();
               case 116:
                  return this.ROOCHCCCIIICHIIHRCIIIHROHRRROC();
               case 123:
                  return this.CRCRRCCOICIRCROORRIOHHRCCCHOCH();
               case 125:
                  if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & IHRCICCOCOIIORHIOOCIORIOCOICII) != 0) {
                     return this.IIIOOHOHOIHHHIHRCHOHCHRHORCHIO();
                  }
            }

            return this.CRRCORCHIOCRROCCCHRORCOORCCRCI(true, var1);
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI HIHCOHHIOCOCIRCIHHCCIROHRROIIC(int var1) {
      if (var1 <= 32) {
         var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
         if (var1 <= 0) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 14;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
         }
      }

      if (var1 != 58) {
         if (var1 == 47) {
            return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(14);
         }

         if (var1 == 35) {
            return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(14);
         }

         this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1, "was expecting a colon to separate field name and value");
      }

      int var2 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      if (var2 >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 12;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2);
         this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2 + 1;
         if (var1 <= 32) {
            var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
            if (var1 <= 0) {
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 12;
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
            }
         }

         this.RIRCCHHOHCCRCHRICHHIHRRHIRHOHH();
         if (var1 == 34) {
            return this.IRHRRCHHRRICCHHIRHHHOORCCRCCHI();
         } else {
            switch (var1) {
               case 35:
                  return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(12);
               case 43:
                  return this.OROHIIOCCRCORCHIICIROIHHCRIIHC();
               case 45:
                  return this.HHOCOCOICOOCRROOOCROICCOOICROI();
               case 47:
                  return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(12);
               case 48:
                  return this.HOIHRCIIORCCHICIOHICCRIHHHCHOC();
               case 49:
               case 50:
               case 51:
               case 52:
               case 53:
               case 54:
               case 55:
               case 56:
               case 57:
                  return this.RRHCOHHHIHHIIRIICOOOCIHCOIHCRI(var1);
               case 91:
                  return this.IHHCIIHCHIICHRCIIHIRIHRIIHRHRR();
               case 102:
                  return this.ORCOROOCCRIHHHRRCIICOOOHIIOHOC();
               case 110:
                  return this.OOOOCIRHRCROIHCHCHRIOICHHROHHI();
               case 116:
                  return this.ROOCHCCCIIICHIIHRCIIIHROHRRROC();
               case 123:
                  return this.CRCRRCCOICIRCROORRIOHHRCCCHOCH();
               default:
                  return this.CRRCORCHIOCRROCCCHRORCOORCCRCI(false, var1);
            }
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI HIHIHHOOOHRCOROCCCRRCRIOIIIRRH(int var1) {
      if (var1 <= 32) {
         var1 = this.OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(var1);
         if (var1 <= 0) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 15;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH;
         }
      }

      this.RIRCCHHOHCCRCHRICHHIHRRHIRHOHH();
      if (var1 == 34) {
         return this.IRHRRCHHRRICCHHIRHHHOORCCRCCHI();
      } else {
         switch (var1) {
            case 35:
               return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(15);
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 44:
            case 46:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 92:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 124:
            default:
               break;
            case 43:
               return this.OROHIIOCCRCORCHIICIROIHHCRIIHC();
            case 45:
               return this.HHOCOCOICOOCRROOOCROICCOOICROI();
            case 47:
               return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(15);
            case 48:
               return this.HOIHRCIIORCCHICIOHICCRIHHHCHOC();
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
               return this.RRHCOHHHIHHIIRIICOOOCIHCOIHCRI(var1);
            case 91:
               return this.IHHCIIHCHIICHRCIIHIRIHRIIHRHRR();
            case 93:
               if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & IHRCICCOCOIIORHIOOCIORIOCOICII) != 0) {
                  return this.CHIIROOHOOHORROOIRIHHHOICOICHR();
               }
               break;
            case 102:
               return this.ORCOROOCCRIHHHRRCIICOOOHIIOHOC();
            case 110:
               return this.OOOOCIRHRCROIHCHCHRIOICHHROHHI();
            case 116:
               return this.ROOCHCCCIIICHIIHRCIIIHROHRRROC();
            case 123:
               return this.CRCRRCCOICIRCROORRIOHHRCCCHOCH();
            case 125:
               if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & IHRCICCOCOIIORHIOOCIORIOCOICII) != 0) {
                  return this.IIIOOHOHOIHHHIHRCHOHCHRHORCHIO();
               }
         }

         return this.CRRCORCHIOCRROCCCHRORCOORCCRCI(true, var1);
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CRRCORCHIOCRROCCCHRORCOORCCRCI(boolean var1, int var2) {
      switch (var2) {
         case 39:
            if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & OOCHIOCRORCIOOIHIHCCCRRHIIRIIR) != 0) {
               return this.HOCIHHCOHCROIROCHHHIHICRHHHHRC();
            }
            break;
         case 43:
            return this.RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(2, 1);
         case 73:
            return this.RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(1, 1);
         case 78:
            return this.RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(0, 1);
         case 93:
            if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OOHOOORCHCRRCIHCOCHCCROROHIICH()) {
               break;
            }
         case 44:
            if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IIHHOROIRORHHRCHHOIOIIIHHCRIRI()
               && (this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & RHRHIOHCHOOHCCCICIRRIORICRROIR) != 0) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL);
            }
         case 125:
      }

      this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2, "expected a valid value " + this.IOCIIHRCRRORIROHIICIROIOOROICH());
      return null;
   }

   private final int OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO(int var1) {
      do {
         if (var1 != 32) {
            if (var1 == 10) {
               this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
            } else if (var1 == 13) {
               this.HHRHRIIRCOOHCHICOIHHCHCCHHHOIH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
            } else if (var1 != 9) {
               this.ROHICRHRCOROHCICROCIHCICCICRCR(var1);
            }
         }

         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            return 0;
         }

         var1 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
      } while (var1 <= 32);

      return var1;
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI IOIIRHIIORRIHROIIIHOIHIHCHIIRC(int var1) {
      if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & IOCRCOIICORHCROCCIROIRICHHHHII) == 0) {
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(
            47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)"
         );
      }

      if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 51;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         byte var2 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         if (var2 == 42) {
            return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var1, false);
         } else if (var2 == 47) {
            return this.RHCCRICCICIHIHRIRIROCHOICHIIRR(var1);
         } else {
            this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2 & 255, "was expecting either '*' or '/' for a comment");
            return null;
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI RRRCIOOHIHIRCOCROCIOORCIRCIHOH(int var1) {
      if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & RIRRIIOROHHOOCIOHIICHRCOROHIOR) == 0) {
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(
            35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)"
         );
      }

      while (true) {
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 55;
            this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         }

         int var2 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var2 < 32) {
            if (var2 == 10) {
               this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
               break;
            }

            if (var2 == 13) {
               this.HHRHRIIRCOOHCHICOIHHCHCCHHHOIH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
               break;
            }

            if (var2 != 9) {
               this.ROHICRHRCOROHCICROCIHCICCICRCR(var2);
            }
         }
      }

      return this.CRIOROCIIHIOIHICRIOHIRHICRORHC(var1);
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI RHCCRICCICIHIHRIRIROCHOICHIIRR(int var1) {
      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var2 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var2 < 32) {
            if (var2 == 10) {
               this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
            } else {
               if (var2 != 13) {
                  if (var2 != 9) {
                     this.ROHICRHRCOROHCICROCIHCICCICRCR(var2);
                  }
                  continue;
               }

               this.HHRHRIIRCOOHCHICOIHHCHCCHHHOIH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
            }

            return this.CRIOROCIIHIOIHICRIOHIRHICRORHC(var1);
         }
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 54;
      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI ORIRROORIIOOHHOHRIHCCRRHIORIOI(int var1, boolean var2) {
      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var3 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var3 < 32) {
            if (var3 == 10) {
               this.IOCHIOORIRRICIOHOHHIOHOOHHHORH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
            } else if (var3 == 13) {
               this.HHRHRIIRCOOHCHICOIHHCHCCHHHOIH++;
               this.HIOHCRCIRICCIIHRIOIHICHHOCRCRC = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
            } else if (var3 != 9) {
               this.ROHICRHRCOROHCICROCIHCICCICRCR(var3);
            }
         } else {
            if (var3 == 42) {
               var2 = true;
               continue;
            }

            if (var3 == 47 && var2) {
               return this.CRIOROCIIHIOIHICRIOHIRHICRORHC(var1);
            }
         }

         var2 = false;
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = var2 ? 52 : 53;
      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI CRIOROCIIHIOIHICRIOHIRHICRORHC(int var1) {
      if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = var1;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         int var2 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         switch (var1) {
            case 4:
               return this.IRROIICROIHRCOIOCICIHOCIOCRORO(var2);
            case 5:
               return this.COOIHIHHHIHOIHORRRRIICHIHOHRCI(var2);
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            default:
               HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RIRROCOHHRHRCIHOHHRORROIIROCOH();
               return null;
            case 12:
               return this.IRRRIRIICOHIROIOIRROHRHICCOCHO(var2);
            case 13:
               return this.IRIRRRROCCICIRROIICCIIORRROIRH(var2);
            case 14:
               return this.HIHCOHHIOCOCIRCIHHCCIROHRROIIC(var2);
            case 15:
               return this.HIHIHHOOOHRCOROCCCRRCRIOIIIRRH(var2);
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ORCOROOCCRIHHHRRCIICOOOHIIOHOC() {
      int var1 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      if (var1 + 4 < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 97
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 108
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 115
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 101) {
         int var2 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1) & 255;
         if (var2 < 48 || var2 == 93 || var2 == 125) {
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE);
         }
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 18;
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR("false", 1, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ROOCHCCCIIICHIIHRCIIIHROHRRROC() {
      int var1 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      if (var1 + 3 < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 114
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 117
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 101) {
         int var2 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1) & 255;
         if (var2 < 48 || var2 == 93 || var2 == 125) {
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE);
         }
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 17;
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR("true", 1, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OOOOCIRHRCROIHCHCHRIOICHHROHHI() {
      int var1 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      if (var1 + 3 < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 117
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 108
         && this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) == 108) {
         int var2 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1) & 255;
         if (var2 < 48 || var2 == 93 || var2 == 125) {
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL);
         }
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 16;
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR("null", 1, CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, int var2, CIHCCCICCIHOORHHIIORCHICRIROCI var3) {
      int var4 = var1.length();

      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         byte var5 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
         if (var2 == var4) {
            if (var5 < 48 || var5 == 93 || var5 == 125) {
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var3);
            }
         } else if (var5 == var1.charAt(var2)) {
            var2++;
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
            continue;
         }

         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 50;
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var1, 0, var2);
         return this.COCRIIOCHRIRRIIICOCHCHCICCHRIH();
      }

      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var2;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, int var2, CIHCCCICCIHOORHHIIORCHICRIROCI var3) {
      if (var2 == var1.length()) {
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = var3;
      } else {
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var1, 0, var2);
         return this.IRIHOHOCCHIIIOHRCCOIIIHCIIHOHO();
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(int var1, int var2) {
      String var3 = this.RHCRRIRRORIOOOCRIICHOHOCRHROCI(var1);
      int var4 = var3.length();

      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         byte var5 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
         if (var2 == var4) {
            if (var5 < 48 || var5 == 93 || var5 == 125) {
               return this.CRHHHRHIRHCRHIOHRRCOHIHIRIRIIH(var1);
            }
         } else if (var5 == var3.charAt(var2)) {
            var2++;
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
            continue;
         }

         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 50;
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var3, 0, var2);
         return this.COCRIIOCHRIRRIIICOCHCHCICCHRIH();
      }

      this.CIOCCCHOROOHRIOOOIRIIOOIRHRIIO = var1;
      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var2;
      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 19;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI IRROCCCCIRRCRCIHRRCOIOHCCOHHIH(int var1, int var2) {
      String var3 = this.RHCRRIRRORIOOOCRIICHOHOCRHROCI(var1);
      if (var2 == var3.length()) {
         return this.CRHHHRHIRHCRHIOHRRCOHIHIRIRIIH(var1);
      } else {
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var3, 0, var2);
         return this.IRIHOHOCCHIIIOHRCCOIIIHCIIHOHO();
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI COCRIIOCHRIRRIIICOCHCHCICCHRIH() {
      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         byte var1 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         char var2 = (char)var1;
         if (Character.isJavaIdentifierPart(var2)) {
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append(var2);
            if (this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.size() < 256) {
               continue;
            }
         }

         return this.OCCOIHCOCORCHIHHIRRHHRRHRHOIOR(this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII());
      }

      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI IRIHOHOCCHIIIOHRCCOIIIHCIIHOHO() {
      return this.OCCOIHCOCORCHIHHIRRHHRRHRHOIOR(this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII());
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OCCOIHCOCORCHIHHIRRHHRRHRHOIOR(String var1) {
      this.ORHIICHHOORORCHROCCICIIICCRHHI(
         "Unrecognized token '%s': was expecting %s",
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.OHOCRRCHCIRORCCCIIHIICORIHROII(),
         this.HIHIOORHORCIIOCCCHHIRIIICIOIHH()
      );
      return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CIRCOIRCCIRHHHRCCOCIIHIRCCIHHC() {
      this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO = false;
      this.HHIOHIRICICRCHOOICROIRIHIICOIH = 0;
      char[] var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var1, 0, 46);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI RRHCOHHHIHHIIRIICOOOCIHCOIHCRI(int var1) {
      this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO = false;
      char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      var2[0] = (char)var1;
      if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 26;
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(1);
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         int var3 = 1;
         var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO) & 255;

         while (true) {
            if (var1 < 48) {
               if (var1 == 46) {
                  this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3;
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
                  return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, var3, var1);
               }
            } else {
               if (var1 <= 57) {
                  if (var3 >= var2.length) {
                     var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
                  }

                  var2[var3++] = (char)var1;
                  if (++this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
                     this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 26;
                     this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
                     return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
                  }

                  var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO) & 255;
                  continue;
               }

               if (var1 == 101 || var1 == 69) {
                  this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3;
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
                  return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, var3, var1);
               }
            }

            this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3;
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT);
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI HHOCOCOICOOCRROOOCROICCOOICROI() {
      this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO = true;
      if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 23;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         int var1 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var1 <= 48) {
            if (var1 == 48) {
               return this.CRIHRRHRCOCRHOIOCCHICHCIIIIIHC();
            }

            this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, "expected digit (0-9) to follow minus sign, for valid numeric value");
         } else if (var1 > 57) {
            if (var1 == 73) {
               return this.RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(3, 2);
            }

            this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, "expected digit (0-9) to follow minus sign, for valid numeric value");
         }

         char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
         var2[0] = '-';
         var2[1] = (char)var1;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 26;
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(2);
            this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         } else {
            var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
            int var3 = 2;

            while (true) {
               if (var1 < 48) {
                  if (var1 == 46) {
                     this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3 - 1;
                     this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
                     return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, var3, var1);
                  }
               } else {
                  if (var1 <= 57) {
                     if (var3 >= var2.length) {
                        var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
                     }

                     var2[var3++] = (char)var1;
                     if (++this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
                        this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 26;
                        this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
                        return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
                     }

                     var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO) & 255;
                     continue;
                  }

                  if (var1 == 101 || var1 == 69) {
                     this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3 - 1;
                     this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
                     return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, var3, var1);
                  }
               }

               this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3 - 1;
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT);
            }
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OROHIIOCCRCORCHIICIROIHHCRIIHC() {
      this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO = false;
      if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 22;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         int var1 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var1 <= 48) {
            if (var1 == 48) {
               if (!this.ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS
                     .mappedFeature()
               )) {
                  this.CRROROCORRCIRRHIIORHICIRIHICIH(
                     43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow"
                  );
               }

               return this.OOHCICIORCRRCIOOROHRCIORROIRCI();
            }

            this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, "expected digit (0-9) to follow plus sign, for valid numeric value");
         } else if (var1 > 57) {
            if (var1 == 73) {
               return this.RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(2, 2);
            }

            this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, "expected digit (0-9) to follow plus sign, for valid numeric value");
         }

         if (!this.ORHIICHHOORORCHROCCICIIICCRHHI(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS
               .mappedFeature()
         )) {
            this.CRROROCORRCIRRHIIORHICIRIHICIH(
               43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow"
            );
         }

         char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
         var2[0] = '+';
         var2[1] = (char)var1;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 26;
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(2);
            this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         } else {
            var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
            int var3 = 2;

            while (true) {
               if (var1 < 48) {
                  if (var1 == 46) {
                     this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3 - 1;
                     this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
                     return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, var3, var1);
                  }
               } else {
                  if (var1 <= 57) {
                     if (var3 >= var2.length) {
                        var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
                     }

                     var2[var3++] = (char)var1;
                     if (++this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
                        this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 26;
                        this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
                        return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
                     }

                     var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO) & 255;
                     continue;
                  }

                  if (var1 == 101 || var1 == 69) {
                     this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3 - 1;
                     this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
                     return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, var3, var1);
                  }
               }

               this.HHIOHIRICICRCHOOICROIRIHIICOIH = var3 - 1;
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT);
            }
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI HOIHRCIIORCCHICIOHICCRIHHHCHOC() {
      int var1 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      if (var1 >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 24;
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         int var2 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
         if (var2 < 48) {
            if (var2 == 46) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var3[0] = '0';
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var3, 1, var2);
            }
         } else {
            if (var2 <= 57) {
               return this.ROHCRIHCIHOOIHCOCRCROOIHORROOR();
            }

            if (var2 == 101 || var2 == 69) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               char[] var5 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var5[0] = '0';
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var5, 1, var2);
            }

            if (var2 != 93 && var2 != 125) {
               this.CRROROCORRCIRRHIIORHICIRIHICIH(var2, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
         }

         return this.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(0, "0");
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CROOORIRHCCIRROCHOOHHHCHIIOOCO(int var1) {
      return this.CIICOCHROOOORCCICIOIOHIOCCROHR(var1, true);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OIIRICORICCIOOIHOCIOIOIOOCIRRH(int var1) {
      return this.CIICOCHROOOORCCICIOIOHIOCCROHR(var1, false);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CIICOCHROOOORCCICIOIOHIOCCROHR(int var1, boolean var2) {
      if (var1 <= 48) {
         if (var1 == 48) {
            if (var2) {
               return this.CRIHRRHRCOCRHOIOCCHICHCIIIIIHC();
            }

            if (!this.ORHIICHHOORORCHROCCICIIICCRHHI(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS
                  .mappedFeature()
            )) {
               this.CRROROCORRCIRRHIIORHICIRIHICIH(
                  43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow"
               );
            }

            return this.OOHCICIORCRRCIOOROHRCIORROIRCI();
         }

         if (var1 == 46
            && this.ORHIICHHOORORCHROCCICIIICCRHHI(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS
                  .mappedFeature()
            )) {
            if (var2) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
               return this.CRIHRRHRCOCRHOIOCCHICHCIIIIIHC();
            }

            if (!this.ORHIICHHOORORCHROCCICIIICCRHHI(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS
                  .mappedFeature()
            )) {
               this.CRROROCORRCIRRHIIORHICIRIHICIH(
                  43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow"
               );
            }

            this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
            return this.OOHCICIORCRRCIOOROHRCIORROIRCI();
         }

         String var3 = var2 ? "expected digit (0-9) to follow minus sign, for valid numeric value" : "expected digit (0-9) for valid numeric value";
         this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, var3);
      } else if (var1 > 57) {
         if (var1 == 73) {
            int var6 = var2 ? 3 : 2;
            return this.RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(var6, 2);
         }

         String var4 = var2 ? "expected digit (0-9) to follow minus sign, for valid numeric value" : "expected digit (0-9) for valid numeric value";
         this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, var4);
      }

      if (!var2
         && !this.ORHIICHHOORORCHROCCICIIICCRHHI(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS
               .mappedFeature()
         )) {
         this.CRROROCORRCIRRHIIORHICIRIHICIH(
            43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow"
         );
      }

      char[] var5 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      var5[0] = (char)(var2 ? 45 : 43);
      var5[1] = (char)var1;
      this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
      return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var5, 2);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ROHCRIHCIHOOIHCOCRCROOIHORROOR() {
      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var1 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var1 < 48) {
            if (var1 == 46) {
               char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var2[0] = '0';
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, 1, var1);
            }
         } else {
            if (var1 <= 57) {
               if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & OICIIROIIOOIIHHROCIHRCOOIHRCCR) == 0) {
                  this.IIICHRROHRRRRCRRCIHIHHIRROHORO("Leading zeroes not allowed");
               }

               if (var1 == 48) {
                  continue;
               }

               char[] var4 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var4[0] = (char)var1;
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var4, 1);
            }

            if (var1 == 101 || var1 == 69) {
               char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var3[0] = '0';
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var3, 1, var1);
            }

            if (var1 != 93 && var1 != 125) {
               this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
         }

         this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
         return this.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(0, "0");
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 24;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CRIHRRHRCOCRHOIOCCHICHCIIIIIHC() {
      return this.IIRRIIRCROIOOHIRHOOROOOOIOROOO(true);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OOHCICIORCRRCIOOROHRCIORROIRCI() {
      return this.IIRRIIRCROIOOHIRHOOROOOOIOROOO(false);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI IIRRIIRCROIOOHIRHOOROOOOIOROOO(boolean var1) {
      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var2 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var2 < 48) {
            if (var2 == 46) {
               char[] var5 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var5[0] = (char)(var1 ? 45 : 43);
               var5[1] = '0';
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var5, 2, var2);
            }
         } else {
            if (var2 <= 57) {
               if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & OICIIROIIOOIIHHROCIHRCOOIHRCCR) == 0) {
                  this.IIICHRROHRRRRCRRCIHIHHIRROHORO("Leading zeroes not allowed");
               }

               if (var2 == 48) {
                  continue;
               }

               char[] var4 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var4[0] = (char)(var1 ? 45 : 43);
               var4[1] = (char)var2;
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var4, 2);
            }

            if (var2 == 101 || var2 == 69) {
               char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
               var3[0] = (char)(var1 ? 45 : 43);
               var3[1] = '0';
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = 1;
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var3, 2, var2);
            }

            if (var2 != 93 && var2 != 125) {
               this.CRROROCORRCIRRHIIORHICIRIHICIH(var2, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
         }

         this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
         return this.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(0, "0");
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = var1 ? 25 : 24;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(char[] var1, int var2) {
      int var3 = this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO ? -1 : 0;

      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO) & 255;
         if (var4 < 48) {
            if (var4 == 46) {
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = var2 + var3;
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var1, var2, var4);
            }
         } else {
            if (var4 <= 57) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
               if (var2 >= var1.length) {
                  var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
               }

               var1[var2++] = (char)var4;
               continue;
            }

            if (var4 == 101 || var4 == 69) {
               this.HHIOHIRICICRCHOOICROIRIHIICOIH = var2 + var3;
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
               return this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var1, var2, var4);
            }
         }

         this.HHIOHIRICICRCHOOICROIRIHIICOIH = var2 + var3;
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
         return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT);
      }

      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 26;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ORIRROORIIOOHHOHRIHCCRRHIORIOI(char[] var1, int var2, int var3) {
      int var4 = 0;
      if (var3 == 46) {
         if (var2 >= var1.length) {
            var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
         }

         var1[var2++] = '.';

         while (true) {
            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 30;
               this.ROROOHCICROCIOHCOCHRRCCICCORHH = var4;
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            }

            byte var6 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
            if (var6 < 48 || var6 > 57) {
               var3 = var6 & 255;
               if (var4 == 0
                  && !this.ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS
                        .mappedFeature()
                  )) {
                  this.CRROROCORRCIRRHIIORHICIRIHICIH(var3, "Decimal point not followed by a digit");
               }
               break;
            }

            if (var2 >= var1.length) {
               var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
            }

            var1[var2++] = (char)var6;
            var4++;
         }
      }

      this.ROROOHCICROCIOHCOCHRRCCICCORHH = var4;
      int var5 = 0;
      if (var3 == 101 || var3 == 69) {
         if (var2 >= var1.length) {
            var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
         }

         var1[var2++] = (char)var3;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 31;
            this.OROHCORRRRROHOCIHHOHOICIIHRRHO = 0;
            return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         }

         int var7 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         if (var7 == 45 || var7 == 43) {
            if (var2 >= var1.length) {
               var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
            }

            var1[var2++] = (char)var7;
            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 32;
               this.OROHCORRRRROHOCIHHOHOICIIHRRHO = 0;
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            }

            var7 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         }

         while (var7 >= 48 && var7 <= 57) {
            var5++;
            if (var2 >= var1.length) {
               var1 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
            }

            var1[var2++] = (char)var7;
            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 32;
               this.OROHCORRRRROHOCIHHOHOICIIHRRHO = var5;
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            }

            var7 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         }

         var7 &= 255;
         if (var5 == 0) {
            this.CRROROCORRCIRRHIIORHICIRIHICIH(var7, "Exponent indicator not followed by a digit");
         }
      }

      this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
      this.OROHCORRRRROHOCIHHOHOICIIHRRHO = var5;
      return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT);
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ORCOHHOCRIORHIOHCHOHCHRHOCCIHI() {
      int var1 = this.ROROOHCICROCIOHCOCHRRCCICCORHH;
      char[] var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCIORIHIRRICCCRHORIHRCICOHIIIH();
      int var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO();
      byte var4 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
      boolean var5 = true;

      while (var5) {
         if (var4 >= 48 && var4 <= 57) {
            var1++;
            if (var3 >= var2.length) {
               var2 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
            }

            var2[var3++] = (char)var4;
            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
               this.ROROOHCICROCIOHCOCHRRCCICCORHH = var1;
               return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            }

            var4 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         } else if (var4 == 102 || var4 == 100 || var4 == 70 || var4 == 68) {
            this.CRROROCORRCIRRHIIORHICIRIHICIH(var4, "JSON does not support parsing numbers that have 'f' or 'd' suffixes");
         } else if (var4 == 46) {
            this.CRROROCORRCIRRHIIORHICIRIHICIH(var4, "Cannot parse number with more than one decimal point");
         } else {
            var5 = false;
         }
      }

      if (var1 == 0
         && !this.ORHIICHHOORORCHROCCICIIICCRHHI(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS
               .mappedFeature()
         )) {
         this.CRROROCORRCIRRHIIORHICIRIHICIH(var4, "Decimal point not followed by a digit");
      }

      this.ROROOHCICROCIOHCOCHRRCCICCORHH = var1;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
      if (var4 != 101 && var4 != 69) {
         this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var3);
         this.OROHCORRRRROHOCIHHOHOICIIHRRHO = 0;
         return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT);
      } else {
         this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)var4);
         this.OROHCORRRRROHOCIHHOHOICIIHRRHO = 0;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 31;
            return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         } else {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 32;
            return this.OCHHHRRCORHOOIICIROCOCIORICCOH(true, this.OHHIORRRHICRICOOHOHHHHRHOOICOH());
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI OCHHHRRCORHOOIICIROCOCIORICCOH(boolean var1, int var2) {
      if (var1) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 32;
         if (var2 == 45 || var2 == 43) {
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)var2);
            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 32;
               this.OROHCORRRRROHOCIHHOHOICIIHRRHO = 0;
               return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
            }

            var2 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         }
      }

      char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCIORIHIRRICCCRHORIHRCICOHIIIH();
      int var4 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO();

      int var5;
      for (var5 = this.OROHCORRRRROHOCIHHOHOICIIHRRHO; var2 >= 48 && var2 <= 57; var2 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC()) {
         var5++;
         if (var4 >= var3.length) {
            var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.IRCIIOIHHHCHCOOORCOOOOIHOCRIOR();
         }

         var3[var4++] = (char)var2;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
            this.OROHCORRRRROHOCIHHOHOICIIHRRHO = var5;
            return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         }
      }

      var2 &= 255;
      if (var5 == 0) {
         this.CRROROCORRCIRRHIIORHICIRIHICIH(var2, "Exponent indicator not followed by a digit");
      }

      this.CIHIROHHOICCRRRIIROHCICHRHHHOO--;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
      this.OROHCORRRRROHOCIHHOHOICIIHRRHO = var5;
      return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT);
   }

   private final String RHHCHRCICIRRHRICRHOIRIHCCIRHHC() {
      int[] var1 = HOORHHRORIHIIHRIIIIRIIORRIIHIR;
      int var2 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      int var3 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2++) & 255;
      if (var1[var3] == 0) {
         int var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2++) & 255;
         if (var1[var4] == 0) {
            int var5 = var3 << 8 | var4;
            var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2++) & 255;
            if (var1[var4] == 0) {
               var5 = var5 << 8 | var4;
               var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2++) & 255;
               if (var1[var4] == 0) {
                  var5 = var5 << 8 | var4;
                  var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var2++) & 255;
                  if (var1[var4] == 0) {
                     this.CORIROCIHCCOCIOHRRORHHOHRRHHIC = var5;
                     return this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var2, var4);
                  } else if (var4 == 34) {
                     this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2;
                     return this.CIHIORCICOOCHOHOIRIICICOIRRRHI(var5, 4);
                  } else {
                     return null;
                  }
               } else if (var4 == 34) {
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2;
                  return this.CIHIORCICOOCHOHOIRIICICOIRRRHI(var5, 3);
               } else {
                  return null;
               }
            } else if (var4 == 34) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2;
               return this.CIHIORCICOOCHOHOIRIICICOIRRRHI(var5, 2);
            } else {
               return null;
            }
         } else if (var4 == 34) {
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2;
            return this.CIHIORCICOOCHOHOIRIICICOIRRRHI(var3, 1);
         } else {
            return null;
         }
      } else if (var3 == 34) {
         this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2;
         return "";
      } else {
         return null;
      }
   }

   private final String RHRCOIOIHCOCRCIORROCCOCRIRHCIH(int var1, int var2) {
      int[] var3 = HOORHHRORIHIIHRIIIIRIIORRIIHIR;
      int var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
      if (var3[var4] == 0) {
         var2 = var2 << 8 | var4;
         var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
         if (var3[var4] == 0) {
            var2 = var2 << 8 | var4;
            var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
            if (var3[var4] == 0) {
               var2 = var2 << 8 | var4;
               var4 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
               if (var3[var4] == 0) {
                  return this.IHORIHCCRHIIROCRHRICIOCIROOOCC(var1, var4, var2);
               } else if (var4 == 34) {
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
                  return this.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, 4);
               } else {
                  return null;
               }
            } else if (var4 == 34) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
               return this.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, 3);
            } else {
               return null;
            }
         } else if (var4 == 34) {
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
            return this.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, 2);
         } else {
            return null;
         }
      } else if (var4 == 34) {
         this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
         return this.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var2, 1);
      } else {
         return null;
      }
   }

   private final String IHORIHCCRHIIROCRHRICIOCIROOOCC(int var1, int var2, int var3) {
      int[] var4 = HOORHHRORIHIIHRIIIIRIIORRIIHIR;
      int var5 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
      if (var4[var5] != 0) {
         if (var5 == 34) {
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
            return this.RORHIICOCCORRHOOCIHRHRCOCRHHOR(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var3, var2, 1);
         } else {
            return null;
         }
      } else {
         var2 = var2 << 8 | var5;
         var5 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
         if (var4[var5] != 0) {
            if (var5 == 34) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
               return this.RORHIICOCCORRHOOCIHRHRCOCRHHOR(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var3, var2, 2);
            } else {
               return null;
            }
         } else {
            var2 = var2 << 8 | var5;
            var5 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
            if (var4[var5] != 0) {
               if (var5 == 34) {
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
                  return this.RORHIICOCCORRHOOCIHRHRCOCRHHOR(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var3, var2, 3);
               } else {
                  return null;
               }
            } else {
               var2 = var2 << 8 | var5;
               var5 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1++) & 255;
               if (var5 == 34) {
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
                  return this.RORHIICOCCORRHOOCIHRHRCOCRHHOR(this.CORIROCIHCCOCIOHRRORHHOHRRHHIC, var3, var2, 4);
               } else {
                  return null;
               }
            }
         }
      }
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI CRIRHRHCOICCOHCOHORIRRIHRHIIHO(int var1, int var2, int var3) {
      int[] var4 = this.HRIIIICIOOOIHCIICHRROIOOIRCHRO;
      int[] var5 = HOORHHRORIHIIHRIIIIRIIORRIIHIR;

      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var6 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var5[var6] == 0) {
            if (var3 < 4) {
               var3++;
               var2 = var2 << 8 | var6;
            } else {
               if (var1 >= var4.length) {
                  this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
               }

               var4[var1++] = var2;
               var2 = var6;
               var3 = 1;
            }
         } else {
            if (var6 == 34) {
               if (var3 > 0) {
                  if (var1 >= var4.length) {
                     this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
                  }

                  var4[var1++] = HCIOHHRICCCIOHCOOIORHORHHORICO(var2, var3);
               } else if (var1 == 0) {
                  return this.RIIIICIOIHHCIROROHCHRIORIIOHRR("");
               }

               String var9 = this.IIOCRCROORORHOHOHHOCRCRHRRCRIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4, var1);
               if (var9 == null) {
                  var9 = this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var4, var1, var3);
               }

               return this.RIIIICIOIHHCIROROHCHRIORIIOHRR(var9);
            }

            if (var6 != 92) {
               this.OCHHHRRCORHOOIICIROCOCIORICCOH(var6, "name");
            } else {
               var6 = this.ROCCRIRCRHRCIOICHRIIRHRHICHHIH();
               if (var6 < 0) {
                  this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 8;
                  this.CHHOHCHIIHRICICIRCICRIOOIHIHHO = 7;
                  this.OHCICHHHRCHIOCCORHCORRHICOCOOH = var1;
                  this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var2;
                  this.IOROICICHOORRIHRHHICCIOHHIOIRC = var3;
                  return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
               }
            }

            if (var1 >= var4.length) {
               this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
            }

            if (var6 > 127) {
               if (var3 >= 4) {
                  var4[var1++] = var2;
                  var2 = 0;
                  var3 = 0;
               }

               if (var6 < 2048) {
                  var2 = var2 << 8 | 192 | var6 >> 6;
                  var3++;
               } else {
                  var2 = var2 << 8 | 224 | var6 >> 12;
                  if (++var3 >= 4) {
                     var4[var1++] = var2;
                     var2 = 0;
                     var3 = 0;
                  }

                  var2 = var2 << 8 | 128 | var6 >> 6 & 63;
                  var3++;
               }

               var6 = 128 | var6 & 63;
            }

            if (var3 < 4) {
               var3++;
               var2 = var2 << 8 | var6;
            } else {
               var4[var1++] = var2;
               var2 = var6;
               var3 = 1;
            }
         }
      }

      this.OHCICHHHRCHIOCCORHCORRHICOCOOH = var1;
      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var2;
      this.IOROICICHOORRIHRHHICCIOHHIOIRC = var3;
      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 7;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI IIIIRRIIORRORCIHHRICRHHCRIHIRI(int var1) {
      switch (var1) {
         case 35:
            if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & RIRRIIOROHHOOCIOHIICHRCOROHIOR) != 0) {
               return this.RRRCIOOHIHIRCOCROCIOORCIRCIHOH(4);
            }
            break;
         case 39:
            if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & OOCHIOCRORCIOOIHIHCCCRRHIIRIIR) != 0) {
               return this.HHHROCCOCHRHCRIIHCCICIHIOCIIHR(0, 0, 0);
            }
            break;
         case 47:
            return this.IOIIRHIIORRIHROIIIHOIHIHCHIIRC(4);
         case 93:
            return this.CHIIROOHOOHORROOIRIHHHOICOICHR();
      }

      if ((this.OCOHIHRRHHHOCCRRICRRRCHRIIRRHO & CHCCHCCIRHIHROHCICHIIRHICORHHH) == 0) {
         char var2 = (char)var1;
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(var2, "was expecting double-quote to start field name");
      }

      int[] var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CRHHCICIOOHICHRCIHOROOHCHHOOIR();
      if (var3[var1] != 0) {
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(
            var1, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name"
         );
      }

      return this.HHROIIORHHIIOIOIRCRRROCRHCHICH(0, var1, 1);
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI HHROIIORHHIIOIOIRCRRROCRHCHICH(int var1, int var2, int var3) {
      int[] var4 = this.HRIIIICIOOOIHCIICHRROIOOIRCHRO;
      int[] var5 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CRHHCICIOOHICHRCIHOROOHCHHOOIR();

      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var6 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(this.CIHIROHHOICCRRRIIROHCICHRHHHOO) & 255;
         if (var5[var6] != 0) {
            if (var3 > 0) {
               if (var1 >= var4.length) {
                  this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
               }

               var4[var1++] = var2;
            }

            String var7 = this.IIOCRCROORORHOHOHHOCRCRHRRCRIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4, var1);
            if (var7 == null) {
               var7 = this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var4, var1, var3);
            }

            return this.RIIIICIOIHHCIROROHCHRIORIIOHRR(var7);
         }

         this.CIHIROHHOICCRRRIIROHCICHRHHHOO++;
         if (var3 < 4) {
            var3++;
            var2 = var2 << 8 | var6;
         } else {
            if (var1 >= var4.length) {
               this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
            }

            var4[var1++] = var2;
            var2 = var6;
            var3 = 1;
         }
      }

      this.OHCICHHHRCHIOCCORHCORRHICOCOOH = var1;
      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var2;
      this.IOROICICHOORRIHRHHICCIOHHIOIRC = var3;
      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 10;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI HHHROCCOCHRHCRIIHCCICIHIOCIIHR(int var1, int var2, int var3) {
      int[] var4 = this.HRIIIICIOOOIHCIICHRROIOOIRCHRO;
      int[] var5 = HOORHHRORIHIIHRIIIIRIIORRIIHIR;

      while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         int var6 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         if (var6 == 39) {
            if (var3 > 0) {
               if (var1 >= var4.length) {
                  this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
               }

               var4[var1++] = HCIOHHRICCCIOHCOOIORHORHHORICO(var2, var3);
            } else if (var1 == 0) {
               return this.RIIIICIOIHHCIROROHCHRIORIIOHRR("");
            }

            String var9 = this.IIOCRCROORORHOHOHHOCRCRHRRCRIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4, var1);
            if (var9 == null) {
               var9 = this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var4, var1, var3);
            }

            return this.RIIIICIOIHHCIROROHCHRIORIIOHRR(var9);
         }

         if (var6 != 34 && var5[var6] != 0) {
            if (var6 != 92) {
               this.OCHHHRRCORHOOIICIROCOCIORICCOH(var6, "name");
            } else {
               var6 = this.ROCCRIRCRHRCIOICHRIIRHRHICHHIH();
               if (var6 < 0) {
                  this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 8;
                  this.CHHOHCHIIHRICICIRCICRIOOIHIHHO = 9;
                  this.OHCICHHHRCHIOCCORHCORRHICOCOOH = var1;
                  this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var2;
                  this.IOROICICHOORRIHRHHICCIOHHIOIRC = var3;
                  return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
               }
            }

            if (var6 > 127) {
               if (var3 >= 4) {
                  if (var1 >= var4.length) {
                     this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
                  }

                  var4[var1++] = var2;
                  var2 = 0;
                  var3 = 0;
               }

               if (var6 < 2048) {
                  var2 = var2 << 8 | 192 | var6 >> 6;
                  var3++;
               } else {
                  var2 = var2 << 8 | 224 | var6 >> 12;
                  if (++var3 >= 4) {
                     if (var1 >= var4.length) {
                        this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
                     }

                     var4[var1++] = var2;
                     var2 = 0;
                     var3 = 0;
                  }

                  var2 = var2 << 8 | 128 | var6 >> 6 & 63;
                  var3++;
               }

               var6 = 128 | var6 & 63;
            }
         }

         if (var3 < 4) {
            var3++;
            var2 = var2 << 8 | var6;
         } else {
            if (var1 >= var4.length) {
               this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var4.length);
            }

            var4[var1++] = var2;
            var2 = var6;
            var3 = 1;
         }
      }

      this.OHCICHHHRCHIOCCORHCORRHICOCOOH = var1;
      this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var2;
      this.IOROICICHOORRIHRHHICCIOHHIOIRC = var3;
      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 9;
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected final CIHCCCICCIHOORHHIIORCHICRIROCI OIHIOCIRIORIIICRHRIRHCIHHOIOII() {
      int var1 = this.HCCHCHCCOHIICIORIRORRIRRHIHROH(this.OORCCCOHCIRHIRIORIHOORCOHHCOCR, this.IROOCORRROCROORRRCCROCOHHOOCRI);
      if (var1 < 0) {
         this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 8;
         return CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
      } else {
         if (this.OHCICHHHRCHIOCCORHCORRHICOCOOH >= this.HRIIIICIOOOIHCIICHRROIOOIRCHRO.length) {
            this.HRIIIICIOOOIHCIICHRROIOOIRCHRO = RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HRIIIICIOOOIHCIICHRROIOOIRCHRO, 32);
         }

         int var2 = this.RCCCCCIRHIROHHCHCCORHIOIIHCIII;
         int var3 = this.IOROICICHOORRIHRHHICCIOHHIOIRC;
         if (var1 > 127) {
            if (var3 >= 4) {
               this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[this.OHCICHHHRCHIOCCORHCORRHICOCOOH++] = var2;
               var2 = 0;
               var3 = 0;
            }

            if (var1 < 2048) {
               var2 = var2 << 8 | 192 | var1 >> 6;
               var3++;
            } else {
               var2 = var2 << 8 | 224 | var1 >> 12;
               if (++var3 >= 4) {
                  this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[this.OHCICHHHRCHIOCCORHCORRHICOCOOH++] = var2;
                  var2 = 0;
                  var3 = 0;
               }

               var2 = var2 << 8 | 128 | var1 >> 6 & 63;
               var3++;
            }

            var1 = 128 | var1 & 63;
         }

         if (var3 < 4) {
            var3++;
            var2 = var2 << 8 | var1;
         } else {
            this.HRIIIICIOOOIHCIICHRROIOOIRCHRO[this.OHCICHHHRCHIOCCORHCORRHICOCOOH++] = var2;
            var2 = var1;
            var3 = 1;
         }

         return this.CHHOHCHIIHRICICIRCICRIOOIHIHHO == 9
            ? this.HHHROCCOCHRHCRIIHCCICIHIOCIIHR(this.OHCICHHHRCHIOCCORHCORRHICOCOOH, var2, var3)
            : this.CRIRHRHCOICCOHCOHORIRRIHRHIIHO(this.OHCICHHHRCHIOCCORHCORRHICOCOOH, var2, var3);
      }
   }

   private int HCCHCHCCOHIICIORIRORRIRRHIHROH(int var1, int var2) {
      if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         this.OORCCCOHCIRHIRIORIHOORCOHHCOCR = var1;
         this.IROOCORRROCROORRRCCROCOHHOOCRI = var2;
         return -1;
      } else {
         int var3 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
         if (var2 == -1) {
            switch (var3) {
               case 34:
               case 47:
               case 92:
                  return var3;
               case 98:
                  return 8;
               case 102:
                  return 12;
               case 110:
                  return 10;
               case 114:
                  return 13;
               case 116:
                  return 9;
               case 117:
                  if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
                     this.IROOCORRROCROORRRCCROCOHHOOCRI = 0;
                     this.OORCCCOHCIRHIRIORIHOORCOHHCOCR = 0;
                     return -1;
                  }

                  var3 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
                  var2 = 0;
                  break;
               default:
                  char var4 = (char)var3;
                  return this.RROHRHCCHOHRRRCIOHHIICIRHRICCC(var4);
            }
         }

         var3 &= 255;

         while (true) {
            int var6 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIRIOOCHCORCOCRIORROCIICICRCRC(
               var3
            );
            if (var6 < 0) {
               this.IHCOHCICCORIIRCIRIORIICICHOIRC(var3 & 0xFF, "expected a hex-digit for character escape sequence");
            }

            var1 = var1 << 4 | var6;
            if (++var2 == 4) {
               return var1;
            }

            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.IROOCORRROCROORRRCCROCOHHOOCRI = var2;
               this.OORCCCOHCIRHIRIORIHOORCOHHCOCR = var1;
               return -1;
            }

            var3 = this.OHHIORRRHICRICOOHOHHHHRHOOICOH();
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI IRHRRCHHRRICCHHIRHHHOORCCRCCHI() {
      int var1 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      int var2 = 0;
      char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int[] var4 = HRHIHOOROCCCICHOORCHIRIICHIIRC;
      int var5 = Math.min(this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH, var1 + var3.length);

      while (var1 < var5) {
         int var6 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1) & 255;
         if (var4[var6] != 0) {
            if (var6 == 34) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1 + 1;
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING);
            }
            break;
         }

         var1++;
         var3[var2++] = (char)var6;
      }

      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
      this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
      return this.RRROOIIIRHOHCRHCRCCHOIOHOIICHI();
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI RRROOIIIRHOHCRHCRCCHOIOHOIICHI() {
      int[] var2 = HRHIHOOROCCCICHOORCHIRIICHIIRC;
      char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCIORIHIRRICCCRHORIHRCICOHIIIH();
      int var4 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO();
      int var5 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      int var6 = this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH - 5;

      while (var5 < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         if (var4 >= var3.length) {
            var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var4 = 0;
         }

         int var7 = Math.min(this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH, var5 + (var3.length - var4));

         while (var5 < var7) {
            int var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++) & 255;
            if (var2[var1] != 0) {
               if (var1 == 34) {
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
                  this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
                  return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING);
               }

               if (var5 >= var6) {
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
                  this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
                  if (!this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1, var2[var1], var5 < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH)) {
                     this.CHHOHCHIIHRICICIRCICRIOOIHIHHO = 40;
                     return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
                  }

                  var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCIORIHIRRICCCRHORIHRCICOHIIIH();
                  var4 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO();
                  var5 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
               } else {
                  switch (var2[var1]) {
                     case 1:
                        this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
                        var1 = this.HOICIHOIIIHICHOOOCIHCHIHIIHORO();
                        var5 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
                        break;
                     case 2:
                        var1 = this.RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(var1, this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++));
                        break;
                     case 3:
                        var1 = this.RCRHCHOORIOOIHHCIIIROHIOIOOCCO(
                           var1, this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++), this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++)
                        );
                        break;
                     case 4:
                        var1 = this.IOHOIRHOROHCIHROHHIIOROHCOHCCO(
                           var1,
                           this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++),
                           this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++),
                           this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++)
                        );
                        var3[var4++] = (char)(55296 | var1 >> 10);
                        if (var4 >= var3.length) {
                           var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                           var4 = 0;
                        }

                        var1 = 56320 | var1 & 1023;
                        break;
                     default:
                        if (var1 < 32) {
                           this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1, "string value");
                        } else {
                           this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var1);
                        }
                  }

                  if (var4 >= var3.length) {
                     var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                     var4 = 0;
                  }

                  var3[var4++] = (char)var1;
               }
               break;
            }

            var3[var4++] = (char)var1;
         }
      }

      this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 40;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI HOCIHHCOHCROIROCHHHIHICRHHHHRC() {
      int var1 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      int var2 = 0;
      char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRCOHRROHCHOCHIOCIORICCRRIIOCI();
      int[] var4 = HRHIHOOROCCCICHOORCHIRIICHIIRC;
      int var5 = Math.min(this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH, var1 + var3.length);

      while (var1 < var5) {
         int var6 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var1) & 255;
         if (var6 == 39) {
            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1 + 1;
            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
            return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING);
         }

         if (var4[var6] != 0) {
            break;
         }

         var1++;
         var3[var2++] = (char)var6;
      }

      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var2);
      this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var1;
      return this.ICHHHRCIIHOHIRORHHCIOCOIOCIOCR();
   }

   private final CIHCCCICCIHOORHHIIORCHICRIROCI ICHHHRCIIHOHIRORHHCIOCOIOCIOCR() {
      int[] var2 = HRHIHOOROCCCICHOORCHIRIICHIIRC;
      char[] var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCIORIHIRRICCCRHORIHRCICOHIIIH();
      int var4 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO();
      int var5 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      int var6 = this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH - 5;

      while (var5 < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
         if (var4 >= var3.length) {
            var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
            var4 = 0;
         }

         int var7 = Math.min(this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH, var5 + (var3.length - var4));

         while (var5 < var7) {
            int var1 = this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++) & 255;
            if (var2[var1] != 0 && var1 != 34) {
               if (var5 >= var6) {
                  this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
                  this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
                  if (!this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1, var2[var1], var5 < this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH)) {
                     this.CHHOHCHIIHRICICIRCICRIOOIHIHHO = 45;
                     return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
                  }

                  var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.CCIORIHIRRICCCRHORIHRCICOHIIIH();
                  var4 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HRHHHICCIHIOIOIRCOHCOCRCHCORHO();
                  var5 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
               } else {
                  switch (var2[var1]) {
                     case 1:
                        this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
                        var1 = this.HOICIHOIIIHICHOOOCIHCHIHIIHORO();
                        var5 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
                        break;
                     case 2:
                        var1 = this.RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(var1, this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++));
                        break;
                     case 3:
                        var1 = this.RCRHCHOORIOOIHHCIIIROHIOIOOCCO(
                           var1, this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++), this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++)
                        );
                        break;
                     case 4:
                        var1 = this.IOHOIRHOROHCIHROHHIIOROHCOHCCO(
                           var1,
                           this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++),
                           this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++),
                           this.IHORCHCIIOCOCIHCOCICORORROIIRC(var5++)
                        );
                        var3[var4++] = (char)(55296 | var1 >> 10);
                        if (var4 >= var3.length) {
                           var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                           var4 = 0;
                        }

                        var1 = 56320 | var1 & 1023;
                        break;
                     default:
                        if (var1 < 32) {
                           this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1, "string value");
                        } else {
                           this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var1);
                        }
                  }

                  if (var4 >= var3.length) {
                     var3 = this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                     var4 = 0;
                  }

                  var3[var4++] = (char)var1;
               }
               break;
            }

            if (var1 == 39) {
               this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
               return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING);
            }

            var3[var4++] = (char)var1;
         }
      }

      this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var5;
      this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 45;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var4);
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
   }

   private final boolean RORCHCRHRCIRHCHROIRCOCCICRHOIR(int var1, int var2, boolean var3) {
      switch (var2) {
         case 1:
            var1 = this.HCCHCHCCOHIICIORIRORRIRRHIHROH(0, -1);
            if (var1 < 0) {
               this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 41;
               return false;
            }

            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)var1);
            return true;
         case 2:
            if (var3) {
               var1 = this.RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(var1, this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC());
               this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)var1);
               return true;
            }

            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 42;
            this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
            return false;
         case 3:
            var1 &= 15;
            if (var3) {
               return this.CRCIIOHOIROCOOHIRIOHCCIOIIRRIC(var1, 1, this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC());
            }

            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 43;
            this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
            this.IOROICICHOORRIHRHHICCIOHHIOIRC = 1;
            return false;
         case 4:
            var1 &= 7;
            if (var3) {
               return this.CIHOCRHIICRCOCHOOCHIIIICCHOHHC(var1, 1, this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC());
            }

            this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
            this.IOROICICHOORRIHRHHICCIOHHIOIRC = 1;
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 44;
            return false;
         default:
            if (var1 < 32) {
               this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1, "string value");
            } else {
               this.RRIHOIRCHIIHIOOCCOHROIOOORHOOH(var1);
            }

            this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)var1);
            return true;
      }
   }

   private final boolean CRCIIOHOIROCOOHIRIOHCCIOIIRRIC(int var1, int var2, int var3) {
      if (var2 == 1) {
         if ((var3 & 192) != 128) {
            this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var3 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
         }

         var1 = var1 << 6 | var3 & 63;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 43;
            this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
            this.IOROICICHOORRIHRHHICCIOHHIOIRC = 2;
            return false;
         }

         var3 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
      }

      if ((var3 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var3 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)(var1 << 6 | var3 & 63));
      return true;
   }

   private final boolean CIHOCRHIICRCOCHOOCHIIIICCHOHHC(int var1, int var2, int var3) {
      if (var2 == 1) {
         if ((var3 & 192) != 128) {
            this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var3 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
         }

         var1 = var1 << 6 | var3 & 63;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 44;
            this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
            this.IOROICICHOORRIHRHHICCIOHHIOIRC = 2;
            return false;
         }

         var2 = 2;
         var3 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
      }

      if (var2 == 2) {
         if ((var3 & 192) != 128) {
            this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var3 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
         }

         var1 = var1 << 6 | var3 & 63;
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            this.HOHIIRCCROHOIRHRIOCOOROIROICCH = 44;
            this.RCCCCCIRHIROHHCHCCORHIOIIHCIII = var1;
            this.IOROICICHOORRIHRHHICCIOHHIOIRC = 3;
            return false;
         }

         var3 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
      }

      if ((var3 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var3 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      int var4 = (var1 << 6 | var3 & 63) - 65536;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)(55296 | var4 >> 10));
      var4 = 56320 | var4 & 1023;
      this.HORRHIOCCCORCRHOIRHORCHCOHCHRI.append((char)var4);
      return true;
   }

   private final int ROCCRIRCRHRCIOICHRIIRHRHICHHIH() {
      int var1 = this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH - this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
      return var1 < 5 ? this.HCCHCHCCOHIICIORIRORRIRRHIHROH(0, -1) : this.HOICIHOIIIHICHOOOCIHCHIHIIHORO();
   }

   private final int HOICIHOIIIHICHOOOCIHCHIHIIHORO() {
      byte var1 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
      switch (var1) {
         case 34:
         case 47:
         case 92:
            return (char)var1;
         case 98:
            return 8;
         case 102:
            return 12;
         case 110:
            return 10;
         case 114:
            return 13;
         case 116:
            return 9;
         case 117:
            byte var5 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
            int var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIRIOOCHCORCOCRIORROCIICICRCRC(
               var5
            );
            if (var3 >= 0) {
               var5 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
               var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIRIOOCHCORCOCRIORROCIICICRCRC(
                  var5
               );
               if (var3 >= 0) {
                  int var9 = var3 << 4 | var3;
                  var5 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
                  var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIRIOOCHCORCOCRIORROCIICICRCRC(
                     var5
                  );
                  if (var3 >= 0) {
                     var9 = var9 << 4 | var3;
                     var5 = this.RICRIHIOHOOHORHRRIOIOCCHHCCIOC();
                     var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIRIOOCHCORCOCRIORROCIICICRCRC(
                        var5
                     );
                     if (var3 >= 0) {
                        return var9 << 4 | var3;
                     }
                  }
               }
            }

            this.IHCOHCICCORIIRCIRIORIICICHOIRC(var5 & 255, "expected a hex-digit for character escape sequence");
            return -1;
         default:
            char var2 = (char)var1;
            return this.RROHRHCCHOHRRRCIOHHIICIRHRICCC(var2);
      }
   }

   private final int RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(int var1, int var2) {
      if ((var2 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var2 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      return (var1 & 31) << 6 | var2 & 63;
   }

   private final int RCRHCHOORIOOIHHCIIIROHIOIOOCCO(int var1, int var2, int var3) {
      var1 &= 15;
      if ((var2 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var2 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      var1 = var1 << 6 | var2 & 63;
      if ((var3 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var3 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      return var1 << 6 | var3 & 63;
   }

   private final int IOHOIRHOROHCIHROHHIIOROHCOHCCO(int var1, int var2, int var3, int var4) {
      if ((var2 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var2 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      var1 = (var1 & 7) << 6 | var2 & 63;
      if ((var3 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var3 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      var1 = var1 << 6 | var3 & 63;
      if ((var4 & 192) != 128) {
         this.IHCOCCRRCHOOICIIHICHOICHOCIIHI(var4 & 0xFF, this.CIHIROHHOICCRRRIIROHCICHRHHHOO);
      }

      return (var1 << 6 | var4 & 63) - 65536;
   }
}
