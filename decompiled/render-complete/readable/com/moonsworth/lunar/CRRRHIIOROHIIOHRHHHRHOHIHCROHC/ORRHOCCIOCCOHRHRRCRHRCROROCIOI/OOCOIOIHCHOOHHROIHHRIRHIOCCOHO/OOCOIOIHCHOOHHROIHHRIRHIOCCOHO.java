/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    EXPLOSION_NORMAL("explode", 0, true),
    EXPLOSION_LARGE("largeexplode", 1, true),
    EXPLOSION_HUGE("hugeexplosion", 2, true),
    FIREWORKS_SPARK("fireworksSpark", 3, false),
    WATER_BUBBLE("bubble", 4, false),
    WATER_SPLASH("splash", 5, false),
    WATER_WAKE("wake", 6, false),
    SUSPENDED("suspended", 7, false),
    SUSPENDED_DEPTH("depthsuspend", 8, false),
    CRIT("crit", 9, false),
    CRIT_MAGIC("magicCrit", 10, false),
    SMOKE_NORMAL("smoke", 11, false),
    SMOKE_LARGE("largesmoke", 12, false),
    SPELL("spell", 13, false),
    SPELL_INSTANT("instantSpell", 14, false),
    SPELL_MOB("mobSpell", 15, false),
    SPELL_MOB_AMBIENT("mobSpellAmbient", 16, false),
    SPELL_WITCH("witchMagic", 17, false),
    DRIP_WATER("dripWater", 18, false),
    DRIP_LAVA("dripLava", 19, false),
    VILLAGER_ANGRY("angryVillager", 20, false),
    VILLAGER_HAPPY("happyVillager", 21, false),
    TOWN_AURA("townaura", 22, false),
    NOTE("note", 23, false),
    PORTAL("portal", 24, false),
    ENCHANTMENT_TABLE("enchantmenttable", 25, false),
    FLAME("flame", 26, false),
    LAVA("lava", 27, false),
    FOOTSTEP("footstep", 28, false),
    CLOUD("cloud", 29, false),
    REDSTONE("reddust", 30, false),
    SNOWBALL("snowballpoof", 31, false),
    SNOW_SHOVEL("snowshovel", 32, false),
    SLIME("slime", 33, false),
    HEART("heart", 34, false),
    BARRIER("barrier", 35, false),
    ITEM_CRACK("iconcrack_", 36, false, 2),
    BLOCK_CRACK("blockcrack_", 37, false, 1),
    BLOCK_DUST("blockdust_", 38, false, 1),
    WATER_DROP("droplet", 39, false),
    ITEM_TAKE("take", 40, false),
    MOB_APPEARANCE("mobappearance", 41, true),
    DRAGON_BREATH("dragonbreath", 42, false),
    END_ROD("endRod", 43, false),
    DAMAGE_INDICATOR("damageIndicator", 44, true),
    SWEEP_ATTACK("sweepAttack", 45, true),
    FALLING_DUST("fallingdust", 46, false, 1),
    TOTEM("totem", 47, false),
    SPIT("spit", 48, true);

    final private String name;
    final private int id;
    final private boolean ignoreRange;
    final private int argumentCount;
    final static private Map<Integer, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> ID_MAP;
    final static private Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> NAME_MAP;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, int n2, boolean bl, int n3) {
        this.name = string2;
        this.id = n2;
        this.ignoreRange = bl;
        this.argumentCount = n3;
    }

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, int n2, boolean bl) {
        this(string2, n2, bl, 0);
    }

    public String getParticleName() {
        return this.name;
    }

    public int getParticleID() {
        return this.id;
    }

    public int getArgumentCount() {
        return this.argumentCount;
    }

    public boolean shouldIgnoreRange() {
        return this.ignoreRange;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getParticleFromId(int n) {
        return ID_MAP.get(n);
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getParticleFromName(String string) {
        if (string.equalsIgnoreCase("BLOCK_DUST")) {
            return BLOCK_DUST;
        }
        if (string.equalsIgnoreCase("ICON_CRACK")) {
            return ITEM_CRACK;
        }
        if (string.equalsIgnoreCase("BLOCK_CRACK")) {
            return BLOCK_CRACK;
        }
        if (string.contains("_") && !string.endsWith("_")) {
            string = string.substring(0, string.indexOf(95) + 1);
        }
        return NAME_MAP.get(string.toLowerCase(Locale.ROOT));
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC asModernParticle() {
        switch (this) {
            case EXPLOSION_NORMAL: 
            case EXPLOSION_LARGE: 
            case EXPLOSION_HUGE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.EXPLOSION;
            }
            case FIREWORKS_SPARK: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FIREWORK;
            }
            case WATER_BUBBLE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.BUBBLE;
            }
            case WATER_SPLASH: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.SPLASH;
            }
            case WATER_WAKE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FISHING;
            }
            case SUSPENDED: 
            case SUSPENDED_DEPTH: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.UNDERWATER;
            }
            case CRIT: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIT;
            }
            case CRIT_MAGIC: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENCHANTED_HIT;
            }
            case SMOKE_NORMAL: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.SMOKE;
            }
            case SMOKE_LARGE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.LARGE_SMOKE;
            }
            case SPELL: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.EFFECT;
            }
            case SPELL_INSTANT: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.INSTANT_EFFECT;
            }
            case SPELL_MOB: 
            case MOB_APPEARANCE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENTITY_EFFECT;
            }
            case SPELL_MOB_AMBIENT: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.AMBIENT_ENTITY_EFFECT;
            }
            case SPELL_WITCH: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.WITCH;
            }
            case DRIP_WATER: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.DRIPPING_WATER;
            }
            case DRIP_LAVA: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.DRIPPING_LAVA;
            }
            case VILLAGER_ANGRY: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ANGRY_VILLAGER;
            }
            case VILLAGER_HAPPY: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HAPPY_VILLAGER;
            }
            case TOWN_AURA: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.MYCELIUM;
            }
            case NOTE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NOTE;
            }
            case PORTAL: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.PORTAL;
            }
            case ENCHANTMENT_TABLE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ENCHANT;
            }
            case FLAME: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FLAME;
            }
            case LAVA: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.LAVA;
            }
            case BLOCK_CRACK: 
            case BLOCK_DUST: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.BLOCK;
            }
            case FOOTSTEP: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FOOTSTEP;
            }
            case CLOUD: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CLOUD;
            }
            case REDSTONE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.DUST;
            }
            case SNOWBALL: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ITEM_SNOWBALL;
            }
            case SNOW_SHOVEL: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.POOF;
            }
            case SLIME: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ITEM_SLIME;
            }
            case HEART: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HEART;
            }
            case BARRIER: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.BARRIER;
            }
            case ITEM_CRACK: 
            case ITEM_TAKE: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ITEM;
            }
            case WATER_DROP: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FALLING_WATER;
            }
            case SPIT: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.SPIT;
            }
            case TOTEM: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.TOTEM_OF_UNDYING;
            }
            case END_ROD: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.END_ROD;
            }
            case FALLING_DUST: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.FALLING_DUST;
            }
            case SWEEP_ATTACK: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.SWEEP_ATTACK;
            }
            case DRAGON_BREATH: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.DRAGON_BREATH;
            }
            case DAMAGE_INDICATOR: {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.DAMAGE_INDICATOR;
            }
        }
        throw new NullPointerException("Cannot convert legacy particle type to modern particle type: " + this.name());
    }

    static {
        ID_MAP = new HashMap<Integer, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        NAME_MAP = new HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
            ID_MAP.put(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getParticleID(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
            NAME_MAP.put(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getParticleName().toLowerCase(Locale.ROOT), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        }
    }
}

