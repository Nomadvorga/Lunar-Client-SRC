/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import java.io.StringReader;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

public abstract class CRRRHIIOROHIIOHRHHHRHOHIHCROHC<T>
extends RHRIIIOICIOOICOHOIHHIIRORHORIR<T> {
    private static final long CIIHOOOIROOROCCIICICRHCOIOORHH = 1L;
    private static final DocumentBuilderFactory HIHCICHIRHHIIICIIIIHORCCCORCCO;

    protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<T> clazz) {
        super(clazz);
    }

    @Override
    public abstract T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String var1, CRIHCRIRROOHHOHCCHOCIICHHIRRHR var2);

    protected final Document IIIHRORCHHRHCOOHICIICICHRRHHIH(String string) {
        try {
            return this.HOOOCCOOCRCCROIHCCCHOCIHORICOR().parse(new InputSource(new StringReader(string)));
        }
        catch (Exception exception) {
            throw new IllegalArgumentException("Failed to parse JSON String as XML: " + exception.getMessage(), exception);
        }
    }

    protected DocumentBuilder HOOOCCOOCRCCROIHCCCHOCIHORICOR() {
        return HIHCICHIRHHIIICIIIIHORCCCORCCO.newDocumentBuilder();
    }

    static {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setNamespaceAware(true);
        documentBuilderFactory.setExpandEntityReferences(false);
        try {
            documentBuilderFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        }
        catch (ParserConfigurationException parserConfigurationException) {
            // empty catch block
        }
        try {
            documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            documentBuilderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        HIHCICHIRHHIIICIIIIHORCCCORCCO = documentBuilderFactory;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<Document> {
        private static final long HRHRHHRIORROOHHIRIOOCOHIOOCOOC = 1L;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super(Document.class);
        }

        public Document OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.IIIHRORCHHRHCOOHICIICICHRRHHIH(string);
        }

        @Override
        public /* synthetic */ Object OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(string, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<Node> {
        private static final long CRCHIIOCOHOORHORHOCHCHRRHOIICR = 1L;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super(Node.class);
        }

        public Node CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.IIIHRORCHHRHCOOHICIICICHRRHHIH(string);
        }

        @Override
        public /* synthetic */ Object OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(string, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
    }
}

