package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI;
import java.io.StringWriter;
import java.lang.reflect.Type;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends HIRHRIOROIICIHRHHHOOHOIOICCCOI<Node> {
   protected final TransformerFactory OICHIHCRCHIRICROIIOCICHRHCOIII;

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      super(Node.class);

      try {
         this.OICHIHCRCHIRICROIIOCICHRHCOIII = TransformerFactory.newInstance();
         this.OICHIHCRCHIRICROIIOCICHRHCOIII.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OICHIHCRCHIRICROIIOCICHRHCOIII, "http://javax.xml.XMLConstants/property/accessExternalDTD", "");
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OICHIHCRCHIRICROIIOCICHRHCOIII, "http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
      } catch (Exception var2) {
         throw new IllegalStateException("Could not instantiate `TransformerFactory`: " + var2.getMessage(), var2);
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Node var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      try {
         Transformer var4 = this.OICHIHCRCHIRICROIIOCICHRHCOIII.newTransformer();
         var4.setOutputProperty("omit-xml-declaration", "yes");
         var4.setOutputProperty("indent", "no");
         StreamResult var5 = new StreamResult(new StringWriter());
         var4.transform(new DOMSource(var1), var5);
         var2.writeString(var5.getWriter().toString());
      } catch (TransformerConfigurationException var6) {
         throw new IllegalStateException("Could not create XML Transformer for writing DOM `Node` value: " + var6.getMessage(), var6);
      } catch (TransformerException var7) {
         var3.OROIHROHIRIOOOCCICOOOICHRCOCHI(var7, "DOM `Node` value serialization failed: %s", var7.getMessage());
      }
   }

   @Deprecated
   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH getSchema(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Type var2) {
      return this.createSchemaNode("string", true);
   }

   @Override
   public void acceptJsonFormatVisitor(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      if (var1 != null) {
         var1.RRIICOOICHCROIHHHOHROHOIOROORH(var2);
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(TransformerFactory var0, String var1, Object var2) {
      try {
         var0.setAttribute(var1, var2);
      } catch (Exception var4) {
         System.err.println("[DOMSerializer] Failed to set TransformerFactory attribute: " + var1);
      }
   }
}
