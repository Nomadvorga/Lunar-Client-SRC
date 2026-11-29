/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.Range
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.imageio.ImageIO;
import lombok.Generated;
import org.apache.commons.lang3.Range;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final File CIOICHIOCIROOOHRICHRRCHHRORROO;
    private final Map<String, List<Float>> HCICOORORIORHIOHRRHCCOOOICIOCR = new HashMap<String, List<Float>>();
    private final Executor RHICIIOCROHROHIROIOOCIIHIHROCI = Executors.newSingleThreadExecutor();
    private final Map<UUID, String> ORROCOCIOHORHOIRICORHIIOHHIHHO = new HashMap<UUID, String>();
    private final Set<String> HCIHCCIHHIOCRCIIIIIICCIOCOHRRC = new HashSet<String>();
    private static final float OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC = -48.0f;

    public List<Float> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String object, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<?> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getKey() != null) {
            object = (String)object + "$" + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getKey();
        }
        if (this.HCICOORORIORHIOHRRHCCOOOICIOCR.containsKey(object)) {
            return this.HCICOORORIORHIOHRRHCCOOOICIOCR.get(object);
        }
        File file = new File(this.CIOICHIOCIROOOHRICHRRCHHRORROO, "audio_cache");
        file.mkdirs();
        File file2 = new File(file, "waveform_" + (String)object);
        if (file2.exists()) {
            ArrayList<Float> arrayList = new ArrayList<Float>();
            this.HCICOORORIORHIOHRRHCCOOOICIOCR.put((String)object, arrayList);
            try (FileInputStream fileInputStream = new FileInputStream(file2);){
                byte[] byArray = new byte[4096];
                while (((InputStream)fileInputStream).read(byArray) != -1) {
                    for (int i = 0; i < byArray.length; i += 4) {
                        int n = (byArray[i] & 0xFF) << 24 | (byArray[i + 1] & 0xFF) << 16 | (byArray[i + 2] & 0xFF) << 8 | byArray[i + 3] & 0xFF;
                        float f = Float.intBitsToFloat(n);
                        arrayList.add(Float.valueOf(f));
                    }
                }
            }
            return arrayList;
        }
        List<Float> list = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOCRHHOICOHICRORCCCCOORHOIROC();
        this.HCICOORORIORHIOHRRHCCOOOICIOCR.put((String)object, list);
        try (FileOutputStream fileOutputStream = new FileOutputStream(file2);){
            for (int i = 0; i < list.size(); i += 1024) {
                byte[] byArray = new byte[4096];
                for (int j = 0; j < 1024 && i + j < list.size(); ++j) {
                    int n = Float.floatToIntBits(list.get(i + j).floatValue());
                    byArray[j * 4] = (byte)(n >> 24);
                    byArray[j * 4 + 1] = (byte)(n >> 16);
                    byArray[j * 4 + 2] = (byte)(n >> 8);
                    byArray[j * 4 + 3] = (byte)n;
                }
                ((OutputStream)fileOutputStream).write(byArray);
            }
        }
        return list;
    }

    private float RRRHHRIRCHOHIRORRCRCHIROOHCHRO(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        float f2 = (float)(20.0 * Math.log10(f));
        if (f2 < -48.0f) {
            return 0.0f;
        }
        return (f2 - -48.0f) / 48.0f;
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Range<Integer> range, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, float f, float f2, long l, Runnable runnable) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<?> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCOCIHROCHOOHRCCIRRCOCHIOCIORI();
        List<Float> list = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.CCRCIROOIHOIHCOCRCHHCHIOOHIHRI();
        if (list == null) {
            return "";
        }
        int n = (Integer)range.getMaximum() - (Integer)range.getMinimum();
        File file = new File(this.CIOICHIOCIROOOHRICHRRCHHRORROO, "audio_cache");
        File file2 = new File(file, "renders_" + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.getHash());
        File file3 = new File(file2, String.valueOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId()) + "-" + (String)(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.getKey() == null ? "" : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.getKey() + "-") + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICHORCCHCOHRRCCHCICRCCIRCHHRIC() + "-" + n + "@" + f + "@" + f2 + "-" + l + ".png");
        file3.deleteOnExit();
        if (this.HCIHCCIHHIOCRCIIIIIICCIOCOHRRC.contains(file3.getName())) {
            return this.ORROCOCIOHORHOIRICORHIIOHHIHHO.getOrDefault(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId(), "");
        }
        if (file3.exists()) {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file3.toPath(), OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC.toPath()).toString();
        }
        this.HCIHCCIHHIOCRCIIIIIICCIOCOHRRC.add(file3.getName());
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCHIHHHIIOCIIHRICHICHHHCCRHOI().get("audio");
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI<?, ?> hRIIORRRCCIIHRRIOHOHHIHROCIOHI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.RROHRRRCCORHOHCRROIORORHCORCIO().get((Object)"volume");
        int n2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.CCRCIROOIHOIHCOCRCHHCHIOOHIHRI().size();
        double d = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIOHCHIOCCRIOIICOCCCICIOHOCOHR() / 1000.0;
        double d2 = (double)n * d;
        int n3 = 40;
        int n4 = (int)(d2 * (double)f);
        if (n4 <= 0) {
            return "";
        }
        if (n4 > 100000) {
            return "";
        }
        float f3 = (float)((double)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.ICOHOIROCCIOHOCHHCROOORRIORORO() * oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.RCIHIROOHIHOIHCCRHOOCCIRRHOOOO() * d2) / (float)n4;
        double d3 = (double)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.ICOHOIROCCIOHOCHHCROOORRIORORO() * ((double)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICHORCCHCOHRRCCHCICRCCIRCHHRIC() * d);
        float f4 = 2.0f;
        BufferedImage bufferedImage = new BufferedImage(n4, n3, 2);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        graphics2D.setColor(Color.white);
        for (float f5 = 0.0f; f5 < (float)n4 && d3 + (double)(f5 * f3) < (double)n2; f5 += f4) {
            float f6 = ((Float)hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getAt((int)(f5 / (float)n4 * (float)n))).floatValue() / 100.0f;
            float f7 = 0.0f;
            if (d3 + (double)(f5 * f3) + (double)f4 < (double)n2) {
                float f8 = 0.0f;
                int n5 = 0;
                while ((float)n5 < f4) {
                    f8 = Math.max(f8, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.CCRCIROOIHOIHCOCRCHHCHIOOHIHRI().get((int)(d3 + (double)(f5 * f3) + (double)n5)).floatValue());
                    ++n5;
                }
                f7 = f8;
            }
            int n6 = n3 / 2;
            float f9 = f7 * f6;
            float f10 = this.RRRHHRIRCHOHIRORRCRCHIROOHCHRO(f9);
            float f11 = f10 * (float)n6;
            graphics2D.drawLine((int)f5, n6 - (int)f11, (int)f5, n6 + (int)f11);
        }
        graphics2D.dispose();
        this.RHICIIOCROHROHIROIOOCIIHIHROCI.execute(() -> {
            try {
                file3.getParentFile().mkdirs();
                ImageIO.write((RenderedImage)bufferedImage, "PNG", file3);
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            this.ORROCOCIOHORHOIRICORHIIOHHIHHO.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId(), OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file3.toPath(), OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC.toPath()).toString());
            this.HCIHCCIHHIOCRCIIIIIICCIOCOHRRC.remove(file3.getName());
            runnable.run();
        });
        return this.ORROCOCIOHORHOIRICORHIIOHHIHHO.getOrDefault(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId(), "");
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file) {
        super();
        this.CIOICHIOCIROOOHRICHRRCHHRORROO = file;
    }
}

