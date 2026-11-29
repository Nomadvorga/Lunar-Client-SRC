package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.BigInteger;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.AliasEvent;
import org.yaml.snakeyaml.events.CollectionStartEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.events.NodeEvent;
import org.yaml.snakeyaml.events.ScalarEvent;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.resolver.Resolver;

public class OCHHHRRCORHOOIICIROCOCIORICCOH
   extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   protected RCIRIOHCCOHCHIHOHIORCIIRCCIIOH OHRHRCCIHRCIHHHOIOHCRIHROOICIR;
   protected int ICOROIORHICOCICHOCOCOOICHRIHCC;
   protected boolean IHHOIRHHICIHRICCICIRHORCROIOIC;
   protected final Reader IHOCCHRROHIHIOIOHCCCRCOHOHCHCO;
   protected final ParserImpl OIROOOOCHHIHIIOHCHCIIOOOORORCI;
   protected final Resolver HHRHHHCORRRIRIHHCCOCIROHIHOHCH = new Resolver();
   protected Event ICOCRCCCHIOICHCHHORHIIHHIHOROI;
   protected Event OOHCOIRIIIOCICOROCIIICCCHRHCHH;
   protected String HIOHOOCHORIOOOOHOCCRROHROCORHC;
   protected String OIIRIHHCHOORCRCICICORCHHOHRROO;
   protected String HIORRIOIROHCHCOIHIRCRIOHHIIIOI;
   protected boolean CCCHRIRIHIRRHHIRCCCHCRORIOCOOI;
   protected String CIICRRHHHIOOHCHIHIRRICHHOOIRHI;

   @Deprecated
   public OCHHHRRCORHOOIICIROCOCIORICCOH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      int var3,
      int var4,
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var5,
      Reader var6
   ) {
      this(var1, var3, var4, null, var5, var6);
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      int var2,
      int var3,
      LoaderOptions var4,
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var5,
      Reader var6
   ) {
      super(var1, var2);
      this.OHRHRCCIHRCIHHHOIOHCRIHROOICIR = var5;
      this.ICOROIORHICOCICHOCOCOOICHRIHCC = var3;
      this.IHOCCHRROHIHIOIOHCCCRCOHOHCHCO = var6;
      if (var4 == null) {
         var4 = new LoaderOptions();
      }

      this.OIROOOOCHHIHIIOHCHCIIOOOORORCI = new ParserImpl(new StreamReader(var6), var4);
      this.IHHOIRHHICIHRICCICIRHORCROIOIC = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.EMPTY_STRING_AS_NULL.enabledIn(var3);
   }

   @Override
   public RCIRIOHCCOHCHIHOHIORCIIRCCIIOH RIRCHCOICHHIRCOIOHHOHROOOCOOCO() {
      return this.OHRHRCCIHRCIHHHOIOHCRIHROOICIR;
   }

   @Override
   public void ORHIICHHOORORCHROCCICIIICCRHHI(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var1) {
      this.OHRHRCCIHRCIHHHOIOHCRIHROOICIR = var1;
   }

   public boolean CIIOIOCRCIRHHHCHRRHCOHOHHHHIRC() {
      return this.CCCHRIRIHIRRHHIRCCCHCRORIOCOOI;
   }

   @Deprecated
   public String IHIOOHOCIHOCIIHRCIRRRCHRIOOIRC() {
      return this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI;
   }

   @Override
   public IOCOIHRIHHRHORIIHRHHRRHRRIIOOI version() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCICHRHCHRCROCCOOIHCHCRORCHHHC;
   }

   @Override
   public boolean HRHCICOIHRCHCCCOOIOOHIHCHIHOCR() {
      return false;
   }

   @Override
   public boolean HHICRRHRRIHOIIORHHIRCHIRHOICHI() {
      return true;
   }

   @Override
   public boolean HOOOCIHICCIRHCOCHOIHRRCCHRIHIR() {
      return true;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.OCHHHRRCORHOOIICIROCOCIORICCOH<ORIRROORIIOOHHOHRIHCCRRHIORIOI> ICICRORCHROCHOIIHOIOIRCCCCRROC() {
      return CCHIORIICHICCHRHCCOOCOOHRRHRII;
   }

   @Override
   protected void RRCOOICRICHIHCIHIIROHIHIIHHROR() {
      if (this.RRRRIOCCICOOOOIICCROOCCIHHCIRR.RCHOCIOOHOCORHHHIIIHIRHRIRIHOI()
         || this.ORHIICHHOORORCHROCCICIIICCRHHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.AUTO_CLOSE_SOURCE)) {
         this.IHOCCHRROHIHIOIOHCCCRCOHOHCHCO.close();
      }
   }

   @Override
   public int IHHORCIOOOCHCRHIOOIICIHRCHOOOC() {
      return this.ICOROIORHICOCICHOCOCOOICHRIHCC;
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI ROCCCRCCICIHCICHCIROHOCCICCHCI(int var1, int var2) {
      this.ICOROIORHICOCICHOCOCOOICHRIHCC = this.ICOROIORHICOCICHOCOCOOICHRIHCC & ~var2 | var1 & var2;
      this.IHHOIRHHICIHRICCICIRHORCROIOIC = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.EMPTY_STRING_AS_NULL
         .enabledIn(this.ICOROIORHICOCICHOCOCOOICHRIHCC);
      return this;
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CRRCORCHIOCRROCCCHRORCOORCCRCI(OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this.ICOROIORHICOCICHOCOCOOICHRIHCC = this.ICOROIORHICOCICHOCOCOOICHRIHCC | var1.getMask();
      this.IHHOIRHHICIHRICCICIRHORCROIOIC = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.EMPTY_STRING_AS_NULL
         .enabledIn(this.ICOROIORHICOCICHOCOCOOICHRIHCC);
      return this;
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OCHHHRRCORHOOIICIROCOCIORICCOH(OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this.ICOROIORHICOCICHOCOCOOICHRIHCC = this.ICOROIORHICOCICHOCOCOOICHRIHCC & ~var1.getMask();
      this.IHHOIRHHICIHRICCICIRHORCROIOIC = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.EMPTY_STRING_AS_NULL
         .enabledIn(this.ICOROIORHICOCICHOCOCOOICHRIHCC);
      return this;
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CCCRIROROCORHRRIIOCIOHRCROIOHH(OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, boolean var2) {
      if (var2) {
         this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1);
      } else {
         this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1);
      }

      return this;
   }

   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      return (this.ICOROIORHICOCICHOCOCOOICHRIHCC & var1.getMask()) != 0;
   }

   @Override
   public RORCHCRHRCIRHCHROIRCOCCICRHOIR CRHOCOICOIIRIHOCIROIOCHORHROOI() {
      return this.ICOCRCCCHIOICHCHHORHIIHHIHOROI == null
         ? RORCHCRHRCIRHCHROIRCOCCICRHOIR.HHCOOIIIRCCIOHHRHIRHHIRRIHOCIR
         : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.ICOCRCCCHIOICHCHHORHIIHHIHOROI.getStartMark());
   }

   @Override
   public RORCHCRHRCIRHCHROIRCOCCICRHOIR OHHOHOCCCIIORIOHICIHRROCCOCRRR() {
      return this.ICOCRCCCHIOICHCHHORHIIHHIHOROI == null
         ? RORCHCRHRCIRHCHROIRCOCCICRHOIR.HHCOOIIIRCCIOHHRHIRHHIRRIHOCIR
         : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.ICOCRCCCHIOICHCHHORHIIHHIHOROI.getEndMark());
   }

   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(Mark var1) {
      return var1 == null
         ? new RORCHCRHRCIRHCHROIRCOCCICRHOIR(this.RRRRIOCCICOOOOIICCROOCCIHHCIRR.IOIHOIHCOHCCORHHHCROCRIHHRIOCR(), -1L, -1, -1)
         : new RORCHCRHRCIRHCHROIRCOCCICRHOIR(
            this.RRRRIOCCICOOOOIICCROOCCIHHCIRR.IOIHOIHCOHCCORHHHCROCRIHHRIOCR(), (long)var1.getIndex(), var1.getLine() + 1, var1.getColumn() + 1
         );
   }

   @Override
   public CIHCCCICCIHOORHHIIORCHICRIROCI CIORRCRHCOIROOIOICICROIHHICHIO() {
      this.CCCHRIRIHIRRHHIRCCCHCRORIOCOOI = false;
      this.OCORHHRHCICHCHHOOROICRRRHCIORC = null;
      if (this.OIIHOHHRCIHHORHRROHRCIRHROHICO) {
         return null;
      } else {
         while (true) {
            Event var1;
            try {
               var1 = this.OIROOOOCHHIHIIOHCHCIIOOOORORCI.getEvent();
            } catch (YAMLException var6) {
               if (var6 instanceof MarkedYAMLException) {
                  throw com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this, (MarkedYAMLException)var6
                  );
               }

               throw new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this, var6.getMessage(), var6
               );
            }

            if (var1 == null) {
               this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI = null;
               this.OOHCOIRIIIOCICOROCIIICCCHRHCHH = null;
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = null;
            }

            this.ICOCRCCCHIOICHCHHORHIIHHIHOROI = var1;
            if (this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OIIHOHOICHCOCCRHIHHIHRRIRRHRRH()) {
               if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
                  if (!var1.is(Event.ID.Scalar)) {
                     this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI = null;
                     this.OOHCOIRIIIOCICOROCIIICCCHRHCHH = null;
                     if (var1.is(Event.ID.MappingEnd)) {
                        if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OIIHOHOICHCOCCRHIHHIHRRIRRHRRH()) {
                           this.OROIHROHIRIOOOCCICOOOICHRCOCHI(125, ']');
                        }

                        this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.COIHIHRHRIIRHIIIOHORCIOICOCHIH();
                        return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.END_OBJECT;
                     }

                     this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Expected a field name (Scalar value in YAML), got this instead: " + var1);
                  }

                  ScalarEvent var2 = (ScalarEvent)var1;
                  String var3 = var2.getAnchor();
                  boolean var4 = this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT;
                  if (var3 != null || !var4) {
                     this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI = var2.getAnchor();
                  }

                  if (!var4) {
                     this.OOHCOIRIIIOCICOROCIIICCCHRHCHH = var1;
                  }

                  String var5 = var2.getValue();
                  this.HIORRIOIROHCHCOIHIRCRIOHHIIIOI = var5;
                  this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.CHROIRCIRICRRRRCCOCRCORHCHCIHH(var5);
                  return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME;
               }
            } else if (this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OOHOOORCHCRRCIHCOCHCCROROHIICH()) {
               this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IOOIRHCORCRROCCOCCOCRIHHRHHHIH();
            }

            this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI = null;
            this.OOHCOIRIIIOCICOROCIIICCCHRHCHH = var1;
            if (var1.is(Event.ID.Scalar)) {
               CIHCCCICCIHOORHHIIORCHICRIROCI var10 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((ScalarEvent)var1);
               this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = var10;
               return var10;
            }

            if (var1.is(Event.ID.MappingStart)) {
               Mark var9 = var1.getStartMark();
               MappingStartEvent var11 = (MappingStartEvent)var1;
               this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI = var11.getAnchor();
               this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.IIIIOIRHHRIHHOOCRHOOOIRROHHRII(var9.getLine(), var9.getColumn());
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT;
            }

            if (var1.is(Event.ID.MappingEnd)) {
               this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Not expecting END_OBJECT but a value");
            }

            if (var1.is(Event.ID.SequenceStart)) {
               Mark var8 = var1.getStartMark();
               this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI = ((NodeEvent)var1).getAnchor();
               this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OCHCHIHOCCCCOHOCCCOHOIHICOCOCO(var8.getLine(), var8.getColumn());
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY;
            }

            if (var1.is(Event.ID.SequenceEnd)) {
               if (!this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.OOHOOORCHCRRCIHCOCHCCROROHIICH()) {
                  this.OROIHROHIRIOOOCCICOOOICHRCOCHI(93, '}');
               }

               this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH = this.RCRHHOHICIHOCRHRCCIIHHRIRIIRRH.COIHIHRHRIIRHIIIOHORCIOICOCHIH();
               return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.END_ARRAY;
            }

            if (!var1.is(Event.ID.DocumentEnd) && !var1.is(Event.ID.DocumentStart)) {
               if (var1.is(Event.ID.Alias)) {
                  AliasEvent var7 = (AliasEvent)var1;
                  this.CCCHRIRIHIRRHHIRCCCHCRORIOCOOI = true;
                  this.HIOHOOCHORIOOOOHOCCRROHROCORHC = var7.getAnchor();
                  this.OIIRIHHCHOORCRCICICORCHHOHRROO = null;
                  return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
               }

               if (var1.is(Event.ID.StreamEnd)) {
                  this.close();
                  return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH = null;
               }
            }
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI RHCIRCIHHHIORORHORCHCOIHCRHRHR(ScalarEvent var1) {
      String var2 = var1.getValue();
      this.HIOHOOCHORIOOOOHOCCRROHROCORHC = var2;
      this.OIIRIHHCHOORCRCICICORCHHOHRROO = null;
      if (!this.IHHOIRHHICIHRICCICIRHORCROIOIC && var2.isEmpty()) {
         return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
      } else {
         String var3 = var1.getTag();
         int var4 = var2.length();
         if (var3 != null && !var3.equals("!")) {
            if (var3.startsWith("tag:yaml.org,2002:")) {
               var3 = var3.substring("tag:yaml.org,2002:".length());
               if (var3.contains(",")) {
                  String[] var9 = var3.split(",");
                  var3 = var9.length == 0 ? "" : var9[0];
               }
            }

            if ("binary".equals(var3)) {
               var2 = var2.trim();

               try {
                  this.OCORHHRHCICHCHHOOROICRRRHCIORC = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCCHOIICOOROICROIRHROHRHCCORCI
                     .decode(var2);
               } catch (IllegalArgumentException var7) {
                  this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO(var7.getMessage());
               }

               return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_EMBEDDED_OBJECT;
            }

            if ("bool".equals(var3)) {
               Boolean var10 = this.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(var2, var4);
               if (var10 != null) {
                  return var10 ? CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE : CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE;
               }
            } else if (var4 > 0) {
               if ("int".equals(var3)) {
                  return this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var2, var4);
               }

               if ("float".equals(var3)) {
                  this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 0;
                  return this.IHIOCCCCOCOHHOOIOCICIHROCROIOH(var2);
               }

               if ("null".equals(var3)) {
                  return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL;
               }
            }
         } else {
            Tag var5 = this.HHRHHHCORRRIRIHHCCOCIROHIHOHCH.resolve(NodeId.scalar, var2, var1.getImplicit().canOmitTagInPlainScalar());
            if (var5 == Tag.STR) {
               return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
            }

            if (var5 == Tag.INT) {
               return this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var2, var4);
            }

            if (var5 == Tag.FLOAT) {
               this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 0;
               return this.IHIOCCCCOCOHHOOIOCICIHROCROIOH(var2);
            }

            if (var5 != Tag.BOOL) {
               if (var5 == Tag.NULL) {
                  return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL;
               }

               return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
            }

            Boolean var6 = this.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(var2, var4);
            if (var6 != null) {
               return var6 ? CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE : CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE;
            }
         }

         return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
      }
   }

   protected Boolean HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(String var1, int var2) {
      if (this.ORHIICHHOORORCHROCCICIIICCRHHI(OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PARSE_BOOLEAN_LIKE_WORDS_AS_STRINGS)) {
         if ("true".equalsIgnoreCase(var1)) {
            return Boolean.TRUE;
         }

         if ("false".equalsIgnoreCase(var1)) {
            return Boolean.FALSE;
         }
      } else {
         switch (var2) {
            case 1:
               switch (var1.charAt(0)) {
                  case 'N':
                  case 'n':
                     return Boolean.FALSE;
                  case 'Y':
                  case 'y':
                     return Boolean.TRUE;
                  default:
                     return null;
               }
            case 2:
               if ("no".equalsIgnoreCase(var1)) {
                  return Boolean.FALSE;
               }

               if ("on".equalsIgnoreCase(var1)) {
                  return Boolean.TRUE;
               }
               break;
            case 3:
               if ("yes".equalsIgnoreCase(var1)) {
                  return Boolean.TRUE;
               }

               if ("off".equalsIgnoreCase(var1)) {
                  return Boolean.FALSE;
               }
               break;
            case 4:
               if ("true".equalsIgnoreCase(var1)) {
                  return Boolean.TRUE;
               }
               break;
            case 5:
               if ("false".equalsIgnoreCase(var1)) {
                  return Boolean.FALSE;
               }
         }
      }

      return null;
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ICIRHCHCHORORCROCRHROHHCHHOCHR(String var1, int var2) {
      char var4 = var1.charAt(0);
      int var3;
      if (var4 == '-') {
         this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO = true;
         var3 = 1;
      } else if (var4 == '+') {
         this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO = false;
         if (var2 == 1) {
            return null;
         }

         var3 = 1;
      } else {
         this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO = false;
         var3 = 0;
      }

      if (var2 == var3) {
         return null;
      } else if (var1.charAt(var3) == '0') {
         if (++var3 == var2) {
            this.IIOHCHHHICORRHOHOOHICIRCORCROH = 0;
            this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
            return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
         } else {
            var4 = var1.charAt(var3);
            switch (var4) {
               case '0':
               case '1':
               case '2':
               case '3':
               case '4':
               case '5':
               case '6':
               case '7':
               case '8':
               case '9':
               case '_':
                  return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var3, var2, this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO);
               case 'B':
               case 'b':
                  return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var3 + 1, var2, this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO);
               case 'X':
               case 'x':
                  return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, var3 + 1, var2, this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO);
               default:
                  return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
            }
         }
      } else {
         boolean var5 = false;

         do {
            char var6 = var1.charAt(var3);
            if (var6 > '9' || var6 < '0') {
               if (var6 != '_') {
                  return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING;
               }

               var5 = true;
            }
         } while (++var3 != var2);

         this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 0;
         if (var5) {
            return this.ORHHOHHRCORCICOHORRCRROOICCHCR(var1);
         } else {
            this.OIIRIHHCHOORCRCICICORCHHOHRROO = this.HIOHOOCHORIOOOOHOCCRROHROCORHC;
            return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
         }
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI ORHIICHHOORORCHROCCICIIICCRHHI(String var1, int var2, int var3, boolean var4) {
      String var5 = this.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1, var2, var3);
      int var6 = var5.length();
      if (var6 <= 31) {
         int var7 = this.HCCOOCCICRRRICHIIIRRCOROCORIHR(var5, 2);
         if (var4) {
            var7 = -var7;
         }

         this.IIOHCHHHICORRHOHOOHICIRCORCROH = var7;
         this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
         return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
      } else {
         return var6 <= 63
            ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OHRHORRHHRICOCIHCHORICOCRHRCCO(var5, 2), var4, var6 == 32)
            : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(var5, 2), var4);
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1, int var2, int var3, boolean var4) {
      String var5 = this.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1, var2, var3);
      int var6 = var5.length();
      if (var6 <= 10) {
         int var7 = this.HCCOOCCICRRRICHIIIRRCOROCORIHR(var5, 8);
         if (var4) {
            var7 = -var7;
         }

         this.IIOHCHHHICORRHOHOOHICIRCORCROH = var7;
         this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
         return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
      } else {
         return var6 <= 21
            ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OHRHORRHHRICOCIHCHORICOCRHRCCO(var5, 8), var4, false)
            : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(var5, 8), var4);
      }
   }

   protected CIHCCCICCIHOORHHIIORCHICRIROCI CCCRIROROCORHRRIIOCIOHRCROIOHH(String var1, int var2, int var3, boolean var4) {
      String var5 = this.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1, var2, var3);
      int var6 = var5.length();
      if (var6 <= 7) {
         int var7 = this.HCCOOCCICRRRICHIIIRRCOROCORIHR(var5, 16);
         if (var4) {
            var7 = -var7;
         }

         this.IIOHCHHHICORRHOHOOHICIRCORCROH = var7;
         this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
         return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
      } else {
         return var6 <= 15
            ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OHRHORRHHRICOCIHCHORICOCRHRCCO(var5, 16), var4, var6 == 8)
            : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(var5, 16), var4);
      }
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var1, boolean var3, boolean var4) {
      long var5;
      if (var3) {
         var5 = -var1;
         if (var4 && var5 >= -2147483648L) {
            this.IIOHCHHHICORRHOHOOHICIRCORCROH = (int)var5;
            this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
            return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
         }
      } else {
         if (var4 && var1 < 2147483647L) {
            this.IIOHCHHHICORRHOHOOHICIRCORCROH = (int)var1;
            this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
            return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
         }

         var5 = var1;
      }

      this.ORHCROIRIIRRICROOIHRORIOHOORHC = var5;
      this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 2;
      return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI RHCIRCIHHHIORORHORCHCOIHCRHRHR(BigInteger var1, boolean var2) {
      if (var2) {
         this.OHHHORRIRRHHHIOOCOCIOOCROCCIOR = var1.negate();
      } else {
         this.OHHHORRIRRHHHIOOCOCIOOCROCCIOR = var1;
      }

      this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 4;
      return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
   }

   private int HCCOOCCICRRRICHIIIRRCOROCORIHR(String var1, int var2) {
      try {
         return Integer.parseInt(var1, var2);
      } catch (NumberFormatException var4) {
         return this.<Integer>RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var4);
      }
   }

   private long OHRHORRHHRICOCIHCHORICOCRHRCCO(String var1, int var2) {
      try {
         return Long.parseLong(var1, var2);
      } catch (NumberFormatException var4) {
         return this.<Long>RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var4);
      }
   }

   private BigInteger IIORCRCOIOOCCOHHOOIHOOOROOCHRH(String var1, int var2) {
      this.ICOOICHIORRHHHRIRIRHHIHROCIICO().HIOIIOOHHRIOHRRIOHORHOHCIORHCI(var1.length());

      try {
         return var2 == 10
            ? IHCOHCICCORIIRCIRIORIICICHOIRC.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(
               var1, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER)
            )
            : IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var1, var2, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER)
            );
      } catch (NumberFormatException var4) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var4);
      }
   }

   private <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, int var2, Exception var3) {
      this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO(String.format("Invalid base-%d number ('%s'), problem: %s", var2, var1, var3.getMessage()));
      return null;
   }

   @Override
   public boolean ROOROOCIHIIHRICHOOHCCROOHIHIHC() {
      return false;
   }

   @Override
   public String getText() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING) {
         return this.HIOHOOCHORIOOOOHOCCRROHROCORHC;
      } else if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME) {
         return this.HIORRIOIROHCHCOIHIRCRIOHHIIIOI;
      } else if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != null) {
         return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH.isScalarValue() ? this.HIOHOOCHORIOOOOHOCCRROHROCORHC : this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH.asString();
      } else {
         return null;
      }
   }

   @Override
   public String RHROCHHCRIIOHCOIOICHICOIHOIHOO() {
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.FIELD_NAME
         ? this.HIORRIOIROHCHCOIHIRCRIOHHIIIOI
         : super.RHROCHHCRIIOHCOIOICHICOIHOIHOO();
   }

   @Override
   public char[] CHHRORCRORICCIIRCCCIIRIRHOOOHC() {
      String var1 = this.getText();
      return var1 == null ? null : var1.toCharArray();
   }

   @Override
   public int IICHIHOHRCIRRORHOOOCCCHORIHHCO() {
      String var1 = this.getText();
      return var1 == null ? 0 : var1.length();
   }

   @Override
   public int RHCCHHCOCCCIIHOICOCHHCOIOOHHHC() {
      return 0;
   }

   @Override
   public int CIHOHRHCCIIHROIICOIICCHCHRHHOH(Writer var1) {
      String var2 = this.getText();
      if (var2 == null) {
         return 0;
      } else {
         var1.write(var2);
         return var2.length();
      }
   }

   @Override
   public Object CCHIIOHHIIHRIOIIHRRCOCOROHIHRH() {
      return this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_EMBEDDED_OBJECT ? this.OCORHHRHCICHCHHOOROICRRRHCIORC : null;
   }

   @Override
   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, OutputStream var2
   ) {
      byte[] var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      var2.write(var3);
      return var3.length;
   }

   @Override
   public Object HIOCRCICRIRCORICIICIHHCROHORHI() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT) {
         return this.OIIRIHHCHOORCRCICICORCHHOHRROO.length() <= 18 ? this.HIIRCOORCOIOORCHRRIRIOCHCORHCH() : this.OIIRIHHCHOORCRCICICORCHHOHRROO;
      } else {
         if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH != CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT) {
            this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Current token (" + this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH + ") not numeric, can not use numeric value accessors");
         }

         if ((this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 16) != 0) {
            return this.IHHHRCRHHCRORHRCOROHICIHOCHICO();
         } else if ((this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 8) != 0) {
            return this.CCCCCRHOCOHCRHCCOCIICOHRRIORIH();
         } else {
            return (this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 32) != 0 ? this.RRIIICCIOOHOHHCCRRHROIOICCHHCI() : this.OIIRIHHCHOORCRCICICORCHHOHRROO;
         }
      }
   }

   @Override
   protected void RCHIIOOOCOHICRROHHOCHORIHOIIIH(int var1) {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT) {
         int var2 = this.OIIRIHHCHOORCRCICICORCHHOHRROO.length();
         if (this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO) {
            var2--;
         }

         if (var2 <= 9) {
            this.IIOHCHHHICORRHOHOOHICIRCORCROH = Integer.parseInt(this.OIIRIHHCHOORCRCICICORCHHOHRROO);
            this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
            return;
         }

         if (var2 <= 18) {
            long var8 = Long.parseLong(this.OIIRIHHCHOORCRCICICORCHHOHRROO);
            if (var2 == 10) {
               if (this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO) {
                  if (var8 >= -2147483648L) {
                     this.IIOHCHHHICORRHOHOOHICIRCORCROH = (int)var8;
                     this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
                     return;
                  }
               } else if (var8 <= 2147483647L) {
                  this.IIOHCHHHICORRHOHOOHICIRCORCROH = (int)var8;
                  this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
                  return;
               }
            }

            this.ORHCROIRIIRRICROOIHRORIOHOORHC = var8;
            this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 2;
            return;
         }

         String var3 = this.OIIRIHHCHOORCRCICICORCHHOHRROO;

         try {
            this.ICOOICHIORRHHHRIRIRHHIHROCIICO().HIOIIOOHHRIOHRRIOHORHOHCIORHCI(var3.length());
            BigInteger var4 = IHCOHCICCORIIRCIRIORIICICHOIRC.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(
               var3, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER)
            );
            if (var2 == 19 && var4.bitLength() <= 63) {
               this.ORHCROIRIIRRICROOIHRORIOHOORHC = var4.longValue();
               this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 2;
               return;
            }

            this.OHHHORRIRRHHHIOOCOCIOOCROCCIOR = var4;
            this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 4;
            return;
         } catch (NumberFormatException var6) {
            this.ORHIICHHOORORCHROCCICIIICCRHHI("Malformed numeric value '" + this.HIOHOOCHORIOOOOHOCCRROHROCORHC + "'", var6);
         }
      }

      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT) {
         String var7 = this.OIIRIHHCHOORCRCICICORCHHOHRROO;

         try {
            if (var1 == 16) {
               this.ICOOICHIORRHHHRIRIRHHIHROCIICO().RRCHOCOCIROHRIRIRHCRROCRCHIORC(var7.length());
               this.HOCCICOORIRCHICOIICRCCCHCOCIOI = IHCOHCICCORIIRCIRIORIICICHOIRC.CIRCCRICOROCCHOHRHCRRHOIIICIOH(
                  var7, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER)
               );
               this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 16;
            } else {
               this.ICOOICHIORRHHHRIRIRHHIHROCIICO().RRCHOCOCIROHRIRIRHCRROCRCHIORC(var7.length());
               this.HCOIIIHICCCRCIIRCCIHOHIHIHHOOI = IHCOHCICCORIIRCIRIORIICICHOIRC.IHHIHHCRHRRICOORHOOHRIHRHICRRH(
                  var7, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_DOUBLE_PARSER)
               );
               this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 8;
            }
         } catch (NumberFormatException var5) {
            this.ORHIICHHOORORCHROCCICIIICCRHHI("Malformed numeric value '" + this.HIOHOOCHORIOOOOHOCCRROHROCORHC + "'", var5);
         }
      } else {
         this.ROCOOIHHOOOROIIIRCCIOHHIOORIRO("Current token (" + this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH + ") not numeric, can not use numeric value accessors");
      }
   }

   @Override
   protected int RRRIRROIIOIIICHIOHOHRIRRHOORCR() {
      if (this.IHRCRRIHOOCOHHRCIOIOHCHCRCICIH == CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT) {
         int var1 = this.OIIRIHHCHOORCRCICICORCHHOHRROO.length();
         if (this.OIIRIOHCHRORCCHRHHRCIOCRHHCROO) {
            var1--;
         }

         if (var1 <= 9) {
            this.IIOOIIROCIIHCRCIICOCIIHORCOCCO = 1;
            return this.IIOHCHHHICORRHOHOOHICIRCORCROH = Integer.parseInt(this.OIIRIHHCHOORCRCICICORCHHOHRROO);
         }
      }

      this.RCHIIOOOCOHICRROHHOCHORIHOIIIH(1);
      if ((this.IIOOIIROCIIHCRCIICOCIIHORCOCCO & 1) == 0) {
         this.ORHHOIIOROOCOHCCHORROIOOHHCHIR();
      }

      return this.IIOHCHHHICORRHOHOOHICIRCORCROH;
   }

   public String COHHOCOCOCROICOIIICCHROIICCHRR() {
      return this.CIICRRHHHIOOHCHIHIRRICHHOOIRHI;
   }

   public String CRHCROHOIRCHHHIHIRIHICCCIIIOII() {
      String var1;
      if (this.OOHCOIRIIIOCICOROCIIICCCHRHCHH instanceof CollectionStartEvent) {
         var1 = ((CollectionStartEvent)this.OOHCOIRIIIOCICOROCIIICCCHRHCHH).getTag();
      } else {
         if (!(this.OOHCOIRIIIOCICOROCIIICCCHRHCHH instanceof ScalarEvent)) {
            return null;
         }

         var1 = ((ScalarEvent)this.OOHCOIRIIIOCICOROCIIICCCHRHCHH).getTag();
      }

      if (var1 == null) {
         return null;
      } else {
         while (var1.startsWith("!")) {
            var1 = var1.substring(1);
         }

         return var1;
      }
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI ORHHOHHRCORCICOHORRCRROOICCHCR(String var1) {
      int var2 = var1.length();
      StringBuilder var3 = new StringBuilder(var2);

      for (int var4 = var1.charAt(0) == '+' ? 1 : 0; var4 < var2; var4++) {
         char var5 = var1.charAt(var4);
         if (var5 != '_') {
            var3.append(var5);
         }
      }

      this.OIIRIHHCHOORCRCICICORCHHOHRROO = var3.toString();
      return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
   }

   private String OHOICORIHCIHIRCCHHCIRHIIICOOIH(String var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder(var3);

      while (var2 < var3) {
         char var5 = var1.charAt(var2);
         if (var5 != '_') {
            var4.append(var5);
         }

         var2++;
      }

      return var4.length() == var3 ? var1 : var4.toString();
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI IHIOCCCCOCOHHOOIOCICIHROCROIOH(String var1) {
      int var2 = var1.length();
      int var3 = var1.indexOf(95);
      if (var3 >= 0 && var2 != 0) {
         StringBuilder var4 = new StringBuilder(var2);

         for (int var5 = var1.charAt(0) == '+' ? 1 : 0; var5 < var2; var5++) {
            char var6 = var1.charAt(var5);
            if (var6 != '_') {
               var4.append(var6);
            }
         }

         this.OIIRIHHCHOORCRCICICORCHHOHRROO = var4.toString();
         return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT;
      } else {
         this.OIIRIHHCHOORCRCICICORCHHOHRROO = var1;
         return CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT;
      }
   }

   public static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR
      implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI {
      EMPTY_STRING_AS_NULL(true),
      PARSE_BOOLEAN_LIKE_WORDS_AS_STRINGS(false);

      final boolean _defaultState;
      final int _mask;

      public static int collectDefaults() {
         int var0 = 0;

         for (OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 : values()) {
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

      @Override
      public boolean enabledByDefault() {
         return this._defaultState;
      }

      @Override
      public boolean enabledIn(int var1) {
         return (var1 & this._mask) != 0;
      }

      @Override
      public int getMask() {
         return this._mask;
      }
   }
}
