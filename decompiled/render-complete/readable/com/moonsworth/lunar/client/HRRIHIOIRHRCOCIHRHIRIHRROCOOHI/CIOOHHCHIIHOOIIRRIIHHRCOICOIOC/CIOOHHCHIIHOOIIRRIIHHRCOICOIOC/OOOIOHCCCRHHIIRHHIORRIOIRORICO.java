/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.HashSet;
import java.util.Set;
import lombok.Generated;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
public enum OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    ADD("+", 1){

        @Override
        public double calculate(double d, double d2) {
            return d + d2;
        }
    }
    ,
    SUB("-", 1){

        @Override
        public double calculate(double d, double d2) {
            return d - d2;
        }
    }
    ,
    MUL("*", 2){

        @Override
        public double calculate(double d, double d2) {
            return d * d2;
        }
    }
    ,
    DIV("/", 2){

        @Override
        public double calculate(double d, double d2) {
            return d / (d2 == 0.0 ? 1.0 : d2);
        }
    }
    ,
    MOD("%", 2){

        @Override
        public double calculate(double d, double d2) {
            return d % d2;
        }
    }
    ,
    POW("^", 3){

        @Override
        public double calculate(double d, double d2) {
            return Math.pow(d, d2);
        }
    }
    ,
    AND("&&", 5){

        @Override
        public double calculate(double d, double d2) {
            return d != 0.0 && d2 != 0.0 ? 1.0 : 0.0;
        }
    }
    ,
    OR("||", 5){

        @Override
        public double calculate(double d, double d2) {
            return d != 0.0 || d2 != 0.0 ? 1.0 : 0.0;
        }
    }
    ,
    LESS("<", 5){

        @Override
        public double calculate(double d, double d2) {
            return d < d2 ? 1.0 : 0.0;
        }
    }
    ,
    LESS_THAN("<=", 5){

        @Override
        public double calculate(double d, double d2) {
            return d <= d2 ? 1.0 : 0.0;
        }
    }
    ,
    GREATER_THAN(">=", 5){

        @Override
        public double calculate(double d, double d2) {
            return d >= d2 ? 1.0 : 0.0;
        }
    }
    ,
    GREATER(">", 5){

        @Override
        public double calculate(double d, double d2) {
            return d > d2 ? 1.0 : 0.0;
        }
    }
    ,
    EQUALS("==", 5){

        @Override
        public double calculate(double d, double d2) {
            return _5.equals(d, d2) ? 1.0 : 0.0;
        }
    }
    ,
    NOT_EQUALS("!=", 5){

        @Override
        public double calculate(double d, double d2) {
            return !_6.equals(d, d2) ? 1.0 : 0.0;
        }
    };

    final public static Set<String> OPERATORS;
    final public String sign;
    final public int value;

    public static boolean equals(double d, double d2) {
        return Math.abs(d - d2) < 1.0E-5;
    }

    public static boolean isTrue(double d) {
        return !OOOIOHCCCRHHIIRHHIORRIOIRORICO.equals(d, 0.0);
    }

    public abstract double calculate(double var1, double var3);

    @Generated
    private OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string2, int n2) {
        this.sign = string2;
        this.value = n2;
    }

    static {
        OPERATORS = new HashSet<String>();
        for (OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO : OOOIOHCCCRHHIIRHHIORRIOIRORICO.values()) {
            OPERATORS.add(oOOIOHCCCRHHIIRHHIORRIOIRORICO.sign);
        }
    }
}

