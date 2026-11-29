/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.io.IOUtils
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public static long lastUpdate;
    public Map<String, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> CRHHHCRORHORHRCCHROCCOCICIHICI = new HashMap<String, ICOIIRIRRICCHHCCHRIHCHIROCOOHO>();
    public Map<String, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> IRIRRRCCOCIOCIHRRICOCOIRHRHIRO = new HashMap<String, ICOIIRIRRICCHHCCHRIHCHIROCOOHO>();
    public File HICIRRCRORRHICRCOICOROIHRCICCC;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(File file) {
        super();
        this.HICIRRCRORRHICRCOICOROIHRCICCC = file;
        this.HICIRRCRORRHICRCOICOROIHRCICCC.mkdirs();
        this.ROOOROHICRROHIRRHHIHCHIIHIHIOC("default_fire");
        this.ROOOROHICRROHIRRHHIHCHIIHIHIOC("default_magic");
        this.ROOOROHICRROHIRRHHIHCHIIHIHIOC("default_rain");
        this.ROOOROHICRROHIRRHHIHCHIIHIHIOC("default_snow");
    }

    public File CHCCCOCOHCIIRIOCRRHCCIIICRHIIR(String string) {
        return new File(this.HICIRRCRORRHICRCOICOROIHRCICCC, string + ".json");
    }

    public boolean ICIIIIROHIOCCRIOHHHOROICCOHHHC(String string) {
        return this.CHCCCOCOHCIIRIOCRRHCCIIICRHIIR(string).isFile();
    }

    public void reload() {
        this.CRHHHCRORHORHRCCHROCCOCICIHICI.clear();
        this.CRHHHCRORHORHRCCHROCCOCICIHICI.putAll(this.IRIRRRCCOCIOCIHRRICOCOIRHRHIRO);
        for (File file : this.HICIRRCRORRHICRCOICOROIHRCICCC.listFiles()) {
            if (!file.isFile() || !file.getName().endsWith(".json")) continue;
            this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(file);
        }
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO ICRIRHHIHHIHROCCIHIHOIRCIIICCO(String string) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = this.OCOIRIOIHHHOOIRICRIOCRORIIOROI(this.CHCCCOCOHCIIRIOCRRHCCIIICRHIIR(string));
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            return iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        }
        return this.OIHOIROHIHIHOCIROHCOICIRCOIRCC(string);
    }

    private void OICHIRCRICRRCCOCCIRIIOCOOHOHCR(File file) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = this.OCOIRIOIHHHOOIRICRIOCRORIIOROI(file);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            String string = file.getName();
            this.CRHHHCRORHORHRCCHROCCOCICIHICI.put(string.substring(0, string.indexOf(".json")), iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
        }
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO OCOIRIOIHHHOOIRICRIOCRORIIOROI(File file) {
        if (!file.exists()) {
            return null;
        }
        try {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RCIIICIRCCIHCHCHROCORHRIOHIRCC(FileUtils.readFileToString((File)file, (Charset)Charset.defaultCharset()));
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private void ROOOROHICRROHIRRHHIHCHIIHIHIOC(String string) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = this.OIHOIROHIHIHOCIROHCOICIRCOIRCC(string);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            this.IRIRRRCCOCIOCIHRRICOCOIRHRHIRO.put(string, iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
        }
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO OIHOIROHIHIHOCIROHCOICIRCOIRCC(String string) {
        try {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RCIIICIRCCIHCHCHROCORHRIOHIRCC(IOUtils.toString((InputStream)this.getClass().getClassLoader().getResourceAsStream("assets/blockbuster/particles/" + string + ".json"), (Charset)Charset.defaultCharset())).ICORCICHICCHCIHCOIIRICOCOHRIIO(true);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        String string2 = com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.jsonToPretty(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iCOIIRIRRICCHHCCHRIHCHIROCOOHO));
        File file = this.CHCCCOCOHCIIRIOCRRHCCIIICRHIIR(string);
        try {
            FileUtils.writeStringToFile((File)file, (String)string2, (Charset)Charset.defaultCharset());
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(file);
        lastUpdate = System.currentTimeMillis();
    }
}

