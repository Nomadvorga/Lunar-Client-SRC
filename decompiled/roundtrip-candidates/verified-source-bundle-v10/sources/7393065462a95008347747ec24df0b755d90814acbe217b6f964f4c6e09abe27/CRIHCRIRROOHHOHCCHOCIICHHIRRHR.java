/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private String name = "";
    private String value = "";

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string, String string2) {
        super();
        this.setName(string);
        this.setValue(string2);
    }

    private void setName(String string) {
        if (!this.COIRICIRIIORIRCORHOHICHOHHHRHO(string)) {
            return;
        }
        this.name = string;
    }

    private void setValue(String string) {
        if (!this.COIRICIRIIORIRCORHOHICHOHHHRHO(string)) {
            return;
        }
        this.value = string;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    private boolean COIRICIRIIORIRCORHOHICHOHHHRHO(String string) {
        if (string == null) {
            return false;
        }
        return true;
    }
}

