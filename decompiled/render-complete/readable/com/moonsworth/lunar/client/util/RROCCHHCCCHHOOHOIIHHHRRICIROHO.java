/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import javax.annotation.Nullable;

public final class RROCCHHCCCHHOOHOIIHHHRRICIROHO {
    private final static String[] IIICORORIOIHCRHOOIRCHCHHCORHOR = new String[]{"minecraft:water", "minecraft:regeneration", "minecraft:swiftness", "minecraft:fire_resistance", "minecraft:poison", "minecraft:healing", "minecraft:night_vision", null, "minecraft:weakness", "minecraft:strength", "minecraft:slowness", "minecraft:leaping", "minecraft:harming", "minecraft:water_breathing", "minecraft:invisibility", null, "minecraft:awkward", "minecraft:regeneration", "minecraft:swiftness", "minecraft:fire_resistance", "minecraft:poison", "minecraft:healing", "minecraft:night_vision", null, "minecraft:weakness", "minecraft:strength", "minecraft:slowness", "minecraft:leaping", "minecraft:harming", "minecraft:water_breathing", "minecraft:invisibility", null, "minecraft:thick", "minecraft:strong_regeneration", "minecraft:strong_swiftness", "minecraft:fire_resistance", "minecraft:strong_poison", "minecraft:strong_healing", "minecraft:night_vision", null, "minecraft:weakness", "minecraft:strong_strength", "minecraft:slowness", "minecraft:strong_leaping", "minecraft:strong_harming", "minecraft:water_breathing", "minecraft:invisibility", null, null, "minecraft:strong_regeneration", "minecraft:strong_swiftness", "minecraft:fire_resistance", "minecraft:strong_poison", "minecraft:strong_healing", "minecraft:night_vision", null, "minecraft:weakness", "minecraft:strong_strength", "minecraft:slowness", "minecraft:strong_leaping", "minecraft:strong_harming", "minecraft:water_breathing", "minecraft:invisibility", null, "minecraft:mundane", "minecraft:long_regeneration", "minecraft:long_swiftness", "minecraft:long_fire_resistance", "minecraft:long_poison", "minecraft:healing", "minecraft:long_night_vision", null, "minecraft:long_weakness", "minecraft:long_strength", "minecraft:long_slowness", "minecraft:long_leaping", "minecraft:harming", "minecraft:long_water_breathing", "minecraft:long_invisibility", null, "minecraft:awkward", "minecraft:long_regeneration", "minecraft:long_swiftness", "minecraft:long_fire_resistance", "minecraft:long_poison", "minecraft:healing", "minecraft:long_night_vision", null, "minecraft:long_weakness", "minecraft:long_strength", "minecraft:long_slowness", "minecraft:long_leaping", "minecraft:harming", "minecraft:long_water_breathing", "minecraft:long_invisibility", null, "minecraft:thick", "minecraft:regeneration", "minecraft:swiftness", "minecraft:long_fire_resistance", "minecraft:poison", "minecraft:strong_healing", "minecraft:long_night_vision", null, "minecraft:long_weakness", "minecraft:strength", "minecraft:long_slowness", "minecraft:leaping", "minecraft:strong_harming", "minecraft:long_water_breathing", "minecraft:long_invisibility", null, null, "minecraft:regeneration", "minecraft:swiftness", "minecraft:long_fire_resistance", "minecraft:poison", "minecraft:strong_healing", "minecraft:long_night_vision", null, "minecraft:long_weakness", "minecraft:strength", "minecraft:long_slowness", "minecraft:leaping", "minecraft:strong_harming", "minecraft:long_water_breathing", "minecraft:long_invisibility", null};
    final static public int[] ICHOICROCOCRIHCHRCCIIICOHRCHIR = new int[]{0, 16, 32, 64, 8193, 8194, 8195, 8196, 8197, 8198, 8200, 8201, 8202, 8204, 8205, 8206, 8225, 8226, 8228, 8229, 8233, 8235, 8236, 8257, 8258, 8259, 8260, 8262, 8264, 8265, 8266, 8267, 8269, 8270};

    private RROCCHHCCCHHOOHOIIHHHRRICIROHO() {
        super();
    }

    @Nullable
    public static String ORHCIRRHIIIOHOCOOIOIRORIOCCICR(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (!(rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItem() instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)) {
            return null;
        }
        int n = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItemDamage();
        return IIICORORIOIHCRHOOIRCHCHHCORHOR[n & 0x7F];
    }

    public static String RHOOCIRCIOICHIOOOCHOIHRRROIIOC(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        return IIICORORIOIHCRHOOIRCHCHHCORHOR[rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItemDamage() & 0xF];
    }

    public static boolean ICOOIOIOOIHIRIICHRICCIHHRRHHCC(int n) {
        return (n & 0x20) == 32;
    }

    public static boolean HOOIOCIHRHIHCRRORICHHOIIRHOCRR(int n) {
        return (n & 0x40) == 64;
    }

    public static boolean CHROIIOOOOICOOOROICIRHHOOORHHR(int n, int n2) {
        return ((n = RROCCHHCCCHHOOHOIIHHHRRICIROHO.CICRIHRRIHHCOIORIRICICHIRCRICR(n)) & 0x4000) == ((n2 = RROCCHHCCCHHOOHOIIHHHRRICIROHO.CICRIHRRIHHCOIORIRICICHIRCRICR(n2)) & 0x4000) && (n & 0x40) == (n2 & 0x40) && (n & 0x20) == (n2 & 0x20);
    }

    private static int CICRIHRRIHHCOIORIRICICHIRCRICR(int n) {
        return switch (n) {
            case 8261, 8268, 16453, 16460 -> n & 0xFFFFFFBF;
            default -> n;
        };
    }

    public static int ICORCICHICCHCIHCOIIRICOCOHRIIO(int n) {
        return n & 0xFFFFDFFF | 0x4000;
    }

    static {
    }
}

