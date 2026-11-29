/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.opus.Opus
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.util.opus.Opus;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    static final private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIRCHOHICHHICCCOIIHIOCOOCICCIH = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MONO16;
    static final private int IIIOICIOIHRHORRICRHOIIRHHCIORI = 48000;
    private Process COOOCIIIOIROCROHIIIIHOOCOIROCH;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.IRRRHCCICRHCRIOOCIRHRIHHORHORI(HIRCHOHICHHICCCOIIHIOCOOCICCIH.getChannels());
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.OCRRHOIHRICOCOOCCCCRCRRORRRIRR(48000);
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.setFrameSize((int)((double)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrequency() * 0.02));
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.OOIRHICIRHHHCOIRRRHIRCHCIOCOII(HIRCHOHICHHICCCOIIHIOCOOCICCIH.getBytesPerSample());
        this.ORRCIOCIOHHICHOHCHOIIRRICCHOCR();
    }

    @Override
    public void start() {
        int n = this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize() * this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getChannels();
        int n2 = n * this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getBytesPerSample();
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer(n2).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer(n2).order(ByteOrder.LITTLE_ENDIAN);
        byte[] byArray = new byte[n2];
        ShortBuffer shortBuffer = byteBuffer.asShortBuffer();
        ByteBuffer byteBuffer3 = ByteBuffer.allocate(n2 * 3).order(ByteOrder.LITTLE_ENDIAN);
        this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(() -> {
            try {
                if (!(this.IHOCHRCIORHOOCIRORIHRRIOROHIOH() || this.RHCIRHIHHCCCHHCRCICIHOOHHROIOR() || this.HIIHIHHRIIIHICICIOHHHROHHOOOCH())) {
                    throw new RuntimeException("Failed to start audio capture");
                }
                byte[] byArray2 = new byte[n2];
                while (!Thread.currentThread().isInterrupted() && this.COOOCIIIOIROCROHIIIIHOOCOIROCH != null && this.COOOCIIIOIROCROHIIIIHOOCOIROCH.isAlive()) {
                    int n2 = 0;
                    try {
                        n2 = this.COOOCIIIOIROCROHIIIIHOOCOIROCH.getInputStream().read(byArray2);
                    }
                    catch (IOException iOException) {
                        // empty catch block
                    }
                    if (n2 < 0) {
                        break;
                    }
                    if (!this.CCHRRIRROICCRCOCOICCORHRHORIHR()) {
                        byteBuffer3.put(byArray2, 0, n2);
                    }
                    while (byteBuffer3.position() >= n2) {
                        byteBuffer3.flip();
                        byteBuffer.clear().put(byteBuffer3.array(), 0, n2).flip();
                        byteBuffer3.position(n2).compact();
                        byteBuffer2.clear();
                        int n3 = Opus.opus_encode((long)this.CORHIORRRIHIIIHIHCIRHOCHHRRICC, (ShortBuffer)shortBuffer, (int)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize(), (ByteBuffer)byteBuffer2);
                        byteBuffer2.get(byArray, 0, n3);
                        for (DataOutputStream dataOutputStream : this.IHCHIHCIHRIIHROORIIIOCHHCCROHO) {
                            RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(dataOutputStream, n3);
                            dataOutputStream.write(byArray, 0, n3);
                        }
                    }
                }
            }
            catch (IOException iOException) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Rewind");
            }
            finally {
                if (this.COOOCIIIOIROCROHIIIIHOOCOIROCH != null) {
                    this.COOOCIIIOIROCROHIIIIHOOCOIROCH.destroy();
                }
            }
        });
    }

    private boolean RHCIRHIHHCCCHHCRCICIHOOHHROIOR() {
        try {
            if (!this.OIIOROIHHHHRIORIHICRHIOICOCIOI("pw-record")) {
                return false;
            }
            String string = this.ROCHCRCRRORHCHCCOHIHOCRCRHICOR();
            ProcessBuilder processBuilder = string != null ? new ProcessBuilder("pw-record", "--raw", "--format=s16", "--rate=48000", "--channels=" + HIRCHOHICHHICCCOIIHIOCOOCICCIH.getChannels(), "--latency=20", "-d", string, "-") : new ProcessBuilder("pw-record", "--raw", "--format=s16", "--rate=48000", "--channels=" + HIRCHOHICHHICCCOIIHIOCOOCICCIH.getChannels(), "--latency=20", "-P", "{ stream.capture.sink=true }", "-");
            this.COOOCIIIOIROCROHIIIIHOOCOIROCH = processBuilder.start();
            return true;
        }
        catch (IOException iOException) {
            return false;
        }
    }

    private String ROCHCRCRRORHCHCCOHIHOCRCRHICOR() {
        try {
            Object object;
            Object object2;
            Object object3;
            if (this.OIIOROIHHHHRIORIHICRHIOICOCIOI("pactl") && (object3 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH("pactl", "get-default-sink")) != null && !((String)object3).isBlank()) {
                return ((String)object3).trim() + ".monitor";
            }
            object3 = this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR("pw-record", "--list-targets");
            Pattern pattern = Pattern.compile(".*\\b([\\w.-]+\\.monitor)\\b.*");
            Object object4 = object3.iterator();
            while (object4.hasNext()) {
                object2 = (String)object4.next();
                object = pattern.matcher((CharSequence)object2);
                if (!((Matcher)object).matches()) continue;
                return ((Matcher)object).group(1);
            }
            object4 = Pattern.compile(".*monitor.*\\b([\\w.-]+\\.monitor)\\b.*", 2);
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (String)object2.next();
                Matcher matcher = ((Pattern)object4).matcher((CharSequence)object);
                if (!matcher.matches()) continue;
                return matcher.group(1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private boolean IHOCHRCIORHOOCIRORIHRRIOROHIOH() {
        try {
            if (!this.OIIOROIHHHHRIORIHICRHIOICOCIOI("parec")) {
                return false;
            }
            ProcessBuilder processBuilder = new ProcessBuilder("parec", "--format=s16le", "--rate=48000", "--channels=" + HIRCHOHICHHICCCOIIHIOCOOCICCIH.getChannels(), "--latency-msec=20", "--device=@DEFAULT_MONITOR@");
            this.COOOCIIIOIROCROHIIIIHOOCOIROCH = processBuilder.start();
            return true;
        }
        catch (IOException iOException) {
            return false;
        }
    }

    private boolean HIIHIHHRIIIHICICIOHHHROHHOOOCH() {
        try {
            if (!this.OIIOROIHHHHRIORIHICRHIOICOCIOI("arecord")) {
                return false;
            }
            String string = this.CHOOOIOCRRCRCOCOICCCRIRIIOCOOI();
            if (string == null) {
                System.err.println("ALSA capture failed. No suitable loopback/monitor device found.");
                return false;
            }
            ProcessBuilder processBuilder = new ProcessBuilder("arecord", "-f", "S16_LE", "-r", String.valueOf(48000), "-c", String.valueOf(HIRCHOHICHHICCCOIIHIOCOOCICCIH.getChannels()), "-D", string);
            this.COOOCIIIOIROCROHIIIIHOOCOIROCH = processBuilder.start();
            return true;
        }
        catch (IOException iOException) {
            return false;
        }
    }

    private String CHOOOIOCRRCRCOCOICCCRIRIIOCOOI() {
        try {
            Process process = new ProcessBuilder("arecord", "-L").start();
            Scanner scanner = new Scanner(process.getInputStream()).useDelimiter("\\A");
            String string = scanner.hasNext() ? scanner.next() : "";
            scanner.close();
            String string2 = null;
            for (String string3 : string.split("\n")) {
                if ((string3 = string3.trim()).toLowerCase().startsWith("hw:loopback")) {
                    return string3.split(",")[0];
                }
                if (!string3.toLowerCase().contains("monitor")) continue;
                string2 = string3;
            }
            return string2;
        }
        catch (IOException iOException) {
            return null;
        }
    }

    private boolean OIIOROIHHHHRIORIHICRHIOICOCIOI(String string) {
        try {
            Process process = new ProcessBuilder("which", string).start();
            return process.waitFor() == 0;
        }
        catch (IOException | InterruptedException exception) {
            return false;
        }
    }

    private String IHRRIHORRHOCOIOROOCIHROHHCOIRH(String ... stringArray) {
        Process process = new ProcessBuilder(stringArray).start();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                if (string.isBlank()) continue;
                process.waitFor();
                String string2 = string.trim();
                return string2;
            }
        }
        process.waitFor();
        return null;
    }

    private List<String> OICHIRCRICRRCCOCCIRIIOCOOHOHCR(String ... stringArray) {
        Process process = new ProcessBuilder(stringArray).start();
        ArrayList<String> arrayList = new ArrayList<String>();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                arrayList.add(string);
            }
        }
        process.waitFor();
        return arrayList;
    }

    @Override
    public void stop() {
        if (this.COOOCIIIOIROCROHIIIIHOOCOIROCH != null) {
            this.COOOCIIIOIROCROHIIIIHOOCOIROCH.destroy();
        }
        super.stop();
    }

    static {
    }
}

