/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
implements Serializable {
    private static final long RHORRHOICCCOOHIHOICROOCOHIHHIH = 1L;
    private static final String ICCICHOHRIICHRRCHOOCHRCOIORICH = "javax.xml.";
    private static final String RHIHRIHORCHOOICOCCOCIICRHCHRII = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLSerializers";
    private static final String HIICIOCHROIOIRRORROHROOORIHCOI = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLDeserializers";
    private static final String RIHORIHHOHIIHHHOHHHRRCOIORCHRC = "com.moonsworth.lunar.lib.jackson.databind.ext.DOMSerializer";
    private static final String ROCOHCHIOROOCIIOCORHHIIHHIOCII = "com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$DocumentDeserializer";
    private static final String OOOCICORIRCOHCRROIRRHRRIIHRRCR = "com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$NodeDeserializer";
    private static final Class<?> IROHIOOROHCRHIROCOCHRIICOROOHR;
    private static final Class<?> OIOCRRRHHRHCIIIOICIRIRHIHCOHCO;
    private static final ICOIIRIRRICCHHCCHRIHCHIROCOOHO ICHHRICHCOIRHHROCIOIROOHHOCCIH;
    public static final OCOCOCCRHCHOHCCHOROCHRHOIIIIRR HRHRRROHIRIIIOCHIHROCIIHIIORII;
    private final Map<String, String> OHCRIRHIRCHOIOHORCCCHHRHCCOICH = new HashMap<String, String>();
    private final Map<String, Object> CRHRCICHRIRORRRIHOOICRIOIIIRCC;
    private static final String HHOCIOHHIIHCHCHHIIOHHORCIOOCHC = "java.sql.Timestamp";
    private static final String IRCIICOHIOORICORCCRCHROCHIIIIO = "java.sql.Date";
    private static final String RHRIIHIHCHOHRRCOHHCHOOOCHORIRC = "java.sql.Time";
    private static final String HOHIOHOHHCRIORICRHRHCRCCHRIIHI = "java.sql.Blob";
    private static final String OCHIOHOHOIICRHOCCCHHRHHCRHROOO = "javax.sql.rowset.serial.SerialBlob";

    protected OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
        this.OHCRIRHIRCHOIOHORCCCHHRHCCOICH.put("java.sql.Date", "com.moonsworth.lunar.lib.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer");
        this.OHCRIRHIRCHOIOHORCCCHHRHCCOICH.put("java.sql.Timestamp", "com.moonsworth.lunar.lib.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer");
        this.CRHRCICHRIRORRRIHOOICRIOIIIRCC = new HashMap<String, Object>();
        this.CRHRCICHRIRORRRIHOOICRIOIIIRCC.put("java.sql.Timestamp", com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.IICIICRORRRROHCOHIIHIRCOIIIRRO);
        this.CRHRCICHRIRORRRIHOOICRIOIIIRCC.put("java.sql.Date", "com.moonsworth.lunar.lib.jackson.databind.ser.std.SqlDateSerializer");
        this.CRHRCICHRIRORRRIHOOICRIOIIIRCC.put("java.sql.Time", "com.moonsworth.lunar.lib.jackson.databind.ser.std.SqlTimeSerializer");
        this.CRHRCICHRIRORRRIHOOICRIOIIIRCC.put("java.sql.Blob", "com.moonsworth.lunar.lib.jackson.databind.ext.SqlBlobSerializer");
        this.CRHRCICHRIRORRRIHOOICRIOIIIRCC.put("javax.sql.rowset.serial.SerialBlob", "com.moonsworth.lunar.lib.jackson.databind.ext.SqlBlobSerializer");
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC<?> findSerializer(COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        Object object;
        Class<?> clazz = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR();
        if (this.RHRIIIOICIOOICOHOIHHIIRORHORIR(clazz, IROHIOOROHCRHIROCOCHRIICOROOHR)) {
            return (CRHICOOOCRHRIIHHOHHCRHICHIHROC)this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("com.moonsworth.lunar.lib.jackson.databind.ext.DOMSerializer", hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        if (ICHHRICHCOIRHHROCIOIROOHHOCCIH != null && (object = ICHHRICHCOIRHHROCIOIROOHHOCCIH.CIHCOHCHICIIRHIHRCCIRORRIOOHHO(clazz)) != null) {
            return object;
        }
        object = clazz.getName();
        Object object2 = this.CRHRCICHRIRORRRIHOOICRIOIIIRCC.get(object);
        if (object2 != null) {
            if (object2 instanceof CRHICOOOCRHRIIHHOHHCRHICHIHROC) {
                return (CRHICOOOCRHRIIHHOHHCRHICHIHROC)object2;
            }
            return (CRHICOOOCRHRIIHHOHHCRHICHIHROC)this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((String)object2, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        if (!((String)object).startsWith("javax.xml.") && !this.RRHICHRIRRRCORIIIOICHIOIROCCRO(clazz, "javax.xml.")) {
            return null;
        }
        String string = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLSerializers";
        Object object3 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        if (object3 == null) {
            return null;
        }
        return ((IHRRIHORRHOCOIOROOCIHROHHCOIRH)object3).findSerializer(cOCICIOHOOIIHHHIRCHORHIIHOHRIR, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
    }

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR<?> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        Object object;
        Class<?> clazz = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR();
        if (ICHHRICHCOIRHHROCIOIROOHHOCCIH != null && (object = ICHHRICHCOIRHHROCIOIROOHHOCCIH.HIRIRRCOOOORIICRCCCRCRRCIRCRHO(clazz)) != null) {
            return object;
        }
        if (this.RHRIIIOICIOOICOHOIHHIIRORHORIR(clazz, IROHIOOROHCRHIROCOCHRIICOROOHR)) {
            return (ROHRORIOICHORHHHCRCIIRRHCCCOIR)this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$NodeDeserializer", hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        if (this.RHRIIIOICIOOICOHOIHHIIRORHORIR(clazz, OIOCRRRHHRHCIIIOICIRIRHIHCOHCO)) {
            return (ROHRORIOICHORHHHCRCIIRRHCCCOIR)this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("com.moonsworth.lunar.lib.jackson.databind.ext.DOMDeserializer$DocumentDeserializer", hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        object = clazz.getName();
        String string = this.OHCRIRHIRCHOIOHORCCCHHRHCCOICH.get(object);
        if (string != null) {
            return (ROHRORIOICHORHHHCRCIIRRHCCCOIR)this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        if (!((String)object).startsWith("javax.xml.") && !this.RRHICHRIRRRCORIIIOICHIOIROCCRO(clazz, "javax.xml.")) {
            return null;
        }
        String string2 = "com.moonsworth.lunar.lib.jackson.databind.ext.CoreXMLDeserializers";
        Object object2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string2, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        if (object2 == null) {
            return null;
        }
        return ((COIRICIRIIORIRCORHOHICHOHHHRHO)object2).findBeanDeserializer(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, oOOIOHCCCRHHIIRHHIORRIOIRORICO, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
    }

    public boolean RRCOHHOROHOIOHORRROIHCOCRRHROR(Class<?> clazz) {
        if (this.RHRIIIOICIOOICOHOIHHIIRORHORIR(clazz, IROHIOOROHCRHIROCOCHRIICOROOHR)) {
            return true;
        }
        if (this.RHRIIIOICIOOICOHOIHHIIRORHORIR(clazz, OIOCRRRHHRHCIIIOICIRIRHIHCOHCO)) {
            return true;
        }
        String string = clazz.getName();
        if (string.startsWith("javax.xml.") || this.RRHICHRIRRRCORIIIOICHIOIROCCRO(clazz, "javax.xml.")) {
            return true;
        }
        return this.OHCRIRHIRCHOIOHORCCCHHRHCCOICH.containsKey(string);
    }

    private boolean RHRIIIOICIOOICOHOIHHIIRORHORIR(Class<?> clazz, Class<?> clazz2) {
        return clazz2 != null && clazz2.isAssignableFrom(clazz);
    }

    private Object OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        try {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class.forName(string), hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        catch (Throwable throwable) {
            com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(throwable);
            throw new IllegalStateException("Failed to find class `" + string + "` for handling values of type " + CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RRHIROCICOCCHRIIOHHIIIOIHIRRHC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) + ", problem: (" + throwable.getClass().getName() + ") " + throwable.getMessage());
        }
    }

    private Object CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        try {
            return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, false);
        }
        catch (Throwable throwable) {
            com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(throwable);
            throw new IllegalStateException("Failed to create instance of `" + clazz.getName() + "` for handling values of type " + CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RRHIROCICOCCHRIIOHHIIIOIHIRRHC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) + ", problem: (" + throwable.getClass().getName() + ") " + throwable.getMessage());
        }
    }

    private boolean RRHICHRIRRRCORIIIOICHIOIROCCRO(Class<?> clazz, String string) {
        for (Class<?> clazz2 = clazz.getSuperclass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            if (clazz2 == Object.class) {
                return false;
            }
            if (!clazz2.getName().startsWith(string)) continue;
            return true;
        }
        return false;
    }

    static {
        Object object = null;
        Class<Node> clazz = null;
        try {
            clazz = Node.class;
            object = Document.class;
        }
        catch (Throwable throwable) {
            com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(throwable);
        }
        IROHIOOROHCRHIROCOCHRIICOROOHR = clazz;
        OIOCRRRHHRHCIIIOICIRIRHIHCOHCO = object;
        object = null;
        try {
            object = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RROICCOOCROIOROIRRHCCROOOHIIRC();
        }
        catch (Throwable throwable) {
            com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(throwable);
        }
        ICHHRICHCOIRHHROCIOIROOHHOCCIH = object;
        HRHRRROHIRIIIOCHIHROCIIHIIORII = new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR();
    }
}

