/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private final File OOICHOCIRCCRHROIRIHHCRIIHCHCHI;
    private final Map<UUID, TreeMap<Integer, String>> IOHRCOOIHHROOHCROOCCIICIORRRRH = new HashMap<UUID, TreeMap<Integer, String>>();
    private final Queue<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCORROHCIHOCRCIHRCCCRCCIHRHIRI = new LinkedList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();

    public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(UUID uUID) {
        File file = new File(this.OOICHOCIRCCRHROIRIHHCRIIHCHCHI, "thumbnails/" + String.valueOf(uUID));
        if (!file.isDirectory()) {
            return;
        }
        TreeMap<Integer, Object> treeMap = new TreeMap<Integer, Object>();
        for (File file2 : Objects.requireNonNull(file.listFiles())) {
            if (!file2.getName().endsWith(".png")) continue;
            try {
                int n = Integer.parseInt(file2.getName().substring(0, file2.getName().length() - ".png".length()));
                treeMap.put(n, null);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        this.IOHRCOOIHHROOHCROOCCIICIORRRRH.put(uUID, treeMap);
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID2, int n) {
        TreeMap treeMap = this.IOHRCOOIHHROOHCROOCCIICIORRRRH.computeIfAbsent(uUID2, uUID -> new TreeMap());
        treeMap.put(n, null);
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID2, n);
    }

    public String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID, int n) {
        TreeMap<Integer, String> treeMap = this.IOHRCOOIHHROOHCROOCCIICIORRRRH.get(uUID);
        if (treeMap == null) {
            return null;
        }
        if (!treeMap.containsKey(n)) {
            return null;
        }
        String string = treeMap.get(n);
        if (string == null) {
            File file = new File(this.OOICHOCIRCCRHROIRIHHCRIIHCHCHI, "thumbnails/" + String.valueOf(uUID) + "/" + n + ".png");
            string = OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file.toPath(), OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC.toPath()).toString();
            treeMap.put(n, string);
        }
        return string;
    }

    public void OCCRCOHIIRIHRROHHIHCCIIHHOCORR() {
        this.IOHRCOOIHHROOHCROOCCIICIORRRRH.clear();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HCORROHCIHOCRCIHRCCCRCCIHRHIRI.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, int n, com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        Iterator iterator = this.HCORROHCIHOCRCIHRCCCRCCIHRHIRI.iterator();
        while (iterator.hasNext()) {
            try {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)iterator.next();
                int n2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.ROHRCOROCCCOCOOIRROOIORCCORCRI();
                String string = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HIHCOIROIHIHRCCRRRHHOIIHCOCICO(), n2);
                if (string != null) {
                    iterator.remove();
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HCIHIRCCIRHCIIIHICIOCOHROCCOIR().HOOIOCIHRHIHCRRORICHHOIIRHOCRR(string);
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIRCORCCCRRHIRCHCCOHCORCICRICR();
                    continue;
                }
                if (n < (Integer)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HCOOHOIRHRHHHIRHIRCCRIHRCHRIHC().getMinimum() || n >= (Integer)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HCOOHOIRHRHHHIRHIRCCRIHRCHRIHC().getMaximum()) continue;
                iterator.remove();
                File file = new File(this.OOICHOCIRCCRHROIRIHHCRIIHCHCHI, "thumbnails/" + String.valueOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HIHCOIROIHIHRCCRRRHHOIIHCOCICO()) + "/" + n2 + ".png");
                HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI();
                int n3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCRIRHOHOCHRIOHHCRHHCOOORCIRIO().bridge$framebufferTextureWidth();
                int n4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCRIRHOHOCHRIOHHCRHHCOOORCIRIO().bridge$framebufferTextureHeight();
                hRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, file, -1, -1, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCRIRHOHOCHRIOHHCRHHCOOORCIRIO(), false, nArray -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((int[])nArray, n3, n4, 64), () -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                    try {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HCIHIRCCIRHCIIIHICIOCOHROCCOIR().HOOIOCIHRHIHCRRORICHHOIIRHOCRR(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HIHCOIROIHIHRCCRRRHHOIIHCOCICO(), n2));
                        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIRCORCCCRRHIRCHCCOHCORCICRICR();
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                }));
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        File file = new File(this.OOICHOCIRCCRHROIRIHHCRIIHCHCHI, "thumbnails/project.png");
        int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCRIRHOHOCHRIOHHCRHHCOOORCIRIO().bridge$framebufferTextureWidth();
        int n2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCRIRHOHOCHRIOHHCRHHCOOORCIRIO().bridge$framebufferTextureHeight();
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI();
        hRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, file, -1, -1, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCRIRHOHOCHRIOHHCRHHCOOORCIRIO(), false, nArray -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((int[])nArray, n, n2, 256), () -> {});
    }

    @NotNull
    private BufferedImage CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int[] nArray, int n, int n2, int n3) {
        BufferedImage bufferedImage = new BufferedImage(n, n2, 1);
        bufferedImage.setRGB(0, 0, n, n2, nArray, 0, n);
        if (n > n2) {
            n2 = n3 * n2 / n;
            n = n3;
        } else {
            n = n3 * n / n2;
            n2 = n3;
        }
        BufferedImage bufferedImage2 = new BufferedImage(n, n2, 1);
        bufferedImage2.getGraphics().drawImage(bufferedImage.getScaledInstance(n, n2, 4), 0, 0, null);
        return bufferedImage2;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(File file) {
        super();
        this.OOICHOCIRCCRHROIRIHHCRIIHCHCHI = file;
    }
}

