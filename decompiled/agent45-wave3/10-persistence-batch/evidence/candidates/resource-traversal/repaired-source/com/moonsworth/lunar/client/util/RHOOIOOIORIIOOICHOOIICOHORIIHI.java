/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.common.collect.ImmutableList;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import java.util.Objects;
import lombok.Generated;

public final class RHOOIOOIORIIOOICHOOIICOHORIIHI {
    private final static HHHIHHHCCHIORIOORIHOICHOORCOOR ROHROOCCRCHIIIHOCCRICIRCCRIIIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/back-folder-64x64.png");
    private final static HHHIHHHCCHIORIOORIHOICHOORCOOR IIOOCOHOCRRIHIHIIHOICIOOCIOROR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/folder-64x64.png");
    private final static FilenameFilter IHHOCCCCRICICCRIICCHIORRHRHIOC = (file, string) -> {
        File file2 = new File(file, string);
        return file2.isDirectory() && !new File(file2, "pack.mcmeta").isFile();
    };
    private final static FileFilter IHHIICCOCRHROHOCCROHIOCOIRIORI = file -> {
        boolean bl = file.isFile() && file.getName().endsWith(".zip");
        boolean bl2 = file.isDirectory() && new File(file, "pack.mcmeta").isFile();
        return bl || bl2;
    };

    public static boolean OHCHICHICCOHCHIOCROIRRROCIRRIR(String string) {
        if (string == null || !string.startsWith("assets/lunar/") && !string.startsWith("assets/lunar-jit/")) {
            return true;
        }
        for (String string2 : COIRICIRIIORIRCORHOHICHOHHHRHO.CIRCIHHROHICCCHCIRHCOICRHOOORH()) {
            if (!string.startsWith(string2)) continue;
            return true;
        }
        return false;
    }

    public static File OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(File file, String string) {
        for (File file2 : Objects.requireNonNullElse(file.listFiles(IHHIICCOCRHROHOCCROHIOCOIRIORI), new File[0])) {
            if (!file2.getName().equals(string) && !string.equals("file/" + file2.getName())) continue;
            return file2;
        }
        for (File file2 : Objects.requireNonNullElse(file.listFiles(IHHOCCCCRICICCRIICCHIORRHRHIOC), new File[0])) {
            File file3 = RHOOIOOIORIIOOICHOOIICOHORIIHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file2, string);
            if (file3 == null) continue;
            return file3;
        }
        return null;
    }

    public static List<File> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<File> list, File file) {
        if (file == null || !file.isDirectory()) {
            return ImmutableList.of();
        }
        for (File file2 : Objects.requireNonNullElse(file.listFiles(IHHOCCCCRICICCRIICCHIORRHRHIOC), new File[0])) {
            RHOOIOOIORIIOOICHOOIICOHORIIHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, file2);
            list.add(file2);
        }
        return list;
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, Path path) {
        try {
        Path path2 = path.resolve("assets").resolve(string);
        if (!Files.exists(path2, new LinkOption[0])) {
            Files.createDirectories(path2, new FileAttribute[0]);
        }
        } catch (Throwable throwable) {
            throw throwable;
        }
    }

    @Generated
    private RHOOIOOIORIIOOICHOOIICOHORIIHI() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    @Generated
    public static HHHIHHHCCHIORIOORIHOICHOORCOOR ORIHOOIRRCCRIICCICCORORICOOIIO() {
        return ROHROOCCRCHIIIHOCCRICIRCCRIIIO;
    }

    @Generated
    public static HHHIHHHCCHIORIOORIHOICHOORCOOR CCHORHOHCHRRCRHIOIHOCCOOROIIII() {
        return IIOOCOHOCRRIHIHIIHOICIOOCIOROR;
    }

    @Generated
    public static FilenameFilter ROCCHCROIRRRRRRRHOHHOOOOCRHCHH() {
        return IHHOCCCCRICICCRIICCHIORRHRHIOC;
    }

    @Generated
    public static FileFilter RHOCRRRHORCICHHIRRRRRIIRIHRCRI() {
        return IHHIICCOCRHROHOCCROHIOCOIRIORI;
    }

    static {
    }
}

