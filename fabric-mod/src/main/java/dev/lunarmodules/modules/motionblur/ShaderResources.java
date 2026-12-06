package dev.lunarmodules.modules.motionblur;

import static dev.lunarmodules.modules.motionblur.GpuPipeline.*;

public final class ShaderResources {
    private ShaderResources() {}
    private static Asset asset(String path, String hash) { return new Asset("assets/minecraft/" + path, hash); }
    public static Asset chain(Profile p) {
        return switch (p) {
            case LEGACY -> asset("shaders/post/lunar_motionblur.json", "4df37305baf1bb9a910f36729f7313d96c200620468a475c8205c727b77d209d");
            case CORE -> asset("shaders/post/lunar_motionblur_core.json", "2bfb4b3b3389983572d6096a66193064bd4cd63f9349e8cc0b0232e233277d5e");
            case POST_1_21_2 -> asset("post_effect/lunar_motionblur_core.json", "323507374ac4ca30fd2b41f5f9270f3e7eb7b3b21df265d133e4bcde59b1c68f");
            case POST_1_21_5 -> asset("post_effect/lunar_motionblur_core_v1_21_5.json", "615c073dc871e09682a2208613c6e8d8407e474d4c7c6cf080d0b740c9e6df73");
            case POST_1_21_6 -> asset("post_effect/lunar_motionblur_core_v1_21_6.json", "9c339f55c2cf8abb0331f0b248e4567c885c22e082f18b72d7148fbb7a4d506b");
            case POST_1_21_9 -> asset("post_effect/lunar_motionblur_core_v1_21_9.json", "af6c0104946c2993814d362a266c8c2d23f10dfdc3e001655122baa6b7c42dfc");
        };
    }
    public static ProgramSpec program(Profile p, boolean blit, int index) {
        boolean modern = GpuPipeline.modern(p);
        String vertex = p == Profile.POST_1_21_9 ? "minecraft:core/screenquad"
                : modern ? "minecraft:post/" + (blit ? "blit" : "sobel") : blit ? "blit" : "sobel";
        if (blit && (p == Profile.LEGACY || p == Profile.CORE || p == Profile.POST_1_21_2)) vertex = null;
        String block = p.ordinal() >= Profile.POST_1_21_6.ordinal() ? blit ? "BlitConfig" : "LunarFragmentUniforms" : "";
        if (blit) return new ProgramSpec(modern ? "minecraft:post/blit" : "blit", vertex, null, null, chain(p), block, index);
        Asset fragment = switch (p) {
            case LEGACY -> asset("shaders/program/lunar_motionblur.fsh", "426152add4513dc13e65703bea02f3ee4457e88a2a351b27885d59312a1d9883");
            case CORE -> asset("shaders/program/lunar_motionblur_core.fsh", "9b81de1f867266f5c4688f09e32996e1949c4afae4fc4cdedc63dd70c2d8f867");
            case POST_1_21_2, POST_1_21_5 -> asset("shaders/v1_21_2/program/lunar_motionblur_core.fsh", "e806a82556aa9792b497c401af687ce73225628262e401debe9f6cc4fb83268a");
            case POST_1_21_6, POST_1_21_9 -> asset("shaders/v1_21_6/program/lunar_motionblur_core.fsh", "2de3a7c94b7eb0e4f50ce50c74e781617e907c6960d2c29b0e1854f39d96e652");
        };
        Asset descriptor = switch (p) {
            case LEGACY -> asset("shaders/program/lunar_motionblur.json", "83bd0e6cad0a57d3c025c9c8fd63dc18671bccc2ad9e9cb4f8801e5da21259d8");
            case CORE -> asset("shaders/program/lunar_motionblur_core.json", "1c3c92e7b9cbc6c17835a826ebe9da9ae6fb5d608363654250bfa8dc488d64a3");
            case POST_1_21_2 -> asset("shaders/v1_21_2/program/lunar_motionblur_core.json", "9a5a5a775f0eecd9e60e61327dcc1a8039ea07c82b90d74a47335db6560ae129");
            default -> null;
        };
        String identity = p == Profile.LEGACY ? "lunar_motionblur" : p == Profile.CORE ? "lunar_motionblur_core"
                : p.ordinal() < Profile.POST_1_21_6.ordinal() ? "minecraft:v1_21_2/program/lunar_motionblur_core"
                : "minecraft:v1_21_6/program/lunar_motionblur_core";
        return new ProgramSpec(identity, vertex, fragment, descriptor, chain(p), block, index);
    }
}
