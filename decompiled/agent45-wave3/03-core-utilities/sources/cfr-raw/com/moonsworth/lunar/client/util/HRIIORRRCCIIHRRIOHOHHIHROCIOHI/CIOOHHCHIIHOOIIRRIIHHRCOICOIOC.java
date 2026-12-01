/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.FilenameUtils
 */
package com.moonsworth.lunar.client.util.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Set;
import lombok.Generated;
import org.apache.commons.io.FilenameUtils;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements FilenameFilter {
    private final Set<String> IRRHROOHCCIIRORIICOHRIOIHRRRHH;

    @Override
    public boolean accept(File file, String string) {
        return this.IRRHROOHCCIIRORIICOHRIOIHRRRHH.contains(FilenameUtils.getExtension((String)string));
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHIHROICRRHCROCIIIOOHIIHICORIH(String ... stringArray) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set.of(stringArray));
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<String> set) {
        super();
        this.IRRHROOHCCIIRORIICOHRIOIHRRRHH = set;
    }
}

