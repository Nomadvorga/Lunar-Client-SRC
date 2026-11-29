package dev.renderhud.core;

/** F3 Display line types in Lunar's declaration order, which is also the per-child render order. */
public enum F3DisplayElement {
    MINECRAFT_VERSION("minecraft_version", "Minecraft Version", true),
    FPS("fps", "FPS", true),
    POSITION("position", "Position", false),
    CHUNK_POSITION("chunk_position", "Chunk Position", false),
    BIOME("biome", "Biome", false),
    ENTITIES("entities", "Entity Count", true),
    PARTICLES("particles", "Particle Count", true),
    DAY("day", "Day", false),
    LIGHT_LEVEL("light_level", "Light Level", false),
    SOUNDS("sounds", "Sound Count", false),
    BANDWIDTH("bandwidth", "Bandwidth", true),
    SERVER_INFO("server_info", "Server Info", true),
    POST_EFFECT("post_effect", "Post Effect", false),
    TARGET_BLOCK("target_block", "Targeted Block", false),
    TARGET_FLUID("target_fluid", "Targeted Fluid", false),
    TARGET_ENTITY("target_entity", "Targeted Entity", false),
    RENDER_DISTANCE("render_distance", "Render Distance", true),
    GPU_UTILIZATION("gpu_utilization", "GPU Utilization", true),
    MEMORY_USAGE("memory_usage", "Memory Usage", true),
    HARDWARE_INFO("hardware_info", "System Specs", true),
    LUNAR_DEBUG("lunar_debug", "Lunar Debug", true),
    PIE_CHART("pie_chart", "Profiler Pie Chart", false),
    PING_CHART("ping_chart", "Ping Chart", true),
    RAM_CHART("ram_chart", "RAM Chart", true),
    FPS_CHART("fps_chart", "FPS Chart", true),
    GPU_CHART("gpu_chart", "GPU Chart", true),
    BANDWIDTH_CHART("bandwidth_chart", "Bandwidth Chart", true);

    private final String id;
    private final String display;
    private final boolean allowedInReducedInfo;

    F3DisplayElement(String id, String display, boolean allowedInReducedInfo) {
        this.id = id;
        this.display = display;
        this.allowedInReducedInfo = allowedInReducedInfo;
    }

    public String id() {
        return id;
    }

    public String display() {
        return display;
    }

    public boolean isAllowed(boolean reducedDebugInfo, boolean preview) {
        if (!reducedDebugInfo) return true;
        if (this == PIE_CHART && preview) return true;
        return allowedInReducedInfo;
    }

    public static F3DisplayElement fromId(String id) {
        for (F3DisplayElement element : values()) {
            if (element.id.equals(id)) return element;
        }
        return null;
    }
}
