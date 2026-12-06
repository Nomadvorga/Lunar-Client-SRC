package dev.lunarmodules.modules.particlechanger;

import java.util.Locale;

/** Exact C_00727 order, resource identities, aliases (including SKULK spelling). */
public enum ParticleType {
    BLOOD("lunar_blood"), AMBIENT_ENTITY_EFFECT("ambient_entity_effect"),
    ANGRY_VILLAGER("angry_villager"), BARRIER("barrier"), BLOCK("block"), BUBBLE("bubble"),
    CLOUD("cloud"), CRIT("crit", "critical"), DAMAGE_INDICATOR("damage_indicator"),
    DRAGON_BREATH("dragon_breath"), DRIPPING_LAVA("dripping_lava"), FALLING_LAVA("falling_lava"),
    LANDING_LAVA("landing_lava"), DRIPPING_WATER("dripping_water"), FALLING_WATER("falling_water"),
    DUST("dust"), DUST_COLOR_TRANSITION("dust_color_transition"), EFFECT("effect", "potion_effect"),
    ELDER_GUARDIAN("elder_guardian"), ENCHANTED_HIT("enchanted_hit", "sharpness"), ENCHANT("enchant"),
    END_ROD("end_rod"), ENTITY_EFFECT("entity_effect"), EXPLOSION_EMITTER("explosion_emitter"),
    EXPLOSION("explosion"), FALLING_DUST("falling_dust"), FIREWORK("firework", "firework_trail"),
    FISHING("fishing"), FLAME("flame"), SOUL_FIRE_FLAME("soul_fire_flame"), SOUL("soul"), FLASH("flash"),
    HAPPY_VILLAGER("happy_villager"), COMPOSTER("composter"), HEART("heart"), INSTANT_EFFECT("instant_effect"),
    ITEM("item"), ITEM_SLIME("item_slime"), ITEM_SNOWBALL("item_snowball"), LARGE_SMOKE("large_smoke"),
    LAVA("lava"), MYCELIUM("mycelium"), NOTE("note"), POOF("poof"), PORTAL("portal"), RAIN("rain"),
    SMOKE("smoke"), SNEEZE("sneeze"), SNOWFLAKE("snowflake"), SPIT("spit"), SQUID_INK("squid_ink"),
    SWEEP_ATTACK("sweep_attack"), TOTEM_OF_UNDYING("totem_of_undying"), UNDERWATER("underwater"),
    SPLASH("splash"), WITCH("witch"), BUBBLE_POP("bubble_pop"), CURRENT_DOWN("current_down"),
    BUBBLE_COLUMN_UP("bubble_column_up"), NAUTILUS("nautilus"), DOLPHIN("dolphin"),
    CAMPFIRE_COSY_SMOKE("campfire_cosy_smoke"), CAMPFIRE_SIGNAL_SMOKE("campfire_signal_smoke"),
    DRIPPING_HONEY("dripping_honey"), FALLING_HONEY("falling_honey"), LANDING_HONEY("landing_honey"),
    FALLING_NECTAR("falling_nectar"), FALLING_SPORE_BLOSSOM("falling_spore_blossom"),
    SPORE_BLOSSOM_AIR("spore_blossom_air"), ASH("ash"), CRIMSON_SPORE("crimson_spore"),
    WARPED_SPORE("warped_spore"), DRIPPING_OBSIDIAN_TEAR("dripping_obsidian_tear"),
    FALLING_OBSIDIAN_TEAR("falling_obsidian_tear"), LANDING_OBSIDIAN_TEAR("landing_obsidian_tear"),
    REVERSE_PORTAL("reverse_portal"), WHITE_ASH("white_ash"), SMALL_FLAME("small_flame"),
    DRIPPING_DRIPSTONE_WATER("dripping_dripstone_water"), FALLING_DRIPSTONE_WATER("falling_dripstone_water"),
    DRIPPING_DRIPSTONE_LAVA("dripping_dripstone_lava"), FALLING_DRIPSTONE_LAVA("falling_dripstone_lava"),
    VIBRATION("vibration"), GLOW_SQUID_INK("glow_squid_ink"), GLOW("glow"), WAX_ON("wax_on"), WAX_OFF("wax_off"),
    ELECTRIC_SPARK("electric_spark"), SCRAPE("scrape"), FOOTSTEP("footstep"), BLOCK_MARKER("block_marker"),
    LIGHT("light"), SCULK_SOUL("sculk_soul"), SHRIEK("shriek"), SCULK_CHARGE_POPS("sculk_charge_pops"),
    SKULK_CHARGE("sculk_charge"), SONIC_BOOM("sonic_boom"), CHERRY_LEAVES("cherry_leaves"),
    DUST_PLUME("dust_plume"), GUST("gust"), GUST_DUST("gust_dust"), TRIAL_SPAWNER_DETECTION("trial_spawner_detection"),
    WHITE_SMOKE("white_smoke"), INFESTED("infested"), ITEM_COBWEB("item_cobweb"), SMALL_GUST("small_gust"),
    RAID_OMEN("raid_omen"), TRIAL_OMEN("trial_omen"),
    TRIAL_SPAWNER_DETECTION_OMINOUS("trial_spawner_detection_ominous"), OMINOUS_SPAWNING("ominous_spawning"),
    VAULT_CONNECTION("vault_connection"), TRAIL("trail"), BLOCK_CRUMBLE("block_crumble"),
    PALE_OAK_LEAVES("pale_oak_leaves"), TINTED_LEAVES("tinted_leaves"), FIREFLY("firefly"),
    COPPER_FIRE_FLAME("copper_fire_flame");

    private final String[] resources;
    ParticleType(String... resources) { this.resources = resources; }
    public String[] resourceLocations() { return resources.clone(); }
    public String alias() { return resources[resources.length - 1]; }
    public String childId() { return childId(Locale.getDefault()); }
    public String childId(Locale sourceLocale) { return "PARTICLE_CHANGER_" + alias().toUpperCase(sourceLocale) + "_CHILD"; }
    @Override public String toString() { return resources[0]; }
}
