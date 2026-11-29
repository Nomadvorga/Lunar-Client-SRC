package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IIHCRRRORCCHCOCRHOIHICRHROHRHO;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class RORCHCRHRCIRHCHROIRCOCCICRHOIR implements Serializable {
   private static final long OCICCIOCORRIOIRRRCHCIRHIOHCIRR = 1L;
   private static final String RIHOHRHCRHIROHHIOOOCRCOCCIOCRR = "javax.xml.";
   private static final String RRROOOCHCHIHHCHICCOICIROHOIRHI = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLSerializers";
   private static final String IHHOHHCOORCORCIIOHOOROORICHOOI = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLDeserializers";
   private static final String HOIRIOORCIICCRIIOOHRIIHCICCRHR = "com.moonsworth.lunar.lib.jackson.databind.ext.DOMSerializer";
   private static final String HCHRRHCIIRCHRIHHORRIHOHCOHOOCI = "com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$DocumentDeserializer";
   private static final String RORROIHIIHRCRRHCHRROHIOOOOICHI = "com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$NodeDeserializer";
   private static final Class<?> HHICIHHCHHRHOICIIROHCIICOOOIIH;
   private static final Class<?> OHRIROIHCORHHICOOHOIRCOHCCCICR;
   private static final CCCRIROROCORHRRIIOCIOHRCROIOHH OIOHCIHIRICHCRHIOOIRCICOOOIORR;
   public static final RORCHCRHRCIRHCHROIRCOCCICRHOIR IRHRHCIHRHIIRRCRICRCCHRRRRHOCI;
   private final Map<String, String> CICROCHIORHCHIIHHHCOHOOCICOCIO = new HashMap<>();
   private final Map<String, Object> IHRCOIIRIROCHCCOHOOOHHCHOHIOHO;
   private static final String HRICIRHHHIHICCCHRIHICCRRHOOIHC = "java.sql.Timestamp";
   private static final String IOOOORROCORIOHHRHOOOHCRCHCHRHH = "java.sql.Date";
   private static final String RORROHOIHRIRHIRHCHCIOORIRROOHC = "java.sql.Time";
   private static final String COCHRHIHOORCRIRIRIHHHICOOIRROI = "java.sql.Blob";
   private static final String HHCRHIOCHRHHRIHROHCICHHCROCORR = "javax.sql.rowset.serial.SerialBlob";

   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR() {
      this.CICROCHIORHCHIIHHHCOHOOCICOCIO.put("java.sql.Date", "com.moonsworth.lunar.lib.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer");
      this.CICROCHIORHCHIIHHHCOHOOCICOCIO
         .put("java.sql.Timestamp", "com.moonsworth.lunar.lib.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer");
      this.IHRCOIIRIROCHCCOHOOOHHCHOHIOHO = new HashMap<>();
      this.IHRCOIIRIROCHCCOHOOOHHCHOHIOHO
         .put(
            "java.sql.Timestamp",
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.IORHRHOHOOHIHCIOIHCHICIRRCIRRH
         );
      this.IHRCOIIRIROCHCCOHOOOHHCHOHIOHO.put("java.sql.Date", "com.moonsworth.lunar.lib.jackson.databind.ser.std.SqlDateSerializer");
      this.IHRCOIIRIROCHCCOHOOOHHCHOHIOHO.put("java.sql.Time", "com.moonsworth.lunar.lib.jackson.databind.ser.std.SqlTimeSerializer");
      this.IHRCOIIRIROCHCCOHOOOHHCHOHIOHO.put("java.sql.Blob", "com.moonsworth.lunar.lib.jackson.databind.ext.SqlBlobSerializer");
      this.IHRCOIIRIROCHCCOHOOOHHCHOHIOHO.put("javax.sql.rowset.serial.SerialBlob", "com.moonsworth.lunar.lib.jackson.databind.ext.SqlBlobSerializer");
   }

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> findSerializer(
      IIHCRRRORCCHCOCRHOIHICRHROHRHO var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var3
   ) {
      Class var4 = var2.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
      if (this.IROORICIORORHHCIRCHOCRHIOOCHHR(var4, HHICIHHCHHRHOICIIROHCIICOOOIIH)) {
         return (OHOICORIHCIHIRCCHHCIRHIIICOOIH<?>)this.OROIHROHIRIOOOCCICOOOICHRCOCHI("com.moonsworth.lunar.lib.jackson.databind.ext.DOMSerializer", var2);
      } else {
         if (OIOHCIHIRICHCRHIOOIRCICOOOIORR != null) {
            OHOICORIHCIHIRCCHHCIRHIIICOOIH var5 = OIOHCIHIRICHCRHIOOIRCICOOOIORR.RRIOHIIROHIROCIHCICIIHRORCCRRC(var4);
            if (var5 != null) {
               return var5;
            }
         }

         String var9 = var4.getName();
         Object var6 = this.IHRCOIIRIROCHCCOHOOOHHCHOHIOHO.get(var9);
         if (var6 != null) {
            return var6 instanceof OHOICORIHCIHIRCCHHCIRHIIICOOIH
               ? (OHOICORIHCIHIRCCHHCIRHIIICOOIH)var6
               : (OHOICORIHCIHIRCCHHCIRHIIICOOIH)this.OROIHROHIRIOOOCCICOOOICHRCOCHI((String)var6, var2);
         } else if (!var9.startsWith("javax.xml.") && !this.OCHHHRRCORHOOIICIROCOCIORICCOH(var4, "javax.xml.")) {
            return null;
         } else {
            String var7 = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLSerializers";
            Object var8 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var7, var2);
            return var8 == null ? null : ((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var8).findSerializer(var1, var2, var3);
         }
      }
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR<?> ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var3
   ) {
      Class var4 = var1.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
      if (OIOHCIHIRICHCRHIOOIRCICOOOIORR != null) {
         IROORICIORORHHCIRCHOCRHIOOCHHR var5 = OIOHCIHIRICHCRHIOOIRCICOOOIORR.OCRHIORICCRCHRIRHRRHCRCIRRHOCI(var4);
         if (var5 != null) {
            return var5;
         }
      }

      if (this.IROORICIORORHHCIRCHOCRHIOOCHHR(var4, HHICIHHCHHRHOICIIROHCIICOOOIIH)) {
         return (IROORICIORORHHCIRCHOCRHIOOCHHR<?>)this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$NodeDeserializer", var1
         );
      } else if (this.IROORICIORORHHCIRCHOCRHIOOCHHR(var4, OHRIROIHCORHHICOOHOIRCOHCCCICR)) {
         return (IROORICIORORHHCIRCHOCRHIOOCHHR<?>)this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$DocumentDeserializer", var1
         );
      } else {
         String var9 = var4.getName();
         String var6 = this.CICROCHIORHCHIIHHHCOHOOCICOCIO.get(var9);
         if (var6 != null) {
            return (IROORICIORORHHCIRCHOCRHIOOCHHR<?>)this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6, var1);
         } else if (!var9.startsWith("javax.xml.") && !this.OCHHHRRCORHOOIICIROCOCIORICCOH(var4, "javax.xml.")) {
            return null;
         } else {
            String var7 = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLDeserializers";
            Object var8 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var7, var1);
            return var8 == null ? null : ((CIHCCCICCIHOORHHIIORCHICRIROCI)var8).findBeanDeserializer(var1, var2, var3);
         }
      }
   }

   public boolean ROOCIRHOHIOCIHIHHHORIIHOCIOROH(Class<?> var1) {
      if (this.IROORICIORORHHCIRCHOCRHIOOCHHR(var1, HHICIHHCHHRHOICIIROHCIICOOOIIH)) {
         return true;
      } else if (this.IROORICIORORHHCIRCHOCRHIOOCHHR(var1, OHRIROIHCORHHICOOHOIRCOHCCCICR)) {
         return true;
      } else {
         String var2 = var1.getName();
         return !var2.startsWith("javax.xml.") && !this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1, "javax.xml.")
            ? this.CICROCHIORHCHIIHHHCOHOOCICOCIO.containsKey(var2)
            : true;
      }
   }

   private boolean IROORICIORORHHCIRCHOCRHIOOCHHR(Class<?> var1, Class<?> var2) {
      return var2 != null && var2.isAssignableFrom(var1);
   }

   private Object OROIHROHIRIOOOCCICOOOICHRCOCHI(
      String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      try {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class.forName(var1), var2);
      } catch (Throwable var4) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IICORCHRCRCHRIRHCRRORIIRORCHCC(
            var4
         );
         throw new IllegalStateException(
            "Failed to find class `"
               + var1
               + "` for handling values of type "
               + com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(
                  var2
               )
               + ", problem: ("
               + var4.getClass().getName()
               + ") "
               + var4.getMessage()
         );
      }
   }

   private Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Class<?> var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      try {
         return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1, false
         );
      } catch (Throwable var4) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IICORCHRCRCHRIRHCRRORIIRORCHCC(
            var4
         );
         throw new IllegalStateException(
            "Failed to create instance of `"
               + var1.getName()
               + "` for handling values of type "
               + com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(
                  var2
               )
               + ", problem: ("
               + var4.getClass().getName()
               + ") "
               + var4.getMessage()
         );
      }
   }

   private boolean OCHHHRRCORHOOIICIROCOCIORICCOH(Class<?> var1, String var2) {
      for (Class var3 = var1.getSuperclass(); var3 != null; var3 = var3.getSuperclass()) {
         if (var3 == Object.class) {
            return false;
         }

         if (var3.getName().startsWith(var2)) {
            return true;
         }
      }

      return false;
   }

   static {
      Class<Document> var0 = null;
      Class<Node> var1 = null;

      try {
         var1 = Node.class;
         var0 = Document.class;
      } catch (Throwable var4) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IICORCHRCRCHRIRHCRRORIIRORCHCC(
            var4
         );
      }

      HHICIHHCHHRHOICIIROHCIICOOOIIH = var1;
      OHRIROIHCORHHICOOHOIRCOHCCCICR = var0;
      CCCRIROROCORHRRIIOCIOHRCROIOHH var5 = null;

      try {
         var5 = CCCRIROROCORHRRIIOCIOHRCROIOHH.RRHOHOOIICIIOCHOOIHCRIRCRIHROH();
      } catch (Throwable var3) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IICORCHRCRCHRIRHCRRORIIRORCHCC(
            var3
         );
      }

      OIOHCIHIRICHCRHIOOIRCICOOOIORR = var5;
      IRHRHCIHRHIIRRCRICRCCHRRRRHOCI = new RORCHCRHRCIRHCHROIRCOCCICRHOIR();
   }
}
