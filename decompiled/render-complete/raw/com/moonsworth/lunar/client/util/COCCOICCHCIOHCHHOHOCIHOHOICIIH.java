/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.util.Set;
import lombok.Generated;

public final class COCCOICCHCIOHCHHOHOCIHOHOICIIH {
    private static final Set<String> IRORORCCROHIHRCHCCRRRCOHRIRRCR = ImmutableSet.of((Object)"stone", (Object)"stone_andesite", (Object)"stone_andesite_smooth", (Object)"stone_diorite", (Object)"stone_diorite_smooth", (Object)"stone_granite", (Object[])new String[]{"stone_granite_smooth", "stone_slab_side", "stone_slab_top", "stonebrick", "stonebrick_carved", "stonebrick_cracked", "stonebrick_mossy", "cobblestone", "cobblestone_mossy", "bedrock", "dirt", "dirt_podzol_top", "dirt_podzol_side", "coarse_dirt", "grass_side", "grass_top", "grass_side_snowed", "sand", "soul_sand", "red_sand", "gravel", "sandstone_smooth", "sandstone_normal", "sandstone_top", "sandstone_bottom", "sandstone_carved", "red_sandstone_smooth", "red_sandstone_top", "red_sandstone_normal", "red_sandstone_bottom", "red_sandstone_carved", "end_stone", "netherrack", "nether_brick", "mycelium_side", "mycelium_top", "hardened_clay", "hardened_clay_stained_black", "hardened_clay_stained_blue", "hardened_clay_stained_brown", "hardened_clay_stained_cyan", "hardened_clay_stained_gray", "hardened_clay_stained_green", "hardened_clay_stained_light_blue", "hardened_clay_stained_lime", "hardened_clay_stained_magenta", "hardened_clay_stained_orange", "hardened_clay_stained_pink", "hardened_clay_stained_purple", "hardened_clay_stained_red", "hardened_clay_stained_silver", "hardened_clay_stained_white", "hardened_clay_stained_yellow", "log_acacia", "log_acacia_top", "log_big_oak", "log_big_oak_top", "log_birch", "log_birch_top", "log_jungle", "log_jungle_top", "log_oak", "log_oak_top", "log_spruce", "log_spruce_top", "planks_acacia", "planks_big_oak", "planks_birch", "planks_jungle", "planks_oak", "planks_spruce", "quartz_block_bottom", "quartz_block_chiseled", "quartz_block_chiseled_top", "quartz_block_lines", "quartz_block_lines_top", "quartz_block_side", "quartz_block_top", "obsidian"});

    public static boolean ROHRORIOICHORHHHCRCIIRRHCCCOIR(BufferedImage bufferedImage) {
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        int[] nArray = bufferedImage.getRGB(0, 0, n, n2, null, 0, n);
        for (int i = nArray.length - 1; i >= 0; --i) {
            int n3 = nArray[i] >> 24 & 0xFF;
            if (n3 >= 200) continue;
            return true;
        }
        return false;
    }

    public static void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(BufferedImage bufferedImage) {
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        int[] nArray = bufferedImage.getRGB(0, 0, n, n2, null, 0, n);
        int n3 = nArray.length - 1;
        while (n3 >= 0) {
            int n4 = n3--;
            nArray[n4] = nArray[n4] | 0xFF000000;
        }
        bufferedImage.setRGB(0, 0, n, n2, nArray, 0, n);
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, BufferedImage bufferedImage) {
        if (IRORORCCROHIHRCHCCRRRCOHRIRRCR.contains(string) && COCCOICCHCIOHCHHOHOCIHOHOICIIH.ROHRORIOICHORHHHCRCIIRRHCCCOIR(bufferedImage)) {
            COCCOICCHCIOHCHHOHOCIHOHOICIIH.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(bufferedImage);
            return true;
        }
        return false;
    }

    @Generated
    private COCCOICCHCIOHCHHOHOCIHOHOICIIH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

