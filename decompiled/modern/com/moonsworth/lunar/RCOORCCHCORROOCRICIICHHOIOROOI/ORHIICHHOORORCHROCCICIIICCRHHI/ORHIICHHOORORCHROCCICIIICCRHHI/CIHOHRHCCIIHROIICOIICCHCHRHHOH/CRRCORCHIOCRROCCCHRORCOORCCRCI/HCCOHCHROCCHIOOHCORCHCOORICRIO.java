package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IHHIHHCRHRRICOORHOOHRIHRHICRRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome.Precipitation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({WeatherEffectRenderer.class})
public abstract class HCCOHCHROCCHIOOHCORCHCOORICRIO {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 38
   )
   @Inject(
      method = {"tickRainParticles$v1_21_2", "tickRainParticles$v1_21_11"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$addRainParticles(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (var2.isEnabled()
         && var2.ORHIHROOCHHIOCRHICCHCIHCICCCOH().get()
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CLEAR
         )
       {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"render$v1_21_2(Lnet/minecraft/world/level/Level;Lnet/minecraft/client/renderer/LightTexture;IFLnet/minecraft/world/phys/Vec3;)V", "render$v1_21_4(Lnet/minecraft/world/level/Level;Lnet/minecraft/client/renderer/MultiBufferSource;IFLnet/minecraft/world/phys/Vec3;)V", "extractRenderState$v1_21_9", "extractRenderState$v26_1", "extractRenderState$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderRainSnow(CallbackInfo var1) {
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR().isPresent()
         && !((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
               .get())
            .getConfig()
            .isWeatherEnabled()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"render$v1_21_2(Lnet/minecraft/world/level/Level;Lnet/minecraft/client/renderer/LightTexture;IFLnet/minecraft/world/phys/Vec3;)V", "render$v1_21_4(Lnet/minecraft/world/level/Level;Lnet/minecraft/client/renderer/MultiBufferSource;IFLnet/minecraft/world/phys/Vec3;)V", "extractRenderState$v1_21_9", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;getRainLevel(F)F"
      )}
   )
   private float lunar$modifyRainStrength(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      return var2.RHCRORHHHHHOOICIOORORRHCIHOCII(var1) ? var2.CHCCIHHOICHRCROHROHRHRRCCIIICO() : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyExpressionValue(
      method = {"extractRenderState$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"
      )}
   )
   private float lunar$modifyRainStrength$v26_2(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      return var2.RHCRORHHHHHOOICIOORORRHCIHOCII(var1) ? var2.CHCCIHHOICHRCROHROHRHRRCCIIICO() : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Redirect(
      method = {"collectColumnInstances$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;getPrecipitationAt$v1_21_2(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"
      )}
   )
   private Precipitation lunar$getPrecipitation$v1_21_2(WeatherEffectRenderer var1, Level var2, BlockPos var3) {
      return this.lunar$getPrecipitation(var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @Redirect(
      method = {"extractRenderState$v1_21_9", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;getPrecipitationAt$v1_21_2(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"
      )}
   )
   private Precipitation lunar$getPrecipitation$v1_21_9(WeatherEffectRenderer var1, Level var2, BlockPos var3) {
      return this.lunar$getPrecipitation(var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Redirect(
      method = {"extractRenderState$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getPrecipitationAt$v26_2(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"
      )}
   )
   private Precipitation lunar$getPrecipitation$v1_21_9(ClientLevel var1, BlockPos var2) {
      return this.lunar$getPrecipitation((WeatherEffectRenderer)this, var1, var2);
   }

   @Unique
   private Precipitation lunar$getPrecipitation(WeatherEffectRenderer var1, Level var2, BlockPos var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (var4.isEnabled()) {
         return switch ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.ORHIHROOCHHIOCRHICCHCIHCICCCOH()
            .get()) {
            case NATURAL -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
            ? ((ClientLevel)var2).getPrecipitationAt$v26_2(var3)
            : ((IHHIHHCRHRRICOORHOOHRIHRHICRRH)var1).bridge$getPrecipitationAt$v1_21_2(var2, var3);
            case CLEAR -> Precipitation.NONE;
            case RAIN -> Precipitation.RAIN;
            case SNOW -> Precipitation.SNOW;
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
            ? ((ClientLevel)var2).getPrecipitationAt$v26_2(var3)
            : ((IHHIHHCRHRRICOORHOOHRIHRHICRRH)var1).bridge$getPrecipitationAt$v1_21_2(var2, var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Redirect(
      method = {"renderInstances$v1_21_2", "renderInstances$v1_21_4", "prepareInstances$v26_3"},
      require = 4,
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(I)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$ColorRain$v1_21(VertexConsumer var1, int var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      int var4 = var3.RRCORIOIRRORRHIOICHIHCRIHRRRHI().IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(0.0F);
      if (var3.isEnabled()) {
         var1.setColor$v1_21_0(
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var4),
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var4),
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var4),
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(var2)
         );
      } else {
         var1.setColor$v1_21_0(var2);
      }

      return var1;
   }
}
