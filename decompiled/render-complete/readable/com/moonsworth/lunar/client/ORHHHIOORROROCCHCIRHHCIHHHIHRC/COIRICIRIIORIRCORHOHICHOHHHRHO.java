/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC;

public abstract class COIRICIRIIORIRCORHOHICHOHHHRHO
extends Exception {
    public COIRICIRIIORIRCORHOHICHOHHHRHO(String string) {
        super(string);
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends COIRICIRIIORIRCORHOHICHOHHHRHO {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2) {
            super("Trait Type '" + string + "' requires trait type '" + string2 + "' to also be set.");
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends COIRICIRIIORIRCORHOHICHOHHHRHO {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2) {
            super("Conflicting Trait Types found: " + string + " and " + string2);
        }
    }
}

