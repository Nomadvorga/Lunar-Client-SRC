/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.util.UUID;
import lombok.Generated;

public final class RORRORIHIIOIOOIRHIHIIIHROCOHHR {
    public static String IORIOHHOCCIROHIRHIORRRCRRCCHIR(String string) {
        if (string.contains("-")) {
            return string;
        }
        return string.replaceAll("-", "").replaceFirst("(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)", "$1-$2-$3-$4-$5");
    }

    public static UUID ROCROHHOIHHCCOHCOIIOCHHOOHRIHC(String string) {
        return UUID.fromString(string.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
    }

    public static String RHOCOOHORRIHICOCICCCCIROOOOCOR(UUID uUID) {
        return uUID.toString().replace("-", "");
    }

    public static UUID RCORHCHCCORHIOICHIHCOOHHHOOHHH(int[] nArray) {
        return new UUID((long)nArray[0] << 32 | (long)nArray[1] & 0xFFFFFFFFL, (long)nArray[2] << 32 | (long)nArray[3] & 0xFFFFFFFFL);
    }

    public static int[] IICRIIOHRCCIRHCCRCOCHCOIRORROO(UUID uUID) {
        long l = uUID.getMostSignificantBits();
        long l2 = uUID.getLeastSignificantBits();
        return RORRORIHIIOIOOIRHIHIIIHROCOHHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(l, l2);
    }

    public static int[] CRRRHIIOROHIIOHRHHHRHOHIHCROHC(long l, long l2) {
        return new int[]{(int)(l >> 32), (int)l, (int)(l2 >> 32), (int)l2};
    }

    @Generated
    private RORRORIHIIOIOOIRHIHIIIHROCOHHR() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

