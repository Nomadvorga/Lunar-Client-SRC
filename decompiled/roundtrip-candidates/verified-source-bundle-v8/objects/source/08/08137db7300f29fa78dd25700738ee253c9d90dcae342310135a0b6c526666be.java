/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.FilenameUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.JsonArray;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Generated;
import org.apache.commons.io.FilenameUtils;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC HRROCRHOHHOHOHHHICICORHRRORORC = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC();

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public void IRHHIRCIHCIORHRORROROHHORIIIIC() {
        File file = COIRICIRIIORIRCORHOHICHOHHHRHO.CRHCOCOIHROCHHIOOHCOIOHCHHICIR.toFile();
        if (file.exists()) {
            File[] fileArray = file.listFiles();
            if (fileArray == null) {
                return;
            }
            Set set = this.IROOOHHROICCHORCICOCRCORHIRROH().stream().map(com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::getHash).collect(Collectors.toSet());
            for (File file2 : fileArray) {
                String string = FilenameUtils.removeExtension((String)file2.getName());
                if (set.contains(string) || !file2.delete()) continue;
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Blog Posts", (Object)"Removed cached blog post image: %s", string);
            }
        }
    }

    public void RRRHIORROHCHOOIORCIRRCIIROORIR() {
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.CRHCOCOIHROCHHIOOHCOIOHCHHICIR;
        try {
            Files.createDirectories(path, new FileAttribute[0]);
        }
        catch (IOException iOException) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Loading BlogImages");
            return;
        }
        File[] fileArray = path.toFile().listFiles();
        if (fileArray == null) {
            return;
        }
        ArrayList<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.IROOOHHROICCHORCICOCRCORHIRROH()) {
            String string = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHash();
            String string2 = string + "." + com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIHOHROHIOHIRHHICIIHRCOIHRIIC.subtype();
            if (Arrays.stream(fileArray).noneMatch(file -> file.getName().equals(string2))) {
                arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                continue;
            }
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIRORCRIIHIOCHHHOCHHICRROICCHH(string2);
        }
        this.ICRORRRHIRCRCOHCCRRIIHRHROIOIO();
        if (!arrayList.isEmpty()) {
            new Thread(new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(arrayList)).start();
        }
    }

    @Override
    protected Set<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ROIOOIHCHOICRHIOIICRIIHCOCCORR() {
        return new LinkedHashSet<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.IROOOHHROICCHORCICOCRCORHIRROH().add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.ICRORRRHIRCRCOHCCRRIIHRHROIOIO();
    }

    public void ICRORRRHIRCRCOHCCRRIIHRHROIOIO() {
        JsonArray jsonArray = new JsonArray();
        for (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.IROOOHHROICCHORCICOCRCORHIRROH()) {
            jsonArray.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.provide());
        }
        this.HRROCRHOHHOHOHHHICICORHRRORORC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("blogPosts", jsonArray);
    }

    @Override
    @Generated
    public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return this.HRROCRHOHHOHOHHHICICORHRRORORC;
    }
}

