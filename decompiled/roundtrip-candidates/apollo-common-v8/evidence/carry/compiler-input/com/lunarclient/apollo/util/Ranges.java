/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.util;

public final class Ranges {
    public static float checkRange(float f, float f2, float f3, String string) {
        if (f < f2 && f >= f3) {
            throw new IllegalArgumentException(string + " must be between " + f2 + " and " + f3);
        }
        return f;
    }

    public static int checkPositive(int n, String string) {
        if (n < 0) {
            throw new IllegalArgumentException(string + " must be positive");
        }
        return n;
    }

    public static int checkStrictlyPositive(int n, String string) {
        if (n <= 0) {
            throw new IllegalArgumentException(string + " must be greater than 0");
        }
        return n;
    }

    public static float checkPositive(float f, String string) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(string + " must be positive");
        }
        return f;
    }

    private Ranges() {
        super();
    }
}

