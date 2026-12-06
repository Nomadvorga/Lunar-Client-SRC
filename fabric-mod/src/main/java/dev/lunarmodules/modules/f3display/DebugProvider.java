package dev.lunarmodules.modules.f3display;

import java.util.*;

/** Typed game boundary. A null value means known absence; an unimplemented service throws. */
public interface DebugProvider {
    record Player(double x,double y,double z,int blockX,int blockY,int blockZ,float yaw,float pitch,
                  String biome,String world,int packedLight,long worldTime,float mood) {}
    record Counts(int rendered,int total) {}
    record Distances(int render,int simulation) {}
    record Heap(long total,long free,long maximum) {}
    record Hardware(String javaVersion,String cpu,int width,int height,String displayDevice,String renderer,String vendor,String version) {}
    record Server(boolean listenerPresent,boolean integrated,String brand) {}
    record Target(int x,int y,int z,String registryName,boolean fluid,boolean empty,Map<String,String> properties,List<String> tags) {
        public Target { properties=Collections.unmodifiableMap(new LinkedHashMap<>(properties));tags=List.copyOf(tags); }
    }
    record Pie(double localPercent,double globalPercent,String name) {}
    record Row(String label,String value) {}
    enum LunarCategory { RESOURCES, TURBO, JIT }
    static UnsupportedOperationException missing(String service){return new UnsupportedOperationException("F3 debug provider required: "+service);}
    default Player player(){throw missing("player/world snapshot (null allowed when absent)");}
    default String minecraftVersion(){throw missing("Minecraft version string");}
    default String clientBrand(){throw missing("client brand");}
    default int fps(){throw missing("debug FPS");}
    default Counts entities(){throw missing("rendered/world entity counts");}
    default int particles(){throw missing("particle count");}
    default String sounds(){throw missing("sound debug string");}
    default Distances distances(){throw missing("render/simulation distances");}
    default Server server(){throw missing("server state");}
    default String postEffect(){throw missing("post-effect name (null allowed)");}
    default float gpu(){throw missing("GPU utilization");}
    default Heap heap(){throw missing("deterministic heap snapshot");}
    default Hardware hardware(){throw missing("hardware snapshot");}
    /** Adapter performs the source's 20-block pick with frame partial tick and fluid mode. */
    default Target target(boolean fluid,float range,float partialTick){throw missing("20-block "+(fluid?"fluid":"block")+" pick");}
    default String targetEntity(){throw missing("pointed entity registry name (null allowed)");}
    default List<Pie> profiler(){throw missing("profiler results (explicit empty list allowed)");}
    default List<Row> lunar(LunarCategory category){throw missing("Lunar "+category+" debug rows");}
}
