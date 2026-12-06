package dev.lunarmodules.modules.itemcounter;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** Exact C_03060 variant table and C_04940 potion data; no game registry is synthesized. */
public final class LegacyCatalog {
    private LegacyCatalog() {}
    public static final int[] POTION_DAMAGE = {0,16,32,64,8193,8194,8195,8196,8197,8198,8200,8201,8202,8204,8205,8206,
            8225,8226,8228,8229,8233,8235,8236,8257,8258,8259,8260,8262,8264,8265,8266,8267,8269,8270};
    private static final Map<String, Map<Integer, String>> VARIANTS = new HashMap<>();
    private static final String[] POTIONS = ("""
        water regeneration swiftness fire_resistance poison healing night_vision - weakness strength slowness leaping harming water_breathing invisibility -
        awkward regeneration swiftness fire_resistance poison healing night_vision - weakness strength slowness leaping harming water_breathing invisibility -
        thick strong_regeneration strong_swiftness fire_resistance strong_poison strong_healing night_vision - weakness strong_strength slowness strong_leaping strong_harming water_breathing invisibility -
        - strong_regeneration strong_swiftness fire_resistance strong_poison strong_healing night_vision - weakness strong_strength slowness strong_leaping strong_harming water_breathing invisibility -
        mundane long_regeneration long_swiftness long_fire_resistance long_poison healing long_night_vision - long_weakness long_strength long_slowness long_leaping harming long_water_breathing long_invisibility -
        awkward long_regeneration long_swiftness long_fire_resistance long_poison healing long_night_vision - long_weakness long_strength long_slowness long_leaping harming long_water_breathing long_invisibility -
        thick regeneration swiftness long_fire_resistance poison strong_healing long_night_vision - long_weakness strength long_slowness leaping strong_harming long_water_breathing long_invisibility -
        - regeneration swiftness long_fire_resistance poison strong_healing long_night_vision - long_weakness strength long_slowness leaping strong_harming long_water_breathing long_invisibility -
        """).trim().split("\\s+");
    public static String potionName(int damage) { String name = POTIONS[damage & 127]; return name.equals("-") ? null : "minecraft:" + name; }
    public static String basePotion(int damage) { return potionName(damage & 15); }
    public static boolean potionFlagsMatch(int first, int second) {
        first = normalize(first); second = normalize(second);
        return (first & 16384) == (second & 16384) && (first & 64) == (second & 64) && (first & 32) == (second & 32);
    }
    private static int normalize(int damage) { return switch (damage) { case 8261,8268,16453,16460 -> damage & -65; default -> damage; }; }
    public static Map<Integer, String> variants(String id, boolean legacyPotions) {
        if (id.equals("minecraft:bed")) {
            if (legacyPotions) return Map.of(0, "minecraft:bed");
            Map<Integer, String> beds = new HashMap<>();
            for (int i = 0; i < COLORS.length; i++) beds.put(i, "minecraft:" + COLORS[i] + "_bed");
            return Collections.unmodifiableMap(beds);
        }
        return VARIANTS.getOrDefault(id, Map.of());
    }
    private static void variants(String old, String names) {
        Map<Integer, String> map = new HashMap<>();
        String[] parts = names.split(" ");
        for (int i = 0; i < parts.length; i++) map.put(i, "minecraft:" + parts[i]);
        VARIANTS.put("minecraft:" + old, Collections.unmodifiableMap(map));
    }
    private static final String[] COLORS = {"white","orange","magenta","light_blue","yellow","lime","pink","gray",
            "light_gray","cyan","purple","blue","brown","green","red","black"};
    private static void colors(String old, String suffix, boolean reversed) {
        Map<Integer, String> map = new HashMap<>();
        for (int i = 0; i < COLORS.length; i++) map.put(reversed ? 15 - i : i, "minecraft:" + COLORS[i] + suffix);
        VARIANTS.put("minecraft:" + old, Collections.unmodifiableMap(map));
    }
    static {
        variants("stone", "stone granite polished_granite diorite polished_diorite andesite polished_andesite");
        variants("dirt", "dirt coarse_dirt podzol");
        variants("leaves", "oak_leaves spruce_leaves birch_leaves jungle_leaves");
        variants("leaves2", "acacia_leaves dark_oak_leaves");
        variants("log", "oak_log spruce_log birch_log jungle_log");
        variants("log2", "acacia_log dark_oak_log");
        variants("sapling", "oak_sapling spruce_sapling birch_sapling jungle_sapling acacia_sapling dark_oak_sapling");
        variants("planks", "oak_planks spruce_planks birch_planks jungle_planks acacia_planks dark_oak_planks");
        variants("sand", "sand red_sand");
        variants("quartz_block", "quartz_block chiseled_quartz_block quartz_pillar");
        variants("anvil", "anvil chipped_anvil damaged_anvil");
        colors("wool", "_wool", false); colors("carpet", "_carpet", false);
        variants("hardened_clay", "terracotta"); colors("stained_hardened_clay", "_terracotta", false);
        variants("silver_glazed_terracotta", "light_gray_glazed_terracotta");
        colors("stained_glass", "_stained_glass", false); colors("stained_glass_pane", "_stained_glass_pane", false);
        variants("prismarine", "prismarine prismarine_bricks dark_prismarine");
        colors("concrete", "_concrete", false); colors("concrete_powder", "_concrete_powder", false);
        variants("cobblestone_wall", "cobblestone_wall mossy_cobblestone_wall");
        variants("sandstone", "sandstone chiseled_sandstone cut_sandstone");
        variants("red_sandstone", "red_sandstone chiseled_red_sandstone cut_red_sandstone");
        variants("stonebrick", "stone_bricks mossy_stone_bricks cracked_stone_bricks chiseled_stone_bricks");
        variants("monster_egg", "infested_stone infested_cobblestone infested_stone_bricks infested_mossy_stone_bricks infested_cracked_stone_bricks infested_chiseled_stone_bricks");
        variants("yellow_flower", "dandelion");
        variants("red_flower", "poppy blue_orchid allium azure_bluet red_tulip orange_tulip white_tulip pink_tulip oxeye_daisy");
        variants("double_plant", "sunflower lilac tall_grass large_fern rose_bush peony");
        variants("deadbush", "dead_bush");
        VARIANTS.put("minecraft:tallgrass", Map.of(1, "minecraft:grass", 2, "minecraft:fern"));
        variants("sponge", "sponge wet_sponge"); variants("purpur_slab", "purpur_slab");
        variants("stone_slab", "stone_slab sandstone_slab petrified_oak_slab cobblestone_slab brick_slab stone_brick_slab nether_brick_slab quartz_slab");
        variants("stone_slab2", "red_sandstone_slab");
        variants("wooden_slab", "oak_slab spruce_slab birch_slab jungle_slab acacia_slab dark_oak_slab");
        variants("coal", "coal charcoal"); variants("fish", "cod salmon clownfish pufferfish");
        variants("cooked_fish", "cooked_cod cooked_salmon");
        variants("skull", "skeleton_skull wither_skeleton_skull zombie_head player_head creeper_head dragon_head");
        variants("golden_apple", "golden_apple enchanted_golden_apple");
        variants("fireworks", "firework_rocket"); variants("firework_charge", "firework_star");
        variants("dye", "ink_sac rose_red cactus_green cocoa_beans lapis_lazuli purple_dye cyan_dye light_gray_dye gray_dye pink_dye lime_dye dandelion_yellow light_blue_dye magenta_dye orange_dye bone_meal");
        variants("silver_shulker_box", "light_gray_shulker_box");
        variants("fence", "oak_fence"); variants("fence_gate", "oak_fence_gate"); variants("wooden_door", "oak_door");
        variants("boat", "oak_boat"); variants("lit_pumpkin", "jack_o_lantern"); variants("pumpkin", "carved_pumpkin");
        variants("trapdoor", "oak_trapdoor"); variants("nether_brick", "nether_bricks");
        variants("red_nether_brick", "red_nether_bricks"); variants("netherbrick", "nether_brick");
        variants("wooden_button", "oak_button"); variants("wooden_pressure_plate", "oak_pressure_plate");
        variants("noteblock", "note_block"); colors("banner", "_banner", true);
        variants("grass", "grass_block"); variants("brick_block", "bricks"); variants("end_bricks", "end_stone_bricks");
        variants("golden_rail", "powered_rail"); variants("magma", "magma_block"); variants("quartz_ore", "nether_quartz_ore");
        variants("reeds", "sugar_cane"); variants("slime", "slime_block"); variants("stone_stairs", "cobblestone_stairs");
        variants("waterlily", "lily_pad"); variants("web", "cobweb"); variants("snow", "snow_block"); variants("snow_layer", "snow");
        for (String disc : "11 13 blocks cat chirp far mall mellohi stal strad wait ward".split(" ")) variants("record_" + disc, "music_disc_" + disc);
    }
}
