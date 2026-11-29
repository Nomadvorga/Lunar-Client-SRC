/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final File IHHCHHCOIHIRHRIHIHHICCIRHIHRRH = OHICCRROROHOORIOHHOIHIHHIRCOHC.IRRRCHHCIHHHRIHIIRIOCHHOORHOCC.resolve("bin/ffmpeg").toFile();
    private Process ICHIIIORCIHRRIIICOHCIRRRRHHCIR;
    private WritableByteChannel IOOCROCOOHROOHHCOCOCHOIOORHIRR;
    private BufferedOutputStream RHIOHHCIIOCCOCCHHHROCHCORCICHH;
    private Thread HCIHOCCOHHIOHIOHHRICORCOOOORHI;
    private final ArrayBlockingQueue<ByteBuffer> OHCHROORRIIOHHIIHRIROIRHIOCCHO = new ArrayBlockingQueue(5);
    private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRCOOOORHOOHHHOICOHHOHCIOCOCRC;
    private File file;
    private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCORORCIRCRHIORCIHOHICCRORHCRC;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        super();
        this.CRCOOOORHOOHHHOICOHHOHCIOCOCRC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.CCORORCIRCRHIORCIHOHICCRORHCRC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this);
        this.CCORORCIRCRHIORCIHOHICCRORHCRC.CICCOOIORRIICCIIHCIORORCICHHHR();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth();
        int n2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight();
        this.file = file;
        this.HCIHOCCOHHIOHIOHHRICORCOOOORHI = new Thread(() -> {
            while (this.CICROCHOCHICCHRHHCHOHHHROHIRIR()) {
                try {
                    ByteBuffer byteBuffer = this.OHCHROORRIIOHHIIHRIROIRHIOCCHO.take();
                    this.IOOCROCOOHROOHHCOCOCHOIOORHIRR.write(byteBuffer);
                    this.CRCOOOORHOOHHHOICOHHOHCIOCOCRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer);
                }
                catch (InterruptedException interruptedException) {
                }
                catch (Exception exception) {
                    throw new RuntimeException(exception);
                }
            }
        }, "Rewind-Render-IO");
        Thread thread = new Thread(() -> {
            try {
                int n3 = n * n2 * 4;
                ArrayList<String> arrayList = new ArrayList<String>();
                arrayList.add(this.IHHCHHCOIHIRHRIHIHHICCIRHIHRRH.getAbsolutePath());
                arrayList.add("-y");
                arrayList.add("-f");
                arrayList.add("rawvideo");
                arrayList.add("-pix_fmt");
                arrayList.add("bgra");
                arrayList.add("-s");
                arrayList.add(n + "x" + n2);
                arrayList.add("-r");
                arrayList.add(String.valueOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CICCHORRCRCICHHRHCCOORRHIHCIIC()));
                arrayList.add("-i");
                arrayList.add("-");
                arrayList.add("-an");
                arrayList.add("-pix_fmt");
                arrayList.add("yuv420p");
                arrayList.add("-vf");
                if (n % 2 != 0 || n2 % 2 != 0) {
                    arrayList.add("pad=ceil(iw/2)*2:ceil(ih/2)*2,vflip");
                } else {
                    arrayList.add("vflip");
                }
                arrayList.addAll(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCHHIRCICCRRCHCOIHOCHOHRIRRRR() == null ? this.CCORORCIRCRHIORCIHOHICCRORHCRC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCORORORHROOIRIOHORHRICHOORIOR()).getArguments(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICOOHCIIOIHHICORCHHHCRCRHRCCO()) : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCHHIRCICCRRCHCOIHOCHOHRIRRRR().getArguments(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICOOHCIIOIHHICORCHHHCRCRHRCCO()));
                arrayList.add("-f");
                arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHROICHOIHOOROOOOROCROIOICIOH().id());
                arrayList.add("-use_editlist");
                arrayList.add("0");
                arrayList.add("-movflags");
                arrayList.add("+frag_keyframe+empty_moov+default_base_moof");
                arrayList.add(file.getName());
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"[Rewind] Starting render process", new Object[0]);
                ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
                processBuilder.directory(file.getParentFile());
                File file2 = new File(file.getParentFile(), "output.log");
                processBuilder.redirectOutput(file2);
                processBuilder.redirectError(ProcessBuilder.Redirect.appendTo(file2));
                this.ICHIIIORCIHRRIIICOHCIRRRRHHCIR = processBuilder.start();
                this.RHIOHHCIIOCCOCCHHHROCHCORCICHH = new BufferedOutputStream(this.ICHIIIORCIHRRIIICOHCIRRRRHHCIR.getOutputStream(), n3);
                this.IOOCROCOOHROOHHCOCOCHOIOORHIRR = Channels.newChannel(this.RHIOHHCIIOCCOCCHHHROCHCORCICHH);
                this.HCIHOCCOHHIOHIOHHRICORCOOOORHI.start();
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Rewind");
            }
        }, "Rewind-FFmpeg");
        thread.start();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        try {
            this.OHCHROORRIIOHHIIHRIROIRHIOCCHO.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.buffer());
        }
        catch (InterruptedException interruptedException) {
            throw new RuntimeException(interruptedException);
        }
    }

    public void RHRIIIOICIOOICOHOIHHIIRORHORIR(Runnable runnable) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"[Rewind] Stopping render process...", new Object[0]);
        try {
            for (int i = 0; !(i >= 300 || this.OHCHROORRIIOHHIIHRIROIRHIOCCHO.isEmpty() && this.CRCOOOORHOOHHHOICOHHOHCIOCOCRC.isFull()); ++i) {
                runnable.run();
                Thread.sleep(100L);
            }
            try {
                this.IOOCROCOOHROOHHCOCOCHOIOORHIRR.close();
            }
            catch (IOException iOException) {
                // empty catch block
            }
            for (int i = 0; i < 30 && this.ICHIIIORCIHRRIIICOHCIRRRRHHCIR.isAlive(); ++i) {
                Thread.sleep(100L);
            }
            if (this.ICHIIIORCIHRRIIICOHCIRRRRHHCIR != null) {
                this.ICHIIIORCIHRRIIICOHCIRRRRHHCIR.destroy();
            }
            this.HCIHOCCOHHIOHIOHHRICORCOOOORHI.interrupt();
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Rewind");
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, File file2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        String string = file.getName().substring(file.getName().lastIndexOf(46));
        File file3 = new File(file.getParentFile(), "tmp_" + System.currentTimeMillis() + "." + string);
        ArrayList<String> arrayList = new ArrayList<String>(List.of(this.IHHCHHCOIHIRHRIHIHHICCIRHIHRRH.getAbsolutePath(), "-y"));
        if (file2 != null && file2.isFile() && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICHOIICHHIRCHIRCOIICRIIHRHOCCI() && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHROICHOIHOOROOOOROCROIOICIOH().isSupportsAudio()) {
            arrayList.addAll(List.of("-f", "s16le", "-ar", String.valueOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getFrequency()), "-ac", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHCRICORCRCIHCOHHRRIOOCIHOHHCH() ? "2" : "1", "-i", file2.getAbsolutePath()));
        }
        arrayList.addAll(List.of("-i", file.getAbsolutePath(), "-c:v", "copy", "-c:a", "aac", "-b:a", "192k", "-movflags", "+faststart", "-shortest", file3.getAbsolutePath()));
        File file4 = new File(file3.getParentFile(), "output.log");
        ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
        processBuilder.directory(file3.getParentFile());
        processBuilder.redirectOutput(ProcessBuilder.Redirect.appendTo(file4));
        processBuilder.redirectError(ProcessBuilder.Redirect.appendTo(file4));
        Process process = processBuilder.start();
        process.waitFor();
        if (file2 != null) {
            file2.delete();
        }
        file.delete();
        file3.renameTo(file);
    }

    public boolean ORROCOICCRHHICCCIRRICCHHHRRHIO() {
        return this.IHHCHHCOIHIRHRIHIHHICCIRHIHRRH.isFile() || new File(this.IHHCHHCOIHIRHRIHIHHICCIRHIHRRH.getAbsolutePath() + ".exe").isFile();
    }

    public boolean CICROCHOCHICCHRHHCHOHHHROHIRIR() {
        return this.ICHIIIORCIHRRIIICOHCIRRRRHHCIR != null && this.ICHIIIORCIHRRIIICOHCIRRRRHHCIR.isAlive() && this.IOOCROCOOHROOHHCOCOCHOIOORHIRR != null && this.IOOCROCOOHROOHHCOCOCHOIOORHIRR.isOpen();
    }

    @Generated
    public File RIIOIHHCHIOOCHHCHHCORHHOIHIOHO() {
        return this.IHHCHHCOIHIRHRIHIHHICCIRHIHRRH;
    }

    @Generated
    public File getFile() {
        return this.file;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC ORIOCOCIOCRRRIOICHICHCHIIORHCO() {
        return this.CCORORCIRCRHIORCIHOHICCRORHCRC;
    }
}

