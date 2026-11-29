package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import java.io.StringReader;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

public abstract class ORHIICHHOORORCHROCCICIIICCRHHI<T> extends CIORRIHHOHCOOOHRIIRORCORIIOIRH<T> {
   private static final long RHCHIOIOCIORCORHRIRCRROORIOCOI = 1L;
   private static final DocumentBuilderFactory HHIHHCRCRCHIIRRHIOROOOIHIORHCR;

   protected ORHIICHHOORORCHROCCICIIICCRHHI(Class<T> var1) {
      super(var1);
   }

   @Override
   public abstract T OROIHROHIRIOOOCCICOOOICHRCOCHI(
      String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   );

   protected final Document OOOIRRCHCHCCCCCROCCIHRCIRHHCOI(String var1) {
      try {
         return this.HRIHCCCRRICCHIIIRHOHRIHHROCOOR().parse(new InputSource(new StringReader(var1)));
      } catch (Exception var3) {
         throw new IllegalArgumentException("Failed to parse JSON String as XML: " + var3.getMessage(), var3);
      }
   }

   protected DocumentBuilder HRIHCCCRRICCHIIIRHOHRIHHROCOOR() {
      return HHIHHCRCRCHIIRRHIOROOOIHIORHCR.newDocumentBuilder();
   }

   static {
      DocumentBuilderFactory var0 = DocumentBuilderFactory.newInstance();
      var0.setNamespaceAware(true);
      var0.setExpandEntityReferences(false);

      try {
         var0.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
      } catch (ParserConfigurationException var4) {
      }

      try {
         var0.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
      } catch (Exception var3) {
      }

      try {
         var0.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
      } catch (Exception var2) {
      }

      HHIHHCRCRCHIIRRHIOROOOIHIORHCR = var0;
   }

   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI
      extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI<Node> {
      private static final long HHHRROROIIHCOCHROICCHHCRHROOHO = 1L;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         super(Node.class);
      }

      public Node CRRCORCHIOCRROCCCHRORCOORCCRCI(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         return this.OOOIRRCHCHCCCCCROCCIHRCIRHHCOI(var1);
      }
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI<Document> {
      private static final long HIOHIIIICORIORIRHICIOHOHIHOCCI = 1L;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         super(Document.class);
      }

      public Document RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         return this.OOOIRRCHCHCCCCCROCCIHRCIRHHCOI(var1);
      }
   }
}
