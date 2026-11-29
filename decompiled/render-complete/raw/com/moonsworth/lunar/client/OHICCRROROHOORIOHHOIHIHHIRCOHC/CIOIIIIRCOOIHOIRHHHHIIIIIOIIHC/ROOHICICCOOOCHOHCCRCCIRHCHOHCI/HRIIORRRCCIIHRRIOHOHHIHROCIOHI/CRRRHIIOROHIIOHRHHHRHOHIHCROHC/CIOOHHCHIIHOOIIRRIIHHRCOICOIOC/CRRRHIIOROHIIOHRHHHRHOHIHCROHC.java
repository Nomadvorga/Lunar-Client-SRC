/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HICCRIOIROCHHOHOIROCICIIIHOROI;
    private final Object RCOCIHIHRHOHCCHCHOICHHOOIOCOHI = new Object();
    private final Set<String> IHRIHHCIIRIHOORIIRHRCHHROHIIIR = new HashSet<String>();
    private final Map<String, Boolean> IOIOIRRCHHIHOIORRCICRIRHOCCCCO = new ConcurrentHashMap<String, Boolean>();
    private volatile boolean HIROIOOHROOORRRRHRIOHIROORICIH = false;
    private volatile boolean HHOORRHIOCHRICRROCIHOHIIICOIIH = false;
    private volatile boolean done = false;
    private final List<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> HCCRIOHHCIIRIRCIHIHHHORCCOCIRC = Collections.synchronizedList(new ArrayList());

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        super();
        this.HICCRIOIROCHHOHOIROCICIIIHOROI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    public void CICCOOIORRIICCIIHCIORORCICHHHR() {
        if (!this.HICCRIOIROCHHOHOIROCICIIIHOROI.ORROCOICCRHHICCCIRRICCHHHRRHIO()) {
            return;
        }
        this.RHCOCOOOICOORCCIIHICRRICIIRRCR();
        this.HCCIOOCRHORRIORIRRCCOCCRRCOOHO();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void RHCOCOOOICOORCCIIHICRRICIIRRCR() {
        Object object = this.RCOCIHIHRHOHCCHCHOICHHOOIOCOHI;
        synchronized (object) {
            if (this.HIROIOOHROOORRRRHRIOHIROORICIH) {
                return;
            }
            try {
                ProcessBuilder processBuilder = new ProcessBuilder(this.HICCRIOIROCHHOHOIROCICIIIHOROI.RIIOIHHCHIOOCHHCHHCORHHOIHIOHO().getAbsolutePath(), "-encoders");
                processBuilder.redirectErrorStream(true);
                Process process = processBuilder.start();
                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));){
                    String string;
                    boolean bl = false;
                    boolean bl2 = false;
                    while ((string = bufferedReader.readLine()) != null) {
                        String[] stringArray;
                        if (!bl) {
                            if (!string.trim().equals("Encoders:")) continue;
                            bl = true;
                            continue;
                        }
                        if (!bl2) {
                            if (!string.trim().startsWith("------")) continue;
                            bl2 = true;
                            continue;
                        }
                        String string2 = string.trim();
                        if (string2.isEmpty() || (stringArray = string2.split("\\s+", 3)).length < 2 || !stringArray[0].startsWith("V")) continue;
                        this.IHRIHHCIIRIHOORIIRHRCHHROHIIIR.add(stringArray[1]);
                    }
                }
                process.waitFor();
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "RewindEncoders");
            }
            finally {
                this.HIROIOOHROOORRRRHRIOHIROORICIH = true;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        Serializable serializable;
        if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isHardware()) {
            return true;
        }
        String string = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getId();
        String string2 = string + ":" + String.join((CharSequence)"|", cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getArguments(1000));
        if (this.IOIOIRRCHHIHOIORRCICRIRHOCCCCO.containsKey(string2) && (serializable = this.IOIOIRRCHHIHOIORRCICRIRHOCCCCO.get(string2)) != null) {
            return (Boolean)serializable;
        }
        serializable = new ArrayList<String>();
        serializable.add(this.HICCRIOIROCHHOHOIROCICIIIHOROI.RIIOIHHCHIOOCHHCHHCORHHOIHIOHO().getAbsolutePath());
        serializable.add("-loglevel");
        serializable.add("error");
        serializable.add("-f");
        serializable.add("lavfi");
        serializable.add("-i");
        serializable.add("testsrc=size=320x240:rate=10:duration=0.2");
        serializable.addAll(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getArguments(1000));
        serializable.add("-f");
        serializable.add("null");
        serializable.add("-");
        Process process = null;
        boolean bl = false;
        StringBuilder stringBuilder = new StringBuilder();
        try {
            ProcessBuilder processBuilder = new ProcessBuilder((List<String>)((Object)serializable));
            process = processBuilder.start();
            try (Object object = new BufferedReader(new InputStreamReader(process.getErrorStream()));){
                String string3;
                while ((string3 = ((BufferedReader)object).readLine()) != null) {
                    stringBuilder.append(string3).append(System.lineSeparator());
                }
            }
            object = process.getInputStream();
            try {
                ((InputStream)object).readAllBytes();
            }
            finally {
                if (object != null) {
                    ((InputStream)object).close();
                }
            }
            if (!process.waitFor(10L, TimeUnit.SECONDS)) {
                process.destroyForcibly();
            } else {
                object = stringBuilder.toString().toLowerCase();
                if (process.exitValue() == 0) {
                    boolean bl2 = ((String)object).contains("driver does not support the required nvenc api version") || ((String)object).contains("cannot create a cuda context") || ((String)object).contains("no nvenc capable devices found") || string.contains("videotoolbox") && (((String)object).contains("error initializing videotoolbox") || ((String)object).contains("failed to create compression session") || ((String)object).contains("-12905")) || string.contains("qsv") && (((String)object).contains("initialize failed") || ((String)object).contains("error creating a mfx session")) || string.contains("amf") && (((String)object).contains("amf function failed") || ((String)object).contains("no amd amf capable device found") || ((String)object).contains("encoder->init() failed"));
                    bl = !bl2;
                }
            }
        }
        catch (Exception exception) {
            if (exception instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "RewindEncoders");
        }
        finally {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
            }
        }
        this.IOIOIRRCHHIHOIORRCICRIRHOCCCCO.put(string2, bl);
        return bl;
    }

    private synchronized void HCCIOOCRHORRIORIRRCCOCCRRCOOHO() {
        if (this.HHOORRHIOCHRICRROCIHOHIIICOIIH) {
            return;
        }
        this.HHOORRHIOCHRICRROCIHOHIIICOIIH = true;
        new Thread(() -> {
            this.HCCRIOHHCIIRIRCIHIHHHORCCOCIRC.clear();
            for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()) {
                if (!this.IHRIHHCIIRIHOORIIRHRCHHROHIIIR.contains(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getId()) || !this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) || cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isMacOS() && !RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isMacos()) continue;
                this.HCCRIOHHCIIRIRCIHIHHHORCCOCIRC.add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
            }
            this.done = true;
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::RCRCOHOHRROORIOOCOCCRICRHCOIIH);
        }, "RewindEncoderProbeThread").start();
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getEncoders()) {
            if (!this.HCCRIOHHCIIRIRCIHIHHHORCCOCIRC.contains(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)) continue;
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
        return null;
    }

    @Generated
    public boolean isDone() {
        return this.done;
    }

    @Generated
    public List<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> OCCHCHCIIICCRCRROCOCHHRRRICRCO() {
        return this.HCCRIOHHCIIRIRCIHIHHHORCCOCIRC;
    }
}

