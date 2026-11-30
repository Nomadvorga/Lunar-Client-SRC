/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC;

import com.eliotlash.molang.ast.Accessible;
import com.eliotlash.molang.ast.Expr;
import com.eliotlash.molang.functions.FunctionDefinition;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.ArrayList;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC {
    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Expr.Access access) {
        return OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(access.target(), access.member());
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Expr.Call call) {
        return OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(call.target(), call.member());
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FunctionDefinition functionDefinition) {
        return OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(functionDefinition.target(), functionDefinition.member());
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Expr.Variable variable) {
        return OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(variable, null);
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Accessible accessible, String string) {
        if (accessible instanceof Expr.Variable) {
            Expr.Variable variable = (Expr.Variable)accessible;
            ArrayList<String> arrayList = new ArrayList<String>();
            if (variable.flavor() != null) {
                arrayList.add(variable.flavor().name);
            }
            if (variable.name() != null) {
                arrayList.add(variable.name().toLowerCase());
            }
            if (string != null) {
                arrayList.add(string.toLowerCase());
            }
            return String.join((CharSequence)".", arrayList);
        }
        throw new IllegalArgumentException("Not a variable access");
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static boolean epsilonEquals(double d, double d2) {
        return OHICCRROROHOORIOHHOIHIHHIRCOHC.epsilonEquals(d, d2, 1.0E-5);
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static boolean epsilonEquals(double d, double d2, double d3) {
        return Math.abs(d - d2) < d3;
    }
}

