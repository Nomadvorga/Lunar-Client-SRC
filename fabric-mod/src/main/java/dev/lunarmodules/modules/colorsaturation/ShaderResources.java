package dev.lunarmodules.modules.colorsaturation;

import static dev.lunarmodules.modules.colorsaturation.GpuPipeline.*;

public final class ShaderResources {
    private ShaderResources() {}
    private static Asset asset(String path, String hash) { return new Asset("assets/minecraft/" + path, hash); }
    public static Asset chain(Profile p) {
        return switch (p) {
            case LEGACY -> asset("shaders/post/lunar_colorsaturation.json", "09b27b05f4fa4d7844bcd4acc96718f3168a65b861ae63640139983dd3bc1fda");
            case CORE -> asset("shaders/post/lunar_colorsaturation_core.json", "c94cbe8accbaeb00713cb53b53c188c3a04db6b722fc65d76a7f47268a550f32");
            case POST_1_21_2 -> asset("post_effect/lunar_colorsaturation_core.json", "34cc13fbdd32fa59b35233ee44397f7655274f6a36d62a62621c1c35ac2f5ab1");
            case POST_1_21_5 -> asset("post_effect/lunar_colorsaturation_core_v1_21_5.json", "ec09be54086a99dec0d363f4cdbe0bedc7c39fe8c7f352330de42c61eb059ecf");
            case POST_1_21_6 -> asset("post_effect/lunar_colorsaturation_core_v1_21_6.json", "44c1c9ed8b152d50b924abf08dc170c39c77d92fb9de295f0d681fa229852bd7");
            case POST_1_21_9 -> asset("post_effect/lunar_colorsaturation_core_v1_21_9.json", "0e5fe335a403002309b866cd57d47cd6344cbbb651ff9d520e34819fc4847268");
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
            case LEGACY -> asset("shaders/program/lunar_colorsaturation.fsh", "8c4931f42ee7b068b344e048bcea67cc30e8c78d7efd1b468fc9497f1b072076");
            case CORE -> asset("shaders/program/lunar_colorsaturation_core.fsh", "ed57189621bbe840643da6400771d5656287e03c43d2bdc0582be0c3985f9f9d");
            case POST_1_21_2, POST_1_21_5 -> asset("shaders/v1_21_2/program/lunar_colorsaturation_core.fsh", "ed57189621bbe840643da6400771d5656287e03c43d2bdc0582be0c3985f9f9d");
            case POST_1_21_6, POST_1_21_9 -> asset("shaders/v1_21_6/program/lunar_colorsaturation_core.fsh", "3fe23731f8a2b9388398379da60f8d2037492e21fc80da6a273348dd6cd90e38");
        };
        Asset descriptor = switch (p) {
            case LEGACY -> asset("shaders/program/lunar_colorsaturation.json", "3ddb4e33cc0901e9ecfb9ad7dc359b10a1e7188d239ce67f6d0f73397fc7ab8c");
            case CORE -> asset("shaders/program/lunar_colorsaturation_core.json", "3250b13a863090ceca3536807c6e6f84e65668a73b60152d48c1f934d4d3ef54");
            case POST_1_21_2 -> asset("shaders/v1_21_2/program/lunar_colorsaturation_core.json", "3fcd14f48b4a254734ad0c8fb79a76c6aa64704420a8512f2b9c0c062f312258");
            default -> null;
        };
        String identity = p == Profile.LEGACY ? "lunar_colorsaturation" : p == Profile.CORE ? "lunar_colorsaturation_core"
                : p.ordinal() < Profile.POST_1_21_6.ordinal() ? "minecraft:v1_21_2/program/lunar_colorsaturation_core"
                : "minecraft:v1_21_6/program/lunar_colorsaturation_core";
        return new ProgramSpec(identity, vertex, fragment, descriptor, chain(p), block, index);
    }
}
