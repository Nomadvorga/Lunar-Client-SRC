/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends COCICIOHOOIIHHHIRCHORHIIHOHRIR<Path> {
    private static final long IIROCHIORHCCHOCORCOHCRCHOHHCRI = 1L;
    private static final boolean CRIIICROIORHOHRHRROIOOCOHRHOOH;

    public RRHICHRIRRRCORIIIOICHIOIROCCRO() {
        super(Path.class);
    }

    public Path RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        URI uRI;
        if (!hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING)) {
            return (Path)cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Path.class, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
        }
        String string = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getText();
        if (string.indexOf(58) < 0) {
            return Paths.get(string, new String[0]);
        }
        if (CRIIICROIORHOHRHRROIOOCOHRHOOH && string.length() >= 2 && Character.isLetter(string.charAt(0)) && string.charAt(1) == ':') {
            return Paths.get(string, new String[0]);
        }
        try {
            uRI = new URI(string);
        }
        catch (URISyntaxException uRISyntaxException) {
            return (Path)cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.handledType(), (Object)string, uRISyntaxException);
        }
        try {
            return Paths.get(uRI);
        }
        catch (FileSystemNotFoundException fileSystemNotFoundException) {
            try {
                String string2 = uRI.getScheme();
                for (FileSystemProvider fileSystemProvider : ServiceLoader.load(FileSystemProvider.class)) {
                    if (!fileSystemProvider.getScheme().equalsIgnoreCase(string2)) continue;
                    return fileSystemProvider.getPath(uRI);
                }
                return (Path)cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.handledType(), (Object)string, fileSystemNotFoundException);
            }
            catch (ServiceConfigurationError serviceConfigurationError) {
                serviceConfigurationError.addSuppressed(fileSystemNotFoundException);
                return (Path)cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.handledType(), (Object)string, serviceConfigurationError);
            }
        }
        catch (Exception exception) {
            return (Path)cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.handledType(), (Object)string, exception);
        }
    }

    @Override
    public /* synthetic */ Object deserialize(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        return this.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
    }

    static {
        boolean bl = false;
        for (File file : File.listRoots()) {
            String string = file.getPath();
            if (string.length() < 2 || !Character.isLetter(string.charAt(0)) || string.charAt(1) != ':') continue;
            bl = true;
            break;
        }
        CRIIICROIORHOHRHRROIOOCOHRHOOH = bl;
    }
}

