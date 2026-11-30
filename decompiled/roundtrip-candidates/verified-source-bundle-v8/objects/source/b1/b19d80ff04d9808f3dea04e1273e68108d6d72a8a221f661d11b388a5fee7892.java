/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.FilenameUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OIICCOCCCHHRCRHHHOHIRROICCOHCH;
import io.leangen.geantyref.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import lombok.Generated;
import org.apache.commons.io.FilenameUtils;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final Gson HRCRHHORRORRRHHHORCIHRCOCRIORI = new GsonBuilder().create();
    private static final HHHIHHHCCHIORIOORIHOICHOORCOOR OIHROOCHCIIIICIOOOIHCIHIHRIHII = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar-jit", "downloaded_index.json");
    private final Map<String, String> RCCCORCCCOHRHRCIHROCRIHOICCORO = new ConcurrentHashMap<String, String>();
    private final com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHHIRRCCCCOHCIRORCHICCHCRCHCII;

    public void start() {
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.RICRRHIIHIIIHICOHIOOOCHIIRHIIC.resolve(OIHROOCHCIIIICIOOOIHCIHIHRIHII.bridge$getPath());
        if (Files.notExists(path, new LinkOption[0])) {
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Files.createFile(path, new FileAttribute[0]);
        }
        try (BufferedReader bufferedReader = Files.newBufferedReader(path);){
            TypeToken<Map<String, String>> typeToken = new TypeToken<Map<String, String>>(){};
            this.RCCCORCCCOHRHRCIHROCRIHOICCORO.putAll(Objects.requireNonNullElse((Map)HRCRHHORRORRRHHHORCIHRCOCRIORI.fromJson((Reader)bufferedReader, typeToken.getType()), new HashMap()));
        }
        IOOIRIRICCIHRCHRIRIROHIRHICROH.ORHHHIOORROROCCHCIRHHCIHHHIHRC(this::HRHHOOCIRIRICRHHOICCRROHOIIIOR);
    }

    public void stop() {
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.RICRRHIIHIIIHICOHIOOOCHIIRHIIC.resolve(OIHROOCHCIIIICIOOOIHCIHIHRIHII.bridge$getPath());
        try (BufferedWriter bufferedWriter = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new OpenOption[0]);){
            HRCRHHORRORRRHHHORCIHRCOCRIORI.toJson(this.RCCCORCCCOHRHRCIHROCRIHOICCORO, (Appendable)bufferedWriter);
        }
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, boolean bl) {
        String string = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(hHHIHHHCCHIORIOORIHOICHOORCOOR, bl);
        this.HHHIRRCCCCOHCIRORCHICCHCRCHCII.RCIOOOHHRCCHOOHOHORHOICIIRHIHH(string).ifPresent(string2 -> this.RCCCORCCCOHRHRCIHROCRIHOICCORO.put(string, (String)string2));
    }

    private void HRHHOOCIRIRICRHHOICCRROHOIIIOR() {
        Path path3 = COIRICIRIIORIRCORHOHICHOHHHRHO.RICRRHIIHIIIHICOHIOOOCHIIRHIIC.resolve(OIHROOCHCIIIICIOOOIHCIHIHRIHII.bridge$getPath());
        try (Stream<Path> stream = Files.walk(COIRICIRIIORIRCORHOHICHOHHHRHO.RICRRHIIHIIIHICOHIOOOCHIIRHIIC, new FileVisitOption[0]);){
            int n = stream.filter(path -> Files.isRegularFile(path, new LinkOption[0])).filter(path2 -> !path2.equals(path3)).filter(this::ICOIIRIRRICCHHCCHRIHCHIROCOOHO).map(OIICCOCCCHHRCRHHHOHIRROICCOHCH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Files::deleteIfExists)).mapToInt(bl -> bl != false ? 1 : 0).sum();
            if (n > 0) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("JIT", (Object)"Cleaned up %d JIT files!", n);
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("JIT", (Object)("Could not clean up JIT files!" + exception.getMessage()), new Object[0]);
        }
    }

    private boolean ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Path path) {
        Path path2 = COIRICIRIIORIRCORHOHICHOHHHRHO.RICRRHIIHIIIHICOHIOOOCHIIRHIIC.relativize(path);
        String string = FilenameUtils.separatorsToUnix((String)path2.toString());
        Optional<String> optional = this.HHHIRRCCCCOHCIRORCHICCHCRCHCII.RCIOOOHHRCCHOOHOHORHOICIIRHIHH(string);
        if (optional.isEmpty()) {
            return true;
        }
        String string3 = this.RCCCORCCCOHRHRCIHROCRIHOICCORO.get(string);
        if (string3 == null) {
            return true;
        }
        return optional.map(string2 -> !string2.equals(string3)).get();
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.HHHIRRCCCCOHCIRORCHICCHCRCHCII = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    static {
    }
}

