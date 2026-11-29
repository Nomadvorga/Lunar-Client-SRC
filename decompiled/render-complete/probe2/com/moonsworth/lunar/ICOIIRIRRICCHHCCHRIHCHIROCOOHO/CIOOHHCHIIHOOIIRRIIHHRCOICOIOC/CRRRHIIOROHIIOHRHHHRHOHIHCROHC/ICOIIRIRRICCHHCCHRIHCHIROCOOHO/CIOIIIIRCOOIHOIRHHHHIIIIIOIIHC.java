/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIHROICRRHCROCIIIOOHIIHICORIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.io.StringWriter;
import java.lang.reflect.Type;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends IHIHROICRRHCROCIIIOOHIIHICORIH<Node> {
    protected final TransformerFactory HCIOCOHRICCIICCIHRRRHIIORCOCOI;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super(Node.class);
        try {
            this.HCIOCOHRICCIICCIHRRRHIIORCOCOI = TransformerFactory.newInstance();
            this.HCIOCOHRICCIICCIHRRRHIIORCOCOI.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HCIOCOHRICCIICCIHRRRHIIORCOCOI, "http://javax.xml.XMLConstants/property/accessExternalDTD", "");
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HCIOCOHRICCIICCIHRRRHIIORCOCOI, "http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
        }
        catch (Exception exception) {
            throw new IllegalStateException("Could not instantiate `TransformerFactory`: " + exception.getMessage(), exception);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Node node, OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        try {
            Transformer transformer = this.HCIOCOHRICCIICCIHRRRHIIORCOCOI.newTransformer();
            transformer.setOutputProperty("omit-xml-declaration", "yes");
            transformer.setOutputProperty("indent", "no");
            StreamResult streamResult = new StreamResult(new StringWriter());
            transformer.transform(new DOMSource(node), streamResult);
            oHICCRROROHOORIOHHOIHIHHIRCOHC.writeString(streamResult.getWriter().toString());
        }
        catch (TransformerConfigurationException transformerConfigurationException) {
            throw new IllegalStateException("Could not create XML Transformer for writing DOM `Node` value: " + transformerConfigurationException.getMessage(), transformerConfigurationException);
        }
        catch (TransformerException transformerException) {
            hHHIHHHCCHIORIOORIHOICHOORCOOR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(transformerException, "DOM `Node` value serialization failed: %s", transformerException.getMessage());
        }
    }

    @Override
    @Deprecated
    public RHRIIIOICIOOICOHOIHHIIRORHORIR getSchema(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, Type type) {
        return this.createSchemaNode("string", true);
    }

    @Override
    public void acceptJsonFormatVisitor(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CROHIIIHCIROOIIIRHORHOIIHOICHO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TransformerFactory transformerFactory, String string, Object object) {
        try {
            transformerFactory.setAttribute(string, object);
        }
        catch (Exception exception) {
            System.err.println("[DOMSerializer] Failed to set TransformerFactory attribute: " + string);
        }
    }

    @Override
    public /* synthetic */ void serialize(Object object, OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Node)object, oHICCRROROHOORIOHHOIHIHHIRCOHC, hHHIHHHCCHIORIOORIHOICHOORCOOR);
    }
}

