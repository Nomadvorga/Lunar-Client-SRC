/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CICIOCIOOCROCIORCRHOHHRRIOOHHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final Map<String, String> OOIHIHOHORHRICHCHRHOIIHRIRHROC = new HashMap<String, String>();
    private static final Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> CRCOOIOORRCCRHHIICHORCHRRRROOO = new HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static @Unmodifiable List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ORORRCIRHORCOHRCRHOHRCHHCCCIRH(String string) {
        if (!CRCOOIOORRCCRHHIICHORCHRRRROOO.containsKey(string)) {
            return List.of();
        }
        return Collections.unmodifiableList(CRCOOIOORRCCRHHIICHORCHRRRROOO.get(string));
    }

    @NotNull
    public static String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@NotNull String string, int n) {
        return OOIHIHOHORHRICHCHRHOIIHRIRHROC.get(string + "." + n);
    }

    static {
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone.0", "minecraft:stone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone.1", "minecraft:granite");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone.2", "minecraft:polished_granite");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone.3", "minecraft:diorite");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone.4", "minecraft:polished_diorite");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone.5", "minecraft:andesite");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone.6", "minecraft:polished_andesite");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dirt.0", "minecraft:dirt");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dirt.1", "minecraft:coarse_dirt");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dirt.2", "minecraft:podzol");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:leaves.0", "minecraft:oak_leaves");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:leaves.1", "minecraft:spruce_leaves");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:leaves.2", "minecraft:birch_leaves");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:leaves.3", "minecraft:jungle_leaves");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:leaves2.0", "minecraft:acacia_leaves");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:leaves2.1", "minecraft:dark_oak_leaves");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:log.0", "minecraft:oak_log");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:log.1", "minecraft:spruce_log");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:log.2", "minecraft:birch_log");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:log.3", "minecraft:jungle_log");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:log2.0", "minecraft:acacia_log");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:log2.1", "minecraft:dark_oak_log");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sapling.0", "minecraft:oak_sapling");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sapling.1", "minecraft:spruce_sapling");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sapling.2", "minecraft:birch_sapling");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sapling.3", "minecraft:jungle_sapling");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sapling.4", "minecraft:acacia_sapling");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sapling.5", "minecraft:dark_oak_sapling");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:planks.0", "minecraft:oak_planks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:planks.1", "minecraft:spruce_planks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:planks.2", "minecraft:birch_planks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:planks.3", "minecraft:jungle_planks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:planks.4", "minecraft:acacia_planks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:planks.5", "minecraft:dark_oak_planks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sand.0", "minecraft:sand");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sand.1", "minecraft:red_sand");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:quartz_block.0", "minecraft:quartz_block");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:quartz_block.1", "minecraft:chiseled_quartz_block");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:quartz_block.2", "minecraft:quartz_pillar");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:anvil.0", "minecraft:anvil");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:anvil.1", "minecraft:chipped_anvil");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:anvil.2", "minecraft:damaged_anvil");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.0", "minecraft:white_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.1", "minecraft:orange_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.2", "minecraft:magenta_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.3", "minecraft:light_blue_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.4", "minecraft:yellow_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.5", "minecraft:lime_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.6", "minecraft:pink_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.7", "minecraft:gray_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.8", "minecraft:light_gray_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.9", "minecraft:cyan_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.10", "minecraft:purple_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.11", "minecraft:blue_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.12", "minecraft:brown_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.13", "minecraft:green_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.14", "minecraft:red_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wool.15", "minecraft:black_wool");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.0", "minecraft:white_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.1", "minecraft:orange_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.2", "minecraft:magenta_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.3", "minecraft:light_blue_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.4", "minecraft:yellow_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.5", "minecraft:lime_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.6", "minecraft:pink_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.7", "minecraft:gray_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.8", "minecraft:light_gray_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.9", "minecraft:cyan_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.10", "minecraft:purple_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.11", "minecraft:blue_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.12", "minecraft:brown_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.13", "minecraft:green_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.14", "minecraft:red_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:carpet.15", "minecraft:black_carpet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:hardened_clay.0", "minecraft:terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.0", "minecraft:white_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.1", "minecraft:orange_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.2", "minecraft:magenta_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.3", "minecraft:light_blue_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.4", "minecraft:yellow_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.5", "minecraft:lime_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.6", "minecraft:pink_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.7", "minecraft:gray_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.8", "minecraft:light_gray_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.9", "minecraft:cyan_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.10", "minecraft:purple_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.11", "minecraft:blue_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.12", "minecraft:brown_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.13", "minecraft:green_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.14", "minecraft:red_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_hardened_clay.15", "minecraft:black_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:silver_glazed_terracotta.0", "minecraft:light_gray_glazed_terracotta");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.0", "minecraft:white_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.1", "minecraft:orange_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.2", "minecraft:magenta_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.3", "minecraft:light_blue_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.4", "minecraft:yellow_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.5", "minecraft:lime_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.6", "minecraft:pink_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.7", "minecraft:gray_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.8", "minecraft:light_gray_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.9", "minecraft:cyan_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.10", "minecraft:purple_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.11", "minecraft:blue_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.12", "minecraft:brown_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.13", "minecraft:green_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.14", "minecraft:red_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass.15", "minecraft:black_stained_glass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.0", "minecraft:white_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.1", "minecraft:orange_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.2", "minecraft:magenta_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.3", "minecraft:light_blue_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.4", "minecraft:yellow_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.5", "minecraft:lime_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.6", "minecraft:pink_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.7", "minecraft:gray_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.8", "minecraft:light_gray_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.9", "minecraft:cyan_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.10", "minecraft:purple_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.11", "minecraft:blue_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.12", "minecraft:brown_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.13", "minecraft:green_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.14", "minecraft:red_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stained_glass_pane.15", "minecraft:black_stained_glass_pane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:prismarine.0", "minecraft:prismarine");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:prismarine.1", "minecraft:prismarine_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:prismarine.2", "minecraft:dark_prismarine");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.0", "minecraft:white_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.1", "minecraft:orange_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.2", "minecraft:magenta_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.3", "minecraft:light_blue_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.4", "minecraft:yellow_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.5", "minecraft:lime_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.6", "minecraft:pink_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.7", "minecraft:gray_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.8", "minecraft:light_gray_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.9", "minecraft:cyan_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.10", "minecraft:purple_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.11", "minecraft:blue_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.12", "minecraft:brown_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.13", "minecraft:green_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.14", "minecraft:red_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete.15", "minecraft:black_concrete");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.0", "minecraft:white_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.1", "minecraft:orange_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.2", "minecraft:magenta_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.3", "minecraft:light_blue_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.4", "minecraft:yellow_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.5", "minecraft:lime_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.6", "minecraft:pink_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.7", "minecraft:gray_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.8", "minecraft:light_gray_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.9", "minecraft:cyan_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.10", "minecraft:purple_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.11", "minecraft:blue_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.12", "minecraft:brown_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.13", "minecraft:green_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.14", "minecraft:red_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:concrete_powder.15", "minecraft:black_concrete_powder");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:cobblestone_wall.0", "minecraft:cobblestone_wall");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:cobblestone_wall.1", "minecraft:mossy_cobblestone_wall");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sandstone.0", "minecraft:sandstone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sandstone.1", "minecraft:chiseled_sandstone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sandstone.2", "minecraft:cut_sandstone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_sandstone.0", "minecraft:red_sandstone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_sandstone.1", "minecraft:chiseled_red_sandstone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_sandstone.2", "minecraft:cut_red_sandstone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stonebrick.0", "minecraft:stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stonebrick.1", "minecraft:mossy_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stonebrick.2", "minecraft:cracked_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stonebrick.3", "minecraft:chiseled_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:monster_egg.0", "minecraft:infested_stone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:monster_egg.1", "minecraft:infested_cobblestone");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:monster_egg.2", "minecraft:infested_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:monster_egg.3", "minecraft:infested_mossy_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:monster_egg.4", "minecraft:infested_cracked_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:monster_egg.5", "minecraft:infested_chiseled_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:yellow_flower.0", "minecraft:dandelion");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.0", "minecraft:poppy");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.1", "minecraft:blue_orchid");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.2", "minecraft:allium");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.3", "minecraft:azure_bluet");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.4", "minecraft:red_tulip");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.5", "minecraft:orange_tulip");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.6", "minecraft:white_tulip");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.7", "minecraft:pink_tulip");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_flower.8", "minecraft:oxeye_daisy");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:double_plant.0", "minecraft:sunflower");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:double_plant.1", "minecraft:lilac");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:double_plant.2", "minecraft:tall_grass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:double_plant.3", "minecraft:large_fern");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:double_plant.4", "minecraft:rose_bush");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:double_plant.5", "minecraft:peony");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:deadbush.0", "minecraft:dead_bush");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:tallgrass.1", "minecraft:grass");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:tallgrass.2", "minecraft:fern");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sponge.0", "minecraft:sponge");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:sponge.1", "minecraft:wet_sponge");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:purpur_slab.0", "minecraft:purpur_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.0", "minecraft:stone_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.1", "minecraft:sandstone_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.2", "minecraft:petrified_oak_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.3", "minecraft:cobblestone_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.4", "minecraft:brick_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.5", "minecraft:stone_brick_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.6", "minecraft:nether_brick_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab.7", "minecraft:quartz_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_slab2.0", "minecraft:red_sandstone_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_slab.0", "minecraft:oak_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_slab.1", "minecraft:spruce_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_slab.2", "minecraft:birch_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_slab.3", "minecraft:jungle_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_slab.4", "minecraft:acacia_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_slab.5", "minecraft:dark_oak_slab");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:coal.0", "minecraft:coal");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:coal.1", "minecraft:charcoal");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:fish.0", "minecraft:cod");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:fish.1", "minecraft:salmon");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:fish.2", "minecraft:clownfish");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:fish.3", "minecraft:pufferfish");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:cooked_fish.0", "minecraft:cooked_cod");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:cooked_fish.1", "minecraft:cooked_salmon");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:skull.0", "minecraft:skeleton_skull");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:skull.1", "minecraft:wither_skeleton_skull");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:skull.2", "minecraft:zombie_head");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:skull.3", "minecraft:player_head");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:skull.4", "minecraft:creeper_head");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:skull.5", "minecraft:dragon_head");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:golden_apple.0", "minecraft:golden_apple");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:golden_apple.1", "minecraft:enchanted_golden_apple");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:fireworks.0", "minecraft:firework_rocket");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:firework_charge.0", "minecraft:firework_star");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.0", "minecraft:ink_sac");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.1", "minecraft:rose_red");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.2", "minecraft:cactus_green");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.3", "minecraft:cocoa_beans");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.4", "minecraft:lapis_lazuli");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.5", "minecraft:purple_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.6", "minecraft:cyan_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.7", "minecraft:light_gray_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.8", "minecraft:gray_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.9", "minecraft:pink_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.10", "minecraft:lime_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.11", "minecraft:dandelion_yellow");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.12", "minecraft:light_blue_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.13", "minecraft:magenta_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.14", "minecraft:orange_dye");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:dye.15", "minecraft:bone_meal");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:silver_shulker_box.0", "minecraft:light_gray_shulker_box");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:fence.0", "minecraft:oak_fence");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:fence_gate.0", "minecraft:oak_fence_gate");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_door.0", "minecraft:oak_door");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:boat.0", "minecraft:oak_boat");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:lit_pumpkin.0", "minecraft:jack_o_lantern");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:pumpkin.0", "minecraft:carved_pumpkin");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:trapdoor.0", "minecraft:oak_trapdoor");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:nether_brick.0", "minecraft:nether_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:red_nether_brick.0", "minecraft:red_nether_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:netherbrick.0", "minecraft:nether_brick");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_button.0", "minecraft:oak_button");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:wooden_pressure_plate.0", "minecraft:oak_pressure_plate");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:noteblock.0", "minecraft:note_block");
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().RHIIHRCRCOIOROOIHHROHOORHIOOIH()) {
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.0", "minecraft:bed");
        } else {
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.0", "minecraft:white_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.1", "minecraft:orange_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.2", "minecraft:magenta_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.3", "minecraft:light_blue_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.4", "minecraft:yellow_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.5", "minecraft:lime_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.6", "minecraft:pink_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.7", "minecraft:gray_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.8", "minecraft:light_gray_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.9", "minecraft:cyan_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.10", "minecraft:purple_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.11", "minecraft:blue_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.12", "minecraft:brown_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.13", "minecraft:green_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.14", "minecraft:red_bed");
            OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:bed.15", "minecraft:black_bed");
        }
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.15", "minecraft:white_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.14", "minecraft:orange_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.13", "minecraft:magenta_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.12", "minecraft:light_blue_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.11", "minecraft:yellow_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.10", "minecraft:lime_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.9", "minecraft:pink_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.8", "minecraft:gray_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.7", "minecraft:light_gray_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.6", "minecraft:cyan_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.5", "minecraft:purple_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.4", "minecraft:blue_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.3", "minecraft:brown_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.2", "minecraft:green_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.1", "minecraft:red_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:banner.0", "minecraft:black_banner");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:grass.0", "minecraft:grass_block");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:brick_block.0", "minecraft:bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:end_bricks.0", "minecraft:end_stone_bricks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:golden_rail.0", "minecraft:powered_rail");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:magma.0", "minecraft:magma_block");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:quartz_ore.0", "minecraft:nether_quartz_ore");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:reeds.0", "minecraft:sugar_cane");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:slime.0", "minecraft:slime_block");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:stone_stairs.0", "minecraft:cobblestone_stairs");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:waterlily.0", "minecraft:lily_pad");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:web.0", "minecraft:cobweb");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:snow.0", "minecraft:snow_block");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:snow_layer.0", "minecraft:snow");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_11.0", "minecraft:music_disc_11");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_13.0", "minecraft:music_disc_13");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_blocks.0", "minecraft:music_disc_blocks");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_cat.0", "minecraft:music_disc_cat");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_chirp.0", "minecraft:music_disc_chirp");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_far.0", "minecraft:music_disc_far");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_mall.0", "minecraft:music_disc_mall");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_mellohi.0", "minecraft:music_disc_mellohi");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_stal.0", "minecraft:music_disc_stal");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_strad.0", "minecraft:music_disc_strad");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_wait.0", "minecraft:music_disc_wait");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.put("minecraft:record_ward.0", "minecraft:music_disc_ward");
        OOIHIHOHORHRICHCHRHOIIHRIRHROC.forEach((string2, string3) -> {
            String[] stringArray = string2.split("\\.");
            String string4 = stringArray[0];
            int n = Integer.parseInt(stringArray[1]);
            CRCOOIOORRCCRHHIICHORCHRRRROOO.computeIfAbsent(string4, string -> new ArrayList()).add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)string3, n));
        });
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final String IHRHCOHHHIIHRRIIHCIOHIICRHORRR;
        private final int ICIRCHRIIHOIIORHIOIRORROOOCCRC;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n) {
            super();
            this.IHRHCOHHHIIHRRIIHCIOHIICRHORRR = string;
            this.ICIRCHRIIHOIIORHIOIRORROOOCCRC = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "modernName;legacyDamageValue", "IHRHCOHHHIIHRRIIHCIOHIICRHORRR", "ICIRCHRIIHOIIORHIOIRORROOOCCRC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "modernName;legacyDamageValue", "IHRHCOHHHIIHRRIIHCIOHIICRHORRR", "ICIRCHRIIHOIIORHIOIRORROOOCCRC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "modernName;legacyDamageValue", "IHRHCOHHHIIHRRIIHCIOHIICRHORRR", "ICIRCHRIIHOIIORHIOIRORROOOCCRC"}, this, object);
        }

        public String HOCCOCHHOIIIHCIHICROCIHHCHCRHR() {
            return this.IHRHCOHHHIIHRRIIHCIOHIICRHORRR;
        }

        public int HROIRHCIOIICIHICIHCIRIOICROCHC() {
            return this.ICIRCHRIIHOIIORHIOIRORROOOCCRC;
        }
    }
}

