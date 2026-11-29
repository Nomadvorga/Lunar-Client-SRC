/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    MINECRAFT_VERSION("minecraft_version", "Minecraft Version", true),
    FPS("fps", "FPS", true),
    POSITION("position", "Position"),
    CHUNK_POSITION("chunk_position", "Chunk Position"),
    BIOME("biome", "Biome"),
    ENTITIES("entities", "Entity Count", true),
    PARTICLES("particles", "Particle Count", true),
    DAY("day", "Day"),
    LIGHT_LEVEL("light_level", "Light Level"),
    SOUNDS("sounds", "Sound Count"),
    BANDWIDTH("bandwidth", "Bandwidth", true),
    SERVER_INFO("server_info", "Server Info", true),
    POST_EFFECT("post_effect", "Post Effect"),
    TARGET_BLOCK("target_block", "Targeted Block"),
    TARGET_FLUID("target_fluid", "Targeted Fluid"),
    TARGET_ENTITY("target_entity", "Targeted Entity"),
    RENDER_DISTANCE("render_distance", "Render Distance", true),
    GPU_UTILIZATION("gpu_utilization", "GPU Utilization", true),
    MEMORY_USAGE("memory_usage", "Memory Usage", true),
    HARDWARE_INFO("hardware_info", "System Specs", true),
    LUNAR_DEBUG("lunar_debug", "Lunar Debug", true),
    PIE_CHART("pie_chart", "Profiler Pie Chart"),
    PING_CHART("ping_chart", "Ping Chart", true),
    RAM_CHART("ram_chart", "RAM Chart", true),
    FPS_CHART("fps_chart", "FPS Chart", true),
    GPU_CHART("gpu_chart", "GPU Chart", true),
    BANDWIDTH_CHART("bandwidth_chart", "Bandwidth Chart", true);

    private final String id;
    private final String display;
    private final boolean allowedInReducedInfo;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3) {
        this(string2, string3, false);
    }

    @Override
    public String id() {
        return this.id;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO getFromId(String string) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICCROHOIROCHHIHOIRROOROHRHORC.get(string);
    }

    public static List<String> ids() {
        return Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).map(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::id).toList();
    }

    public boolean isAllowed(boolean bl, boolean bl2) {
        if (!bl) {
            return true;
        }
        if (this == PIE_CHART && bl2) {
            return true;
        }
        return this.allowedInReducedInfo;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3, boolean bl) {
        this.id = string2;
        this.display = string3;
        this.allowedInReducedInfo = bl;
    }

    @Generated
    public String getDisplay() {
        return this.display;
    }

    static {
    }
}

