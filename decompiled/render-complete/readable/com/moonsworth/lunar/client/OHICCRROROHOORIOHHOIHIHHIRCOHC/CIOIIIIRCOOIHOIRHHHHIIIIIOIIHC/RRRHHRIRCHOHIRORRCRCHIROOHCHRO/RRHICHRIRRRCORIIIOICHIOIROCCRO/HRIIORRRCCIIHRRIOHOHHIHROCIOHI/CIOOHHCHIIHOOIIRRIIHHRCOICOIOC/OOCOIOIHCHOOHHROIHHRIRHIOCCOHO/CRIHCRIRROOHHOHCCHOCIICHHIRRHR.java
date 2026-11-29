/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    final private File CHCHIICCORIRHRRROIOOICRCRROCII = COIRICIRIIORIRCORHOHICHOHHHRHO.OCCOCIOCCCCROROCRHCORRICHHCORR.resolve("hypixel" + File.separator + "skyblock" + File.separator + "dungeon" + File.separator + "routes.json").toFile();

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    public Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> OCOHOROHIORCRCIHICCICHROOIIRIR() {
        return this.RHRIIIOICIOOICOHOIHHIIRORHORIR(this.CHCHIICCORIRHRRROIOOICRCRROCII);
    }

    public Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> OCCICIHIIICCOOIICOIHORICOHRRCH() {
        return this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHRCHICOIRHRCHHCIICHIHHOOHRCRI);
    }

    private Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> COOCOOOHIOOOOCHRIRIRORHOHIOCHR(File file) {
        HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> hashMap = new HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>();
        String[] stringArray = file.list();
        if (stringArray == null) {
            return hashMap;
        }
        for (String string : stringArray) {
            File file2 = new File(file, string);
            String[] stringArray2 = file2.list();
            if (stringArray2 == null) continue;
            ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
            for (String string2 : stringArray2) {
                File file3 = new File(file2, string2);
                String string3 = string2.replaceFirst("\\.lcroute$", "");
                try (FileInputStream fileInputStream = new FileInputStream(file3);){
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileInputStream, string3);
                    if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
                    arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                }
                catch (Exception exception) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"An error occurred while trying to load the route file: {}", string3, exception);
                }
            }
            hashMap.put(string, arrayList);
        }
        return hashMap;
    }

    private Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> RHRIIIOICIOOICOHOIHHIIRORHORIR(File file) {
        HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> hashMap = new HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>();
        try (FileSystem fileSystem = FileSystems.newFileSystem(file.toPath(), Collections.emptyMap());){
            for (Path path : fileSystem.getRootDirectories()) {
                Stream<Path> stream = Files.walk(path, 1, new FileVisitOption[0]);
                try {
                    for (Path path2 : stream.toList()) {
                        if (path.equals(path2)) continue;
                        String string2 = path2.getFileName().toString();
                        Stream<Path> stream2 = Files.walk(path2, 1, new FileVisitOption[0]);
                        try {
                            for (Path path3 : stream2.toList()) {
                                if (path2.equals(path3) || !path3.getFileName().toString().endsWith(".lcroute")) continue;
                                List list = hashMap.computeIfAbsent(string2, string -> new ArrayList());
                                list.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Files.newInputStream(path3, new OpenOption[0]), path3.getFileName().toString().split("\\.")[0]));
                            }
                        }
                        finally {
                            if (stream2 == null) continue;
                            stream2.close();
                        }
                    }
                }
                finally {
                    if (stream == null) continue;
                    stream.close();
                }
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        return hashMap;
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InputStream inputStream, String string) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((Reader)bufferedReader, RRHICHRIRRRCORIIIOICHIOIROCCRO.class);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = rRHICHRIRRRCORIIIOICHIOIROCCRO.toRoute(string);
        }
        catch (Throwable throwable) {
            try {
                try {
                    ((Reader)bufferedReader).close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.error("An error occurred while trying to load the route file: " + string, exception);
                return null;
            }
        }
        ((Reader)bufferedReader).close();
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }
}

