/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import java.io.Serializable;
import java.util.Objects;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements Serializable {
    private final static long IIRHOCIOROOHROOIOCORCRROOORROI = 1L;
    protected final Class<?> HOIICRRHCCORORIRCOOCCRIROCCOHC;
    protected final int IOCICROHRROROHCCOOHCOIIOICHOHR;
    protected String OCICHCOHHIIHCORCCHHICHHRIIIIOC;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<?> clazz) {
        this(clazz, null);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<?> clazz, String string) {
        super();
        this.HOIICRRHCCORORIRCOOCCRIROCCOHC = clazz;
        this.IOCICROHRROROHCCOOHCOIIOICHOHR = clazz.getName().hashCode() + (string == null ? 0 : string.hashCode());
        this.setName(string);
    }

    public Class<?> getType() {
        return this.HOIICRRHCCORORIRCOOCCRIROCCOHC;
    }

    public String getName() {
        return this.OCICHCOHHIIHCORCCHHICHHRIIIIOC;
    }

    public void setName(String string) {
        this.OCICHCOHHIIHCORCCHHICHHRIIIIOC = string == null || string.isEmpty() ? null : string;
    }

    public boolean hasName() {
        return this.OCICHCOHHIIHCORCCHHICHHRIIIIOC != null;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (object.getClass() != this.getClass()) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
        return this.HOIICRRHCCORORIRCOOCCRIROCCOHC == cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HOIICRRHCCORORIRCOOCCRIROCCOHC && Objects.equals(this.OCICHCOHHIIHCORCCHHICHHRIIIIOC, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCICHCOHHIIHCORCCHHICHHRIIIIOC);
    }

    public int hashCode() {
        return this.IOCICROHRROROHCCOOHCOIIOICHOHR;
    }

    public String toString() {
        return "[NamedType, class " + this.HOIICRRHCCORORIRCOOCCRIROCCOHC.getName() + ", name: " + (this.OCICHCOHHIIHCORCCHHICHHRIIIIOC == null ? "null" : "'" + this.OCICHCOHHIIHCORCCHHICHHRIIIIOC + "'") + "]";
    }
}

