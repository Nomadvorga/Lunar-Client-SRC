/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import java.io.File;
import java.nio.file.LinkOption;
import java.nio.file.Path;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    public static Path OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Path path, Path path2) {
        try {
            Path path3 = path.toFile().exists() ? path.toRealPath(new LinkOption[0]) : path;
            Path path4 = path2.toFile().exists() ? path2.toRealPath(new LinkOption[0]) : path2;
            try {
                return path4.relativize(path3);
            }
            catch (Exception exception) {
                return path3;
            }
        }
        catch (Exception exception) {
            return path;
        }
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(File file, File file2) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file.toPath(), file2.toPath()).toString().replace("\\", "/");
    }
}

