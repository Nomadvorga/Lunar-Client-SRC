package dev.lunarmodules.modules.menublur;

import static dev.lunarmodules.modules.menublur.GpuPipeline.*;

/** Exact original bundled identities. Version selection is a required adapter input. */
public final class ShaderResources {
    private ShaderResources() {}
    private static final String ROOT = "assets/minecraft/";
    public static Asset chain(Profile p) {
        return switch (p) {
            case LEGACY -> asset("shaders/post/menu_blur.json", "168c8ae4ed3663fe565044c484eae4b1bff0e581887c48844e2c4f2467508a5b");
            case CORE -> asset("shaders/post/menu_blur_core.json", "4b325fbcb94520afbaa05eb96da0409c153b04907308afac122a37aa5fa65d06");
            case POST_1_21_2 -> asset("post_effect/menu_blur_core.json", "abdd9e8b5e4824d902a2175aca01fb9602864d319b4be5fbcbdb1c00974aa624");
            case POST_1_21_5 -> asset("post_effect/menu_blur_core_v1_21_5.json", "04d35cf472306554260b48c26dbb8f931344c776963110fcd260b273b1dbd79c");
            case POST_1_21_6 -> asset("post_effect/menu_blur_core_v1_21_6.json", "2090b7cd572f2854f1d3093dda916c2d3765616ff1e903f47545ea8a0ecba110");
            case POST_1_21_9 -> asset("post_effect/menu_blur_core_v1_21_9.json", "4cad3e449fb20b17a8d4f8364def0e8550d88f7b1672c3a3bdd4b54b07642d2e");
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
            case LEGACY -> asset("shaders/program/menu_blur.fsh", "2ee2afacd97dc85624f0c2f6904ce9befee89f33e69f0ac597082c8c3071050b");
            case CORE -> asset("shaders/program/menu_blur_core.fsh", "2c3fa82f085137591091e538a39fdaa2292b8c7b11d0d6f85ef0ca113b210526");
            case POST_1_21_2, POST_1_21_5 -> asset("shaders/v1_21_2/program/menu_blur_core.fsh", "67388f10ddd469f250e3a98a3d9b1777fe44a485ee499adad5d3185f2cb165d9");
            case POST_1_21_6, POST_1_21_9 -> asset("shaders/v1_21_6/program/menu_blur_core.fsh", "a38ab3cd71a7666e957764da8fdea799c20411f0cbc64f4a88256486d6c582e4");
        };
        Asset descriptor = switch (p) {
            case LEGACY -> asset("shaders/program/menu_blur.json", "59022a4c9142fbb7b53e52cf653c36cd3c0233a8ee88055b98aea43789ca6f21");
            case CORE -> asset("shaders/program/menu_blur_core.json", "4bf73a7eef6799fc539c880d2e30bad2dd90c311ddf84de97c1f03a0a6b9d4b9");
            case POST_1_21_2 -> asset("shaders/v1_21_2/program/menu_blur_core.json", "54208a3a7b6b18c9a09739c6dbc39a03da739028edcc340b2e7502465d22e9cf");
            default -> null; // Inline pass declaration in the preserved post_effect JSON.
        };
        String identity = p == Profile.LEGACY ? "menu_blur" : p == Profile.CORE ? "menu_blur_core"
                : p.ordinal() < Profile.POST_1_21_6.ordinal() ? "minecraft:v1_21_2/program/menu_blur_core"
                : "minecraft:v1_21_6/program/menu_blur_core";
        return new ProgramSpec(identity, vertex, fragment, descriptor, chain(p), block, index);
    }
    private static Asset asset(String path, String hash) { return new Asset(ROOT + path, hash); }
}
