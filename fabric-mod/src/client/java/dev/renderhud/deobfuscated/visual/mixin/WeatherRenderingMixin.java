package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.VisualModules;
import dev.renderhud.deobfuscated.visual.VisualEnvironment;
import dev.lunarmodules.modules.weatherchanger.WeatherChanger;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WeatherRendering.class)
abstract class WeatherRenderingMixin {
    @Redirect(method = "renderPrecipitation(Lnet/minecraft/world/World;Lnet/minecraft/client/render/VertexConsumerProvider;IFLnet/minecraft/util/math/Vec3d;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getRainGradient(F)F"))
    private float renderhud$rain(World world, float delta) { return strength(world.getRainGradient(delta)); }
    @Redirect(method = "addParticlesAndSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/world/ClientWorld;getRainGradient(F)F"))
    private float renderhud$rainSound(ClientWorld world, float delta) { return strength(world.getRainGradient(delta)); }
    private static float strength(float natural) {
        var module = VisualModules.WEATHER;
        if (!module.nativeOptions().enabled()) return natural;
        return module.precipitationActive(natural) ? module.rainStrength() : 0f;
    }
    @Inject(method = "getPrecipitationAt", at = @At("RETURN"), cancellable = true)
    private void renderhud$precipitation(World world, BlockPos pos, CallbackInfoReturnable<Biome.Precipitation> cir) {
        var options = VisualModules.WEATHER.nativeOptions();
        if (!options.enabled()) return;
        switch (options.settings().weatherMode()) {
            case CLEAR -> cir.setReturnValue(Biome.Precipitation.NONE);
            case RAIN -> cir.setReturnValue(Biome.Precipitation.RAIN);
            case SNOW -> cir.setReturnValue(Biome.Precipitation.SNOW);
            case NATURAL -> { }
        }
    }
    @ModifyArg(method = "renderPieces", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;color(I)Lnet/minecraft/client/render/VertexConsumer;"), index = 0)
    private int renderhud$rainColor(int original) {
        var options = VisualModules.WEATHER.nativeOptions();
        if (!options.enabled()) return original;
        int color = options.settings().rainColor().effect(VisualEnvironment.width(), VisualEnvironment.height(), System::nanoTime).at(0);
        int result = ((original >>> 24) * (color >>> 24) / 255) << 24 | color & 0xffffff;
        dev.renderhud.deobfuscated.visual.VisualEvidence.weather(original, result, options.settings().weatherMode().name());
        return result;
    }
}
